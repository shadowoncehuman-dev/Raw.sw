package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jl1 extends kl1 {
    public final /* synthetic */ int g;

    public /* synthetic */ jl1(int i) {
        this.g = i;
    }

    public final int a(int i, int i2, int i3, int i4) {
        switch (this.g) {
            case 0:
                if (b(i, i2, i3, i4) == 1.0f) {
                    return 2;
                }
                return kl1.a.a(i, i2, i3, i4);
            case 1:
                return 2;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return kl1.f ? 2 : 1;
            default:
                return 2;
        }
    }

    public final float b(int i, int i2, int i3, int i4) {
        switch (this.g) {
            case 0:
                return Math.min(1.0f, kl1.a.b(i, i2, i3, i4));
            case 1:
                return Math.max(i3 / i, i4 / i2);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (kl1.f) {
                    return Math.min(i3 / i, i4 / i2);
                }
                int iMax = Math.max(i2 / i4, i / i3);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
