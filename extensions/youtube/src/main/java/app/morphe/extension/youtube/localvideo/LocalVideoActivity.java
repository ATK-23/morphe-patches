package app.morphe.extension.youtube.localvideo;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

public final class LocalVideoActivity extends Activity {
    private static final int PICK_VIDEO = 1;

    private VideoView videoView;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);

        videoView = new VideoView(this);
        videoView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));

        MediaController controls = new MediaController(this);
        videoView.setMediaController(controls);
        controls.setAnchorView(videoView);
        setContentView(videoView);

        Uri uri = getIntent().getData();
        if (uri == null) {
            pickVideo();
        } else {
            play(uri);
        }
    }

    private void pickVideo() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("video/*");
        startActivityForResult(intent, PICK_VIDEO);
    }

    private void play(Uri uri) {
        videoView.setVideoURI(uri);
        videoView.setOnPreparedListener(MediaPlayer::start);
        videoView.setOnErrorListener((player, what, extra) -> {
            Toast.makeText(this, "Can't play this video", Toast.LENGTH_LONG).show();
            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_VIDEO && resultCode == RESULT_OK
                && data != null && data.getData() != null) {
            play(data.getData());
        }
    }
}
