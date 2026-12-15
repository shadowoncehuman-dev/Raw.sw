package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xi8 extends bm8 {
    private static final xi8 zzf;
    private int zzb;
    private int zzd;
    private hm8 zze = tm8.B;

    static {
        xi8 xi8Var = new xi8();
        zzf = xi8Var;
        bm8.l(xi8.class, xi8Var);
    }

    public static wi8 t() {
        return (wi8) zzf.g();
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new xi8();
        }
        if (i2 == 4) {
            return new wi8(zzf);
        }
        if (i2 == 5) {
            return zzf;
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
        return ((tm8) this.zze).size();
    }

    public final long s(int i) {
        return ((tm8) this.zze).b(i);
    }

    public final /* synthetic */ void u(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final void v(List list) {
        RandomAccess randomAccess = this.zze;
        if (!((wk8) randomAccess).x) {
            tm8 tm8Var = (tm8) randomAccess;
            int i = tm8Var.z;
            this.zze = tm8Var.c(i + i);
        }
        uk8.c(list, this.zze);
    }
}
