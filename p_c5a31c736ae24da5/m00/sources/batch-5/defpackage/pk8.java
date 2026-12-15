package defpackage;

import android.os.Bundle;
import java.util.TreeSet;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pk8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Bundle y;
    public final /* synthetic */ fl8 z;

    public /* synthetic */ pk8(fl8 fl8Var, Bundle bundle, int i) {
        this.x = i;
        this.y = bundle;
        this.z = fl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        int i = this.x;
        Bundle bundle2 = this.y;
        fl8 fl8Var = this.z;
        switch (i) {
            case 0:
                fl8Var.f1();
                fl8Var.h1();
                String string = bundle2.getString("name");
                String string2 = bundle2.getString("origin");
                lq7.i(string);
                lq7.i(string2);
                lq7.l(bundle2.get("value"));
                ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
                if (!ni8Var.a()) {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.L.b("Conditional property not set since app measurement is disabled");
                } else {
                    kp8 kp8Var = new kp8(bundle2.getLong("triggered_timestamp"), bundle2.get("value"), string, string2);
                    try {
                        qp8 qp8Var = ni8Var.F;
                        ni8.e(qp8Var);
                        bundle2.getString("app_id");
                        uc8 uc8VarI1 = qp8Var.I1(bundle2.getString("triggered_event_name"), bundle2.getBundle("triggered_event_params"), string2, 0L, true);
                        ni8.e(qp8Var);
                        bundle2.getString("app_id");
                        uc8 uc8VarI2 = qp8Var.I1(bundle2.getString("timed_out_event_name"), bundle2.getBundle("timed_out_event_params"), string2, 0L, true);
                        bundle2.getString("app_id");
                        ni8Var.j().z1(new hb8(bundle2.getString("app_id"), string2, kp8Var, bundle2.getLong("creation_timestamp"), false, bundle2.getString("trigger_event_name"), uc8VarI2, bundle2.getLong("trigger_timeout"), uc8VarI1, bundle2.getLong("time_to_live"), qp8Var.I1(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), string2, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                fl8Var.f1();
                fl8Var.h1();
                String string3 = bundle2.getString("name");
                lq7.i(string3);
                ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
                if (!ni8Var2.a()) {
                    yg8 yg8Var2 = ni8Var2.C;
                    ni8.g(yg8Var2);
                    yg8Var2.L.b("Conditional property not cleared since app measurement is disabled");
                } else {
                    kp8 kp8Var2 = new kp8(0L, null, string3, "");
                    try {
                        qp8 qp8Var2 = ni8Var2.F;
                        ni8.e(qp8Var2);
                        bundle2.getString("app_id");
                        ni8Var2.j().z1(new hb8(bundle2.getString("app_id"), "", kp8Var2, bundle2.getLong("creation_timestamp"), bundle2.getBoolean("active"), bundle2.getString("trigger_event_name"), null, bundle2.getLong("trigger_timeout"), null, bundle2.getLong("time_to_live"), qp8Var2.I1(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), "", bundle2.getLong("creation_timestamp"), true)));
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
                break;
            default:
                fv6 fv6Var = fl8Var.U;
                ni8 ni8Var3 = (ni8) ((ko8) fl8Var).y;
                if (bundle2.isEmpty()) {
                    bundle = bundle2;
                } else {
                    ph8 ph8Var = ni8Var3.B;
                    qp8 qp8Var3 = ni8Var3.F;
                    qb8 qb8Var = ni8Var3.A;
                    yg8 yg8Var3 = ni8Var3.C;
                    ni8.e(ph8Var);
                    bundle = new Bundle(ph8Var.W.V());
                    for (String str : bundle2.keySet()) {
                        Object obj = bundle2.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            ni8.e(qp8Var3);
                            if (qp8.o2(obj)) {
                                qp8.w1(fv6Var, null, 27, null, null, 0);
                            }
                            ni8.g(yg8Var3);
                            yg8Var3.I.d(str, obj, "Invalid default event parameter type. Name, value");
                        } else if (qp8.E1(str)) {
                            ni8.g(yg8Var3);
                            yg8Var3.I.c(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle.remove(str);
                        } else {
                            ni8.e(qp8Var3);
                            qb8Var.getClass();
                            if (qp8Var3.p2("param", str, 500, obj)) {
                                qp8Var3.v1(bundle, str, obj);
                            }
                        }
                    }
                    ni8.e(qp8Var3);
                    qp8 qp8Var4 = ((ni8) ((ko8) qb8Var).y).F;
                    ni8.e(qp8Var4);
                    int i2 = qp8Var4.L1(201500000) ? 100 : 25;
                    if (bundle.size() > i2) {
                        int i3 = 0;
                        for (String str2 : new TreeSet(bundle.keySet())) {
                            i3++;
                            if (i3 > i2) {
                                bundle.remove(str2);
                            }
                        }
                        ni8.e(qp8Var3);
                        qp8.w1(fv6Var, null, 26, null, null, 0);
                        ni8.g(yg8Var3);
                        yg8Var3.I.b("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                }
                ph8 ph8Var2 = ni8Var3.B;
                ni8.e(ph8Var2);
                ph8Var2.W.X(bundle);
                if (!bundle2.isEmpty() || ni8Var3.A.q1(null, xf8.W0)) {
                    ni8Var3.j().l1(bundle);
                }
                break;
        }
    }
}
