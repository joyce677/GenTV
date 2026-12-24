package com.gentv.tv;

/** Keep synchronous TextureView readback off older TV graphics drivers. */
final class VideoWallpaperFramePolicy {
    private static final int MIN_SAFE_TEXTURE_READBACK_API = 26;

    private VideoWallpaperFramePolicy() { }

    static boolean canCaptureTextureFrame(int sdk) { return sdk >= MIN_SAFE_TEXTURE_READBACK_API; }
}
