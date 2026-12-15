package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ud2 implements Comparable {
    public final String A;
    public final int x;
    public final int y;
    public final String z;

    public ud2(String str, int i, int i2, String str2) {
        str.getClass();
        str2.getClass();
        this.x = i;
        this.y = i2;
        this.z = str;
        this.A = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ud2 ud2Var = (ud2) obj;
        ud2Var.getClass();
        int i = this.x - ud2Var.x;
        return i == 0 ? this.y - ud2Var.y : i;
    }
}
