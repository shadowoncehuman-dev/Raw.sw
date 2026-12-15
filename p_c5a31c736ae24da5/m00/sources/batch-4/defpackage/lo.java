package defpackage;

import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.TimeUpdate;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lo extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoPlayer y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo(VideoPlayer videoPlayer, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = videoPlayer;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                return new lo(videoPlayer, rt0Var, 0);
            case 1:
                return new lo(videoPlayer, rt0Var, 1);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new lo(videoPlayer, rt0Var, 2);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new lo(videoPlayer, rt0Var, 3);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return new lo(videoPlayer, rt0Var, 4);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return new lo(videoPlayer, rt0Var, 5);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return new lo(videoPlayer, rt0Var, 6);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return new lo(videoPlayer, rt0Var, 7);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return new lo(videoPlayer, rt0Var, 8);
            case 9:
                return new lo(videoPlayer, rt0Var, 9);
            case 10:
                return new lo(videoPlayer, rt0Var, 10);
            case 11:
                return new lo(videoPlayer, rt0Var, 11);
            case 12:
                return new lo(videoPlayer, rt0Var, 12);
            case 13:
                return new lo(videoPlayer, rt0Var, 13);
            case 14:
                return new lo(videoPlayer, rt0Var, 14);
            case 15:
                return new lo(videoPlayer, rt0Var, 15);
            case 16:
                return new lo(videoPlayer, rt0Var, 16);
            default:
                return new lo(videoPlayer, rt0Var, 17);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
        }
        return ((lo) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        wx1 wx1Var;
        int i = this.x;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                videoPlayer.S0(videoPlayer.M0() / 2.0f);
                return Unit.INSTANCE;
            case 1:
                tn2.C(obj);
                videoPlayer.F.S(false);
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                tn2.C(obj);
                videoPlayer.S0(videoPlayer.N);
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                tn2.C(obj);
                videoPlayer.O0();
                return Unit.INSTANCE;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                tn2.C(obj);
                return videoPlayer.I0();
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                tn2.C(obj);
                wx1 wx1Var2 = videoPlayer.F;
                wx1Var2.z1();
                return Boolean.valueOf(wx1Var2.I == 1);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                tn2.C(obj);
                return new Double(videoPlayer.G0());
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                tn2.C(obj);
                videoPlayer.F.S(true);
                return Unit.INSTANCE;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                tn2.C(obj);
                videoPlayer.F.S(false);
                return Unit.INSTANCE;
            case 9:
                tn2.C(obj);
                videoPlayer.F.o1(0L);
                videoPlayer.F.S(true);
                return Unit.INSTANCE;
            case 10:
                tn2.C(obj);
                return new Float(videoPlayer.F.Q0() / 1000.0f);
            case 11:
                tn2.C(obj);
                return videoPlayer.H0();
            case 12:
                tn2.C(obj);
                videoPlayer.D.z(false);
                return Unit.INSTANCE;
            case 13:
                tn2.C(obj);
                wx1 wx1Var3 = videoPlayer.F;
                z92 z92Var = videoPlayer.G;
                WeakReference weakReference = z92Var.z;
                VideoPlayer videoPlayer2 = (VideoPlayer) weakReference.get();
                if (videoPlayer2 != null) {
                    videoPlayer2.P0(z92Var);
                }
                VideoPlayer videoPlayer3 = (VideoPlayer) weakReference.get();
                if (videoPlayer3 != null && (wx1Var = videoPlayer3.F) != null) {
                    wx1Var.p0(z92Var);
                }
                z92Var.y = null;
                wx1Var3.p0(videoPlayer.h0);
                wu7 wu7Var = videoPlayer.i0;
                wx1Var3.z1();
                y61 y61Var = wx1Var3.t;
                wu7Var.getClass();
                y61Var.C.e(wu7Var);
                wx1Var3.k1();
                return Unit.INSTANCE;
            case 14:
                tn2.C(obj);
                videoPlayer.Q0(new a75(new TimeUpdate(videoPlayer.F.Q0() / 1000.0d, videoPlayer.I0(), videoPlayer.H0(), videoPlayer.G0())));
                return Unit.INSTANCE;
            case 15:
                tn2.C(obj);
                wy2 wy2Var = videoPlayer.X;
                wj3[] wj3VarArr = VideoPlayer.j0;
                wj3 wj3Var = wj3VarArr[5];
                wy2Var.getClass();
                wj3Var.getClass();
                float f = ((b55) wy2Var.a).a;
                wy2Var.a(wj3VarArr[5], new b55(f, videoPlayer.R ? 1.0f : f));
                return Unit.INSTANCE;
            case 16:
                tn2.C(obj);
                videoPlayer.d0.applyToPlayer(videoPlayer);
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                videoPlayer.c0.applyToPlayer(videoPlayer);
                return Unit.INSTANCE;
        }
    }
}
