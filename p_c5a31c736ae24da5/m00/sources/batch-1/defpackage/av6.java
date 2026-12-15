package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.window.SplashScreenView;
import com.testranker.android.MainActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class av6 extends ba5 {
    public SplashScreenView B;

    @Override // defpackage.ba5
    public final ViewGroup I0() {
        SplashScreenView splashScreenView = this.B;
        if (splashScreenView != null) {
            return splashScreenView;
        }
        t73.J("platformView");
        throw null;
    }

    @Override // defpackage.ba5
    public final void Y0() {
        MainActivity mainActivity = (MainActivity) this.x;
        SplashScreenView splashScreenView = this.B;
        if (splashScreenView == null) {
            t73.J("platformView");
            throw null;
        }
        y66.w(splashScreenView);
        if (Build.VERSION.SDK_INT < 33) {
            Resources.Theme theme = mainActivity.getTheme();
            theme.getClass();
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            ak4.d(theme, decorView, new TypedValue());
        }
    }

    @Override // defpackage.ba5
    public final void y0() {
    }
}
