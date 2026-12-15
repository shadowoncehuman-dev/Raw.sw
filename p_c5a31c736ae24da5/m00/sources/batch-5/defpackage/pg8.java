package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pg8 extends bm8 {
    private static final pg8 zzu;
    private int zzb;
    private long zzd;
    private String zze = "";
    private int zzf;
    private im8 zzg;
    private im8 zzh;
    private im8 zzi;
    private String zzj;
    private boolean zzk;
    private im8 zzl;
    private im8 zzm;
    private String zzn;
    private String zzo;
    private gg8 zzp;
    private tg8 zzq;
    private zg8 zzr;
    private vg8 zzs;
    private rg8 zzt;

    static {
        pg8 pg8Var = new pg8();
        zzu = pg8Var;
        bm8.l(pg8.class, pg8Var);
    }

    public pg8() {
        mn8 mn8Var = mn8.B;
        this.zzg = mn8Var;
        this.zzh = mn8Var;
        this.zzi = mn8Var;
        this.zzj = "";
        this.zzl = mn8Var;
        this.zzm = mn8Var;
        this.zzn = "";
        this.zzo = "";
    }

    public static ng8 E() {
        return (ng8) zzu.g();
    }

    public static pg8 F() {
        return zzu;
    }

    public final boolean A() {
        return (this.zzb & 128) != 0;
    }

    public final gg8 B() {
        gg8 gg8Var = this.zzp;
        return gg8Var == null ? gg8.u() : gg8Var;
    }

    public final boolean C() {
        return (this.zzb & 512) != 0;
    }

    public final zg8 D() {
        zg8 zg8Var = this.zzr;
        return zg8Var == null ? zg8.q() : zg8Var;
    }

    public final void G(int i, lg8 lg8Var) {
        im8 im8Var = this.zzh;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzh = im8Var.o0(size + size);
        }
        this.zzh.set(i, lg8Var);
    }

    public final void H() {
        this.zzi = mn8.B;
    }

    public final void I() {
        this.zzl = mn8.B;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", xg8.class, "zzh", lg8.class, "zzi", jf8.class, "zzj", "zzk", "zzl", ij8.class, "zzm", ig8.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i2 == 3) {
            return new pg8();
        }
        if (i2 == 4) {
            return new ng8(zzu);
        }
        if (i2 == 5) {
            return zzu;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final long p() {
        return this.zzd;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final String r() {
        return this.zze;
    }

    public final im8 s() {
        return this.zzg;
    }

    public final int t() {
        return this.zzh.size();
    }

    public final lg8 u(int i) {
        return (lg8) this.zzh.get(i);
    }

    public final im8 v() {
        return this.zzi;
    }

    public final im8 w() {
        return this.zzl;
    }

    public final int x() {
        return this.zzl.size();
    }

    public final List y() {
        return this.zzm;
    }

    public final String z() {
        return this.zzn;
    }
}
