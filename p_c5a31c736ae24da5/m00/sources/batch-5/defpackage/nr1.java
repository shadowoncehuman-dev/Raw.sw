package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.facebook.react.bridge.ReactMarker;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nr1 implements fy2, io7 {
    public final Context a;
    public bo7 b;
    public final File c;
    public WeakReference d;
    public final ax5 e;
    public final p07 f;
    public final nt0 g;
    public final rp7 h;
    public final UpdatesDatabase i;
    public final zm0 j;
    public final ni4 k;
    public final w06 l;
    public WeakReference m;
    public final LinkedHashMap n;
    public boolean o;
    public Long p;
    public Long q;
    public final hz6 r;
    public final boolean s;

    public nr1(Context context, bo7 bo7Var, File file) {
        context.getClass();
        this.a = context;
        this.b = bo7Var;
        this.c = file;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        ax5 ax5Var = new ax5(filesDir);
        this.e = ax5Var;
        p07 p07Var = new p07(ax5Var);
        this.f = p07Var;
        h37 h37VarA = a51.a();
        ra1 ra1Var = xj1.a;
        m91 m91Var = m91.x;
        nt0 nt0VarC = zj4.c(u53.D(h37VarA, m91Var));
        this.g = nt0VarC;
        this.h = new rp7(ax5Var, p07Var, gl0.f1(sp7.C), nt0VarC);
        ph4 ph4Var = UpdatesDatabase.l;
        UpdatesDatabase updatesDatabase = UpdatesDatabase.m;
        if (updatesDatabase == null) {
            synchronized (ph4Var) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                b66 b66VarK = u53.k(applicationContext, UpdatesDatabase.class, "updates.db");
                Executor executorO0 = m91Var.o0();
                b66VarK.f = executorO0 == null ? new wj1(m91Var) : executorO0;
                b66VarK.a(new ge4[]{UpdatesDatabase.n, UpdatesDatabase.o, UpdatesDatabase.p, UpdatesDatabase.q, UpdatesDatabase.r, UpdatesDatabase.s, UpdatesDatabase.t, UpdatesDatabase.u, UpdatesDatabase.v});
                b66VarK.p = false;
                b66VarK.q = true;
                updatesDatabase = (UpdatesDatabase) b66VarK.b();
                UpdatesDatabase.m = updatesDatabase;
            }
        }
        UpdatesDatabase updatesDatabase2 = updatesDatabase;
        this.i = updatesDatabase2;
        this.j = ua1.a();
        this.k = new ni4();
        this.l = new w06();
        this.m = new WeakReference(null);
        this.n = new LinkedHashMap();
        this.r = new hz6(context, this.b, updatesDatabase2, file, y(), z(), ax5Var, new jm4(13, this), nt0VarC);
        this.s = true;
    }

    public static final void x(nr1 nr1Var, boolean z, ko3 ko3Var) {
        nr1Var.h.a(new q06(nr1Var.a, nr1Var.d, nr1Var.b, nr1Var.e, nr1Var.i, nr1Var.c, nr1Var.y(), nr1Var.z(), new jd(16, nr1Var), new i1(5, nr1Var), z, nr1Var.l, ko3Var, nr1Var.g));
    }

    public final String a() {
        lo3 lo3Var = this.r.K;
        if (lo3Var != null) {
            return lo3Var.a();
        }
        return null;
    }

    public final String b() throws Throwable {
        qj8.y(ar1.x, new z7(5, null, this));
        lo3 lo3Var = this.r.K;
        if (lo3Var != null) {
            return lo3Var.b();
        }
        return null;
    }

    public final void c(rg1 rg1Var) {
        rg1Var.getClass();
        hz6 hz6Var = this.r;
        hz6Var.getClass();
        if (hz6Var.L != null) {
            return;
        }
        mt1 mt1Var = hz6Var.M;
        mt1Var.getClass();
        ReactMarker.addListener(mt1Var.e);
        mt1Var.d = true;
    }

    public final void d(k50 k50Var) {
        this.d = new WeakReference(k50Var.getCurrentActivity());
    }

    public final p07 e() {
        return this.f;
    }

    public final boolean f() {
        return this.s;
    }

    public final void g(Map map) throws JSONException, CodedException {
        if (!pb6.H(this.b.j, map)) {
            throw new CodedException("ERR_UPDATES_RUNTIME_OVERRIDE", "Invalid update requestHeaders override: " + map + ". Override keys must be declared in `updates.requestHeaders` in your app config at build time. Add the key to `updates.requestHeaders` and rebuild the app.", null);
        }
        Context context = this.a;
        context.getClass();
        co7 co7VarS = g07.s(context);
        if (co7VarS == null) {
            co7VarS = new co7(null, null);
        }
        Uri uri = co7VarS.a;
        co7 co7Var = (uri == null && map == null) ? null : new co7(uri, map);
        SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.updates.prefs", 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (co7Var != null) {
            JSONObject jSONObject = new JSONObject();
            Uri uri2 = co7Var.a;
            if (uri2 != null) {
                jSONObject.put("updateUrl", uri2.toString());
            }
            Map map2 = co7Var.b;
            if (map2 != null) {
                jSONObject.put("requestHeaders", new JSONObject(map2));
            }
            editorEdit.putString("updatesConfigOverride", jSONObject.toString());
        } else {
            editorEdit.remove("updatesConfigOverride");
        }
        editorEdit.apply();
        this.b = new bo7(context, pb6.s(context), co7Var);
    }

    public final Map getRequestHeaders() {
        return this.b.i;
    }

    public final void h(co7 co7Var) throws JSONException, CodedException {
        if (!this.b.q) {
            throw new CodedException("ERR_UPDATES_RUNTIME_OVERRIDE", "Must set disableAntiBrickingMeasures configuration to use updates overriding", null);
        }
        Context context = this.a;
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.updates.prefs", 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (co7Var != null) {
            JSONObject jSONObject = new JSONObject();
            Uri uri = co7Var.a;
            if (uri != null) {
                jSONObject.put("updateUrl", uri.toString());
            }
            Map map = co7Var.b;
            if (map != null) {
                jSONObject.put("requestHeaders", new JSONObject(map));
            }
            editorEdit.putString("updatesConfigOverride", jSONObject.toString());
        } else {
            editorEdit.remove("updatesConfigOverride");
        }
        editorEdit.apply();
        this.b = new bo7(context, pb6.s(context), co7Var);
    }

    public final void i() {
        this.h.c();
    }

    public final WeakReference j() {
        return this.m;
    }

    public final Object k(no7 no7Var) throws Exception {
        xc0 xc0Var = new xc0(1, ej2.u(no7Var));
        xc0Var.u();
        this.h.a(new g32(this.a, this.b, this.e, this.i, this.c, y(), z(), this.r.R(), this.g, new kr1(xc0Var, 1)));
        return xc0Var.s();
    }

    public final Object l(ui uiVar) {
        xc0 xc0Var = new xc0(1, ej2.u(uiVar));
        xc0Var.u();
        if (this.r.R() != null) {
            x(this, true, new mr1(xc0Var));
        } else {
            xc0Var.resumeWith(new z46(new lr1("ERR_UPDATES_RELOAD", "Cannot relaunch without a launched update.", null)));
        }
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    public final void m(Exception exc) {
        hz6 hz6Var = this.r;
        hz6Var.getClass();
        mt1 mt1Var = hz6Var.M;
        mt1Var.getClass();
        if (mt1Var.d) {
            mt1Var.a.b(dr0.i("ErrorRecovery: exception encountered: ", exc.getLocalizedMessage()), exc, ho7.F, null);
            mt1Var.a().sendMessage(mt1Var.a().obtainMessage(0, exc));
        }
    }

    public final String n() {
        return this.b.d;
    }

    public final Object o(String str, String str2, lo7 lo7Var) {
        xc0 xc0Var = new xc0(1, ej2.u(lo7Var));
        xc0Var.u();
        qj8.q(this.g, null, null, new ar(this, str, str2, xc0Var, null), 3);
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027 */
    public final ey2 p() {
        yn1 yn1Var;
        hz6 hz6Var = this.r;
        rn7 rn7VarR = hz6Var.R();
        Long l = this.p;
        if (l != null) {
            long jLongValue = l.longValue();
            Long l2 = this.q;
            if (l2 != null) {
                yn1Var = new yn1(ak4.D(l2.longValue() - jLongValue, bo1.A));
            } else {
                yn1Var = null;
            }
        } else {
            yn1Var = null;
        }
        aq1 aq1Var = pb6.k;
        aq1 aq1VarU = pb6.u(this.a, this.b);
        rn7 rn7VarD = aq1VarU != null ? aq1VarU.d() : null;
        Exception exc = hz6Var.L;
        lo3 lo3Var = hz6Var.K;
        boolean zE = lo3Var != null ? lo3Var.e() : false;
        bo7 bo7Var = this.b;
        boolean z = zE;
        String str = bo7Var.d;
        ao7 ao7Var = bo7Var.f;
        Map map = bo7Var.i;
        lo3 lo3Var2 = hz6Var.K;
        return new ey2(rn7VarR, yn1Var, rn7VarD, exc, true, z, str, ao7Var, map, lo3Var2 != null ? lo3Var2.d() : null, this.h.f);
    }

    public final Object q(mo7 mo7Var) {
        xc0 xc0Var = new xc0(1, ej2.u(mo7Var));
        xc0Var.u();
        qj8.q(this.g, null, null, new li(this, xc0Var, null, 6), 3);
        return xc0Var.s();
    }

    public final w06 r() {
        return this.l;
    }

    public final wo7 s(wi wiVar) {
        String strE = dr0.e();
        this.n.put(strE, wiVar);
        return new pm4(12, strE);
    }

    public final synchronized void start() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.p = Long.valueOf(System.currentTimeMillis());
        File filesDir = this.a.getFilesDir();
        filesDir.getClass();
        new g36(filesDir).g(new Date(new Date().getTime() - 86400000), new ul(17));
        this.h.a(this.r);
    }

    public final void t(WeakReference weakReference) {
        this.m = weakReference;
    }

    public final UUID u() {
        aq1 aq1Var = pb6.k;
        aq1 aq1VarU = pb6.u(this.a, this.b);
        rn7 rn7VarD = aq1VarU != null ? aq1VarU.d() : null;
        if (rn7VarD != null) {
            return rn7VarD.a;
        }
        return null;
    }

    public final Object v(no7 no7Var) throws Exception {
        xc0 xc0Var = new xc0(1, ej2.u(no7Var));
        xc0Var.u();
        this.h.a(new uf0(this.a, this.b, this.i, this.e, y(), z(), this.r.R(), new kr1(xc0Var, 0)));
        return xc0Var.s();
    }

    public final UUID w() {
        rn7 rn7VarR = this.r.R();
        if (rn7VarR != null) {
            return rn7VarR.a;
        }
        return null;
    }

    public final bo0 y() {
        Context context = this.a;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        String string = new ba5(context, 12).J0().toString();
        string.getClass();
        return new bo0(filesDir, string, this.b, this.e, this.i);
    }

    public final zu4 z() throws Exception {
        String str = this.b.d;
        if (str == null || str.length() == 0) {
            throw new Exception("No runtime version provided in configuration");
        }
        bo7 bo7Var = this.b;
        s58 s58Var = new s58(str, 18, bo7Var);
        z98 z98Var = new z98(22, bo7Var);
        int i = bo7Var.r;
        fa2 fa2Var = new fa2();
        fa2Var.x = i;
        if (i >= 2) {
            return new zu4(s58Var, z98Var, fa2Var, 8);
        }
        p70.g("Cannot initialize ReaperSelectionPolicyFilterAware with maxUpdatesToKeep < 2");
        throw null;
    }
}
