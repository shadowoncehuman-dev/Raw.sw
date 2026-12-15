package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qr6 extends AbstractMap {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public volatile ik B;
    public final int x;
    public List y = Collections.EMPTY_LIST;
    public Map z = Collections.EMPTY_MAP;

    public qr6(int i) {
        this.x = i;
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
        int size = this.y.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((tr6) this.y.get(i3)).x);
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
            int iCompareTo2 = comparable.compareTo(((tr6) this.y.get(i4)).x);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((tr6) this.y.get(i3)).x);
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
        if (this.A) {
            p70.b();
        }
    }

    public final Iterable c() {
        return this.z.isEmpty() ? g07.d : this.z.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.y.isEmpty()) {
            this.y.clear();
        }
        if (this.z.isEmpty()) {
            return;
        }
        this.z.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.z.containsKey(comparable);
    }

    public final SortedMap d() {
        b();
        if (this.z.isEmpty() && !(this.z instanceof TreeMap)) {
            this.z = new TreeMap();
        }
        return (SortedMap) this.z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((tr6) this.y.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.y.isEmpty();
        int i = this.x;
        if (zIsEmpty && !(this.y instanceof ArrayList)) {
            this.y = new ArrayList(i);
        }
        int i2 = -(iA + 1);
        if (i2 >= i) {
            return d().put(comparable, obj);
        }
        if (this.y.size() == i) {
            tr6 tr6Var = (tr6) this.y.remove(i - 1);
            d().put(tr6Var.x, tr6Var.y);
        }
        this.y.add(i2, new tr6(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.B == null) {
            this.B = new ik(1, this);
        }
        return this.B;
    }

    public final Object f(int i) {
        b();
        Object obj = ((tr6) this.y.remove(i)).y;
        if (!this.z.isEmpty()) {
            Iterator it = d().entrySet().iterator();
            List list = this.y;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new tr6(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((tr6) this.y.get(iA)).y : this.z.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return f(iA);
        }
        if (this.z.isEmpty()) {
            return null;
        }
        return this.z.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.z.size() + this.y.size();
    }
}
