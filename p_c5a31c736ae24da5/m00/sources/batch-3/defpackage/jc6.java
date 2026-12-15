package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class jc6 implements Iterable {
    public gc6 x;
    public gc6 y;
    public final WeakHashMap z = new WeakHashMap();
    public int A = 0;

    public gc6 a(Object obj) {
        gc6 gc6Var = this.x;
        while (gc6Var != null && !gc6Var.x.equals(obj)) {
            gc6Var = gc6Var.z;
        }
        return gc6Var;
    }

    public Object b(Object obj) {
        gc6 gc6VarA = a(obj);
        if (gc6VarA == null) {
            return null;
        }
        this.A--;
        WeakHashMap weakHashMap = this.z;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ic6) it.next()).a(gc6VarA);
            }
        }
        gc6 gc6Var = gc6VarA.A;
        gc6 gc6Var2 = gc6VarA.z;
        if (gc6Var != null) {
            gc6Var.z = gc6Var2;
        } else {
            this.x = gc6Var2;
        }
        gc6 gc6Var3 = gc6VarA.z;
        if (gc6Var3 != null) {
            gc6Var3.A = gc6Var;
        } else {
            this.y = gc6Var;
        }
        gc6VarA.z = null;
        gc6VarA.A = null;
        return gc6VarA.y;
    }

    public final boolean equals(Object obj) {
        fc6 fc6Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jc6)) {
            return false;
        }
        jc6 jc6Var = (jc6) obj;
        if (this.A != jc6Var.A) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = jc6Var.iterator();
        while (true) {
            fc6Var = (fc6) it;
            if (!fc6Var.hasNext()) {
                break;
            }
            fc6 fc6Var2 = (fc6) it2;
            if (!fc6Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) fc6Var.next();
            Object next = fc6Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (fc6Var.hasNext() || ((fc6) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            fc6 fc6Var = (fc6) it;
            if (!fc6Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) fc6Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        fc6 fc6Var = new fc6(this.x, this.y, 0);
        this.z.put(fc6Var, Boolean.FALSE);
        return fc6Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            fc6 fc6Var = (fc6) it;
            if (!fc6Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) fc6Var.next()).toString());
            if (fc6Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
