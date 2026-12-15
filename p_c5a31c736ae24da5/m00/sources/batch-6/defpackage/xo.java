package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xo {
    public static final xo A;
    public static final /* synthetic */ xo[] B;
    public static final xo x;
    public static final xo y;
    public static final xo z;

    static {
        xo xoVar = new xo("GRANTED", 0);
        x = xoVar;
        xo xoVar2 = new xo("DELAYED", 1);
        y = xoVar2;
        xo xoVar3 = new xo("FAILED", 2);
        z = xoVar3;
        xo xoVar4 = new xo("NOT_REQUESTED", 3);
        A = xoVar4;
        B = new xo[]{xoVar, xoVar2, xoVar3, xoVar4};
    }

    public static xo valueOf(String str) {
        return (xo) Enum.valueOf(xo.class, str);
    }

    public static xo[] values() {
        return (xo[]) B.clone();
    }
}
