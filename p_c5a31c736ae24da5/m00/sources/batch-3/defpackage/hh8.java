package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hh8 extends bm8 {
    private static final hh8 zzn;
    private int zzb;
    private String zzd;
    private String zze;
    private String zzf;
    private long zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private long zzk;
    private ym8 zzl;
    private ym8 zzm;

    static {
        hh8 hh8Var = new hh8();
        zzn = hh8Var;
        bm8.l(hh8.class, hh8Var);
    }

    public hh8() {
        ym8 ym8Var = ym8.y;
        this.zzl = ym8Var;
        this.zzm = ym8Var;
        this.zzd = "";
        this.zze = "";
        this.zzf = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
    }

    public static bh8 N() {
        return (bh8) zzn.g();
    }

    public static hh8 O() {
        return zzn;
    }

    public final String A() {
        return this.zze;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final String C() {
        return this.zzf;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final long E() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zzb & 16) != 0;
    }

    public final String G() {
        return this.zzh;
    }

    public final boolean H() {
        return (this.zzb & 32) != 0;
    }

    public final String I() {
        return this.zzi;
    }

    public final boolean J() {
        return (this.zzb & 64) != 0;
    }

    public final String K() {
        return this.zzj;
    }

    public final boolean L() {
        return (this.zzb & 128) != 0;
    }

    public final long M() {
        return this.zzk;
    }

    public final /* synthetic */ void P(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void Q() {
        this.zzb &= -2;
        this.zzd = zzn.zzd;
    }

    public final /* synthetic */ void R(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void S() {
        this.zzb &= -3;
        this.zze = zzn.zze;
    }

    public final /* synthetic */ void T(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void U() {
        this.zzb &= -5;
        this.zzf = zzn.zzf;
    }

    public final /* synthetic */ void V(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", ch8.a, "zzm", eh8.a});
        }
        if (i2 == 3) {
            return new hh8();
        }
        if (i2 == 4) {
            return new bh8(zzn);
        }
        if (i2 == 5) {
            return zzn;
        }
        throw null;
    }

    public final /* synthetic */ void o(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    public final /* synthetic */ void p() {
        this.zzb &= -17;
        this.zzh = zzn.zzh;
    }

    public final /* synthetic */ void q(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    public final /* synthetic */ void r() {
        this.zzb &= -33;
        this.zzi = zzn.zzi;
    }

    public final /* synthetic */ void s(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    public final /* synthetic */ void t() {
        this.zzb &= -65;
        this.zzj = zzn.zzj;
    }

    public final /* synthetic */ void u(long j) {
        this.zzb |= 128;
        this.zzk = j;
    }

    public final ym8 v() {
        ym8 ym8Var = this.zzl;
        if (!ym8Var.x) {
            this.zzl = ym8Var.a();
        }
        return this.zzl;
    }

    public final ym8 w() {
        ym8 ym8Var = this.zzm;
        if (!ym8Var.x) {
            this.zzm = ym8Var.a();
        }
        return this.zzm;
    }

    public final boolean x() {
        return (this.zzb & 1) != 0;
    }

    public final String y() {
        return this.zzd;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
