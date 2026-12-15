package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kl6 extends jl6 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.x).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.x.iterator();
        it.getClass();
        s95 s95Var = this.y;
        s95Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (s95Var.apply(next)) {
                return next;
            }
        }
        of7.c();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new kl6(((SortedSet) this.x).headSet(obj), this.y);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.x;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.y.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new kl6(((SortedSet) this.x).subSet(obj, obj2), this.y);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new kl6(((SortedSet) this.x).tailSet(obj), this.y);
    }
}
