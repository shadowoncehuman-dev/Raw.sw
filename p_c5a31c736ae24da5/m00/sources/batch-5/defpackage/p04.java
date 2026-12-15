package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p04 {
    public static final p04 A;
    public static final /* synthetic */ p04[] B;
    public static final p04 x;
    public static final p04 y;
    public static final p04 z;

    static {
        p04 p04Var = new p04("QUEUED", 0);
        x = p04Var;
        p04 p04Var2 = new p04("RUNNING", 1);
        y = p04Var2;
        p04 p04Var3 = new p04("CANCELLED", 2);
        z = p04Var3;
        p04 p04Var4 = new p04("FINISHED", 3);
        A = p04Var4;
        B = new p04[]{p04Var, p04Var2, p04Var3, p04Var4};
    }

    public static p04 valueOf(String str) {
        return (p04) Enum.valueOf(p04.class, str);
    }

    public static p04[] values() {
        return (p04[]) B.clone();
    }
}
