package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v51 extends y51 {
    public final ky k;
    public final kc5 l;
    public final d66 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v51(z51 z51Var, ax axVar, ky kyVar, kc5 kc5Var, d66 d66Var, int i) {
        super(z51Var, axVar, kyVar, i);
        axVar.getClass();
        d66Var.getClass();
        this.k = kyVar;
        this.l = kc5Var;
        this.m = d66Var;
        this.i = 0;
    }

    @Override // defpackage.y51
    public final int k(or1 or1Var) {
        or1Var.getClass();
        return this.l.f;
    }

    @Override // defpackage.y51
    public final q33 l() {
        d23 d23Var = this.k.a;
        int i = this.l.e;
        Object obj = this.m.x;
        boolean z = i >= 0;
        q33 q33Var = new q33();
        q33Var.a = i;
        q33Var.b = z;
        q33Var.c = false;
        return q33Var;
    }

    @Override // defpackage.y51
    public final synchronized boolean o(or1 or1Var, int i) {
        int iIntValue;
        if (or1Var == null) {
            return false;
        }
        boolean zE = this.h.e(or1Var, i);
        if (((i & 1) != 1 || (i & 8) == 8) && (i & 4) != 4 && or1.K(or1Var)) {
            or1Var.m0();
            if (or1Var.y == i91.a) {
                if (!this.l.b(or1Var)) {
                    return false;
                }
                int i2 = this.l.e;
                int i3 = this.i;
                if (i2 <= i3) {
                    return false;
                }
                d66 d66Var = this.m;
                d23 d23Var = this.k.a;
                Object obj = d66Var.x;
                List list = Collections.EMPTY_LIST;
                if (list != null && !list.isEmpty()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= list.size()) {
                            iIntValue = Integer.MAX_VALUE;
                            break;
                        }
                        if (((Integer) list.get(i4)).intValue() > i3) {
                            iIntValue = ((Integer) list.get(i4)).intValue();
                            break;
                        }
                        i4++;
                    }
                } else {
                    iIntValue = i3 + 1;
                }
                if (i2 < iIntValue && !this.l.g) {
                    return false;
                }
                this.i = i2;
            }
        }
        return zE;
    }
}
