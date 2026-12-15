package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t06 {
    public static final t06 x;
    public static final /* synthetic */ t06[] y;

    /* JADX INFO: Fake field, exist only in values array */
    t06 EF0;

    static {
        t06 t06Var = new t06("EXPERIMENTAL", 0);
        t06 t06Var2 = new t06("CANARY", 1);
        t06 t06Var3 = new t06("STABLE", 2);
        x = t06Var3;
        y = new t06[]{t06Var, t06Var2, t06Var3};
    }

    public static t06 valueOf(String str) {
        return (t06) Enum.valueOf(t06.class, str);
    }

    public static t06[] values() {
        return (t06[]) y.clone();
    }
}
