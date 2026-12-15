package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class um3 {
    public static final /* synthetic */ wj3[] l;
    public final int a;
    public final vm3 b;
    public final vm3 c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;

    static {
        ji4 ji4Var = new ji4(um3.class, "_hasSetter", "get_hasSetter()Z", 0);
        jz5 jz5Var = iz5.a;
        l = new wj3[]{jz5Var.d(ji4Var), pa3.e(um3.class, "_hasGetter", "get_hasGetter()Z", 0, jz5Var)};
    }

    public um3(String str, int i, int i2, int i3) {
        str.getClass();
        this.a = i;
        va2 va2Var = ya2.A;
        va2Var.getClass();
        a5 a5Var = new a5(va2Var, 1);
        int i4 = a5Var.a;
        int i5 = a5Var.c;
        ra2 ra2Var = ra2.y;
        int i6 = a5Var.b;
        if (i6 != 1 || i5 != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var, " was passed"));
            throw null;
        }
        va2 va2Var2 = ya2.z;
        va2Var2.getClass();
        a5 a5Var2 = new a5(va2Var2, 1);
        if (a5Var2.b != 1 || a5Var2.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var2, " was passed"));
            throw null;
        }
        int i7 = 1 << a5Var2.a;
        vm3 vm3Var = new vm3(i2);
        wj3[] wj3VarArr = l;
        wj3VarArr[1].getClass();
        this.a = i7 | this.a;
        this.b = vm3Var;
        wj3VarArr[0].getClass();
        this.c = ((((Number) ra2Var.get(this)).intValue() >>> i4) & ((1 << i6) - 1)) == i5 ? new vm3(i3) : null;
        this.d = new ArrayList(0);
        this.e = new ArrayList(0);
        this.f = new ArrayList(0);
        this.g = new ArrayList(0);
        this.h = new ArrayList(0);
        this.i = new ArrayList(0);
        this.j = new ArrayList(0);
        nd4.a.getClass();
        List listA = md4.a();
        ArrayList arrayList = new ArrayList(il0.j0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            arrayList.add(new kg3());
        }
        this.k = arrayList;
    }
}
