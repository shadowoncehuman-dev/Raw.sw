package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rd6 {
    public static final /* synthetic */ rd6[] A;
    public static final rd6 x;
    public static final rd6 y;
    public static final rd6 z;

    static {
        rd6 rd6Var = new rd6("NETWORK_UNMETERED", 0);
        x = rd6Var;
        rd6 rd6Var2 = new rd6("DEVICE_IDLE", 1);
        y = rd6Var2;
        rd6 rd6Var3 = new rd6("DEVICE_CHARGING", 2);
        z = rd6Var3;
        A = new rd6[]{rd6Var, rd6Var2, rd6Var3};
    }

    public static rd6 valueOf(String str) {
        return (rd6) Enum.valueOf(rd6.class, str);
    }

    public static rd6[] values() {
        return (rd6[]) A.clone();
    }
}
