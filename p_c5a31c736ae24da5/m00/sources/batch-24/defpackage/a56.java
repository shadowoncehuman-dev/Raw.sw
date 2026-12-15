package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a56 implements Serializable {
    public final Object x;

    public /* synthetic */ a56(Object obj) {
        this.x = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof z46) {
            return ((z46) obj).x;
        }
        return null;
    }

    public static final boolean b(Object obj) {
        return obj instanceof z46;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a56) {
            return t73.d(this.x, ((a56) obj).x);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.x;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.x;
        if (obj instanceof z46) {
            return ((z46) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
