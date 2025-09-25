package com.example.prueba_personas.api;

import com.example.prueba_personas.model.ApiResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface RandomUserApiService {
    @GET("api/")
    Call<ApiResponse> getUsers(@Query("results") int results);
}