package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zf7 extends ww {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    public final tq a(tq tqVar) throws vq {
        if (!sq7.J(tqVar.c)) {
            throw new vq(tqVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? tq.e : tqVar;
    }

    public final void b() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = ((ww) this).b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    public final void c() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / ((ww) this).b.d);
            }
            this.n = 0;
        }
    }

    public final void d() {
        this.m = sq7.b;
    }

    public final boolean f() {
        return super.f() && this.n == 0;
    }

    public final ByteBuffer g() {
        int i;
        if (super.f() && (i = this.n) > 0) {
            l(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.g();
    }

    public final void h(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / ((ww) this).b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferL = l(length);
        int iJ = sq7.j(length, 0, this.n);
        byteBufferL.put(this.m, 0, iJ);
        int iJ2 = sq7.j(length - iJ, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iJ2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iJ2;
        int i4 = this.n - iJ;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iJ, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferL.flip();
    }

    public final long k(long j) {
        return Math.max(0L, j - sq7.U(((ww) this).b.a, this.j + this.i));
    }
}
