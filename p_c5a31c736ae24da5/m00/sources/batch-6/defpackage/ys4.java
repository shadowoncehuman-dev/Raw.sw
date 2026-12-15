package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class ys4 {
    public static final xs4 Companion = new xs4();
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final String d;

    public /* synthetic */ ys4(int i, Integer num, Integer num2, Integer num3, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final int a() {
        Integer num = this.a;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = this.b;
        int iIntValue2 = iIntValue + (num2 != null ? num2.intValue() : 0);
        Integer num3 = this.c;
        return iIntValue2 + (num3 != null ? num3.intValue() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys4)) {
            return false;
        }
        ys4 ys4Var = (ys4) obj;
        return t73.d(this.a, ys4Var.a) && t73.d(this.b, ys4Var.b) && t73.d(this.c, ys4Var.c) && t73.d(this.d, ys4Var.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "OTPartialSuccess(rejectedDataPoints=" + this.a + ", rejectedLogRecords=" + this.b + ", rejectedSpans=" + this.c + ", errorMessage=" + this.d + ")";
    }
}
