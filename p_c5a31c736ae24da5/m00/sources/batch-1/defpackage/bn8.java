package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bn8 extends ag8 {
    public final wm8 A;
    public bg8 B;
    public volatile Boolean C;
    public final fm8 D;
    public ScheduledExecutorService E;
    public final eg0 F;
    public final ArrayList G;
    public final fm8 H;

    public bn8(ni8 ni8Var) {
        super(ni8Var);
        this.G = new ArrayList();
        this.F = new eg0(ni8Var.H);
        this.A = new wm8(this);
        this.D = new fm8(this, ni8Var, 0);
        this.H = new fm8(this, ni8Var, 1);
    }

    @Override // defpackage.ag8
    public final boolean j1() {
        return false;
    }

    public final void k1(AtomicReference atomicReference) {
        f1();
        h1();
        u1(new cr0(this, atomicReference, w1(false)));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056 */
    /* JADX WARN: Code duplicated, block: B:14:0x0059 */
    public final void l1(Bundle bundle) {
        boolean z;
        boolean zN1;
        f1();
        h1();
        sc8 sc8Var = new sc8(bundle);
        s1();
        ni8 ni8Var = (ni8) this.y;
        if (ni8Var.A.q1(null, xf8.b1)) {
            og8 og8VarI = ni8Var.i();
            ni8 ni8Var2 = (ni8) og8VarI.y;
            qp8 qp8Var = ni8Var2.F;
            yg8 yg8Var = ni8Var2.C;
            ni8.e(qp8Var);
            byte[] bArrK1 = qp8.K1(sc8Var);
            if (bArrK1 == null) {
                ni8.g(yg8Var);
                yg8Var.E.b("Null default event parameters; not writing to database");
            } else {
                if (bArrK1.length > 131072) {
                    ni8.g(yg8Var);
                    yg8Var.E.b("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zN1 = og8VarI.n1(bArrK1, 4);
                }
                if (zN1) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zN1 = false;
            if (zN1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        u1(new ik8(this, w1(false), z, sc8Var, bundle));
    }

    public final void m1() {
        f1();
        h1();
        if (x1()) {
            return;
        }
        if (n1()) {
            wm8 wm8Var = this.A;
            bn8 bn8Var = wm8Var.z;
            bn8Var.f1();
            Context context = ((ni8) bn8Var.y).x;
            synchronized (wm8Var) {
                try {
                    if (wm8Var.x) {
                        yg8 yg8Var = ((ni8) wm8Var.z.y).C;
                        ni8.g(yg8Var);
                        yg8Var.L.b("Connection attempt already in progress");
                        return;
                    } else {
                        if (wm8Var.y != null && (wm8Var.y.c() || wm8Var.y.isConnected())) {
                            yg8 yg8Var2 = ((ni8) wm8Var.z.y).C;
                            ni8.g(yg8Var2);
                            yg8Var2.L.b("Already awaiting connection attempt");
                            return;
                        }
                        wm8Var.y = new sg8(context, Looper.getMainLooper(), yp8.a(context), wo2.b, 93, wm8Var, wm8Var, null);
                        yg8 yg8Var3 = ((ni8) wm8Var.z.y).C;
                        ni8.g(yg8Var3);
                        yg8Var3.L.b("Connecting to remote service");
                        wm8Var.x = true;
                        lq7.l(wm8Var.y);
                        wm8Var.y.l();
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ni8 ni8Var = (ni8) this.y;
        if (ni8Var.A.j1()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = ni8Var.x.getPackageManager().queryIntentServices(new Intent().setClassName(ni8Var.x, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            yg8 yg8Var4 = ni8Var.C;
            ni8.g(yg8Var4);
            yg8Var4.D.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(ni8Var.x, "com.google.android.gms.measurement.AppMeasurementService"));
        wm8 wm8Var2 = this.A;
        bn8 bn8Var2 = wm8Var2.z;
        bn8Var2.f1();
        Context context2 = ((ni8) bn8Var2.y).x;
        k66 k66VarS = k66.s();
        synchronized (wm8Var2) {
            try {
                boolean z = wm8Var2.x;
                bn8 bn8Var3 = wm8Var2.z;
                if (z) {
                    yg8 yg8Var5 = ((ni8) bn8Var3.y).C;
                    ni8.g(yg8Var5);
                    yg8Var5.L.b("Connection attempt already in progress");
                } else {
                    yg8 yg8Var6 = ((ni8) bn8Var3.y).C;
                    ni8.g(yg8Var6);
                    yg8Var6.L.b("Using local app measurement service");
                    wm8Var2.x = true;
                    k66VarS.l(context2, intent, bn8Var3.A, 129);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean n1() {
        f1();
        h1();
        if (this.C == null) {
            f1();
            h1();
            ni8 ni8Var = (ni8) this.y;
            ph8 ph8Var = ni8Var.B;
            ni8.e(ph8Var);
            ph8Var.f1();
            boolean z = false;
            Boolean boolValueOf = !ph8Var.k1().contains("use_service") ? null : Boolean.valueOf(ph8Var.k1().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                jg8 jg8VarL = ((ni8) this.y).l();
                jg8VarL.h1();
                if (jg8VarL.K == 1) {
                    z = true;
                } else {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.L.b("Checking service availability");
                    qp8 qp8Var = ni8Var.F;
                    ni8.e(qp8Var);
                    int iB = wo2.b.b(((ni8) qp8Var.y).x, 12451000);
                    if (iB == 0) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.L.b("Service available");
                    } else if (iB == 1) {
                        yg8 yg8Var3 = ni8Var.C;
                        ni8.g(yg8Var3);
                        yg8Var3.L.b("Service missing");
                    } else if (iB != 2) {
                        if (iB != 3) {
                            yg8 yg8Var4 = ni8Var.C;
                            if (iB == 9) {
                                ni8.g(yg8Var4);
                                yg8Var4.G.b("Service invalid");
                            } else if (iB != 18) {
                                ni8.g(yg8Var4);
                                yg8Var4.G.c(Integer.valueOf(iB), "Unexpected service status");
                            } else {
                                ni8.g(yg8Var4);
                                yg8Var4.G.b("Service updating");
                            }
                        } else {
                            yg8 yg8Var5 = ni8Var.C;
                            ni8.g(yg8Var5);
                            yg8Var5.G.b("Service disabled");
                        }
                        z2 = false;
                    } else {
                        yg8 yg8Var6 = ni8Var.C;
                        ni8.g(yg8Var6);
                        yg8Var6.K.b("Service container out of date");
                        qp8 qp8Var2 = ni8Var.F;
                        ni8.e(qp8Var2);
                        if (qp8Var2.M1() >= 17443) {
                            z = boolValueOf == null;
                            z2 = false;
                        }
                    }
                    z = true;
                }
                if (!z && ni8Var.A.j1()) {
                    yg8 yg8Var7 = ni8Var.C;
                    ni8.g(yg8Var7);
                    yg8Var7.D.b("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    ph8 ph8Var2 = ni8Var.B;
                    ni8.e(ph8Var2);
                    ph8Var2.f1();
                    SharedPreferences.Editor editorEdit = ph8Var2.k1().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.C = Boolean.valueOf(z2);
        }
        return this.C.booleanValue();
    }

    public final void o1() {
        f1();
        h1();
        wm8 wm8Var = this.A;
        if (wm8Var.y != null && (wm8Var.y.isConnected() || wm8Var.y.c())) {
            wm8Var.y.n();
        }
        wm8Var.y = null;
        try {
            k66.s().x(((ni8) this.y).x, wm8Var);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.B = null;
    }

    public final boolean p1() {
        f1();
        h1();
        if (!n1()) {
            return true;
        }
        qp8 qp8Var = ((ni8) this.y).F;
        ni8.e(qp8Var);
        return qp8Var.M1() >= ((Integer) xf8.J0.a(null)).intValue();
    }

    public final boolean q1() {
        f1();
        h1();
        if (!n1()) {
            return true;
        }
        qp8 qp8Var = ((ni8) this.y).F;
        ni8.e(qp8Var);
        return qp8Var.M1() >= 241200;
    }

    public final void r1(ComponentName componentName) {
        f1();
        if (this.B != null) {
            this.B = null;
            yg8 yg8Var = ((ni8) this.y).C;
            ni8.g(yg8Var);
            yg8Var.L.c(componentName, "Disconnected from device MeasurementService");
            f1();
            m1();
        }
    }

    public final void s1() {
        ((ni8) this.y).getClass();
    }

    public final void t1() {
        f1();
        eg0 eg0Var = this.F;
        ((s9) eg0Var.z).getClass();
        eg0Var.y = SystemClock.elapsedRealtime();
        ((ni8) this.y).getClass();
        this.D.b(((Long) xf8.Y.a(null)).longValue());
    }

    public final void u1(Runnable runnable) {
        f1();
        if (x1()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.G;
        long size = arrayList.size();
        ni8 ni8Var = (ni8) this.y;
        ni8Var.getClass();
        if (size >= 1000) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.H.b(60000L);
            m1();
        }
    }

    public final void v1() {
        f1();
        ni8 ni8Var = (ni8) this.y;
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        a20 a20Var = yg8Var.L;
        ArrayList arrayList = this.G;
        a20Var.c(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.H.c();
    }

    public final uq8 w1(boolean z) {
        long jAbs;
        Pair pair;
        ni8 ni8Var = (ni8) this.y;
        ni8Var.getClass();
        jg8 jg8VarL = ni8Var.l();
        String strN = null;
        if (z) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            ni8 ni8Var2 = (ni8) yg8Var.y;
            ph8 ph8Var = ni8Var2.B;
            ni8.e(ph8Var);
            if (ph8Var.C != null) {
                ph8 ph8Var2 = ni8Var2.B;
                ni8.e(ph8Var2);
                gj1 gj1Var = ph8Var2.C;
                ph8 ph8Var3 = (ph8) gj1Var.B;
                ph8Var3.f1();
                ph8Var3.f1();
                long j = ((ph8) gj1Var.B).k1().getLong((String) gj1Var.y, 0L);
                if (j == 0) {
                    gj1Var.v();
                    jAbs = 0;
                } else {
                    ((ni8) ph8Var3.y).H.getClass();
                    jAbs = Math.abs(j - System.currentTimeMillis());
                }
                long j2 = gj1Var.x;
                if (jAbs < j2) {
                    pair = null;
                } else if (jAbs > j2 + j2) {
                    gj1Var.v();
                    pair = null;
                } else {
                    String string = ph8Var3.k1().getString((String) gj1Var.A, null);
                    long j3 = ph8Var3.k1().getLong((String) gj1Var.z, 0L);
                    gj1Var.v();
                    pair = (string == null || j3 <= 0) ? ph8.X : new Pair(string, Long.valueOf(j3));
                }
                if (pair != null && pair != ph8.X) {
                    String strValueOf = String.valueOf(pair.second);
                    String str = (String) pair.first;
                    strN = pa3.n(new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length()), strValueOf, ":", str);
                }
            }
        }
        return jg8VarL.k1(strN);
    }

    public final boolean x1() {
        f1();
        h1();
        return this.B != null;
    }

    /*  JADX ERROR: Type inference failed
        ooo0oOOo0o0Oo.oOooOO00oo0: Type inference error: updates count limit reached with updateSeq = 17971. Try increasing type updates limit count.
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:26)
        */
    public final void y1(defpackage.bg8 r67, defpackage.i4 r68, uq8 r69) {
        /*
            Method dump skipped, instruction units count: 1797
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn8.y1(bg8, i4, uq8):void");
    }

    public final void z1(hb8 hb8Var) {
        boolean zN1;
        f1();
        h1();
        ni8 ni8Var = (ni8) this.y;
        ni8Var.getClass();
        og8 og8VarI = ni8Var.i();
        ni8 ni8Var2 = (ni8) og8VarI.y;
        ni8.e(ni8Var2.F);
        byte[] bArrK1 = qp8.K1(hb8Var);
        if (bArrK1.length > 131072) {
            yg8 yg8Var = ni8Var2.C;
            ni8.g(yg8Var);
            yg8Var.E.b("Conditional user property too long for local database. Sending directly to service");
            zN1 = false;
        } else {
            zN1 = og8VarI.n1(bArrK1, 2);
        }
        u1(new wq5(this, w1(true), zN1, new hb8(hb8Var)));
    }
}
