package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mk implements Collection {
    public final /* synthetic */ ok x;

    public mk(ok okVar) {
        this.x = okVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.x.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.x.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.x.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new jk(this.x, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        ok okVar = this.x;
        int iA = okVar.a(obj);
        if (iA < 0) {
            return false;
        }
        okVar.h(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        ok okVar = this.x;
        int i = ((np6) okVar).z;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(okVar.j(i2))) {
                okVar.h(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        ok okVar = this.x;
        int i = ((np6) okVar).z;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(okVar.j(i2))) {
                okVar.h(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return ((np6) this.x).z;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ok okVar = this.x;
        int i = ((np6) okVar).z;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = okVar.j(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        ok okVar = this.x;
        int i = ((np6) okVar).z;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = okVar.j(i2);
        }
        return objArr;
    }
}
