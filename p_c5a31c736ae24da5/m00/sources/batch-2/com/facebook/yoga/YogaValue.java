package com.facebook.yoga;

import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class YogaValue {
    public static final YogaValue c = new YogaValue(Float.NaN, p78.y);
    public static final YogaValue d = new YogaValue(Float.NaN, p78.B);
    public final float a;
    public final p78 b;

    public YogaValue(float f, p78 p78Var) {
        this.a = f;
        this.b = p78Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof YogaValue)) {
            return false;
        }
        YogaValue yogaValue = (YogaValue) obj;
        p78 p78Var = yogaValue.b;
        p78 p78Var2 = this.b;
        if (p78Var2 == p78Var) {
            return p78Var2 == p78.y || p78Var2 == p78.B || Float.compare(this.a, yogaValue.a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.a) + this.b.x;
    }

    public final String toString() {
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return "undefined";
        }
        float f = this.a;
        if (iOrdinal == 1) {
            return String.valueOf(f);
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return "auto";
            }
            a2.f();
            return null;
        }
        return f + "%";
    }
}
