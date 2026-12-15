package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class o46 implements Closeable {
    public n46 x;

    public abstract q60 B();

    /* JADX WARN: Code duplicated, block: B:10:0x001b */
    public final String G() throws IOException {
        Charset charsetForName;
        q60 q60VarB = B();
        try {
            t94 t94VarW = w();
            if (t94VarW != null) {
                charsetForName = qf0.a;
                String strA = t94VarW.a("charset");
                if (strA != null) {
                    try {
                        charsetForName = Charset.forName(strA);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (charsetForName == null) {
                    charsetForName = qf0.a;
                }
            } else {
                charsetForName = qf0.a;
            }
            String strW = q60VarB.W(rq7.r(q60VarB, charsetForName));
            q60VarB.close();
            return strW;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(q60VarB, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        rq7.c(B());
    }

    public final InputStream e() {
        return B().n();
    }

    public final byte[] i() throws IOException {
        long jQ = q();
        if (jQ > 2147483647L) {
            c82.l(dr0.g(jQ, "Cannot buffer entire body for content length: "));
            return null;
        }
        q60 q60VarB = B();
        try {
            byte[] bArrE = q60VarB.E();
            q60VarB.close();
            int length = bArrE.length;
            if (jQ == -1 || jQ == length) {
                return bArrE;
            }
            throw new IOException("Content-Length (" + jQ + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(q60VarB, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 */
    public final Reader p() {
        Charset charsetForName;
        n46 n46Var = this.x;
        if (n46Var == null) {
            q60 q60VarB = B();
            t94 t94VarW = w();
            if (t94VarW != null) {
                charsetForName = qf0.a;
                String strA = t94VarW.a("charset");
                if (strA != null) {
                    try {
                        charsetForName = Charset.forName(strA);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (charsetForName == null) {
                    charsetForName = qf0.a;
                }
            } else {
                charsetForName = qf0.a;
            }
            n46Var = new n46(q60VarB, charsetForName);
            this.x = n46Var;
        }
        return n46Var;
    }

    public abstract long q();

    public abstract t94 w();
}
