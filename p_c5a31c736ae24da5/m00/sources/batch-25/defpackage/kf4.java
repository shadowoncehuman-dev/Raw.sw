package defpackage;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class kf4 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final r76 a(Class cls) {
        s8 s8VarK;
        m45 m45VarK;
        cls.getClass();
        ClassLoader classLoaderD = by5.d(cls);
        z08 z08Var = new z08(classLoaderD);
        ConcurrentHashMap concurrentHashMap = a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(z08Var);
        if (weakReference != null) {
            r76 r76Var = (r76) weakReference.get();
            if (r76Var != null) {
                return r76Var;
            }
            concurrentHashMap.remove(z08Var, weakReference);
        }
        vo4 vo4Var = vo4.H;
        pm4 pm4Var = new pm4(28, classLoaderD);
        ClassLoader classLoader = Unit.class.getClassLoader();
        classLoader.getClass();
        pm4 pm4Var2 = new pm4(28, classLoader);
        jm4 jm4Var = new jm4(29, classLoaderD);
        s9 s9Var = s9.J;
        v60 v60Var = v60.J;
        iw3 iw3Var = new iw3("DeserializationComponentsForJava.ModuleData");
        lf3 lf3Var = new lf3(iw3Var);
        of4 of4Var = new of4(vi4.g("<" + ("runtime module for " + classLoaderD) + '>'), iw3Var, lf3Var, 56);
        yp6 yp6Var = iw3Var.a;
        yp6Var.lock();
        try {
            if (((gn3) lf3Var).a != null) {
                throw new AssertionError("Built-ins module is already set: " + ((gn3) lf3Var).a + " (attempting to reset to " + of4Var + ")");
            }
            ((gn3) lf3Var).a = of4Var;
            yp6Var.unlock();
            lf3Var.f = new jf3(of4Var, 0);
            rf1 rf1Var = new rf1();
            hq6 hq6Var = new hq6();
            r57 r57Var = new r57(iw3Var, of4Var);
            v60 v60Var2 = v60.I;
            co3 co3Var = new co3(1, 9, 0);
            sa3 sa3Var = ra3.d;
            co3 co3Var2 = sa3Var.b;
            d26 d26Var = (co3Var2 == null || co3Var2.A - co3Var.A > 0) ? sa3Var.a : sa3Var.c;
            d26Var.getClass();
            dk8 dk8Var = new dk8(new ef3(d26Var, d26Var == d26.z ? null : d26Var), new c1(20, co3Var));
            pr2 pr2Var = pr2.H;
            v60 v60Var3 = v60.G;
            kl4 kl4Var = new kl4(iw3Var);
            vo4 vo4Var2 = vo4.J;
            lp1 lp1Var = lp1.H;
            qz5 qz5Var = new qz5(of4Var, r57Var);
            wc wcVar = new wc(dk8Var);
            lp1 lp1Var2 = lp1.G;
            ra4 ra4Var = new ra4(new uo4(27));
            wo4 wo4Var = wo4.F;
            jo4.b.getClass();
            ko4 ko4Var = io4.b;
            ip3 ip3Var = new ip3(new ua3(iw3Var, jm4Var, pm4Var, rf1Var, pr2Var, s9Var, v60Var3, kl4Var, v60Var, hq6Var, v60Var2, vo4Var2, lp1Var, of4Var, qz5Var, wcVar, ra4Var, wo4Var, lp1Var2, ko4Var, dk8Var, new v60(22)));
            td4 td4Var = td4.g;
            td4Var.getClass();
            d74 d74Var = new d74(pm4Var, rf1Var, 18, false);
            sa6 sa6Var = new sa6(of4Var, r57Var, iw3Var, pm4Var);
            sa6Var.D = td4Var;
            List listS = hl0.S(gc1.a);
            gn3 gn3Var = of4Var.B;
            lf3 lf3Var2 = gn3Var instanceof lf3 ? (lf3) gn3Var : null;
            s9 s9Var2 = s9.G;
            if (lf3Var2 == null || (s8VarK = lf3Var2.K()) == null) {
                s8VarK = v60.z;
            }
            if (lf3Var2 == null || (m45VarK = lf3Var2.K()) == null) {
                m45VarK = so4.I;
            }
            z08 z08Var2 = z08Var;
            df1 df1Var = new df1(iw3Var, of4Var, d74Var, sa6Var, ip3Var, s9Var, s9Var2, dr1.x, r57Var, s8VarK, m45VarK, bh3.a, ko4Var, new kl4(iw3Var), listS, vo4Var);
            rf1Var.a = df1Var;
            hq6Var.x = new no2(ip3Var);
            of3 of3VarK = lf3Var.K();
            of3 of3VarK2 = lf3Var.K();
            kl4 kl4Var2 = new kl4(iw3Var);
            of3VarK.getClass();
            of3VarK2.getClass();
            qf3 qf3Var = new qf3(iw3Var, pm4Var2, of4Var);
            pm4 pm4Var3 = new pm4(10, qf3Var);
            z60 z60Var = z60.m;
            qf3Var.c = new df1(iw3Var, of4Var, pm4Var3, new d74(of4Var, r57Var, z60Var), qf3Var, hl0.T(new ph0[]{new y60(iw3Var, of4Var), new if3(iw3Var, of4Var)}), r57Var, of3VarK, of3VarK2, z60Var.a, ko4Var, kl4Var2, 262144);
            of4Var.E = new z98(24, zk.x0(new of4[]{of4Var}));
            of4Var.F = new no0("CompositeProvider@RuntimeModuleData for " + of4Var, hl0.T(new rz4[]{ip3Var, qf3Var}));
            r76 r76Var2 = new r76(df1Var, new zu4(rf1Var, pm4Var));
            while (true) {
                z08 z08Var3 = z08Var2;
                WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(z08Var3, new WeakReference(r76Var2));
                if (weakReference2 == null) {
                    return r76Var2;
                }
                r76 r76Var3 = (r76) weakReference2.get();
                if (r76Var3 != null) {
                    return r76Var3;
                }
                concurrentHashMap.remove(z08Var3, weakReference2);
                z08Var2 = z08Var3;
            }
        } catch (Throwable th) {
            try {
                iw3Var.b.getClass();
                throw th;
            } catch (Throwable th2) {
                yp6Var.unlock();
                throw th2;
            }
        }
    }
}
