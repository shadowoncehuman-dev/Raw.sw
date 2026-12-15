package com.horcrux.svg;

import android.graphics.Matrix;
import com.facebook.react.bridge.ReadableArray;
import defpackage.tc1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o extends tc1 {
    public static final float[] G = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public ua6 A;
    public ua6 B;
    public ua6 C;
    public ReadableArray D;
    public int E;
    public Matrix F;
    public ua6 x;
    public ua6 y;
    public ua6 z;

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            o50 o50Var = new o50(2, new ua6[]{this.x, this.y, this.z, this.A, this.B, this.C}, this.E);
            o50Var.c = this.D;
            Matrix matrix = this.F;
            if (matrix != null) {
                o50Var.f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.E == 2) {
                o50Var.g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(o50Var, this.mName);
        }
    }
}
