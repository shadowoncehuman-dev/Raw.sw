package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ot3 {
    public final Object a;
    public b40 b = new b40(4);
    public boolean c;
    public boolean d;

    public ot3(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ot3.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ot3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
