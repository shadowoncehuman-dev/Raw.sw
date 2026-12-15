package defpackage;

import android.net.Uri;
import expo.modules.kotlin.types.Either;
import expo.modules.speech.SpeechOptions;
import expo.modules.splashscreen.SplashScreenOptions;
import expo.modules.updates.UpdatesModule;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import expo.modules.video.SurfaceVideoView;
import expo.modules.video.TextureVideoView;
import expo.modules.video.VideoThumbnail;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.PlayerBuilderOptions;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoThumbnailOptions;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iu6 implements pj2 {
    public final /* synthetic */ int x;
    public static final iu6 y = new iu6(0);
    public static final iu6 z = new iu6(1);
    public static final iu6 A = new iu6(2);
    public static final iu6 B = new iu6(3);
    public static final iu6 C = new iu6(4);
    public static final iu6 D = new iu6(5);
    public static final iu6 E = new iu6(6);
    public static final iu6 F = new iu6(7);
    public static final iu6 G = new iu6(8);
    public static final iu6 H = new iu6(9);
    public static final iu6 I = new iu6(10);
    public static final iu6 J = new iu6(11);
    public static final iu6 K = new iu6(12);
    public static final iu6 L = new iu6(13);
    public static final iu6 M = new iu6(14);
    public static final iu6 N = new iu6(15);
    public static final iu6 O = new iu6(16);
    public static final iu6 P = new iu6(17);
    public static final iu6 Q = new iu6(18);
    public static final iu6 R = new iu6(19);
    public static final iu6 S = new iu6(20);
    public static final iu6 T = new iu6(21);
    public static final iu6 U = new iu6(22);
    public static final iu6 V = new iu6(23);
    public static final iu6 W = new iu6(24);
    public static final iu6 X = new iu6(25);
    public static final iu6 Y = new iu6(26);
    public static final iu6 Z = new iu6(27);
    public static final iu6 a0 = new iu6(28);
    public static final iu6 b0 = new iu6(29);

    public /* synthetic */ iu6(int i) {
        this.x = i;
    }

    public final Object invoke() {
        p07 p07VarE;
        int i = this.x;
        Class cls = Long.TYPE;
        switch (i) {
            case 0:
                return iz5.d(String.class);
            case 1:
                return iz5.d(SpeechOptions.class);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return iz5.d(SplashScreenOptions.class);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                fy2 fy2Var = eo7.b;
                if (fy2Var != null && (p07VarE = fy2Var.e()) != null) {
                    p07VarE.y = null;
                }
                return Unit.INSTANCE;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return iz5.b(ReloadScreenOptions.class);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return iz5.b(ReloadScreenOptions.class);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return iz5.d(String.class);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return iz5.b(String.class);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return iz5.d(cls);
            case 9:
                return iz5.b(UpdatesModule.UpdatesConfigurationOverrideParam.class);
            case 10:
                lk3 lk3Var = lk3.c;
                return iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.d(String.class)));
            case 11:
                return iz5.d(cls);
            case 12:
                return iz5.d(VideoPlayer.class);
            case 13:
                return iz5.d(SurfaceVideoView.class);
            case 14:
                return iz5.d(TextureVideoView.class);
            case 15:
                return iz5.d(SurfaceVideoView.class);
            case 16:
                return iz5.d(SurfaceVideoView.class);
            case 17:
                return iz5.d(SurfaceVideoView.class);
            case 18:
                return iz5.d(VideoPlayer.class);
            case 19:
                lk3 lk3Var2 = lk3.c;
                return iz5.c(Either.class, ek8.s(iz5.d(Uri.class)), ek8.s(iz5.d(VideoSource.class)));
            case 20:
                return iz5.d(VideoThumbnail.class);
            case 21:
                return iz5.b(VideoSource.class);
            case 22:
                return iz5.b(Boolean.class);
            case 23:
                return iz5.b(PlayerBuilderOptions.class);
            case 24:
                return iz5.d(VideoPlayer.class);
            case 25:
                lk3 lk3Var3 = lk3.c;
                return iz5.e(List.class, ek8.s(iz5.d(yn1.class)));
            case 26:
                return iz5.b(VideoThumbnailOptions.class);
            case 27:
                return iz5.d(VideoPlayer.class);
            case 28:
                return iz5.d(VideoPlayer.class);
            default:
                return iz5.d(VideoPlayer.class);
        }
    }
}
