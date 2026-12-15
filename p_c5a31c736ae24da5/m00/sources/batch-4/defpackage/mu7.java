package defpackage;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.types.Either;
import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.PlayerBuilderOptions;
import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.VideoSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mu7 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ su7 y;

    public /* synthetic */ mu7(su7 su7Var, int i) {
        this.x = i;
        this.y = su7Var;
    }

    public final Object invoke(Object obj) throws vv1 {
        Context applicationContext;
        int i = this.x;
        su7 su7Var = this.y;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                vv7 vv7Var = VideoView.Companion;
                Activity activityI = su7Var.getAppContext().i();
                vv7Var.getClass();
                return Boolean.valueOf(vv7.a(activityI));
            case 1:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                PlayerBuilderOptions playerBuilderOptions = (PlayerBuilderOptions) objArr[2];
                VideoSource videoSource = (VideoSource) obj2;
                ReactApplicationContext reactApplicationContextF = su7Var.getAppContext().b.f();
                if (reactApplicationContextF == null || (applicationContext = reactApplicationContextF.getApplicationContext()) == null) {
                    of7.o();
                    return null;
                }
                VideoPlayer videoPlayer = new VideoPlayer(applicationContext, su7Var.getAppContext(), videoSource, playerBuilderOptions);
                qj8.q(su7Var.getAppContext().h, null, null, new lo(videoPlayer, null, 3), 3);
                return videoPlayer;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return qj8.q(su7Var.getAppContext().h, null, null, new ku7((VideoPlayer) objArr2[0], ((Number) objArr2[1]).doubleValue(), null, 0), 3);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                return qj8.q(su7Var.getAppContext().h, null, null, new lo((VideoPlayer) objArr3[0], null, 9), 3);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                return qj8.q(su7Var.getAppContext().h, null, null, new lo((VideoPlayer) objArr4[0], null, 7), 3);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                return qj8.q(su7Var.getAppContext().h, null, null, new lo((VideoPlayer) objArr5[0], null, 8), 3);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                su7Var.a((VideoPlayer) objArr6[0], (Either) objArr6[1], null);
                return Unit.INSTANCE;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                return (Float) qj8.y(su7Var.getAppContext().h.x, new lo((VideoPlayer) objArr7[0], null, 4));
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                Boolean bool = (Boolean) qj8.y(su7Var.getAppContext().h.x, new lo((VideoPlayer) objArr8[0], null, 5));
                bool.getClass();
                return bool;
            case 9:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                return Double.valueOf(((Number) qj8.y(su7Var.getAppContext().h.x, new lo((VideoPlayer) objArr9[0], null, 6))).doubleValue());
            case 10:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                return Float.valueOf(((Number) qj8.y(su7Var.getAppContext().h.x, new lo((VideoPlayer) objArr10[0], null, 10))).floatValue());
            case 11:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                return (Long) qj8.y(su7Var.getAppContext().h.x, new lo((VideoPlayer) objArr11[0], null, 11));
            case 12:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                qj8.q(su7Var.getAppContext().h, null, null, new li((VideoPlayer) objArr12[0], (SubtitleTrack) objArr12[1], null, 27), 3);
                return Unit.INSTANCE;
            case 13:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                qj8.q(su7Var.getAppContext().h, null, null, new li((VideoPlayer) objArr13[0], (AudioTrack) objArr13[1], null, 28), 3);
                return Unit.INSTANCE;
            case 14:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                Object obj4 = objArr14[0];
                Object obj5 = objArr14[1];
                if (obj5 != null) {
                    qj8.q(su7Var.getAppContext().h, null, null, new ju7((VideoPlayer) obj4, ((Boolean) obj5).booleanValue(), null, 0), 3);
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Boolean");
                return null;
            default:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                Object obj6 = objArr15[0];
                Object obj7 = objArr15[1];
                if (obj7 != null) {
                    qj8.q(su7Var.getAppContext().h, null, null, new ku7((VideoPlayer) obj6, ((Double) obj7).doubleValue(), null, 1), 3);
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Double");
                return null;
        }
    }
}
