package com.example.crudpractice;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.crudpractice.adapters.PostAdapter;
import com.example.crudpractice.data.AppDatabase;
import com.example.crudpractice.data.model.Post;
import com.example.crudpractice.data.repositories.PostRepo;
import com.example.crudpractice.databinding.ActivityMainBinding;
import com.example.crudpractice.databinding.LayoutPostFormBinding;
import com.example.crudpractice.utils.Utils;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private final List<Post> mockPostData = new ArrayList<>();
    private ActivityMainBinding binding;
    private PostAdapter postAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        try {
            AppDatabase.init(this);

            setupDropdownFilter();

            // Changed to real data
            postAdapter = new PostAdapter(PostRepo.getAllPost(), PostAdapter.Mode.NORMAL);
            binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
            binding.recyclerView.setAdapter(postAdapter);

            binding.btnAdd.setOnClickListener(v -> {
                // open dialog
                LayoutPostFormBinding addForm = LayoutPostFormBinding.inflate(getLayoutInflater());
                AlertDialog addDialog = new MaterialAlertDialogBuilder(this)
                        .setView(addForm.getRoot())
                        .create();

                addForm.tvFormTitle.setText("Add Post");
                addForm.btnAction.setText("Add");
                setupFormDropdown(addForm);

                // handle add post
                addForm.btnAction.setOnClickListener(view -> {
                    // validate
                    boolean isValid = Utils.validateField(addForm.tilTitle)
                            & Utils.validateField(addForm.tilDescription);

                    if (!isValid) return;

                    // get input
                    String title = Utils.getText(addForm.etTitle);
                    String description = Utils.getText(addForm.etDescription);
                    String category = addForm.actvCategory.getText().toString();

                    // Replaced with real repository/data
                    PostRepo.addPost(new Post(1, title, description, category));
                    Utils.toast(this, "Post Added!");
                    postAdapter.updateDataset(mockPostData);
                    addDialog.dismiss();
                });
                addForm.btnCancel.setOnClickListener(view -> addDialog.dismiss());

                addDialog.show();
            });
            binding.btnGoToManage.setOnClickListener(v -> startActivity(new Intent(this, ManagePostActivity.class)));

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

        } catch (Exception e) {
            Utils.showDebugDialog(this, e);
        }

    }

    private void setupFormDropdown(LayoutPostFormBinding addForm) {
        String[] categories = getResources().getStringArray(R.array.categories_input);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, categories);
        addForm.actvCategory.setAdapter(adapter);
        addForm.actvCategory.setText(categories[0], false);
    }

    private void setupDropdownFilter() {
        String[] categories = getResources().getStringArray(R.array.categories_filter);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, categories);
        binding.actvCategoryFilter.setAdapter(adapter);
        binding.actvCategoryFilter.setText(categories[0], false);
    }
}