package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m81 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final gs7 c = new gs7();
    public jm4 d;
    public int e;
    public int f;
    public long g;

    public final long a(b12 b12Var, int i) {
        byte[] bArr = this.a;
        b12Var.readFully(bArr, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (bArr[i2] & 255));
        }
        return j;
    }
}
