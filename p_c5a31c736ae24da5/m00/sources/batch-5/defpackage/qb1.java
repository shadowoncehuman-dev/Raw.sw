package defpackage;

import io.sentry.c7;
import io.sentry.e1;
import io.sentry.h4;
import io.sentry.r6;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class qb1 implements zb1, h4 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ qb1(cc1 cc1Var, wb1 wb1Var, boolean z, int[] iArr) {
        this.y = cc1Var;
        this.z = wb1Var;
        this.x = z;
        this.A = iArr;
    }

    public g06 j(int i, md7 md7Var, int[] iArr) {
        cc1 cc1Var = (cc1) this.y;
        wb1 wb1Var = (wb1) this.z;
        int[] iArr2 = (int[]) this.A;
        cc1Var.getClass();
        rb1 rb1Var = new rb1(cc1Var, wb1Var);
        int i2 = iArr2[i];
        b33 b33VarJ = e33.j();
        for (int i3 = 0; i3 < md7Var.a; i3++) {
            b33VarJ.c(new sb1(i, md7Var, i3, wb1Var, iArr[i3], this.x, rb1Var, i2));
        }
        return b33VarJ.g();
    }

    public void l(e1 e1Var) {
        e1Var.C(new e94((c7) this.y, this.x, e1Var, (AtomicReference) this.z, (r6) this.A));
    }

    public /* synthetic */ qb1(c7 c7Var, boolean z, AtomicReference atomicReference, r6 r6Var) {
        this.y = c7Var;
        this.x = z;
        this.z = atomicReference;
        this.A = r6Var;
    }
}
