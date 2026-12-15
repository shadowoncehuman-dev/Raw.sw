package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fi3 {
    public static final fi3 x;
    public static final fi3 y;
    public static final /* synthetic */ fi3[] z;

    static {
        fi3 fi3Var = new fi3("DECLARED", 0);
        x = fi3Var;
        fi3 fi3Var2 = new fi3("INHERITED", 1);
        y = fi3Var2;
        z = new fi3[]{fi3Var, fi3Var2};
    }

    public static fi3 valueOf(String str) {
        return (fi3) Enum.valueOf(fi3.class, str);
    }

    public static fi3[] values() {
        return (fi3[]) z.clone();
    }
}
