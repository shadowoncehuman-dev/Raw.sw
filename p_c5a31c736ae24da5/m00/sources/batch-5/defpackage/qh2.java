package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qh2 extends ac {
    public long e;
    public double[] f;
    public double g;
    public double h;
    public int i;
    public int j;
    public int k;

    public final void a(ReadableMap readableMap) {
        int size;
        readableMap.getClass();
        ReadableArray array = readableMap.getArray("frames");
        if (array != null && this.f.length != (size = array.size())) {
            double[] dArr = new double[size];
            for (int i = 0; i < size; i++) {
                dArr[i] = array.getDouble(i);
            }
            this.f = dArr;
        }
        this.g = (readableMap.hasKey("toValue") && readableMap.getType("toValue") == ReadableType.Number) ? readableMap.getDouble("toValue") : 0.0d;
        int i2 = (readableMap.hasKey("iterations") && readableMap.getType("iterations") == ReadableType.Number) ? readableMap.getInt("iterations") : 1;
        this.i = i2;
        this.j = 1;
        ((ac) this).a = i2 == 0;
        this.e = -1L;
    }

    public final void b(long j) {
        double d;
        mr7 mr7Var = ((ac) this).b;
        if (mr7Var == null) {
            p70.s("Animated value should not be null");
            return;
        }
        if (this.e < 0) {
            this.e = j;
            if (this.j == 1) {
                this.h = mr7Var.e;
            }
        }
        int iRound = (int) Math.round(((j - this.e) / 1000000) / 16.666666666666668d);
        if (iRound < 0) {
            long j2 = this.e;
            StringBuilder sbL = bv0.l(j, "Calculated frame index should never be lower than 0. Called with frameTimeNanos ", " and mStartFrameTimeNanos ");
            sbL.append(j2);
            String string = sbL.toString();
            if (this.k < 100) {
                g12.s("ReactNative", string);
                this.k++;
                return;
            }
            return;
        }
        if (((ac) this).a) {
            return;
        }
        double[] dArr = this.f;
        if (iRound >= dArr.length - 1) {
            int i = this.i;
            if (i == -1 || this.j < i) {
                double d2 = this.h;
                d = ((this.g - d2) * dArr[dArr.length - 1]) + d2;
                this.e = -1L;
                this.j++;
            } else {
                d = this.g;
                ((ac) this).a = true;
            }
        } else {
            double d3 = this.h;
            d = ((this.g - d3) * dArr[iRound]) + d3;
        }
        mr7Var.e = d;
    }
}
