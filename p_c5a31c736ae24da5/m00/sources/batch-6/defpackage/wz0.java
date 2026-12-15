package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wz0 extends k34 {
    public final RectF q;

    public wz0(wz0 wz0Var) {
        super(wz0Var);
        this.q = wz0Var.q;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        xz0 xz0Var = new xz0(this);
        xz0Var.e0 = this;
        xz0Var.invalidateSelf();
        return xz0Var;
    }

    public wz0(am6 am6Var, RectF rectF) {
        super(am6Var);
        this.q = rectF;
    }
}
