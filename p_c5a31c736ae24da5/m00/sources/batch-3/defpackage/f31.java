package defpackage;

import android.net.Uri;
import io.sentry.a2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f31 {
    public final Uri a;
    public final long b;
    public final int c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final String h;
    public final int i;

    static {
        z54.a("media3.datasource");
    }

    public f31(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2) {
        t78.g(j + j2 >= 0);
        t78.g(j2 >= 0);
        t78.g(j3 > 0 || j3 == -1);
        uri.getClass();
        this.a = uri;
        this.b = j;
        this.c = i;
        this.d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.f = j2;
        this.g = j3;
        this.h = str;
        this.i = i2;
    }

    public static String b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        a2.f();
        return null;
    }

    public final e31 a() {
        e31 e31Var = new e31();
        e31Var.a = this.a;
        e31Var.b = this.b;
        e31Var.c = this.c;
        e31Var.d = this.d;
        e31Var.e = this.e;
        e31Var.f = this.f;
        e31Var.g = this.g;
        e31Var.h = this.h;
        e31Var.i = this.i;
        return e31Var;
    }

    public final f31 c(long j) {
        long j2 = this.g;
        return d(j, j2 != -1 ? j2 - j : -1L);
    }

    public final f31 d(long j, long j2) {
        if (j == 0 && this.g == j2) {
            return this;
        }
        return new f31(this.a, this.b, this.c, this.d, this.e, this.f + j, j2, this.h, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(b(this.c));
        sb.append(" ");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        return dr0.l(sb, this.i, "]");
    }

    public f31(Uri uri) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 0);
    }
}
