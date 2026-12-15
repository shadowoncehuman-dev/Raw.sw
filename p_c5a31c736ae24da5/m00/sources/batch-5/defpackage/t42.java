package defpackage;

import android.net.Uri;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t42 implements Serializable {
    public final q35 A;
    public final Uri x;
    public final List y;
    public final boolean z;

    public t42(Uri uri, List list, boolean z, q35 q35Var) {
        this.x = uri;
        this.y = list;
        this.z = z;
        this.A = q35Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t42)) {
            return false;
        }
        t42 t42Var = (t42) obj;
        return t73.d(this.x, t42Var.x) && this.y.equals(t42Var.y) && this.z == t42Var.z && this.A == t42Var.A;
    }

    public final int hashCode() {
        Uri uri = this.x;
        return this.A.hashCode() + bv0.c(d37.g((uri == null ? 0 : uri.hashCode()) * 31, 31, this.y), 31, this.z);
    }

    public final String toString() {
        return "FilePickerContractOptions(initialUri=" + this.x + ", mimeTypes=" + this.y + ", multipleFiles=" + this.z + ", pickerType=" + this.A + ")";
    }
}
