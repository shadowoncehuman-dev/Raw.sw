package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rr6 extends AbstractMap {
    public static final /* synthetic */ int C = 0;
    public volatile ik A;
    public Map B;
    public List x;
    public Map y;
    public boolean z;

    public static rr6 f() {
        rr6 rr6Var = new rr6();
        rr6Var.x = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        rr6Var.y = map;
        rr6Var.B = map;
        return rr6Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024 */
    /* JADX WARN: Code duplicated, block: B:17:0x003e */
    /* JADX WARN: Code duplicated, block: B:21:0x003c */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.x.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((ur6) this.x.get(i3)).x);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((ur6) this.x.get(i4)).x);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((ur6) this.x.get(i3)).x);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.z) {
            p70.b();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.x.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.x.isEmpty()) {
            this.x.clear();
        }
        if (this.y.isEmpty()) {
            return;
        }
        this.y.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.y.containsKey(comparable);
    }

    public final Set d() {
        return this.y.isEmpty() ? Collections.EMPTY_SET : this.y.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.y.isEmpty() && !(this.y instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.y = treeMap;
            this.B = treeMap.descendingMap();
        }
        return (SortedMap) this.y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.A == null) {
            this.A = new ik(2, this);
        }
        return this.A;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr6)) {
            return super.equals(obj);
        }
        rr6 rr6Var = (rr6) obj;
        int size = size();
        if (size == rr6Var.size()) {
            int size2 = this.x.size();
            if (size2 != rr6Var.x.size()) {
                return ((AbstractSet) entrySet()).equals(rr6Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(rr6Var.c(i))) {
                }
            }
            if (size2 != size) {
                return this.y.equals(rr6Var.y);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((ur6) this.x.get(iA)).setValue(obj);
        }
        b();
        if (this.x.isEmpty() && !(this.x instanceof ArrayList)) {
            this.x = new ArrayList(16);
        }
        int i = -(iA + 1);
        if (i >= 16) {
            return e().put(comparable, obj);
        }
        if (this.x.size() == 16) {
            ur6 ur6Var = (ur6) this.x.remove(15);
            e().put(ur6Var.x, ur6Var.y);
        }
        this.x.add(i, new ur6(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((ur6) this.x.get(iA)).y : this.y.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object obj = ((ur6) this.x.remove(i)).y;
        if (!this.y.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.x;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new ur6(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.x.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((ur6) this.x.get(i)).hashCode();
        }
        return this.y.size() > 0 ? this.y.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.y.isEmpty()) {
            return null;
        }
        return this.y.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.y.size() + this.x.size();
    }
}
