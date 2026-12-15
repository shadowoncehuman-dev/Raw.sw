package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tl3 extends am3 {
    public final byte a;

    public tl3(byte b) {
        this.a = b;
    }

    public final Object a() {
        return Byte.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tl3) && this.a == ((tl3) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
