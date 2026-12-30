package com.myweb.storybook;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.ViewHolder> {

    private Activity activity;
    private List<MyStory> stories;

    public StoryAdapter(Activity activity, List<MyStory> stories) {
        this.activity = activity;
        this.stories = stories;
    }

    @NonNull
    @Override
    public StoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_story_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StoryAdapter.ViewHolder holder, int position) {
        MyStory s = stories.get(position);
        holder.cardTitle.setText(s.getTitle());
        holder.cardAuthor.setText(s.getAuthor());
        holder.cardImage.setImageResource(s.getImageRes());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)  {
                Intent intent = new Intent(activity, s.getActivityClass());
                activity.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() { return stories.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView cardImage;
        TextView cardTitle, cardAuthor;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardImage = itemView.findViewById(R.id.cardImage);
            cardTitle = itemView.findViewById(R.id.cardTitle);
            cardAuthor = itemView.findViewById(R.id.cardAuthor);
        }
    }
}
