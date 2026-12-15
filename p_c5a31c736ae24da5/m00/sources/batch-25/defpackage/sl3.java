package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sl3 extends am3 {
    public final boolean a;

    public sl3(boolean z) {
        this.a = z;
    }

    public final Object a() {
        return Boolean.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sl3) && this.a == ((sl3) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }
}
