package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.util.Pair;
import com.facebook.react.modules.toast.ToastModule;
import java.util.concurrent.CopyOnWriteArraySet;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class th implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ th(Object obj, int i, Object obj2, int i2) {
        this.x = i2;
        this.z = obj;
        this.y = i;
        this.A = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        int i2 = this.y;
        Object obj = this.A;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                ((yh) obj2).c(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                sn0 sn0Var = (sn0) obj2;
                Object obj3 = ((j7) obj).a;
                String str = (String) sn0Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    v7 v7Var = (v7) sn0Var.e.get(str);
                    if ((v7Var != null ? v7Var.a : null) == null) {
                        sn0Var.g.remove(str);
                        sn0Var.f.put(str, obj3);
                    } else {
                        i7 i7Var = v7Var.a;
                        if (sn0Var.d.remove(str)) {
                            i7Var.h(obj3);
                        }
                    }
                    break;
                }
                break;
            case 2:
                ((sn0) obj2).a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 3:
                ((ch1) obj2).b.g(i2, obj);
                break;
            case 4:
                wm1 wm1Var = (wm1) obj2;
                ((xm1) obj).m(wm1Var.a, wm1Var.b, i2);
                break;
            case 5:
                mt3 mt3Var = (mt3) obj;
                for (ot3 ot3Var : (CopyOnWriteArraySet) obj2) {
                    if (!ot3Var.d) {
                        if (i2 != -1) {
                            ot3Var.b.a(i2);
                        }
                        ot3Var.c = true;
                        mt3Var.invoke(ot3Var.a);
                    }
                }
                break;
            case 6:
                Pair pair = (Pair) obj;
                ((y61) ((n94) obj2).y.i).m(((Integer) pair.first).intValue(), (z84) pair.second, i2);
                break;
            default:
                ToastModule.a((ToastModule) obj2, (String) obj, i2);
                break;
        }
    }

    public /* synthetic */ th(Object obj, Object obj2, int i, int i2) {
        this.x = i2;
        this.z = obj;
        this.A = obj2;
        this.y = i;
    }
}
