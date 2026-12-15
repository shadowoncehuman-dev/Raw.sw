package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tk implements Collection, Set, pi3, yi3 {
    public int[] x;
    public Object[] y;
    public int z;

    public tk(int i) {
        this.x = u53.c;
        this.y = u53.e;
        if (i > 0) {
            this.x = new int[i];
            this.y = new Object[i];
        }
    }

    public final Object a(int i) {
        int i2 = this.z;
        Object[] objArr = this.y;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.x;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                zk.S(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.y;
                zk.T(i, i4, i2, objArr2, objArr2);
            }
            this.y[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.x = iArr2;
            this.y = new Object[i5];
            if (i > 0) {
                zk.W(i, 6, iArr, iArr2);
                zk.V(0, i, 6, objArr, this.y);
            }
            if (i < i3) {
                int i6 = i + 1;
                zk.S(i, i6, i2, iArr, this.x);
                zk.T(i, i6, i2, objArr, this.y);
            }
        }
        if (i2 != this.z) {
            throw new ConcurrentModificationException();
        }
        this.z = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iO;
        int i2 = this.z;
        if (obj == null) {
            iO = ve2.o(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iO = ve2.o(this, obj, iHashCode);
        }
        if (iO >= 0) {
            return false;
        }
        int i3 = ~iO;
        int[] iArr = this.x;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.y;
            int[] iArr2 = new int[i4];
            this.x = iArr2;
            this.y = new Object[i4];
            if (i2 != this.z) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                zk.W(iArr.length, 6, iArr, iArr2);
                zk.V(0, objArr.length, 6, objArr, this.y);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.x;
            int i5 = i3 + 1;
            zk.S(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.y;
            zk.T(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.z;
        if (i2 == i6) {
            int[] iArr4 = this.x;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.y[i3] = obj;
                this.z = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.z;
        int i = this.z;
        int[] iArr = this.x;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.y;
            int[] iArr2 = new int[size];
            this.x = iArr2;
            this.y = new Object[size];
            if (i > 0) {
                zk.W(i, 6, iArr, iArr2);
                zk.V(0, this.z, 6, objArr, this.y);
            }
        }
        if (this.z != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.z != 0) {
            this.x = u53.c;
            this.y = u53.e;
            this.z = 0;
        }
        if (this.z != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? ve2.o(this, null, 0) : ve2.o(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.z != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.z;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.y[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.x;
        int i = this.z;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.z <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new jk(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iO = obj == null ? ve2.o(this, null, 0) : ve2.o(this, obj, obj.hashCode());
        if (iO < 0) {
            return false;
        }
        a(iO);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.z - 1; -1 < i; i--) {
            if (!gl0.w0(collection, this.y[i])) {
                a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.z;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i = this.z;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        zk.T(0, 0, this.z, this.y, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.z * 14);
        sb.append('{');
        int i = this.z;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.y[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return zk.Y(this.y, 0, this.z);
    }
}
