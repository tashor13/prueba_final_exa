package com.example.prueba_personas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager; // O LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.example.prueba_personas.api.RandomUserApiService;
import com.example.prueba_personas.api.RetrofitClient;
import com.example.prueba_personas.model.ApiResponse;
import com.example.prueba_personas.model.User;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserAdapter userAdapter;
    private List<User> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewUsers);
        userList = new ArrayList<>();
        userAdapter = new UserAdapter(userList);

        // Para un GridLayout como en la imagen
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // 2 columnas
        // Si prefieres una lista vertical simple, usa:
        // recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.setAdapter(userAdapter);

        fetchUsers();
    }

    private void fetchUsers() {
        RandomUserApiService apiService = RetrofitClient.getApiService();
        Call<ApiResponse> call = apiService.getUsers(20); // Solicita 20 usuarios

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    userList.clear(); // Limpia la lista existente
                    userList.addAll(response.body().getResults()); // Agrega los nuevos usuarios
                    userAdapter.notifyDataSetChanged(); // Notifica al adaptador que los datos han cambiado
                } else {
                    Toast.makeText(MainActivity.this, "Error: " + response.message(), Toast.LENGTH_SHORT).show();
                    Log.e("MainActivity", "Error en la respuesta: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Fallo al cargar usuarios: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("MainActivity", "Fallo en la conexión: " + t.getMessage(), t);
            }
        });
    }
}