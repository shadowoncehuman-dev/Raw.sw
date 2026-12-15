package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ij8 extends bm8 {
    private static final ij8 zzf;
    private int zzb;
    private im8 zzd = mn8.B;
    private dj8 zze;

    static {
        ij8 ij8Var = new ij8();
        zzf = ij8Var;
        bm8.l(ij8.class, ij8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", kj8.class, "zze"});
        }
        if (i2 == 3) {
            return new ij8();
        }
        if (i2 == 4) {
            return new of8(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final dj8 p() {
        dj8 dj8Var = this.zze;
        return dj8Var == null ? dj8.q() : dj8Var;
    }
}
