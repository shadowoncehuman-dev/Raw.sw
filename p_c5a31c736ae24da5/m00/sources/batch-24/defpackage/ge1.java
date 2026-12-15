package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ge1 {
    public static final /* synthetic */ ge1[] A;
    public static final ge1 x;
    public static final ge1 y;
    public static final ge1 z;

    static {
        ge1 ge1Var = new ge1("WARNING", 0);
        x = ge1Var;
        ge1 ge1Var2 = new ge1("ERROR", 1);
        y = ge1Var2;
        ge1 ge1Var3 = new ge1("HIDDEN", 2);
        z = ge1Var3;
        A = new ge1[]{ge1Var, ge1Var2, ge1Var3};
    }

    public static ge1 valueOf(String str) {
        return (ge1) Enum.valueOf(ge1.class, str);
    }

    public static ge1[] values() {
        return (ge1[]) A.clone();
    }
}
