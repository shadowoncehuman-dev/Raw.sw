package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sl1 implements p36, u43 {
    public final Drawable x;

    public sl1(Drawable drawable) {
        xq7.j(drawable, "Argument must not be null");
        this.x = drawable;
    }

    @Override // defpackage.p36
    public final Object get() {
        Drawable drawable = this.x;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    public void initialize() {
        Drawable drawable = this.x;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof bn2) {
            ((hn2) ((bn2) drawable).x.b).l.prepareToDraw();
        }
    }
}
