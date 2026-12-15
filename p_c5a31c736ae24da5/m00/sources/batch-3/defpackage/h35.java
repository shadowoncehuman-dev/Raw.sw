package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.Trace;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.ui.PlayerView;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.views.view.WindowUtilKt;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.ClockFaceView;
import com.swmansion.reanimated.Utils;
import com.swmansion.rnscreens.ScreenFragment;
import expo.modules.notifications.notifications.handling.SingleNotificationHandlerTask;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.VideoView;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class h35 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ h35(zi4 zi4Var, Runnable runnable) {
        this.x = 4;
        this.y = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        sr5 sr5Var;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((pj2) obj).invoke();
                return;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((l55) obj).m--;
                return;
            case 2:
                ((e65) obj).s();
                return;
            case 3:
                ((PlayerView) obj).invalidate();
                return;
            case 4:
                Runnable runnable = (Runnable) obj;
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused) {
                }
                runnable.run();
                return;
            case 5:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) obj;
                ir3 ir3Var = processLifecycleOwner.C;
                if (processLifecycleOwner.y == 0) {
                    processLifecycleOwner.z = true;
                    ir3Var.d(uq3.ON_PAUSE);
                }
                if (processLifecycleOwner.x == 0 && processLifecycleOwner.z) {
                    ir3Var.d(uq3.ON_STOP);
                    processLifecycleOwner.A = true;
                    return;
                }
                return;
            case 6:
                ((kh) obj).invoke();
                return;
            case 7:
                ((ClockFaceView) obj).n();
                return;
            case 8:
                tm5 tm5Var = (tm5) obj;
                String mainComponentName = tm5Var.getMainComponentName();
                Bundle bundleComposeLaunchOptions = tm5Var.composeLaunchOptions();
                Activity activity = tm5Var.a;
                if (activity != null && (window = activity.getWindow()) != null) {
                    WindowUtilKt.updateEdgeToEdgeFeatureFlag(activity);
                    if (Build.VERSION.SDK_INT >= 26 && tm5Var.isWideColorGamutEnabled()) {
                        lo4.v(window);
                    }
                }
                if (ak4.c.enableBridgelessArchitecture()) {
                    tm5Var.e = new tn5(tm5Var.getPlainActivity(), tm5Var.getReactHost(), bundleComposeLaunchOptions);
                } else {
                    Activity plainActivity = tm5Var.getPlainActivity();
                    sr5 reactNativeHost = tm5Var.getReactNativeHost();
                    tm5Var.isFabricEnabled();
                    tm5Var.e = new sm5(tm5Var, plainActivity, reactNativeHost, bundleComposeLaunchOptions);
                }
                if (mainComponentName != null) {
                    tm5Var.getPlainActivity().getClass();
                    tm5Var.loadApp(mainComponentName);
                    return;
                }
                return;
            case 9:
                tn5 tn5Var = (tn5) obj;
                sr5 sr5Var2 = tn5Var.e;
                if (sr5Var2 == null || !sr5Var2.c()) {
                    return;
                }
                sr5 sr5Var3 = tn5Var.e;
                if ((sr5Var3 != null ? sr5Var3.a() : null) == null || (sr5Var = tn5Var.e) == null) {
                    return;
                }
                xp5 xp5VarA = sr5Var.a();
                sn2.b(xp5VarA.m, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call.");
                xp5VarA.d();
                return;
            case 10:
                int i2 = ReactInstance.h;
                Trace.beginSection(xq7.V("initializeEagerTurboModules"));
                TurboModuleManager turboModuleManager = ((ReactInstance) obj).b;
                Iterator it = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it.hasNext()) {
                    turboModuleManager.getModule((String) it.next());
                }
                Trace.endSection();
                return;
            case 11:
                ((lr5) obj).c();
                return;
            case 12:
                rt5 rt5Var = (rt5) ((qt5) obj).c.get();
                if (rt5Var != null) {
                    rt5Var.removeAllViews();
                    rt5Var.setId(-1);
                    return;
                }
                return;
            case 13:
                ((pe6) obj).g();
                return;
            case 14:
                af6 af6Var = (af6) obj;
                if (af6Var != null) {
                    ((ScreenFragment) af6Var).e0().bringToFront();
                    return;
                }
                return;
            case 15:
                nc1 nc1Var = (nc1) obj;
                synchronized (((ArrayDeque) nc1Var.B)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) nc1Var.y).edit();
                    String str = (String) nc1Var.z;
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = ((ArrayDeque) nc1Var.B).iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                        sb.append((String) nc1Var.A);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            case 16:
                f40 f40Var = (f40) obj;
                f40Var.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) f40Var.e;
                qw7 qw7Var = sideSheetBehavior.i;
                if (qw7Var != null && qw7Var.g()) {
                    f40Var.b(f40Var.b);
                    return;
                } else {
                    if (sideSheetBehavior.h == 2) {
                        sideSheetBehavior.x(f40Var.b);
                        return;
                    }
                    return;
                }
            case 17:
                ((SingleNotificationHandlerTask) obj).handleTimeout();
                return;
            case 18:
                ou6 ou6Var = (ou6) obj;
                Surface surface = ou6Var.E;
                if (surface != null) {
                    Iterator it3 = ou6Var.x.iterator();
                    while (it3.hasNext()) {
                        ((rx1) it3.next()).x.t1(null);
                    }
                }
                SurfaceTexture surfaceTexture = ou6Var.D;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                ou6Var.D = null;
                ou6Var.E = null;
                return;
            case 19:
                ((cw6) obj).z();
                return;
            case 20:
                ((hw6) obj).e();
                return;
            case 21:
                ux6 ux6Var = (ux6) obj;
                ux6Var.B = false;
                ux6Var.measure(View.MeasureSpec.makeMeasureSpec(ux6Var.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ux6Var.getHeight(), 1073741824));
                ux6Var.layout(ux6Var.getLeft(), ux6Var.getTop(), ux6Var.getRight(), ux6Var.getBottom());
                return;
            case 22:
                SurfaceMountingManager.b((SurfaceMountingManager) obj);
                return;
            case 23:
                h57 h57Var = ((i57) obj).a;
                ViewParent parent = h57Var.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(h57Var);
                    return;
                }
                return;
            case 24:
                zp0 zp0Var = (zp0) obj;
                zp0Var.x = false;
                ((sw4) zp0Var.A).invoke();
                return;
            case 25:
                ((g77) obj).m();
                return;
            case 26:
                ((TextInputLayout) obj).B.requestLayout();
                return;
            case 27:
                Utils.a((Runnable[]) obj);
                return;
            case 28:
                du7 du7Var = (du7) obj;
                l24.h(((bu7) du7Var).x, du7Var);
                return;
            default:
                VideoView.mLayoutRunnable$lambda$8((VideoView) obj);
                return;
        }
    }

    public /* synthetic */ h35(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
