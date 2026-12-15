package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sa7 implements co2 {
    public final Uri a;

    public sa7(Uri uri) {
        uri.getClass();
        this.a = uri;
    }

    public final Object a() {
        return new ra7(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sa7) && t73.d(this.a, ((sa7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return pa3.j("ThumbhashModelProvider(uri=", ")", this.a);
    }
}
