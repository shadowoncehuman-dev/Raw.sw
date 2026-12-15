package defpackage;

import androidx.work.impl.WorkDatabase;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingModule;
import java.io.IOException;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l60 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l60(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                n60 n60Var = (n60) obj;
                n60Var.g.a();
                jj1 jj1Var = n60Var.a;
                synchronized (jj1Var.l) {
                    try {
                        jj1Var.a.j();
                        jj1Var.g.clear();
                    } catch (IOException e) {
                        so4 so4Var = jj1Var.c;
                        e.getMessage();
                        so4Var.getClass();
                    } catch (NullPointerException e2) {
                        so4 so4Var2 = jj1Var.c;
                        e2.getMessage();
                        so4Var2.getClass();
                    }
                    ij1 ij1Var = jj1Var.j;
                    synchronized (ij1Var) {
                        ij1Var.a = false;
                        ij1Var.c = -1L;
                        ij1Var.b = -1L;
                    }
                    break;
                }
                return null;
            case 1:
                WorkDatabase workDatabase = (WorkDatabase) ((no2) obj).x;
                Long lG0 = workDatabase.x().G0("next_alarm_manager_id");
                int iLongValue = lG0 != null ? (int) lG0.longValue() : 0;
                workDatabase.x().K0(new aa5("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new xa3((JsReplyProxyBoundaryInterface) obj);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ReactNativeFirebaseMessagingModule.e((ReactNativeFirebaseMessagingModule) obj);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return ReactNativeFirebaseMessagingModule.m((ReadableMap) obj);
            default:
                hf8 hf8Var = FirebaseAnalytics.getInstance(((yl7) obj).a).a;
                hf8Var.getClass();
                hf8Var.a(new se8(hf8Var));
                return null;
        }
    }
}
