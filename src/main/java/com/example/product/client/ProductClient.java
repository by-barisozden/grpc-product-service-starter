package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        // TODO: Create generated blocking/asynchronous stub(s).
        // TODO: Test GetProduct and GetAvailableProducts.
        // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
        // TODO: Consume StreamProducts and display products as they arrive.
        // TODO: Shut down the channel in a finally block.
        //throw new UnsupportedOperationException("TODO: implement ProductClient");

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // Task 4.1 - GetProduct (3 mevcut ürün)
            System.out.println("=== GetProduct ===");
            int[] ids = {1, 2, 4};
            for (int id : ids) {
                Product product = stub.getProduct(
                        ProductRequest.newBuilder().setProductId(id).build());
                printProduct(product);
            }

            // Task 4.1 - GetAvailableProducts
            System.out.println("\n=== GetAvailableProducts ===");
            ProductListResponse response = stub.getAvailableProducts(
                    ProductListRequest.newBuilder().build());
            for (Product product : response.getProductsList()) {
                printProduct(product);
            }

            // Task 4.2 - NOT_FOUND
            System.out.println("\n=== NOT_FOUND testi ===");
            try {
                stub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
                System.out.println("Beklenmeyen: hata gelmedi!");
            } catch (StatusRuntimeException e) {
                System.out.println("Yakalanan durum: " + e.getStatus().getCode());
                System.out.println("Açıklama: " + e.getStatus().getDescription());
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("Doğrulandı: NOT_FOUND");
                }
            }

            // Task 4.3 - Deadline
            System.out.println("\n=== DEADLINE testi ===");
            try {
                stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getAvailableProducts(ProductListRequest.newBuilder().build());
                System.out.println("Beklenmeyen: zamanında cevap geldi!");
            } catch (StatusRuntimeException e) {
                System.out.println("Yakalanan durum: " + e.getStatus().getCode());
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Doğrulandı: DEADLINE_EXCEEDED");
                }
            }

            // Task 4.4 - Server streaming
            System.out.println("\n=== StreamProducts ===");
            Iterator<Product> iterator = stub.streamProducts(
                    ProductListRequest.newBuilder().build());
            while (iterator.hasNext()) {
                Product product = iterator.next();
                System.out.println("Alındı -> ");
                printProduct(product);
            }
            System.out.println("Stream tamamlandı.");

        } finally {
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    private static void printProduct(Product p) {
        System.out.println("ID: " + p.getProductId()
                + " | " + p.getName()
                + " | " + p.getCategory()
                + " | " + p.getPrice() + " TL"
                + " | available: " + p.getAvailable()
                + " | rating: " + p.getRating());
    }

}
