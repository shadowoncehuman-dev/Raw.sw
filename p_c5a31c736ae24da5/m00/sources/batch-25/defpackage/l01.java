package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l01 extends v {
    public final /* synthetic */ int A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l01(byte[] bArr, int i) {
        super(bArr);
        this.A = i;
    }

    public final void h(no2 no2Var, boolean z) {
        int i = this.A;
        byte[] bArr = ((v) this).x;
        switch (i) {
            case 0:
                int i2 = bArr[0] & 255;
                int length = bArr.length;
                int i3 = length - 1;
                byte b = bArr[i3];
                byte b2 = (byte) ((255 << i2) & b);
                if (b != b2) {
                    no2Var.m0(3, z);
                    no2Var.h0(length);
                    no2Var.g0(bArr, 0, i3);
                    no2Var.f0(b2);
                } else {
                    no2Var.j0(3, z, bArr);
                }
                break;
            default:
                no2Var.j0(3, z, bArr);
                break;
        }
    }

    public final boolean i() {
        switch (this.A) {
        }
        return false;
    }

    public final int j(boolean z) {
        switch (this.A) {
            case 0:
                break;
        }
        return no2.X(((v) this).x.length, z);
    }

    public l0 m() {
        switch (this.A) {
            case 0:
                return this;
            default:
                return super.m();
        }
    }

    public final l0 n() {
        int i = this.A;
        return this;
    }
}
