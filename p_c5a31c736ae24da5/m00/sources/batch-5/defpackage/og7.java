package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class og7 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public y87 r;
    public String t;
    public String u;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(og7 og7Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (og7Var != null) {
            if (!this.c && og7Var.c) {
                this.b = og7Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = og7Var.h;
            }
            if (this.i == -1) {
                this.i = og7Var.i;
            }
            if (this.a == null && (str = og7Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = og7Var.f;
            }
            if (this.g == -1) {
                this.g = og7Var.g;
            }
            if (this.n == -1) {
                this.n = og7Var.n;
            }
            if (this.o == null && (alignment2 = og7Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = og7Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = og7Var.q;
            }
            if (this.j == -1) {
                this.j = og7Var.j;
                this.k = og7Var.k;
            }
            if (this.r == null) {
                this.r = og7Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = og7Var.s;
            }
            if (this.t == null) {
                this.t = og7Var.t;
            }
            if (this.u == null) {
                this.u = og7Var.u;
            }
            if (!this.e && og7Var.e) {
                this.d = og7Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = og7Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
