package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mc4 extends mo0 {
    public static final y54 P;
    public final b94[] H;
    public final ArrayList I;
    public final kb7[] J;
    public final ArrayList K;
    public final o71 L;
    public int M;
    public long[][] N;
    public kc4 O;

    static {
        o54 o54Var = new o54();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        List list = Collections.EMPTY_LIST;
        g06 g06Var2 = g06.B;
        s54 s54Var = new s54();
        P = new y54("MergingMediaSource", new q54(o54Var), null, new t54(s54Var), d64.K, v54.d);
    }

    public mc4(b94... b94VarArr) {
        o71 o71Var = new o71(20);
        this.H = b94VarArr;
        this.L = o71Var;
        this.K = new ArrayList(Arrays.asList(b94VarArr));
        this.M = -1;
        this.I = new ArrayList(b94VarArr.length);
        for (int i = 0; i < b94VarArr.length; i++) {
            this.I.add(new ArrayList());
        }
        this.J = new kb7[b94VarArr.length];
        this.N = new long[0][];
        new HashMap();
        ek8.f(8, "expectedKeys");
        ek8.f(2, "expectedValuesPerKey");
        new uh4(tm0.b(8)).D = new th4();
    }

    public final void B(Object obj, xx xxVar, kb7 kb7Var) {
        Integer num = (Integer) obj;
        if (this.O != null) {
            return;
        }
        if (this.M == -1) {
            this.M = kb7Var.h();
        } else if (kb7Var.h() != this.M) {
            this.O = new kc4();
            return;
        }
        int length = this.N.length;
        kb7[] kb7VarArr = this.J;
        if (length == 0) {
            this.N = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.M, kb7VarArr.length);
        }
        ArrayList arrayList = this.K;
        arrayList.remove(xxVar);
        kb7VarArr[num.intValue()] = kb7Var;
        if (arrayList.isEmpty()) {
            s(kb7VarArr[0]);
        }
    }

    public final boolean a(y54 y54Var) {
        b94[] b94VarArr = this.H;
        return b94VarArr.length > 0 && b94VarArr[0].a(y54Var);
    }

    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        b94[] b94VarArr = this.H;
        int length = b94VarArr.length;
        k64[] k64VarArr = new k64[length];
        kb7[] kb7VarArr = this.J;
        int iB = kb7VarArr[0].b(z84Var.a);
        for (int i = 0; i < length; i++) {
            z84 z84VarA = z84Var.a(kb7VarArr[i].l(iB));
            k64VarArr[i] = b94VarArr[i].b(z84VarA, r9Var, j - this.N[iB][i]);
            ((List) this.I.get(i)).add(new lc4(z84VarA, k64VarArr[i]));
        }
        return new jc4(this.L, this.N[iB], k64VarArr);
    }

    public final y54 c() {
        b94[] b94VarArr = this.H;
        return b94VarArr.length > 0 ? b94VarArr[0].c() : P;
    }

    public final void d() throws kc4 {
        kc4 kc4Var = this.O;
        if (kc4Var != null) {
            throw kc4Var;
        }
        super.d();
    }

    public final void h(y54 y54Var) {
        this.H[0].h(y54Var);
    }

    public final void i(k64 k64Var) {
        jc4 jc4Var = (jc4) k64Var;
        int i = 0;
        while (true) {
            b94[] b94VarArr = this.H;
            if (i >= b94VarArr.length) {
                return;
            }
            List list = (List) this.I.get(i);
            boolean[] zArr = jc4Var.y;
            k64[] k64VarArr = jc4Var.x;
            k64 k64Var2 = zArr[i] ? ((ya7) k64VarArr[i]).x : k64VarArr[i];
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((lc4) list.get(i2)).b.equals(k64Var2)) {
                    list.remove(i2);
                    break;
                }
            }
            b94VarArr[i].i(jc4Var.y[i] ? ((ya7) k64VarArr[i]).x : k64VarArr[i]);
            i++;
        }
    }

    public final void r(h71 h71Var) {
        ((mo0) this).G = h71Var;
        ((mo0) this).F = sq7.p(null);
        int i = 0;
        while (true) {
            b94[] b94VarArr = this.H;
            if (i >= b94VarArr.length) {
                return;
            }
            C(Integer.valueOf(i), b94VarArr[i]);
            i++;
        }
    }

    public final void u() {
        super.u();
        Arrays.fill(this.J, (Object) null);
        this.M = -1;
        this.O = null;
        ArrayList arrayList = this.K;
        arrayList.clear();
        Collections.addAll(arrayList, this.H);
    }

    public final z84 y(Object obj, z84 z84Var) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.I;
        List list = (List) arrayList.get(iIntValue);
        for (int i = 0; i < list.size(); i++) {
            if (((lc4) list.get(i)).a.equals(z84Var)) {
                return ((lc4) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }
}
