package com.example.myapplication.dashboard;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.search.PostTModel;
import com.example.myapplication.search.RecyclerViewInterface;

import java.util.ArrayList;

public class Post_Dash_RecyclerViewAdapter extends RecyclerView.Adapter<Post_Dash_RecyclerViewAdapter.MyViewHolder> {
    private final RecyclerViewInterface recyclerViewInterface;
    Context context;
    ArrayList<PostTModel> postTModels;
    public Post_Dash_RecyclerViewAdapter(Context context, ArrayList<PostTModel> postTModels, RecyclerViewInterface recyclerViewInterface){
        this.recyclerViewInterface = recyclerViewInterface;
        this.context= context;
        this.postTModels=postTModels;
    }
    @NonNull
    @Override
    public Post_Dash_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.dash_row_item, parent, false);
        return new Post_Dash_RecyclerViewAdapter.MyViewHolder(view, recyclerViewInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull Post_Dash_RecyclerViewAdapter.MyViewHolder holder, int position) {
        holder.tvNam.setText("Course Name: "+postTModels.get(position).getName());
        holder.tvDesc.setText("Description: " + postTModels.get(position).getDesc());
        if (postTModels.get(position).getRole() != null && postTModels.get(position).getRole().equals("1")) {
            //holder.tvRole.setText("Posted by: Tutor");
            holder.img.setImageResource(R.drawable.icons8_training_64);
        }else{
           // holder.tvRole.setText("Posted by: Student");
            holder.img.setImageResource(R.drawable.icons8_student_64);
        }
    }

    @Override
    public int getItemCount() {
        return postTModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
        ImageView img;
        TextView tvNam, tvDesc, tvLoc, tvRole, tvTime;;
        public MyViewHolder(@NonNull View itemView, RecyclerViewInterface recyclerViewInterface) {
            super(itemView);

            img = itemView.findViewById(R.id.dimg);
            tvNam = itemView.findViewById(R.id.dnam);
            tvDesc = itemView.findViewById(R.id.ddes);
            tvLoc = itemView.findViewById(R.id.dloc);
            tvLoc.setVisibility(View.GONE);
            tvRole = itemView.findViewById(R.id.drole);
            tvRole.setVisibility(View.GONE);
            tvTime = itemView.findViewById(R.id.dtime);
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

