package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cg1 extends z2 {
    public final yh I;
    public final xf5 J;
    public final ef1 K;

    /* JADX WARN: Illegal instructions before constructor call */
    public cg1(yh yhVar, xf5 xf5Var, int i) {
        fs7 fs7Var;
        iw3 iw3Var = (iw3) ((df1) yhVar.a).a;
        f51 f51Var = (f51) yhVar.c;
        bd bdVar = pr2.y;
        vi4 vi4VarU = yh7.u((wi4) yhVar.b, xf5Var.B);
        wf5 wf5Var = xf5Var.D;
        wf5Var.getClass();
        int iOrdinal = wf5Var.ordinal();
        if (iOrdinal == 0) {
            fs7Var = fs7.A;
        } else if (iOrdinal == 1) {
            fs7Var = fs7.B;
        } else {
            if (iOrdinal != 2) {
                c82.b();
                throw null;
            }
            fs7Var = fs7.z;
        }
        super(iw3Var, f51Var, bdVar, vi4VarU, fs7Var, xf5Var.C, i, vo4.J);
        this.I = yhVar;
        this.J = xf5Var;
        this.K = new ef1(iw3Var, new o4(11, this));
    }

    @Override // defpackage.jc
    public final cd getAnnotations() {
        return this.K;
    }

    @Override // defpackage.v4
    public final List k1() {
        yh yhVar = this.I;
        List listR = l70.R(this.J, (ki7) yhVar.d);
        if (listR.isEmpty()) {
            return hl0.S(af1.e(this).n());
        }
        oc7 oc7Var = (oc7) yhVar.h;
        ArrayList arrayList = new ArrayList(il0.j0(listR, 10));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(oc7Var.g((sf5) it.next()));
        }
        return arrayList;
    }
}
