package defpackage;

import android.app.Application;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.runtime.ReactHostImpl;
import com.testranker.android.MainApplication;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nr2 extends Service implements lr2 {
    public static PowerManager.WakeLock y;
    public final CopyOnWriteArraySet x = new CopyOnWriteArraySet();

    public final void b(int i) {
        Integer numValueOf = Integer.valueOf(i);
        CopyOnWriteArraySet copyOnWriteArraySet = this.x;
        copyOnWriteArraySet.remove(numValueOf);
        if (copyOnWriteArraySet.isEmpty()) {
            stopSelf();
        }
    }

    public final ReactContext c() {
        if (!ak4.c.enableBridgelessArchitecture()) {
            Application application = getApplication();
            application.getClass();
            int i = MainApplication.y;
            of7.n("You should not use ReactNativeHost directly in the New Architecture");
            return null;
        }
        Application application2 = getApplication();
        application2.getClass();
        so5 so5Var = (so5) ((MainApplication) application2).x.getValue();
        if (so5Var != null) {
            return ((ReactHostImpl) so5Var).c();
        }
        a66.m("ReactHost is not initialized in New Architecture");
        return null;
    }

    public final void d(ReactContext reactContext, ir2 ir2Var) {
        WeakHashMap weakHashMap = kr2.g;
        kr2 kr2VarT = q23.t(reactContext);
        kr2VarT.a(this);
        UiThreadUtil.runOnUiThread(new cs(kr2VarT, ir2Var, this, 11));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ReactContext reactContextC = c();
        if (reactContextC != null) {
            WeakHashMap weakHashMap = kr2.g;
            q23.t(reactContextC).b.remove(this);
        }
        PowerManager.WakeLock wakeLock = y;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ir2 ir2Var;
        if (intent.getExtras() == null) {
            ir2Var = null;
        } else {
            WritableMap writableMapA = f66.A((i16) intent.getParcelableExtra("message"));
            JSONObject jSONObject = mr5.b.a;
            ir2Var = new ir2(writableMapA, jSONObject != null ? jSONObject.optLong("messaging_android_headless_task_timeout", 60000L) : 60000L, s9.I);
        }
        if (ir2Var == null) {
            return 2;
        }
        UiThreadUtil.assertOnUiThread();
        u53.b(this);
        ReactContext reactContextC = c();
        if (reactContextC != null) {
            d(reactContextC, ir2Var);
            return 3;
        }
        if (!ak4.c.enableBridgelessArchitecture()) {
            Application application = getApplication();
            application.getClass();
            int i3 = MainApplication.y;
            of7.n("You should not use ReactNativeHost directly in the New Architecture");
            return 0;
        }
        Application application2 = getApplication();
        application2.getClass();
        so5 so5Var = (so5) ((MainApplication) application2).x.getValue();
        if (so5Var == null) {
            a66.m("Required value was null.");
            return 0;
        }
        mr2 mr2Var = new mr2(this, ir2Var, so5Var);
        ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
        reactHostImpl.r.add(mr2Var);
        o77 o77Var = o77.g;
        ra4.p(new to5(reactHostImpl, 0), reactHostImpl.d);
        return 3;
    }

    public final void a() {
    }
}
