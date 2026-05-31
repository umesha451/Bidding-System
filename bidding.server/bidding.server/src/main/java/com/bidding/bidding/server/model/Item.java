package com.bidding.bidding.server.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String imageUrl;
}
