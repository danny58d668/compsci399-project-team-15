package com.example.myapplication.MyAccount;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
    private FragmentMyAccountBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMyAccountBinding.inflate(inflater, container, false);
        View view = inflater.inflate(R.layout.fragment_my_account, container, false);
        name = view.findViewById(R.id.accountName);
        name2 = view.findViewById(R.id.accountName2);
        email = view.findViewById(R.id.accountEmail);
        gender = view.findViewById(R.id.accountGender);

        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(requireContext(), gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(requireContext());
        String email2 = acct.getEmail().toString();
        String user_id = email2.substring(0, email2.indexOf("@"));

        Context context = getContext();
        App app = new App(context);
        ArrayList<String> userDetails = app.get_user_details("doh912", context);
        ArrayList<ArrayList<String>> selectAll_result = app.get_post(context);
        ArrayList<ArrayList<String>> dd = app.get_user_post_data(user_id, context);

        Log.d("results", selectAll_result.toString());

        Log.d("userDetails", userDetails.toString());
        Log.d("dd", dd.toString());
//        String gender = userDetails.get(0);

        if (acct != null) {
            String personName = acct.getDisplayName();
            String personEmail = acct.getEmail();
            name.setText(personName);
            name2.setText(personName);
            email.setText(personEmail);
//            gender.setText(userDetails.get(0));
        }

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}