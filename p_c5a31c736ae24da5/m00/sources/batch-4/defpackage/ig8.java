package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ig8 extends bm8 {
    private static final ig8 zzg;
    private int zzb;
    private String zzd = "";
    private im8 zze = mn8.B;
    private boolean zzf;

    static {
        ig8 ig8Var = new ig8();
        zzg = ig8Var;
        bm8.l(ig8.class, ig8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", vg8.class, "zzf"});
        }
        if (i2 == 3) {
            return new ig8();
        }
        if (i2 == 4) {
            return new of8(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final String o() {
        return this.zzd;
    }
}
