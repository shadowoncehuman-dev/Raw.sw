package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y38 extends x38 {
    public y38(h48 h48Var, WindowInsets windowInsets) {
        super(h48Var, windowInsets);
    }

    @Override // defpackage.e48
    public h48 a() {
        return h48.g(null, dr7.c(this.c));
    }

    @Override // defpackage.w38, defpackage.e48
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y38)) {
            return false;
        }
        y38 y38Var = (y38) obj;
        return Objects.equals(this.c, y38Var.c) && Objects.equals(this.g, y38Var.g) && w38.L(this.h, y38Var.h);
    }

    @Override // defpackage.e48
    public yj1 g() {
        DisplayCutout displayCutoutB = dr7.b(this.c);
        if (displayCutoutB == null) {
            return null;
        }
        return new yj1(displayCutoutB);
    }

    @Override // defpackage.e48
    public int hashCode() {
        return this.c.hashCode();
    }
}
