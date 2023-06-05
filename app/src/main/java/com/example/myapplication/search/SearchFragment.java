package com.example.myapplication.search;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.App;
import com.example.myapplication.R;
import com.example.myapplication.createPostActivity;
import com.example.myapplication.databinding.FragmentSearchBinding;

import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment implements RecyclerViewInterface {

    private FragmentSearchBinding binding;
    ArrayList<PostTModel> postTModels = new ArrayList<>();
    Post_RecyclerViewAdapter adapter;
    SearchView searchView;
    @SuppressLint("MissingInflatedId")
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        /*SearchViewModel searchViewModel =
                new ViewModelProvider(this).get(SearchViewModel.class);*/
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        // add post button here
        Button addpost = view.findViewById(R.id.button);
        addpost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), createPostActivity.class);
                startActivity(intent);
            }
        });

        //setup connection
        Context context = getContext();
        App course = new App(context);
        ArrayList<ArrayList<String>> selectAll_result = course.get_post(context);
        System.out.println("Here");
        System.out.println(selectAll_result);

        for (int i = selectAll_result.size()-1; i > 0 ; i--) {
            postTModels.add(new PostTModel(selectAll_result.get(i).get(0), selectAll_result.get(i).get(1),
                    selectAll_result.get(i).get(2), selectAll_result.get(i).get(3), selectAll_result.get(i).get(4), selectAll_result.get(i).get(5), selectAll_result.get(i).get(6)));
           }

        //search bar here
        searchView = view.findViewById(R.id.searchView);
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

        RecyclerView recyclerView = view.findViewById(R.id.recyclerview);
        // posts.add("Post 1");
        //display posts
       // ArrayAdapter<String> adapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_list_item_1, posts);
        //listView.setAdapter(adapter);

        // set up adapter
        adapter = new Post_RecyclerViewAdapter(context, postTModels, this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        return view;
    }

    private void filterList(String newText) {
        List<PostTModel> filteredList = new ArrayList<>();
        for (PostTModel item : postTModels){
            if(item.getName().toLowerCase().contains(newText.toLowerCase()) ||
            item.getDesc().toLowerCase().contains(newText.toLowerCase()) ||
                    item.getLoc().toLowerCase().contains(newText.toLowerCase())){
                filteredList.add(item);
            }
        }
        if(filteredList.isEmpty()){
            Toast.makeText(getContext(), "Sorry, No data found", Toast.LENGTH_SHORT).show();
        }else{
            adapter.setFilterList((ArrayList<PostTModel>) filteredList);
        }
    }

    private void setUpList(ArrayList<ArrayList<String>> selectAll_result) {
        for (int i = 0; i < selectAll_result.size() ; i++) {
            postTModels.add(new PostTModel(selectAll_result.get(i).get(0), selectAll_result.get(i).get(1),
                    selectAll_result.get(i).get(2), selectAll_result.get(i).get(3), selectAll_result.get(i).get(4), selectAll_result.get(i).get(5), selectAll_result.get(i).get(6)));
        }
    }


    @Override
    public void onDestroyView () {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onRowClick(int position) {
        // direct to new activity
        Intent intent = new Intent(getActivity(), ItemDisplayed.class);

        intent.putExtra("Name: ", postTModels.get(position).getName());
        intent.putExtra("Description: ", postTModels.get(position).getDesc());
        intent.putExtra("Location: ", postTModels.get(position).getLoc());
        intent.putExtra("Date&Time: ", postTModels.get(position).getTime());
        intent.putExtra("Posted by: ", postTModels.get(position).getRole());
        intent.putExtra("Post_ID: ", postTModels.get(position).getPost_id());
        intent.putExtra("User_ID: ", postTModels.get(position).getUser_id());
        startActivity(intent);
    }
}