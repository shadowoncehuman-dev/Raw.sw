package defpackage;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qv3 implements ub5 {
    public final Executor a;
    public final ContentResolver b;
    public final Boolean c;
    public final Boolean d;

    public qv3(Executor executor, ContentResolver contentResolver, Boolean bool, Boolean bool2) {
        this.a = executor;
        this.b = contentResolver;
        this.c = bool;
        this.d = bool2;
    }

    public final void b(ax axVar, ky kyVar) {
        xb5 xb5Var = kyVar.c;
        d23 d23Var = kyVar.a;
        kyVar.j("local", "thumbnail_bitmap");
        pv3 pv3Var = new pv3(this, axVar, xb5Var, kyVar, xb5Var, kyVar, d23Var, new CancellationSignal());
        kyVar.a(new x51(4, pv3Var));
        this.a.execute(pv3Var);
    }
}
