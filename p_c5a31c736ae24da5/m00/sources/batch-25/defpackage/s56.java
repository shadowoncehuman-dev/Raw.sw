package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s56 implements ListIterator, ni3 {
    public final /* synthetic */ int x = 1;
    public final ListIterator y;
    public final /* synthetic */ Object z;

    public s56(g24 g24Var, int i) {
        this.z = g24Var;
        this.y = ((List) g24Var.y).listIterator(gl0.s0(i, g24Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.x) {
            case 0:
                ListIterator listIterator = this.y;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        int i = this.x;
        ListIterator listIterator = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                iPreviousIndex = listIterator.previousIndex();
                size = ((t56) obj).size();
                break;
            default:
                iPreviousIndex = listIterator.previousIndex();
                size = ((g24) obj).size();
                break;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.x) {
            case 0:
                break;
        }
        return this.y.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        int i = this.x;
        ListIterator listIterator = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                iNextIndex = listIterator.nextIndex();
                size = ((t56) obj).size();
                break;
            default:
                iNextIndex = listIterator.nextIndex();
                size = ((g24) obj).size();
                break;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                this.y.remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.x) {
            case 0:
                this.y.set(obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public s56(t56 t56Var, int i) {
        this.z = t56Var;
        this.y = t56Var.x.listIterator(gl0.s0(i, t56Var));
    }
}
