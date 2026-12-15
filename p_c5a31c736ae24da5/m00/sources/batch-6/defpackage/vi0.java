package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vi0 {
    public static final vi0 x;
    public static final /* synthetic */ vi0[] y;

    /* JADX INFO: Fake field, exist only in values array */
    vi0 EF0;

    static {
        vi0 vi0Var = new vi0("UNKNOWN", 0);
        vi0 vi0Var2 = new vi0("ANDROID_FIREBASE", 1);
        x = vi0Var2;
        y = new vi0[]{vi0Var, vi0Var2};
    }

    public static vi0 valueOf(String str) {
        return (vi0) Enum.valueOf(vi0.class, str);
    }

    public static vi0[] values() {
        return (vi0[]) y.clone();
    }
}
