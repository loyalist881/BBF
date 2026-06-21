package org.example.bbf.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Clients {
    private String clientId;
    private String name;
    private String surname;
    private String patronymic;
    private String address;
    private String number;
    private String email;
}
