package defpackage;

import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l34 extends pb6 {
    public final int l;

    public l34(int i) {
        this.l = i;
    }

    @Override // defpackage.pb6
    public final float B(ym6 ym6Var) {
        float[] fArr = ((m34) ym6Var).Z;
        if (fArr != null) {
            return fArr[this.l];
        }
        return 0.0f;
    }

    @Override // defpackage.pb6
    public final void R(ym6 ym6Var, float f) {
        m34 m34Var = (m34) ym6Var;
        float[] fArr = m34Var.Z;
        if (fArr != null) {
            int i = this.l;
            if (fArr[i] != f) {
                fArr[i] = f;
                js jsVar = m34Var.b0;
                if (jsVar != null) {
                    float fH = m34Var.h();
                    MaterialButton materialButton = (MaterialButton) jsVar.y;
                    int i2 = (int) (fH * 0.11f);
                    if (materialButton.e0 != i2) {
                        materialButton.e0 = i2;
                        materialButton.w();
                        materialButton.invalidate();
                    }
                }
                m34Var.invalidateSelf();
            }
        }
    }
}
