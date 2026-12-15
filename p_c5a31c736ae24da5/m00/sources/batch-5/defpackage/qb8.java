package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qb8 extends ko8 {
    public String A;
    public ob8 B;
    public Boolean C;
    public Boolean z;

    public final boolean h1(String str) {
        return "1".equals(this.B.S(str, "gaia_collection_enabled"));
    }

    public final boolean i1(String str) {
        return "1".equals(this.B.S(str, "measurement.event_sampling_enabled"));
    }

    public final boolean j1() {
        if (this.z == null) {
            Boolean boolS1 = s1("app_measurement_lite");
            this.z = boolS1;
            if (boolS1 == null) {
                this.z = Boolean.FALSE;
            }
        }
        return this.z.booleanValue() || !((ni8) ((ko8) this).y).y;
    }

    public final String k1(String str) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            lq7.l(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.c(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e2) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(e2, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e3) {
            yg8 yg8Var3 = ni8Var.C;
            ni8.g(yg8Var3);
            yg8Var3.D.c(e3, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e4) {
            yg8 yg8Var4 = ni8Var.C;
            ni8.g(yg8Var4);
            yg8Var4.D.c(e4, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final void l1() {
        ((ni8) ((ko8) this).y).getClass();
    }

    public final String m1(String str, wf8 wf8Var) {
        return TextUtils.isEmpty(str) ? (String) wf8Var.a(null) : (String) wf8Var.a(this.B.S(str, wf8Var.a));
    }

    public final long n1(String str, wf8 wf8Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) wf8Var.a(null)).longValue();
        }
        String strS = this.B.S(str, wf8Var.a);
        if (TextUtils.isEmpty(strS)) {
            return ((Long) wf8Var.a(null)).longValue();
        }
        try {
            return ((Long) wf8Var.a(Long.valueOf(Long.parseLong(strS)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) wf8Var.a(null)).longValue();
        }
    }

    public final int o1(String str, wf8 wf8Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) wf8Var.a(null)).intValue();
        }
        String strS = this.B.S(str, wf8Var.a);
        if (TextUtils.isEmpty(strS)) {
            return ((Integer) wf8Var.a(null)).intValue();
        }
        try {
            return ((Integer) wf8Var.a(Integer.valueOf(Integer.parseInt(strS)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) wf8Var.a(null)).intValue();
        }
    }

    public final double p1(String str, wf8 wf8Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) wf8Var.a(null)).doubleValue();
        }
        String strS = this.B.S(str, wf8Var.a);
        if (TextUtils.isEmpty(strS)) {
            return ((Double) wf8Var.a(null)).doubleValue();
        }
        try {
            return ((Double) wf8Var.a(Double.valueOf(Double.parseDouble(strS)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) wf8Var.a(null)).doubleValue();
        }
    }

    public final boolean q1(String str, wf8 wf8Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) wf8Var.a(null)).booleanValue();
        }
        String strS = this.B.S(str, wf8Var.a);
        return TextUtils.isEmpty(strS) ? ((Boolean) wf8Var.a(null)).booleanValue() : ((Boolean) wf8Var.a(Boolean.valueOf("1".equals(strS)))).booleanValue();
    }

    public final Bundle r1() {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        try {
            Context context = ni8Var.x;
            Context context2 = ni8Var.x;
            yg8 yg8Var = ni8Var.C;
            if (context.getPackageManager() == null) {
                ni8.g(yg8Var);
                yg8Var.D.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoB = m68.a(context2).b(128, context2.getPackageName());
            if (applicationInfoB != null) {
                return applicationInfoB.metaData;
            }
            ni8.g(yg8Var);
            yg8Var.D.b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean s1(String str) {
        lq7.i(str);
        Bundle bundleR1 = r1();
        if (bundleR1 != null) {
            if (bundleR1.containsKey(str)) {
                return Boolean.valueOf(bundleR1.getBoolean(str));
            }
            return null;
        }
        yg8 yg8Var = ((ni8) ((ko8) this).y).C;
        ni8.g(yg8Var);
        yg8Var.D.b("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean t1() {
        ((ni8) ((ko8) this).y).getClass();
        Boolean boolS1 = s1("firebase_analytics_collection_deactivated");
        return boolS1 != null && boolS1.booleanValue();
    }

    public final boolean u1() {
        Boolean boolS1 = s1("google_analytics_automatic_screen_reporting_enabled");
        return boolS1 == null || boolS1.booleanValue();
    }

    public final pj8 v1(String str, boolean z) {
        Object obj;
        lq7.i(str);
        ni8 ni8Var = (ni8) ((ko8) this).y;
        Bundle bundleR1 = r1();
        if (bundleR1 == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleR1.get(str);
        }
        pj8 pj8Var = pj8.UNINITIALIZED;
        if (obj == null) {
            return pj8Var;
        }
        if (Boolean.TRUE.equals(obj)) {
            return pj8.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return pj8.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return pj8.POLICY;
        }
        yg8 yg8Var2 = ni8Var.C;
        ni8.g(yg8Var2);
        yg8Var2.G.c(str, "Invalid manifest metadata for");
        return pj8Var;
    }
}
