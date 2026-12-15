package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ed0 {
    public static final ed0 x;
    public static final /* synthetic */ ed0[] y;

    static {
        ed0 ed0Var = new ed0("FOR_SUBTYPING", 0);
        x = ed0Var;
        y = new ed0[]{ed0Var, new ed0("FOR_INCORPORATION", 1), new ed0("FROM_EXPRESSION", 2)};
    }

    public static ed0 valueOf(String str) {
        return (ed0) Enum.valueOf(ed0.class, str);
    }

    public static ed0[] values() {
        return (ed0[]) y.clone();
    }
}
