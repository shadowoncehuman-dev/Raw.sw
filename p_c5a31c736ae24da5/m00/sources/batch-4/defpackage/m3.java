package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m3 extends h3 implements SortedMap {
    public SortedSet B;
    public final /* synthetic */ uh4 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(uh4 uh4Var, SortedMap sortedMap) {
        super(uh4Var, sortedMap);
        this.C = uh4Var;
    }

    public SortedSet b() {
        return new n3(this.C, d());
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public SortedSet keySet() {
        SortedSet sortedSet = this.B;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.B = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) ((h3) this).z;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new m3(this.C, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new m3(this.C, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new m3(this.C, d().tailMap(obj));
    }
}
