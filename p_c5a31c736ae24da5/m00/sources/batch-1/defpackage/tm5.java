package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.testranker.android.MainApplication;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class tm5 {
    public final Activity a;
    public final String b;
    public o25 c;
    public rm5 d;
    public tn5 e;

    @Deprecated
    public tm5(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public Bundle composeLaunchOptions() {
        return getLaunchOptions();
    }

    public ps5 createRootView() {
        return null;
    }

    public Context getContext() {
        Activity activity = this.a;
        sn2.c(activity);
        return activity;
    }

    public ReactContext getCurrentReactContext() {
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        if (ak4.c.enableBridgelessArchitecture()) {
            so5 so5Var = tn5Var.f;
            if (so5Var != null) {
                return ((ReactHostImpl) so5Var).c();
            }
            return null;
        }
        sr5 sr5Var = tn5Var.e;
        if (sr5Var != null) {
            sr5Var.a().b();
            return null;
        }
        a66.m("Cannot get ReactInstanceManager without a ReactNativeHost.");
        return null;
    }

    public Bundle getLaunchOptions() {
        return null;
    }

    public String getMainComponentName() {
        return this.b;
    }

    public Activity getPlainActivity() {
        return (Activity) getContext();
    }

    public qm5 getReactActivity() {
        return (qm5) getContext();
    }

    public tn5 getReactDelegate() {
        return this.e;
    }

    public so5 getReactHost() {
        return (so5) ((MainApplication) getPlainActivity().getApplication()).x.getValue();
    }

    @Deprecated
    public xp5 getReactInstanceManager() {
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        if (sr5Var != null) {
            return sr5Var.a();
        }
        a66.m("Cannot get ReactInstanceManager without a ReactNativeHost.");
        return null;
    }

    @Deprecated
    public sr5 getReactNativeHost() {
        ((MainApplication) getPlainActivity().getApplication()).getClass();
        throw new RuntimeException("You should not use ReactNativeHost directly in the New Architecture");
    }

    public boolean isFabricEnabled() {
        return true;
    }

    public boolean isWideColorGamutEnabled() {
        return false;
    }

    public void loadApp(String str) {
        View view;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        Objects.requireNonNull(str);
        tn5Var.c(str);
        Activity plainActivity = getPlainActivity();
        tn5 tn5Var2 = this.e;
        tn5Var2.getClass();
        if (ak4.c.enableBridgelessArchitecture()) {
            pt5 pt5Var = tn5Var2.g;
            view = pt5Var != null ? (rt5) ((qt5) pt5Var).c.get() : null;
        } else {
            view = tn5Var2.b;
        }
        plainActivity.setContentView(view);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        Activity activity = tn5Var.a;
        if (!ak4.c.enableBridgelessArchitecture() || (so5Var = tn5Var.f) == null) {
            if (sr5Var == null || !sr5Var.c()) {
                return;
            }
            sr5Var.a().b();
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
        activity.getClass();
        String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + i + "\", resultCode = \"" + i2 + "\", data = \"" + intent + "\")";
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC != null) {
            reactContextC.onActivityResult(activity, i, i2, intent);
        } else {
            reactHostImpl.i(str, "Tried to access onActivityResult while context is not ready", null);
        }
    }

    public boolean onBackPressed() {
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        if (ak4.c.enableBridgelessArchitecture() && (so5Var = tn5Var.f) != null) {
            UiThreadUtil.assertOnUiThread();
            ReactInstance reactInstance = ((ReactHostImpl) so5Var).j;
            if (reactInstance == null) {
                return false;
            }
            iq5 iq5Var = (iq5) DeviceEventManagerModule.class.getAnnotation(iq5.class);
            DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) (iq5Var != null ? reactInstance.d(iq5Var.name()) : null);
            if (deviceEventManagerModule == null) {
                return false;
            }
            deviceEventManagerModule.emitHardwareBackPressed();
            return true;
        }
        if (sr5Var == null || !sr5Var.c()) {
            return false;
        }
        if (sr5Var != null) {
            xp5 xp5VarA = sr5Var.a();
            UiThreadUtil.assertOnUiThread();
            g12.s(xp5.r, "Instance detached from instance manager");
            UiThreadUtil.assertOnUiThread();
            u81 u81Var = xp5VarA.j;
            if (u81Var != null) {
                u81Var.b();
            }
        }
        return true;
    }

    public void onConfigurationChanged(Configuration configuration) {
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        gr5 gr5Var = ak4.c;
        if (!gr5Var.enableBridgelessArchitecture() || (so5Var = tn5Var.f) == null) {
            sr5 sr5Var = tn5Var.e;
            if (sr5Var == null || !sr5Var.c()) {
                return;
            }
            sr5 sr5Var2 = tn5Var.e;
            if (sr5Var2 == null) {
                a66.m("Cannot get ReactInstanceManager without a ReactNativeHost.");
                return;
            }
            xp5 xp5VarA = sr5Var2.a();
            if (tn5Var.a == null) {
                a66.m("Required value was null.");
                return;
            } else {
                UiThreadUtil.assertOnUiThread();
                xp5VarA.b();
                return;
            }
        }
        Activity activity = tn5Var.a;
        if (activity == null) {
            a66.m("Required value was null.");
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC != null) {
            if (gr5Var.enableFontScaleChangesUpdatingLayout()) {
                float F = ak4.F(1.0f, Float.NaN);
                sn2.s(reactContextC);
                if (F != ak4.F(1.0f, Float.NaN)) {
                    synchronized (reactHostImpl.h) {
                        Iterator it = reactHostImpl.h.iterator();
                        while (it.hasNext()) {
                            rt5 rt5Var = (rt5) ((qt5) it.next()).c.get();
                            if (rt5Var != null) {
                                rt5Var.requestLayout();
                            }
                        }
                    }
                }
            }
            AppearanceModule appearanceModule = (AppearanceModule) reactContextC.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(activity);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        h35 h35Var = new h35(8, this);
        Trace.beginSection(xq7.V("ReactActivityDelegate.onCreate::init"));
        try {
            h35Var.run();
        } finally {
            Trace.endSection();
        }
    }

    public void onDestroy() {
        sr5 sr5Var;
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        gr5 gr5Var = ak4.c;
        if (gr5Var.enableBridgelessArchitecture()) {
            pt5 pt5Var = tn5Var.g;
            if (pt5Var != null) {
                qt5 qt5Var = (qt5) pt5Var;
                ReactHostImpl reactHostImplA = qt5Var.a();
                if (reactHostImplA == null) {
                    o77 o77Var = o77.g;
                    ra4.w(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached."));
                } else {
                    String strG = bv0.g("stopSurface(surfaceId = ", qt5Var.a.getSurfaceId(), ")");
                    reactHostImplA.n.i(strG, "Schedule");
                    reactHostImplA.n.i("detachSurface(surfaceId = " + qt5Var.a.getSurfaceId() + ")", null);
                    synchronized (reactHostImplA.h) {
                        reactHostImplA.h.remove(qt5Var);
                    }
                    ((o77) reactHostImplA.i.a()).g(new uo5(reactHostImplA, strG, new ep5(reactHostImplA, strG, qt5Var, 0), 0), reactHostImplA.d).b(new bp5(1), xq7.b);
                }
            }
            tn5Var.g = null;
        } else {
            ps5 ps5Var = tn5Var.b;
            if (ps5Var != null) {
                UiThreadUtil.assertOnUiThread();
                xp5 xp5Var = ps5Var.x;
                if (xp5Var != null && ps5Var.C) {
                    UiThreadUtil.assertOnUiThread();
                    xp5Var.a.remove(ps5Var);
                    ps5Var.C = false;
                }
                ps5Var.x = null;
                ps5Var.D = false;
                tn5Var.b = null;
            }
        }
        if (gr5Var.enableBridgelessArchitecture() && (so5Var = tn5Var.f) != null) {
            Activity activity = tn5Var.a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
            reactHostImpl.n.i("onHostDestroy(activity)", null);
            if (reactHostImpl.b() == activity) {
                reactHostImpl.o.A(reactHostImpl.c());
                reactHostImpl.j(null);
                FrameTimingsObserver frameTimingsObserver = reactHostImpl.u;
                if (frameTimingsObserver != null) {
                    frameTimingsObserver.setCurrentWindow(null);
                    return;
                }
                return;
            }
            return;
        }
        sr5 sr5Var2 = tn5Var.e;
        if (sr5Var2 == null || !sr5Var2.c() || (sr5Var = tn5Var.e) == null) {
            return;
        }
        xp5 xp5VarA = sr5Var.a();
        if (tn5Var.a == xp5VarA.k) {
            UiThreadUtil.assertOnUiThread();
            if (xp5VarA.g) {
                xp5VarA.f.getClass();
            }
            synchronized (xp5VarA) {
                xp5VarA.b();
                xp5VarA.b = LifecycleState.x;
            }
            xp5VarA.k = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023 */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        keyEvent.getClass();
        if (i != 90) {
            return false;
        }
        if (ak4.c.enableBridgelessArchitecture()) {
            so5 so5Var = tn5Var.f;
            if ((so5Var != null ? ((ReactHostImpl) so5Var).f : null) == null) {
                return sr5Var != null ? false : false;
            }
        } else if (sr5Var != null || !sr5Var.c() || !sr5Var.b()) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        if (i != 4 && i != 90) {
            return false;
        }
        if (ak4.c.enableBridgelessArchitecture() && (so5Var = tn5Var.f) != null) {
            rg1 rg1Var = ((ReactHostImpl) so5Var).f;
            if (rg1Var == null || (rg1Var instanceof s06)) {
                return false;
            }
            rg1Var.r();
            return true;
        }
        if (sr5Var == null || !sr5Var.c() || !sr5Var.b()) {
            return false;
        }
        xp5 xp5VarA = sr5Var.a();
        UiThreadUtil.assertOnUiThread();
        xp5VarA.f.getClass();
        return true;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean z;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        rg1 rg1VarB = tn5Var.b();
        if (rg1VarB != null && rg1VarB.g() && !(rg1VarB instanceof s06)) {
            if (i == 82) {
                return true;
            }
            f21 f21Var = tn5Var.d;
            View currentFocus = tn5Var.a.getCurrentFocus();
            if (i != 46 || (currentFocus instanceof EditText)) {
                z = false;
            } else if (f21Var.y) {
                f21Var.y = false;
                z = true;
            } else {
                f21Var.y = true;
                new Handler(Looper.getMainLooper()).postDelayed(new ta(28, f21Var), 200L);
                z = false;
            }
            if (t73.d(Boolean.valueOf(z), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public boolean onNewIntent(Intent intent) {
        so5 so5Var;
        DeviceEventManagerModule deviceEventManagerModule;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        Objects.requireNonNull(intent);
        sr5 sr5Var = tn5Var.e;
        if (!ak4.c.enableBridgelessArchitecture() || (so5Var = tn5Var.f) == null) {
            if (sr5Var == null || !sr5Var.c()) {
                return false;
            }
            xp5 xp5VarA = sr5Var.a();
            UiThreadUtil.assertOnUiThread();
            xp5VarA.b();
            g12.s(xp5.r, "Instance detached from instance manager");
            return true;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC == null) {
            reactHostImpl.i("onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null);
            return true;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextC.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextC.onNewIntent(reactHostImpl.b(), intent);
        return true;
    }

    public void onPause() {
        sr5 sr5Var;
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        gr5 gr5Var = ak4.c;
        if (gr5Var.enableBridgelessArchitecture() && (so5Var = tn5Var.f) != null) {
            Activity activity = tn5Var.a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
            reactHostImpl.n.i("onHostPause(activity)", null);
            Activity activityB = reactHostImpl.b();
            if (activityB != null) {
                boolean z = activity == activityB;
                if (!z) {
                    String strL = pa3.l("Pausing an activity that is not the current activity, this is incorrect! Current activity: ", activityB.getClass().getSimpleName(), " Paused activity: ", activity == null ? "null" : activity.getClass().getSimpleName());
                    if (gr5Var.skipActivityIdentityAssertionOnHostPause()) {
                        g12.u("ReactHost", "onHostPause(activity)", new Object[]{strL});
                    } else {
                        sn2.b(z, strL);
                    }
                }
            }
            reactHostImpl.q = null;
            d68 d68Var = reactHostImpl.o;
            ReactContext reactContextC = reactHostImpl.c();
            fa2 fa2Var = (fa2) d68Var.y;
            if (reactContextC != null) {
                int iOrdinal = ((LifecycleState) d68Var.z).ordinal();
                if (iOrdinal == 0) {
                    fa2Var.i("ReactContext.onHostResume()", null);
                    reactContextC.onHostResume(activityB);
                    fa2Var.i("ReactContext.onHostPause()", null);
                    reactContextC.onHostPause();
                } else if (iOrdinal == 2) {
                    fa2Var.i("ReactContext.onHostPause()", null);
                    reactContextC.onHostPause();
                }
            }
            d68Var.z = LifecycleState.y;
            return;
        }
        sr5 sr5Var2 = tn5Var.e;
        if (sr5Var2 == null || !sr5Var2.c() || (sr5Var = tn5Var.e) == null) {
            return;
        }
        xp5 xp5VarA = sr5Var.a();
        Activity activity2 = tn5Var.a;
        if (xp5VarA.h) {
            if (xp5VarA.k == null) {
                g12.g(xp5.r, "ReactInstanceManager.onHostPause called with null activity");
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    g12.g(xp5.r, stackTraceElement.toString());
                }
            }
            sn2.a(xp5VarA.k != null);
        }
        Activity activity3 = xp5VarA.k;
        if (activity3 != null && activity2 != activity3) {
            String str = xp5.r;
            StringBuilder sb = new StringBuilder("Pausing an activity that is not the current activity, this is incorrect! Current activity: ");
            sb.append(xp5VarA.k.getClass().getSimpleName());
            sb.append(" Paused activity: ");
            sb.append(activity2 == null ? "null" : activity2.getClass().getSimpleName());
            g12.s(str, sb.toString());
        }
        UiThreadUtil.assertOnUiThread();
        xp5VarA.j = null;
        if (xp5VarA.g) {
            xp5VarA.f.getClass();
        }
        synchronized (xp5VarA) {
            xp5VarA.b();
            xp5VarA.b = LifecycleState.y;
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        LifecycleState lifecycleState = LifecycleState.x;
        rm5 rm5Var = new rm5(this, i, strArr, iArr);
        if (isFabricEnabled()) {
            so5 reactHost = getReactHost();
            if (reactHost != null) {
                lifecycleState = (LifecycleState) ((ReactHostImpl) reactHost).o.z;
            }
        } else {
            sr5 reactNativeHost = getReactNativeHost();
            if (reactNativeHost.c()) {
                lifecycleState = reactNativeHost.a().b;
            }
        }
        if (lifecycleState == LifecycleState.z) {
            rm5Var.invoke(new Object[0]);
        } else {
            this.d = rm5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        Activity activity = tn5Var.a;
        if (!(activity instanceof u81)) {
            throw new ClassCastException(dr0.j("Host Activity `", activity.getClass().getSimpleName(), "` does not implement DefaultHardwareBackBtnHandler"));
        }
        if (ak4.c.enableBridgelessArchitecture() && (so5Var = tn5Var.f) != null) {
            activity.getClass();
            ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
            reactHostImpl.q = (u81) activity;
            reactHostImpl.h(activity);
        } else if (sr5Var != null && sr5Var.c()) {
            xp5 xp5VarA = sr5Var.a();
            activity.getClass();
            UiThreadUtil.assertOnUiThread();
            xp5VarA.j = (u81) activity;
            s06 s06Var = xp5VarA.f;
            UiThreadUtil.assertOnUiThread();
            xp5VarA.k = activity;
            if (xp5VarA.g) {
                View decorView = activity.getWindow().getDecorView();
                WeakHashMap weakHashMap = nw7.a;
                if (decorView.isAttachedToWindow()) {
                    s06Var.getClass();
                } else {
                    decorView.addOnAttachStateChangeListener(new jz1(xp5VarA, 2, decorView));
                }
            }
            synchronized (xp5VarA) {
                xp5VarA.b();
                xp5VarA.b = LifecycleState.z;
            }
        }
        rm5 rm5Var = this.d;
        if (rm5Var != null) {
            rm5Var.invoke(new Object[0]);
            this.d = null;
        }
    }

    public void onUserLeaveHint() {
        xp5 xp5VarA;
        Activity activity;
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        Activity activity2 = tn5Var.a;
        if (ak4.c.enableBridgelessArchitecture() && (so5Var = tn5Var.f) != null) {
            ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
            reactHostImpl.n.i("onUserLeaveHint(activity)", null);
            ReactContext reactContextC = reactHostImpl.c();
            if (reactContextC != null) {
                reactContextC.onUserLeaveHint(activity2);
                return;
            }
            return;
        }
        if (sr5Var == null || !sr5Var.c() || (activity = (xp5VarA = sr5Var.a()).k) == null || activity2 != activity) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        xp5VarA.b();
    }

    public void onWindowFocusChanged(boolean z) {
        so5 so5Var;
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        sr5 sr5Var = tn5Var.e;
        if (!ak4.c.enableBridgelessArchitecture() || (so5Var = tn5Var.f) == null) {
            if (sr5Var == null || !sr5Var.c()) {
                return;
            }
            xp5 xp5VarA = sr5Var.a();
            UiThreadUtil.assertOnUiThread();
            xp5VarA.b();
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC != null) {
            reactContextC.onWindowFocusChange(z);
            return;
        }
        reactHostImpl.i("onWindowFocusChange(hasFocus = \"" + z + "\")", "Tried to access onWindowFocusChange while context is not ready", null);
    }

    public void requestPermissions(String[] strArr, int i, o25 o25Var) {
        this.c = o25Var;
        getPlainActivity().requestPermissions(strArr, i);
    }

    public void setReactRootView(ps5 ps5Var) {
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        tn5Var.b = ps5Var;
    }

    public void setReactSurface(pt5 pt5Var) {
        tn5 tn5Var = this.e;
        Objects.requireNonNull(tn5Var);
        tn5Var.g = pt5Var;
    }

    public tm5(qm5 qm5Var, String str) {
        this.a = qm5Var;
        this.b = str;
    }
}
