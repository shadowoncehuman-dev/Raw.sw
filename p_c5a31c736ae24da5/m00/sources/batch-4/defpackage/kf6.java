package defpackage;

import android.view.View;
import android.view.WindowInsets;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class kf6 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ pe6 a;
    public final /* synthetic */ ScreenStackFragment b;

    public /* synthetic */ kf6(pe6 pe6Var, ScreenStackFragment screenStackFragment) {
        this.a = pe6Var;
        this.b = screenStackFragment;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        this.b.k0(h48.g(this.a, windowInsets));
        return windowInsets;
    }
}
