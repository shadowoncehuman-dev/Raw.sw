package defpackage;

import io.sentry.a2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xb7 extends ww {
    public static final int i = Float.floatToIntBits(Float.NaN);

    public static void m(ByteBuffer byteBuffer, int i2) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i2) * 4.656612875245797E-10d));
        if (iFloatToIntBits == i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    public final tq a(tq tqVar) throws vq {
        int i2 = tqVar.c;
        if (i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4 || i2 == 2) {
            return i2 != 4 ? new tq(tqVar.a, tqVar.b, 4) : tq.e;
        }
        throw new vq(tqVar);
    }

    public final void h(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferL;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = ((ww) this).b.c;
        if (i3 == 2) {
            byteBufferL = l(i2 * 2);
            while (iPosition < iLimit) {
                m(byteBufferL, ((byteBuffer.get(iPosition) & 255) << 16) | ((byteBuffer.get(iPosition + 1) & 255) << 24));
                iPosition += 2;
            }
        } else if (i3 == 1342177280) {
            byteBufferL = l((i2 / 3) * 4);
            while (iPosition < iLimit) {
                m(byteBufferL, ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24));
                iPosition += 3;
            }
        } else if (i3 == 1610612736) {
            byteBufferL = l(i2);
            while (iPosition < iLimit) {
                m(byteBufferL, (byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24));
                iPosition += 4;
            }
        } else if (i3 == 21) {
            byteBufferL = l((i2 / 3) * 4);
            while (iPosition < iLimit) {
                m(byteBufferL, ((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24));
                iPosition += 3;
            }
        } else {
            if (i3 != 22) {
                a2.f();
                return;
            }
            byteBufferL = l(i2);
            while (iPosition < iLimit) {
                m(byteBufferL, (byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferL.flip();
    }
}
