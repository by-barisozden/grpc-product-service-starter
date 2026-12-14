package com.example.product.client;

import com.example.product.ProductRequest;

public class SerializationDemo {

    public static void main(String[] args) throws Exception {
        ProductRequest request = ProductRequest.newBuilder()
                .setProductId(150)
                .build();

        byte[] data = request.toByteArray();

        System.out.print("Hex: ");
        for (byte value : data) {
            System.out.printf("%02X ", value & 0xFF);
        }
        System.out.println();

        ProductRequest decoded = ProductRequest.parseFrom(data);
        System.out.println("Decoded productId: " + decoded.getProductId());
    }
}
