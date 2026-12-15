package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cc implements ja0 {
    public final boolean a;
    public final String b;

    public cc(int i, boolean z) {
        this.a = z;
        this.b = pa3.g(i, "anim://");
    }

    @Override // defpackage.ja0
    public final boolean a(Uri uri) {
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        return u17.h0(string, this.b, false);
    }

    @Override // defpackage.ja0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ja0
    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!this.a) {
            return this == obj;
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !cc.class.equals(obj.getClass())) {
            return false;
        }
        return t73.d(this.b, ((cc) obj).b);
    }

    public final int hashCode() {
        return !this.a ? super.hashCode() : this.b.hashCode();
    }
}
