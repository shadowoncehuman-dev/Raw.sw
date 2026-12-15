package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.razorpay.CoreInitializer$O$$;
import com.razorpay.RazorpayInitializer$O$$;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ze implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Context y;

    public /* synthetic */ ze(Context context, int i) {
        this.x = i;
        this.y = context;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092 */
    @Override // java.lang.Runnable
    public final void run() {
        sv3 sv3Var;
        Object systemService;
        Context context;
        int i = this.x;
        Context context2 = this.y;
        switch (i) {
            case 0:
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i2 >= 33) {
                            tk tkVar = cf.D;
                            tkVar.getClass();
                            jk jkVar = new jk(tkVar);
                            while (true) {
                                if (jkVar.hasNext()) {
                                    cf cfVar = (cf) ((WeakReference) jkVar.next()).get();
                                    if (cfVar != null && (context = ((qf) cfVar).H) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                sv3Var = new sv3(new tv3(bf.a(systemService)));
                            } else {
                                sv3Var = sv3.b;
                            }
                        } else {
                            sv3Var = cf.z;
                            if (sv3Var == null) {
                                sv3Var = sv3.b;
                            }
                        }
                        if (sv3Var.a.a.isEmpty()) {
                            String strR = bj2.r(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                bf.b(systemService2, af.a(strR));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                cf.C = true;
                break;
            case 1:
                CoreInitializer$O$$.__o0Oo.a(context2);
                break;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ze(context2, 3));
                break;
            case 3:
                t73.P(context2, new wj(2), t73.c, false);
                break;
            default:
                RazorpayInitializer$O$$.__o0Oo.b(context2);
                break;
        }
    }
}
