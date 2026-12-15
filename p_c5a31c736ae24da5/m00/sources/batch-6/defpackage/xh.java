package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xh {
    public final /* synthetic */ oh a;
    public final /* synthetic */ yh b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ph d;

    public xh(oh ohVar, yh yhVar, String str, ph phVar) {
        this.a = ohVar;
        this.b = yhVar;
        this.c = str;
        this.d = phVar;
    }

    public final Object a(Serializable serializable, i47 i47Var) throws Exception {
        int iIntValue;
        xc0 xc0Var = new xc0(1, ej2.u(i47Var));
        xc0Var.u();
        qh qhVar = new qh(xc0Var);
        serializable.getClass();
        yh yhVar = this.b;
        HashMap map = (HashMap) yhVar.d;
        String str = this.c;
        Integer num = (Integer) map.get(str);
        ph phVar = this.d;
        oh ohVar = this.a;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            re reVarD = yhVar.d();
            if (t73.d(Looper.myLooper(), Looper.getMainLooper())) {
                yhVar.g(str, reVarD, ohVar, phVar);
            } else {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                yx5 yx5Var = new yx5();
                new Handler(Looper.getMainLooper()).post(new sh(yhVar, str, reVarD, ohVar, phVar, yx5Var, countDownLatch));
                countDownLatch.await();
                Throwable th = (Throwable) yx5Var.x;
                if (th != null) {
                    throw th;
                }
            }
            Integer num2 = (Integer) map.get(str);
            if (num2 == null) {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + ohVar + " and input " + serializable + ". You must ensure the ActivityResultLauncher is registered before calling launch()");
            }
            iIntValue = num2.intValue();
        }
        ((HashMap) yhVar.f).put(str, new uh(phVar, qhVar, ohVar));
        ((HashMap) yhVar.g).put(str, serializable);
        ((ArrayList) yhVar.h).add(str);
        try {
            yhVar.f(iIntValue, ohVar, serializable);
            return xc0Var.s();
        } catch (Exception e) {
            ((ArrayList) yhVar.h).remove(str);
            throw e;
        }
    }
}
