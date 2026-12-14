# COMP301 - gRPC Product Service

**Ad Soyad:** Barış Özden  
**Öğrenci No:** 20221314014  
**Ders/Ödev:** COMP301 Software Architectures - gRPC Product Service Lab

## Prerequisites
- JDK 21
- Maven 3.9.x

## Build
```
mvn clean compile
```

## Run (iki ayrı terminalde)
Server (localhost:9090):
```
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```
Client:
```
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

Serialization demo:
```
mvn exec:java -Dexec.mainClass="com.example.product.client.SerializationDemo"
```

## Host / Port
localhost:9090

## Task 5.1 - Serialization output
```
Hex: 08 96 01
Decoded productId: 150
```
`08` = field 1, varint; `96 01` = 150 encoded as varint.

## Task 5.2 - Rating
`float rating = 7;` was added to `Product`, populated in `ProductRepository` and displayed by the client.

## Deadline test output (2 s deadline, server delayed 3 s)
```
=== DEADLINE testi ===
Yakalanan durum: DEADLINE_EXCEEDED
Doğrulandı: DEADLINE_EXCEEDED
```
The artificial delay was removed afterwards.

## Incomplete features
None.