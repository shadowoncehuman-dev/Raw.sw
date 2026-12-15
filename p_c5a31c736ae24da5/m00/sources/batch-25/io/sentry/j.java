package io.sentry;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j extends AbstractCollection implements Queue, Serializable {
    public final int B;
    public final transient Object[] x;
    public transient int y = 0;
    public transient int z = 0;
    public transient boolean A = false;

    public j(int i) {
        if (i <= 0) {
            p70.s("The size must be greater than 0");
            throw null;
        }
        Object[] objArr = new Object[i];
        this.x = objArr;
        this.B = objArr.length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        if (obj == null) {
            of7.p("Attempted to add null object to queue");
            return false;
        }
        int size = size();
        int i = this.B;
        if (size == i) {
            remove();
        }
        int i2 = this.z;
        int i3 = i2 + 1;
        this.z = i3;
        this.x[i2] = obj;
        if (i3 >= i) {
            this.z = 0;
        }
        if (this.z == this.y) {
            this.A = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.A = false;
        this.y = 0;
        this.z = 0;
        Arrays.fill(this.x, (Object) null);
    }

    @Override // java.util.Queue
    public final Object element() {
        if (!isEmpty()) {
            return peek();
        }
        a66.k("queue is empty");
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new i(this);
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        if (isEmpty()) {
            return null;
        }
        return this.x[this.y];
    }

    @Override // java.util.Queue
    public final Object poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    @Override // java.util.Queue
    public final Object remove() {
        if (isEmpty()) {
            a66.k("queue is empty");
            return null;
        }
        int i = this.y;
        Object[] objArr = this.x;
        Object obj = objArr[i];
        if (obj != null) {
            int i2 = i + 1;
            this.y = i2;
            objArr[i] = null;
            if (i2 >= this.B) {
                this.y = 0;
            }
            this.A = false;
        }
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = this.z;
        int i2 = this.y;
        int i3 = this.B;
        if (i < i2) {
            return (i3 - i2) + i;
        }
        if (i != i2) {
            return i - i2;
        }
        if (this.A) {
            return i3;
        }
        return 0;
    }
}
