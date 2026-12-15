package defpackage;

import android.content.ContentResolver;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mv3 implements va7 {
    public final Executor a;
    public final be1 b;
    public final ContentResolver c;

    public mv3(Executor executor, be1 be1Var, ContentResolver contentResolver) {
        this.a = executor;
        this.b = be1Var;
        this.c = contentResolver;
    }

    @Override // defpackage.va7
    public final boolean a(k36 k36Var) {
        return qs5.v(512, 512, k36Var);
    }

    public final void b(ax axVar, ky kyVar) {
        xb5 xb5Var = kyVar.c;
        d23 d23Var = kyVar.a;
        kyVar.j("local", "exif");
        lv3 lv3Var = new lv3(this, axVar, xb5Var, kyVar, d23Var);
        kyVar.a(new x51(2, lv3Var));
        this.a.execute(lv3Var);
    }
}
