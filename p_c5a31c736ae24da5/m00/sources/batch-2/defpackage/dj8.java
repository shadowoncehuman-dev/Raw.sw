package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dj8 extends bm8 {
    private static final dj8 zzd;
    private im8 zzb = mn8.B;

    static {
        dj8 dj8Var = new dj8();
        zzd = dj8Var;
        bm8.l(dj8.class, dj8Var);
    }

    public static dj8 q() {
        return zzd;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", ej8.class});
        }
        if (i2 == 3) {
            return new dj8();
        }
        if (i2 == 4) {
            return new of8(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        throw null;
    }

    public final List o() {
        return this.zzb;
    }

    public final int p() {
        return this.zzb.size();
    }
}
