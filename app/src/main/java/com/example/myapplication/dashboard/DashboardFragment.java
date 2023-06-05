package com.example.myapplication.dashboard;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.createPostActivity;
import com.example.myapplication.App;
import com.example.myapplication.databinding.FragmentDashboardBinding;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

import com.example.myapplication.search.ItemDisplayed;
import com.example.myapplication.search.PostTModel;
import com.example.myapplication.search.RecyclerViewInterface;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

public class DashboardFragment extends Fragment implements RecyclerViewInterface {

    private FragmentDashboardBinding binding;
    //private ListView listView;
    ArrayList<PostTModel> postTModels = new ArrayList<>();
    Post_Dash_RecyclerViewAdapter adapter;
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;

    TextView noOfPost;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        //View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        Button addPostButton = binding.getRoot().findViewById(R.id.add_post_button);
        addPostButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getActivity(), createPostActivity.class);
                startActivity(i);
            }
        });



        //setup connection
        Context context = getContext();
        App course = new App(context);
        ArrayList<ArrayList<String>> selectAll_result = course.get_post(context);
        System.out.println("Here");
        System.out.println(selectAll_result);
        RecyclerView recyclerView = binding.recyclerview2;
        setUpList(selectAll_result);


        // set up adapter
        adapter = new Post_Dash_RecyclerViewAdapter(context, postTModels, this);
        recyclerView.setAdapter(adapter);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        noOfPost = binding.getRoot().findViewById(R.id.tt);

        String num = String.valueOf(postTModels.size());

        String ff = "Total number of\n your post: ".concat(num);
        noOfPost.setText(ff);
        return root;
    }

    private void setUpList(ArrayList<ArrayList<String>> selectAll_result) {
        postTModels.clear();
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(requireContext(),gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(requireContext());
        String email = acct.getEmail().toString();
        String user_id = email.substring(0,email.indexOf("@"));

        for (int i = 0; i < selectAll_result.size() ; i++) {
            if (selectAll_result.get(i).get(6).equals(user_id)) {
                postTModels.add(new PostTModel(selectAll_result.get(i).get(0), selectAll_result.get(i).get(1),
                        selectAll_result.get(i).get(2), selectAll_result.get(i).get(3), selectAll_result.get(i).get(4), selectAll_result.get(i).get(5), selectAll_result.get(i).get(6)));
            }
        }
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onRowClick(int position) {
        Intent intent = new Intent(getActivity(), ItemDisplayed.class);
        intent.putExtra("Name: ", postTModels.get(position).getName());
        intent.putExtra("Description: ", postTModels.get(position).getDesc());
        intent.putExtra("Location: ", postTModels.get(position).getLoc());
        intent.putExtra("Date&Time: ", postTModels.get(position).getTime());
        intent.putExtra("Posted by: ", postTModels.get(position).getRole());
        intent.putExtra("Post_ID", postTModels.get(position).getPost_id());
        intent.putExtra("User_id", postTModels.get(position).getUser_id());
        startActivity(intent);
    }
}



