package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w40 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final y05 f;
    public final y05 g;
    public int h;
    public int i;

    public w40(y05 y05Var, y05 y05Var2, boolean z) {
        this.g = y05Var;
        this.f = y05Var2;
        this.e = z;
        y05Var2.N(12);
        this.a = y05Var2.E();
        y05Var.N(12);
        this.i = y05Var.E();
        ej2.e("first_chunk must be 1", y05Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        y05 y05Var = this.f;
        this.d = z ? y05Var.G() : y05Var.C();
        if (this.b == this.h) {
            y05 y05Var2 = this.g;
            this.c = y05Var2.E();
            y05Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? y05Var2.E() - 1 : -1;
        }
        return true;
    }
}
