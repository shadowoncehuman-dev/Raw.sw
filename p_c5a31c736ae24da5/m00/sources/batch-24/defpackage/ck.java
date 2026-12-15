package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ck implements Iterator, ni3 {
    public final /* synthetic */ int x;
    public final byte[] y;
    public int z;

    public /* synthetic */ ck(byte[] bArr, int i) {
        this.x = i;
        this.y = bArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        byte[] bArr = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return this.z < bArr.length;
            default:
                return this.z < bArr.length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        byte[] bArr = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                try {
                    int i2 = this.z;
                    this.z = i2 + 1;
                    return Byte.valueOf(bArr[i2]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.z--;
                    a66.k(e.getMessage());
                    return null;
                }
            default:
                int i3 = this.z;
                if (i3 < bArr.length) {
                    this.z = i3 + 1;
                    return new ij7(bArr[i3]);
                }
                a66.k(String.valueOf(i3));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
