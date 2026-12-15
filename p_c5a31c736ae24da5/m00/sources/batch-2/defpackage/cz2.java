package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import com.truecaller.android.sdk.common.TrueException;
import com.truecaller.android.sdk.common.VerificationCallback;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cz2 extends rw {
    public final at7 A;
    public final g36 B;
    public lt1 C;
    public Handler D;
    public String E;
    public String F;

    public cz2(VerificationCallback verificationCallback, at7 at7Var, g36 g36Var) {
        super(verificationCallback, false, 9);
        this.A = at7Var;
        this.B = g36Var;
    }

    @Override // defpackage.rw
    public final void b(Object obj) {
        Map map = (Map) obj;
        Double d = (Double) map.get("status");
        double dDoubleValue = d.doubleValue();
        at7 at7Var = this.A;
        if (dDoubleValue != 0.0d) {
            double dDoubleValue2 = d.doubleValue();
            VerificationCallback verificationCallback = this.x;
            if (dDoubleValue2 != 1.0d) {
                verificationCallback.onRequestFailure(this.y, new TrueException(1, TrueException.TYPE_UNKNOWN_MESSAGE));
                return;
            }
            String str = (String) map.get("accessToken");
            String str2 = (String) map.get("requestNonce");
            y22 y22Var = new y22(verificationCallback, true, 6);
            y22Var.A = str;
            y22Var.B = at7Var;
            y22Var.C = str2;
            at7Var.a.b("Bearer " + str).i(y22Var);
            return;
        }
        String str3 = (String) map.get("verificationToken");
        System.currentTimeMillis();
        at7Var.j = str3;
        zs7 zs7Var = this.A.e;
        boolean zEquals = "im".equals((String) map.get("method"));
        VerificationCallback verificationCallback2 = this.x;
        if (zEquals) {
            Double dValueOf = (Double) map.get("tokenTtl");
            if (dValueOf == null) {
                dValueOf = Double.valueOf(30.0d);
            }
            long jLongValue = dValueOf.longValue() * 1000;
            String str4 = (String) map.get("requestNonce");
            zs7Var.d(verificationCallback2, jLongValue);
            ys7 ys7Var = new ys7();
            ys7Var.a(dValueOf.toString(), "ttl");
            ys7Var.a(str4, "requestNonce");
            verificationCallback2.onRequestSuccess(this.y, ys7Var);
            return;
        }
        if ("call".equals((String) map.get("method"))) {
            zs7Var.f(this);
            this.E = (String) map.get("pattern");
            Double dValueOf2 = (Double) map.get("tokenTtl");
            if (dValueOf2 == null) {
                dValueOf2 = Double.valueOf(40.0d);
            }
            ys7 ys7Var2 = new ys7();
            ys7Var2.a(dValueOf2.toString(), "ttl");
            ys7Var2.a((String) map.get("requestNonce"), "requestNonce");
            verificationCallback2.onRequestSuccess(3, ys7Var2);
            lt1 lt1Var = new lt1(23, this);
            this.C = lt1Var;
            this.D.postDelayed(lt1Var, dValueOf2.longValue() * 1000);
            return;
        }
        Double dValueOf3 = (Double) map.get("tokenTtl");
        if (dValueOf3 == null) {
            dValueOf3 = Double.valueOf(300.0d);
        }
        ys7 ys7Var3 = new ys7();
        ys7Var3.a(dValueOf3.toString(), "ttl");
        ys7Var3.a((String) map.get("requestNonce"), "requestNonce");
        verificationCallback2.onRequestSuccess(1, ys7Var3);
        WeakReference weakReference = (WeakReference) this.B.x;
        if (weakReference.get() != null) {
            new d98((Context) weakReference.get(), null, d98.l, td.a, to2.c).d();
            lq7.F((Context) weakReference.get(), new dg7(verificationCallback2, 1), new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"));
        }
    }

    public final void c(boolean z) {
        at7 at7Var = this.A;
        zs7 zs7Var = at7Var.e;
        if (z || this.E != null) {
            zs7Var.b();
            zs7Var.g();
            if (this.F != null && this.E != null) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.E.split(",")) {
                    String str2 = this.F;
                    sb.append(str2.charAt((str2.length() - Integer.parseInt(str)) - 1));
                }
                at7Var.k = sb.toString();
                this.x.onRequestSuccess(4, null);
            }
            Handler handler = this.D;
            if (handler != null) {
                handler.removeCallbacks(this.C);
                this.D = null;
            }
        }
    }

    @Override // defpackage.rw
    public final void a() {
    }
}
