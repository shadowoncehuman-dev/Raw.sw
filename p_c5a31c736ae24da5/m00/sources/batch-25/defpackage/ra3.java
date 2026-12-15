package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ra3 {
    public static final nf2 a;
    public static final nf2[] b;
    public static final d68 c;
    public static final sa3 d;

    static {
        nf2 nf2Var = new nf2("org.jspecify.nullness");
        nf2 nf2Var2 = new nf2("org.jspecify.annotations");
        a = nf2Var2;
        nf2 nf2Var3 = new nf2("io.reactivex.rxjava3.annotations");
        nf2 nf2Var4 = new nf2("org.checkerframework.checker.nullness.compatqual");
        String str = nf2Var3.a.a;
        b = new nf2[]{new nf2(dr0.t(str, ".Nullable")), new nf2(dr0.t(str, ".NonNull"))};
        nf2 nf2Var5 = new nf2("org.jetbrains.annotations");
        sa3 sa3Var = sa3.d;
        Pair pair = new Pair(nf2Var5, sa3Var);
        Pair pair2 = new Pair(new nf2("androidx.annotation"), sa3Var);
        Pair pair3 = new Pair(new nf2("android.support.annotation"), sa3Var);
        Pair pair4 = new Pair(new nf2("android.annotation"), sa3Var);
        Pair pair5 = new Pair(new nf2("com.android.annotations"), sa3Var);
        Pair pair6 = new Pair(new nf2("org.eclipse.jdt.annotation"), sa3Var);
        Pair pair7 = new Pair(new nf2("org.checkerframework.checker.nullness.qual"), sa3Var);
        Pair pair8 = new Pair(nf2Var4, sa3Var);
        Pair pair9 = new Pair(new nf2("javax.annotation"), sa3Var);
        Pair pair10 = new Pair(new nf2("edu.umd.cs.findbugs.annotations"), sa3Var);
        Pair pair11 = new Pair(new nf2("io.reactivex.annotations"), sa3Var);
        nf2 nf2Var6 = new nf2("androidx.annotation.RecentlyNullable");
        d26 d26Var = d26.z;
        Pair pair12 = new Pair(nf2Var6, new sa3(d26Var, 4));
        Pair pair13 = new Pair(new nf2("androidx.annotation.RecentlyNonNull"), new sa3(d26Var, 4));
        Pair pair14 = new Pair(new nf2("lombok"), sa3Var);
        co3 co3Var = new co3(2, 1, 0);
        d26 d26Var2 = d26.A;
        c = new d68(x14.U(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(nf2Var, new sa3(d26Var, co3Var, d26Var2)), new Pair(nf2Var2, new sa3(d26Var, new co3(2, 1, 0), d26Var2)), new Pair(nf2Var3, new sa3(d26Var, new co3(1, 8, 0), d26Var2)), new Pair(new nf2("jakarta.annotation"), new sa3(d26Var, new co3(2, 4, 0), d26Var2))));
        d = new sa3(d26Var, 4);
    }
}
