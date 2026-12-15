package com.facebook.react.common.mapbuffer;

import com.facebook.imageutils.JfifUtil;
import com.facebook.jni.HybridClassBase;
import defpackage.ak4;
import defpackage.g14;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0019\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "Lg14;", "Ljava/nio/ByteBuffer;", "buffer", "", "offsetToMapBuffer", "<init>", "(Ljava/nio/ByteBuffer;I)V", "fv5", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ReadableMapBuffer extends HybridClassBase implements g14 {
    public static final f14[] A = f14.values();
    public final ByteBuffer x;
    public final int y;
    public final int z;

    private ReadableMapBuffer(ByteBuffer byteBuffer, int i) {
        this.x = byteBuffer;
        this.y = i;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.z = byteBuffer.getShort(i) & 65535;
    }

    @Override // defpackage.g14
    public final g14 J(int i) {
        int iD = d(i, f14.B);
        return a(this.x.getInt(iD) + c(this.z));
    }

    public final ReadableMapBuffer a(int i) {
        ByteBuffer byteBufferDuplicate = this.x.duplicate();
        byteBufferDuplicate.position(i);
        return new ReadableMapBuffer(byteBufferDuplicate, i);
    }

    public final int b(int i) {
        g14.i.getClass();
        l63 l63Var = e14.b;
        int i2 = ((j63) l63Var).x;
        if (i <= ((j63) l63Var).y && i2 <= i) {
            short s = (short) i;
            int i3 = this.z - 1;
            int i4 = 0;
            while (i4 <= i3) {
                int i5 = (i4 + i3) >>> 1;
                int i6 = this.x.getShort(c(i5)) & 65535;
                int i7 = 65535 & s;
                if (t73.g(i6, i7) < 0) {
                    i4 = i5 + 1;
                } else {
                    if (t73.g(i6, i7) <= 0) {
                        return i5;
                    }
                    i3 = i5 - 1;
                }
            }
        }
        return -1;
    }

    public final int c(int i) {
        return (i * 12) + this.y + 2;
    }

    public final int d(int i, f14 f14Var) {
        int iB = b(i);
        if (iB == -1) {
            p70.q(pa3.g(i, "Key not found: "));
            return 0;
        }
        int i2 = this.x.getShort(c(iB) + 2) & 65535;
        f14 f14Var2 = ak4.c.enableAndroidTextMeasurementOptimizations() ? A[i2] : f14.values()[i2];
        if (f14Var2 == f14Var) {
            return c(iB) + 4;
        }
        throw new IllegalStateException(("Expected " + f14Var + " for key: " + i + ", found " + f14Var2 + " instead.").toString());
    }

    @Override // defpackage.g14
    public final boolean e(int i) {
        return b(i) != -1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = ((ReadableMapBuffer) obj).x;
        ByteBuffer byteBuffer2 = this.x;
        if (byteBuffer2 == byteBuffer) {
            return true;
        }
        byteBuffer2.rewind();
        byteBuffer.rewind();
        return byteBuffer2.equals(byteBuffer);
    }

    public final String f(int i) {
        int iC = c(this.z);
        ByteBuffer byteBuffer = this.x;
        int i2 = byteBuffer.getInt(i) + iC;
        int i3 = byteBuffer.getInt(i + 4);
        byte[] bArr = new byte[i3];
        byteBuffer.position(i2);
        byteBuffer.get(bArr, 0, i3);
        return new String(bArr, qf0.a);
    }

    @Override // defpackage.g14
    public final boolean getBoolean(int i) {
        return this.x.getInt(d(i, f14.x)) == 1;
    }

    @Override // defpackage.g14
    public final int getCount() {
        return this.z;
    }

    @Override // defpackage.g14
    public final double getDouble(int i) {
        return this.x.getDouble(d(i, f14.z));
    }

    @Override // defpackage.g14
    public final int getInt(int i) {
        return this.x.getInt(d(i, f14.y));
    }

    @Override // defpackage.g14
    public final String getString(int i) {
        return f(d(i, f14.A));
    }

    public final int hashCode() {
        ByteBuffer byteBuffer = this.x;
        byteBuffer.rewind();
        return byteBuffer.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s13(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        gl0.G0(this, sb, null, null, null, new w53(26), 62);
        sb.append('}');
        return sb.toString();
    }
}
