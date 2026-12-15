package defpackage;

import expo.modules.image.enums.ContentFit;
import expo.modules.image.records.DecodeFormat;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ns0 extends zy0 {
    public final r23 g;
    public final ContentFit h;
    public boolean i;
    public final ec6 j;

    public ns0(r23 r23Var, ContentFit contentFit, DecodeFormat decodeFormat) {
        r23Var.getClass();
        contentFit.getClass();
        decodeFormat.getClass();
        this.g = r23Var;
        this.h = contentFit;
        this.j = new ec6(decodeFormat);
    }

    public final int a(int i, int i2, int i3, int i4) {
        float fB = this.j.b(i, i2, i3, i4);
        if (i3 == Integer.MIN_VALUE || i4 == Integer.MIN_VALUE) {
            return fB < 1.0f ? 1 : 2;
        }
        return fB < Math.min(1.0f, c((float) i, (float) i2, (float) i3, (float) i4)) ? 1 : 2;
    }

    public final float b(int i, int i2, int i3, int i4) {
        if (!this.i) {
            r23 r23Var = this.g;
            r23Var.C = i;
            r23Var.B = i2;
            this.i = true;
        }
        float fB = this.j.b(i, i2, i3, i4);
        return (i3 == Integer.MIN_VALUE || i4 == Integer.MIN_VALUE) ? Math.min(1.0f, fB) : Math.min(Math.min(1.0f, c(i, i2, i3, i4)), fB);
    }

    public final float c(float f, float f2, float f3, float f4) {
        int i = ms0.a[this.h.ordinal()];
        if (i == 1) {
            return Math.min(f3 / f, f4 / f2);
        }
        if (i == 2) {
            return Float.max(f3 / f, f4 / f2);
        }
        if (i != 3) {
            return 1.0f;
        }
        if (f3 < f || f4 < f2) {
            return Math.min(f3 / f, f4 / f2);
        }
        return 1.0f;
    }
}
