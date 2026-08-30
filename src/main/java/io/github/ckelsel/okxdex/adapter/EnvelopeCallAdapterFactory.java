package io.github.ckelsel.okxdex.adapter;

import okhttp3.Request;
import okio.Timeout;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/** Unwraps the standard OKX response envelope for synchronous and asynchronous Retrofit calls. */
public final class EnvelopeCallAdapterFactory extends CallAdapter.Factory {

    @Override
    public CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        if (!(returnType instanceof ParameterizedType)) {
            return null;
        }
        if (getRawType(returnType) != Call.class) {
            return null;
        }

        Type innerType = getParameterUpperBound(0, (ParameterizedType) returnType);

        final Type envelopeType = newParameterizedType(Envelope.class, innerType);

        return new CallAdapter<Object, Call<Object>>() {
            @Override
            public Type responseType() {
                return envelopeType;
            }

            @Override
            @SuppressWarnings("unchecked")
            public Call<Object> adapt(Call<Object> call) {
                return (Call<Object>) new UnwrappingCall<>((Call<Envelope<?>>) (Call<?>) call);
            }
        };
    }

    private static final class UnwrappingCall<R> implements Call<R> {
        private final Call<Envelope<?>> delegate;

        UnwrappingCall(Call<Envelope<?>> delegate) {
            this.delegate = delegate;
        }

        @Override
        public Response<R> execute() throws IOException {
            return unwrap(delegate.execute());
        }

        @Override
        public void enqueue(retrofit2.Callback<R> cb) {
            delegate.enqueue(new retrofit2.Callback<Envelope<?>>() {
                @Override
                public void onResponse(Call<Envelope<?>> call, Response<Envelope<?>> raw) {
                    Response<R> unwrapped;
                    try {
                        unwrapped = unwrap(raw);
                    } catch (Exception e) {
                        cb.onFailure(UnwrappingCall.this, e);
                        return;
                    }
                    cb.onResponse(UnwrappingCall.this, unwrapped);
                }

                @Override
                public void onFailure(Call<Envelope<?>> call, Throwable t) {
                    cb.onFailure(UnwrappingCall.this, t);
                }
            });
        }

        private Response<R> unwrap(Response<Envelope<?>> raw) {
            if (!raw.isSuccessful()) {
                throw new OkxException(raw.code(), -1, "HTTP error " + raw.code());
            }
            Envelope<?> env = raw.body();
            if (env == null) {
                throw new OkxException(raw.code(), -1, "Empty body");
            }
            int biz = safeCode(env.getCode());
            if (biz != 0) {
                throw new OkxException(raw.code(), biz, env.getMsg());
            }
            @SuppressWarnings("unchecked")
            R data = (R) env.getData();
            return Response.success(data, raw.raw());
        }

        @Override public boolean isExecuted() {
            return delegate.isExecuted();
        }
        @Override public void cancel() {
            delegate.cancel();
        }
        @Override public boolean isCanceled() {
            return delegate.isCanceled();
        }
        @SuppressWarnings("SuperClone")
        @Override public Call<R> clone() {
            return new UnwrappingCall<>(delegate.clone());
        }
        @Override public Request request() {
            return delegate.request();
        }
        @Override public Timeout timeout() {
            return delegate.timeout();
        }
    }

    private static ParameterizedType newParameterizedType(final Type raw, final Type... args) {
        return new ParameterizedType() {
            @Override public Type[] getActualTypeArguments() {
                return args;
            }
            @Override public Type getRawType() {
                return raw;
            }
            @Override public Type getOwnerType() {
                return null;
            }
        };
    }

    private static int safeCode(String code) {
        try {
            return Integer.parseInt(code);
        } catch (Exception ignored) {
            return -1;
        }
    }
}
