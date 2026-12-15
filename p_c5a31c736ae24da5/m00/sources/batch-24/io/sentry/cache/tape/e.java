package io.sentry.cache.tape;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends g {
    public final j x;
    public final c y = new c();
    public final f z;

    public e(j jVar, f fVar) {
        this.x = jVar;
        this.z = fVar;
    }

    @Override // io.sentry.cache.tape.g
    public final void clear() throws IOException {
        this.x.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.close();
    }

    @Override // io.sentry.cache.tape.g
    public final void i(Comparable comparable) throws IOException {
        long j;
        long j2;
        long jI0;
        long j3;
        long j4;
        c cVar = this.y;
        cVar.reset();
        this.z.p(comparable, cVar);
        byte[] bArrE = cVar.e();
        int size = cVar.size();
        j jVar = this.x;
        jVar.getClass();
        byte[] bArr = jVar.D;
        if (bArrE == null) {
            of7.p("data == null");
            return;
        }
        if (size < 0 || size > bArrE.length) {
            a66.a();
            return;
        }
        if (jVar.H) {
            a66.m("closed");
            return;
        }
        int i = jVar.F;
        if (i != -1 && jVar.A == i) {
            jVar.E0(1);
        }
        long j5 = ((long) size) + 4;
        long j6 = jVar.z;
        if (jVar.A == 0) {
            j = 4;
            j2 = 32;
        } else {
            h hVar = jVar.C;
            long j7 = hVar.a;
            j = 4;
            long j8 = jVar.B.a;
            int i2 = hVar.b;
            j2 = j7 >= j8 ? (j7 - j8) + 4 + ((long) i2) + 32 : (((j7 + 4) + ((long) i2)) + j6) - j8;
        }
        long j9 = j6 - j2;
        if (j9 < j5) {
            do {
                j9 += j6;
                j6 <<= 1;
            } while (j9 < j5);
            jVar.x.setLength(j6);
            jVar.x.getChannel().force(true);
            h hVar2 = jVar.C;
            long jI1 = jVar.I0(hVar2.a + j + ((long) hVar2.b));
            if (jI1 <= jVar.B.a) {
                FileChannel channel = jVar.x.getChannel();
                channel.position(jVar.z);
                j3 = jI1 - 32;
                if (channel.transferTo(32L, j3, channel) != j3) {
                    p70.g("Copied insufficient number of bytes!");
                    return;
                }
            } else {
                j3 = 0;
            }
            long j10 = jVar.C.a;
            long j11 = jVar.B.a;
            if (j10 < j11) {
                long j12 = (jVar.z + j10) - 32;
                j4 = j6;
                jVar.J0(j4, jVar.A, j11, j12);
                jVar.C = new h(j12, jVar.C.b);
            } else {
                j4 = j6;
                jVar.J0(j4, jVar.A, j11, j10);
            }
            jVar.z = j4;
            long j13 = 32;
            long j14 = j3;
            while (j14 > 0) {
                int iMin = (int) Math.min(j14, 4096L);
                jVar.H0(iMin, j13, j.I);
                long j15 = iMin;
                j14 -= j15;
                j13 += j15;
            }
        }
        boolean z = jVar.A == 0;
        if (z) {
            jI0 = 32;
        } else {
            h hVar3 = jVar.C;
            jI0 = jVar.I0(hVar3.a + j + ((long) hVar3.b));
        }
        h hVar4 = new h(jI0, size);
        j.K0(bArr, 0, size);
        jVar.H0(4, jI0, bArr);
        jVar.H0(size, jI0 + j, bArrE);
        jVar.J0(jVar.z, jVar.A + 1, z ? jI0 : jVar.B.a, jI0);
        jVar.C = hVar4;
        jVar.A++;
        jVar.E++;
        if (z) {
            jVar.B = hVar4;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        j jVar = this.x;
        jVar.getClass();
        return new d(this, new i(jVar));
    }

    @Override // io.sentry.cache.tape.g
    public final void q0(int i) {
        this.x.E0(i);
    }

    @Override // io.sentry.cache.tape.g
    public final int size() {
        return this.x.A;
    }

    public final String toString() {
        return "FileObjectQueue{queueFile=" + this.x + '}';
    }

    @Override // io.sentry.cache.tape.g
    public final void x0() throws IOException {
        j jVar = this.x;
        if (jVar.G) {
            return;
        }
        jVar.x.getChannel().force(false);
    }
}
