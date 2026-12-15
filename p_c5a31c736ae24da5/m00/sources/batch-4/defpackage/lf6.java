package defpackage;

import android.view.View;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lf6 implements View.OnLayoutChangeListener {
    public final /* synthetic */ k40 x;
    public final /* synthetic */ ScreenStackFragment y;

    public /* synthetic */ lf6(k40 k40Var, ScreenStackFragment screenStackFragment) {
        this.x = k40Var;
        this.y = screenStackFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fe6 fe6VarE0 = this.y.e0();
        k40 k40Var = this.x;
        k40Var.a = true;
        k40Var.a(fe6VarE0);
    }
}
