package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d34 {
    public wa a;
    public final /* synthetic */ f34 b;

    public d34(f34 f34Var) {
        this.b = f34Var;
    }

    public final void a(Drawable drawable) {
        f34 f34Var = this.b;
        ColorStateList colorStateList = f34Var.L;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(f34Var.P, colorStateList.getDefaultColor()));
        }
    }
}
