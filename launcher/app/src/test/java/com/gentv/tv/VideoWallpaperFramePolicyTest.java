package com.gentv.tv;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class VideoWallpaperFramePolicyTest {
    @Test public void synchronousTextureReadbackIsLimitedToAndroidEightAndNewer() {
        assertFalse(VideoWallpaperFramePolicy.canCaptureTextureFrame(17));
        assertFalse(VideoWallpaperFramePolicy.canCaptureTextureFrame(25));
        assertTrue(VideoWallpaperFramePolicy.canCaptureTextureFrame(26));
        assertTrue(VideoWallpaperFramePolicy.canCaptureTextureFrame(34));
    }
}
