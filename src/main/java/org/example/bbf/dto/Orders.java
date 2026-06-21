package org.example.bbf.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class Orders {
    private String orderId;
    private String clientId;
    private String sum;
    private String currency;
    private List<String> items;
}
