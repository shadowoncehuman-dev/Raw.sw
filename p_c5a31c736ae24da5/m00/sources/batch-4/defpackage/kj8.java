package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kj8 extends bm8 {
    private static final kj8 zzj;
    private int zzb;
    private int zzd;
    private im8 zze = mn8.B;
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private double zzi;

    static {
        kj8 kj8Var = new kj8();
        zzj = kj8Var;
        bm8.l(kj8.class, kj8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", pf8.o, "zze", kj8.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new kj8();
        }
        if (i2 == 4) {
            return new of8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List o() {
        return this.zze;
    }

    public final String p() {
        return this.zzf;
    }

    public final boolean q() {
        return (this.zzb & 4) != 0;
    }

    public final String r() {
        return this.zzg;
    }

    public final boolean s() {
        return (this.zzb & 8) != 0;
    }

    public final boolean t() {
        return this.zzh;
    }

    public final boolean u() {
        return (this.zzb & 16) != 0;
    }

    public final double v() {
        return this.zzi;
    }

    public final int w() {
        int i;
        int i2 = this.zzd;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
