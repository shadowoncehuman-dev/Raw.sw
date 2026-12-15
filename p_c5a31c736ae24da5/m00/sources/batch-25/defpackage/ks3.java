package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ks3 implements ListIterator, ni3 {
    public int A;
    public final w3 B;
    public int y;
    public final /* synthetic */ int x = 0;
    public int z = -1;

    public ks3(ms3 ms3Var, int i) {
        this.B = ms3Var;
        this.y = i;
        this.A = ((AbstractList) ms3Var).modCount;
    }

    public void a() {
        if (((AbstractList) ((ls3) this.B).B).modCount != this.A) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.x;
        w3 w3Var = this.B;
        switch (i) {
            case 0:
                a();
                ls3 ls3Var = (ls3) w3Var;
                int i2 = this.y;
                this.y = i2 + 1;
                ls3Var.add(i2, obj);
                this.z = -1;
                this.A = ((AbstractList) ls3Var).modCount;
                break;
            default:
                b();
                ms3 ms3Var = (ms3) w3Var;
                int i3 = this.y;
                this.y = i3 + 1;
                ms3Var.add(i3, obj);
                this.z = -1;
                this.A = ((AbstractList) ms3Var).modCount;
                break;
        }
    }

    public void b() {
        if (((AbstractList) ((ms3) this.B)).modCount != this.A) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        w3 w3Var = this.B;
        switch (i) {
            case 0:
                return this.y < ((ls3) w3Var).z;
            default:
                return this.y < ((ms3) w3Var).y;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.x) {
            case 0:
                return this.y > 0;
            default:
                return this.y > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.x;
        w3 w3Var = this.B;
        switch (i) {
            case 0:
                a();
                int i2 = this.y;
                ls3 ls3Var = (ls3) w3Var;
                if (i2 >= ls3Var.z) {
                    of7.c();
                    return null;
                }
                this.y = i2 + 1;
                this.z = i2;
                return ls3Var.x[ls3Var.y + i2];
            default:
                b();
                int i3 = this.y;
                ms3 ms3Var = (ms3) w3Var;
                if (i3 >= ms3Var.y) {
                    of7.c();
                    return null;
                }
                this.y = i3 + 1;
                this.z = i3;
                return ms3Var.x[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.x;
        w3 w3Var = this.B;
        switch (i) {
            case 0:
                a();
                int i2 = this.y;
                if (i2 <= 0) {
                    of7.c();
                    return null;
                }
                int i3 = i2 - 1;
                this.y = i3;
                this.z = i3;
                ls3 ls3Var = (ls3) w3Var;
                return ls3Var.x[ls3Var.y + i3];
            default:
                b();
                int i4 = this.y;
                if (i4 <= 0) {
                    of7.c();
                    return null;
                }
                int i5 = i4 - 1;
                this.y = i5;
                this.z = i5;
                return ((ms3) w3Var).x[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.x) {
            case 0:
                i = this.y;
                break;
            default:
                i = this.y;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.x;
        w3 w3Var = this.B;
        switch (i) {
            case 0:
                ls3 ls3Var = (ls3) w3Var;
                a();
                int i2 = this.z;
                if (i2 == -1) {
                    a66.m("Call next() or previous() before removing element from the iterator.");
                } else {
                    ls3Var.b(i2);
                    this.y = this.z;
                    this.z = -1;
                    this.A = ((AbstractList) ls3Var).modCount;
                }
                break;
            default:
                ms3 ms3Var = (ms3) w3Var;
                b();
                int i3 = this.z;
                if (i3 == -1) {
                    a66.m("Call next() or previous() before removing element from the iterator.");
                } else {
                    ms3Var.b(i3);
                    this.y = this.z;
                    this.z = -1;
                    this.A = ((AbstractList) ms3Var).modCount;
                }
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.x;
        w3 w3Var = this.B;
        switch (i) {
            case 0:
                a();
                int i2 = this.z;
                if (i2 == -1) {
                    a66.m("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((ls3) w3Var).set(i2, obj);
                }
                break;
            default:
                b();
                int i3 = this.z;
                if (i3 == -1) {
                    a66.m("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((ms3) w3Var).set(i3, obj);
                }
                break;
        }
    }

    public ks3(ls3 ls3Var, int i) {
        this.B = ls3Var;
        this.y = i;
        this.A = ((AbstractList) ls3Var).modCount;
    }
}
