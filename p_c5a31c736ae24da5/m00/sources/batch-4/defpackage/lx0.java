package defpackage;

import android.graphics.Bitmap;
import expo.modules.imagepicker.ImagePickerOptions;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lx0 implements Serializable {
    public final Bitmap.CompressFormat A;
    public final String x;
    public final ImagePickerOptions y;
    public final File z;

    public lx0(String str, ImagePickerOptions imagePickerOptions, File file, Bitmap.CompressFormat compressFormat) {
        this.x = str;
        this.y = imagePickerOptions;
        this.z = file;
        this.A = compressFormat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lx0) {
            lx0 lx0Var = (lx0) obj;
            if (this.x.equals(lx0Var.x) && this.y == lx0Var.y && this.z.equals(lx0Var.z) && this.A == lx0Var.A) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.A.hashCode() + ((this.z.hashCode() + ((this.y.hashCode() + (this.x.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CropImageContractOptions(sourceUri=" + this.x + ", options=" + this.y + ", outputFile=" + this.z + ", compressFormat=" + this.A + ")";
    }
}
