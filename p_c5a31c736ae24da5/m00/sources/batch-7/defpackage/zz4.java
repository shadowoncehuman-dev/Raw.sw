package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zz4 extends zr3 {
    public final /* synthetic */ a05 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz4(a05 a05Var, Context context) {
        super(context);
        this.q = a05Var;
    }

    public final float d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    public final int e(int i) {
        return Math.min(100, super.e(i));
    }

    public final void h(View view, lx5 lx5Var) {
        a05 a05Var = this.q;
        int[] iArrA = a05Var.a(a05Var.a.getLayoutManager(), view);
        int i = iArrA[0];
        int i2 = iArrA[1];
        int iCeil = (int) Math.ceil(((double) e(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
        if (iCeil > 0) {
            lx5Var.a = i;
            lx5Var.b = i2;
            lx5Var.c = iCeil;
            lx5Var.e = ((zr3) this).j;
            lx5Var.f = true;
        }
    }
}
