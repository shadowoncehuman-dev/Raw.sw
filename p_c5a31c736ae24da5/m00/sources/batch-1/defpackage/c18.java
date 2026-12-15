package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c18 implements Set, yi3 {
    public final HashSet x = new HashSet();
    public final ReferenceQueue y = new ReferenceQueue();

    public final void a() {
        while (true) {
            Reference referencePoll = this.y.poll();
            b18 b18Var = referencePoll instanceof b18 ? (b18) referencePoll : null;
            if (b18Var == null) {
                return;
            }
            HashSet hashSet = this.x;
            yh7.e(hashSet);
            hashSet.remove(b18Var);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        a();
        return this.x.add(new b18(obj, this.y));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (add(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.x.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.x.contains(new b18(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.x.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        a();
        Iterator it = this.x.iterator();
        it.getClass();
        return new zr6(it);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        boolean zRemove = this.x.remove(new b18(obj));
        a();
        return zRemove;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this) {
            if (!collection.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return removeAll(gl0.f1(arrayList));
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.x.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return tn2.E(this, objArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return tn2.D(this);
    }
}
