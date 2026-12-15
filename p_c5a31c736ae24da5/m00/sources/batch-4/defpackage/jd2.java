package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.fonts.Font;
import android.media.MediaCodecInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class jd2 {
    public static /* synthetic */ Font.Builder e(AssetManager assetManager, String str) {
        return new Font.Builder(assetManager, str);
    }

    public static /* synthetic */ Font.Builder g(File file) {
        return new Font.Builder(file);
    }

    public static /* synthetic */ Font.Builder h(ByteBuffer byteBuffer) {
        return new Font.Builder(byteBuffer);
    }

    public static /* bridge */ /* synthetic */ Font j(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint l() {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint m(int i, int i2, int i3) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, i3);
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint n(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ MediaSession o(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }

    public static /* synthetic */ void r() {
    }
}
