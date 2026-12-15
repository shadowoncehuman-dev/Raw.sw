package defpackage;

import java.io.File;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b42 {
    public final File a;
    public final byte[] b;

    public b42(File file, byte[] bArr) {
        file.getClass();
        bArr.getClass();
        this.a = file;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b42)) {
            return false;
        }
        b42 b42Var = (b42) obj;
        return t73.d(this.a, b42Var.a) && t73.d(this.b, b42Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FileDownloadResult(file=" + this.a + ", hash=" + Arrays.toString(this.b) + ")";
    }
}
