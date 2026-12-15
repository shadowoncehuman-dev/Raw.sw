package defpackage;

import expo.modules.imagepicker.ImagePickerOptions;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mc0 implements Serializable {
    public final String x;
    public final ImagePickerOptions y;

    public mc0(String str, ImagePickerOptions imagePickerOptions) {
        this.x = str;
        this.y = imagePickerOptions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mc0) {
            mc0 mc0Var = (mc0) obj;
            return this.x.equals(mc0Var.x) && this.y == mc0Var.y;
        }
        return false;
    }

    public final int hashCode() {
        return this.y.hashCode() + (this.x.hashCode() * 31);
    }

    public final String toString() {
        return "CameraContractOptions(uri=" + this.x + ", options=" + this.y + ")";
    }
}
