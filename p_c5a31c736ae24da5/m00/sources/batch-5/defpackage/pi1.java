package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pi1 implements ub5 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pi1(ub5 ub5Var, k45 k45Var, Executor executor) {
        this.a = 4;
        ub5Var.getClass();
        k45Var.getClass();
        this.b = k45Var;
        this.c = ub5Var;
        executor.getClass();
        this.d = executor;
    }

    public static Map c(xb5 xb5Var, ky kyVar, boolean z, int i) {
        if (xb5Var.f(kyVar, "DiskCacheProducer")) {
            return z ? j33.b("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : j33.a("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    public static void f(ya4 ya4Var, int i, z80 z80Var, ax axVar, ky kyVar, String str) throws Throwable {
        Throwable th;
        s71 s71VarM0 = s71.m0(ya4Var.i());
        or1 or1Var = null;
        try {
            or1 or1Var2 = new or1(s71VarM0);
            try {
                or1Var2.F = z80Var;
                or1Var2.I.put("smart_query", str);
                or1Var2.Z();
                kyVar.h(Integer.valueOf(or1Var2.B()), "encoded_size");
                or1Var2.m0();
                kyVar.h(Integer.valueOf(or1Var2.B), "encoded_width");
                or1Var2.m0();
                kyVar.h(Integer.valueOf(or1Var2.C), "encoded_height");
                kyVar.h(str, "smart_query");
                axVar.e(i, or1Var2);
                or1Var2.close();
                s71VarM0.close();
            } catch (Throwable th2) {
                th = th2;
                or1Var = or1Var2;
                or1.i(or1Var);
                s71.w(s71VarM0);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void b(ax axVar, ky kyVar) {
        s77 s77VarB;
        boolean z;
        switch (this.a) {
            case 0:
                pi1 pi1Var = (pi1) this.d;
                d23 d23Var = kyVar.a;
                c23 c23Var = kyVar.e;
                xb5 xb5Var = kyVar.c;
                boolean zC = d23Var.c(16);
                b23 b23Var = d23Var.a;
                if (!zC) {
                    if (c23Var.x < 2) {
                        pi1Var.b(axVar, kyVar);
                        return;
                    } else {
                        kyVar.j("disk", "nil-result_read");
                        axVar.e(1, null);
                        return;
                    }
                }
                xb5Var.c(kyVar, "DiskCacheProducer");
                ((o71) this.c).getClass();
                qp6 qp6VarO = o71.o(d23Var, d23Var.b);
                vi1 vi1Var = (vi1) ((i37) this.b).get();
                n60 n60VarE = bj2.e(d23Var, vi1Var.c(), vi1Var.b(), vi1Var.a());
                if (n60VarE == null) {
                    xb5Var.e(kyVar, "DiskCacheProducer", new ni1("Got no disk cache for CacheChoice: " + Integer.valueOf(b23Var.ordinal()).toString()), null);
                    if (c23Var.x < 2) {
                        pi1Var.b(axVar, kyVar);
                        return;
                    } else {
                        kyVar.j("disk", "nil-result_read");
                        axVar.e(1, null);
                        return;
                    }
                }
                String str = null;
                int iOrdinal = b23Var.ordinal();
                if (iOrdinal == 0) {
                    str = "small";
                } else if (iOrdinal == 1) {
                    str = "default";
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                String str2 = qp6VarO.a;
                ej2.z();
                or1 or1VarB = n60VarE.g.b(qp6VarO);
                if (or1VarB == null) {
                    try {
                        s77VarB = s77.a(new j60(atomicBoolean, n60VarE, qp6VarO, 0), n60VarE.d);
                        s77VarB.getClass();
                    } catch (Exception e) {
                        g12.r(e, "Failed to schedule disk-cache read for %s", new Object[]{str2});
                        s77VarB = s77.b(e);
                    }
                    break;
                } else {
                    g12.n("Found image for %s in staging area", str2, n60.class);
                    n60VarE.f.getClass();
                    s77VarB = new s77();
                    if (!s77VarB.g(or1VarB)) {
                        a66.m("Cannot set the result of a completed task.");
                        return;
                    }
                }
                s77 s77Var = s77VarB;
                oi1 oi1Var = new oi1(this, vi1Var, str, qp6VarO, kyVar, kyVar.c, axVar);
                h30 h30Var = s77.h;
                u77 u77Var = new u77();
                synchronized (s77Var.a) {
                    try {
                        synchronized (s77Var.a) {
                            z = s77Var.b;
                            break;
                        }
                        if (!z) {
                            s77Var.f.add(new l77(u77Var, oi1Var, h30Var));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    try {
                        h30Var.execute(new cr0(u77Var, oi1Var, s77Var, 10));
                    } catch (Exception e2) {
                        u77Var.b(new pw1(e2));
                    }
                    break;
                }
                kyVar.a(new x51(1, atomicBoolean));
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                axVar.getClass();
                kyVar.getClass();
                if (kyVar.e.x < 2) {
                    ((ub5) this.d).b(kyVar.a.c(32) ? new si1(axVar, kyVar, (i37) this.b, (o71) this.c) : axVar, kyVar);
                    return;
                } else {
                    kyVar.j("disk", "nil-result_write");
                    axVar.e(1, null);
                    return;
                }
            case 2:
                kyVar.c.c(kyVar, "NetworkFetchProducer");
                v05 v05Var = (v05) this.d;
                b32 b32VarH = v05Var.H(axVar, kyVar);
                v05Var.N(b32VarH, new s58(this, b32VarH));
                return;
            case 3:
                ma4 ma4Var = (ma4) this.b;
                pi1 pi1Var2 = (pi1) this.d;
                xb5 xb5Var2 = kyVar.c;
                d23 d23Var2 = kyVar.a;
                g95 g95Var = d23Var2.p;
                if (g95Var == null || g95Var.b() == null) {
                    pi1Var2.b(axVar, kyVar);
                    return;
                }
                xb5Var2.c(kyVar, "PostprocessedBitmapMemoryCacheProducer");
                ((o71) this.c).getClass();
                r10 r10VarP = o71.p(d23Var2);
                s71 s71Var = d23Var2.c(1) ? ma4Var.get(r10VarP) : null;
                if (s71Var == null) {
                    t10 t10Var = new t10(axVar, r10VarP, ma4Var, d23Var2.c(2));
                    xb5Var2.g(kyVar, "PostprocessedBitmapMemoryCacheProducer", xb5Var2.f(kyVar, "PostprocessedBitmapMemoryCacheProducer") ? j33.a("cached_value_found", "false") : null);
                    pi1Var2.b(t10Var, kyVar);
                    return;
                } else {
                    xb5Var2.g(kyVar, "PostprocessedBitmapMemoryCacheProducer", xb5Var2.f(kyVar, "PostprocessedBitmapMemoryCacheProducer") ? j33.a("cached_value_found", "true") : null);
                    xb5Var2.h(kyVar, "PostprocessedBitmapMemoryCacheProducer", true);
                    kyVar.j("memory_bitmap", "postprocessed");
                    axVar.g(1.0f);
                    axVar.e(1, s71Var);
                    s71Var.close();
                    return;
                }
            default:
                axVar.getClass();
                kyVar.getClass();
                xb5 xb5Var3 = kyVar.c;
                g95 g95Var2 = kyVar.a.p;
                g95Var2.getClass();
                ((ub5) this.c).b(new o8(new h95(this, axVar, xb5Var3, g95Var2, kyVar), 1), kyVar);
                return;
        }
    }

    public void d(ya4 ya4Var, b32 b32Var) throws Throwable {
        int i = ya4Var.z;
        ky kyVar = b32Var.b;
        Map mapP = !kyVar.c.f(kyVar, "NetworkFetchProducer") ? null : ((v05) this.d).P(b32Var, i);
        xb5 xb5Var = kyVar.c;
        xb5Var.g(kyVar, "NetworkFetchProducer", mapP);
        xb5Var.h(kyVar, "NetworkFetchProducer", true);
        kyVar.j("network", "default");
        int i2 = b32Var.d | 1;
        z80 z80Var = b32Var.e;
        ax axVar = b32Var.a;
        ky kyVar2 = b32Var.b;
        Uri uri = kyVar2.a.b;
        uri.getClass();
        f(ya4Var, i2, z80Var, axVar, kyVar2, uri.getQuery());
    }

    public void e(ya4 ya4Var, b32 b32Var) throws Throwable {
        ky kyVar = b32Var.b;
        if (kyVar.l.n == null || !kyVar.f()) {
            return;
        }
        ((v05) this.d).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - b32Var.c;
        d66 d66Var = kyVar.l.n;
        if (j >= 100) {
            b32Var.c = jUptimeMillis;
            kyVar.j("network", "default");
            kyVar.c.k(kyVar);
            int i = b32Var.d;
            z80 z80Var = b32Var.e;
            ax axVar = b32Var.a;
            ky kyVar2 = b32Var.b;
            Uri uri = kyVar2.a.b;
            uri.getClass();
            f(ya4Var, i, z80Var, axVar, kyVar2, uri.getQuery());
        }
    }

    public /* synthetic */ pi1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public pi1(i37 i37Var, o71 o71Var, ub5 ub5Var) {
        this.a = 1;
        i37Var.getClass();
        o71Var.getClass();
        this.b = i37Var;
        this.c = o71Var;
        this.d = ub5Var;
    }
}
