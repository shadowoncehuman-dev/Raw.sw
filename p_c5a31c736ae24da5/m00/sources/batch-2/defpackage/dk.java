package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dk extends w3 {
    public static final Object[] A = new Object[0];
    public int x;
    public Object[] y = A;
    public int z;

    public final int a() {
        return this.z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.z;
        if (i < 0 || i > i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        j();
        d(this.z + 1);
        int i3 = i(this.x + i);
        int i4 = this.z;
        if (i < ((i4 + 1) >> 1)) {
            if (i3 == 0) {
                Object[] objArr = this.y;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = i3 - 1;
            }
            int length2 = this.x;
            if (length2 == 0) {
                Object[] objArr2 = this.y;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i5 = length2 - 1;
            int i6 = this.x;
            Object[] objArr3 = this.y;
            if (length >= i6) {
                objArr3[i5] = objArr3[i6];
                zk.T(i6, i6 + 1, length + 1, objArr3, objArr3);
            } else {
                zk.T(i6 - 1, i6, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.y;
                objArr4[objArr4.length - 1] = objArr4[0];
                zk.T(0, 1, length + 1, objArr4, objArr4);
            }
            this.y[length] = obj;
            this.x = i5;
        } else {
            int i7 = i(i4 + this.x);
            Object[] objArr5 = this.y;
            if (i3 < i7) {
                zk.T(i3 + 1, i3, i7, objArr5, objArr5);
            } else {
                zk.T(1, 0, i7, objArr5, objArr5);
                Object[] objArr6 = this.y;
                objArr6[0] = objArr6[objArr6.length - 1];
                zk.T(i3 + 1, i3, objArr6.length - 1, objArr6, objArr6);
            }
            this.y[i3] = obj;
        }
        this.z++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.z;
        if (i < 0 || i > i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.z) {
            return addAll(collection);
        }
        j();
        d(collection.size() + this.z);
        int i3 = i(this.z + this.x);
        int i4 = i(this.x + i);
        int size = collection.size();
        if (i >= ((this.z + 1) >> 1)) {
            int i5 = i4 + size;
            Object[] objArr = this.y;
            if (i4 < i3) {
                int i6 = size + i3;
                if (i6 <= objArr.length) {
                    zk.T(i5, i4, i3, objArr, objArr);
                } else if (i5 >= objArr.length) {
                    zk.T(i5 - objArr.length, i4, i3, objArr, objArr);
                } else {
                    int length = i3 - (i6 - objArr.length);
                    zk.T(0, length, i3, objArr, objArr);
                    Object[] objArr2 = this.y;
                    zk.T(i5, i4, length, objArr2, objArr2);
                }
            } else {
                zk.T(size, 0, i3, objArr, objArr);
                Object[] objArr3 = this.y;
                if (i5 >= objArr3.length) {
                    zk.T(i5 - objArr3.length, i4, objArr3.length, objArr3, objArr3);
                } else {
                    zk.T(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.y;
                    zk.T(i5, i4, objArr4.length - size, objArr4, objArr4);
                }
            }
            c(i4, collection);
            return true;
        }
        int i7 = this.x;
        int length2 = i7 - size;
        Object[] objArr5 = this.y;
        if (i4 < i7) {
            zk.T(length2, i7, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.y;
            if (size >= i4) {
                zk.T(objArr6.length - size, 0, i4, objArr6, objArr6);
            } else {
                zk.T(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.y;
                zk.T(0, size, i4, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            zk.T(length2, i7, i4, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i8 = i4 - i7;
            int length3 = objArr5.length - length2;
            if (length3 >= i8) {
                zk.T(length2, i7, i4, objArr5, objArr5);
            } else {
                zk.T(length2, i7, i7 + length3, objArr5, objArr5);
                Object[] objArr8 = this.y;
                zk.T(0, this.x + length3, i4, objArr8, objArr8);
            }
        }
        this.x = length2;
        c(g(i4 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        j();
        d(this.z + 1);
        int length = this.x;
        if (length == 0) {
            Object[] objArr = this.y;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.x = i;
        this.y[i] = obj;
        this.z++;
    }

    public final void addLast(Object obj) {
        j();
        d(a() + 1);
        this.y[i(a() + this.x)] = obj;
        this.z = a() + 1;
    }

    public final Object b(int i) {
        int i2 = this.z;
        if (i < 0 || i >= i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return null;
        }
        if (i == a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        j();
        int i3 = i(this.x + i);
        Object[] objArr = this.y;
        Object obj = objArr[i3];
        int i4 = this.z >> 1;
        int i5 = this.x;
        if (i < i4) {
            if (i3 >= i5) {
                zk.T(i5 + 1, i5, i3, objArr, objArr);
            } else {
                zk.T(1, 0, i3, objArr, objArr);
                Object[] objArr2 = this.y;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.x;
                zk.T(i6 + 1, i6, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.y;
            int i7 = this.x;
            objArr3[i7] = null;
            this.x = f(i7);
        } else {
            int i8 = i((a() - 1) + i5);
            Object[] objArr4 = this.y;
            if (i3 <= i8) {
                zk.T(i3, i3 + 1, i8 + 1, objArr4, objArr4);
            } else {
                zk.T(i3, i3 + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.y;
                objArr5[objArr5.length - 1] = objArr5[0];
                zk.T(0, 1, i8 + 1, objArr5, objArr5);
            }
            this.y[i8] = null;
        }
        this.z--;
        return obj;
    }

    public final void c(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.y.length;
        while (i < length && it.hasNext()) {
            this.y[i] = it.next();
            i++;
        }
        int i2 = this.x;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.y[i3] = it.next();
        }
        this.z = collection.size() + this.z;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            j();
            h(this.x, i(a() + this.x));
        }
        this.x = 0;
        this.z = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        if (i < 0) {
            a66.m("Deque is too big.");
            return;
        }
        Object[] objArr = this.y;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == A) {
            if (i < 10) {
                i = 10;
            }
            this.y = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        zk.T(0, this.x, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.y;
        int length2 = objArr3.length;
        int i3 = this.x;
        zk.T(length2 - i3, 0, i3, objArr3, objArr2);
        this.x = 0;
        this.y = objArr2;
    }

    public final int f(int i) {
        Object[] objArr = this.y;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int g(int i) {
        return i < 0 ? i + this.y.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iA = a();
        if (i >= 0 && i < iA) {
            return this.y[i(this.x + i)];
        }
        jf4.k(bv0.f("index: ", i, iA, ", size: "));
        return null;
    }

    public final void h(int i, int i2) {
        Object[] objArr = this.y;
        if (i < i2) {
            zk.Z(objArr, null, i, i2);
        } else {
            zk.Z(objArr, null, i, objArr.length);
            zk.Z(this.y, null, 0, i2);
        }
    }

    public final int i(int i) {
        Object[] objArr = this.y;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int i2 = i(a() + this.x);
        int length = this.x;
        if (length < i2) {
            while (true) {
                if (length >= i2) {
                    return -1;
                }
                if (t73.d(obj, this.y[length])) {
                    i = this.x;
                    break;
                }
                length++;
            }
        } else {
            if (length < i2) {
                return -1;
            }
            int length2 = this.y.length;
            while (length < length2) {
                if (t73.d(obj, this.y[length])) {
                    i = this.x;
                } else {
                    length++;
                }
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    return -1;
                }
                if (t73.d(obj, this.y[i3])) {
                    length = i3 + this.y.length;
                    i = this.x;
                    break;
                }
                i3++;
            }
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final void j() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int i2 = i(this.z + this.x);
        int i3 = this.x;
        if (i3 < i2) {
            length = i2 - 1;
            if (i3 <= length) {
                while (!t73.d(obj, this.y[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i = this.x;
                return length - i;
            }
            return -1;
        }
        if (i3 > i2) {
            do {
                i2--;
                objArr = this.y;
                if (-1 >= i2) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i4 = this.x;
                    if (i4 <= length) {
                        while (!t73.d(obj, this.y[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i = this.x;
                    }
                }
                return length - i;
            } while (!t73.d(obj, objArr[i2]));
            length = i2 + this.y.length;
            i = this.x;
            return length - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.y.length != 0) {
            int i2 = i(a() + this.x);
            int i3 = this.x;
            if (i3 < i2) {
                i = i3;
                while (true) {
                    objArr = this.y;
                    if (i3 >= i2) {
                        break;
                    }
                    Object obj = objArr[i3];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.y[i] = obj;
                        i++;
                    }
                    i3++;
                }
                zk.Z(objArr, null, i, i2);
            } else {
                int length = this.y.length;
                boolean z2 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.y;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.y[i4] = obj2;
                        i4++;
                    }
                    i3++;
                }
                i = i(i4);
                for (int i5 = 0; i5 < i2; i5++) {
                    Object[] objArr3 = this.y;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.y[i] = obj3;
                        i = f(i);
                    }
                }
                z = z2;
            }
            if (z) {
                j();
                this.z = g(i - this.x);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            a66.k("ArrayDeque is empty.");
            return null;
        }
        j();
        Object[] objArr = this.y;
        int i = this.x;
        Object obj = objArr[i];
        objArr[i] = null;
        this.x = f(i);
        this.z = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            a66.k("ArrayDeque is empty.");
            return null;
        }
        j();
        int i = i((size() - 1) + this.x);
        Object[] objArr = this.y;
        Object obj = objArr[i];
        objArr[i] = null;
        this.z = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        g07.e(i, i2, this.z);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.z) {
            clear();
            return;
        }
        if (i3 == 1) {
            b(i);
            return;
        }
        j();
        int i4 = this.z - i2;
        int i5 = this.x;
        if (i < i4) {
            int i6 = i((i - 1) + i5);
            int i7 = i(this.x + (i2 - 1));
            while (i > 0) {
                int i8 = i6 + 1;
                int iMin = Math.min(i, Math.min(i8, i7 + 1));
                Object[] objArr = this.y;
                int i9 = i7 - iMin;
                int i10 = i6 - iMin;
                zk.T(i9 + 1, i10 + 1, i8, objArr, objArr);
                i6 = g(i10);
                i7 = g(i9);
                i -= iMin;
            }
            int i11 = i(this.x + i3);
            h(this.x, i11);
            this.x = i11;
        } else {
            int i12 = i(i5 + i2);
            int i13 = i(this.x + i);
            int i14 = this.z;
            while (true) {
                i14 -= i2;
                if (i14 <= 0) {
                    break;
                }
                Object[] objArr2 = this.y;
                i2 = Math.min(i14, Math.min(objArr2.length - i12, objArr2.length - i13));
                Object[] objArr3 = this.y;
                int i15 = i12 + i2;
                zk.T(i13, i12, i15, objArr3, objArr3);
                i12 = i(i15);
                i13 = i(i13 + i2);
            }
            int i16 = i(this.z + this.x);
            h(g(i16 - i3), i16);
        }
        this.z -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int i;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.y.length != 0) {
            int i2 = i(a() + this.x);
            int i3 = this.x;
            if (i3 < i2) {
                i = i3;
                while (true) {
                    objArr = this.y;
                    if (i3 >= i2) {
                        break;
                    }
                    Object obj = objArr[i3];
                    if (collection.contains(obj)) {
                        this.y[i] = obj;
                        i++;
                    } else {
                        z = true;
                    }
                    i3++;
                }
                zk.Z(objArr, null, i, i2);
            } else {
                int length = this.y.length;
                boolean z2 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.y;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        this.y[i4] = obj2;
                        i4++;
                    } else {
                        z2 = true;
                    }
                    i3++;
                }
                i = i(i4);
                for (int i5 = 0; i5 < i2; i5++) {
                    Object[] objArr3 = this.y;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        this.y[i] = obj3;
                        i = f(i);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                j();
                this.z = g(i - this.x);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iA = a();
        if (i < 0 || i >= iA) {
            jf4.k(bv0.f("index: ", i, iA, ", size: "));
            return null;
        }
        int i2 = i(this.x + i);
        Object[] objArr = this.y;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.z;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int i2 = i(this.z + this.x);
        int i3 = this.x;
        if (i3 < i2) {
            zk.V(i3, i2, 2, this.y, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.y;
            zk.T(0, this.x, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.y;
            zk.T(objArr3.length - this.x, 0, i2, objArr3, objArr);
        }
        int i4 = this.z;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        j();
        d(collection.size() + a());
        c(i(a() + this.x), collection);
        return true;
    }
}
