package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ue8 extends cf8 {
    public final /* synthetic */ int B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue8(o22 o22Var, Activity activity, pd8 pd8Var) {
        super((hf8) o22Var.y, true);
        this.B = 4;
        this.D = activity;
        this.E = pd8Var;
        this.C = o22Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        Boolean boolValueOf;
        Bundle bundle = null;
        sd8 sd8VarAsInterface = null;
        switch (this.B) {
            case 0:
                try {
                    Context context = (Context) this.D;
                    lq7.l(context);
                    String strG = qj8.G(context);
                    Resources resources = context.getResources();
                    if (TextUtils.isEmpty(strG)) {
                        strG = qj8.G(context);
                    }
                    int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", strG);
                    if (identifier == 0) {
                        boolValueOf = null;
                    } else {
                        try {
                            boolValueOf = Boolean.valueOf(resources.getBoolean(identifier));
                        } catch (Resources.NotFoundException unused) {
                            boolValueOf = null;
                        }
                    }
                    hf8 hf8Var = (hf8) this.C;
                    Object[] objArr = boolValueOf == null || !boolValueOf.booleanValue();
                    hf8Var.getClass();
                    try {
                        sd8VarAsInterface = rd8.asInterface(to1.c(context, objArr != false ? to1.c : to1.b, "com.google.android.gms.measurement.dynamite").b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
                    } catch (qo1 e) {
                        hf8Var.b(e, true, false);
                    }
                    hf8Var.e = sd8VarAsInterface;
                    if (hf8Var.e != null) {
                        int iA = to1.a(context, "com.google.android.gms.measurement.dynamite");
                        int iD = to1.d(context, "com.google.android.gms.measurement.dynamite", false);
                        le8 le8Var = new le8(133005L, Math.max(iA, iD), Boolean.TRUE.equals(boolValueOf) || iD < iA, (Bundle) this.E, qj8.G(context));
                        sd8 sd8Var = hf8Var.e;
                        lq7.l(sd8Var);
                        sd8Var.initialize(new yu4(context), le8Var, ((cf8) this).x);
                    } else {
                        Log.w("FA", "Failed to connect to measurement client.");
                    }
                } catch (Exception e2) {
                    ((hf8) this.C).b(e2, true, false);
                    return;
                }
                break;
            case 1:
                sd8 sd8Var2 = ((hf8) this.C).e;
                lq7.l(sd8Var2);
                sd8Var2.logHealthData(5, (String) this.D, new yu4(this.E), new yu4(null), new yu4(null));
                break;
            case 2:
                sd8 sd8Var3 = ((hf8) this.C).e;
                lq7.l(sd8Var3);
                sd8Var3.getMaxUserProperties((String) this.D, (pd8) this.E);
                break;
            case 3:
                Bundle bundle2 = (Bundle) this.E;
                if (bundle2 != null) {
                    bundle = new Bundle();
                    if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = bundle2.get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                }
                sd8 sd8Var4 = ((hf8) ((o22) this.C).y).e;
                lq7.l(sd8Var4);
                sd8Var4.onActivityCreatedByScionActivityInfo(me8.b((Activity) this.D), bundle, ((cf8) this).y);
                break;
            default:
                sd8 sd8Var5 = ((hf8) ((o22) this.C).y).e;
                lq7.l(sd8Var5);
                sd8Var5.onActivitySaveInstanceStateByScionActivityInfo(me8.b((Activity) this.D), (pd8) this.E, ((cf8) this).y);
                break;
        }
    }

    public void b() {
        switch (this.B) {
            case 2:
                ((pd8) this.E).w(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue8(hf8 hf8Var, Object obj, Object obj2, int i) {
        super(hf8Var, true);
        this.B = i;
        this.D = obj;
        this.E = obj2;
        this.C = hf8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue8(o22 o22Var, Bundle bundle, Activity activity) {
        super((hf8) o22Var.y, true);
        this.B = 3;
        this.E = bundle;
        this.D = activity;
        this.C = o22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue8(hf8 hf8Var, String str, Object obj) {
        super(hf8Var, false);
        this.B = 1;
        this.D = str;
        this.E = obj;
        this.C = hf8Var;
    }
}
