package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jd4 {
    public final fd4[] a;
    public final long b;

    public jd4(List list) {
        this((fd4[]) list.toArray(new fd4[0]));
    }

    public final jd4 a(fd4... fd4VarArr) {
        if (fd4VarArr.length == 0) {
            return this;
        }
        String str = sq7.a;
        fd4[] fd4VarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(fd4VarArr2, fd4VarArr2.length + fd4VarArr.length);
        System.arraycopy(fd4VarArr, 0, objArrCopyOf, fd4VarArr2.length, fd4VarArr.length);
        return new jd4(this.b, (fd4[]) objArrCopyOf);
    }

    public final jd4 b(jd4 jd4Var) {
        return jd4Var == null ? this : a(jd4Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jd4.class == obj.getClass()) {
            jd4 jd4Var = (jd4) obj;
            if (Arrays.equals(this.a, jd4Var.a) && this.b == jd4Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return g07.r(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    public jd4(long j, fd4... fd4VarArr) {
        this.b = j;
        this.a = fd4VarArr;
    }

    public jd4(fd4... fd4VarArr) {
        this(-9223372036854775807L, fd4VarArr);
    }
}
