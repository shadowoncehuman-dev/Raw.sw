package defpackage;

import android.content.Context;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hi1 implements fy2, io7 {
    public final Context a;
    public final Exception b;
    public WeakReference c;
    public final nt0 d;
    public final ax5 e;
    public final p07 f;
    public final rp7 g;
    public boolean h;
    public Long i;
    public Long j;
    public po4 k;
    public final zm0 l;
    public final ni4 m;
    public WeakReference n;

    public hi1(Context context, Exception exc) {
        context.getClass();
        this.a = context;
        this.b = exc;
        h37 h37VarA = a51.a();
        ra1 ra1Var = xj1.a;
        nt0 nt0VarC = zj4.c(u53.D(h37VarA, m91.x));
        this.d = nt0VarC;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        ax5 ax5Var = new ax5(filesDir);
        this.e = ax5Var;
        p07 p07Var = new p07(ax5Var);
        this.f = p07Var;
        this.g = new rp7(ax5Var, p07Var, zk.z0(new sp7[]{sp7.x, sp7.A}), nt0VarC);
        this.l = ua1.a();
        this.m = new ni4();
        this.n = new WeakReference(null);
    }

    @Override // defpackage.fy2
    public final String a() {
        if (this.k != null) {
            return "index.android.bundle";
        }
        return null;
    }

    @Override // defpackage.fy2
    public final String b() {
        qj8.z(new z7(4, null, this));
        return null;
    }

    @Override // defpackage.fy2
    public final void c(rg1 rg1Var) {
        rg1Var.getClass();
    }

    @Override // defpackage.fy2
    public final void d(k50 k50Var) {
        this.c = new WeakReference(k50Var.getCurrentActivity());
    }

    @Override // defpackage.fy2
    public final p07 e() {
        return this.f;
    }

    @Override // defpackage.fy2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.fy2
    public final void g(Map map) throws gi1 {
        throw new gi1("Updates.setUpdateRequestHeadersOverride() is not supported when expo-updates is not enabled.", null);
    }

    @Override // defpackage.io7
    public final Map getRequestHeaders() {
        return null;
    }

    @Override // defpackage.fy2
    public final void h(co7 co7Var) throws gi1 {
        throw new gi1("Updates.setUpdateURLAndRequestHeadersOverride() is not supported when expo-updates is not enabled.", null);
    }

    @Override // defpackage.fy2
    public final void i() {
        this.g.c();
    }

    @Override // defpackage.fy2
    public final WeakReference j() {
        return this.n;
    }

    @Override // defpackage.fy2
    public final Object k(no7 no7Var) throws gi1 {
        throw new gi1("Updates.fetchUpdateAsync() is not supported when expo-updates is not enabled.", null);
    }

    @Override // defpackage.fy2
    public final Object l(ui uiVar) {
        xc0 xc0Var = new xc0(1, ej2.u(uiVar));
        xc0Var.u();
        this.g.a(new kw5(this.a, this.c, new z98(14, xc0Var), this.d));
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    @Override // defpackage.io7
    public final String n() {
        return null;
    }

    @Override // defpackage.fy2
    public final Object o(String str, String str2, lo7 lo7Var) throws gi1 {
        throw new gi1("Updates.setExtraParamAsync() is not supported when expo-updates is not enabled.", null);
    }

    @Override // defpackage.fy2
    public final ey2 p() {
        Long l = this.i;
        yn1 yn1Var = null;
        if (l != null) {
            long jLongValue = l.longValue();
            Long l2 = this.j;
            if (l2 != null) {
                yn1Var = new yn1(ak4.D(l2.longValue() - jLongValue, bo1.A));
            }
        }
        return new ey2(null, yn1Var, null, this.b, false, this.k != null, null, ao7.x, er1.x, null, this.g.f);
    }

    @Override // defpackage.fy2
    public final Object q(mo7 mo7Var) throws gi1 {
        throw new gi1("Updates.getExtraParamsAsync() is not supported when expo-updates is not enabled.", null);
    }

    @Override // defpackage.fy2
    public final w06 r() {
        return null;
    }

    @Override // defpackage.io7
    public final wo7 s(wi wiVar) {
        return new pr2(22);
    }

    @Override // defpackage.fy2
    public final synchronized void start() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.i = Long.valueOf(System.currentTimeMillis());
        this.k = new po4(this.a, this.e, this.b, this.d);
        this.j = Long.valueOf(System.currentTimeMillis());
        synchronized (this) {
            qj8.q(this.d, null, null, new xl(7, null, this), 3);
        }
    }

    @Override // defpackage.fy2
    public final void t(WeakReference weakReference) {
        this.n = weakReference;
    }

    @Override // defpackage.io7
    public final UUID u() {
        return null;
    }

    @Override // defpackage.fy2
    public final Object v(no7 no7Var) throws gi1 {
        throw new gi1("Updates.checkForUpdateAsync() is not supported when expo-updates is not enabled.", null);
    }

    @Override // defpackage.io7
    public final UUID w() {
        return null;
    }

    @Override // defpackage.fy2
    public final void m(Exception exc) {
    }
}
