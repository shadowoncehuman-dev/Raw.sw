package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m47 extends Animation {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ r47 z;

    public m47(r47 r47Var, int i, int i2) {
        this.z = r47Var;
        this.x = i;
        this.y = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        dh0 dh0Var = this.z.W;
        int i = this.x;
        dh0Var.setAlpha((int) (((this.y - i) * f) + i));
    }
}
