package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r73 implements Collection, pi3 {
    public final boolean x;
    public q73 y;
    public final LinkedHashMap z = new LinkedHashMap();

    public r73(boolean z) {
        this.x = z;
    }

    public static q73 b(q73 q73Var) {
        o(q73Var);
        r(q73Var);
        int iC = c(q73Var);
        if (iC > 1) {
            if (c(q73Var.e) < 0) {
                q73 q73Var2 = q73Var.e;
                if (q73Var2 == null) {
                    p70.s("[IntervalTree] node.left must not be null when performing left rotation around it");
                    return null;
                }
                q73Var.e = m(q73Var2);
            }
            return n(q73Var);
        }
        if (iC >= -1) {
            return q73Var;
        }
        if (c(q73Var.f) > 0) {
            q73 q73Var3 = q73Var.f;
            if (q73Var3 == null) {
                p70.s("[IntervalTree] node.right must not be null when performing right rotation around it");
                return null;
            }
            q73Var.f = n(q73Var3);
        }
        return m(q73Var);
    }

    public static int c(q73 q73Var) {
        if (q73Var == null) {
            return 0;
        }
        q73 q73Var2 = q73Var.e;
        int i = q73Var2 != null ? q73Var2.d : 0;
        q73 q73Var3 = q73Var.f;
        return i - (q73Var3 != null ? q73Var3.d : 0);
    }

    public static int d(p73 p73Var, p73 p73Var2) {
        int i = p73Var.a;
        int i2 = p73Var2.a;
        if (i != i2) {
            return t73.g(i, i2);
        }
        int i3 = p73Var.b;
        int i4 = p73Var2.b;
        return i3 != i4 ? t73.g(i3, i4) : p73Var.c.compareTo(p73Var2.c);
    }

    public static q73 f(q73 q73Var, q73 q73Var2) {
        if (q73Var == null) {
            return null;
        }
        if (d(q73Var2.a, q73Var.a) < 0) {
            q73Var.e = f(q73Var.e, q73Var2);
        } else if (d(q73Var2.a, q73Var.a) > 0) {
            q73Var.f = f(q73Var.f, q73Var2);
        } else {
            q73 q73Var3 = q73Var.e;
            q73 q73Var4 = q73Var.f;
            if (q73Var3 == null) {
                q73Var = q73Var4;
            } else if (q73Var4 == null) {
                q73Var = q73Var3;
            } else {
                q73 q73VarG = q73Var4.e;
                if (q73VarG != null) {
                    q73 q73Var5 = q73VarG.e;
                    if (q73Var5 != null) {
                        q73VarG = g(q73Var5);
                    }
                    q73Var4 = q73VarG;
                }
                xu5 xu5Var = q73Var4.b;
                xu5Var.getClass();
                q73Var.b = xu5Var;
                q73Var.a = q73Var4.a;
                q73Var.f = f(q73Var.f, q73Var4);
            }
        }
        if (q73Var == null) {
            return null;
        }
        return b(q73Var);
    }

    public static q73 g(q73 q73Var) {
        q73 q73Var2 = q73Var.e;
        return q73Var2 != null ? g(q73Var2) : q73Var;
    }

    public static void i(q73 q73Var, ArrayList arrayList) {
        if (q73Var == null) {
            return;
        }
        i(q73Var.e, arrayList);
        arrayList.add(q73Var.b);
        i(q73Var.f, arrayList);
    }

    public static q73 j(q73 q73Var, q73 q73Var2) {
        if (q73Var == null) {
            return q73Var2;
        }
        if (d(q73Var2.a, q73Var.a) < 0) {
            q73Var.e = j(q73Var.e, q73Var2);
        } else {
            q73Var.f = j(q73Var.f, q73Var2);
        }
        return b(q73Var);
    }

    public static void k(q73 q73Var, p73 p73Var, HashSet hashSet) {
        int i = p73Var.a;
        if (q73Var != null) {
            int i2 = q73Var.c;
            int i3 = p73Var.b;
            if (i2 <= i) {
                return;
            }
            k(q73Var.e, p73Var, hashSet);
            p73 p73Var2 = q73Var.a;
            if (p73Var2.a < i3 && i < p73Var2.b) {
                hashSet.add(q73Var.b.getVirtualViewID());
            }
            if (q73Var.a.a < i3) {
                k(q73Var.f, p73Var, hashSet);
            }
        }
    }

    public static q73 m(q73 q73Var) {
        q73 q73Var2 = q73Var.f;
        if (q73Var2 == null) {
            p70.s("[IntervalTree] AVL node's right must not be null when rotating left.");
            return null;
        }
        q73 q73Var3 = q73Var2.e;
        q73Var2.e = q73Var;
        q73Var.f = q73Var3;
        o(q73Var);
        r(q73Var);
        o(q73Var2);
        r(q73Var2);
        return q73Var2;
    }

    public static q73 n(q73 q73Var) {
        q73 q73Var2 = q73Var.e;
        if (q73Var2 == null) {
            p70.s("[IntervalTree] AVL node's left must not be null when rotating right.");
            return null;
        }
        q73 q73Var3 = q73Var2.f;
        q73Var2.f = q73Var;
        q73Var.e = q73Var3;
        o(q73Var);
        r(q73Var);
        o(q73Var2);
        r(q73Var2);
        return q73Var2;
    }

    public static void o(q73 q73Var) {
        q73 q73Var2 = q73Var.e;
        int i = q73Var2 != null ? q73Var2.d : 0;
        q73 q73Var3 = q73Var.f;
        q73Var.d = Math.max(i, q73Var3 != null ? q73Var3.d : 0) + 1;
    }

    public static void r(q73 q73Var) {
        int i = q73Var.a.b;
        q73 q73Var2 = q73Var.e;
        int i2 = q73Var2 != null ? q73Var2.c : Integer.MIN_VALUE;
        q73 q73Var3 = q73Var.f;
        q73Var.c = Math.max(i, Math.max(i2, q73Var3 != null ? q73Var3.c : Integer.MIN_VALUE));
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final boolean add(xu5 xu5Var) {
        boolean z;
        xu5Var.getClass();
        String virtualViewID = xu5Var.getVirtualViewID();
        LinkedHashMap linkedHashMap = this.z;
        q73 q73Var = (q73) linkedHashMap.get(virtualViewID);
        if (q73Var != null) {
            this.y = f(this.y, q73Var);
            z = false;
        } else {
            z = true;
        }
        p73 p73VarL = l(xu5Var.getContainerRelativeRect(), virtualViewID);
        int i = p73VarL.b;
        q73 q73Var2 = new q73();
        q73Var2.a = p73VarL;
        q73Var2.b = xu5Var;
        q73Var2.c = i;
        q73Var2.d = 1;
        q73Var2.e = null;
        q73Var2.f = null;
        this.y = j(this.y, q73Var2);
        linkedHashMap.put(virtualViewID, q73Var2);
        return z;
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (add((xu5) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.y = null;
        this.z.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof xu5) {
            return this.z.containsKey(((xu5) obj).getVirtualViewID());
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((xu5) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final xu5 h(String str) {
        str.getClass();
        q73 q73Var = (q73) this.z.get(str);
        if (q73Var != null) {
            return q73Var.b;
        }
        return null;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.z.size() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        i(this.y, arrayList);
        return arrayList.iterator();
    }

    public final p73 l(Rect rect, String str) {
        if (this.x) {
            int i = rect.left;
            int i2 = rect.right;
            if (str == null) {
                str = "";
            }
            return new p73(i, i2, str);
        }
        int i3 = rect.top;
        int i4 = rect.bottom;
        if (str == null) {
            str = "";
        }
        return new p73(i3, i4, str);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof xu5)) {
            return false;
        }
        xu5 xu5Var = (xu5) obj;
        String virtualViewID = xu5Var.getVirtualViewID();
        LinkedHashMap linkedHashMap = this.z;
        q73 q73Var = (q73) linkedHashMap.get(virtualViewID);
        if (q73Var == null) {
            return false;
        }
        this.y = f(this.y, q73Var);
        linkedHashMap.remove(xu5Var.getVirtualViewID());
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (remove((xu5) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        throw new Error("IntervalTree does not support retainAll yet");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.z.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return tn2.E(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return tn2.D(this);
    }
}
