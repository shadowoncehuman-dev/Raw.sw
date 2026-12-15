package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ea8 extends dd8 {
    public final ni8 a;
    public final fl8 b;

    public ea8(ni8 ni8Var) {
        lq7.l(ni8Var);
        this.a = ni8Var;
        fl8 fl8Var = ni8Var.J;
        ni8.f(fl8Var);
        this.b = fl8Var;
    }

    @Override // defpackage.gl8
    public final void b(String str, String str2, Bundle bundle) {
        fl8 fl8Var = this.b;
        ((ni8) ((ko8) fl8Var).y).H.getClass();
        fl8Var.l1(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // defpackage.gl8
    public final String c() {
        wl8 wl8Var = ((ni8) ((ko8) this.b).y).I;
        ni8.f(wl8Var);
        pl8 pl8Var = wl8Var.A;
        if (pl8Var != null) {
            return pl8Var.a;
        }
        return null;
    }

    @Override // defpackage.gl8
    public final String d() {
        wl8 wl8Var = ((ni8) ((ko8) this.b).y).I;
        ni8.f(wl8Var);
        pl8 pl8Var = wl8Var.A;
        if (pl8Var != null) {
            return pl8Var.b;
        }
        return null;
    }

    @Override // defpackage.gl8
    public final void e(Bundle bundle) {
        fl8 fl8Var = this.b;
        ((ni8) ((ko8) fl8Var).y).H.getClass();
        fl8Var.t1(bundle, System.currentTimeMillis());
    }

    @Override // defpackage.gl8
    public final void f(String str) {
        ni8 ni8Var = this.a;
        fe8 fe8Var = ni8Var.K;
        ni8.d(fe8Var);
        ni8Var.H.getClass();
        fe8Var.i1(SystemClock.elapsedRealtime(), str);
    }

    @Override // defpackage.gl8
    public final void g(String str) {
        ni8 ni8Var = this.a;
        fe8 fe8Var = ni8Var.K;
        ni8.d(fe8Var);
        ni8Var.H.getClass();
        fe8Var.h1(SystemClock.elapsedRealtime(), str);
    }

    @Override // defpackage.gl8
    public final long h() {
        qp8 qp8Var = this.a.F;
        ni8.e(qp8Var);
        return qp8Var.c2();
    }

    @Override // defpackage.gl8
    public final void i(String str, String str2, Bundle bundle) {
        fl8 fl8Var = this.a.J;
        ni8.f(fl8Var);
        fl8Var.u1(str, str2, bundle);
    }

    @Override // defpackage.gl8
    public final List j(String str, String str2) {
        fl8 fl8Var = this.b;
        ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
        ii8 ii8Var = ni8Var.D;
        yg8 yg8Var = ni8Var.C;
        ni8.g(ii8Var);
        if (ii8Var.m1()) {
            ni8.g(yg8Var);
            yg8Var.D.b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (xe4.i()) {
            ni8.g(yg8Var);
            yg8Var.D.b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        ii8 ii8Var2 = ni8Var.D;
        ni8.g(ii8Var2);
        ii8Var2.q1(atomicReference, 5000L, "get conditional user properties", new rd0(fl8Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return qp8.V1(list);
        }
        ni8.g(yg8Var);
        yg8Var.D.c(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // defpackage.gl8
    public final int k(String str) {
        fl8 fl8Var = this.b;
        fl8Var.getClass();
        lq7.i(str);
        ((ni8) ((ko8) fl8Var).y).getClass();
        return 25;
    }

    @Override // defpackage.gl8
    public final String l() {
        return (String) this.b.E.get();
    }

    @Override // defpackage.gl8
    public final String m() {
        return this.b.v1();
    }

    @Override // defpackage.gl8
    public final Map n(String str, String str2, boolean z) {
        fl8 fl8Var = this.b;
        ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
        ii8 ii8Var = ni8Var.D;
        yg8 yg8Var = ni8Var.C;
        ni8.g(ii8Var);
        if (ii8Var.m1()) {
            ni8.g(yg8Var);
            yg8Var.D.b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (xe4.i()) {
            ni8.g(yg8Var);
            yg8Var.D.b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        ii8 ii8Var2 = ni8Var.D;
        ni8.g(ii8Var2);
        ii8Var2.q1(atomicReference, 5000L, "get user properties", new ik8(fl8Var, atomicReference, str, str2, z));
        List<kp8> list = (List) atomicReference.get();
        if (list == null) {
            ni8.g(yg8Var);
            yg8Var.D.c(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        ok okVar = new ok(list.size());
        for (kp8 kp8Var : list) {
            Object objB = kp8Var.b();
            if (objB != null) {
                okVar.put(kp8Var.y, objB);
            }
        }
        return okVar;
    }
}
