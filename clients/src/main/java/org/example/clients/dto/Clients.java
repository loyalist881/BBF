package org.example.clients.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

@Getter
@Builder
@JsonPropertyOrder({
        "clientId",
        "name",
        "surname",
        "patronymic",
        "address",
        "number",
        "email"
})
public class Clients {
    private String clientId;
    private String name;
    private String surname;
    private String patronymic;
    private String address;
    private String number;
    private String email;
}
