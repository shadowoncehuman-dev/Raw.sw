package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ej8 extends bm8 {
    private static final ej8 zzf;
    private int zzb;
    private String zzd = "";
    private im8 zze = mn8.B;

    static {
        ej8 ej8Var = new ej8();
        zzf = ej8Var;
        bm8.l(ej8.class, ej8Var);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", kj8.class});
        }
        if (i2 == 3) {
            return new ej8();
        }
        if (i2 == 4) {
            return new of8(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String o() {
        return this.zzd;
    }

    public final List p() {
        return this.zze;
    }
}
