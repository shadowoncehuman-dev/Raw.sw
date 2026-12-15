package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xh1 {
    public final vh1 a;
    public final float b;
    public wh1 c;

    public xh1(z97 z97Var, fe6 fe6Var) {
        z97Var.getClass();
        vh1 vh1Var = new vh1(z97Var, this.b);
        vh1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        vh1Var.setOnClickListener(new pi0(2, fe6Var));
        this.a = vh1Var;
        this.b = 0.3f;
    }
}
