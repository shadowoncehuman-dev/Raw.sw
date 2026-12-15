package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yk implements Iterator {
    public final Object[] x;
    public int y = 0;

    public yk(Object[] objArr) {
        this.x = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y < this.x.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.y;
        Object[] objArr = this.x;
        if (i != objArr.length) {
            this.y = i + 1;
            return objArr[i];
        }
        throw new NoSuchElementException("Out of elements: " + this.y);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove element from an Array.");
    }
}
