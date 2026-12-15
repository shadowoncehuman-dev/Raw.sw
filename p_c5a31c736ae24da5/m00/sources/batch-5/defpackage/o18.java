package defpackage;

import android.text.TextUtils;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o18 extends ko8 {
    public final void h1(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            ByteBuffer byteBuffer = (ByteBuffer) ((ko8) this).y;
            byteBuffer.position(byteBuffer.position() + 4);
        } else {
            W0((byte) (str.charAt(0) & 255));
            W0((byte) (str.charAt(1) & 255));
            W0((byte) (str.charAt(2) & 255));
            W0((byte) (str.charAt(3) & 255));
        }
    }

    public final void i1(int i) {
        W0((byte) (i & 255));
        W0((byte) ((i >> 8) & 255));
        W0((byte) ((i >> 16) & 255));
    }

    public final void j1(int i) {
        W0((byte) (i & 255));
        W0((byte) ((i >> 8) & 255));
        W0((byte) ((i >> 16) & 255));
        W0((byte) ((i >> 24) & 255));
    }
}
