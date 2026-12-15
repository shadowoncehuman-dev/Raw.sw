package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gg8 extends bm8 {
    private static final gg8 zzi;
    private int zzb;
    private im8 zzd;
    private im8 zze;
    private im8 zzf;
    private boolean zzg;
    private im8 zzh;

    static {
        gg8 gg8Var = new gg8();
        zzi = gg8Var;
        bm8.l(gg8.class, gg8Var);
    }

    public gg8() {
        mn8 mn8Var = mn8.B;
        this.zzd = mn8Var;
        this.zze = mn8Var;
        this.zzf = mn8Var;
        this.zzh = mn8Var;
    }

    public static gg8 u() {
        return zzi;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", uf8.class, "zze", vf8.class, "zzf", dg8.class, "zzg", "zzh", uf8.class});
        }
        if (i2 == 3) {
            return new gg8();
        }
        if (i2 == 4) {
            return new of8(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final List p() {
        return this.zze;
    }

    public final List q() {
        return this.zzf;
    }

    public final boolean r() {
        return (this.zzb & 1) != 0;
    }

    public final boolean s() {
        return this.zzg;
    }

    public final im8 t() {
        return this.zzh;
    }
}
