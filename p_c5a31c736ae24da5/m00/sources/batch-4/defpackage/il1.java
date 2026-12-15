package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class il1 {
    public static final /* synthetic */ il1[] A;
    public static final il1 x;
    public static final il1 y;
    public static final il1 z;

    static {
        il1 il1Var = new il1("ALWAYS", 0);
        x = il1Var;
        il1 il1Var2 = new il1("AUTO", 1);
        y = il1Var2;
        il1 il1Var3 = new il1("NEVER", 2);
        z = il1Var3;
        A = new il1[]{il1Var, il1Var2, il1Var3};
    }

    public static il1 valueOf(String str) {
        return (il1) Enum.valueOf(il1.class, str);
    }

    public static il1[] values() {
        return (il1[]) A.clone();
    }
}
