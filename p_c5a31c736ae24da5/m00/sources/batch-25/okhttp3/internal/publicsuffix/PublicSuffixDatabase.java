package okhttp3.internal.publicsuffix;

import defpackage.m17;
import defpackage.mv5;
import defpackage.t73;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "ck4", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = hl0.S("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listE0 = m17.E0(str, new char[]{'.'});
        return t73.d(gl0.J0(listE0), "") ? gl0.y0(listE0) : listE0;
    }

    public final String a(String str) {
        String strD;
        String strD2;
        String strD3;
        List listE0;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listC = c(unicode);
        List listE1 = dr1.x;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        j45 j45Var = j45.a;
                        j45.a.getClass();
                        j45.i("Failed to read public suffix list", 5, e2);
                        if (z) {
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            a66.m("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i = 0; i < size3; i++) {
            String str2 = (String) listC.get(i);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strD = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                t73.J("publicSuffixListBytes");
                throw null;
            }
            strD = ck4.d(bArr2, bArr, i2);
            if (strD != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strD2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strD2 = null;
                break;
            }
            bArr3[i3] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                t73.J("publicSuffixListBytes");
                throw null;
            }
            strD2 = ck4.d(bArr4, bArr3, i3);
            if (strD2 != null) {
                break;
            }
            i3++;
        }
        if (strD2 == null) {
            strD3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strD3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                t73.J("publicSuffixExceptionListBytes");
                throw null;
            }
            strD3 = ck4.d(bArr5, bArr, i5);
            if (strD3 != null) {
                break;
            }
            i5++;
        }
        if (strD3 != null) {
            listE0 = m17.E0("!".concat(strD3), new char[]{'.'});
        } else if (strD == null && strD2 == null) {
            listE0 = f;
        } else {
            List listE2 = strD != null ? m17.E0(strD, new char[]{'.'}) : listE1;
            if (strD2 != null) {
                listE1 = m17.E0(strD2, new char[]{'.'});
            }
            listE0 = listE2.size() > listE1.size() ? listE2 : listE1;
        }
        if (listC.size() == listE0.size() && ((String) listE0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listE0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listE0.size();
        } else {
            size = listC.size();
            size2 = listE0.size() + 1;
        }
        return ij6.U(ij6.P(new cl(1, c(str)), size - size2), ".");
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                mv5 mv5Var = new mv5(new bq2(q40.E(resourceAsStream)));
                try {
                    long j = mv5Var.readInt();
                    mv5Var.w0(j);
                    byte[] bArrZ = mv5Var.y.Z(j);
                    long j2 = mv5Var.readInt();
                    mv5Var.w0(j2);
                    byte[] bArrZ2 = mv5Var.y.Z(j2);
                    mv5Var.close();
                    synchronized (this) {
                        this.c = bArrZ;
                        this.d = bArrZ2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(mv5Var, th);
                        throw th2;
                    }
                }
            }
            this.b.countDown();
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
