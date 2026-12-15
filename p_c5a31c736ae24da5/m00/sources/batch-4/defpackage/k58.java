package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k58 implements Runnable {
    public static final String D = fa2.r("WorkForegroundRunnable");
    public final jt3 A;
    public final l58 B;
    public final fk6 C;
    public final ol6 x = new ol6();
    public final Context y;
    public final y58 z;

    public k58(Context context, y58 y58Var, jt3 jt3Var, l58 l58Var, fk6 fk6Var) {
        this.y = context;
        this.z = y58Var;
        this.A = jt3Var;
        this.B = l58Var;
        this.C = fk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.z.q || Build.VERSION.SDK_INT >= 31) {
            this.x.i(null);
            return;
        }
        ol6 ol6Var = new ol6();
        fk6 fk6Var = this.C;
        ((h30) fk6Var.A).execute(new wp5(this, 20, ol6Var));
        ol6Var.h(new jl2(this, ol6Var, 25, false), (h30) fk6Var.A);
    }
}
