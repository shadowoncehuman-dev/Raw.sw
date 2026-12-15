package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ov0 {
    public static final /* synthetic */ ov0[] A;
    public static final ov0 x;
    public static final ov0 y;
    public static final ov0 z;

    static {
        ov0 ov0Var = new ov0("COROUTINE_SUSPENDED", 0);
        x = ov0Var;
        ov0 ov0Var2 = new ov0("UNDECIDED", 1);
        y = ov0Var2;
        ov0 ov0Var3 = new ov0("RESUMED", 2);
        z = ov0Var3;
        A = new ov0[]{ov0Var, ov0Var2, ov0Var3};
    }

    public static ov0 valueOf(String str) {
        return (ov0) Enum.valueOf(ov0.class, str);
    }

    public static ov0[] values() {
        return (ov0[]) A.clone();
    }
}
