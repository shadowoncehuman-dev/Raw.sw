package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rq6 implements iu3 {
    public final f31 x;
    public final h07 y;
    public byte[] z;

    public rq6(w21 w21Var, f31 f31Var) {
        au3.g.getAndIncrement();
        this.x = f31Var;
        this.y = new h07(w21Var);
    }

    public final void b() {
        h07 h07Var = this.y;
        h07Var.y = 0L;
        try {
            h07Var.e(this.x);
            int i = 0;
            while (i != -1) {
                int i2 = (int) h07Var.y;
                byte[] bArr = this.z;
                if (bArr == null) {
                    this.z = new byte[1024];
                } else if (i2 == bArr.length) {
                    this.z = Arrays.copyOf(bArr, bArr.length * 2);
                }
                byte[] bArr2 = this.z;
                i = h07Var.read(bArr2, i2, bArr2.length - i2);
            }
        } finally {
            q58.y(h07Var);
        }
    }

    public final void c() {
    }
}
