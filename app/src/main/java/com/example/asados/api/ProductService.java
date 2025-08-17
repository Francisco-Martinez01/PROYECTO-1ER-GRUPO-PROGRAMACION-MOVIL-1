package com.example.asados.api;

import com.example.asados.model.Product;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ProductService {
    @GET("api/products/restaurant/{id}")
    Call<List<Product>> getProducts(@Path("id") int restaurantId);
}
