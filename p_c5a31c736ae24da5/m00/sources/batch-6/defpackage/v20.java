package defpackage;

import android.graphics.Canvas;
import android.util.Log;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v20 extends FrameLayout {
    public p20 x;
    public int y;
    public boolean z;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.x.i(canvas)) {
            super.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated()) {
            this.x.b(this.z);
        } else {
            Log.e("BlurView", "BlurView can't be used in not hardware-accelerated window!");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x.b(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.x.h();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        p20 p20Var = this.x;
        if (p20Var instanceof n16) {
            hh4.y(((n16) p20Var).B, -f);
        }
    }
}
