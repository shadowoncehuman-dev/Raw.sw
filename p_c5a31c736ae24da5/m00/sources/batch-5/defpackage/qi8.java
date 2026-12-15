package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qi8 extends bm8 {
    private static final qi8 zzat;
    private int zzA;
    private String zzB;
    private String zzC;
    private boolean zzD;
    private im8 zzE;
    private String zzF;
    private int zzG;
    private int zzH;
    private int zzI;
    private String zzJ;
    private long zzK;
    private long zzL;
    private String zzM;
    private String zzN;
    private int zzO;
    private String zzP;
    private si8 zzQ;
    private gm8 zzR;
    private long zzS;
    private long zzT;
    private String zzU;
    private String zzV;
    private int zzW;
    private boolean zzX;
    private String zzY;
    private boolean zzZ;
    private hi8 zzaa;
    private String zzab;
    private im8 zzac;
    private String zzad;
    private long zzae;
    private boolean zzaf;
    private String zzag;
    private boolean zzah;
    private String zzai;
    private int zzaj;
    private String zzak;
    private mh8 zzal;
    private int zzam;
    private hh8 zzan;
    private String zzao;
    private zi8 zzap;
    private long zzaq;
    private String zzar;
    private uh8 zzas;
    private int zzb;
    private int zzd;
    private int zze;
    private im8 zzf;
    private im8 zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private String zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private int zzq;
    private String zzr;
    private String zzs;
    private String zzt;
    private long zzu;
    private long zzv;
    private String zzw;
    private boolean zzx;
    private String zzy;
    private long zzz;

    static {
        qi8 qi8Var = new qi8();
        zzat = qi8Var;
        bm8.l(qi8.class, qi8Var);
    }

    public qi8() {
        mn8 mn8Var = mn8.B;
        this.zzf = mn8Var;
        this.zzg = mn8Var;
        this.zzm = "";
        this.zzn = "";
        this.zzo = "";
        this.zzp = "";
        this.zzr = "";
        this.zzs = "";
        this.zzt = "";
        this.zzw = "";
        this.zzy = "";
        this.zzB = "";
        this.zzC = "";
        this.zzE = mn8Var;
        this.zzF = "";
        this.zzJ = "";
        this.zzM = "";
        this.zzN = "";
        this.zzP = "";
        this.zzR = cm8.B;
        this.zzU = "";
        this.zzV = "";
        this.zzY = "";
        this.zzab = "";
        this.zzac = mn8Var;
        this.zzad = "";
        this.zzag = "";
        this.zzai = "";
        this.zzak = "";
        this.zzao = "";
        this.zzar = "";
    }

    public static oi8 T() {
        return (oi8) zzat.g();
    }

    public static oi8 U(qi8 qi8Var) {
        xl8 xl8VarG = zzat.g();
        xl8VarG.e(qi8Var);
        return (oi8) xl8VarG;
    }

    public final boolean A() {
        return (this.zzb & 1048576) != 0;
    }

    public final String A0() {
        return this.zzag;
    }

    public final /* synthetic */ void A1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    public final int B() {
        return this.zzA;
    }

    public final boolean B0() {
        return (this.zzd & 262144) != 0;
    }

    public final /* synthetic */ void B1(String str) {
        this.zzb |= 262144;
        this.zzy = str;
    }

    public final String C() {
        return this.zzB;
    }

    public final boolean C0() {
        return this.zzah;
    }

    public final /* synthetic */ void C1() {
        this.zzb &= -262145;
        this.zzy = zzat.zzy;
    }

    public final String D() {
        return this.zzC;
    }

    public final boolean D0() {
        return (this.zzd & 524288) != 0;
    }

    public final /* synthetic */ void D1(long j) {
        this.zzb |= 524288;
        this.zzz = j;
    }

    public final boolean E() {
        return (this.zzb & 8388608) != 0;
    }

    public final String E0() {
        return this.zzai;
    }

    public final /* synthetic */ void E1(int i) {
        this.zzb |= 1048576;
        this.zzA = i;
    }

    public final boolean F() {
        return this.zzD;
    }

    public final int F0() {
        return this.zzaj;
    }

    public final /* synthetic */ void F1(String str) {
        this.zzb |= 2097152;
        this.zzB = str;
    }

    public final im8 G() {
        return this.zzE;
    }

    public final boolean G0() {
        return (this.zzd & 4194304) != 0;
    }

    public final /* synthetic */ void G1() {
        this.zzb &= -2097153;
        this.zzB = zzat.zzB;
    }

    public final String H() {
        return this.zzF;
    }

    public final mh8 H0() {
        mh8 mh8Var = this.zzal;
        return mh8Var == null ? mh8.w() : mh8Var;
    }

    public final /* synthetic */ void H1(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzC = str;
    }

    public final boolean I() {
        return (this.zzb & 33554432) != 0;
    }

    public final boolean I0() {
        return (this.zzd & 8388608) != 0;
    }

    public final /* synthetic */ void I1() {
        this.zzb |= 8388608;
        this.zzD = false;
    }

    public final int J() {
        return this.zzG;
    }

    public final int J0() {
        return this.zzam;
    }

    public final void J1(ArrayList arrayList) {
        im8 im8Var = this.zzE;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzE = im8Var.o0(size + size);
        }
        uk8.c(arrayList, this.zzE);
    }

    public final boolean K() {
        return (this.zzb & 536870912) != 0;
    }

    public final boolean K0() {
        return (this.zzd & 16777216) != 0;
    }

    public final void K1() {
        this.zzE = mn8.B;
    }

    public final long L() {
        return this.zzK;
    }

    public final hh8 L0() {
        hh8 hh8Var = this.zzan;
        return hh8Var == null ? hh8.O() : hh8Var;
    }

    public final /* synthetic */ void L1(String str) {
        this.zzb |= 16777216;
        this.zzF = str;
    }

    public final boolean M() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean M0() {
        return (this.zzd & 67108864) != 0;
    }

    public final /* synthetic */ void M1(int i) {
        this.zzb |= 33554432;
        this.zzG = i;
    }

    public final String N() {
        return this.zzM;
    }

    public final zi8 N0() {
        zi8 zi8Var = this.zzap;
        return zi8Var == null ? zi8.q() : zi8Var;
    }

    public final /* synthetic */ void N1() {
        this.zzb &= -268435457;
        this.zzJ = zzat.zzJ;
    }

    public final boolean O() {
        return (this.zzb & 1) != 0;
    }

    public final int O0() {
        return this.zze;
    }

    public final List O1() {
        return this.zzf;
    }

    public final boolean P() {
        return (this.zzd & 134217728) != 0;
    }

    public final /* synthetic */ void P0(long j) {
        this.zzb |= 536870912;
        this.zzK = j;
    }

    public final void P1() {
        im8 im8Var = this.zzf;
        if (((wk8) im8Var).x) {
            return;
        }
        int size = im8Var.size();
        this.zzf = im8Var.o0(size + size);
    }

    public final long Q() {
        return this.zzaq;
    }

    public final /* synthetic */ void Q0(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzM = str;
    }

    public final void Q1() {
        im8 im8Var = this.zzg;
        if (((wk8) im8Var).x) {
            return;
        }
        int size = im8Var.size();
        this.zzg = im8Var.o0(size + size);
    }

    public final boolean R() {
        return (this.zzd & 536870912) != 0;
    }

    public final /* synthetic */ void R0() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzM = zzat.zzM;
    }

    public final int R1() {
        return this.zzf.size();
    }

    public final uh8 S() {
        uh8 uh8Var = this.zzas;
        return uh8Var == null ? uh8.q() : uh8Var;
    }

    public final /* synthetic */ void S0(int i) {
        this.zzd |= 2;
        this.zzO = i;
    }

    public final zh8 S1(int i) {
        return (zh8) this.zzf.get(i);
    }

    public final void T0(ArrayList arrayList) {
        RandomAccess randomAccess = this.zzR;
        if (!((wk8) randomAccess).x) {
            cm8 cm8Var = (cm8) randomAccess;
            int i = cm8Var.z;
            this.zzR = cm8Var.b(i + i);
        }
        uk8.c(arrayList, this.zzR);
    }

    public final im8 T1() {
        return this.zzg;
    }

    public final /* synthetic */ void U0(long j) {
        this.zzd |= 16;
        this.zzS = j;
    }

    public final int U1() {
        return this.zzg.size();
    }

    public final /* synthetic */ void V() {
        this.zzb |= 1;
        this.zze = 1;
    }

    public final /* synthetic */ void V0(long j) {
        this.zzd |= 32;
        this.zzT = j;
    }

    public final bj8 V1(int i) {
        return (bj8) this.zzg.get(i);
    }

    public final /* synthetic */ void W(int i, zh8 zh8Var) {
        P1();
        this.zzf.set(i, zh8Var);
    }

    public final /* synthetic */ void W0(String str) {
        this.zzd |= 128;
        this.zzV = str;
    }

    public final boolean W1() {
        return (this.zzb & 2) != 0;
    }

    public final /* synthetic */ void X(zh8 zh8Var) {
        P1();
        this.zzf.add(zh8Var);
    }

    public final /* synthetic */ void X0(String str) {
        str.getClass();
        this.zzd |= 8192;
        this.zzab = str;
    }

    public final long X1() {
        return this.zzh;
    }

    public final /* synthetic */ void Y(Iterable iterable) {
        P1();
        uk8.c(iterable, this.zzf);
    }

    public final /* synthetic */ void Y0() {
        this.zzd &= -8193;
        this.zzab = zzat.zzab;
    }

    public final boolean Y1() {
        return (this.zzb & 4) != 0;
    }

    public final void Z() {
        this.zzf = mn8.B;
    }

    public final void Z0(Set set) {
        im8 im8Var = this.zzac;
        if (!((wk8) im8Var).x) {
            int size = im8Var.size();
            this.zzac = im8Var.o0(size + size);
        }
        uk8.c(set, this.zzac);
    }

    public final long Z1() {
        return this.zzi;
    }

    public final /* synthetic */ void a0(int i) {
        P1();
        this.zzf.remove(i);
    }

    public final /* synthetic */ void a1(String str) {
        str.getClass();
        this.zzd |= 16384;
        this.zzad = str;
    }

    public final boolean a2() {
        return (this.zzb & 8) != 0;
    }

    public final /* synthetic */ void b0(int i, bj8 bj8Var) {
        Q1();
        this.zzg.set(i, bj8Var);
    }

    public final /* synthetic */ void b1(long j) {
        this.zzd |= 32768;
        this.zzae = j;
    }

    public final long b2() {
        return this.zzj;
    }

    public final /* synthetic */ void c0(bj8 bj8Var) {
        Q1();
        this.zzg.add(bj8Var);
    }

    public final /* synthetic */ void c1(boolean z) {
        this.zzd |= 65536;
        this.zzaf = z;
    }

    public final boolean c2() {
        return (this.zzb & 16) != 0;
    }

    public final /* synthetic */ void d0(int i) {
        Q1();
        this.zzg.remove(i);
    }

    public final /* synthetic */ void d1(String str) {
        this.zzd |= 131072;
        this.zzag = str;
    }

    public final long d2() {
        return this.zzk;
    }

    public final /* synthetic */ void e0(long j) {
        this.zzb |= 2;
        this.zzh = j;
    }

    public final /* synthetic */ void e1(boolean z) {
        this.zzd |= 262144;
        this.zzah = z;
    }

    public final boolean e2() {
        return (this.zzb & 32) != 0;
    }

    public final /* synthetic */ void f0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    public final /* synthetic */ void f1(String str) {
        str.getClass();
        this.zzd |= 524288;
        this.zzai = str;
    }

    public final long f2() {
        return this.zzl;
    }

    public final /* synthetic */ void g0(long j) {
        this.zzb |= 4;
        this.zzi = j;
    }

    public final /* synthetic */ void g1(int i) {
        this.zzd |= 1048576;
        this.zzaj = i;
    }

    public final String g2() {
        return this.zzm;
    }

    public final /* synthetic */ void h0(long j) {
        this.zzb |= 8;
        this.zzj = j;
    }

    public final /* synthetic */ void h1(mh8 mh8Var) {
        this.zzal = mh8Var;
        this.zzd |= 4194304;
    }

    public final String h2() {
        return this.zzn;
    }

    public final /* synthetic */ void i0(long j) {
        this.zzb |= 16;
        this.zzk = j;
    }

    public final /* synthetic */ void i1(int i) {
        this.zzd |= 8388608;
        this.zzam = i;
    }

    public final String i2() {
        return this.zzo;
    }

    public final /* synthetic */ void j0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    public final /* synthetic */ void j1(hh8 hh8Var) {
        this.zzan = hh8Var;
        this.zzd |= 16777216;
    }

    public final String j2() {
        return this.zzp;
    }

    public final /* synthetic */ void k0(long j) {
        this.zzb |= 32;
        this.zzl = j;
    }

    public final /* synthetic */ void k1(zi8 zi8Var) {
        this.zzap = zi8Var;
        this.zzd |= 67108864;
    }

    public final boolean k2() {
        return (this.zzb & 1024) != 0;
    }

    public final /* synthetic */ void l0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    public final /* synthetic */ void l1(long j) {
        this.zzd |= 134217728;
        this.zzaq = j;
    }

    public final int l2() {
        return this.zzq;
    }

    public final /* synthetic */ void m0() {
        this.zzb |= 64;
        this.zzm = "android";
    }

    public final /* synthetic */ void m1() {
        this.zzd |= 268435456;
        this.zzar = "";
    }

    public final String m2() {
        return this.zzr;
    }

    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nn8(zzat, "\u0004C\u0000\u0002\u0001VC\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=", new Object[]{"zzb", "zzd", "zze", "zzf", zh8.class, "zzg", bj8.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", oh8.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", pf8.g, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i2 == 3) {
            return new qi8();
        }
        if (i2 == 4) {
            return new oi8(zzat);
        }
        if (i2 == 5) {
            return zzat;
        }
        throw null;
    }

    public final /* synthetic */ void n0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzn = str;
    }

    public final /* synthetic */ void n1(uh8 uh8Var) {
        this.zzas = uh8Var;
        this.zzd |= 536870912;
    }

    public final String o() {
        return this.zzs;
    }

    public final boolean o0() {
        return (this.zzd & 2) != 0;
    }

    public final /* synthetic */ void o1() {
        String str = Build.MODEL;
        str.getClass();
        this.zzb |= 256;
        this.zzo = str;
    }

    public final String p() {
        return this.zzt;
    }

    public final int p0() {
        return this.zzO;
    }

    public final /* synthetic */ void p1() {
        this.zzb &= -257;
        this.zzo = zzat.zzo;
    }

    public final boolean q() {
        return (this.zzb & 16384) != 0;
    }

    public final boolean q0() {
        return (this.zzd & 16) != 0;
    }

    public final /* synthetic */ void q1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzp = str;
    }

    public final long r() {
        return this.zzu;
    }

    public final long r0() {
        return this.zzS;
    }

    public final /* synthetic */ void r1(int i) {
        this.zzb |= 1024;
        this.zzq = i;
    }

    public final boolean s() {
        return (this.zzb & 32768) != 0;
    }

    public final boolean s0() {
        return (this.zzd & 128) != 0;
    }

    public final /* synthetic */ void s1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzr = str;
    }

    public final long t() {
        return this.zzv;
    }

    public final String t0() {
        return this.zzV;
    }

    public final /* synthetic */ void t1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzs = str;
    }

    public final String u() {
        return this.zzw;
    }

    public final boolean u0() {
        return (this.zzd & 8192) != 0;
    }

    public final /* synthetic */ void u1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzt = str;
    }

    public final boolean v() {
        return (this.zzb & 131072) != 0;
    }

    public final String v0() {
        return this.zzab;
    }

    public final /* synthetic */ void v1(long j) {
        this.zzb |= 16384;
        this.zzu = j;
    }

    public final boolean w() {
        return this.zzx;
    }

    public final boolean w0() {
        return (this.zzd & 32768) != 0;
    }

    public final /* synthetic */ void w1() {
        this.zzb |= 32768;
        this.zzv = 133005L;
    }

    public final String x() {
        return this.zzy;
    }

    public final long x0() {
        return this.zzae;
    }

    public final /* synthetic */ void x1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzw = str;
    }

    public final boolean y() {
        return (this.zzb & 524288) != 0;
    }

    public final boolean y0() {
        return this.zzaf;
    }

    public final /* synthetic */ void y1() {
        this.zzb &= -65537;
        this.zzw = zzat.zzw;
    }

    public final long z() {
        return this.zzz;
    }

    public final boolean z0() {
        return (this.zzd & 131072) != 0;
    }

    public final /* synthetic */ void z1(boolean z) {
        this.zzb |= 131072;
        this.zzx = z;
    }
}
