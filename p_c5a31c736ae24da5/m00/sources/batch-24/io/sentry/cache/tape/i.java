package io.sentry.cache.tape;

import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements Iterator {
    public final /* synthetic */ j A;
    public int x = 0;
    public long y;
    public int z;

    public i(j jVar) {
        this.A = jVar;
        this.y = jVar.B.a;
        this.z = jVar.E;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        j jVar = this.A;
        if (jVar.H) {
            a66.m("closed");
            return false;
        }
        if (jVar.E == this.z) {
            return this.x != jVar.A;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() throws IOException {
        byte[] bArr = j.I;
        j jVar = this.A;
        if (jVar.H) {
            a66.m("closed");
            return null;
        }
        if (jVar.E != this.z) {
            throw new ConcurrentModificationException();
        }
        int i = jVar.A;
        if (i == 0) {
            of7.c();
            return null;
        }
        if (this.x >= i) {
            of7.c();
            return null;
        }
        try {
            h hVarG = jVar.G(this.y);
            int i2 = hVarG.b;
            long j = hVarG.a;
            byte[] bArr2 = new byte[i2];
            long j2 = j + 4;
            long jI0 = jVar.I0(j2);
            this.y = jI0;
            if (!jVar.G0(i2, jI0, bArr2)) {
                this.x = jVar.A;
                return bArr;
            }
            this.y = jVar.I0(j2 + ((long) i2));
            this.x++;
            return bArr2;
        } catch (IOException e) {
            throw e;
        } catch (OutOfMemoryError unused) {
            jVar.F0();
            this.x = jVar.A;
            return bArr;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        j jVar = this.A;
        if (jVar.E != this.z) {
            throw new ConcurrentModificationException();
        }
        if (jVar.A == 0) {
            of7.c();
        } else {
            if (this.x != 1) {
                c82.r("Removal is only permitted from the head.");
                return;
            }
            jVar.E0(1);
            this.z = jVar.E;
            this.x--;
        }
    }
}
