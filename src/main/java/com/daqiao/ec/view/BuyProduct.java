package com.daqiao.ec.view;

import lombok.Data;

@Data
public class BuyProduct {
    private Long productId;
    private int qty;
    private int pointMemory;
    private String message;
}
