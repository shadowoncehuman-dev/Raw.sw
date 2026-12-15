package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k96 implements Cloneable {
    public t96 A;
    public Float B;
    public w86 C;
    public Float D;
    public w86[] E;
    public w86 F;
    public Float G;
    public n86 H;
    public ArrayList I;
    public w86 J;
    public Integer K;
    public Boolean L;
    public fk6 M;
    public String N;
    public String O;
    public String P;
    public Boolean Q;
    public Boolean R;
    public t96 S;
    public Float T;
    public String U;
    public String V;
    public t96 W;
    public Float X;
    public t96 Y;
    public Float Z;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public long x = 0L;
    public t96 y;
    public Float z;

    public static k96 a() {
        k96 k96Var = new k96();
        k96Var.x = -1L;
        n86 n86Var = n86.y;
        k96Var.y = n86Var;
        k96Var.a0 = 1;
        Float fValueOf = Float.valueOf(1.0f);
        k96Var.z = fValueOf;
        k96Var.A = null;
        k96Var.B = fValueOf;
        k96Var.C = new w86(1.0f);
        k96Var.b0 = 1;
        k96Var.c0 = 1;
        k96Var.D = Float.valueOf(4.0f);
        k96Var.E = null;
        k96Var.F = new w86(0.0f);
        k96Var.G = fValueOf;
        k96Var.H = n86Var;
        k96Var.I = null;
        k96Var.J = new w86(12.0f, 7);
        k96Var.K = 400;
        k96Var.d0 = 1;
        k96Var.e0 = 1;
        k96Var.f0 = 1;
        k96Var.g0 = 1;
        Boolean bool = Boolean.TRUE;
        k96Var.L = bool;
        k96Var.M = null;
        k96Var.N = null;
        k96Var.O = null;
        k96Var.P = null;
        k96Var.Q = bool;
        k96Var.R = bool;
        k96Var.S = n86Var;
        k96Var.T = fValueOf;
        k96Var.U = null;
        k96Var.h0 = 1;
        k96Var.V = null;
        k96Var.W = null;
        k96Var.X = fValueOf;
        k96Var.Y = null;
        k96Var.Z = fValueOf;
        k96Var.i0 = 1;
        k96Var.j0 = 1;
        return k96Var;
    }

    public final Object clone() {
        k96 k96Var = (k96) super.clone();
        w86[] w86VarArr = this.E;
        if (w86VarArr != null) {
            k96Var.E = (w86[]) w86VarArr.clone();
        }
        return k96Var;
    }
}
