package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zh4 extends k26 {
    public static final t94 e;
    public static final t94 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final x80 a;
    public final List b;
    public final t94 c;
    public long d;

    static {
        Pattern pattern = t94.d;
        e = ej2.m("multipart/mixed");
        ej2.m("multipart/alternative");
        ej2.m("multipart/digest");
        ej2.m("multipart/parallel");
        f = ej2.m("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public zh4(x80 x80Var, t94 t94Var, List list) {
        x80Var.getClass();
        t94Var.getClass();
        this.a = x80Var;
        this.b = list;
        Pattern pattern = t94.d;
        this.c = ej2.m(t94Var + "; boundary=" + x80Var.k());
        this.d = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a(p60 p60Var, boolean z) {
        v50 v50Var;
        p60 v50Var2;
        if (z) {
            v50Var2 = new v50();
            v50Var = v50Var2;
        } else {
            v50Var = 0;
            v50Var2 = p60Var;
        }
        List list = this.b;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            x80 x80Var = this.a;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                v50Var2.getClass();
                v50Var2.write(bArr);
                v50Var2.s0(x80Var);
                v50Var2.write(bArr);
                v50Var2.write(bArr2);
                if (!z) {
                    return j;
                }
                v50Var.getClass();
                long j2 = j + v50Var.y;
                v50Var.e();
                return j2;
            }
            yh4 yh4Var = (yh4) list.get(i2);
            fr2 fr2Var = yh4Var.a;
            k26 k26Var = yh4Var.b;
            v50Var2.getClass();
            v50Var2.write(bArr);
            v50Var2.s0(x80Var);
            v50Var2.write(bArr2);
            int size2 = fr2Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                v50Var2.T(fr2Var.b(i3)).write(g).T(fr2Var.f(i3)).write(bArr2);
            }
            t94 t94VarContentType = k26Var.contentType();
            if (t94VarContentType != null) {
                v50Var2.T("Content-Type: ").T(t94VarContentType.a).write(bArr2);
            }
            long jContentLength = k26Var.contentLength();
            if (jContentLength != -1) {
                v50Var2.T("Content-Length: ").y0(jContentLength).write(bArr2);
            } else if (z) {
                v50Var.getClass();
                v50Var.e();
                return -1L;
            }
            v50Var2.write(bArr2);
            if (z) {
                j += jContentLength;
            } else {
                k26Var.writeTo(v50Var2);
            }
            v50Var2.write(bArr2);
            i2++;
        }
    }

    public final long contentLength() {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jA = a(null, true);
        this.d = jA;
        return jA;
    }

    public final t94 contentType() {
        return this.c;
    }

    public final void writeTo(p60 p60Var) {
        a(p60Var, false);
    }
}
