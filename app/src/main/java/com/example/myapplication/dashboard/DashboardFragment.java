package com.example.myapplication.dashboard;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.myapplication.R;
import com.example.myapplication.createPostActivity;
import com.example.myapplication.App;
import com.example.myapplication.databinding.FragmentDashboardBinding;
import android.content.Intent;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;
import com.example.myapplication.App.*;
public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;
    private ListView listView;
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        DashboardViewModel dashboardViewModel =
                new ViewModelProvider(this).get(DashboardViewModel.class);
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        Button addPostButton = view.findViewById(R.id.add_post_button);
        ;
        addPostButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getActivity(), createPostActivity.class);
                startActivity(i);
            }
        });

        // Set up post list
        Context context = getContext();
        App course = new App(context);
        ArrayList<ArrayList<String>> selectAll_result = course.get_post(context);
        listView = view.findViewById(R.id.post_list);
        List<String> posts = new ArrayList<>();

        for (int i = 0; i < selectAll_result.size() ; i++) {
            posts.add(selectAll_result.get(i).get(0));
            posts.add(selectAll_result.get(i).get(1));
            posts.add(selectAll_result.get(i).get(2));
            posts.add(selectAll_result.get(i).get(3));
        }

        posts.add("Post 1");
        //display posts
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_list_item_1, posts);
        listView.setAdapter(adapter);

        return view;
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}



