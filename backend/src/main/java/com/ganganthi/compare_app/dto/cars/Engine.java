package com.ganganthi.compare_app.dto.cars;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import lombok.Data;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = CombustionEngine.class, name = "combustion"),
    @JsonSubTypes.Type(value = ElectricEngine.class, name = "electric")
})
@Data
public abstract class Engine {
    private String type;
}
