package org.example.orders.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@JsonPropertyOrder({
        "orderId",
        "clientId",
        "sum",
        "currency",
        "items"
})
public class Orders {
    private String orderId;
    private String clientId;
    private String sum;
    private String currency;
    private List<String> items;
}
