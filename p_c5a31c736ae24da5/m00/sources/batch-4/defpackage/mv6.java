package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mv6 extends ac {
    public long e;
    public boolean f;
    public double g;
    public double h;
    public double i;
    public double j;
    public boolean k;
    public final lv6 l;
    public double m;
    public double n;
    public double o;
    public double p;
    public double q;
    public int r;
    public int s;
    public double t;

    public mv6(ReadableMap readableMap) {
        readableMap.getClass();
        lv6 lv6Var = new lv6();
        lv6Var.a = 0.0d;
        lv6Var.b = 0.0d;
        this.l = lv6Var;
        lv6Var.b = readableMap.getDouble("initialVelocity");
        a(readableMap);
    }

    public final void a(ReadableMap readableMap) {
        readableMap.getClass();
        this.g = readableMap.getDouble("stiffness");
        this.h = readableMap.getDouble("damping");
        this.i = readableMap.getDouble("mass");
        this.j = this.l.b;
        this.n = readableMap.getDouble("toValue");
        this.o = readableMap.getDouble("restSpeedThreshold");
        this.p = readableMap.getDouble("restDisplacementThreshold");
        this.k = readableMap.getBoolean("overshootClamping");
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.r = i;
        ((ac) this).a = i == 0;
        this.s = 0;
        this.q = 0.0d;
        this.f = false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0122 */
    /* JADX WARN: Code duplicated, block: B:37:0x0128 */
    /* JADX WARN: Code duplicated, block: B:39:0x0131 */
    public final void b(long j) {
        double dCos;
        double dCos2;
        mr7 mr7Var = ((ac) this).b;
        if (mr7Var == null) {
            p70.s("Animated value should not be null");
            return;
        }
        long j2 = j / 1000000;
        boolean z = this.f;
        lv6 lv6Var = this.l;
        if (!z) {
            if (this.s == 0) {
                this.t = mr7Var.e;
                this.s = 1;
            }
            double d = mr7Var.e;
            lv6Var.a = d;
            this.m = d;
            this.e = j2;
            this.q = 0.0d;
            this.f = true;
        }
        double d2 = (j2 - this.e) / 1000.0d;
        if (!c()) {
            if (d2 > 0.064d) {
                d2 = 0.064d;
            }
            this.q += d2;
            double d3 = this.h;
            double d4 = this.i;
            double d5 = this.g;
            double d6 = -this.j;
            double dSqrt = d3 / (Math.sqrt(d5 * d4) * 2.0d);
            double dSqrt2 = Math.sqrt(d5 / d4);
            double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
            double d7 = this.n - this.m;
            double d8 = this.q;
            if (dSqrt < 1.0d) {
                double dExp = Math.exp((-dSqrt) * dSqrt2 * d8);
                double d9 = dSqrt2 * dSqrt;
                double d10 = (d9 * d7) + d6;
                double d11 = d8 * dSqrt3;
                dCos2 = this.n - (((Math.cos(d11) * d7) + (Math.sin(d11) * (d10 / dSqrt3))) * dExp);
                dCos = (((Math.cos(d11) * d7) + ((Math.sin(d11) * d10) / dSqrt3)) * (d9 * dExp)) - (((Math.cos(d11) * d10) - (Math.sin(d11) * (dSqrt3 * d7))) * dExp);
            } else {
                double dExp2 = Math.exp((-dSqrt2) * d8);
                dCos = ((dSqrt2 * dSqrt2 * d7 * d8) + (((d8 * dSqrt2) - 1.0d) * d6)) * dExp2;
                dCos2 = this.n - (((((dSqrt2 * d7) + d6) * d8) + d7) * dExp2);
            }
            double d12 = dCos;
            lv6Var.a = dCos2;
            lv6Var.b = d12;
            if (c()) {
                if (this.g > 0.0d) {
                    double d13 = this.n;
                    this.m = d13;
                    lv6Var.a = d13;
                } else {
                    double d14 = lv6Var.a;
                    this.n = d14;
                    this.m = d14;
                }
                lv6Var.b = 0.0d;
            } else if (this.k && this.g > 0.0d) {
                double d15 = this.m;
                double d16 = this.n;
                if ((d15 < d16 && lv6Var.a > d16) || (d15 > d16 && lv6Var.a < d16)) {
                    if (this.g > 0.0d) {
                        double d17 = this.n;
                        this.m = d17;
                        lv6Var.a = d17;
                    } else {
                        double d18 = lv6Var.a;
                        this.n = d18;
                        this.m = d18;
                    }
                    lv6Var.b = 0.0d;
                }
            }
        }
        this.e = j2;
        mr7Var.e = lv6Var.a;
        if (c()) {
            int i = this.r;
            if (i != -1 && this.s >= i) {
                ((ac) this).a = true;
                return;
            }
            this.f = false;
            mr7Var.e = this.t;
            this.s++;
        }
    }

    public final boolean c() {
        lv6 lv6Var = this.l;
        if (Math.abs(lv6Var.b) <= this.o) {
            return Math.abs(this.n - lv6Var.a) <= this.p || this.g == 0.0d;
        }
        return false;
    }
}
