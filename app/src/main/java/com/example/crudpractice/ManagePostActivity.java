package com.example.crudpractice;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.crudpractice.adapters.PostAdapter;
import com.example.crudpractice.data.repositories.PostRepo;
import com.example.crudpractice.databinding.ActivityManagePostBinding;
import com.example.crudpractice.utils.Utils;

public class ManagePostActivity extends AppCompatActivity {

    private ActivityManagePostBinding binding;
    private PostAdapter postAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityManagePostBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // TODO: Change to SessionManager.getCurrentUserId();
        setupDropdownFilter();
        postAdapter = new PostAdapter(PostRepo.getAllUserPost(1), PostAdapter.Mode.MANAGE);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(postAdapter);

        binding.btnBack.setOnClickListener(v -> finish());

        // setup filters
        binding.actvCategoryFilter.setOnItemClickListener((parent, view, pos, id) -> {
            postAdapter.filter(Utils.getText(binding.etSearch), binding.actvCategoryFilter.getText().toString());
        });
        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                postAdapter.filter(charSequence.toString(), binding.actvCategoryFilter.getText().toString());
            }
        });
    }

    private void setupDropdownFilter() {
        String[] categories = getResources().getStringArray(R.array.categories_filter);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, categories);
        binding.actvCategoryFilter.setAdapter(adapter);
        binding.actvCategoryFilter.setText(categories[0], false);
    }
}