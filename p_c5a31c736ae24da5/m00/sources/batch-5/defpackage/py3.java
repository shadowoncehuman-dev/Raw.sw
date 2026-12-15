package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class py3 {
    public static final py3 A;
    public static final py3 B;
    public static final py3 C;
    public static final /* synthetic */ py3[] D;
    public static final py3 x;
    public static final py3 y;
    public static final py3 z;

    static {
        py3 py3Var = new py3("SET_ANIMATION", 0);
        x = py3Var;
        py3 py3Var2 = new py3("SET_PROGRESS", 1);
        y = py3Var2;
        py3 py3Var3 = new py3("SET_REPEAT_MODE", 2);
        z = py3Var3;
        py3 py3Var4 = new py3("SET_REPEAT_COUNT", 3);
        A = py3Var4;
        py3 py3Var5 = new py3("SET_IMAGE_ASSETS", 4);
        B = py3Var5;
        py3 py3Var6 = new py3("PLAY_OPTION", 5);
        C = py3Var6;
        D = new py3[]{py3Var, py3Var2, py3Var3, py3Var4, py3Var5, py3Var6};
    }

    public static py3 valueOf(String str) {
        return (py3) Enum.valueOf(py3.class, str);
    }

    public static py3[] values() {
        return (py3[]) D.clone();
    }
}
