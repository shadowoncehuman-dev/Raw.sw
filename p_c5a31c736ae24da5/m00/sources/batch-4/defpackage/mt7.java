package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mt7 {
    public final long[] a;
    public final int[] b;
    public final long[] c;

    public mt7(long[] jArr, int[] iArr, long[] jArr2) {
        this.a = jArr;
        this.b = iArr;
        this.c = jArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!mt7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        mt7 mt7Var = (mt7) obj;
        return Arrays.equals(this.a, mt7Var.a) && Arrays.equals(this.b, mt7Var.b) && Arrays.equals(this.c, mt7Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.a);
        String string2 = Arrays.toString(this.b);
        return bv0.j(dr0.o("VibrationType(timings=", string, ", amplitudes=", string2, ", oldSDKPattern="), Arrays.toString(this.c), ")");
    }
}
