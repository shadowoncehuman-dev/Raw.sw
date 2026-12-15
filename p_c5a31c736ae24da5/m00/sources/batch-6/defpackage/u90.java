package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u90 extends o46 {
    public final String A;
    public final mv5 B;
    public final cj1 y;
    public final String z;

    public u90(cj1 cj1Var, String str, String str2) {
        this.y = cj1Var;
        this.z = str;
        this.A = str2;
        this.B = new mv5(new f30((at6) cj1Var.z.get(1), this, 1));
    }

    public final q60 B() {
        return this.B;
    }

    public final long q() {
        String str = this.A;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = rq7.a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public final t94 w() {
        String str = this.z;
        if (str != null) {
            Pattern pattern = t94.d;
            try {
                return ej2.m(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
