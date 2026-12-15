package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fm5 extends ab2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm5(bq6 bq6Var, bq6 bq6Var2) {
        super(bq6Var, bq6Var2);
        bq6Var.getClass();
        bq6Var2.getClass();
        xn3.a.b(bq6Var, bq6Var2);
    }

    public static final ArrayList r0(se1 se1Var, vn3 vn3Var) {
        List<ei7> listZ = vn3Var.z();
        ArrayList arrayList = new ArrayList(il0.j0(listZ, 10));
        for (ei7 ei7Var : listZ) {
            ei7Var.getClass();
            StringBuilder sb = new StringBuilder();
            gl0.G0(hl0.S(ei7Var), sb, ", ", null, null, new re1(se1Var, 0), 60);
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static final String t0(String str, String str2) {
        if (!m17.k0(str, '<')) {
            return str;
        }
        return m17.J0(str, '<') + '<' + str2 + '>' + m17.H0(str, '>');
    }

    @Override // defpackage.ab2, defpackage.vn3
    public final ja4 I() {
        li0 li0VarA = L().a();
        if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
        if (if4Var == null) {
            jf4.q(L().a(), "Incorrect classifier: ");
            return null;
        }
        ja4 ja4VarY = if4Var.y(new am5());
        ja4VarY.getClass();
        return ja4VarY;
    }

    @Override // defpackage.vn3
    public final vn3 S(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = this.y;
        bq6Var.getClass();
        bq6 bq6Var2 = this.z;
        bq6Var2.getClass();
        return new fm5(bq6Var, bq6Var2);
    }

    @Override // defpackage.ln7
    public final ln7 h0(boolean z) {
        return new fm5(this.y.h0(z), this.z.h0(z));
    }

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: i0 */
    public final ln7 S(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = this.y;
        bq6Var.getClass();
        bq6 bq6Var2 = this.z;
        bq6Var2.getClass();
        return new fm5(bq6Var, bq6Var2);
    }

    @Override // defpackage.ln7
    public final ln7 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return new fm5(this.y.k0(zg7Var), this.z.k0(zg7Var));
    }

    @Override // defpackage.ab2
    public final bq6 o0() {
        return this.y;
    }

    @Override // defpackage.ab2
    public final String q0(se1 se1Var, se1 se1Var2) {
        bq6 bq6Var = this.y;
        String strW = se1Var.W(bq6Var);
        bq6 bq6Var2 = this.z;
        String strW2 = se1Var.W(bq6Var2);
        if (se1Var2.a.o()) {
            return "raw (" + strW + ".." + strW2 + ')';
        }
        if (bq6Var2.z().isEmpty()) {
            return se1Var.F(strW, strW2, ml6.r(this));
        }
        ArrayList arrayListR0 = r0(se1Var, bq6Var);
        ArrayList arrayListR1 = r0(se1Var, bq6Var2);
        String strH0 = gl0.H0(arrayListR0, ", ", null, null, di3.L, 30);
        ArrayList arrayListH1 = gl0.h1(arrayListR0, arrayListR1);
        if (!arrayListH1.isEmpty()) {
            Iterator it = arrayListH1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strW2 = t0(strW2, strH0);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.x;
                String str2 = (String) pair.y;
                if (!t73.d(str, m17.z0(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strW2 = t0(strW2, strH0);
            break;
        }
        String strT0 = t0(strW, strH0);
        return strT0.equals(strW2) ? strT0 : se1Var.F(strT0, strW2, ml6.r(this));
    }
}
