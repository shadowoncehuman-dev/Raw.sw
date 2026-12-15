package defpackage;

import android.util.Pair;
import java.io.Closeable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s10 implements ub5 {
    public final HashMap a;
    public final ub5 b;
    public final String c;
    public final String d;
    public final v13 e;
    public final /* synthetic */ int f;
    public final o71 g;

    public s10(ub5 ub5Var, String str, String str2, v13 v13Var) {
        this.b = ub5Var;
        this.a = new HashMap();
        this.c = str;
        this.d = str2;
        this.e = v13Var;
    }

    public final void b(ax axVar, ky kyVar) {
        bi4 bi4Var;
        int i;
        boolean z;
        try {
            ej2.z();
            kyVar.c.c(kyVar, this.c);
            Pair pairD = d(kyVar);
            do {
                synchronized (this) {
                    synchronized (this) {
                        bi4Var = (bi4) this.a.get(pairD);
                    }
                }
                i = 1;
                if (bi4Var == null) {
                    synchronized (this) {
                        bi4Var = new bi4(this, pairD);
                        this.a.put(pairD, bi4Var);
                        z = true;
                    }
                } else {
                    z = false;
                }
            } while (!bi4Var.a(axVar, kyVar));
            if (z) {
                if (!kyVar.g()) {
                    i = 2;
                }
                bi4Var.i(i);
            }
            ej2.z();
        } catch (Throwable th) {
            ej2.z();
            throw th;
        }
    }

    public final Closeable c(Closeable closeable) {
        switch (this.f) {
            case 0:
                return s71.q((s71) closeable);
            default:
                return or1.e((or1) closeable);
        }
    }

    public final Pair d(ky kyVar) {
        int i = this.f;
        o71 o71Var = this.g;
        switch (i) {
            case 0:
                kyVar.l.t.getClass();
                d23 d23Var = kyVar.a;
                o71Var.getClass();
                return Pair.create(o71.n(d23Var), kyVar.e);
            default:
                d23 d23Var2 = kyVar.a;
                o71Var.getClass();
                return Pair.create(o71.o(d23Var2, d23Var2.b), kyVar.e);
        }
    }

    public final synchronized void e(Object obj, bi4 bi4Var) {
        if (this.a.get(obj) == bi4Var) {
            this.a.remove(obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s10(o71 o71Var, u10 u10Var, v13 v13Var) {
        this(u10Var, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt", v13Var);
        this.f = 0;
        this.g = o71Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s10(o71 o71Var, ub5 ub5Var, v13 v13Var) {
        this(ub5Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", v13Var);
        this.f = 1;
        this.g = o71Var;
    }
}
