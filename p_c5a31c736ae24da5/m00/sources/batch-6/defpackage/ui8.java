package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ui8 extends bm8 {
    private static final ui8 zzg;
    private hm8 zzb;
    private hm8 zzd;
    private im8 zze;
    private im8 zzf;

    static {
        ui8 ui8Var = new ui8();
        zzg = ui8Var;
        bm8.l(ui8.class, ui8Var);
    }

    public ui8() {
        tm8 tm8Var = tm8.B;
        this.zzb = tm8Var;
        this.zzd = tm8Var;
        mn8 mn8Var = mn8.B;
        this.zze = mn8Var;
        this.zzf = mn8Var;
    }

    public static ti8 w() {
        return (ti8) zzg.g();
    }

    public static ui8 x() {
        return zzg;
    }

    public final void A(List list) {
        RandomAccess randomAccess = this.zzd;
        if (!((wk8) randomAccess).x) {
            tm8 tm8Var = (tm8) randomAccess;
            int i = tm8Var.z;
            this.zzd = tm8Var.c(i + i);
        }
        uk8.c(list, this.zzd);
    }

    public final void B() {
        this.zzd = tm8.B;
    }

    public final void C(ArrayList arrayList) {
        im8 im8Var = this.zze;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zze = im8Var.o0(size + size);
        }
        uk8.c(arrayList, this.zze);
    }

    public final void D() {
        this.zze = mn8.B;
    }

    public final void E(Iterable iterable) {
        im8 im8Var = this.zzf;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzf = im8Var.o0(size + size);
        }
        uk8.c(iterable, this.zzf);
    }

    public final void F() {
        this.zzf = mn8.B;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", xh8.class, "zzf", xi8.class});
        }
        if (i2 == 3) {
            return new ui8();
        }
        if (i2 == 4) {
            return new ti8(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final List o() {
        return this.zzb;
    }

    public final int p() {
        return ((tm8) this.zzb).size();
    }

    public final List q() {
        return this.zzd;
    }

    public final int r() {
        return ((tm8) this.zzd).size();
    }

    public final im8 s() {
        return this.zze;
    }

    public final int t() {
        return this.zze.size();
    }

    public final List u() {
        return this.zzf;
    }

    public final int v() {
        return this.zzf.size();
    }

    public final void y(Iterable iterable) {
        RandomAccess randomAccess = this.zzb;
        if (!((wk8) randomAccess).x) {
            tm8 tm8Var = (tm8) randomAccess;
            int i = tm8Var.z;
            this.zzb = tm8Var.c(i + i);
        }
        uk8.c(iterable, this.zzb);
    }

    public final void z() {
        this.zzb = tm8.B;
    }
}
