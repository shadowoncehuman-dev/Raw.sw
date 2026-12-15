package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tf8 extends bm8 {
    private static final tf8 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private im8 zzg = mn8.B;

    static {
        tf8 tf8Var = new tf8();
        zzh = tf8Var;
        bm8.l(tf8.class, tf8Var);
    }

    public static tf8 v() {
        return zzh;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", pf8.c, "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tf8();
        }
        if (i2 == 4) {
            return new of8(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final boolean p() {
        return (this.zzb & 2) != 0;
    }

    public final String q() {
        return this.zze;
    }

    public final boolean r() {
        return (this.zzb & 4) != 0;
    }

    public final boolean s() {
        return this.zzf;
    }

    public final im8 t() {
        return this.zzg;
    }

    public final int u() {
        return this.zzg.size();
    }

    public final int w() {
        int i;
        switch (this.zzd) {
            case 0:
                i = 1;
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
