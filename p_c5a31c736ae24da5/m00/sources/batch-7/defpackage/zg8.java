package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zg8 extends bm8 {
    private static final zg8 zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        zg8 zg8Var = new zg8();
        zzi = zg8Var;
        bm8.l(zg8.class, zg8Var);
    }

    public static zg8 q() {
        return zzi;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zg8();
        }
        if (i2 == 4) {
            return new of8(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        throw null;
    }

    public final int o() {
        return this.zzg;
    }

    public final String p() {
        return this.zzh;
    }
}
