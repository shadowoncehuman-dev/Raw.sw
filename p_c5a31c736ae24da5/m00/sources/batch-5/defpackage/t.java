package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t extends ko8 {
    public final void X0(int i) {
        super.X0(i);
        ((ByteBuffer) ((ko8) this).y).order(ByteOrder.BIG_ENDIAN);
    }

    public final void h1(int i) {
        W0((byte) (i & 255));
        W0((byte) ((i >> 8) & 255));
        W0((byte) ((i >> 16) & 255));
        W0((byte) ((i >> 24) & 255));
    }

    public final void i1(int i) {
        W0((byte) ((i >> 24) & 255));
        W0((byte) ((i >> 16) & 255));
        W0((byte) ((i >> 8) & 255));
        W0((byte) (i & 255));
    }
}
