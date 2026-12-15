package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qt3 extends re7 implements ListIterator {
    public final /* synthetic */ int y;
    public final /* synthetic */ AbstractList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qt3(AbstractList abstractList, ListIterator listIterator, int i) {
        super(listIterator);
        this.y = i;
        this.z = abstractList;
    }

    public final Object a(Object obj) {
        int i = this.y;
        AbstractList abstractList = this.z;
        switch (i) {
            case 0:
                return ((rt3) abstractList).y.apply(obj);
            default:
                return ((st3) abstractList).y.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) ((re7) this).x).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) ((re7) this).x).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) ((re7) this).x).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) ((re7) this).x).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
