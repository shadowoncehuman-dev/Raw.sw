package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sp7 {
    public static final sp7 A;
    public static final /* synthetic */ sp7[] B;
    public static final /* synthetic */ ts1 C;
    public static final sp7 x;
    public static final sp7 y;
    public static final sp7 z;

    static {
        sp7 sp7Var = new sp7("Idle", 0);
        x = sp7Var;
        sp7 sp7Var2 = new sp7("Checking", 1);
        y = sp7Var2;
        sp7 sp7Var3 = new sp7("Downloading", 2);
        z = sp7Var3;
        sp7 sp7Var4 = new sp7("Restarting", 3);
        A = sp7Var4;
        sp7[] sp7VarArr = {sp7Var, sp7Var2, sp7Var3, sp7Var4};
        B = sp7VarArr;
        C = new ts1(sp7VarArr);
    }

    public static sp7 valueOf(String str) {
        return (sp7) Enum.valueOf(sp7.class, str);
    }

    public static sp7[] values() {
        return (sp7[]) B.clone();
    }
}
