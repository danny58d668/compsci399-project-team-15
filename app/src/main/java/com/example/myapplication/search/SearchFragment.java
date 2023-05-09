package com.example.myapplication.search;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.createPostActivity;
import com.example.myapplication.databinding.FragmentSearchBinding;
import com.example.myapplication.search.SearchViewModel;
import com.example.myapplication.App;
public class SearchFragment extends Fragment {

    private FragmentSearchBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        SearchViewModel searchViewModel =
                new ViewModelProvider(this).get(SearchViewModel.class);
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        Button course_list = view.findViewById(R.id.test_DB_Course);
        course_list.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("SOMETHING");

                Context context = getContext();
                App course = new App(context);
                course.selectAll(context);
            }
        });

        return root;
    }
    @Override
    public void onDestroyView () {
        super.onDestroyView();
        binding = null;
    }
}