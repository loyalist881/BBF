package org.example.bbf.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@JsonPropertyOrder({
        "clientId",
        "fullName",
        "email",
        "orderId",
        "totalSum",
        "items"
})
public class BBF {
    private String clientId;
    private String fullName;
    private String email;
    private String orderId;
    private String totalSum;
    private List<String> items;
}
