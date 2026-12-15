package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class si1 extends ad1 {
    public final ky c;
    public final i37 d;
    public final o71 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(ax axVar, ky kyVar, i37 i37Var, o71 o71Var) {
        super(axVar);
        axVar.getClass();
        i37Var.getClass();
        o71Var.getClass();
        this.c = kyVar;
        this.d = i37Var;
        this.e = o71Var;
    }

    public final void f(int i, Object obj) {
        String str;
        or1 or1Var = (or1) obj;
        ax axVar = ((ad1) this).b;
        ky kyVar = this.c;
        xb5 xb5Var = kyVar.c;
        xb5Var.c(kyVar, "DiskCacheWriteProducer");
        if ((i & 1) == 1 && or1Var != null && (i & 10) == 0) {
            or1Var.m0();
            if (or1Var.y != sz2.c) {
                d23 d23Var = kyVar.a;
                this.e.getClass();
                Uri uri = d23Var.b;
                b23 b23Var = d23Var.a;
                qp6 qp6VarO = o71.o(d23Var, uri);
                Object obj2 = this.d.get();
                obj2.getClass();
                vi1 vi1Var = (vi1) obj2;
                n60 n60VarE = bj2.e(d23Var, vi1Var.c(), vi1Var.b(), vi1Var.a());
                if (n60VarE == null) {
                    xb5Var.e(kyVar, "DiskCacheWriteProducer", new ni1(pa3.g(b23Var.ordinal(), "Got no disk cache for CacheChoice: ")), null);
                    axVar.e(i, or1Var);
                    return;
                }
                int iOrdinal = b23Var.ordinal();
                if (iOrdinal != 0) {
                    str = iOrdinal != 1 ? null : "default";
                } else {
                    str = "small";
                }
                if (str != null) {
                    kyVar.h(str, "disk_cache_id");
                }
                ly6 ly6Var = n60VarE.g;
                qp6VarO.getClass();
                or1Var.getClass();
                ej2.z();
                if (or1.K(or1Var)) {
                    synchronized (ly6Var) {
                        q58.s(Boolean.valueOf(or1.K(or1Var)));
                        or1.i((or1) ly6Var.a.put(qp6VarO, or1.e(or1Var)));
                        ly6Var.c();
                    }
                    or1 or1VarE = or1.e(or1Var);
                    try {
                        n60VarE.e.execute(new cs(n60VarE, qp6VarO, or1VarE, 1));
                    } catch (Exception e) {
                        g12.r(e, "Failed to schedule disk-cache write for %s", new Object[]{qp6VarO.a});
                        ly6Var.e(qp6VarO, or1Var);
                        or1.i(or1VarE);
                    }
                } else {
                    a66.m("Check failed.");
                }
                xb5Var.g(kyVar, "DiskCacheWriteProducer", null);
                axVar.e(i, or1Var);
                return;
            }
        }
        xb5Var.g(kyVar, "DiskCacheWriteProducer", null);
        axVar.e(i, or1Var);
    }
}
