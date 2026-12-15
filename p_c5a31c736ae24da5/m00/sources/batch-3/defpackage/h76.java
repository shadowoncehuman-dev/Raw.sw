package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h76 {
    public int a;
    public float[] b;
    public int c;
    public boolean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h76.class != obj.getClass()) {
            return false;
        }
        h76 h76Var = (h76) obj;
        if (this.c == h76Var.c && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && this.a == h76Var.a && this.d == h76Var.d) {
            return Arrays.equals(this.b, h76Var.b);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int iY = (i != 0 ? bv0.y(i) : 0) * 961;
        float[] fArr = this.b;
        return ((((iY + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.c) * 28629151) + (this.d ? 1 : 0);
    }
}
