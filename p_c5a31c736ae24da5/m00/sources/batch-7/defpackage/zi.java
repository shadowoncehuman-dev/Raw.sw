package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zi {
    public static final zi x;
    public static final zi y;
    public static final /* synthetic */ zi[] z;

    static {
        zi ziVar = new zi("COLD", 0);
        x = ziVar;
        zi ziVar2 = new zi("WARM", 1);
        y = ziVar2;
        z = new zi[]{ziVar, ziVar2};
    }

    public static zi valueOf(String str) {
        return (zi) Enum.valueOf(zi.class, str);
    }

    public static zi[] values() {
        return (zi[]) z.clone();
    }
}
