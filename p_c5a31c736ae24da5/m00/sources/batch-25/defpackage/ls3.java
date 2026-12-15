package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ls3 extends w3 implements RandomAccess, Serializable {
    public final ls3 A;
    public final ms3 B;
    public Object[] x;
    public final int y;
    public int z;

    public ls3(Object[] objArr, int i, int i2, ls3 ls3Var, ms3 ms3Var) {
        objArr.getClass();
        ms3Var.getClass();
        this.x = objArr;
        this.y = i;
        this.z = i2;
        this.A = ls3Var;
        this.B = ms3Var;
        ((AbstractList) this).modCount = ((AbstractList) ms3Var).modCount;
    }

    @Override // defpackage.w3
    public final int a() {
        g();
        return this.z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        h();
        g();
        int i2 = this.z;
        if (i < 0 || i > i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
        } else {
            f(this.y + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        h();
        g();
        int i2 = this.z;
        if (i < 0 || i > i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return false;
        }
        int size = collection.size();
        d(this.y + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.w3
    public final Object b(int i) {
        h();
        g();
        int i2 = this.z;
        if (i >= 0 && i < i2) {
            return i(this.y + i);
        }
        jf4.k(bv0.f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        g();
        j(this.y, this.z);
    }

    public final void d(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        ms3 ms3Var = this.B;
        ls3 ls3Var = this.A;
        if (ls3Var != null) {
            ls3Var.d(i, collection, i2);
        } else {
            ms3 ms3Var2 = ms3.A;
            ms3Var.d(i, collection, i2);
        }
        this.x = ms3Var.x;
        this.z += i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        g();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.x;
            int i = this.z;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (t73.d(objArr[this.y + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Object obj) {
        ((AbstractList) this).modCount++;
        ms3 ms3Var = this.B;
        ls3 ls3Var = this.A;
        if (ls3Var != null) {
            ls3Var.f(i, obj);
        } else {
            ms3 ms3Var2 = ms3.A;
            ms3Var.f(i, obj);
        }
        this.x = ms3Var.x;
        this.z++;
    }

    public final void g() {
        if (((AbstractList) this.B).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        g();
        int i2 = this.z;
        if (i >= 0 && i < i2) {
            return this.x[this.y + i];
        }
        jf4.k(bv0.f("index: ", i, i2, ", size: "));
        return null;
    }

    public final void h() {
        if (this.B.z) {
            p70.b();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        g();
        Object[] objArr = this.x;
        int i = this.z;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.y + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final Object i(int i) {
        Object objI;
        ((AbstractList) this).modCount++;
        ls3 ls3Var = this.A;
        if (ls3Var != null) {
            objI = ls3Var.i(i);
        } else {
            ms3 ms3Var = ms3.A;
            objI = this.B.i(i);
        }
        this.z--;
        return objI;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        g();
        for (int i = 0; i < this.z; i++) {
            if (t73.d(this.x[this.y + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        g();
        return this.z == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        ls3 ls3Var = this.A;
        if (ls3Var != null) {
            ls3Var.j(i, i2);
        } else {
            ms3 ms3Var = ms3.A;
            this.B.j(i, i2);
        }
        this.z -= i2;
    }

    public final int k(int i, int i2, Collection collection, boolean z) {
        int iK;
        ls3 ls3Var = this.A;
        if (ls3Var != null) {
            iK = ls3Var.k(i, i2, collection, z);
        } else {
            ms3 ms3Var = ms3.A;
            iK = this.B.k(i, i2, collection, z);
        }
        if (iK > 0) {
            ((AbstractList) this).modCount++;
        }
        this.z -= iK;
        return iK;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        g();
        for (int i = this.z - 1; i >= 0; i--) {
            if (t73.d(this.x[this.y + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        g();
        int i2 = this.z;
        if (i >= 0 && i <= i2) {
            return new ks3(this, i);
        }
        jf4.k(bv0.f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        h();
        g();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        h();
        g();
        return k(this.y, this.z, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        h();
        g();
        return k(this.y, this.z, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        g();
        int i2 = this.z;
        if (i < 0 || i >= i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return null;
        }
        Object[] objArr = this.x;
        int i3 = this.y;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        g07.e(i, i2, this.z);
        return new ls3(this.x, this.y + i, i2 - i, this, this.B);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        g();
        int length = objArr.length;
        int i = this.z;
        Object[] objArr2 = this.x;
        int i2 = this.y;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        zk.T(0, i2, i + i2, objArr2, objArr);
        int i3 = this.z;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        g();
        return j93.b(this.x, this.y, this.z, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        g();
        f(this.y + this.z, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        g();
        Object[] objArr = this.x;
        int i = this.z;
        int i2 = this.y;
        return zk.Y(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        h();
        g();
        int size = collection.size();
        d(this.y + this.z, collection, size);
        return size > 0;
    }
}
