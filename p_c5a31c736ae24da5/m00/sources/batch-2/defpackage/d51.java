package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d51 extends ac {
    public double e;
    public double f;
    public long g;
    public double h;
    public double i;
    public int j;
    public int k;

    public final void a(ReadableMap readableMap) {
        readableMap.getClass();
        this.e = readableMap.getDouble("velocity");
        this.f = readableMap.getDouble("deceleration");
        this.g = -1L;
        this.h = 0.0d;
        this.i = 0.0d;
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.j = i;
        this.k = 1;
        ((ac) this).a = i == 0;
    }

    public final void b(long j) {
        mr7 mr7Var = ((ac) this).b;
        if (mr7Var == null) {
            p70.s("Animated value should not be null");
            return;
        }
        long j2 = j / 1000000;
        if (this.g == -1) {
            this.g = j2 - 16;
            double d = this.h;
            if (d == this.i) {
                this.h = mr7Var.e;
            } else {
                mr7Var.e = d;
            }
            this.i = mr7Var.e;
        }
        double d2 = this.h;
        double d3 = this.e;
        double d4 = this.f;
        double dExp = ((1.0d - Math.exp((-(1.0d - d4)) * (j2 - this.g))) * (d3 / (1.0d - d4))) + d2;
        if (Math.abs(this.i - dExp) < 0.1d) {
            int i = this.j;
            if (i != -1 && this.k >= i) {
                ((ac) this).a = true;
                return;
            } else {
                this.g = -1L;
                this.k++;
            }
        }
        this.i = dExp;
        mr7Var.e = dExp;
    }
}
