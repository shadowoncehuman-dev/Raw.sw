package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bq1 extends g07 {
    public final /* synthetic */ cq1 e;

    public bq1(cq1 cq1Var) {
        this.e = cq1Var;
    }

    @Override // defpackage.g07
    public final void v(Throwable th) {
        this.e.a.d(th);
    }

    @Override // defpackage.g07
    public final void w(r57 r57Var) {
        cq1 cq1Var = this.e;
        cq1Var.c = r57Var;
        r57 r57Var2 = cq1Var.c;
        fq1 fq1Var = cq1Var.a;
        cq1Var.b = new t58(r57Var2, fq1Var.g, fq1Var.i, Build.VERSION.SDK_INT >= 34 ? jq1.a() : yh7.o());
        fq1 fq1Var2 = cq1Var.a;
        ArrayList arrayList = new ArrayList();
        fq1Var2.a.writeLock().lock();
        try {
            fq1Var2.c = 1;
            arrayList.addAll(fq1Var2.b);
            fq1Var2.b.clear();
            fq1Var2.a.writeLock().unlock();
            fq1Var2.d.post(new rb0(arrayList, fq1Var2.c, null));
        } catch (Throwable th) {
            fq1Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
