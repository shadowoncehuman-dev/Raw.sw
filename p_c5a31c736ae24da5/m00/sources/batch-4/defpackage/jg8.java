package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.ext.SdkExtensions;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jg8 extends ag8 {
    public String A;
    public String B;
    public int C;
    public String D;
    public String E;
    public long F;
    public final long G;
    public final long H;
    public List I;
    public String J;
    public int K;
    public String L;
    public String M;
    public long N;
    public String O;

    public jg8(ni8 ni8Var, long j, long j2) {
        super(ni8Var);
        this.N = 0L;
        this.O = null;
        this.G = j;
        this.H = j2;
    }

    public final boolean j1() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e */
    /* JADX WARN: Code duplicated, block: B:102:0x0271 */
    /* JADX WARN: Code duplicated, block: B:108:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:113:0x02c8 */
    /* JADX WARN: Code duplicated, block: B:114:0x02ca */
    /* JADX WARN: Code duplicated, block: B:117:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:123:0x0152 */
    /* JADX WARN: Code duplicated, block: B:136:0x0128 */
    /* JADX WARN: Code duplicated, block: B:138:0x025f */
    /* JADX WARN: Code duplicated, block: B:36:0x0108 */
    /* JADX WARN: Code duplicated, block: B:37:0x010d */
    /* JADX WARN: Code duplicated, block: B:39:0x011d */
    /* JADX WARN: Code duplicated, block: B:42:0x0134 */
    /* JADX WARN: Code duplicated, block: B:44:0x0138 */
    /* JADX WARN: Code duplicated, block: B:57:0x018a */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc */
    /* JADX WARN: Code duplicated, block: B:74:0x01f7 */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb */
    /* JADX WARN: Code duplicated, block: B:77:0x0205 */
    /* JADX WARN: Code duplicated, block: B:78:0x0208 */
    /* JADX WARN: Code duplicated, block: B:87:0x022f */
    /* JADX WARN: Code duplicated, block: B:91:0x023c */
    /* JADX WARN: Code duplicated, block: B:92:0x023e */
    /* JADX WARN: Code duplicated, block: B:95:0x0259 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final uq8 k1(String str) {
        String str2;
        long j;
        boolean z;
        long j2;
        boolean zA;
        boolean z2;
        boolean z3;
        String str3;
        Class<?> clsLoadClass;
        Object objInvoke;
        long jD;
        long jMin;
        Boolean boolS1;
        boolean z4;
        boolean z5;
        boolean z6;
        String str4;
        Boolean boolS2;
        boolean zBooleanValue;
        ni8 ni8Var;
        String strM1;
        boolean z7;
        int i;
        int i2;
        long j3;
        ApplicationInfo applicationInfoB;
        wf8 wf8Var;
        long j4;
        int extensionVersion;
        PackageManager.NameNotFoundException e;
        f1();
        String strM2 = m1();
        String strN1 = n1();
        h1();
        String str5 = this.B;
        h1();
        long j5 = this.C;
        h1();
        lq7.l(this.D);
        String str6 = this.D;
        ni8 ni8Var2 = (ni8) ((ko8) this).y;
        qb8 qb8Var = ni8Var2.A;
        yg8 yg8Var = ni8Var2.C;
        qb8 qb8Var2 = ni8Var2.A;
        Context context = ni8Var2.x;
        qp8 qp8Var = ni8Var2.F;
        ph8 ph8Var = ni8Var2.B;
        qb8Var.l1();
        h1();
        f1();
        long j6 = this.F;
        long jB1 = 0;
        if (j6 == 0) {
            ni8.e(qp8Var);
            ni8 ni8Var3 = (ni8) ((ko8) qp8Var).y;
            String packageName = context.getPackageName();
            qp8Var.f1();
            lq7.i(packageName);
            PackageManager packageManager = context.getPackageManager();
            z = false;
            MessageDigest messageDigestX1 = qp8.x1();
            long jY1 = -1;
            if (messageDigestX1 == null) {
                yg8 yg8Var2 = ni8Var3.C;
                ni8.g(yg8Var2);
                yg8Var2.D.b("Could not get MD5 instance");
                str2 = str5;
                j = j5;
                j2 = jY1;
            } else if (packageManager != null) {
                try {
                    if (qp8Var.J1(context, packageName)) {
                        str2 = str5;
                        j = j5;
                        jY1 = 0;
                    } else {
                        str2 = str5;
                        try {
                            j = j5;
                            try {
                                Signature[] signatureArr = m68.a(context).c(64, ni8Var3.x.getPackageName()).signatures;
                                if (signatureArr == null || signatureArr.length <= 0) {
                                    yg8 yg8Var3 = ni8Var3.C;
                                    ni8.g(yg8Var3);
                                    yg8Var3.G.b("Could not get signatures");
                                } else {
                                    jY1 = qp8.y1(messageDigestX1.digest(signatureArr[0].toByteArray()));
                                }
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                                yg8 yg8Var4 = ni8Var3.C;
                                ni8.g(yg8Var4);
                                yg8Var4.D.c(e, "Package name not found");
                                j2 = 0;
                            }
                        } catch (PackageManager.NameNotFoundException e3) {
                            e = e3;
                            j = j5;
                            yg8 yg8Var5 = ni8Var3.C;
                            ni8.g(yg8Var5);
                            yg8Var5.D.c(e, "Package name not found");
                            j2 = 0;
                            this.F = j2;
                            zA = ni8Var2.a();
                            ni8.e(ph8Var);
                            z2 = !ph8Var.P;
                            f1();
                            if (ni8Var2.a()) {
                                if (qb8Var2.q1(null, xf8.H0)) {
                                    ni8.g(yg8Var);
                                    yg8Var.L.b("Disabled IID for tests.");
                                    z3 = zA;
                                    str3 = null;
                                } else {
                                    try {
                                        clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                                        if (clsLoadClass == null) {
                                            z3 = zA;
                                            str3 = null;
                                        } else {
                                            z3 = zA;
                                            try {
                                                Object[] objArr = {context};
                                                str3 = null;
                                                objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, objArr);
                                                if (objInvoke != null) {
                                                    try {
                                                        str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                                    } catch (Exception unused) {
                                                        ni8.g(yg8Var);
                                                        yg8Var.I.b("Failed to retrieve Firebase Instance Id");
                                                        str3 = null;
                                                    }
                                                }
                                            } catch (Exception unused2) {
                                                ni8.g(yg8Var);
                                                yg8Var.H.b("Failed to obtain Firebase Analytics instance");
                                            }
                                        }
                                    } catch (ClassNotFoundException unused3) {
                                    }
                                }
                            } else {
                                z3 = zA;
                                str3 = null;
                            }
                            ni8.e(ph8Var);
                            jD = ph8Var.D.d();
                            long j7 = j2;
                            jMin = ni8Var2.a0;
                            if (jD != 0) {
                                jMin = Math.min(jMin, jD);
                            }
                            h1();
                            int i3 = this.K;
                            boolS1 = qb8Var2.s1("google_analytics_adid_collection_enabled");
                            if (boolS1 != null) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            ni8.e(ph8Var);
                            ph8Var.f1();
                            long j8 = jMin;
                            boolean z8 = ph8Var.k1().getBoolean("deferred_analytics_collection", z);
                            if (qb8Var2.v1("google_analytics_default_allow_ad_personalization_signals", true) != pj8.B) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z5);
                            List list = this.I;
                            String strG = ph8Var.n1().g();
                            if (this.J == null) {
                                ni8.e(qp8Var);
                                this.J = qp8Var.Y1();
                            }
                            String str7 = this.J;
                            if (ph8Var.n1().i(sj8.z)) {
                                f1();
                                if (this.N == 0) {
                                    z6 = z2;
                                } else {
                                    ni8Var2.H.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis() - this.N;
                                    z6 = z2;
                                    if (this.M != null) {
                                        l1();
                                    }
                                }
                                if (this.M == null) {
                                    l1();
                                }
                                str4 = this.M;
                            } else {
                                z6 = z2;
                                str4 = null;
                            }
                            boolS2 = qb8Var2.s1("google_analytics_sgtm_upload_enabled");
                            if (boolS2 == null) {
                                zBooleanValue = false;
                            } else {
                                zBooleanValue = boolS2.booleanValue();
                            }
                            ni8.e(qp8Var);
                            ni8Var = (ni8) ((ko8) qp8Var).y;
                            String str8 = str4;
                            strM1 = m1();
                            boolean z9 = zBooleanValue;
                            if (ni8Var.x.getPackageManager() == null) {
                                z7 = z4;
                                j3 = 0;
                            } else {
                                try {
                                    z7 = z4;
                                    i = 0;
                                    try {
                                        applicationInfoB = m68.a(ni8Var.x).b(0, strM1);
                                        if (applicationInfoB != null) {
                                            i2 = applicationInfoB.targetSdkVersion;
                                        } else {
                                            i2 = i;
                                        }
                                    } catch (PackageManager.NameNotFoundException unused4) {
                                        yg8 yg8Var6 = ni8Var.C;
                                        ni8.g(yg8Var6);
                                        yg8Var6.J.c(strM1, "PackageManager failed to find running app: app_id");
                                    }
                                } catch (PackageManager.NameNotFoundException unused5) {
                                    z7 = z4;
                                    i = 0;
                                }
                                j3 = i2;
                            }
                            ni8.e(ph8Var);
                            int i4 = ph8Var.n1().b;
                            ni8.e(ph8Var);
                            ph8Var.f1();
                            String str9 = gc8.b(ph8Var.k1().getString("dma_consent_settings", null)).b;
                            mq8.a();
                            wf8Var = xf8.Q0;
                            if (qb8Var2.q1(null, wf8Var)) {
                                ni8.e(qp8Var);
                                j4 = j3;
                                if (Build.VERSION.SDK_INT >= 30) {
                                    extensionVersion = 0;
                                } else {
                                    extensionVersion = 0;
                                }
                            } else {
                                j4 = j3;
                                extensionVersion = 0;
                            }
                            mq8.a();
                            if (qb8Var2.q1(null, wf8Var)) {
                                ni8.e(qp8Var);
                                jB1 = qp8Var.B1();
                            }
                            String str10 = qb8Var2.A;
                            String strValueOf = String.valueOf(uj8.h(qb8Var2.v1("google_analytics_default_allow_ad_personalization_signals", true)));
                            long j9 = ni8Var2.a0;
                            ni8.d(ni8Var2.R);
                            return new uq8(strM2, strN1, str2, j, str6, 133005L, j7, str, z3, z6, str3, j8, i3, z7, z8, boolValueOf, this.G, list, strG, str7, str8, z9, j4, i4, str9, extensionVersion, jB1, str10, strValueOf, j9, d37.c(ni8Var2.R.l1()));
                        }
                    }
                    j2 = jY1;
                } catch (PackageManager.NameNotFoundException e4) {
                    e = e4;
                    str2 = str5;
                }
            } else {
                str2 = str5;
                j = j5;
                j2 = 0;
            }
            this.F = j2;
        } else {
            str2 = str5;
            j = j5;
            z = false;
            j2 = j6;
        }
        zA = ni8Var2.a();
        ni8.e(ph8Var);
        z2 = !ph8Var.P;
        f1();
        if (ni8Var2.a()) {
            z3 = zA;
            str3 = null;
        } else {
            if (qb8Var2.q1(null, xf8.H0)) {
                ni8.g(yg8Var);
                yg8Var.L.b("Disabled IID for tests.");
                z3 = zA;
                str3 = null;
            } else {
                try {
                    clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass == null) {
                        z3 = zA;
                        str3 = null;
                    } else {
                        z3 = zA;
                        try {
                            Object[] objArr2 = {context};
                            str3 = null;
                            objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, objArr2);
                            if (objInvoke != null) {
                                try {
                                    str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                } catch (Exception unused6) {
                                    ni8.g(yg8Var);
                                    yg8Var.I.b("Failed to retrieve Firebase Instance Id");
                                    str3 = null;
                                }
                            }
                        } catch (Exception unused7) {
                            ni8.g(yg8Var);
                            yg8Var.H.b("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused8) {
                }
            }
        }
        ni8.e(ph8Var);
        jD = ph8Var.D.d();
        long j10 = j2;
        jMin = ni8Var2.a0;
        if (jD != 0) {
            jMin = Math.min(jMin, jD);
        }
        h1();
        int i5 = this.K;
        boolS1 = qb8Var2.s1("google_analytics_adid_collection_enabled");
        if (boolS1 != null || boolS1.booleanValue()) {
            z4 = true;
        } else {
            z4 = z;
        }
        ni8.e(ph8Var);
        ph8Var.f1();
        long j11 = jMin;
        boolean z10 = ph8Var.k1().getBoolean("deferred_analytics_collection", z);
        if (qb8Var2.v1("google_analytics_default_allow_ad_personalization_signals", true) != pj8.B) {
            z5 = true;
        } else {
            z5 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z5);
        List list2 = this.I;
        String strG2 = ph8Var.n1().g();
        if (this.J == null) {
            ni8.e(qp8Var);
            this.J = qp8Var.Y1();
        }
        String str11 = this.J;
        if (ph8Var.n1().i(sj8.z)) {
            z6 = z2;
            str4 = null;
        } else {
            f1();
            if (this.N == 0) {
                z6 = z2;
            } else {
                ni8Var2.H.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.N;
                z6 = z2;
                if (this.M != null && jCurrentTimeMillis2 > 86400000 && this.O == null) {
                    l1();
                }
            }
            if (this.M == null) {
                l1();
            }
            str4 = this.M;
        }
        boolS2 = qb8Var2.s1("google_analytics_sgtm_upload_enabled");
        if (boolS2 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolS2.booleanValue();
        }
        ni8.e(qp8Var);
        ni8Var = (ni8) ((ko8) qp8Var).y;
        String str12 = str4;
        strM1 = m1();
        boolean z11 = zBooleanValue;
        if (ni8Var.x.getPackageManager() == null) {
            z7 = z4;
            j3 = 0;
        } else {
            try {
                z7 = z4;
                i = 0;
                try {
                    applicationInfoB = m68.a(ni8Var.x).b(0, strM1);
                    if (applicationInfoB != null) {
                        i2 = applicationInfoB.targetSdkVersion;
                    } else {
                        i2 = i;
                    }
                } catch (PackageManager.NameNotFoundException unused9) {
                    yg8 yg8Var7 = ni8Var.C;
                    ni8.g(yg8Var7);
                    yg8Var7.J.c(strM1, "PackageManager failed to find running app: app_id");
                }
            } catch (PackageManager.NameNotFoundException unused10) {
                z7 = z4;
                i = 0;
            }
            j3 = i2;
        }
        ni8.e(ph8Var);
        int i6 = ph8Var.n1().b;
        ni8.e(ph8Var);
        ph8Var.f1();
        String str13 = gc8.b(ph8Var.k1().getString("dma_consent_settings", null)).b;
        mq8.a();
        wf8Var = xf8.Q0;
        if (qb8Var2.q1(null, wf8Var)) {
            ni8.e(qp8Var);
            j4 = j3;
            if (Build.VERSION.SDK_INT >= 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
                extensionVersion = 0;
            } else {
                extensionVersion = SdkExtensions.getExtensionVersion(1000000);
            }
        } else {
            j4 = j3;
            extensionVersion = 0;
        }
        mq8.a();
        if (qb8Var2.q1(null, wf8Var)) {
            ni8.e(qp8Var);
            jB1 = qp8Var.B1();
        }
        String str14 = qb8Var2.A;
        String strValueOf2 = String.valueOf(uj8.h(qb8Var2.v1("google_analytics_default_allow_ad_personalization_signals", true)));
        long j12 = ni8Var2.a0;
        ni8.d(ni8Var2.R);
        return new uq8(strM2, strN1, str2, j, str6, 133005L, j10, str, z3, z6, str3, j11, i5, z7, z10, boolValueOf2, this.G, list2, strG2, str11, str12, z11, j4, i6, str13, extensionVersion, jB1, str14, strValueOf2, j12, d37.c(ni8Var2.R.l1()));
    }

    public final void l1() {
        String str;
        f1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ph8 ph8Var = ni8Var.B;
        yg8 yg8Var = ni8Var.C;
        ni8.e(ph8Var);
        if (ph8Var.n1().i(sj8.z)) {
            byte[] bArr = new byte[16];
            qp8 qp8Var = ni8Var.F;
            ni8.e(qp8Var);
            qp8Var.d2().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            ni8.g(yg8Var);
            yg8Var.K.b("Analytics Storage consent is not granted");
            str = null;
        }
        ni8.g(yg8Var);
        yg8Var.K.b("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.M = str;
        ni8Var.H.getClass();
        this.N = System.currentTimeMillis();
    }

    public final String m1() {
        h1();
        lq7.l(this.A);
        return this.A;
    }

    public final String n1() {
        f1();
        h1();
        lq7.l(this.L);
        return this.L;
    }
}
