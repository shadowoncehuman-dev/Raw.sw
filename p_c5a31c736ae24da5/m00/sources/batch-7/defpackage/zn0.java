package defpackage;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zn0 implements wg5 {
    public final /* synthetic */ int a;

    public /* synthetic */ zn0(int i) {
        this.a = i;
    }

    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                ro3 ro3Var = ExecutorsRegistrar.a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                if (Build.VERSION.SDK_INT >= 26) {
                    ja1.r(builderDetectNetwork);
                }
                return new gd1(Executors.newFixedThreadPool(4, new rz0("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 2:
                ro3 ro3Var2 = ExecutorsRegistrar.a;
                return new gd1(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new rz0("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                ro3 ro3Var3 = ExecutorsRegistrar.a;
                return new gd1(Executors.newCachedThreadPool(new rz0("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                ro3 ro3Var4 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new rz0("Firebase Scheduler", 0, null));
            default:
                return null;
        }
    }
}
