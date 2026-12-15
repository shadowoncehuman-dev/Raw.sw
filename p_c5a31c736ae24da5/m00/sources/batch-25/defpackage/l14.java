package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l14 extends x3 {
    public final /* synthetic */ int x;
    public final k14 y;

    public /* synthetic */ l14(k14 k14Var, int i) {
        this.x = i;
        this.y = k14Var;
    }

    public final int a() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y.F;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.x) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.x;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.x) {
            case 0:
                this.y.clear();
                break;
            default:
                this.y.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.x;
        k14 k14Var = this.y;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                k14Var.getClass();
                int iH = k14Var.h(entry.getKey());
                if (iH < 0) {
                    return false;
                }
                Object[] objArr = k14Var.y;
                objArr.getClass();
                return t73.d(objArr[iH], entry.getValue());
            default:
                return k14Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.x) {
            case 0:
                collection.getClass();
                return this.y.f(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.x;
        k14 k14Var = this.y;
        switch (i) {
            case 0:
                k14Var.getClass();
                return new h14(k14Var, 0);
            default:
                k14Var.getClass();
                return new h14(k14Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.x;
        k14 k14Var = this.y;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    k14Var.getClass();
                    k14Var.c();
                    int iH = k14Var.h(entry.getKey());
                    if (iH >= 0) {
                        Object[] objArr = k14Var.y;
                        objArr.getClass();
                        if (t73.d(objArr[iH], entry.getValue())) {
                            k14Var.l(iH);
                            return true;
                        }
                    }
                }
                return false;
            default:
                k14Var.c();
                int iH2 = k14Var.h(obj);
                if (iH2 < 0) {
                    return false;
                }
                k14Var.l(iH2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.x;
        k14 k14Var = this.y;
        collection.getClass();
        switch (i) {
            case 0:
                k14Var.c();
                break;
            default:
                k14Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.x;
        k14 k14Var = this.y;
        collection.getClass();
        switch (i) {
            case 0:
                k14Var.c();
                break;
            default:
                k14Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
