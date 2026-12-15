package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zh8 extends bm8 {
    private static final zh8 zzj;
    private int zzb;
    private im8 zzd = mn8.B;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        zh8 zh8Var = new zh8();
        zzj = zh8Var;
        bm8.l(zh8.class, zh8Var);
    }

    public static yh8 y() {
        return (yh8) zzj.g();
    }

    public final /* synthetic */ void A(ei8 ei8Var) {
        ei8Var.getClass();
        I();
        this.zzd.add(ei8Var);
    }

    public final /* synthetic */ void B(Iterable iterable) {
        I();
        uk8.c(iterable, this.zzd);
    }

    public final void C() {
        this.zzd = mn8.B;
    }

    public final /* synthetic */ void D(int i) {
        I();
        this.zzd.remove(i);
    }

    public final /* synthetic */ void E(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void F(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void H(long j) {
        this.zzb |= 16;
        this.zzi = j;
    }

    public final void I() {
        im8 im8Var = this.zzd;
        if (((wk8) im8Var).x) {
            return;
        }
        int size = im8Var.size();
        this.zzd = im8Var.o0(size + size);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", ei8.class, "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zh8();
        }
        if (i2 == 4) {
            return new yh8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final int p() {
        return this.zzd.size();
    }

    public final ei8 q(int i) {
        return (ei8) this.zzd.get(i);
    }

    public final String r() {
        return this.zze;
    }

    public final boolean s() {
        return (this.zzb & 2) != 0;
    }

    public final long t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 4) != 0;
    }

    public final long v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 8) != 0;
    }

    public final int x() {
        return this.zzh;
    }

    public final /* synthetic */ void z(int i, ei8 ei8Var) {
        I();
        this.zzd.set(i, ei8Var);
    }
}
