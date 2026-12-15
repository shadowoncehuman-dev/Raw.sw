package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xy7 extends wy7 {
    public final void A(View view, float f) {
        l16.v(view, f);
    }

    @Override // defpackage.wy7
    public final void E(View view, int i, int i2, int i3, int i4) {
        l16.w(view, i, i2, i3, i4);
    }

    @Override // defpackage.wy7
    public final void F(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.wy7
    public final void G(View view, Matrix matrix) {
        l16.x(view, matrix);
    }

    @Override // defpackage.wy7
    public final void H(ViewGroup viewGroup, Matrix matrix) {
        l16.D(viewGroup, matrix);
    }

    public final float p(View view) {
        return l16.b(view);
    }
}
