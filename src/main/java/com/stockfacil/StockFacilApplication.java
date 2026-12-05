package com.stockfacil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
@SpringBootApplication
@OpenAPIDefinition(info = @Info(title="Stock Fácil API", version="1.0", description="Gerenciamento de produtos e estoque"))
public class StockFacilApplication {
    public static void main(String[] args) { SpringApplication.run(StockFacilApplication.class, args); }
}
