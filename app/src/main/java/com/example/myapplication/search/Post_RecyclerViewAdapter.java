package com.example.myapplication.search;

import android.content.ContentValues;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;

import java.util.ArrayList;

public class Post_RecyclerViewAdapter extends RecyclerView.Adapter<Post_RecyclerViewAdapter.MyViewHolder> {
    Context context;
    ArrayList<PostTModel> postTModels;

    public Post_RecyclerViewAdapter(Context context, ArrayList<PostTModel> postTModels){
        this.context = context;
        this.postTModels = postTModels;

    }

    @NonNull
    @Override
    public Post_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // inflating the layout (giving a look to the rows)
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.row_items, parent, false);

        return new Post_RecyclerViewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Post_RecyclerViewAdapter.MyViewHolder holder, int position) {
        // assining values to the views we created in the recycler_view_row_layout file
        // based on the position of the recyclerview

        holder.tvName.setText(postTModels.get(position).getName());
        holder.tvDesc.setText(postTModels.get(position).getDesc());
        // set image here

    }

    @Override
    public int getItemCount() {
        // how many items to display
        return postTModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
    // grabbing the views from the recyclerView_layout_rows files
        // Like a oncreate method

        ImageView imageView;
        TextView tvName, tvDesc;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.imageView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDescription);
        }
    }
}
