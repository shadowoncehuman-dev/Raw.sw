package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r54 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final i33 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final e33 g;
    public final byte[] h;

    static {
        String str = sq7.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public r54(jj2 jj2Var) {
        t78.s((jj2Var.c && ((Uri) jj2Var.e) == null) ? false : true);
        UUID uuid = (UUID) jj2Var.d;
        uuid.getClass();
        this.a = uuid;
        this.b = (Uri) jj2Var.e;
        this.c = (i33) jj2Var.f;
        this.d = jj2Var.a;
        this.f = jj2Var.c;
        this.e = jj2Var.b;
        this.g = (e33) jj2Var.g;
        byte[] bArr = (byte[]) jj2Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final jj2 a() {
        jj2 jj2Var = new jj2();
        jj2Var.d = this.a;
        jj2Var.e = this.b;
        jj2Var.f = this.c;
        jj2Var.a = this.d;
        jj2Var.b = this.e;
        jj2Var.c = this.f;
        jj2Var.g = this.g;
        jj2Var.h = this.h;
        return jj2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r54)) {
            return false;
        }
        r54 r54Var = (r54) obj;
        return this.a.equals(r54Var.a) && Objects.equals(this.b, r54Var.b) && Objects.equals(this.c, r54Var.c) && this.d == r54Var.d && this.f == r54Var.f && this.e == r54Var.e && this.g.equals(r54Var.g) && Arrays.equals(this.h, r54Var.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
