package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ed implements cd {
    public final /* synthetic */ int x;
    public final Object y;

    public ed(cd[] cdVarArr) {
        this.x = 1;
        this.y = zk.x0(cdVarArr);
    }

    @Override // defpackage.cd
    public final boolean isEmpty() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return ((List) obj).isEmpty();
            case 1:
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!((cd) it.next()).isEmpty()) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return ((List) obj).iterator();
            case 1:
                return new on1(new b82(gl0.u0((List) obj), qc.M, nj6.x));
            default:
                return cr1.x;
        }
    }

    @Override // defpackage.cd
    public final boolean p(nf2 nf2Var) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return vv.u(this, nf2Var);
            case 1:
                nf2Var.getClass();
                Iterator it = ((Iterable) gl0.u0((List) this.y).b).iterator();
                while (it.hasNext()) {
                    if (((cd) it.next()).p(nf2Var)) {
                        return true;
                    }
                }
                return false;
            default:
                return vv.u(this, nf2Var);
        }
    }

    public String toString() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return ((List) this.y).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.cd
    public final rc w(nf2 nf2Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return vv.o(this, nf2Var);
            case 1:
                nf2Var.getClass();
                return (rc) ij6.Q(ij6.V(gl0.u0((List) obj), new fo0(nf2Var, 0)));
            default:
                nf2Var.getClass();
                if (nf2Var.equals((nf2) obj)) {
                    return ps1.a;
                }
                return null;
        }
    }

    public /* synthetic */ ed(int i, List list) {
        this.x = i;
        this.y = list;
    }

    public ed(nf2 nf2Var) {
        this.x = 2;
        nf2Var.getClass();
        this.y = nf2Var;
    }
}
