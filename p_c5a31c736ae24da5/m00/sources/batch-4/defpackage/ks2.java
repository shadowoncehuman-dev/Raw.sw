package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ks2 extends og0 {
    public byte[] G;
    public volatile boolean H;
    public byte[] I;

    public final void b() {
        try {
            ((og0) this).F.e(((og0) this).y);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.H) {
                byte[] bArr = this.G;
                if (bArr.length < i2 + 16384) {
                    this.G = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i = ((og0) this).F.read(this.G, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.H) {
                this.I = Arrays.copyOf(this.G, i2);
            }
        } finally {
            q58.y(((og0) this).F);
        }
    }

    public final void c() {
        this.H = true;
    }
}
