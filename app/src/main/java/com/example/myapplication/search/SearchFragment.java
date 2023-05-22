package com.example.myapplication.search;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.App;
import com.example.myapplication.IntroPage;
import com.example.myapplication.LogInActivity;
import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentSearchBinding;

import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment implements RecyclerViewInterface {

    private FragmentSearchBinding binding;
    ArrayList<PostTModel> postTModels = new ArrayList<>();
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        SearchViewModel searchViewModel =
                new ViewModelProvider(this).get(SearchViewModel.class);
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        /*Button course_list = view.findViewById(R.id.test_DB_Course);
        course_list.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("SOMETHING");

            }
        });*/

        Context context = getContext();
        App course = new App(context);
        ArrayList<ArrayList<String>> selectAll_result = course.get_post(context);
        System.out.println("Here");
        System.out.println(selectAll_result);
        //listView = view.findViewById(R.id.post_list);
        //List<String> posts = new ArrayList<>();

        setUpList(selectAll_result);


        RecyclerView recyclerView = view.findViewById(R.id.recyclerview);
        // posts.add("Post 1");
        //display posts
       // ArrayAdapter<String> adapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_list_item_1, posts);
        //listView.setAdapter(adapter);

        // set up adapter
        Post_RecyclerViewAdapter adapter = new Post_RecyclerViewAdapter(context, postTModels, this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        return view;
    }

    private void setUpList(ArrayList<ArrayList<String>> selectAll_result) {
        for (int i = 0; i < selectAll_result.size() ; i++) {
           /* posts.add(selectAll_result.get(i).get(0));
            System.out.println(selectAll_result.get(i).get(1));
            posts.add(selectAll_result.get(i).get(1));
            System.out.println(selectAll_result.get(i).get(3));
            posts.add(selectAll_result.get(i).get(2));
            posts.add(selectAll_result.get(i).get(3));*/
            postTModels.add(new PostTModel(selectAll_result.get(i).get(1), selectAll_result.get(i).get(3)));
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

        startActivity(intent);
    }
}