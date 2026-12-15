package defpackage;

import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d62 {
    public final DownloadOptionsLegacy a;
    public final qv5 b;
    public final File c;
    public final boolean d;
    public final cd5 e;

    public d62(DownloadOptionsLegacy downloadOptionsLegacy, qv5 qv5Var, File file, boolean z, cd5 cd5Var) {
        cd5Var.getClass();
        this.a = downloadOptionsLegacy;
        this.b = qv5Var;
        this.c = file;
        this.d = z;
        this.e = cd5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d62) {
            d62 d62Var = (d62) obj;
            if (this.a.equals(d62Var.a) && this.b == d62Var.b && this.c.equals(d62Var.c) && this.d == d62Var.d && t73.d(this.e, d62Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + bv0.c((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "DownloadResumableTaskParams(options=" + this.a + ", call=" + this.b + ", file=" + this.c + ", isResume=" + this.d + ", promise=" + this.e + ")";
    }
}
