package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s21 extends dx {
    public f31 B;
    public byte[] C;
    public int D;
    public int E;

    public final Uri b() {
        f31 f31Var = this.B;
        if (f31Var != null) {
            return f31Var.a;
        }
        return null;
    }

    public final void close() {
        if (this.C != null) {
            this.C = null;
            c();
        }
        this.B = null;
    }

    public final long e(f31 f31Var) throws b15, z21 {
        g();
        this.B = f31Var;
        Uri uri = f31Var.a;
        long j = f31Var.g;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        t78.j("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = sq7.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new b15(d37.j(uriNormalizeScheme, "Unexpected URI format: "), null, true, 0);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.C = Base64.decode(str2, 0);
            } catch (IllegalArgumentException e) {
                throw new b15(dr0.i("Error while parsing Base64 encoded string: ", str2), e, true, 0);
            }
        } else {
            this.C = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j2 = f31Var.f;
        byte[] bArr = this.C;
        if (j2 > bArr.length) {
            this.C = null;
            throw new z21(2008);
        }
        int i = (int) j2;
        this.D = i;
        int length = bArr.length - i;
        this.E = length;
        if (j != -1) {
            this.E = (int) Math.min(length, j);
        }
        j(f31Var);
        return j != -1 ? j : this.E;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.E;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.C;
        String str = sq7.a;
        System.arraycopy(bArr2, this.D, bArr, i, iMin);
        this.D += iMin;
        this.E -= iMin;
        a(iMin);
        return iMin;
    }
}
