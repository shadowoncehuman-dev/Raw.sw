package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oh8 extends bm8 {
    private static final oh8 zzh;
    private int zzb;
    private int zzd;
    private ui8 zze;
    private ui8 zzf;
    private boolean zzg;

    static {
        oh8 oh8Var = new oh8();
        zzh = oh8Var;
        bm8.l(oh8.class, oh8Var);
    }

    public static nh8 v() {
        return (nh8) zzh.g();
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new oh8();
        }
        if (i2 == 4) {
            return new nh8(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final ui8 q() {
        ui8 ui8Var = this.zze;
        return ui8Var == null ? ui8.x() : ui8Var;
    }

    public final boolean r() {
        return (this.zzb & 4) != 0;
    }

    public final ui8 s() {
        ui8 ui8Var = this.zzf;
        return ui8Var == null ? ui8.x() : ui8Var;
    }

    public final boolean t() {
        return (this.zzb & 8) != 0;
    }

    public final boolean u() {
        return this.zzg;
    }

    public final /* synthetic */ void w(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void x(ui8 ui8Var) {
        this.zze = ui8Var;
        this.zzb |= 2;
    }

    public final /* synthetic */ void y(ui8 ui8Var) {
        this.zzf = ui8Var;
        this.zzb |= 4;
    }

    public final /* synthetic */ void z(boolean z) {
        this.zzb |= 8;
        this.zzg = z;
    }
}
