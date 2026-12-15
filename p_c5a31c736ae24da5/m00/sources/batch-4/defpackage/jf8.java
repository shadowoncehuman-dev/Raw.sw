package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jf8 extends bm8 {
    private static final jf8 zzi;
    private int zzb;
    private int zzd;
    private im8 zze;
    private im8 zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        jf8 jf8Var = new jf8();
        zzi = jf8Var;
        bm8.l(jf8.class, jf8Var);
    }

    public jf8() {
        mn8 mn8Var = mn8.B;
        this.zze = mn8Var;
        this.zzf = mn8Var;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", sf8.class, "zzf", lf8.class, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new jf8();
        }
        if (i2 == 4) {
            return new if8(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final List q() {
        return this.zze;
    }

    public final int r() {
        return this.zze.size();
    }

    public final sf8 s(int i) {
        return (sf8) this.zze.get(i);
    }

    public final im8 t() {
        return this.zzf;
    }

    public final int u() {
        return this.zzf.size();
    }

    public final lf8 v(int i) {
        return (lf8) this.zzf.get(i);
    }

    public final void w(int i, sf8 sf8Var) {
        im8 im8Var = this.zze;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zze = im8Var.o0(size + size);
        }
        this.zze.set(i, sf8Var);
    }

    public final void x(int i, lf8 lf8Var) {
        im8 im8Var = this.zzf;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzf = im8Var.o0(size + size);
        }
        this.zzf.set(i, lf8Var);
    }
}
