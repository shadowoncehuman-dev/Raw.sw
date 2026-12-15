package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bj8 extends bm8 {
    private static final bj8 zzj;
    private int zzb;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        bj8 bj8Var = new bj8();
        zzj = bj8Var;
        bm8.l(bj8.class, bj8Var);
    }

    public static aj8 z() {
        return (aj8) zzj.g();
    }

    public final /* synthetic */ void A(long j) {
        this.zzb |= 1;
        this.zzd = j;
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void D() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    public final /* synthetic */ void E(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final /* synthetic */ void F() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    public final /* synthetic */ void G(double d) {
        this.zzb |= 32;
        this.zzi = d;
    }

    public final /* synthetic */ void H() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }

    @Override // defpackage.bm8
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new bj8();
        }
        if (i2 == 4) {
            return new aj8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final long p() {
        return this.zzd;
    }

    public final String q() {
        return this.zze;
    }

    public final boolean r() {
        return (this.zzb & 4) != 0;
    }

    public final String s() {
        return this.zzf;
    }

    public final boolean t() {
        return (this.zzb & 8) != 0;
    }

    public final long u() {
        return this.zzg;
    }

    public final boolean v() {
        return (this.zzb & 16) != 0;
    }

    public final float w() {
        return this.zzh;
    }

    public final boolean x() {
        return (this.zzb & 32) != 0;
    }

    public final double y() {
        return this.zzi;
    }
}
