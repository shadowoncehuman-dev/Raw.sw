package com.horcrux.svg;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n extends g {
    public static final float[] P = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public ua6 C;
    public ua6 D;
    public ua6 E;
    public ua6 F;
    public int G;
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public String M;
    public int N;
    public Matrix O;

    @Override // com.horcrux.svg.g, com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            o50 o50Var = new o50(3, new ua6[]{this.C, this.D, this.E, this.F}, this.G);
            o50Var.e = this.H == 1;
            o50Var.h = this;
            Matrix matrix = this.O;
            if (matrix != null) {
                o50Var.f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.G == 2 || this.H == 2) {
                o50Var.g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(o50Var, this.mName);
        }
    }
}
