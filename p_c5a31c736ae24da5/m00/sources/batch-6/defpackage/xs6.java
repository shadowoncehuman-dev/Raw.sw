package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xs6 implements wq {
    public int b;
    public float c;
    public float d;
    public tq e;
    public tq f;
    public tq g;
    public tq h;
    public boolean i;
    public ws6 j;
    public ByteBuffer k;
    public ByteBuffer l;
    public long m;
    public long n;
    public boolean o;

    public final boolean e() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    public final boolean f() {
        if (this.o) {
            ws6 ws6Var = this.j;
            if (ws6Var != null) {
                t78.s(ws6Var.k >= 0);
                if (ws6Var.i.n() * ws6Var.k * ws6Var.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final void flush() {
        if (e()) {
            tq tqVar = this.e;
            this.g = tqVar;
            tq tqVar2 = this.f;
            this.h = tqVar2;
            if (this.i) {
                this.j = new ws6(tqVar.a, tqVar.b, this.c, this.d, tqVar2.a, tqVar.c == 4);
            } else {
                ws6 ws6Var = this.j;
                if (ws6Var != null) {
                    ws6Var.j = 0;
                    ws6Var.k = 0;
                    ws6Var.l = 0;
                    ws6Var.m = 0;
                    ws6Var.n = 0;
                    ws6Var.o = 0;
                    ws6Var.p = 0;
                    ws6Var.q = 0.0d;
                    ws6Var.i.flush();
                }
            }
        }
        this.l = wq.a;
        this.m = 0L;
        this.n = 0L;
        this.o = false;
    }

    public final ByteBuffer g() {
        ws6 ws6Var = this.j;
        if (ws6Var != null) {
            vs6 vs6Var = ws6Var.i;
            int i = ws6Var.b;
            t78.s(ws6Var.k >= 0);
            int iN = vs6Var.n() * ws6Var.k * i;
            if (iN > 0) {
                if (this.k.capacity() < iN) {
                    this.k = ByteBuffer.allocateDirect(iN).order(ByteOrder.nativeOrder());
                } else {
                    this.k.clear();
                }
                ByteBuffer byteBuffer = this.k;
                t78.s(ws6Var.k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (vs6Var.n() * i), ws6Var.k);
                vs6Var.p(byteBuffer, iMin);
                ws6Var.k -= iMin;
                System.arraycopy(vs6Var.f(), iMin * i, vs6Var.f(), 0, ws6Var.k * i);
                this.k.flip();
                this.n += (long) iN;
                this.l = this.k;
            }
        }
        ByteBuffer byteBuffer2 = this.l;
        this.l = wq.a;
        return byteBuffer2;
    }

    public final void h(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            ws6 ws6Var = this.j;
            ws6Var.getClass();
            this.m += (long) byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            int i = ws6Var.b;
            vs6 vs6Var = ws6Var.i;
            int iN = iRemaining / (vs6Var.n() * i);
            vs6Var.o(iN);
            vs6Var.l(byteBuffer, iRemaining);
            ws6Var.j += iN;
            ws6Var.b();
        }
    }

    public final tq i(tq tqVar) throws vq {
        int i = tqVar.c;
        if (i != 2 && i != 4) {
            throw new vq(tqVar);
        }
        int i2 = this.b;
        if (i2 == -1) {
            i2 = tqVar.a;
        }
        this.e = tqVar;
        tq tqVar2 = new tq(i2, tqVar.b, i);
        this.f = tqVar2;
        this.i = true;
        return tqVar2;
    }

    public final void j() {
        ws6 ws6Var = this.j;
        if (ws6Var != null) {
            int i = ws6Var.j;
            float f = ws6Var.c;
            float f2 = ws6Var.d;
            double d = f / f2;
            double d2 = ws6Var.e * f2;
            int i2 = ws6Var.o;
            int i3 = ws6Var.k + ((int) ((((((((double) (i - i2)) / d) + ((double) i2)) + ws6Var.q) + ((double) ws6Var.l)) / d2) + 0.5d));
            ws6Var.q = 0.0d;
            vs6 vs6Var = ws6Var.i;
            int i4 = ws6Var.h * 2;
            vs6Var.o(i4 + i);
            vs6Var.a(i * ws6Var.b, i4);
            ws6Var.j = i4 + ws6Var.j;
            ws6Var.b();
            if (ws6Var.k > i3) {
                ws6Var.k = Math.max(i3, 0);
            }
            ws6Var.j = 0;
            ws6Var.o = 0;
            ws6Var.l = 0;
        }
        this.o = true;
    }

    public final long k(long j) {
        if (this.n < 1024) {
            return (long) (j / ((double) this.c));
        }
        long j2 = this.m;
        ws6 ws6Var = this.j;
        ws6Var.getClass();
        long jN = j2 - ((long) (ws6Var.i.n() * (ws6Var.j * ws6Var.b)));
        int i = this.h.a;
        int i2 = this.g.a;
        long j3 = this.n;
        return i == i2 ? sq7.W(j, j3, jN, RoundingMode.DOWN) : sq7.W(j, j3 * ((long) i2), jN * ((long) i), RoundingMode.DOWN);
    }

    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        tq tqVar = tq.e;
        this.e = tqVar;
        this.f = tqVar;
        this.g = tqVar;
        this.h = tqVar;
        ByteBuffer byteBuffer = wq.a;
        this.k = byteBuffer;
        this.l = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.m = 0L;
        this.n = 0L;
        this.o = false;
    }
}
