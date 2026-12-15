package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rx6 {
    public static final /* synthetic */ rx6[] A;
    public static final rx6 x;
    public static final rx6 y;
    public static final rx6 z;

    static {
        rx6 rx6Var = new rx6("ACTION", 0);
        x = rx6Var;
        rx6 rx6Var2 = new rx6("TOGGLE", 1);
        y = rx6Var2;
        rx6 rx6Var3 = new rx6("AUTOMATIC", 2);
        z = rx6Var3;
        A = new rx6[]{rx6Var, rx6Var2, rx6Var3};
    }

    public static rx6 valueOf(String str) {
        return (rx6) Enum.valueOf(rx6.class, str);
    }

    public static rx6[] values() {
        return (rx6[]) A.clone();
    }
}
