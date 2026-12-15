package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jr8 extends jb8 {
    public final boolean A;
    public final /* synthetic */ hk8 B;
    public final boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr8(hk8 hk8Var, boolean z, boolean z2) {
        super("log");
        this.B = hk8Var;
        this.z = z;
        this.A = z2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081 */
    /* JADX WARN: Code duplicated, block: B:22:0x0092 */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1 */
    public final vb8 e(fk6 fk6Var, List list) {
        int i;
        int i2;
        String strJ;
        ArrayList arrayList;
        oc8.H("log", 1, list);
        int size = list.size();
        bc8 bc8Var = vb8.p;
        hk8 hk8Var = this.B;
        if (size == 1) {
            ((ax5) hk8Var.A).v(3, ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(0)).j(), Collections.EMPTY_LIST, this.z, this.A);
            return bc8Var;
        }
        vb8 vb8Var = (vb8) list.get(0);
        ca7 ca7Var = (ca7) fk6Var.y;
        ca7 ca7Var2 = (ca7) fk6Var.y;
        int iM = oc8.M(ca7Var.e(fk6Var, vb8Var).g().doubleValue());
        if (iM != 2) {
            i = 3;
            if (iM == 3) {
                i2 = 1;
            } else if (iM == 5) {
                i2 = 5;
            } else if (iM == 6) {
                i2 = 2;
            }
            strJ = ca7Var2.e(fk6Var, (vb8) list.get(1)).j();
            if (list.size() == 2) {
                ((ax5) hk8Var.A).v(i2, strJ, Collections.EMPTY_LIST, this.z, this.A);
                return bc8Var;
            }
            arrayList = new ArrayList();
            for (int i3 = 2; i3 < Math.min(list.size(), 5); i3++) {
                arrayList.add(ca7Var2.e(fk6Var, (vb8) list.get(i3)).j());
            }
            ((ax5) hk8Var.A).v(i2, strJ, arrayList, this.z, this.A);
            return bc8Var;
        }
        i = 4;
        i2 = i;
        strJ = ca7Var2.e(fk6Var, (vb8) list.get(1)).j();
        if (list.size() == 2) {
            ((ax5) hk8Var.A).v(i2, strJ, Collections.EMPTY_LIST, this.z, this.A);
            return bc8Var;
        }
        arrayList = new ArrayList();
        while (i3 < Math.min(list.size(), 5)) {
            arrayList.add(ca7Var2.e(fk6Var, (vb8) list.get(i3)).j());
        }
        ((ax5) hk8Var.A).v(i2, strJ, arrayList, this.z, this.A);
        return bc8Var;
    }
}
