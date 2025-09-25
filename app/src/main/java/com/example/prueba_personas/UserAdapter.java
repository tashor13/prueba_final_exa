package com.example.prueba_personas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.prueba_personas.model.User;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> userList;

    public UserAdapter(List<User> userList) {
        this.userList = userList;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.textViewName.setText(user.getName().getFullName());
        holder.textViewCountry.setText(user.getLocation().getCountry());
        holder.textViewEmail.setText(user.getEmail());

        Glide.with(holder.itemView.getContext())
                .load(user.getPicture().getLarge()) // O .getMedium() o .getThumbnail()
                .placeholder(R.drawable.ic_launcher_foreground) // Puedes cambiar esto
                .error(R.drawable.ic_launcher_foreground) // Puedes cambiar esto
                .into(holder.imageViewUser);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        CircleImageView imageViewUser;
        TextView textViewName;
        TextView textViewCountry;
        TextView textViewEmail;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewUser = itemView.findViewById(R.id.imageViewUser);
            textViewName = itemView.findViewById(R.id.textViewName);
            textViewCountry = itemView.findViewById(R.id.textViewCountry);
            textViewEmail = itemView.findViewById(R.id.textViewEmail);
        }
    }
}