package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class em3 extends am3 {
    public final byte a;

    public em3(byte b) {
        this.a = b;
    }

    @Override // defpackage.am3
    public final Object a() {
        return new ij7(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof em3) && this.a == ((em3) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
