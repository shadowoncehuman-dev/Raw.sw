package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p8 implements ub5 {
    public final /* synthetic */ int a;
    public final Object b;

    public p8(va7[] va7VarArr) {
        this.a = 3;
        va7[] va7VarArr2 = va7VarArr;
        this.b = va7VarArr2;
        int length = va7VarArr2.length;
        if (length <= 0) {
            if (length >= 0) {
                throw new IndexOutOfBoundsException(q58.H("%s (%s) must be less than size (%s)", new Object[]{"index", 0, Integer.valueOf(length)}));
            }
            p70.s(pa3.g(length, "negative size: "));
            throw null;
        }
    }

    public final void b(ax axVar, ky kyVar) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ub5) obj).b(new o8(axVar, 0), kyVar);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                axVar.getClass();
                kyVar.getClass();
                ((ub5) obj).b(new o8(axVar, 2), kyVar);
                break;
            case 2:
                ((ub5) obj).b(new o8(axVar, 3), kyVar);
                break;
            default:
                if (kyVar.a.h == null) {
                    axVar.e(1, null);
                } else if (!c(0, axVar, kyVar)) {
                    axVar.e(1, null);
                }
                break;
        }
    }

    public boolean c(int i, ax axVar, ky kyVar) {
        va7[] va7VarArr = (va7[]) this.b;
        k36 k36Var = kyVar.a.h;
        while (true) {
            if (i >= va7VarArr.length) {
                i = -1;
                break;
            }
            if (va7VarArr[i].a(k36Var)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return false;
        }
        va7VarArr[i].b(new ta7(this, axVar, kyVar, i), kyVar);
        return true;
    }

    public p8(ub5 ub5Var) {
        this.a = 1;
        ub5Var.getClass();
        this.b = ub5Var;
    }

    public /* synthetic */ p8(ub5 ub5Var, int i) {
        this.a = i;
        this.b = ub5Var;
    }
}
