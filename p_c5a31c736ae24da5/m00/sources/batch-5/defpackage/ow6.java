package defpackage;

import android.graphics.drawable.Drawable;
import com.testranker.android.R;
import expo.modules.video.FullscreenPlayerActivity;
import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ow6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ow6(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        ky2 ky2Var = ky2.a;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                qw6 qw6Var = (qw6) obj2;
                ly2 ly2Var = (ly2) obj;
                ly2Var.getClass();
                if (!ly2Var.equals(ky2Var)) {
                    if (!(ly2Var instanceof jy2)) {
                        c82.b();
                        return null;
                    }
                    qw6Var.setBackButtonIcon$react_native_screens_release(((jy2) ly2Var).a);
                    if (!qw6Var.g0) {
                        qw6Var.k();
                    }
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Drawable drawable = (Drawable) obj;
                ((sx6) obj2).invoke(drawable != null ? new dx6(drawable) : cx6.a);
                return Unit.INSTANCE;
            case 2:
                hz6 hz6Var = (hz6) obj2;
                sn7 sn7Var = (sn7) obj;
                tn7 tn7Var = sn7Var.c;
                ko8 ko8Var = tn7Var != null ? tn7Var.d : null;
                if (ko8Var != null) {
                    if ((ko8Var instanceof qn7) || (ko8Var instanceof pn7)) {
                        return new ku3(false);
                    }
                    c82.b();
                    return null;
                }
                un7 un7Var = sn7Var.b;
                if (un7Var == null) {
                    return new ku3(false);
                }
                mn7 mn7Var = un7Var.d;
                zu4 zu4Var = hz6Var.F;
                rn7 rn7VarD = mn7Var.d();
                rn7 rn7VarR = hz6Var.R();
                q46 q46Var = sn7Var.a;
                return new ku3(zu4Var.m(rn7VarD, rn7VarR, q46Var != null ? q46Var.a() : null));
            case 3:
                k67 k67Var = (k67) obj2;
                int iIntValue = ((Integer) obj).intValue();
                ot0 ot0Var = k67Var.G;
                if (iIntValue == 16) {
                    ot0Var.setTheme(R.style.Theme_Material3_Light_NoActionBar);
                } else if (iIntValue != 32) {
                    ot0Var.setTheme(R.style.Theme_Material3_DayNight_NoActionBar);
                } else {
                    ot0Var.setTheme(R.style.Theme_Material3_Dark_NoActionBar);
                }
                k67Var.N.T(ot0Var, k67Var);
                return Unit.INSTANCE;
            case 4:
                z67 z67Var = (z67) obj2;
                ly2 ly2Var2 = (ly2) obj;
                ly2Var2.getClass();
                if (ly2Var2.equals(ky2Var)) {
                    if (z67Var.b() != z67Var.j) {
                        z67Var.a();
                    }
                } else {
                    if (!(ly2Var2 instanceof jy2)) {
                        c82.b();
                        return null;
                    }
                    z67Var.i = ((jy2) ly2Var2).a;
                    z67Var.a();
                }
                return Unit.INSTANCE;
            case 5:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(!t73.d(weakReference.get(), (FullscreenPlayerActivity) obj2));
            case 6:
                WeakReference weakReference2 = (WeakReference) obj;
                wj3[] wj3VarArr = VideoPlayer.j0;
                weakReference2.getClass();
                return Boolean.valueOf(t73.d(weakReference2.get(), (cv7) obj2));
            default:
                return Boolean.valueOf(VideoView.c((wv7) obj2, (WeakReference) obj));
        }
    }
}
