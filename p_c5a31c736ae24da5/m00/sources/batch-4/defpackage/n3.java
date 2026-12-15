package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class n3 extends i3 implements SortedSet {
    public final /* synthetic */ uh4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(uh4 uh4Var, SortedMap sortedMap) {
        super(uh4Var, sortedMap);
        this.z = uh4Var;
    }

    public SortedMap a() {
        return (SortedMap) ((i3) this).x;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new n3(this.z, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new n3(this.z, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new n3(this.z, a().tailMap(obj));
    }
}
