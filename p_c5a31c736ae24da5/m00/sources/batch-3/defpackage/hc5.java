package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hc5 extends FilterOutputStream {
    public long x;
    public final /* synthetic */ ic5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc5(ic5 ic5Var, OutputStream outputStream) {
        super(outputStream);
        this.y = ic5Var;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        super.write(bArr, i, i2);
        long j = this.x + ((long) i2);
        this.x = j;
        ic5 ic5Var = this.y;
        long jContentLength = ic5Var.contentLength();
        ic5Var.b.d(j, jContentLength, j == jContentLength);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        super.write(i);
        long j = this.x + 1;
        this.x = j;
        ic5 ic5Var = this.y;
        long jContentLength = ic5Var.contentLength();
        ic5Var.b.d(j, jContentLength, j == jContentLength);
    }
}
