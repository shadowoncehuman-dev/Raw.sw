package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n47 extends Animation {
    public final /* synthetic */ int x;
    public final /* synthetic */ st5 y;

    public /* synthetic */ n47(st5 st5Var, int i) {
        this.x = i;
        this.y = st5Var;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.x;
        st5 st5Var = this.y;
        switch (i) {
            case 0:
                boolean z = ((r47) st5Var).g0;
                int iAbs = ((r47) st5Var).U;
                if (!z) {
                    iAbs -= Math.abs(((r47) st5Var).T);
                }
                int i2 = ((r47) st5Var).S;
                st5Var.setTargetOffsetTopAndBottom((i2 + ((int) ((iAbs - i2) * f))) - ((r47) st5Var).Q.getTop());
                dh0 dh0Var = ((r47) st5Var).W;
                float f2 = 1.0f - f;
                ch0 ch0Var = dh0Var.x;
                if (f2 != ch0Var.p) {
                    ch0Var.p = f2;
                }
                dh0Var.invalidateSelf();
                break;
            default:
                st5Var.k(f);
                break;
        }
    }
}
