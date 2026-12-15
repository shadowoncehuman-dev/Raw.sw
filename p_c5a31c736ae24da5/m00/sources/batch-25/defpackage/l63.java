package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l63 extends j63 {
    public static final l63 A = new l63(1, 0, 1);

    @Override // defpackage.j63
    public final boolean equals(Object obj) {
        if (!(obj instanceof l63)) {
            return false;
        }
        if (isEmpty() && ((l63) obj).isEmpty()) {
            return true;
        }
        l63 l63Var = (l63) obj;
        return this.x == l63Var.x && this.y == l63Var.y;
    }

    @Override // defpackage.j63
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.x * 31) + this.y;
    }

    @Override // defpackage.j63
    public final boolean isEmpty() {
        return this.x > this.y;
    }

    @Override // defpackage.j63
    public final String toString() {
        return this.x + ".." + this.y;
    }
}
