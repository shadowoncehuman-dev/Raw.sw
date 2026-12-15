package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vu4 implements rk3 {
    public final Object b;

    public vu4(Object obj) {
        xq7.j(obj, "Argument must not be null");
        this.b = obj;
    }

    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(rk3.a));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vu4) {
            return this.b.equals(((vu4) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
