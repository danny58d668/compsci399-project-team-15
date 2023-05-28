package com.example.myapplication.search;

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
    private final RecyclerViewInterface recyclerViewInterface;
    Context context;
    ArrayList<PostTModel> postTModels;
    public void setFilterList(ArrayList<PostTModel> filteredList){
        this.postTModels = filteredList;
        notifyDataSetChanged();
    }

    public Post_RecyclerViewAdapter(Context context, ArrayList<PostTModel> postTModels, RecyclerViewInterface recyclerViewInterface){
        this.context = context;
        this.postTModels = postTModels;
        this.recyclerViewInterface = recyclerViewInterface;

    }

    @NonNull
    @Override
    public Post_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // inflating the layout (giving a look to the rows)
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.row_items, parent, false);

        return new Post_RecyclerViewAdapter.MyViewHolder(view, recyclerViewInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull Post_RecyclerViewAdapter.MyViewHolder holder, int position) {
        // assining values to the views we created in the recycler_view_row_layout file
        // based on the position of the recyclerview

        holder.tvName.setText("Course Name: "+postTModels.get(position).getName());
        holder.tvDesc.setText("Description: " + postTModels.get(position).getDesc());
        holder.tvLoc.setText("Location: " + postTModels.get(position).getLoc());
        holder.tvTime.setText(postTModels.get(position).getTime());
        if (postTModels.get(position).getRole() != null && postTModels.get(position).getRole().equals("1")) {
            holder.tvRole.setText("Posted by: Tutor");
            holder.imageView.setImageResource(R.drawable.icons8_training_64);
        }else{
            holder.tvRole.setText("Posted by: Student");
            holder.imageView.setImageResource(R.drawable.icons8_student_64);
        }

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
        TextView tvName, tvDesc, tvLoc, tvRole, tvTime;

        public MyViewHolder(@NonNull View itemView, RecyclerViewInterface recyclerViewInterface) {
            super(itemView);

            imageView = itemView.findViewById(R.id.imageView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDescription);
            tvLoc = itemView.findViewById(R.id.tvLocation);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvTime.setVisibility(View.GONE);

            // attach on click listener to itemview
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(recyclerViewInterface != null){
                        int pos =getAdapterPosition();

                        if(pos != RecyclerView.NO_POSITION){
                            recyclerViewInterface.onRowClick(pos);
                        }
                    }
                }
            });
        }
    }
}
