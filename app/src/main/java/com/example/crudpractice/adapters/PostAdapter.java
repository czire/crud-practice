package com.example.crudpractice.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crudpractice.R;
import com.example.crudpractice.data.model.Post;
import com.example.crudpractice.data.repositories.PostRepo;
import com.example.crudpractice.databinding.LayoutPostFormBinding;
import com.example.crudpractice.databinding.LayoutPostItemBinding;
import com.example.crudpractice.utils.Utils;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.ViewHolder> {
    private final List<Post> masterList;
    private final List<Post> dataset;
    private final Mode mode;

    public PostAdapter(List<Post> dataset, Mode mode) {
        this.dataset = new ArrayList<>(dataset);
        this.masterList = new ArrayList<>(dataset);
        this.mode = mode;
    }

    // Implemented filter
    public void filter(String query, String category) {
        String queryLowered = query.toLowerCase();
        List<Post> filtered = new ArrayList<>();

        for (Post post : masterList) {
            boolean matchQuery = query.isEmpty() || post.getTitle().toLowerCase().contains(queryLowered);
            boolean matchCat = category.equalsIgnoreCase("all") || post.getCategory().equalsIgnoreCase(category);

            if (matchCat && matchQuery) filtered.add(post);
        }

        // only change what's visible to user
        dataset.clear();
        dataset.addAll(filtered);
        notifyDataSetChanged();
    }

    public void updateDataset(List<Post> newList) {
        dataset.clear();
        masterList.clear();

        dataset.addAll(newList);
        masterList.addAll(newList);

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutPostItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Post post = dataset.get(position);

        holder.binding.tvTitle.setText(post.getTitle());
        holder.binding.tvDesc.setText(post.getDescription());
        holder.binding.tvCategory.setText(post.getCategory());

        // check state
        if (mode == Mode.MANAGE) {
            // Allow edit/delete
            holder.binding.btnAction.setIconResource(R.drawable.baseline_edit_24);

            // handle edit
            holder.binding.btnAction.setOnClickListener(v -> {
                LayoutPostFormBinding editForm = LayoutPostFormBinding.inflate(LayoutInflater.from(v.getContext()));
                AlertDialog editDialog = new MaterialAlertDialogBuilder(v.getContext())
                        .setView(editForm.getRoot())
                        .create();

                editForm.tvFormTitle.setText("Edit Post");
                editForm.btnAction.setText("Save changes");
                setupEditDropdown(v.getContext(), editForm, post.getCategory());

                // setup fields
                editForm.etTitle.setText(post.getTitle());
                editForm.etDescription.setText(post.getDescription());
                editForm.actvCategory.setText(post.getCategory());

                // edit button action
                editForm.btnAction.setOnClickListener(view -> {
                    // validate
                    boolean isValid = Utils.validateField(editForm.tilTitle)
                            & Utils.validateField(editForm.tilDescription);

                    if (!isValid) return;

                    // get input
                    String title = Utils.getText(editForm.etTitle);
                    String description = Utils.getText(editForm.etDescription);
                    String category = editForm.actvCategory.getText().toString();

                    // update post
                    post.setTitle(title);
                    post.setDescription(description);
                    post.setCategory(category);

                    // Replaced with real repository/data
                    PostRepo.updatePost(post);
                    Utils.toast(v.getContext(), "Post Updated!");
                    updateDataset(PostRepo.getAllPost());
                    editDialog.dismiss();
                });
                // cancel button action
                editForm.btnCancel.setOnClickListener(view -> editDialog.dismiss());
                editDialog.show();
            });
            // handle delete
            holder.binding.card.setOnLongClickListener(v -> {
                new MaterialAlertDialogBuilder(v.getContext())
                        .setTitle("Confirm Deletion")
                        .setMessage("Are you sure you want to delete this post? This action cannot be undone.")
                        .setPositiveButton("Confirm", (d, w) -> {

                            // Changed to real repository
                            PostRepo.deletePost(post.getId());
                            Utils.toast(v.getContext(), "Post Deleted!");
                            updateDataset(PostRepo.getAllPost());
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
                return true;
            });
        } else {
            // Only allow bookmark
            holder.binding.btnAction.setIconResource(R.drawable.baseline_bookmark_border_24);
            holder.binding.btnAction.setOnClickListener(v -> {
                // TODO: Implement bookmark
            });
        }

    }

    private void setupEditDropdown(Context context, LayoutPostFormBinding editForm, String initialValue) {
        String[] categories = context.getResources().getStringArray(R.array.categories_input);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_list_item_1, categories);
        editForm.actvCategory.setAdapter(adapter);
        editForm.actvCategory.setText(initialValue, false);
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }

    public enum Mode {NORMAL, MANAGE}

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public LayoutPostItemBinding binding;

        public ViewHolder(LayoutPostItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
