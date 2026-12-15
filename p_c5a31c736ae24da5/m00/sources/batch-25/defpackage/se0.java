package defpackage;

import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class se0 implements hl2 {
    public final fv0 x;
    public final int y;
    public final c60 z;

    public se0(fv0 fv0Var, int i, c60 c60Var) {
        this.x = fv0Var;
        this.y = i;
        this.z = c60Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015 */
    public final sb2 a(fv0 fv0Var, int i, c60 c60Var) {
        fv0 fv0Var2 = this.x;
        fv0 fv0VarPlus = fv0Var.plus(fv0Var2);
        c60 c60Var2 = c60.x;
        c60 c60Var3 = this.z;
        int i2 = this.y;
        if (c60Var == c60Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            c60Var = c60Var3;
        }
        return (t73.d(fv0VarPlus, fv0Var2) && i == i2 && c60Var == c60Var3) ? this : d(fv0VarPlus, i, c60Var);
    }

    public Object b(ub2 ub2Var, rt0 rt0Var) {
        xl xlVar = new xl(ub2Var, this, null, 2);
        yd6 yd6Var = new yd6(rt0Var, rt0Var.getContext());
        Object objU = qx4.U(yd6Var, true, yd6Var, xlVar);
        return objU == ov0.x ? objU : Unit.INSTANCE;
    }

    public abstract Object c(vb5 vb5Var, rt0 rt0Var);

    public abstract se0 d(fv0 fv0Var, int i, c60 c60Var);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        ar1 ar1Var = ar1.x;
        fv0 fv0Var = this.x;
        if (fv0Var != ar1Var) {
            arrayList.add("context=" + fv0Var);
        }
        int i = this.y;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        c60 c60Var = c60.x;
        c60 c60Var2 = this.z;
        if (c60Var2 != c60Var) {
            arrayList.add("onBufferOverflow=" + c60Var2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return d37.k(sb, gl0.H0(arrayList, ", ", null, null, null, 62), ']');
    }
}
