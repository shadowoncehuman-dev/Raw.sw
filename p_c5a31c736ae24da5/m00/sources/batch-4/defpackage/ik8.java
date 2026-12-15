package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ik8 implements Runnable {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x = 3;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public ik8(fl8 fl8Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.B = atomicReference;
        this.y = str;
        this.z = str2;
        this.A = z;
        Objects.requireNonNull(fl8Var);
        this.C = fl8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v7, types: [o22] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v3, types: [fl8, gf8, ko8] */
    @Override // java.lang.Runnable
    public final void run() {
        RuntimeException e;
        ?? IsEmpty;
        ?? r7;
        Bundle bundleF2;
        String str;
        int i = this.x;
        boolean z = this.A;
        Object obj = this.z;
        Object obj2 = this.y;
        Object obj3 = this.B;
        Object obj4 = this.C;
        switch (i) {
            case 0:
                bn8 bn8VarJ = ((AppMeasurementDynamiteService) obj4).g.j();
                bn8VarJ.f1();
                bn8VarJ.h1();
                bn8VarJ.u1(new yl8(bn8VarJ, (String) obj2, (String) obj, bn8VarJ.w1(false), this.A, (ud8) obj3));
                break;
            case 1:
                bn8 bn8VarJ2 = ((ni8) ((ko8) ((fl8) obj4)).y).j();
                bn8VarJ2.f1();
                bn8VarJ2.h1();
                bn8VarJ2.u1(new yl8(bn8VarJ2, (AtomicReference) obj3, (String) obj2, (String) obj, bn8VarJ2.w1(false), this.A));
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                o22 o22Var = (o22) obj4;
                ?? r8 = (fl8) o22Var.y;
                r8.f1();
                ni8 ni8Var = (ni8) ((ko8) r8).y;
                fv6 fv6Var = ((fl8) r8).P;
                String str2 = (String) obj;
                Uri uri = (Uri) obj3;
                try {
                    qp8 qp8Var = ni8Var.F;
                    yg8 yg8Var = ni8Var.C;
                    ni8.e(qp8Var);
                    try {
                        String str3 = "utm_medium";
                        IsEmpty = TextUtils.isEmpty(str2);
                        try {
                            if (IsEmpty != 0) {
                                bundleF2 = null;
                            } else if (str2.contains("gclid") || str2.contains("gbraid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid") || str2.contains("sfmc_id")) {
                                bundleF2 = qp8Var.f2(Uri.parse("https://google.com/search?".concat(str2)));
                                if (bundleF2 != null) {
                                    bundleF2.putString("_cis", "referrer");
                                }
                            } else {
                                yg8 yg8Var2 = ((ni8) ((ko8) qp8Var).y).C;
                                ni8.g(yg8Var2);
                                yg8Var2.K.b("Activity created with data 'referrer' without required params");
                                bundleF2 = null;
                            }
                            String str4 = (String) obj2;
                            if (z) {
                                str = "Activity created with data 'referrer' without required params";
                                qp8 qp8Var2 = ni8Var.F;
                                ni8.e(qp8Var2);
                                Bundle bundleF3 = qp8Var2.f2(uri);
                                if (bundleF3 != null) {
                                    bundleF3.putString("_cis", "intent");
                                    if (!bundleF3.containsKey("gclid") && bundleF2 != null && bundleF2.containsKey("gclid")) {
                                        bundleF3.putString("_cer", "gclid=" + bundleF2.getString("gclid"));
                                    }
                                    r8.n1(str4, "_cmp", bundleF3);
                                    fv6Var.e(str4, bundleF3);
                                } else {
                                    str3 = "utm_medium";
                                }
                            } else {
                                str = "Activity created with data 'referrer' without required params";
                                str3 = "utm_medium";
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                ni8.g(yg8Var);
                                a20 a20Var = yg8Var.K;
                                a20Var.c(str2, "Activity created with referrer");
                                if (ni8Var.A.q1(null, xf8.G0)) {
                                    if (bundleF2 != null) {
                                        r8.n1(str4, "_cmp", bundleF2);
                                        fv6Var.e(str4, bundleF2);
                                    } else {
                                        ni8.g(yg8Var);
                                        a20Var.c(str2, "Referrer does not contain valid parameters");
                                    }
                                    ni8Var.H.getClass();
                                    r8.q1("auto", "_ldl", null, true, System.currentTimeMillis());
                                } else if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains(str3) && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                                    ni8.g(yg8Var);
                                    a20Var.b(str);
                                } else if (!TextUtils.isEmpty(str2)) {
                                    ni8Var.H.getClass();
                                    r8.q1("auto", "_ldl", str2, true, System.currentTimeMillis());
                                }
                            }
                        } catch (RuntimeException e2) {
                            e = e2;
                            r7 = IsEmpty;
                            yg8 yg8Var3 = ((ni8) ((ko8) ((fl8) ((o22) r7).y)).y).C;
                            ni8.g(yg8Var3);
                            yg8Var3.D.c(e, "Throwable caught in handleReferrerForOnActivityCreated");
                            return;
                        }
                    } catch (RuntimeException e3) {
                        e = e3;
                        r7 = o22Var;
                        yg8 yg8Var4 = ((ni8) ((ko8) ((fl8) ((o22) r7).y)).y).C;
                        ni8.g(yg8Var4);
                        yg8Var4.D.c(e, "Throwable caught in handleReferrerForOnActivityCreated");
                        return;
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    IsEmpty = o22Var;
                }
                break;
            default:
                bn8 bn8Var = (bn8) obj4;
                bg8 bg8Var = bn8Var.B;
                ni8 ni8Var2 = (ni8) ((ko8) bn8Var).y;
                if (bg8Var == null) {
                    yg8 yg8Var5 = ni8Var2.C;
                    ni8.g(yg8Var5);
                    yg8Var5.D.b("Failed to send default event parameters to service");
                } else {
                    uq8 uq8Var = (uq8) obj3;
                    if (ni8Var2.A.q1(null, xf8.b1)) {
                        bn8Var.y1(bg8Var, z ? null : (sc8) obj2, uq8Var);
                    } else {
                        try {
                            bg8Var.F((Bundle) obj, uq8Var);
                            bn8Var.t1();
                        } catch (RemoteException e5) {
                            yg8 yg8Var6 = ni8Var2.C;
                            ni8.g(yg8Var6);
                            yg8Var6.D.c(e5, "Failed to send default event parameters to service");
                        }
                    }
                }
                break;
        }
    }

    public ik8(AppMeasurementDynamiteService appMeasurementDynamiteService, ud8 ud8Var, String str, String str2, boolean z) {
        this.B = ud8Var;
        this.y = str;
        this.z = str2;
        this.A = z;
        this.C = appMeasurementDynamiteService;
    }

    public ik8(o22 o22Var, boolean z, Uri uri, String str, String str2) {
        this.A = z;
        this.B = uri;
        this.y = str;
        this.z = str2;
        this.C = o22Var;
    }

    public ik8(bn8 bn8Var, uq8 uq8Var, boolean z, sc8 sc8Var, Bundle bundle) {
        this.B = uq8Var;
        this.A = z;
        this.y = sc8Var;
        this.z = bundle;
        Objects.requireNonNull(bn8Var);
        this.C = bn8Var;
    }
}
