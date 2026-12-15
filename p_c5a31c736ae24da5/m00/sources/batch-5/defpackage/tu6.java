package defpackage;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import com.testranker.android.MainActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tu6 implements SplashScreen.OnExitAnimationListener {
    public final /* synthetic */ vu6 a;

    public /* synthetic */ tu6(vu6 vu6Var, a66 a66Var) {
        this.a = vu6Var;
    }

    @Override // android.window.SplashScreen.OnExitAnimationListener
    public final void onSplashScreenExit(SplashScreenView splashScreenView) {
        vu6 vu6Var = this.a;
        MainActivity mainActivity = (MainActivity) ((u9) vu6Var).z;
        splashScreenView.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = mainActivity.getTheme();
            Window window = mainActivity.getWindow();
            if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    window.clearFlags(Integer.MIN_VALUE);
                }
            }
            View decorView = window.getDecorView();
            decorView.getClass();
            ViewGroup viewGroup = (ViewGroup) decorView;
            ak4.d(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            ar5.s(window, vu6Var.D);
        }
        hq6 hq6Var = new hq6(mainActivity);
        ba5 ba5Var = (ba5) hq6Var.x;
        ba5Var.getClass();
        ((av6) ba5Var).B = splashScreenView;
        a66.o(hq6Var);
    }
}
