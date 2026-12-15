package defpackage;

import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y02 extends jm7 implements Comparable {
    public final int A;
    public final ZipEntry z;

    public y02(String str, ZipEntry zipEntry, int i) {
        super(str, String.valueOf(zipEntry.getCrc()));
        this.z = zipEntry;
        this.A = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((jm7) this).x.compareTo(((jm7) ((y02) obj)).x);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y02.class == obj.getClass()) {
            y02 y02Var = (y02) obj;
            if (this.z.equals(y02Var.z) && this.A == y02Var.A) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.z.hashCode() + (this.A * 31);
    }
}
