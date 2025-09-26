package com.mateus.springMongoDB.infrastructure.entitys;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "usuarios")

public class Usuario {
    @Id
    private String id;

    private String nome;

    private Integer idade;


}
