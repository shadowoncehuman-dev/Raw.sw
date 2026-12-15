package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m53 {
    public static final /* synthetic */ m53[] A;
    public static final m53 x;
    public static final m53 y;
    public static final m53 z;

    static {
        m53 m53Var = new m53("ALL", 0);
        x = m53Var;
        m53 m53Var2 = new m53("SYSTEM", 1);
        y = m53Var2;
        m53 m53Var3 = new m53("INTERFACE", 2);
        z = m53Var3;
        A = new m53[]{m53Var, m53Var2, m53Var3};
    }

    public static m53 valueOf(String str) {
        return (m53) Enum.valueOf(m53.class, str);
    }

    public static m53[] values() {
        return (m53[]) A.clone();
    }
}
