package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bk8 extends fc8 {
    public final /* synthetic */ int e;
    public final /* synthetic */ fl8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk8(fl8 fl8Var, nj8 nj8Var, int i) {
        super(nj8Var);
        this.e = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(fl8Var);
                this.f = fl8Var;
                super(nj8Var);
                break;
            case 2:
                Objects.requireNonNull(fl8Var);
                this.f = fl8Var;
                super(nj8Var);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                this.f = fl8Var;
                super(nj8Var);
                break;
            default:
                Objects.requireNonNull(fl8Var);
                this.f = fl8Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0127 */
    /* JADX WARN: Code duplicated, block: B:49:0x0145 */
    /* JADX WARN: Code duplicated, block: B:51:0x0156 */
    /* JADX WARN: Code duplicated, block: B:57:0x0172 */
    /* JADX WARN: Code duplicated, block: B:58:0x0175 */
    /* JADX WARN: Code duplicated, block: B:61:0x0179 */
    /* JADX WARN: Code duplicated, block: B:63:0x0183 */
    /* JADX WARN: Code duplicated, block: B:66:0x0189 */
    /* JADX WARN: Code duplicated, block: B:67:0x018c */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd */
    /* JADX WARN: Code duplicated, block: B:74:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:76:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:77:0x01fb */
    /* JADX WARN: Code duplicated, block: B:82:0x0289 */
    /* JADX WARN: Code duplicated, block: B:89:0x029a */
    /* JADX WARN: Code duplicated, block: B:91:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:97:0x02c6 */
    @Override // defpackage.fc8
    public final void a() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        bn8 bn8VarJ;
        ni8 ni8Var;
        bg8 bg8Var;
        ub8 ub8VarX;
        Bundle bundle;
        String str;
        Boolean bool;
        int iOrdinal;
        int i;
        String str2;
        qp8 qp8Var;
        String str3;
        long jD;
        String string;
        ni8 ni8Var2;
        Throwable e;
        URL url;
        String strConcat;
        int i2 = this.e;
        boolean z = false;
        fl8 fl8Var = this.f;
        switch (i2) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                fl8 fl8Var2 = ((ni8) fl8Var.y).J;
                ni8.f(fl8Var2);
                new Thread(new zj8(fl8Var2, 0)).start();
                break;
            case 1:
                fl8Var.F1();
                break;
            case 2:
                fl8Var.m1();
                break;
            default:
                ni8 ni8Var3 = (ni8) fl8Var.y;
                ph8 ph8Var = ni8Var3.B;
                yg8 yg8Var = ni8Var3.C;
                ii8 ii8Var = ni8Var3.D;
                ni8.g(ii8Var);
                ii8Var.f1();
                kl8 kl8Var = ni8Var3.L;
                ni8.g(kl8Var);
                ni8 ni8Var4 = (ni8) kl8Var.y;
                ni8.g(kl8Var);
                String strM1 = ni8Var3.l().m1();
                Boolean boolS1 = ni8Var3.A.s1("google_analytics_adid_collection_enabled");
                if (boolS1 == null || boolS1.booleanValue()) {
                    ni8.e(ph8Var);
                    ni8 ni8Var5 = (ni8) ph8Var.y;
                    ph8Var.f1();
                    if (ph8Var.n1().i(sj8.y)) {
                        ni8Var5.H.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        String str4 = ph8Var.F;
                        if (str4 == null || jElapsedRealtime >= ph8Var.H) {
                            ph8Var.H = ni8Var5.A.n1(strM1, xf8.b) + jElapsedRealtime;
                            try {
                                y8 y8VarA = z8.a(ni8Var5.x);
                                ph8Var.F = "";
                                String str5 = y8VarA.c;
                                if (str5 != null) {
                                    ph8Var.F = str5;
                                }
                                ph8Var.G = y8VarA.b;
                            } catch (Exception e2) {
                                yg8 yg8Var2 = ni8Var5.C;
                                ni8.g(yg8Var2);
                                yg8Var2.K.c(e2, "Unable to get advertising id");
                                ph8Var.F = "";
                            }
                            pair = new Pair(ph8Var.F, Boolean.valueOf(ph8Var.G));
                        } else {
                            pair = new Pair(str4, Boolean.valueOf(ph8Var.G));
                        }
                    } else {
                        pair = new Pair("", Boolean.FALSE);
                    }
                    if (((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                        ni8.g(yg8Var);
                        yg8Var.L.b("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                    } else {
                        ni8.g(kl8Var);
                        kl8Var.i1();
                        ConnectivityManager connectivityManager = (ConnectivityManager) ni8Var4.x.getSystemService("connectivity");
                        if (connectivityManager != null) {
                            try {
                                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            } catch (SecurityException unused) {
                                activeNetworkInfo = null;
                            }
                        } else {
                            activeNetworkInfo = null;
                        }
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ni8.g(yg8Var);
                            yg8Var.G.b("Network is not available for Deferred Deep Link request. Skipping");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            bn8 bn8VarJ2 = ni8Var3.j();
                            bn8VarJ2.f1();
                            bn8VarJ2.h1();
                            if (bn8VarJ2.n1()) {
                                qp8 qp8Var2 = ((ni8) bn8VarJ2.y).F;
                                ni8.e(qp8Var2);
                                if (qp8Var2.M1() >= 234200) {
                                    fl8 fl8Var3 = ni8Var3.J;
                                    ni8.f(fl8Var3);
                                    ni8 ni8Var6 = (ni8) fl8Var3.y;
                                    fl8Var3.f1();
                                    bn8VarJ = ni8Var6.j();
                                    ni8Var = (ni8) bn8VarJ.y;
                                    bn8VarJ.f1();
                                    bn8VarJ.h1();
                                    bg8Var = bn8VarJ.B;
                                    if (bg8Var == null) {
                                        bn8VarJ.m1();
                                        yg8 yg8Var3 = ni8Var.C;
                                        ni8.g(yg8Var3);
                                        yg8Var3.K.b("Failed to get consents; not connected to service yet.");
                                        ub8VarX = null;
                                    } else {
                                        try {
                                            ub8VarX = bg8Var.x(bn8VarJ.w1(false));
                                            bn8VarJ.t1();
                                        } catch (RemoteException e3) {
                                            yg8 yg8Var4 = ni8Var.C;
                                            ni8.g(yg8Var4);
                                            yg8Var4.D.c(e3, "Failed to get consents; remote exception");
                                            ub8VarX = null;
                                        }
                                    }
                                    if (ub8VarX != null) {
                                        bundle = ub8VarX.x;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        i = ni8Var3.Y;
                                        ni8Var3.Y = i + 1;
                                        if (i < 10) {
                                        }
                                        ni8.g(yg8Var);
                                        if (i < 10) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        yg8Var.K.c(Integer.valueOf(ni8Var3.Y), pa3.n(new StringBuilder(str2.length() + 60), "Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                                    } else {
                                        uj8 uj8VarB = uj8.b(100, bundle);
                                        sb.append("&gcs=");
                                        sb.append(uj8VarB.f());
                                        gc8 gc8VarC = gc8.c(100, bundle);
                                        str = gc8VarC.d;
                                        sb.append("&dma=");
                                        Boolean bool2 = gc8VarC.c;
                                        bool = Boolean.FALSE;
                                        sb.append(!Objects.equals(bool2, bool) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb.append("&dma_cps=");
                                            sb.append(str);
                                        }
                                        iOrdinal = uj8.d(bundle.getString("ad_personalization")).ordinal();
                                        if (iOrdinal != 2) {
                                            if (iOrdinal != 3) {
                                                bool = null;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                        int i3 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                        sb.append("&npa=");
                                        sb.append(i3);
                                        ni8.g(yg8Var);
                                        yg8Var.L.c(sb, "Consent query parameters to Bow");
                                        qp8Var = ni8Var3.F;
                                        ni8.e(qp8Var);
                                        ((ni8) ni8Var3.l().y).A.l1();
                                        str3 = (String) pair.first;
                                        jD = ph8Var.S.d() - 1;
                                        string = sb.toString();
                                        ni8Var2 = (ni8) qp8Var.y;
                                        try {
                                            lq7.i(str3);
                                            lq7.i(strM1);
                                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v133005." + qp8Var.M1()) + "&rdid=" + str3 + "&bundleid=" + strM1 + "&retry=" + jD;
                                            if (strM1.equals(ni8Var2.A.k1("debug.deferred.deeplink"))) {
                                                strConcat = strConcat.concat("&ddl_test=1");
                                            }
                                            if (!string.isEmpty()) {
                                                if (string.charAt(0) != '&') {
                                                    strConcat = strConcat.concat("&");
                                                }
                                                strConcat = strConcat.concat(string);
                                            }
                                            url = new URL(strConcat);
                                        } catch (IllegalArgumentException e4) {
                                            e = e4;
                                            yg8 yg8Var5 = ni8Var2.C;
                                            ni8.g(yg8Var5);
                                            yg8Var5.D.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                            url = null;
                                        } catch (MalformedURLException e5) {
                                            e = e5;
                                            yg8 yg8Var6 = ni8Var2.C;
                                            ni8.g(yg8Var6);
                                            yg8Var6.D.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                            url = null;
                                        }
                                        if (url != null) {
                                            ni8.g(kl8Var);
                                            u77 u77Var = new u77(ni8Var3);
                                            kl8Var.i1();
                                            ii8 ii8Var2 = ni8Var4.D;
                                            ni8.g(ii8Var2);
                                            ii8Var2.s1(new gy7(kl8Var, strM1, url, null, null, u77Var));
                                        }
                                    }
                                } else {
                                    qp8Var = ni8Var3.F;
                                    ni8.e(qp8Var);
                                    ((ni8) ni8Var3.l().y).A.l1();
                                    str3 = (String) pair.first;
                                    jD = ph8Var.S.d() - 1;
                                    string = sb.toString();
                                    ni8Var2 = (ni8) qp8Var.y;
                                    try {
                                        lq7.i(str3);
                                        lq7.i(strM1);
                                        strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v133005." + qp8Var.M1()) + "&rdid=" + str3 + "&bundleid=" + strM1 + "&retry=" + jD;
                                        if (strM1.equals(ni8Var2.A.k1("debug.deferred.deeplink"))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        if (!string.isEmpty()) {
                                            if (string.charAt(0) != '&') {
                                                strConcat = strConcat.concat("&");
                                            }
                                            strConcat = strConcat.concat(string);
                                        }
                                        url = new URL(strConcat);
                                    } catch (IllegalArgumentException e6) {
                                        e = e6;
                                        yg8 yg8Var7 = ni8Var2.C;
                                        ni8.g(yg8Var7);
                                        yg8Var7.D.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                        url = null;
                                    } catch (MalformedURLException e7) {
                                        e = e7;
                                        yg8 yg8Var8 = ni8Var2.C;
                                        ni8.g(yg8Var8);
                                        yg8Var8.D.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                        url = null;
                                    }
                                    if (url != null) {
                                        ni8.g(kl8Var);
                                        u77 u77Var2 = new u77(ni8Var3);
                                        kl8Var.i1();
                                        ii8 ii8Var3 = ni8Var4.D;
                                        ni8.g(ii8Var3);
                                        ii8Var3.s1(new gy7(kl8Var, strM1, url, null, null, u77Var2));
                                    }
                                }
                            } else {
                                fl8 fl8Var4 = ni8Var3.J;
                                ni8.f(fl8Var4);
                                ni8 ni8Var7 = (ni8) fl8Var4.y;
                                fl8Var4.f1();
                                bn8VarJ = ni8Var7.j();
                                ni8Var = (ni8) bn8VarJ.y;
                                bn8VarJ.f1();
                                bn8VarJ.h1();
                                bg8Var = bn8VarJ.B;
                                if (bg8Var == null) {
                                    bn8VarJ.m1();
                                    yg8 yg8Var9 = ni8Var.C;
                                    ni8.g(yg8Var9);
                                    yg8Var9.K.b("Failed to get consents; not connected to service yet.");
                                    ub8VarX = null;
                                } else {
                                    try {
                                        ub8VarX = bg8Var.x(bn8VarJ.w1(false));
                                        bn8VarJ.t1();
                                    } catch (RemoteException e8) {
                                        yg8 yg8Var10 = ni8Var.C;
                                        ni8.g(yg8Var10);
                                        yg8Var10.D.c(e8, "Failed to get consents; remote exception");
                                        ub8VarX = null;
                                    }
                                }
                                if (ub8VarX != null) {
                                    bundle = ub8VarX.x;
                                } else {
                                    bundle = null;
                                }
                                if (bundle == null) {
                                    i = ni8Var3.Y;
                                    ni8Var3.Y = i + 1;
                                    z = i < 10;
                                    ni8.g(yg8Var);
                                    if (i < 10) {
                                        str2 = "Retrying.";
                                    } else {
                                        str2 = "Skipping.";
                                    }
                                    yg8Var.K.c(Integer.valueOf(ni8Var3.Y), pa3.n(new StringBuilder(str2.length() + 60), "Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                                } else {
                                    uj8 uj8VarB2 = uj8.b(100, bundle);
                                    sb.append("&gcs=");
                                    sb.append(uj8VarB2.f());
                                    gc8 gc8VarC2 = gc8.c(100, bundle);
                                    str = gc8VarC2.d;
                                    sb.append("&dma=");
                                    Boolean bool3 = gc8VarC2.c;
                                    bool = Boolean.FALSE;
                                    sb.append(!Objects.equals(bool3, bool) ? 1 : 0);
                                    if (!TextUtils.isEmpty(str)) {
                                        sb.append("&dma_cps=");
                                        sb.append(str);
                                    }
                                    iOrdinal = uj8.d(bundle.getString("ad_personalization")).ordinal();
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 3) {
                                            bool = null;
                                        } else {
                                            bool = Boolean.TRUE;
                                        }
                                    }
                                    int i4 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                    sb.append("&npa=");
                                    sb.append(i4);
                                    ni8.g(yg8Var);
                                    yg8Var.L.c(sb, "Consent query parameters to Bow");
                                    qp8Var = ni8Var3.F;
                                    ni8.e(qp8Var);
                                    ((ni8) ni8Var3.l().y).A.l1();
                                    str3 = (String) pair.first;
                                    jD = ph8Var.S.d() - 1;
                                    string = sb.toString();
                                    ni8Var2 = (ni8) qp8Var.y;
                                    try {
                                        lq7.i(str3);
                                        lq7.i(strM1);
                                        strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v133005." + qp8Var.M1()) + "&rdid=" + str3 + "&bundleid=" + strM1 + "&retry=" + jD;
                                        if (strM1.equals(ni8Var2.A.k1("debug.deferred.deeplink"))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        if (!string.isEmpty()) {
                                            if (string.charAt(0) != '&') {
                                                strConcat = strConcat.concat("&");
                                            }
                                            strConcat = strConcat.concat(string);
                                        }
                                        url = new URL(strConcat);
                                    } catch (IllegalArgumentException e9) {
                                        e = e9;
                                        yg8 yg8Var11 = ni8Var2.C;
                                        ni8.g(yg8Var11);
                                        yg8Var11.D.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                        url = null;
                                    } catch (MalformedURLException e10) {
                                        e = e10;
                                        yg8 yg8Var12 = ni8Var2.C;
                                        ni8.g(yg8Var12);
                                        yg8Var12.D.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                        url = null;
                                    }
                                    if (url != null) {
                                        ni8.g(kl8Var);
                                        u77 u77Var3 = new u77(ni8Var3);
                                        kl8Var.i1();
                                        ii8 ii8Var4 = ni8Var4.D;
                                        ni8.g(ii8Var4);
                                        ii8Var4.s1(new gy7(kl8Var, strM1, url, null, null, u77Var3));
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ni8.g(yg8Var);
                    yg8Var.L.b("ADID collection is disabled from Manifest. Skipping");
                }
                if (z) {
                    fl8Var.R.b(2000L);
                }
                break;
        }
    }
}
