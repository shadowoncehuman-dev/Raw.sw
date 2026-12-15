package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x0 extends g {
    public float C;
    public float D;
    public float E;
    public float F;
    public String G;
    public int H;

    @Override // com.horcrux.svg.g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        saveDefinition();
    }

    public final void p(Canvas canvas, Paint paint, float f, float f2, float f3) {
        if (this.G != null) {
            float f4 = this.C;
            float f5 = this.mScale;
            float f6 = this.D;
            canvas.concat(a51.m(new RectF(f4 * f5, f6 * f5, (f4 + this.E) * f5, (f6 + this.F) * f5), new RectF(0.0f, 0.0f, f2, f3), this.G, this.H));
            super.draw(canvas, paint, f);
        }
    }
}
