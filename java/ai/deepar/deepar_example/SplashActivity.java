package ai.deepar.deepar_example;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        VideoView videoView = findViewById(R.id.videoView);

        // Assumes your file is named 'splash_video.mp4' in res/raw/
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.splash_video;

        videoView.setVideoURI(Uri.parse(videoPath));
        videoView.setOnCompletionListener(mp -> {
            // When video finishes, go to Product Catalog
            startActivity(new Intent(SplashActivity.this, ProductCatalogActivity.class));
            finish();
        });

        videoView.start();
    }
}