package io.sentry;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements Iterator {
    public final /* synthetic */ j A;
    public int x;
    public int y = -1;
    public boolean z;

    public i(j jVar) {
        this.A = jVar;
        this.x = jVar.y;
        this.z = jVar.A;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.z || this.x != this.A.z;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            of7.c();
            return null;
        }
        this.z = false;
        int i = this.x;
        this.y = i;
        int i2 = i + 1;
        j jVar = this.A;
        this.x = i2 < jVar.B ? i2 : 0;
        return jVar.x[i];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i;
        j jVar = this.A;
        int i2 = jVar.B;
        Object[] objArr = jVar.x;
        int i3 = this.y;
        if (i3 == -1) {
            a2.f();
            return;
        }
        int i4 = jVar.y;
        if (i3 == i4) {
            jVar.remove();
            this.y = -1;
            return;
        }
        int i5 = i3 + 1;
        if (i4 >= i3 || i5 >= (i = jVar.z)) {
            while (i5 != jVar.z) {
                if (i5 >= i2) {
                    objArr[i5 - 1] = objArr[0];
                } else {
                    int i6 = i5 - 1;
                    if (i6 < 0) {
                        i6 = i2 - 1;
                    }
                    objArr[i6] = objArr[i5];
                    i5++;
                    if (i5 >= i2) {
                    }
                }
                i5 = 0;
            }
        } else {
            System.arraycopy(objArr, i5, objArr, i3, i - i5);
        }
        this.y = -1;
        int i7 = jVar.z - 1;
        if (i7 < 0) {
            i7 = i2 - 1;
        }
        jVar.z = i7;
        objArr[i7] = null;
        jVar.A = false;
        int i8 = this.x - 1;
        if (i8 < 0) {
            i8 = i2 - 1;
        }
        this.x = i8;
    }
}
