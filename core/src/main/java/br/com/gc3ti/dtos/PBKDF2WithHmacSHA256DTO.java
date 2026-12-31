package br.com.gc3ti.dtos;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PBKDF2WithHmacSHA256DTO implements Serializable {

    private String password;
    private String saltBase64;
    private String generatedHashBase64;
}
