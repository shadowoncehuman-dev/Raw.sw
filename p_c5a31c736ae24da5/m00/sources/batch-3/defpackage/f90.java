package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f90 {
    public static final f90 x;
    public static final f90 y;
    public static final /* synthetic */ f90[] z;

    static {
        f90 f90Var = new f90("all", 0);
        x = f90Var;
        f90 f90Var2 = new f90("aural", 1);
        f90 f90Var3 = new f90("braille", 2);
        f90 f90Var4 = new f90("embossed", 3);
        f90 f90Var5 = new f90("handheld", 4);
        f90 f90Var6 = new f90("print", 5);
        f90 f90Var7 = new f90("projection", 6);
        f90 f90Var8 = new f90("screen", 7);
        y = f90Var8;
        z = new f90[]{f90Var, f90Var2, f90Var3, f90Var4, f90Var5, f90Var6, f90Var7, f90Var8, new f90("speech", 8), new f90("tty", 9), new f90("tv", 10)};
    }

    public static f90 valueOf(String str) {
        return (f90) Enum.valueOf(f90.class, str);
    }

    public static f90[] values() {
        return (f90[]) z.clone();
    }
}
