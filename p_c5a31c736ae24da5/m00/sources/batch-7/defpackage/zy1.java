package defpackage;

import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.records.ContentPosition;
import expo.modules.image.records.ImageTransition;
import expo.modules.video.VideoView;
import expo.modules.video.enums.ContentFit;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.ButtonOptions;
import expo.modules.video.records.FullscreenOptions;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zy1 implements Function2 {
    public final /* synthetic */ int x;
    public static final zy1 y = new zy1(0);
    public static final zy1 z = new zy1(1);
    public static final zy1 A = new zy1(2);
    public static final zy1 B = new zy1(3);
    public static final zy1 C = new zy1(4);
    public static final zy1 D = new zy1(5);
    public static final zy1 E = new zy1(6);
    public static final zy1 F = new zy1(7);
    public static final zy1 G = new zy1(8);
    public static final zy1 H = new zy1(9);
    public static final zy1 I = new zy1(10);
    public static final zy1 J = new zy1(11);
    public static final zy1 K = new zy1(12);
    public static final zy1 L = new zy1(13);
    public static final zy1 M = new zy1(14);
    public static final zy1 N = new zy1(15);
    public static final zy1 O = new zy1(16);
    public static final zy1 P = new zy1(17);
    public static final zy1 Q = new zy1(18);
    public static final zy1 R = new zy1(19);
    public static final zy1 S = new zy1(20);
    public static final zy1 T = new zy1(21);
    public static final zy1 U = new zy1(22);
    public static final zy1 V = new zy1(23);
    public static final zy1 W = new zy1(24);
    public static final zy1 X = new zy1(25);
    public static final zy1 Y = new zy1(26);
    public static final zy1 Z = new zy1(27);
    public static final zy1 a0 = new zy1(28);
    public static final zy1 b0 = new zy1(29);

    public /* synthetic */ zy1(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.x) {
            case 0:
                ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) obj;
                ContentPosition contentPositionAccess$getCenter$cp = (ContentPosition) obj2;
                expoImageViewWrapper.getClass();
                if (contentPositionAccess$getCenter$cp == null) {
                    ContentPosition.Companion.getClass();
                    contentPositionAccess$getCenter$cp = ContentPosition.access$getCenter$cp();
                }
                expoImageViewWrapper.setContentPosition$expo_image_release(contentPositionAccess$getCenter$cp);
                return Unit.INSTANCE;
            case 1:
                ExpoImageViewWrapper expoImageViewWrapper2 = (ExpoImageViewWrapper) obj;
                Integer num = (Integer) obj2;
                expoImageViewWrapper2.getClass();
                if (num == null || num.intValue() <= 0) {
                    num = null;
                }
                expoImageViewWrapper2.setBlurRadius$expo_image_release(num);
                return Unit.INSTANCE;
            case 2:
                ExpoImageViewWrapper expoImageViewWrapper3 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper3.getClass();
                expoImageViewWrapper3.setTransition$expo_image_release((ImageTransition) obj2);
                return Unit.INSTANCE;
            case 3:
                ExpoImageViewWrapper expoImageViewWrapper4 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper4.getClass();
                expoImageViewWrapper4.setTintColor$expo_image_release((Integer) obj2);
                return Unit.INSTANCE;
            case 4:
                ExpoImageViewWrapper expoImageViewWrapper5 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper5.getClass();
                expoImageViewWrapper5.setSvgVariables$expo_image_release((Map) obj2);
                return Unit.INSTANCE;
            case 5:
                ExpoImageViewWrapper expoImageViewWrapper6 = (ExpoImageViewWrapper) obj;
                List list = (List) obj2;
                expoImageViewWrapper6.getClass();
                if (list == null) {
                    list = dr1.x;
                }
                expoImageViewWrapper6.setPlaceholders$expo_image_release(list);
                return Unit.INSTANCE;
            case 6:
                IOException iOException = (IOException) obj2;
                ((File) obj).getClass();
                iOException.getClass();
                throw iOException;
            case 7:
                ea4 ea4Var = (ea4) obj;
                if5 if5Var = (if5) obj2;
                HashSet hashSet = uh3.A;
                ea4Var.getClass();
                if5Var.getClass();
                return ea4Var.f(if5Var, true);
            case 8:
                ea4 ea4Var2 = (ea4) obj;
                if5 if5Var2 = (if5) obj2;
                int i = dj3.A;
                ea4Var2.getClass();
                if5Var2.getClass();
                return ea4Var2.f(if5Var2, true);
            case 9:
                ur3 ur3Var = (ur3) obj;
                int[] iArr = (int[]) obj2;
                ur3Var.getClass();
                iArr.getClass();
                ur3Var.setColors(iArr);
                return Unit.INSTANCE;
            case 10:
                ur3 ur3Var2 = (ur3) obj;
                float[] fArr = (float[]) obj2;
                ur3Var2.getClass();
                if (fArr != null) {
                    ur3Var2.setLocations(fArr);
                }
                return Unit.INSTANCE;
            case 11:
                ur3 ur3Var3 = (ur3) obj;
                Pair pair = (Pair) obj2;
                ur3Var3.getClass();
                ur3Var3.B = new float[]{pair != null ? ((Number) pair.x).floatValue() : 0.5f, pair != null ? ((Number) pair.y).floatValue() : 0.0f};
                ur3Var3.a();
                return Unit.INSTANCE;
            case 12:
                ur3 ur3Var4 = (ur3) obj;
                Pair pair2 = (Pair) obj2;
                ur3Var4.getClass();
                ur3Var4.C = new float[]{pair2 != null ? ((Number) pair2.x).floatValue() : 0.5f, pair2 != null ? ((Number) pair2.y).floatValue() : 1.0f};
                ur3Var4.a();
                return Unit.INSTANCE;
            case 13:
                ur3 ur3Var5 = (ur3) obj;
                float[] fArr2 = (float[]) obj2;
                ur3Var5.getClass();
                if (fArr2 == null) {
                    fArr2 = new float[8];
                    for (int i2 = 0; i2 < 8; i2++) {
                        fArr2[i2] = 0.0f;
                    }
                }
                ur3Var5.setBorderRadii(fArr2);
                return Unit.INSTANCE;
            case 14:
                ur3 ur3Var6 = (ur3) obj;
                Boolean bool = (Boolean) obj2;
                ur3Var6.getClass();
                ur3Var6.setDither(bool != null ? bool.booleanValue() : true);
                return Unit.INSTANCE;
            case 15:
                VideoView videoView = (VideoView) obj;
                videoView.getClass();
                videoView.setVideoPlayer((VideoPlayer) obj2);
                return Unit.INSTANCE;
            case 16:
                VideoView videoView2 = (VideoView) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                videoView2.getClass();
                videoView2.setUseNativeControls(zBooleanValue);
                return Unit.INSTANCE;
            case 17:
                VideoView videoView3 = (VideoView) obj;
                ContentFit contentFit = (ContentFit) obj2;
                videoView3.getClass();
                contentFit.getClass();
                videoView3.setContentFit(contentFit);
                return Unit.INSTANCE;
            case 18:
                VideoView videoView4 = (VideoView) obj;
                Boolean bool2 = (Boolean) obj2;
                videoView4.getClass();
                videoView4.setAutoEnterPiP(bool2 != null ? bool2.booleanValue() : false);
                return Unit.INSTANCE;
            case 19:
                VideoView videoView5 = (VideoView) obj;
                FullscreenOptions fullscreenOptions = (FullscreenOptions) obj2;
                videoView5.getClass();
                if (fullscreenOptions != null) {
                    videoView5.setFullscreenOptions(fullscreenOptions);
                }
                return Unit.INSTANCE;
            case 20:
                VideoView videoView6 = (VideoView) obj;
                Boolean bool3 = (Boolean) obj2;
                videoView6.getClass();
                videoView6.setRequiresLinearPlayback(bool3 != null ? bool3.booleanValue() : false);
                return Unit.INSTANCE;
            case 21:
                VideoView videoView7 = (VideoView) obj;
                ButtonOptions buttonOptions = (ButtonOptions) obj2;
                videoView7.getClass();
                if (buttonOptions == null) {
                    buttonOptions = new ButtonOptions(false, false, false, false, null, false, false, false, 255, null);
                }
                videoView7.setButtonOptions(buttonOptions);
                return Unit.INSTANCE;
            case 22:
                VideoView videoView8 = (VideoView) obj;
                videoView8.getClass();
                videoView8.setUseExoShutter((Boolean) obj2);
                return Unit.INSTANCE;
            case 23:
                VideoView videoView9 = (VideoView) obj;
                Boolean bool4 = (Boolean) obj2;
                videoView9.getClass();
                videoView9.setControllerAutoShow(bool4 != null ? bool4.booleanValue() : true);
                return Unit.INSTANCE;
            case 24:
                VideoView videoView10 = (VideoView) obj;
                videoView10.getClass();
                videoView10.setVideoPlayer((VideoPlayer) obj2);
                return Unit.INSTANCE;
            case 25:
                VideoView videoView11 = (VideoView) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                videoView11.getClass();
                videoView11.setUseNativeControls(zBooleanValue2);
                return Unit.INSTANCE;
            case 26:
                VideoView videoView12 = (VideoView) obj;
                ContentFit contentFit2 = (ContentFit) obj2;
                videoView12.getClass();
                contentFit2.getClass();
                videoView12.setContentFit(contentFit2);
                return Unit.INSTANCE;
            case 27:
                VideoView videoView13 = (VideoView) obj;
                Boolean bool5 = (Boolean) obj2;
                videoView13.getClass();
                videoView13.setAutoEnterPiP(bool5 != null ? bool5.booleanValue() : false);
                return Unit.INSTANCE;
            case 28:
                VideoView videoView14 = (VideoView) obj;
                FullscreenOptions fullscreenOptions2 = (FullscreenOptions) obj2;
                videoView14.getClass();
                if (fullscreenOptions2 != null) {
                    videoView14.setFullscreenOptions(fullscreenOptions2);
                }
                return Unit.INSTANCE;
            default:
                VideoView videoView15 = (VideoView) obj;
                Boolean bool6 = (Boolean) obj2;
                videoView15.getClass();
                videoView15.setRequiresLinearPlayback(bool6 != null ? bool6.booleanValue() : false);
                return Unit.INSTANCE;
        }
    }
}
