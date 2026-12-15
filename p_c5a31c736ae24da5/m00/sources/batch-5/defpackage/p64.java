package defpackage;

import android.util.SparseBooleanArray;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p64 {
    public static final kk6 e;
    public static final m55 f;
    public final kk6 a;
    public final m55 b;
    public final e33 c;
    public final e33 d;

    static {
        HashSet hashSet = new HashSet();
        g06 g06Var = jk6.d;
        for (int i = 0; i < g06Var.A; i++) {
            hashSet.add(new jk6(((Integer) g06Var.get(i)).intValue()));
        }
        e = new kk6(hashSet);
        HashSet hashSet2 = new HashSet();
        g06 g06Var2 = jk6.e;
        for (int i2 = 0; i2 < g06Var2.A; i2++) {
            hashSet2.add(new jk6(((Integer) g06Var2.get(i2)).intValue()));
        }
        for (int i3 = 0; i3 < g06Var.A; i3++) {
            hashSet2.add(new jk6(((Integer) g06Var.get(i3)).intValue()));
        }
        new kk6(hashSet2);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i4 : pm4.z) {
            t78.s(!false);
            sparseBooleanArray.append(i4, true);
        }
        t78.s(!false);
        f = new m55(new ua2(sparseBooleanArray));
    }

    public p64(kk6 kk6Var, m55 m55Var, e33 e33Var, e33 e33Var2) {
        this.a = kk6Var;
        this.b = m55Var;
        this.c = e33Var;
        this.d = e33Var2;
    }
}
