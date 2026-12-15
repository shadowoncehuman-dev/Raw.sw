package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nc {
    public static final nc x;
    public static final nc y;
    public static final /* synthetic */ nc[] z;

    static {
        nc ncVar = new nc("JAVA", 0);
        x = ncVar;
        nc ncVar2 = new nc("KOTLIN", 1);
        y = ncVar2;
        z = new nc[]{ncVar, ncVar2};
    }

    public static nc valueOf(String str) {
        return (nc) Enum.valueOf(nc.class, str);
    }

    public static nc[] values() {
        return (nc[]) z.clone();
    }
}
