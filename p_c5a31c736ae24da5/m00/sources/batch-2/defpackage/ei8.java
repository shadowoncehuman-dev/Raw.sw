package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ei8 extends bm8 {
    private static final ei8 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private im8 zzi = mn8.B;

    static {
        ei8 ei8Var = new ei8();
        zzj = ei8Var;
        bm8.l(ei8.class, ei8Var);
    }

    public static ci8 A() {
        return (ci8) zzj.g();
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void D() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    public final /* synthetic */ void E(long j) {
        this.zzb |= 4;
        this.zzf = j;
    }

    public final /* synthetic */ void F() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    public final /* synthetic */ void G(double d) {
        this.zzb |= 16;
        this.zzh = d;
    }

    public final /* synthetic */ void H() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    public final void I(ei8 ei8Var) {
        im8 im8Var = this.zzi;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzi = im8Var.o0(size + size);
        }
        this.zzi.add(ei8Var);
    }

    public final void J(ArrayList arrayList) {
        im8 im8Var = this.zzi;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzi = im8Var.o0(size + size);
        }
        uk8.c(arrayList, this.zzi);
    }

    public final void K() {
        this.zzi = mn8.B;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", ei8.class});
        }
        if (i2 == 3) {
            return new ei8();
        }
        if (i2 == 4) {
            return new ci8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final String p() {
        return this.zzd;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final String r() {
        return this.zze;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final long t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final float v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 16) != 0;
    }

    public final double x() {
        return this.zzh;
    }

    public final List y() {
        return this.zzi;
    }

    public final int z() {
        return this.zzi.size();
    }
}
