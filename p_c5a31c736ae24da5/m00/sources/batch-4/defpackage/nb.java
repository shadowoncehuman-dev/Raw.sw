package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nb implements ja0 {
    public final cc a;
    public final int b;

    public nb(cc ccVar, int i) {
        this.a = ccVar;
        this.b = i;
    }

    public final boolean a(Uri uri) {
        return this.a.a(uri);
    }

    public final boolean b() {
        return false;
    }

    public final String c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nb)) {
            return false;
        }
        nb nbVar = (nb) obj;
        return this.b == nbVar.b && this.a.equals(nbVar.a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 1013) + this.b;
    }

    public final String toString() {
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.p(this.a, "imageCacheKey");
        t58VarE0.k(this.b, "frameIndex");
        return t58VarE0.toString();
    }
}
