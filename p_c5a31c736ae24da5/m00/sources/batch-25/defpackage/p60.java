package defpackage;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface p60 extends yq6, WritableByteChannel {
    long D(at6 at6Var);

    p60 L();

    p60 T(String str);

    p60 c0(long j);

    v50 f();

    void flush();

    p60 s0(x80 x80Var);

    p60 v();

    p60 write(byte[] bArr);

    p60 write(byte[] bArr, int i, int i2);

    p60 writeByte(int i);

    p60 writeInt(int i);

    p60 writeShort(int i);

    p60 y0(long j);

    OutputStream z0();
}
