package defpackage;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qo3 extends Number {
    public final String x;

    public qo3(String str) {
        this.x = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.x);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo3)) {
            return false;
        }
        Object obj2 = ((qo3) obj).x;
        String str = this.x;
        return str == obj2 || str.equals(obj2);
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.x);
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.x;
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            try {
                return (int) Long.parseLong(str);
            } catch (NumberFormatException unused2) {
                return new BigDecimal(str).intValue();
            }
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.x;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.x;
    }
}
