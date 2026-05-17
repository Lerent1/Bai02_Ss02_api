package org.example.bai02_ss02.entity;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer {
    private Long id;
    private String name;
    private String email;
}
