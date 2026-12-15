package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s32 {
    public final File a;

    public s32(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof s32)) {
            return false;
        }
        return this.a.equals(((s32) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
