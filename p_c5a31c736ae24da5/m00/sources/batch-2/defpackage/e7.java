package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.view.Window;
import com.testranker.android.R;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e7 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Activity y;

    public /* synthetic */ e7(Activity activity, int i) {
        this.x = i;
        this.y = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.app.Application] */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.app.Application$ActivityLifecycleCallbacks, f7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable th;
        ?? r4;
        ?? r3;
        int i;
        int i2 = this.x;
        ?? f7Var = 27;
        boolean z = true;
        Activity activity = this.y;
        switch (i2) {
            case 0:
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = g7.g;
                Method method = g7.f;
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28) {
                    activity.recreate();
                    return;
                }
                ?? application = 26;
                if (((i3 != 26 && i3 != 27) || method != null) && (g7.e != null || g7.d != null)) {
                    try {
                        Object obj2 = g7.c.get(activity);
                        if (obj2 != null && (obj = g7.b.get(activity)) != null) {
                            application = activity.getApplication();
                            f7Var = new f7(activity);
                            application.registerActivityLifecycleCallbacks(f7Var);
                            handler.post(new jl2(f7Var, 3, obj2));
                            if (i3 != 26 && i3 != 27) {
                                z = false;
                            }
                            try {
                                if (z) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r3 = application;
                                        r4 = f7Var;
                                        handler.post(new jl2(r3, 4, r4));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new jl2(application, 4, f7Var));
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                r3 = application;
                                r4 = f7Var;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                LinkedHashMap linkedHashMap = hp1.a;
                Window window = activity.getWindow();
                window.getClass();
                hp1.a(window);
                return;
            case 2:
                LinkedHashMap linkedHashMap2 = hp1.a;
                Window window2 = activity.getWindow();
                window2.getClass();
                hp1.a(window2);
                return;
            case 3:
                Window window3 = activity.getWindow();
                LinkedHashMap linkedHashMap3 = hp1.a;
                window3.getClass();
                o66 o66VarA = hp1.a(window3);
                zj4.D(window3, false);
                window3.setStatusBarColor(0);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 <= 27) {
                    window3.getDecorView().setOnSystemUiVisibilityChangeListener(new gp1(window3));
                }
                if (i4 < 27 || hp1.c(activity, R.attr.enforceNavigationBarContrast)) {
                    boolean zB = hp1.b(activity);
                    if (i4 >= 29) {
                        i = 0;
                    } else {
                        i = (i4 < 27 || !zB) ? ip1.b : ip1.a;
                    }
                    window3.setNavigationBarColor(i);
                    o66VarA.d(i4 >= 27 ? zB : false);
                    if (i4 >= 29) {
                        vy7.f(window3);
                        window3.setNavigationBarContrastEnforced(true);
                    }
                } else {
                    window3.setNavigationBarColor(0);
                    if (i4 >= 29) {
                        vy7.f(window3);
                        vy7.j(window3);
                    }
                }
                if (i4 >= 28) {
                    window3.getAttributes().layoutInDisplayCutoutMode = i4 < 30 ? 1 : 3;
                    return;
                }
                return;
            case 4:
                activity.getWindow().clearFlags(128);
                return;
            default:
                activity.getWindow().addFlags(128);
                return;
        }
    }
}
