package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vl2 implements Comparable {
    public final int x;
    public final a58 y;
    public final boolean z;

    public vl2(int i, a58 a58Var, boolean z) {
        this.x = i;
        this.y = a58Var;
        this.z = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.x - ((vl2) obj).x;
    }
}
