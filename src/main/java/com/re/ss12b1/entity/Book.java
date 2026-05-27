package com.re.ss12b1.entity;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Book {
    private Long id;
    private String title;
    private String author;
    private Double price;
}
