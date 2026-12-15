package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lv0 {
    public static final lv0 A;
    public static final lv0 B;
    public static final /* synthetic */ lv0[] C;
    public static final lv0 x;
    public static final lv0 y;
    public static final lv0 z;

    static {
        lv0 lv0Var = new lv0("CPU_ACQUIRED", 0);
        x = lv0Var;
        lv0 lv0Var2 = new lv0("BLOCKING", 1);
        y = lv0Var2;
        lv0 lv0Var3 = new lv0("PARKING", 2);
        z = lv0Var3;
        lv0 lv0Var4 = new lv0("DORMANT", 3);
        A = lv0Var4;
        lv0 lv0Var5 = new lv0("TERMINATED", 4);
        B = lv0Var5;
        C = new lv0[]{lv0Var, lv0Var2, lv0Var3, lv0Var4, lv0Var5};
    }

    public static lv0 valueOf(String str) {
        return (lv0) Enum.valueOf(lv0.class, str);
    }

    public static lv0[] values() {
        return (lv0[]) C.clone();
    }
}
