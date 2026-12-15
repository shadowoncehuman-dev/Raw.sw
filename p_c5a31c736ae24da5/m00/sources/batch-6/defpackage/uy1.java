package defpackage;

import android.util.Log;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uy1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wy1 y;

    public /* synthetic */ uy1(wy1 wy1Var, int i) {
        this.x = i;
        this.y = wy1Var;
    }

    public final Object invoke() {
        int i = this.x;
        wy1 wy1Var = this.y;
        switch (i) {
            case 0:
                eu0 eu0Var = (eu0) wy1Var.c.getValue();
                jm4 jm4Var = new jm4((ze2) wy1Var.b.getValue());
                qn5 qn5Var = (qn5) eu0Var;
                qn5Var.getClass();
                qn5Var.x = jm4Var;
                break;
            default:
                ((ze2) wy1Var.b.getValue()).getClass();
                ((qn5) ((eu0) wy1Var.c.getValue())).x = null;
                try {
                    zj4.j((nv0) wy1Var.d.getValue(), new pf4());
                } catch (IllegalStateException unused) {
                    Log.e("wy1", "The scope does not have a job in it");
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
