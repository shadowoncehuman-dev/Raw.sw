package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vf8 extends bm8 {
    private static final vf8 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        vf8 vf8Var = new vf8();
        zzf = vf8Var;
        bm8.l(vf8.class, vf8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            pf8 pf8Var = pf8.e;
            return new nn8(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", pf8Var, "zze", pf8Var});
        }
        if (i2 == 3) {
            return new vf8();
        }
        if (i2 == 4) {
            return new of8(zzf);
        }
        if (i2 == 5) {
            return zzf;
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
        int iP = t78.P(this.zze);
        if (iP == 0) {
            return 1;
        }
        return iP;
    }
}
