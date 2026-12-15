package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vq3 {
    public static final vq3 A;
    public static final vq3 B;
    public static final /* synthetic */ vq3[] C;
    public static final vq3 x;
    public static final vq3 y;
    public static final vq3 z;

    static {
        vq3 vq3Var = new vq3("DESTROYED", 0);
        x = vq3Var;
        vq3 vq3Var2 = new vq3("INITIALIZED", 1);
        y = vq3Var2;
        vq3 vq3Var3 = new vq3("CREATED", 2);
        z = vq3Var3;
        vq3 vq3Var4 = new vq3("STARTED", 3);
        A = vq3Var4;
        vq3 vq3Var5 = new vq3("RESUMED", 4);
        B = vq3Var5;
        C = new vq3[]{vq3Var, vq3Var2, vq3Var3, vq3Var4, vq3Var5};
    }

    public static vq3 valueOf(String str) {
        return (vq3) Enum.valueOf(vq3.class, str);
    }

    public static vq3[] values() {
        return (vq3[]) C.clone();
    }
}
