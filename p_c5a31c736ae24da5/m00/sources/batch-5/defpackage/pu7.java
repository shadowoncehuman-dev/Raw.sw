package defpackage;

import android.net.Uri;
import expo.modules.kotlin.types.Either;
import expo.modules.video.TextureVideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.ContentFit;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.BufferOptions;
import expo.modules.video.records.FullscreenOptions;
import expo.modules.video.records.ScrubbingModeOptions;
import expo.modules.video.records.SeekTolerance;
import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.VideoSize;
import expo.modules.video.records.VideoSource;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pu7 implements pj2 {
    public final /* synthetic */ int x;
    public static final pu7 y = new pu7(0);
    public static final pu7 z = new pu7(1);
    public static final pu7 A = new pu7(2);
    public static final pu7 B = new pu7(3);
    public static final pu7 C = new pu7(4);
    public static final pu7 D = new pu7(5);
    public static final pu7 E = new pu7(6);
    public static final pu7 F = new pu7(7);
    public static final pu7 G = new pu7(8);
    public static final pu7 H = new pu7(9);
    public static final pu7 I = new pu7(10);
    public static final pu7 J = new pu7(11);
    public static final pu7 K = new pu7(12);
    public static final pu7 L = new pu7(13);
    public static final pu7 M = new pu7(14);
    public static final pu7 N = new pu7(15);
    public static final pu7 O = new pu7(16);
    public static final pu7 P = new pu7(17);
    public static final pu7 Q = new pu7(18);
    public static final pu7 R = new pu7(19);
    public static final pu7 S = new pu7(20);
    public static final pu7 T = new pu7(21);
    public static final pu7 U = new pu7(22);
    public static final pu7 V = new pu7(23);
    public static final pu7 W = new pu7(24);
    public static final pu7 X = new pu7(25);
    public static final pu7 Y = new pu7(26);
    public static final pu7 Z = new pu7(27);
    public static final pu7 a0 = new pu7(28);
    public static final pu7 b0 = new pu7(29);

    public /* synthetic */ pu7(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = this.x;
        Class cls = Double.TYPE;
        Class cls2 = Float.TYPE;
        Class cls3 = Boolean.TYPE;
        switch (i) {
            case 0:
                return iz5.d(VideoPlayer.class);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                lk3 lk3Var = lk3.c;
                return iz5.c(Either.class, ek8.s(iz5.d(Uri.class)), ek8.s(iz5.d(VideoSource.class)));
            case 2:
                return iz5.d(VideoPlayer.class);
            case 3:
                return iz5.d(cls);
            case 4:
                return iz5.b(AudioTrack.class);
            case 5:
                return iz5.d(cls2);
            case 6:
                return iz5.d(cls3);
            case 7:
                return iz5.d(cls3);
            case 8:
                return iz5.d(cls3);
            case 9:
                return iz5.d(cls3);
            case 10:
                return iz5.d(cls3);
            case 11:
                return iz5.d(BufferOptions.class);
            case 12:
                return iz5.d(cls2);
            case 13:
                return iz5.d(AudioMixingMode.class);
            case 14:
                return iz5.b(Boolean.class);
            case 15:
                return iz5.b(SeekTolerance.class);
            case 16:
                return iz5.b(ScrubbingModeOptions.class);
            case 17:
                return iz5.d(cls2);
            case 18:
                return iz5.d(cls);
            case 19:
                return iz5.b(VideoSize.class);
            case 20:
                return iz5.b(SubtitleTrack.class);
            case 21:
                return iz5.d(TextureVideoView.class);
            case 22:
                return iz5.d(TextureVideoView.class);
            case 23:
                return iz5.d(TextureVideoView.class);
            case 24:
                return iz5.b(VideoPlayer.class);
            case 25:
                return iz5.d(cls3);
            case 26:
                return iz5.d(ContentFit.class);
            case 27:
                return iz5.b(Boolean.class);
            case 28:
                return iz5.b(FullscreenOptions.class);
            default:
                return iz5.b(Boolean.class);
        }
    }
}
