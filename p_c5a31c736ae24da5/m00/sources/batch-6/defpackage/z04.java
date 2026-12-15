package defpackage;

import android.graphics.Bitmap;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z04 {
    public final Bitmap a;
    public final CodedException b;

    public z04(Bitmap bitmap, CodedException codedException) {
        this.a = bitmap;
        this.b = codedException;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z04)) {
            return false;
        }
        z04 z04Var = (z04) obj;
        return t73.d(this.a, z04Var.a) && t73.d(this.b, z04Var.b);
    }

    public final int hashCode() {
        Bitmap bitmap = this.a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        CodedException codedException = this.b;
        return iHashCode + (codedException != null ? codedException.hashCode() : 0);
    }

    public final String toString() {
        return "ManipulatorResult(value=" + this.a + ", error=" + this.b + ")";
    }
}
