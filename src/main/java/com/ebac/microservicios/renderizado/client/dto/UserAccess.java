package com.ebac.microservicios.renderizado.client.dto;

import lombok.*;

@Builder
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class UserAccess {
    private int idAccess;
    private String username;
    private String password;
}
