package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q87 {
    public float A;
    public float B;
    public int C;
    public float a;
    public boolean b;
    public boolean c;
    public float d;
    public boolean e;
    public float f;
    public int g;
    public float h;
    public float i;
    public float j;
    public u97 k;
    public boolean l;
    public boolean m;
    public int n;
    public r87 o;
    public lm5 p;
    public mm5 q;
    public List r;
    public int s;
    public int t;
    public String u;
    public String v;
    public String w;
    public Integer x;
    public Integer y;
    public float z;

    public final float a() {
        boolean z = this.c;
        float f = this.j;
        float F = z ? ak4.F(f, Float.NaN) : ak4.E(f);
        int i = this.g;
        if (i > 0) {
            return F / i;
        }
        p70.q(pa3.g(i, "FontSize should be a positive value. Current value: "));
        return 0.0f;
    }

    public final void b(float f) {
        this.h = f;
        if (f != -1.0f) {
            f = (float) (this.c ? Math.ceil(ak4.F(f, this.d)) : Math.ceil(ak4.E(f)));
        }
        this.g = (int) f;
    }

    public final void c(float f) {
        this.i = f;
        float F = Float.NaN;
        if (f != -1.0f) {
            F = this.c ? ak4.F(f, Float.NaN) : ak4.E(f);
        }
        this.a = F;
    }
}
