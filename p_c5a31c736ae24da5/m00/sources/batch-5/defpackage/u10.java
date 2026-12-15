package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u10 implements ub5 {
    public final /* synthetic */ int a;
    public final ma4 b;
    public final o71 c;
    public final ub5 d;

    public /* synthetic */ u10(ma4 ma4Var, o71 o71Var, ub5 ub5Var, int i) {
        this.a = i;
        this.b = ma4Var;
        this.c = o71Var;
        this.d = ub5Var;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x016b */
    /* JADX WARN: Code duplicated, block: B:67:0x0172 */
    /* JADX WARN: Code duplicated, block: B:69:0x0180 */
    /* JADX WARN: Code duplicated, block: B:70:0x0185 */
    /* JADX WARN: Code duplicated, block: B:72:0x019d */
    /* JADX WARN: Code duplicated, block: B:74:0x01b5 */
    /* JADX WARN: Code duplicated, block: B:75:0x01ba */
    public final void b(ax axVar, ky kyVar) {
        Map mapA;
        Map mapA2;
        int i = this.a;
        ub5 ub5Var = this.d;
        o71 o71Var = this.c;
        ma4 ma4Var = this.b;
        switch (i) {
            case 0:
                try {
                    ej2.z();
                    xb5 xb5Var = kyVar.c;
                    d23 d23Var = kyVar.a;
                    xb5Var.c(kyVar, d());
                    o71Var.getClass();
                    r10 r10VarN = o71.n(d23Var);
                    s71 s71Var = d23Var.c(1) ? ma4Var.get(r10VarN) : null;
                    if (s71Var != null) {
                        kyVar.i(((wz2) s71Var.J()).getExtras());
                        boolean z = ((bk0) s71Var.J()).a0().c;
                        if (z) {
                            xb5Var.g(kyVar, d(), xb5Var.f(kyVar, d()) ? j33.a("cached_value_found", "true") : null);
                            xb5Var.h(kyVar, d(), true);
                            kyVar.j("memory_bitmap", c());
                            axVar.g(1.0f);
                        }
                        axVar.e(z ? 1 : 0, s71Var);
                        s71Var.close();
                        if (!z) {
                            if (kyVar.e.x >= 4) {
                                String strD = d();
                                if (xb5Var.f(kyVar, d())) {
                                    mapA2 = j33.a("cached_value_found", "false");
                                } else {
                                    mapA2 = null;
                                }
                                xb5Var.g(kyVar, strD, mapA2);
                                xb5Var.h(kyVar, d(), false);
                                kyVar.j("memory_bitmap", c());
                                axVar.e(1, null);
                            } else {
                                ax axVarE = e(axVar, r10VarN, d23Var.c(2));
                                String strD2 = d();
                                if (xb5Var.f(kyVar, d())) {
                                    mapA = j33.a("cached_value_found", "false");
                                } else {
                                    mapA = null;
                                }
                                xb5Var.g(kyVar, strD2, mapA);
                                ej2.z();
                                ub5Var.b(axVarE, kyVar);
                                ej2.z();
                            }
                        }
                    } else if (kyVar.e.x >= 4) {
                        String strD3 = d();
                        if (xb5Var.f(kyVar, d())) {
                            mapA2 = j33.a("cached_value_found", "false");
                        } else {
                            mapA2 = null;
                        }
                        xb5Var.g(kyVar, strD3, mapA2);
                        xb5Var.h(kyVar, d(), false);
                        kyVar.j("memory_bitmap", c());
                        axVar.e(1, null);
                    } else {
                        ax axVarE2 = e(axVar, r10VarN, d23Var.c(2));
                        String strD4 = d();
                        if (xb5Var.f(kyVar, d())) {
                            mapA = j33.a("cached_value_found", "false");
                        } else {
                            mapA = null;
                        }
                        xb5Var.g(kyVar, strD4, mapA);
                        ej2.z();
                        ub5Var.b(axVarE2, kyVar);
                        ej2.z();
                    }
                    return;
                } finally {
                    ej2.z();
                }
            default:
                try {
                    ej2.z();
                    xb5 xb5Var2 = kyVar.c;
                    d23 d23Var2 = kyVar.a;
                    xb5Var2.c(kyVar, "EncodedMemoryCacheProducer");
                    o71Var.getClass();
                    qp6 qp6VarO = o71.o(d23Var2, d23Var2.b);
                    s71 s71Var2 = d23Var2.c(4) ? ma4Var.get(qp6VarO) : null;
                    try {
                        or1 or1Var = s71Var2 == null ? null : new or1(s71Var2);
                        if (or1Var != null) {
                            try {
                                xb5Var2.g(kyVar, "EncodedMemoryCacheProducer", xb5Var2.f(kyVar, "EncodedMemoryCacheProducer") ? j33.a("cached_value_found", "true") : null);
                                xb5Var2.h(kyVar, "EncodedMemoryCacheProducer", true);
                                kyVar.j("memory_encoded", "default");
                                kyVar.h(Integer.valueOf(or1Var.B()), "encoded_size");
                                or1Var.m0();
                                kyVar.h(Integer.valueOf(or1Var.B), "encoded_width");
                                or1Var.m0();
                                kyVar.h(Integer.valueOf(or1Var.C), "encoded_height");
                                axVar.g(1.0f);
                                axVar.e(1, or1Var);
                                or1Var.close();
                            } catch (Throwable th) {
                                or1Var.close();
                                throw th;
                            }
                        } else if (kyVar.e.x >= 3) {
                            xb5Var2.g(kyVar, "EncodedMemoryCacheProducer", xb5Var2.f(kyVar, "EncodedMemoryCacheProducer") ? j33.a("cached_value_found", "false") : null);
                            xb5Var2.h(kyVar, "EncodedMemoryCacheProducer", false);
                            kyVar.j("memory_encoded", "nil-result");
                            axVar.e(1, null);
                        } else {
                            boolean zC = d23Var2.c(8);
                            kyVar.l.t.getClass();
                            pr1 pr1Var = new pr1(axVar, ma4Var, qp6VarO, zC);
                            xb5Var2.g(kyVar, "EncodedMemoryCacheProducer", xb5Var2.f(kyVar, "EncodedMemoryCacheProducer") ? j33.a("cached_value_found", "false") : null);
                            ub5Var.b(pr1Var, kyVar);
                        }
                        s71.w(s71Var2);
                        ej2.z();
                        return;
                    } catch (Throwable th2) {
                        s71.w(s71Var2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    ej2.z();
                    throw th3;
                }
        }
    }

    public String c() {
        return "pipe_bg";
    }

    public String d() {
        return "BitmapMemoryCacheProducer";
    }

    public ax e(ax axVar, r10 r10Var, boolean z) {
        return new t10(this, axVar, r10Var, z);
    }
}
