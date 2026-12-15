package defpackage;

import expo.modules.image.records.DecodeFormat;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ec6 extends zy0 {
    public final DecodeFormat g;
    public final z47 h;

    public ec6(DecodeFormat decodeFormat) {
        decodeFormat.getClass();
        this.g = decodeFormat;
        this.h = new z47(new vm5(2));
    }

    @Override // defpackage.kl1
    public final int a(int i, int i2, int i3, int i4) {
        return 1;
    }

    @Override // defpackage.kl1
    public final float b(int i, int i2, int i3, int i4) {
        z47 z47Var = this.h;
        if (((Number) z47Var.getValue()).intValue() <= 0) {
            return 1.0f;
        }
        DecodeFormat decodeFormat = this.g;
        if (((long) i) * ((long) i2) * ((long) decodeFormat.toBytes()) <= ((Number) z47Var.getValue()).intValue()) {
            return 1.0f;
        }
        return (float) (((double) ((int) Math.floor(Math.sqrt(((double) (((Number) z47Var.getValue()).intValue() / decodeFormat.toBytes())) / (((double) Math.min(i, i2)) / ((double) Math.max(i, i2))))))) / ((double) Math.max(i, i2)));
    }

    @Override // defpackage.zy0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ec6) {
            return this.g == ((ec6) obj).g;
        }
        return false;
    }

    @Override // defpackage.zy0
    public final int hashCode() {
        return this.g.hashCode() + 772320755;
    }
}
