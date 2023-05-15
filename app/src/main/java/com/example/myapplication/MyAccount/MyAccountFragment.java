package com.example.myapplication.MyAccount;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.App;
import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentMyAccountBinding;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.textfield.TextInputEditText;
import com.example.myapplication.App;

import java.util.ArrayList;

public class MyAccountFragment extends Fragment {
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;
    TextView name, email;
    TextInputEditText name2;
    TextInputEditText gender;
    TextInputEditText DOB;
    TextView tutorPost;
    TextView studentPost;
    private FragmentMyAccountBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMyAccountBinding.inflate(inflater, container, false);
        View view = inflater.inflate(R.layout.fragment_my_account, container, false);
        name = view.findViewById(R.id.accountName);
        name2 = view.findViewById(R.id.accountName2);
        email = view.findViewById(R.id.accountEmail);
        gender = view.findViewById(R.id.accountGender);
        DOB = view.findViewById(R.id.accountDOB);
        tutorPost = view.findViewById(R.id.accountNumOfTutors);
        studentPost = view.findViewById(R.id.accountNumOfStudents);

        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(requireContext(), gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(requireContext());
        String email2 = acct.getEmail().toString();
        String user_id = email2.substring(0, email2.indexOf("@"));

        Context context = getContext();
        App app = new App(context);
        ArrayList<String> userDetails = app.get_user_details(user_id, context);
        ArrayList<ArrayList<String>> numPosts = app.get_user_post_data(user_id, context);
        tutorPost.setText(numPosts.get(0).get(0));
        studentPost.setText(numPosts.get(1).get(0));

        Log.d("userDetails", userDetails.toString());

        if (acct != null) {
            String personName = acct.getDisplayName();
            String personEmail = acct.getEmail();
            name.setText(personName);
            name2.setText(personName);
            email.setText(personEmail);
            gender.setText(userDetails.get(0));
            DOB.setText(userDetails.get(1));
        }

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}