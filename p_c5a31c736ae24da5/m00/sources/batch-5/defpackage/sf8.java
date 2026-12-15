package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sf8 extends bm8 {
    private static final sf8 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private nf8 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        sf8 sf8Var = new sf8();
        zzj = sf8Var;
        bm8.l(sf8.class, sf8Var);
    }

    public static rf8 w() {
        return (rf8) zzj.g();
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new sf8();
        }
        if (i2 == 4) {
            return new rf8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final String q() {
        return this.zze;
    }

    public final nf8 r() {
        nf8 nf8Var = this.zzf;
        return nf8Var == null ? nf8.w() : nf8Var;
    }

    public final boolean s() {
        return this.zzg;
    }

    public final boolean t() {
        return this.zzh;
    }

    public final boolean u() {
        return (this.zzb & 32) != 0;
    }

    public final boolean v() {
        return this.zzi;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
