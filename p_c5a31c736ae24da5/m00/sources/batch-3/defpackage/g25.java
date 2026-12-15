package defpackage;

import expo.modules.imagepicker.ImagePickerOptions;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g25 {
    public final List a;
    public final ImagePickerOptions b;

    public g25(List list, ImagePickerOptions imagePickerOptions) {
        this.a = list;
        this.b = imagePickerOptions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g25) {
            g25 g25Var = (g25) obj;
            return this.a.equals(g25Var.a) && this.b == g25Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingMediaPickingResult(data=" + this.a + ", options=" + this.b + ")";
    }
}
