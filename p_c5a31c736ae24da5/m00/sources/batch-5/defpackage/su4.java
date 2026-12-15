package defpackage;

import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class su4 {
    public final pj2 a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final mv1 d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public su4(pj2 pj2Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, mv1 mv1Var, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4) {
        this.a = pj2Var;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = mv1Var;
        this.e = linkedHashMap3;
        this.f = linkedHashMap4;
    }

    public final yo0 a() {
        return new yo0(this.b.values().iterator(), this.c.values().iterator());
    }

    public final su4 b(su4 su4Var) {
        if (su4Var == null) {
            return this;
        }
        kh khVar = new kh(this, 9, su4Var);
        LinkedHashMap linkedHashMapW = x14.W(this.b, su4Var.b);
        LinkedHashMap linkedHashMapW2 = x14.W(this.c, su4Var.c);
        mv1 mv1Var = this.d;
        if (mv1Var != null) {
            mv1 mv1Var2 = su4Var.d;
            if (mv1Var2 != null) {
                String[] strArr = mv1Var.a;
                String[] strArr2 = mv1Var2.a;
                strArr.getClass();
                strArr2.getClass();
                int length = strArr.length;
                int length2 = strArr2.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, length + length2);
                System.arraycopy(strArr2, 0, objArrCopyOf, length, length2);
                mv1Var = new mv1(0, (String[]) objArrCopyOf);
            }
        } else {
            mv1Var = null;
        }
        return new su4(khVar, linkedHashMapW, linkedHashMapW2, mv1Var, x14.W(this.e, su4Var.e), x14.W(this.f, su4Var.f));
    }
}
