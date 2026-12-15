package defpackage;

import android.util.Log;
import android.view.View;
import expo.modules.video.VideoThumbnail;
import expo.modules.video.VideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.BufferOptions;
import expo.modules.video.records.ScrubbingModeOptions;
import expo.modules.video.records.SeekTolerance;
import expo.modules.video.records.VideoSize;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qu7 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ qu7(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) throws s35, wd4 {
        nt0 nt0Var;
        nt0 nt0Var2;
        nt0 nt0Var3;
        nt0 nt0Var4;
        nt0 nt0Var5;
        mh mhVarU0;
        lx3 lx3VarF;
        switch (this.x) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                if (obj3 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                }
                VideoPlayer videoPlayer = (VideoPlayer) obj2;
                videoPlayer.R = ((Boolean) obj3).booleanValue();
                mh mhVarU1 = videoPlayer.u0();
                if (mhVarU1 != null && (nt0Var = mhVarU1.h) != null) {
                    qj8.q(nt0Var, null, null, new lo(videoPlayer, null, 15), 3);
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj4 = objArr2[0];
                Object obj5 = objArr2[1];
                if (obj5 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                }
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                VideoPlayer videoPlayer2 = (VideoPlayer) obj4;
                videoPlayer2.S = zBooleanValue;
                mh mhVarU2 = videoPlayer2.u0();
                if (mhVarU2 != null && (nt0Var2 = mhVarU2.h) != null) {
                    qj8.q(nt0Var2, null, null, new ju7(videoPlayer2, zBooleanValue, null, 2), 3);
                }
                return Unit.INSTANCE;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj6 = objArr3[0];
                Object obj7 = objArr3[1];
                if (obj7 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                }
                boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                VideoPlayer videoPlayer3 = (VideoPlayer) obj6;
                videoPlayer3.Q = zBooleanValue2;
                if (zBooleanValue2) {
                    videoPlayer3.T0();
                }
                return Unit.INSTANCE;
            case 3:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                Object obj8 = objArr4[0];
                Object obj9 = objArr4[1];
                if (obj9 == null) {
                    of7.p("null cannot be cast to non-null type expo.modules.video.records.BufferOptions");
                    return null;
                }
                BufferOptions bufferOptions = (BufferOptions) obj9;
                VideoPlayer videoPlayer4 = (VideoPlayer) obj8;
                videoPlayer4.getClass();
                videoPlayer4.Y = bufferOptions;
                dv7 dv7Var = videoPlayer4.C;
                dv7Var.getClass();
                Double preferredForwardBufferDuration = bufferOptions.getPreferredForwardBufferDuration();
                long jDoubleValue = preferredForwardBufferDuration != null ? (long) (preferredForwardBufferDuration.doubleValue() * 1000.0d) : 50000L;
                dv7Var.b = sq7.O(jDoubleValue);
                dv7Var.c = sq7.O(jDoubleValue);
                int maxBufferBytes = bufferOptions.getMaxBufferBytes() == 0 ? -1 : (int) bufferOptions.getMaxBufferBytes();
                dv7Var.f = maxBufferBytes;
                if (maxBufferBytes != -1) {
                    Iterator it = dv7Var.i.values().iterator();
                    while (it.hasNext()) {
                        ((x91) it.next()).b = dv7Var.f;
                    }
                }
                dv7Var.g = bufferOptions.getPrioritizeTimeOverSizeThreshold();
                double minBufferForPlayback = bufferOptions.getMinBufferForPlayback() * 1000.0d;
                long j = dv7Var.c;
                long minBufferForPlayback2 = minBufferForPlayback > ((double) (j / 1000)) ? j / 1000 : (long) (bufferOptions.getMinBufferForPlayback() * 1000.0d);
                dv7Var.d = sq7.O(minBufferForPlayback2);
                dv7Var.e = sq7.O(minBufferForPlayback2);
                dv7Var.m();
                return Unit.INSTANCE;
            case 4:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                Object obj10 = objArr5[0];
                Object obj11 = objArr5[1];
                if (obj11 != null) {
                    ((VideoPlayer) obj10).J.c.a(s73.e[0], Long.valueOf((long) (((Float) obj11).floatValue() * 1000.0f)));
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Float");
                return null;
            case 5:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                Object obj12 = objArr6[0];
                Object obj13 = objArr6[1];
                if (obj13 == null) {
                    of7.p("null cannot be cast to non-null type expo.modules.video.enums.AudioMixingMode");
                    return null;
                }
                AudioMixingMode audioMixingMode = (AudioMixingMode) obj13;
                VideoPlayer videoPlayer5 = (VideoPlayer) obj12;
                videoPlayer5.getClass();
                AudioMixingMode audioMixingMode2 = videoPlayer5.Z;
                videoPlayer5.Z = audioMixingMode;
                videoPlayer5.Q0(new n65(audioMixingMode, audioMixingMode2));
                return Unit.INSTANCE;
            case 6:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                Object obj14 = objArr7[0];
                Object obj15 = objArr7[1];
                if (obj15 != null) {
                    ((VideoPlayer) obj14).W.a(VideoPlayer.j0[4], (Boolean) obj15);
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Boolean");
                return null;
            case 7:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                Object obj16 = objArr8[0];
                Boolean bool = (Boolean) objArr8[1];
                VideoPlayer videoPlayer6 = (VideoPlayer) obj16;
                boolean zBooleanValue3 = bool != null ? bool.booleanValue() : true;
                cj2 cj2Var = videoPlayer6.g0;
                wj3 wj3Var = VideoPlayer.j0[6];
                cj2Var.getClass();
                wj3Var.getClass();
                mh mhVar = (mh) cj2Var.z;
                if (zBooleanValue3) {
                    qj8.q(mhVar.h, null, null, new bv7(cj2Var, null, 1), 3);
                } else {
                    qj8.q(mhVar.h, null, null, new bv7(cj2Var, null, 0), 3);
                }
                cj2Var.y = zBooleanValue3;
                return Unit.INSTANCE;
            case 8:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                Object obj17 = objArr9[0];
                SeekTolerance seekTolerance = (SeekTolerance) objArr9[1];
                VideoPlayer videoPlayer7 = (VideoPlayer) obj17;
                if (seekTolerance == null) {
                    seekTolerance = new SeekTolerance(0.0d, 0.0d, 3, null);
                }
                videoPlayer7.getClass();
                videoPlayer7.c0 = seekTolerance;
                mh mhVarU3 = videoPlayer7.u0();
                if (mhVarU3 != null && (nt0Var3 = mhVarU3.h) != null) {
                    qj8.q(nt0Var3, null, null, new lo(videoPlayer7, null, 17), 3);
                }
                return Unit.INSTANCE;
            case 9:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                Object obj18 = objArr10[0];
                ScrubbingModeOptions scrubbingModeOptions = (ScrubbingModeOptions) objArr10[1];
                VideoPlayer videoPlayer8 = (VideoPlayer) obj18;
                if (scrubbingModeOptions == null) {
                    scrubbingModeOptions = new ScrubbingModeOptions(false, false, false, false, false, 31, null);
                }
                videoPlayer8.getClass();
                videoPlayer8.d0 = scrubbingModeOptions;
                mh mhVarU4 = videoPlayer8.u0();
                if (mhVarU4 != null && (nt0Var4 = mhVarU4.h) != null) {
                    qj8.q(nt0Var4, null, null, new lo(videoPlayer8, null, 16), 3);
                }
                return Unit.INSTANCE;
            case 10:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                Object obj19 = objArr11[0];
                Object obj20 = objArr11[1];
                if (obj20 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Float");
                    return null;
                }
                float fFloatValue = ((Float) obj20).floatValue();
                VideoPlayer videoPlayer9 = (VideoPlayer) obj19;
                videoPlayer9.N = fFloatValue;
                videoPlayer9.S0(fFloatValue);
                return Unit.INSTANCE;
            case 11:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                Object obj21 = objArr12[0];
                VideoSize videoSize = (VideoSize) objArr12[1];
                VideoPlayer videoPlayer10 = (VideoPlayer) obj21;
                videoPlayer10.getClass();
                VideoSize videoSize2 = (videoSize == null || videoSize.getWidth() <= 0 || videoSize.getHeight() <= 0) ? null : videoSize;
                if (videoSize != null && videoSize2 == null && (mhVarU0 = videoPlayer10.u0()) != null && (lx3VarF = mhVarU0.f()) != null) {
                    lx3VarF.b(ix3.C, dr0.f(videoSize.getWidth(), "[expo-video] Ignoring invalid `maxResolution` (", videoSize.getHeight(), "x", "): `width` and `height` must both be greater than zero. Clearing the resolution limit."), null);
                }
                videoPlayer10.f0 = videoSize2;
                mh mhVarU5 = videoPlayer10.u0();
                if (mhVarU5 != null && (nt0Var5 = mhVarU5.h) != null) {
                    qj8.q(nt0Var5, null, null, new xu7(videoPlayer10, videoSize2, null, 1), 3);
                }
                return Unit.INSTANCE;
            case 12:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                return Integer.valueOf(((VideoThumbnail) objArr13[0]).D);
            case 13:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                return Integer.valueOf(((VideoThumbnail) objArr14[0]).E);
            case 14:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                return new yn1(((VideoThumbnail) objArr15[0]).B);
            case 15:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                return new yn1(((VideoThumbnail) objArr16[0]).C);
            case 16:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                ((VideoView) objArr17[0]).enterFullscreen();
                return Unit.INSTANCE;
            case 17:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                VideoView videoView = (VideoView) objArr18[0];
                gu7 gu7Var = gu7.a;
                gu7.b(videoView.getVideoViewId());
                return Unit.INSTANCE;
            case 18:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                try {
                    ((VideoView) objArr19[0]).enterPictureInPicture();
                    return Unit.INSTANCE;
                } catch (IllegalStateException unused) {
                    Log.e("ExpoVideo", "Current activity does not support picture-in-picture. Make sure you have configured the `expo-video` config plugin correctly.");
                    throw new s35();
                }
            case 19:
                View view = (View) obj;
                view.getClass();
                gu7 gu7Var2 = gu7.a;
                gu7.e((VideoView) view);
                return Unit.INSTANCE;
            case 20:
                View view2 = (View) obj;
                view2.getClass();
                VideoView videoView2 = (VideoView) view2;
                if (videoView2.getPlayerView().getUseController() != videoView2.getUseNativeControls()) {
                    videoView2.getPlayerView().setUseController(videoView2.getUseNativeControls());
                }
                return Unit.INSTANCE;
            default:
                ((Object[]) obj).getClass();
                throw new wd4("Method `stopPictureInPicture` is not supported on Android", null);
        }
    }
}
