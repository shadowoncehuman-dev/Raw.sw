package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v80 extends OutputStream {
    public static final byte[] C = new byte[0];
    public int B;
    public int z;
    public final int x = 128;
    public final ArrayList y = new ArrayList();
    public byte[] A = new byte[128];

    public final void e(int i) {
        this.y.add(new tt3(this.A));
        int length = this.z + this.A.length;
        this.z = length;
        this.A = new byte[Math.max(this.x, Math.max(i, length >>> 1))];
        this.B = 0;
    }

    public final void i() {
        int i = this.B;
        byte[] bArr = this.A;
        int length = bArr.length;
        ArrayList arrayList = this.y;
        if (i >= length) {
            arrayList.add(new tt3(this.A));
            this.A = C;
        } else if (i > 0) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i));
            arrayList.add(new tt3(bArr2));
        }
        this.z += this.B;
        this.B = 0;
    }

    public final synchronized w80 p() {
        ArrayList arrayList;
        i();
        arrayList = this.y;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((w80) it.next());
            }
            arrayList = arrayList2;
        }
        return arrayList.isEmpty() ? w80.x : w80.a(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.z + this.B;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        try {
            byte[] bArr2 = this.A;
            int length = bArr2.length;
            int i3 = this.B;
            if (i2 <= length - i3) {
                System.arraycopy(bArr, i, bArr2, i3, i2);
                this.B += i2;
            } else {
                int length2 = bArr2.length - i3;
                System.arraycopy(bArr, i, bArr2, i3, length2);
                int i4 = i2 - length2;
                e(i4);
                System.arraycopy(bArr, i + length2, this.A, 0, i4);
                this.B = i4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        try {
            if (this.B == this.A.length) {
                e(1);
            }
            byte[] bArr = this.A;
            int i2 = this.B;
            this.B = i2 + 1;
            bArr[i2] = (byte) i;
        } catch (Throwable th) {
            throw th;
        }
    }
}
