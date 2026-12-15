package defpackage;

import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class u20 extends FrameLayout {
    public static final boolean y;
    public RenderNode x;

    static {
        y = Build.VERSION.SDK_INT >= 31;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!y || !canvas.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
            return;
        }
        hh4.o(this.x, getWidth(), getHeight());
        super.dispatchDraw(e20.g(this.x));
        hh4.m(this.x);
        hh4.k(canvas, this.x);
    }
}
