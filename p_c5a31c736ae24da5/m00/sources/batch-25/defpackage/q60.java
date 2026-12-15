package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface q60 extends at6, ReadableByteChannel {
    long A0();

    void C0(v50 v50Var, long j);

    byte[] E();

    boolean F();

    int H(gy4 gy4Var);

    String O(long j);

    long U(yq6 yq6Var);

    String W(Charset charset);

    v50 f();

    boolean f0(long j);

    String i0();

    InputStream n();

    mv5 peek();

    boolean r(long j, x80 x80Var);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    v50 s();

    void skip(long j);

    x80 t(long j);

    void w0(long j);
}
