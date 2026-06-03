package com.peciatech.celtionbackend;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserReqDTO {
    private String username;
    private String email;
    private String fullName;
    private String role;
}

