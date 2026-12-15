package defpackage;

import android.util.Log;
import android.view.View;
import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.SubtitleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ou7 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ ou7(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) throws s35 {
        switch (this.x) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                ((VideoView) objArr[0]).enterFullscreen();
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                VideoView videoView = (VideoView) objArr2[0];
                gu7 gu7Var = gu7.a;
                gu7.b(videoView.getVideoViewId());
                return Unit.INSTANCE;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                try {
                    ((VideoView) objArr3[0]).enterPictureInPicture();
                    return Unit.INSTANCE;
                } catch (IllegalStateException unused) {
                    Log.e("ExpoVideo", "Current activity does not support picture-in-picture. Make sure you have configured the `expo-video` config plugin correctly.");
                    throw new s35();
                }
            case 3:
                View view = (View) obj;
                view.getClass();
                gu7 gu7Var2 = gu7.a;
                gu7.e((VideoView) view);
                return Unit.INSTANCE;
            case 4:
                View view2 = (View) obj;
                view2.getClass();
                VideoView videoView2 = (VideoView) view2;
                if (videoView2.getPlayerView().getUseController() != videoView2.getUseNativeControls()) {
                    videoView2.getPlayerView().setUseController(videoView2.getUseNativeControls());
                }
                return Unit.INSTANCE;
            case 5:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                zu7 zu7Var = ((VideoPlayer) objArr4[0]).D;
                w27 w27Var = SubtitleTrack.Companion;
                ue2 ue2Var = zu7Var.A;
                w27Var.getClass();
                return w27.a(ue2Var);
            case 6:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                return ((VideoPlayer) objArr5[0]).E.C;
            case 7:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                zu7 zu7Var2 = ((VideoPlayer) objArr6[0]).E;
                as asVar = AudioTrack.Companion;
                ue2 ue2Var2 = zu7Var2.A;
                asVar.getClass();
                return as.a(ue2Var2);
            case 8:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                return Float.valueOf(((VideoPlayer) objArr7[0]).T);
            case 9:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                wy2 wy2Var = ((VideoPlayer) objArr8[0]).X;
                wj3 wj3Var = VideoPlayer.j0[5];
                wy2Var.getClass();
                wj3Var.getClass();
                return Float.valueOf(((b55) wy2Var.a).a);
            case 10:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                return Boolean.valueOf(((VideoPlayer) objArr9[0]).U);
            case 11:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                return Boolean.valueOf(((VideoPlayer) objArr10[0]).R);
            case 12:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                return Boolean.valueOf(((VideoPlayer) objArr11[0]).S);
            case 13:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                return ((VideoPlayer) objArr12[0]).O;
            case 14:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                return Boolean.valueOf(((VideoPlayer) objArr13[0]).L0());
            case 15:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                return Boolean.valueOf(((VideoPlayer) objArr14[0]).Q);
            case 16:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                return ((VideoPlayer) objArr15[0]).Y;
            case 17:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                return Boolean.FALSE;
            case 18:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                return Double.valueOf(((VideoPlayer) objArr17[0]).J.a() / 1000.0d);
            case 19:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                return ((VideoPlayer) objArr18[0]).Z;
            case 20:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                cj2 cj2Var = ((VideoPlayer) objArr19[0]).g0;
                wj3 wj3Var2 = VideoPlayer.j0[6];
                cj2Var.getClass();
                wj3Var2.getClass();
                return Boolean.valueOf(cj2Var.y);
            case 21:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                return ((VideoPlayer) objArr20[0]).c0;
            case 22:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                return ((VideoPlayer) objArr21[0]).d0;
            case 23:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                return Boolean.valueOf(((VideoPlayer) objArr22[0]).K0());
            case 24:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                return Float.valueOf(((VideoPlayer) objArr23[0]).M0());
            case 25:
                Object[] objArr24 = (Object[]) obj;
                objArr24.getClass();
                return ((VideoPlayer) objArr24[0]).e0;
            case 26:
                Object[] objArr25 = (Object[]) obj;
                objArr25.getClass();
                return ((VideoPlayer) objArr25[0]).b0;
            case 27:
                Object[] objArr26 = (Object[]) obj;
                objArr26.getClass();
                return ((VideoPlayer) objArr26[0]).f0;
            case 28:
                Object[] objArr27 = (Object[]) obj;
                objArr27.getClass();
                return ((VideoPlayer) objArr27[0]).D.C;
            default:
                Object[] objArr28 = (Object[]) obj;
                objArr28.getClass();
                Object obj2 = objArr28[0];
                Object obj3 = objArr28[1];
                if (obj3 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Float");
                    return null;
                }
                float fFloatValue = ((Float) obj3).floatValue();
                VideoPlayer videoPlayer = (VideoPlayer) obj2;
                videoPlayer.X.a(VideoPlayer.j0[5], new b55(fFloatValue, videoPlayer.R ? 1.0f : fFloatValue));
                return Unit.INSTANCE;
        }
    }
}
