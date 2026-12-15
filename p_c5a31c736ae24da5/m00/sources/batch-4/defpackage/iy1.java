package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iy1 {
    public final md7 a;
    public final int[] b;

    public iy1(md7 md7Var, int... iArr) {
        if (iArr.length == 0) {
            q40.m("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = md7Var;
        this.b = iArr;
    }
}
