package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hm7 extends AbstractList implements RandomAccess, dq3 {
    public final cq3 x;

    public hm7(cq3 cq3Var) {
        this.x = cq3Var;
    }

    @Override // defpackage.dq3
    public final List B() {
        return Collections.unmodifiableList(this.x.x);
    }

    @Override // defpackage.dq3
    public final w80 K(int i) {
        return this.x.K(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.x.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        gm7 gm7Var = new gm7();
        gm7Var.y = this.x.iterator();
        return gm7Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        fm7 fm7Var = new fm7();
        fm7Var.x = this.x.listIterator(i);
        return fm7Var;
    }

    @Override // defpackage.dq3
    public final void m0(tt3 tt3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.x.size();
    }

    @Override // defpackage.dq3
    public final hm7 Z() {
        return this;
    }
}
