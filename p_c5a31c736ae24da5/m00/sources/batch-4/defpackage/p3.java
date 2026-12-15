package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p3 extends AbstractCollection implements List {
    public final Collection A;
    public final /* synthetic */ uh4 B;
    public final /* synthetic */ uh4 C;
    public final Object x;
    public Collection y;
    public final p3 z;

    public p3(uh4 uh4Var, Object obj, List list, p3 p3Var) {
        this.C = uh4Var;
        this.B = uh4Var;
        this.x = obj;
        this.y = list;
        this.z = p3Var;
        this.A = p3Var == null ? null : p3Var.y;
    }

    public final void a() {
        p3 p3Var = this.z;
        if (p3Var != null) {
            p3Var.a();
        } else {
            this.B.B.put(this.x, this.y);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.y.isEmpty();
        boolean zAdd = this.y.add(obj);
        if (zAdd) {
            this.B.C++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.y).addAll(i, collection);
        if (zAddAll) {
            this.C.C += this.y.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        p3 p3Var = this.z;
        if (p3Var != null) {
            p3Var.b();
            if (p3Var.y != this.A) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.y.isEmpty() || (collection = (Collection) this.B.B.get(this.x)) == null) {
                return;
            }
            this.y = collection;
        }
    }

    public final void c() {
        p3 p3Var = this.z;
        if (p3Var != null) {
            p3Var.c();
        } else if (this.y.isEmpty()) {
            this.B.B.remove(this.x);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.y.clear();
        this.B.C -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.y.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.y.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.y.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        return ((List) this.y).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.y.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.y).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new g3(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.y).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new o3(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.y.remove(obj);
        if (zRemove) {
            this.B.C--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.y.removeAll(collection);
        if (zRemoveAll) {
            this.B.C += this.y.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.y.retainAll(collection);
        if (zRetainAll) {
            this.B.C += this.y.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        b();
        return ((List) this.y).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.y.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        b();
        List listSubList = ((List) this.y).subList(i, i2);
        p3 p3Var = this.z;
        if (p3Var == null) {
            p3Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        uh4 uh4Var = this.C;
        Object obj = this.x;
        return z ? new l3(uh4Var, obj, listSubList, p3Var) : new p3(uh4Var, obj, listSubList, p3Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.y.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        return new o3(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        Object objRemove = ((List) this.y).remove(i);
        this.C.C--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        boolean zIsEmpty = this.y.isEmpty();
        ((List) this.y).add(i, obj);
        this.C.C++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.y.addAll(collection);
        if (zAddAll) {
            this.B.C += this.y.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }
}
