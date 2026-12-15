package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uf8 extends bm8 {
    private static final uf8 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        uf8 uf8Var = new uf8();
        zzg = uf8Var;
        bm8.l(uf8.class, uf8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", pf8.e, "zze", pf8.d, "zzf", pf8.f});
        }
        if (i2 == 3) {
            return new uf8();
        }
        if (i2 == 4) {
            return new of8(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final int o() {
        int iP = t78.P(this.zzd);
        if (iP == 0) {
            return 1;
        }
        return iP;
    }

    public final int p() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final int q() {
        int i;
        int i2 = this.zzf;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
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
