package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vd0 implements kf7 {
    public final j18 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final ck4 e;
    public final ck4 f;
    public final int g;

    public vd0(Context context, ck4 ck4Var, ck4 ck4Var2) {
        gd3 gd3Var = new gd3();
        xs xsVar = xs.a;
        gd3Var.a(kz.class, xsVar);
        gd3Var.a(tt.class, xsVar);
        at atVar = at.a;
        gd3Var.a(fx3.class, atVar);
        gd3Var.a(eu.class, atVar);
        ys ysVar = ys.a;
        gd3Var.a(wi0.class, ysVar);
        gd3Var.a(ut.class, ysVar);
        ws wsVar = ws.a;
        gd3Var.a(fa.class, wsVar);
        gd3Var.a(rt.class, wsVar);
        zs zsVar = zs.a;
        gd3Var.a(yw3.class, zsVar);
        gd3Var.a(du.class, zsVar);
        bt btVar = bt.a;
        gd3Var.a(om4.class, btVar);
        gd3Var.a(gu.class, btVar);
        gd3Var.d = true;
        this.a = new j18(20, gd3Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(b90.c);
        this.e = ck4Var2;
        this.f = ck4Var;
        this.g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(dr0.i("Invalid url: ", str), e);
        }
    }

    public final xt a(xt xtVar) {
        int type;
        int subtype;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        sa6 sa6VarC = xtVar.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map = (HashMap) sa6VarC.D;
        if (map == null) {
            a66.m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("sdk-version", String.valueOf(i));
        sa6VarC.s("model", Build.MODEL);
        sa6VarC.s("hardware", Build.HARDWARE);
        sa6VarC.s("device", Build.DEVICE);
        sa6VarC.s("product", Build.PRODUCT);
        sa6VarC.s("os-uild", Build.ID);
        sa6VarC.s("manufacturer", Build.MANUFACTURER);
        sa6VarC.s("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = (HashMap) sa6VarC.D;
        if (map2 == null) {
            a66.m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = nm4.x;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map3 = (HashMap) sa6VarC.D;
        if (map3 == null) {
            a66.m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("net-type", String.valueOf(type));
        if (activeNetworkInfo == null) {
            SparseArray sparseArray2 = mm4.x;
            subtype = 0;
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray3 = mm4.x;
                subtype = 100;
            } else if (((mm4) mm4.x.get(subtype)) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = (HashMap) sa6VarC.D;
        if (map4 == null) {
            a66.m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        sa6VarC.s("country", Locale.getDefault().getCountry());
        sa6VarC.s("locale", Locale.getDefault().getLanguage());
        Context context = this.c;
        sa6VarC.s("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
        try {
            i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            f66.l("CctTransportBackend", "Unable to find version code for package", e);
        }
        sa6VarC.s("application_build", Integer.toString(i2));
        return sa6VarC.x();
    }
}
