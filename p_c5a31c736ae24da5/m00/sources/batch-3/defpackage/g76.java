package defpackage;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g76 extends f76 {
    @Override // defpackage.f76, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        ej2.z();
        if (!this.y) {
            super.draw(canvas);
            ej2.z();
            return;
        }
        d();
        a();
        canvas.clipPath(this.z);
        super.draw(canvas);
        ej2.z();
    }
}
