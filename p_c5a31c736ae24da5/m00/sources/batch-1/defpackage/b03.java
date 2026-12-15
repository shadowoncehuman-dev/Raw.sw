package defpackage;

import expo.modules.imagepicker.ImagePickerOptions;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b03 implements Serializable {
    public final ImagePickerOptions x;

    public b03(ImagePickerOptions imagePickerOptions) {
        this.x = imagePickerOptions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b03) && this.x == ((b03) obj).x;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return "ImageLibraryContractOptions(options=" + this.x + ")";
    }
}
