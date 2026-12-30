package com.myweb.storybook;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<MyStory> storyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewStories);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        storyList = new ArrayList<>();
        storyList.add(new MyStory(R.drawable.story1, getString(R.string.story1_title), getString(R.string.story1_author), Story1Activity.class));
        storyList.add(new MyStory(R.drawable.story2, getString(R.string.story2_title), getString(R.string.story2_author), Story2Activity.class));
        // ... add 3..10 similarly:
        // storyList.add(new Story(R.drawable.story3, getString(R.string.story3_title), getString(R.string.story3_author), Story3Activity.class));
        // Repeat until Story10Activity.class

        StoryAdapter adapter = new StoryAdapter(this, storyList);
        recyclerView.setAdapter(adapter);
    }
}
