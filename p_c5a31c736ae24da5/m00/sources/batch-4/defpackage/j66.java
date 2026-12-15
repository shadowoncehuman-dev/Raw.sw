package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j66 extends af2 {
    public Drawable A;
    public ye B;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            ye yeVar = this.B;
            if (yeVar != null && !yeVar.d) {
                g12.q(dm1.class, "%x: Draw requested for a non-attached controller %x. %s", new Object[]{Integer.valueOf(System.identityHashCode(yeVar)), Integer.valueOf(System.identityHashCode((bm1) yeVar.b)), yeVar.toString()});
                yeVar.e = true;
                yeVar.f = true;
                yeVar.d();
            }
            super.draw(canvas);
            Drawable drawable = this.A;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.A.draw(canvas);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        ye yeVar = this.B;
        if (yeVar != null) {
            yeVar.h(z);
        }
        return super.setVisible(z, z2);
    }
}
