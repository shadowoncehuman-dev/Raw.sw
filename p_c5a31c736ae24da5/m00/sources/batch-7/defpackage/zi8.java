package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zi8 extends bm8 {
    private static final zi8 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zi8 zi8Var = new zi8();
        zzg = zi8Var;
        bm8.l(zi8.class, zi8Var);
    }

    public static yi8 p() {
        return (yi8) zzg.g();
    }

    public static zi8 q() {
        return zzg;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", pf8.n, "zze", pf8.l, "zzf", pf8.m});
        }
        if (i2 == 3) {
            return new zi8();
        }
        if (i2 == 4) {
            return new yi8(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final int o() {
        int iB = d37.b(this.zze);
        if (iB == 0) {
            return 1;
        }
        return iB;
    }

    public final void r(int i) {
        this.zze = d37.c(i);
        this.zzb |= 2;
    }

    public final int s() {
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

    /* JADX WARN: Code duplicated, block: B:15:0x0017 */
    public final int t() {
        int i;
        int i2 = this.zzf;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i3 = 5;
                        if (i2 != 4) {
                            i = i2 != 5 ? 0 : 6;
                        } else {
                            i = i3;
                        }
                    }
                } else {
                    i = i3;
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

    public final /* synthetic */ void u(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void v(int i) {
        this.zzf = i - 1;
        this.zzb |= 4;
    }
}
