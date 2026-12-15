package com.facebook.react.views.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import defpackage.d66;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0006\u0010\n\u001a\u00020\f\u001a\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0014\u0010\u0010\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\f*\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000\u001a\f\u0010\u0018\u001a\u00020\f*\u00020\u0011H\u0002\u001a\f\u0010\u0019\u001a\u00020\f*\u00020\u0011H\u0002\u001a\f\u0010\u001a\u001a\u00020\f*\u00020\u0011H\u0000\u001a\f\u0010\u001b\u001a\u00020\f*\u00020\u0011H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"LightNavigationBarColor", "", "getLightNavigationBarColor", "()I", "DarkNavigationBarColor", "getDarkNavigationBarColor", "value", "", "isEdgeToEdgeFeatureFlagOn", "()Z", "setEdgeToEdgeFeatureFlagOn", "(Z)V", "", "updateEdgeToEdgeFeatureFlag", "activity", "Landroid/app/Activity;", "setStatusBarTranslucency", "Landroid/view/Window;", "isTranslucent", "setStatusBarVisibility", "isHidden", "setStatusBarStyle", "style", "", "statusBarHide", "statusBarShow", "enableEdgeToEdge", "disableEdgeToEdge", "ReactAndroid"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WindowUtilKt {
    public static final /* synthetic */ int a = 0;
    private static boolean isEdgeToEdgeFeatureFlagOn;
    private static final int LightNavigationBarColor = Color.argb(230, 255, 255, 255);
    private static final int DarkNavigationBarColor = Color.argb(128, 27, 27, 27);

    public static final void disableEdgeToEdge(Window window) {
        window.getClass();
        zj4.D(window, true);
    }

    public static final void enableEdgeToEdge(Window window) {
        qx4 j48Var;
        window.getClass();
        boolean z = false;
        zj4.D(window, false);
        d66 d66Var = new d66(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            j48Var = new l48(window, d66Var);
        } else if (i >= 30) {
            j48Var = new k48(window, d66Var);
        } else {
            j48Var = i >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
        }
        Context context = window.getContext();
        context.getClass();
        boolean zW = zj4.w(context);
        window.setStatusBarColor(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            window.setNavigationBarColor(0);
            TypedArray typedArrayObtainStyledAttributes = window.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enforceNavigationBarContrast});
            typedArrayObtainStyledAttributes.getClass();
            try {
                boolean z2 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
                vy7.f(window);
                vy7.g(window, z2);
                if (z2) {
                    j48Var.J(!zW);
                }
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            if (i2 >= 26 && !zW) {
                z = true;
            }
            window.setNavigationBarColor(z ? LightNavigationBarColor : DarkNavigationBarColor);
            j48Var.J(z);
        }
        if (i2 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = i2 >= 30 ? 3 : 1;
        }
    }

    public static final int getDarkNavigationBarColor() {
        return DarkNavigationBarColor;
    }

    public static final int getLightNavigationBarColor() {
        return LightNavigationBarColor;
    }

    public static final boolean isEdgeToEdgeFeatureFlagOn() {
        return isEdgeToEdgeFeatureFlagOn;
    }

    public static final void setEdgeToEdgeFeatureFlagOn() {
        isEdgeToEdgeFeatureFlagOn = true;
    }

    public static final void setStatusBarStyle(Window window, String str) {
        window.getClass();
        if (Build.VERSION.SDK_INT <= 30) {
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility("dark-content".equals(str) ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        } else {
            if ("dark-content".equals(str)) {
                WindowInsetsController windowInsetsControllerO = p38.o(window);
                if (windowInsetsControllerO != null) {
                    p38.t(windowInsetsControllerO);
                    return;
                }
                return;
            }
            WindowInsetsController windowInsetsControllerO2 = p38.o(window);
            if (windowInsetsControllerO2 != null) {
                p38.w(windowInsetsControllerO2);
            }
        }
    }

    public static final void setStatusBarTranslucency(Window window, boolean z) {
        window.getClass();
        if (z) {
            window.getDecorView().setOnApplyWindowInsetsListener(new r48());
        } else {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
        }
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = nw7.a;
        decorView.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets setStatusBarTranslucency$lambda$0(View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        return windowInsetsOnApplyWindowInsets.replaceSystemWindowInsets(windowInsetsOnApplyWindowInsets.getSystemWindowInsetLeft(), 0, windowInsetsOnApplyWindowInsets.getSystemWindowInsetRight(), windowInsetsOnApplyWindowInsets.getSystemWindowInsetBottom());
    }

    public static final void setStatusBarVisibility(Window window, boolean z) {
        window.getClass();
        if (z) {
            statusBarHide(window);
        } else {
            statusBarShow(window);
        }
    }

    private static final void statusBarHide(Window window) {
        qx4 j48Var;
        if (window.getDecorView().isAttachedToWindow()) {
            if (!isEdgeToEdgeFeatureFlagOn) {
                if (Build.VERSION.SDK_INT >= 30) {
                    window.getAttributes().layoutInDisplayCutoutMode = 1;
                    p38.p(window);
                }
                window.addFlags(1024);
                window.clearFlags(2048);
                return;
            }
            d66 d66Var = new d66(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                j48Var = new l48(window, d66Var);
            } else if (i >= 30) {
                j48Var = new k48(window, d66Var);
            } else {
                j48Var = i >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
            }
            j48Var.S();
            j48Var.F(1);
        }
    }

    private static final void statusBarShow(Window window) {
        qx4 j48Var;
        if (window.getDecorView().isAttachedToWindow()) {
            if (!isEdgeToEdgeFeatureFlagOn) {
                if (Build.VERSION.SDK_INT >= 30) {
                    window.getAttributes().layoutInDisplayCutoutMode = 0;
                    p38.f(window);
                }
                window.addFlags(2048);
                window.clearFlags(1024);
                return;
            }
            d66 d66Var = new d66(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                j48Var = new l48(window, d66Var);
            } else if (i >= 30) {
                j48Var = new k48(window, d66Var);
            } else {
                j48Var = i >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
            }
            j48Var.S();
            j48Var.T(1);
        }
    }

    public static final void updateEdgeToEdgeFeatureFlag(Activity activity) {
        activity.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && activity.getApplicationInfo().targetSdkVersion >= 35) {
            if (i >= 36) {
                isEdgeToEdgeFeatureFlagOn = true;
            } else {
                TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowOptOutEdgeToEdgeEnforcement});
                typedArrayObtainStyledAttributes.getClass();
                try {
                    boolean z = !typedArrayObtainStyledAttributes.getBoolean(0, false);
                    typedArrayObtainStyledAttributes.recycle();
                    isEdgeToEdgeFeatureFlagOn = z;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
        }
        if (isEdgeToEdgeFeatureFlagOn) {
            Window window = activity.getWindow();
            window.getClass();
            enableEdgeToEdge(window);
        }
    }

    public static final void setEdgeToEdgeFeatureFlagOn(boolean z) {
        isEdgeToEdgeFeatureFlagOn = z;
    }
}
