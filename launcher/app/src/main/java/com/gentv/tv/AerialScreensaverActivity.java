package com.gentv.tv;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.os.Build;
import android.os.Bundle;

/** Home's aerial screensaver: full-screen videos with the time and place shown briefly on entry. */
public final class AerialScreensaverActivity extends ScreensaverActivity {
    private AerialPlayer player;
    private ScreensaverInfo info;
    private static android.graphics.Bitmap entryFrame;

    static void setEntryFrame(android.graphics.Bitmap frame) { entryFrame = frame; }

    @Override protected void onCreate(Bundle state) {
        if (Build.VERSION.SDK_INT < 26) setTheme(R.style.Theme_GenTV_Screensaver_Opaque);
        super.onCreate(state);
    }

    @Override void createScene(FrameLayout root) {
        ImageView fallback = new ImageView(this);
        fallback.setScaleType(ImageView.ScaleType.CENTER_CROP);
        // Hold the actual desktop frame until the first aerial frame can fade over it.
        android.graphics.Bitmap entry = entryFrame;
        fallback.setImageBitmap(entry);
        if (entry == null) {
            // API 17–25 cannot snapshot Home with PixelCopy. Show a real wallpaper while the first
            // multi-minute video download runs, then replace the bundled still with the current one.
            try (java.io.InputStream input = getAssets().open("wallpaper_default_preview.jpg")) {
                fallback.setImageBitmap(android.graphics.BitmapFactory.decodeStream(input));
            } catch (java.io.IOException ignored) { }
        }
        entryFrame = null;
        fallback.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        root.addView(fallback, new FrameLayout.LayoutParams(-1, -1));
        player = new AerialPlayer(this, root, fallback);
        info = new ScreensaverInfo(this);
        root.addView(info, new FrameLayout.LayoutParams(-1, -1));
        player.setListener(info);
        if (entry == null) WallpaperThumbnail.load(this, fallback::setImageBitmap);
    }

    @Override void startScene() { player.start(); }
    @Override void pauseScene() { player.pause(); }
    @Override protected void onPause() { info.stop(); super.onPause(); }
    // onStop can precede the window animation's final frame. Keep the paused video
    // surface intact until destruction instead of replacing it with the entry image.
    @Override protected void onDestroy() { player.close(); super.onDestroy(); }
}
