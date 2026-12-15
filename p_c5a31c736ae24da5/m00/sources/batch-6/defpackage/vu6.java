package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.MainActivity;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vu6 extends u9 {
    public boolean D;
    public final uu6 E;

    public vu6(MainActivity mainActivity) {
        super(mainActivity);
        this.D = true;
        this.E = new uu6(this, mainActivity);
    }

    @Override // defpackage.u9
    public final void a() {
        int i;
        MainActivity mainActivity = (MainActivity) this.z;
        Resources.Theme theme = mainActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) && (i = typedValue.resourceId) != 0) {
            mainActivity.setTheme(i);
        }
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.E);
        }
    }

    @Override // defpackage.u9
    public final void c(a66 a66Var) {
        ((MainActivity) this.z).getSplashScreen().setOnExitAnimationListener(new tu6(this, a66Var));
    }
}
