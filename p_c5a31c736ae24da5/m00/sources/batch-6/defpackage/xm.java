package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xm {
    public static final xm x;
    public static final xm y;
    public static final /* synthetic */ xm[] z;

    static {
        xm xmVar = new xm("AUTOMATIC", 0);
        x = xmVar;
        xm xmVar2 = new xm("ENABLED", 1);
        y = xmVar2;
        z = new xm[]{xmVar, xmVar2, new xm("DISABLED", 2)};
    }

    public static xm valueOf(String str) {
        return (xm) Enum.valueOf(xm.class, str);
    }

    public static xm[] values() {
        return (xm[]) z.clone();
    }
}
