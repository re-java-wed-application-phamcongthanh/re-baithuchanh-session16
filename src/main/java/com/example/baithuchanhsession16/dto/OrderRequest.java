package com.example.baithuchanhsession16.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    private String receiverName;
    private String phone;
    private String address;
}
