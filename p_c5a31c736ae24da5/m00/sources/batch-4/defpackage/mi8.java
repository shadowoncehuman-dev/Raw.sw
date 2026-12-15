package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mi8 extends bm8 {
    private static final mi8 zzh;
    private int zzb;
    private im8 zzd = mn8.B;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        mi8 mi8Var = new mi8();
        zzh = mi8Var;
        bm8.l(mi8.class, mi8Var);
    }

    public static ji8 v() {
        return (ji8) zzh.g();
    }

    public static ji8 w(mi8 mi8Var) {
        xl8 xl8VarG = zzh.g();
        xl8VarG.e(mi8Var);
        return (ji8) xl8VarG;
    }

    public final void A() {
        this.zzd = mn8.B;
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void D() {
        im8 im8Var = this.zzd;
        if (((wk8) im8Var).x) {
            return;
        }
        int size = im8Var.size();
        this.zzd = im8Var.o0(size + size);
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", qi8.class, "zze", "zzf", "zzg", pf8.j});
        }
        if (i2 == 3) {
            return new mi8();
        }
        if (i2 == 4) {
            return new ji8(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final int p() {
        return this.zzd.size();
    }

    public final qi8 q(int i) {
        return (qi8) this.zzd.get(i);
    }

    public final boolean r() {
        return (this.zzb & 1) != 0;
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 2) != 0;
    }

    public final String u() {
        return this.zzf;
    }

    public final /* synthetic */ void x(int i, qi8 qi8Var) {
        D();
        this.zzd.set(i, qi8Var);
    }

    public final /* synthetic */ void y(qi8 qi8Var) {
        D();
        this.zzd.add(qi8Var);
    }

    public final /* synthetic */ void z(ArrayList arrayList) {
        D();
        uk8.c(arrayList, this.zzd);
    }
}
