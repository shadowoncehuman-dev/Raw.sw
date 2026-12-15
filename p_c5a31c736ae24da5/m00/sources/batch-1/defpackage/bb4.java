package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bb4 {
    public static final bb4 A;
    public static final bb4 B;
    public static final /* synthetic */ bb4[] C;
    public static final bb4 x;
    public static final bb4 y;
    public static final bb4 z;

    static {
        bb4 bb4Var = new bb4("OnCloseToDalvikHeapLimit", 0);
        x = bb4Var;
        bb4 bb4Var2 = new bb4("OnSystemMemoryCriticallyLowWhileAppInForeground", 1);
        y = bb4Var2;
        bb4 bb4Var3 = new bb4("OnSystemLowMemoryWhileAppInForeground", 2);
        z = bb4Var3;
        bb4 bb4Var4 = new bb4("OnSystemLowMemoryWhileAppInBackgroundLowSeverity", 3);
        A = bb4Var4;
        bb4 bb4Var5 = new bb4("OnSystemModerateMemory", 4);
        bb4 bb4Var6 = new bb4("OnAppBackgrounded", 5);
        B = bb4Var6;
        C = new bb4[]{bb4Var, bb4Var2, bb4Var3, bb4Var4, bb4Var5, bb4Var6, new bb4("OnJavaMemoryRed", 6), new bb4("OnJavaMemoryYellow", 7), new bb4("OnSystemMemoryRed", 8), new bb4("OnSystemMemoryYellow", 9), new bb4("OnAddressSpaceMemoryRed", 10), new bb4("OnSystemUiHidden", 11)};
    }

    public static bb4 valueOf(String str) {
        return (bb4) Enum.valueOf(bb4.class, str);
    }

    public static bb4[] values() {
        return (bb4[]) C.clone();
    }
}
