package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import io.sentry.a2;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qp8 extends lj8 {
    public static final String[] G = {"firebase_", "google_", "ga_"};
    public static final String[] H = {"_err"};
    public SecureRandom A;
    public final AtomicLong B;
    public int C;
    public z34 D;
    public Boolean E;
    public Integer F;

    public qp8(ni8 ni8Var) {
        super(ni8Var);
        this.F = null;
        this.B = new AtomicLong(0L);
    }

    public static boolean C1(String str) {
        String str2 = (String) xf8.r0.a(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    public static boolean E1(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean F1(String str, String[] strArr) {
        lq7.l(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] K1(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList V1(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hb8 hb8Var = (hb8) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", hb8Var.x);
            bundle.putString("origin", hb8Var.y);
            bundle.putLong("creation_timestamp", hb8Var.A);
            bundle.putString("name", hb8Var.z.y);
            Object objB = hb8Var.z.b();
            lq7.l(objB);
            ek8.O(bundle, objB);
            bundle.putBoolean("active", hb8Var.B);
            String str = hb8Var.C;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            uc8 uc8Var = hb8Var.D;
            if (uc8Var != null) {
                bundle.putString("timed_out_event_name", uc8Var.x);
                sc8 sc8Var = uc8Var.y;
                if (sc8Var != null) {
                    bundle.putBundle("timed_out_event_params", sc8Var.f());
                }
            }
            bundle.putLong("trigger_timeout", hb8Var.E);
            uc8 uc8Var2 = hb8Var.F;
            if (uc8Var2 != null) {
                bundle.putString("triggered_event_name", uc8Var2.x);
                sc8 sc8Var2 = uc8Var2.y;
                if (sc8Var2 != null) {
                    bundle.putBundle("triggered_event_params", sc8Var2.f());
                }
            }
            bundle.putLong("triggered_timestamp", hb8Var.z.z);
            bundle.putLong("time_to_live", hb8Var.G);
            uc8 uc8Var3 = hb8Var.H;
            if (uc8Var3 != null) {
                bundle.putString("expired_event_name", uc8Var3.x);
                sc8 sc8Var3 = uc8Var3.y;
                if (sc8Var3 != null) {
                    bundle.putBundle("expired_event_params", sc8Var3.f());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean W1(Context context) {
        ActivityInfo receiverInfo;
        lq7.l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void X1(pl8 pl8Var, Bundle bundle, boolean z) {
        if (bundle != null && pl8Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = pl8Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = pl8Var.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", pl8Var.c);
                return;
            }
            z = false;
        }
        if (bundle != null && pl8Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static final boolean Z1(int i, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean e2(String str) {
        lq7.i(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static String l1(String str, int i, boolean z) {
        if (str != null) {
            if (str.codePointCount(0, str.length()) <= i) {
                return str;
            }
            if (z) {
                return str.substring(0, str.offsetByCodePoints(0, i)).concat("...");
            }
        }
        return null;
    }

    public static boolean o2(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static void w1(op8 op8Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        Z1(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        op8Var.b(str, "_err", bundle);
    }

    public static MessageDigest x1() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static long y1(byte[] bArr) {
        lq7.l(bArr);
        int length = bArr.length;
        long j = 0;
        if (length <= 0) {
            a2.f();
            return 0L;
        }
        int i = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    public static boolean z1(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final z34 A1() {
        b44 y34Var;
        Object objInvoke;
        if (this.D == null) {
            Context context = ((ni8) ((ko8) this).y).x;
            context.getClass();
            StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
            int i = Build.VERSION.SDK_INT;
            h8 h8Var = h8.a;
            sb.append(i >= 33 ? h8Var.a() : 0);
            Log.d("MeasurementManager", sb.toString());
            if ((i >= 33 ? h8Var.a() : 0) >= 5) {
                Object systemService = context.getSystemService((Class<Object>) is.h());
                systemService.getClass();
                y34Var = new y34(is.d(systemService));
            } else {
                g8 g8Var = g8.a;
                if (((i == 31 || i == 32) ? g8Var.a() : 0) >= 9) {
                    try {
                        objInvoke = new z31(3, context).invoke(context);
                    } catch (NoClassDefFoundError unused) {
                        StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                        int i2 = Build.VERSION.SDK_INT;
                        sb2.append((i2 == 31 || i2 == 32) ? g8Var.a() : 0);
                        Log.d("MeasurementManager", sb2.toString());
                        objInvoke = null;
                    }
                    y34Var = (b44) objInvoke;
                } else {
                    y34Var = null;
                }
            }
            this.D = y34Var != null ? new z34(y34Var) : null;
        }
        return this.D;
    }

    public final long B1() {
        long j;
        Object e;
        Integer num;
        f1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        jg8 jg8VarL = ni8Var.l();
        yg8 yg8Var = ni8Var.C;
        if (!C1(jg8VarL.m1())) {
            return 0L;
        }
        int i = Build.VERSION.SDK_INT;
        boolean zBooleanValue = false;
        Integer num2 = null;
        if (i < 30) {
            j = 4;
        } else if (m5.a() < 4) {
            j = 8;
        } else {
            j = ((i < 30 || m5.a() <= 3) ? 0 : m5.z()) < ((Integer) xf8.l0.a(null)).intValue() ? 16L : 0L;
        }
        if (!D1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j |= 2;
        }
        if (j == 0) {
            if (this.E != null) {
                zBooleanValue = this.E.booleanValue();
            } else {
                z34 z34VarA1 = A1();
                if (z34VarA1 != null) {
                    try {
                        num = (Integer) z34VarA1.b().get(10000L, TimeUnit.MILLISECONDS);
                        try {
                            if (num != null && num.intValue() == 1) {
                                zBooleanValue = true;
                            }
                            this.E = Boolean.valueOf(zBooleanValue);
                        } catch (InterruptedException e2) {
                            e = e2;
                            num2 = num;
                            ni8.g(yg8Var);
                            yg8Var.G.c(e, "Measurement manager api exception");
                            this.E = Boolean.FALSE;
                            num = num2;
                        } catch (CancellationException e3) {
                            e = e3;
                            num2 = num;
                            ni8.g(yg8Var);
                            yg8Var.G.c(e, "Measurement manager api exception");
                            this.E = Boolean.FALSE;
                            num = num2;
                        } catch (ExecutionException e4) {
                            e = e4;
                            num2 = num;
                            ni8.g(yg8Var);
                            yg8Var.G.c(e, "Measurement manager api exception");
                            this.E = Boolean.FALSE;
                            num = num2;
                        } catch (TimeoutException e5) {
                            e = e5;
                            num2 = num;
                            ni8.g(yg8Var);
                            yg8Var.G.c(e, "Measurement manager api exception");
                            this.E = Boolean.FALSE;
                            num = num2;
                        }
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e6) {
                        e = e6;
                    }
                    ni8.g(yg8Var);
                    yg8Var.L.c(num, "Measurement manager api status result");
                    zBooleanValue = this.E.booleanValue();
                }
            }
            if (!zBooleanValue) {
                j = 64;
            }
        }
        if (j == 0) {
            return 1L;
        }
        return j;
    }

    public final boolean D1(String str) {
        f1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (m68.a(ni8Var.x).a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.K.c(str, "Permission not granted");
        return false;
    }

    public final boolean G1(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((ni8) ((ko8) this).y).A.k1("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle H1(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objN1 = n1(bundle.get(str), str);
                if (objN1 == null) {
                    ni8 ni8Var = (ni8) ((ko8) this).y;
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.I.c(ni8Var.G.b(str), "Param value can't be null");
                } else {
                    v1(bundle2, str, objN1);
                }
            }
        }
        return bundle2;
    }

    public final uc8 I1(String str, Bundle bundle, String str2, long j, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (k2(str) != 0) {
            ni8 ni8Var = (ni8) ((ko8) this).y;
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.c(ni8Var.G.c(str), "Invalid conditional property event name");
            a66.i();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleO1 = o1(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleO1 = H1(bundleO1);
        }
        lq7.l(bundleO1);
        return new uc8(str, new sc8(bundleO1), str2, j);
    }

    public final boolean J1(Context context, String str) {
        Signature[] signatureArr;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoC = m68.a(context).c(64, str);
            if (packageInfoC == null || (signatureArr = packageInfoC.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.c(e, "Package name not found");
            return true;
        } catch (CertificateException e2) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(e2, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean L1(int i) {
        Boolean bool = ((ni8) ((ko8) this).y).j().C;
        if (M1() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int M1() {
        if (this.F == null) {
            ni8 ni8Var = (ni8) ((ko8) this).y;
            wo2 wo2Var = wo2.b;
            Context context = ni8Var.x;
            wo2Var.getClass();
            int i = bp2.e;
            int i2 = 0;
            try {
                i2 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.F = Integer.valueOf(i2 / 1000);
        }
        return this.F.intValue();
    }

    public final void N1(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(Long.valueOf(j2), "Params already contained engagement");
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    public final void O1(String str, ud8 ud8Var) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning string value to wrapper");
        }
    }

    public final void P1(ud8 ud8Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning long value to wrapper");
        }
    }

    public final void Q1(ud8 ud8Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning int value to wrapper");
        }
    }

    public final void R1(ud8 ud8Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning byte array to wrapper");
        }
    }

    public final void S1(ud8 ud8Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning boolean value to wrapper");
        }
    }

    public final void T1(ud8 ud8Var, Bundle bundle) {
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning bundle value to wrapper");
        }
    }

    public final void U1(ud8 ud8Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning bundle list to wrapper");
        }
    }

    public final String Y1() {
        byte[] bArr = new byte[16];
        d2().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Object a2(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return l1(obj.toString(), i, z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleH1 = H1((Bundle) parcelable);
                if (!bundleH1.isEmpty()) {
                    arrayList.add(bundleH1);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int b2(String str) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if ("_ldl".equals(str)) {
            ni8Var.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            ni8Var.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            ni8Var.getClass();
            return 100;
        }
        ni8Var.getClass();
        return 36;
    }

    public final long c2() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.B;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.B;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((ni8) ((ko8) this).y).H.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.C + 1;
            this.C = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    public final SecureRandom d2() {
        f1();
        if (this.A == null) {
            this.A = new SecureRandom();
        }
        return this.A;
    }

    public final Bundle f2(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = uri.getQueryParameter("gbraid");
                    queryParameter6 = uri.getQueryParameter("utm_id");
                    queryParameter7 = uri.getQueryParameter("dclid");
                    queryParameter8 = uri.getQueryParameter("srsltid");
                    queryParameter9 = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("gbraid", queryParameter5);
                }
                String queryParameter10 = uri.getQueryParameter("gad_source");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("gad_source", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString("term", queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString("content", queryParameter12);
                }
                String queryParameter13 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter13)) {
                    bundle.putString("aclid", queryParameter13);
                }
                String queryParameter14 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter14)) {
                    bundle.putString("cp1", queryParameter14);
                }
                String queryParameter15 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter15)) {
                    bundle.putString("anid", queryParameter15);
                }
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("campaign_id", queryParameter6);
                }
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("dclid", queryParameter7);
                }
                String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter16)) {
                    bundle.putString("source_platform", queryParameter16);
                }
                String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter17)) {
                    bundle.putString("creative_format", queryParameter17);
                }
                String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter18)) {
                    bundle.putString("marketing_tactic", queryParameter18);
                }
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("srsltid", queryParameter8);
                }
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("sfmc_id", queryParameter9);
                }
                for (String str : uri.getQueryParameterNames()) {
                    if (str.startsWith("gad_")) {
                        String queryParameter19 = uri.getQueryParameter(str);
                        if (!TextUtils.isEmpty(queryParameter19)) {
                            bundle.putString(str, queryParameter19);
                        }
                    }
                }
                return bundle;
            } catch (UnsupportedOperationException e) {
                yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                ni8.g(yg8Var);
                yg8Var.G.c(e, "Install referrer url isn't a hierarchical URI");
            }
        }
        return null;
    }

    public final boolean g2(String str, String str2) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (str2 == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.F.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.F.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            yg8 yg8Var3 = ni8Var.C;
            ni8.g(yg8Var3);
            yg8Var3.F.d(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                yg8 yg8Var4 = ni8Var.C;
                ni8.g(yg8Var4);
                yg8Var4.F.d(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean h1() {
        return true;
    }

    public final boolean h2(String str, String str2) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (str2 == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.F.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.F.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                yg8 yg8Var3 = ni8Var.C;
                ni8.g(yg8Var3);
                yg8Var3.F.d(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                yg8 yg8Var4 = ni8Var.C;
                ni8.g(yg8Var4);
                yg8Var4.F.d(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean i2(String str, String[] strArr, String[] strArr2, String str2) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (str2 == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.F.c(str, "Name is required and can't be null. Type");
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(G[i])) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.F.d(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !F1(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && F1(str2, strArr2)) {
            return true;
        }
        yg8 yg8Var3 = ni8Var.C;
        ni8.g(yg8Var3);
        yg8Var3.F.d(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final boolean j2(String str, int i, String str2) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (str2 == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.F.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        yg8 yg8Var2 = ni8Var.C;
        ni8.g(yg8Var2);
        yg8Var2.F.e(str, Integer.valueOf(i), str2, "Name is too long. Type, maximum supported length, name");
        return false;
    }

    public final boolean k1(String str) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (TextUtils.isEmpty(str)) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.F.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        lq7.l(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        yg8 yg8Var2 = ni8Var.C;
        ni8.g(yg8Var2);
        yg8Var2.F.c(yg8.o1(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final int k2(String str) {
        if (!h2("event", str)) {
            return 2;
        }
        if (!i2("event", sn2.d, sn2.e, str)) {
            return 13;
        }
        ((ni8) ((ko8) this).y).getClass();
        return !j2("event", 40, str) ? 2 : 0;
    }

    public final int l2(String str) {
        if (!h2("user property", str)) {
            return 6;
        }
        if (!i2("user property", un2.d, null, str)) {
            return 15;
        }
        ((ni8) ((ko8) this).y).getClass();
        return !j2("user property", 24, str) ? 6 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c */
    public final int m1(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int size;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        int i2 = 0;
        if (!o2(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!F1(str2, tn2.e)) {
                return 20;
            }
            bn8 bn8VarJ = ni8Var.j();
            bn8VarJ.f1();
            bn8VarJ.h1();
            if (bn8VarJ.n1()) {
                qp8 qp8Var = ((ni8) ((ko8) bn8VarJ).y).F;
                ni8.e(qp8Var);
                if (qp8Var.M1() < 200900) {
                    return 25;
                }
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.I.e("param", str2, Integer.valueOf(size), "Parameter array is too long; discarded. Value kind, name, array length");
                i = 17;
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
            } else {
                i = 0;
            }
        }
        int iMax = 500;
        if (E1(str) || E1(str2)) {
            ni8Var.A.getClass();
            iMax = Math.max(500, 256);
        } else {
            ni8Var.A.getClass();
        }
        if (!p2("param", str2, iMax, obj)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                q2(str, str2, (Bundle) obj, list, z);
                return i;
            }
            if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                int length = parcelableArr2.length;
                while (i2 < length) {
                    Parcelable parcelable = parcelableArr2[i2];
                    if (!(parcelable instanceof Bundle)) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.I.d(parcelable.getClass(), str2, "All Parcelable[] elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    q2(str, str2, (Bundle) parcelable, list, z);
                    i2++;
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    if (!(obj2 instanceof Bundle)) {
                        yg8 yg8Var3 = ni8Var.C;
                        ni8.g(yg8Var3);
                        yg8Var3.I.d(obj2 != null ? obj2.getClass() : "null", str2, "All ArrayList elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    q2(str, str2, (Bundle) obj2, list, z);
                    i2++;
                }
            }
        }
        return i;
    }

    public final int m2(String str) {
        if (!g2("event param", str)) {
            return 3;
        }
        if (!i2("event param", null, null, str)) {
            return 14;
        }
        ((ni8) ((ko8) this).y).getClass();
        return !j2("event param", 40, str) ? 3 : 0;
    }

    public final Object n1(Object obj, String str) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        int iMax = 500;
        if ("_ev".equals(str)) {
            ni8Var.A.getClass();
            return a2(Math.max(500, 256), obj, true, true);
        }
        if (E1(str)) {
            ni8Var.A.getClass();
            iMax = Math.max(500, 256);
        } else {
            ni8Var.A.getClass();
        }
        return a2(iMax, obj, false, true);
    }

    public final int n2(String str) {
        if (!h2("event param", str)) {
            return 3;
        }
        if (!i2("event param", null, null, str)) {
            return 14;
        }
        ((ni8) ((ko8) this).y).getClass();
        return !j2("event param", 40, str) ? 3 : 0;
    }

    public final Bundle o1(String str, Bundle bundle, List list, boolean z) {
        int iM2;
        list = list;
        boolean zF1 = F1(str, sn2.g);
        String str2 = null;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        ni8 ni8Var = (ni8) ((ko8) this).y;
        qb8 qb8Var = ni8Var.A;
        qg8 qg8Var = ni8Var.G;
        qp8 qp8Var = ((ni8) ((ko8) qb8Var).y).F;
        ni8.e(qp8Var);
        int i = qp8Var.L1(201500000) ? 100 : 25;
        int i2 = 0;
        boolean z2 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str3)) {
                iM2 = !z ? m2(str3) : 0;
                if (iM2 == 0) {
                    iM2 = n2(str3);
                }
            } else {
                iM2 = 0;
            }
            if (iM2 != 0) {
                s1(bundle2, iM2, str3, iM2 == 3 ? str3 : str2);
                bundle2.remove(str3);
            } else {
                int iM1 = m1(str, str3, bundle.get(str3), bundle2, list, z, zF1);
                if (iM1 == 17) {
                    s1(bundle2, 17, str3, Boolean.FALSE);
                } else if (iM1 != 0 && !"_ev".equals(str3)) {
                    s1(bundle2, iM1, iM1 == 21 ? str : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (e2(str3)) {
                    i2++;
                    if (i2 > i) {
                        if (!ni8Var.A.q1(str2, xf8.e1) || !z2) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                            sb.append("Event can't contain more than ");
                            sb.append(i);
                            sb.append(" params");
                            String string = sb.toString();
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.F.d(qg8Var.a(str), qg8Var.e(bundle), string);
                        }
                        Z1(5, bundle2);
                        bundle2.remove(str3);
                        z2 = true;
                        str2 = str2;
                    }
                }
            }
            str2 = str2;
            str2 = str2;
        }
        return bundle2;
    }

    public final void p1(qp1 qp1Var, int i) {
        Bundle bundle = (Bundle) qp1Var.e;
        int i2 = 0;
        boolean z = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (e2(str) && (i2 = i2 + 1) > i) {
                ni8 ni8Var = (ni8) ((ko8) this).y;
                qb8 qb8Var = ni8Var.A;
                qg8 qg8Var = ni8Var.G;
                if (!qb8Var.q1(null, xf8.e1) || !z) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i);
                    sb.append(" params");
                    String string = sb.toString();
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.F.d(qg8Var.a((String) qp1Var.c), qg8Var.e(bundle), string);
                    Z1(5, bundle);
                }
                bundle.remove(str);
                z = true;
            }
        }
    }

    public final boolean p2(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String string = obj.toString();
        if (string.codePointCount(0, string.length()) <= i) {
            return true;
        }
        yg8 yg8Var = ((ni8) ((ko8) this).y).C;
        ni8.g(yg8Var);
        yg8Var.I.e(str, str2, Integer.valueOf(string.length()), "Value is too long; discarded. Value kind, name, value length");
        return false;
    }

    public final void q1(Parcelable[] parcelableArr, int i) {
        lq7.l(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            boolean z = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (e2(str) && !F1(str, tn2.f) && (i2 = i2 + 1) > i) {
                    ni8 ni8Var = (ni8) ((ko8) this).y;
                    qb8 qb8Var = ni8Var.A;
                    qg8 qg8Var = ni8Var.G;
                    if (!qb8Var.q1(null, xf8.e1) || !z) {
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        a20 a20Var = yg8Var.F;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i);
                        sb.append(" item-scoped custom parameters");
                        a20Var.d(qg8Var.b(str), qg8Var.e(bundle), sb.toString());
                    }
                    Z1(28, bundle);
                    bundle.remove(str);
                    z = true;
                }
            }
        }
    }

    public final void q2(String str, String str2, Bundle bundle, List list, boolean z) {
        int iM2;
        int iM1;
        list = list;
        if (bundle == null) {
            return;
        }
        ni8 ni8Var = (ni8) ((ko8) this).y;
        qb8 qb8Var = ni8Var.A;
        yg8 yg8Var = ni8Var.C;
        qg8 qg8Var = ni8Var.G;
        qp8 qp8Var = ((ni8) ((ko8) qb8Var).y).F;
        ni8.e(qp8Var);
        int i = true != qp8Var.L1(231100000) ? 0 : 35;
        int i2 = 0;
        boolean z2 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str3)) {
                iM2 = !z ? m2(str3) : 0;
                if (iM2 == 0) {
                    iM2 = n2(str3);
                }
            } else {
                iM2 = 0;
            }
            if (iM2 != 0) {
                s1(bundle, iM2, str3, iM2 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (o2(bundle.get(str3))) {
                    ni8.g(yg8Var);
                    yg8Var.I.e(str, str2, str3, "Nested Bundle parameters are not allowed; discarded. event name, param name, child param name");
                    iM1 = 22;
                } else {
                    iM1 = m1(str, str3, bundle.get(str3), bundle, list, z, false);
                }
                if (iM1 != 0 && !"_ev".equals(str3)) {
                    s1(bundle, iM1, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (e2(str3) && !F1(str3, tn2.f)) {
                    int i3 = i2 + 1;
                    if (!L1(231100000)) {
                        ni8.g(yg8Var);
                        yg8Var.F.d(qg8Var.a(str), qg8Var.e(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                        Z1(23, bundle);
                        bundle.remove(str3);
                    } else if (i3 > i) {
                        if (!ni8Var.A.q1(null, xf8.e1) || !z2) {
                            ni8.g(yg8Var);
                            a20 a20Var = yg8Var.F;
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 55);
                            sb.append("Item can't contain more than ");
                            sb.append(i);
                            sb.append(" item-scoped custom params");
                            a20Var.d(qg8Var.a(str), qg8Var.e(bundle), sb.toString());
                        }
                        Z1(28, bundle);
                        bundle.remove(str3);
                        list = list;
                        i2 = i3;
                        z2 = true;
                    }
                    i2 = i3;
                }
            }
        }
    }

    public final void r1(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                qp8 qp8Var = ((ni8) ((ko8) this).y).F;
                ni8.e(qp8Var);
                qp8Var.v1(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void s1(Bundle bundle, int i, String str, Object obj) {
        if (Z1(i, bundle)) {
            ((ni8) ((ko8) this).y).getClass();
            bundle.putString("_ev", l1(str, 40, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int t1(Object obj, String str) {
        return "_ldl".equals(str) ? p2("user property referrer", str, b2(str), obj) : p2("user property", str, b2(str), obj) ? 0 : 7;
    }

    public final Object u1(Object obj, String str) {
        return "_ldl".equals(str) ? a2(b2(str), obj, true, false) : a2(b2(str), obj, false, false);
    }

    public final void v1(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            ni8 ni8Var = (ni8) ((ko8) this).y;
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.I.d(ni8Var.G.b(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }
}
