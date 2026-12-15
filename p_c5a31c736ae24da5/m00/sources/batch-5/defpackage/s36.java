package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s36 implements rk3 {
    public static final e71 j = new e71(50L);
    public final c71 b;
    public final rk3 c;
    public final rk3 d;
    public final int e;
    public final int f;
    public final Class g;
    public final hy4 h;
    public final oe7 i;

    public s36(c71 c71Var, rk3 rk3Var, rk3 rk3Var2, int i, int i2, oe7 oe7Var, Class cls, hy4 hy4Var) {
        this.b = c71Var;
        this.c = rk3Var;
        this.d = rk3Var2;
        this.e = i;
        this.f = i2;
        this.i = oe7Var;
        this.g = cls;
        this.h = hy4Var;
    }

    public final void b(MessageDigest messageDigest) {
        Object objJ;
        c71 c71Var = this.b;
        synchronized (c71Var) {
            c04 c04Var = (c04) c71Var.d;
            o85 o85VarH1 = (o85) ((ArrayDeque) ((ko8) c04Var).y).poll();
            if (o85VarH1 == null) {
                o85VarH1 = c04Var.h1();
            }
            b04 b04Var = (b04) o85VarH1;
            b04Var.b = 8;
            b04Var.c = byte[].class;
            objJ = c71Var.j(b04Var, byte[].class);
        }
        byte[] bArr = (byte[]) objJ;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        oe7 oe7Var = this.i;
        if (oe7Var != null) {
            oe7Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        e71 e71Var = j;
        Class cls = this.g;
        byte[] bytes = (byte[]) e71Var.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(rk3.a);
            e71Var.d(cls, bytes);
        }
        messageDigest.update(bytes);
        this.b.m(bArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s36) {
            s36 s36Var = (s36) obj;
            if (this.f == s36Var.f && this.e == s36Var.e && hl0.h(this.i, s36Var.i) && this.g.equals(s36Var.g) && this.c.equals(s36Var.c) && this.d.equals(s36Var.d) && this.h.equals(s36Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        oe7 oe7Var = this.i;
        if (oe7Var != null) {
            iHashCode = (iHashCode * 31) + oe7Var.hashCode();
        }
        int iHashCode2 = this.g.hashCode();
        return this.h.b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
