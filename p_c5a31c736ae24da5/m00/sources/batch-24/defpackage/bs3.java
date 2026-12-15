package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bs3 implements Iterator, ni3 {
    public int A;
    public int B;
    public final String x;
    public int y;
    public int z;

    public bs3(String str) {
        this.x = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        int i3 = this.y;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.B < 0) {
            this.y = 2;
            return false;
        }
        String str = this.x;
        int length = str.length();
        int length2 = str.length();
        for (int i4 = this.z; i4 < length2; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < str.length() && str.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.y = 1;
                this.B = i;
                this.A = length;
                return true;
            }
        }
        i = -1;
        this.y = 1;
        this.B = i;
        this.A = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            of7.c();
            return null;
        }
        this.y = 0;
        int i = this.A;
        int i2 = this.z;
        this.z = this.B + i;
        return this.x.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
