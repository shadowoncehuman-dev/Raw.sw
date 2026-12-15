package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import com.testranker.android.MainActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uu6 implements ViewGroup.OnHierarchyChangeListener {
    public final /* synthetic */ vu6 x;
    public final /* synthetic */ MainActivity y;

    public uu6(vu6 vu6Var, MainActivity mainActivity) {
        this.x = vu6Var;
        this.y = mainActivity;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        if (y66.t(view2)) {
            SplashScreenView splashScreenViewM = y66.m(view2);
            splashScreenViewM.getClass();
            WindowInsets windowInsetsO = l16.o(l16.n());
            windowInsetsO.getClass();
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            this.x.D = (windowInsetsO == splashScreenViewM.getRootView().computeSystemWindowInsets(windowInsetsO, rect) && rect.isEmpty()) ? false : true;
            View decorView = this.y.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
