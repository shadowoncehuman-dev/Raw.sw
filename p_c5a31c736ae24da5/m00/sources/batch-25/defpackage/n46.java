package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n46 extends Reader {
    public InputStreamReader A;
    public final q60 x;
    public final Charset y;
    public boolean z;

    public n46(q60 q60Var, Charset charset) {
        q60Var.getClass();
        charset.getClass();
        this.x = q60Var;
        this.y = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Unit unit;
        this.z = true;
        InputStreamReader inputStreamReader = this.A;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.x.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) {
        cArr.getClass();
        if (this.z) {
            c82.l("Stream closed");
            return 0;
        }
        InputStreamReader inputStreamReader = this.A;
        if (inputStreamReader == null) {
            q60 q60Var = this.x;
            inputStreamReader = new InputStreamReader(q60Var.n(), rq7.r(q60Var, this.y));
            this.A = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
