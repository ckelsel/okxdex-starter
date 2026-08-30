package io.github.ckelsel.okxdex.model.pretransaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Orders {

    private String cursor;

    private List<PostOrder> orders;
}
