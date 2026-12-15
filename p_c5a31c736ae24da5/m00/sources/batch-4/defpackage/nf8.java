package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nf8 extends bm8 {
    private static final nf8 zzh;
    private int zzb;
    private tf8 zzd;
    private qf8 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        nf8 nf8Var = new nf8();
        zzh = nf8Var;
        bm8.l(nf8.class, nf8Var);
    }

    public static nf8 w() {
        return zzh;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new nf8();
        }
        if (i2 == 4) {
            return new mf8(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final tf8 p() {
        tf8 tf8Var = this.zzd;
        return tf8Var == null ? tf8.v() : tf8Var;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final qf8 r() {
        qf8 qf8Var = this.zze;
        return qf8Var == null ? qf8.x() : qf8Var;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final boolean t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final String v() {
        return this.zzg;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
