package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lf8 extends bm8 {
    private static final lf8 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private im8 zzf = mn8.B;
    private boolean zzg;
    private qf8 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        lf8 lf8Var = new lf8();
        zzl = lf8Var;
        bm8.l(lf8.class, lf8Var);
    }

    public static kf8 A() {
        return (kf8) zzl.g();
    }

    public final /* synthetic */ void B(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void C(int i, nf8 nf8Var) {
        im8 im8Var = this.zzf;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzf = im8Var.o0(size + size);
        }
        this.zzf.set(i, nf8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", nf8.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new lf8();
        }
        if (i2 == 4) {
            return new kf8(zzl);
        }
        if (i2 == 5) {
            return zzl;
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

    public final List r() {
        return this.zzf;
    }

    public final int s() {
        return this.zzf.size();
    }

    public final nf8 t(int i) {
        return (nf8) this.zzf.get(i);
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final qf8 v() {
        qf8 qf8Var = this.zzh;
        return qf8Var == null ? qf8.x() : qf8Var;
    }

    public final boolean w() {
        return this.zzi;
    }

    public final boolean x() {
        return this.zzj;
    }

    public final boolean y() {
        return (this.zzb & 64) != 0;
    }

    public final boolean z() {
        return this.zzk;
    }
}
