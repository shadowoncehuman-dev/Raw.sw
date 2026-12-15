package defpackage;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class np6 {
    public int[] x;
    public Object[] y;
    public int z;

    public np6(int i) {
        this.x = i == 0 ? u53.c : new int[i];
        this.y = i == 0 ? u53.e : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.z * 2;
        Object[] objArr = this.y;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i) {
        int i2 = this.z;
        int[] iArr = this.x;
        if (iArr.length < i) {
            this.x = Arrays.copyOf(iArr, i);
            this.y = Arrays.copyOf(this.y, i * 2);
        }
        if (this.z != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i, Object obj) {
        int i2 = this.z;
        if (i2 == 0) {
            return -1;
        }
        int iC = u53.c(i2, i, this.x);
        if (iC < 0 || t73.d(obj, this.y[iC << 1])) {
            return iC;
        }
        int i3 = iC + 1;
        while (i3 < i2 && this.x[i3] == i) {
            if (t73.d(obj, this.y[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iC - 1; i4 >= 0 && this.x[i4] == i; i4--) {
            if (t73.d(obj, this.y[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public void clear() {
        if (this.z > 0) {
            this.x = u53.c;
            this.y = u53.e;
            this.z = 0;
        }
        if (this.z > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i = this.z;
        if (i == 0) {
            return -1;
        }
        int iC = u53.c(i, 0, this.x);
        if (iC < 0 || this.y[iC << 1] == null) {
            return iC;
        }
        int i2 = iC + 1;
        while (i2 < i && this.x[i2] == 0) {
            if (this.y[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iC - 1; i3 >= 0 && this.x[i3] == 0; i3--) {
            if (this.y[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof np6) {
                int i = this.z;
                if (i != ((np6) obj).z) {
                    return false;
                }
                np6 np6Var = (np6) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objF = f(i2);
                    Object objJ = j(i2);
                    Object obj2 = np6Var.get(objF);
                    if (objJ == null) {
                        if (obj2 != null || !np6Var.containsKey(objF)) {
                            return false;
                        }
                    } else if (!objJ.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.z != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.z;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objF2 = f(i4);
                Object objJ2 = j(i4);
                Object obj3 = ((Map) obj).get(objF2);
                if (objJ2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!objJ2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        boolean z = false;
        if (i >= 0 && i < this.z) {
            z = true;
        }
        if (z) {
            return this.y[i << 1];
        }
        p70.s(pa3.g(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public void g(ok okVar) {
        int i = okVar.z;
        b(this.z + i);
        if (this.z != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(okVar.f(i2), okVar.j(i2));
            }
        } else if (i > 0) {
            zk.S(0, 0, i, okVar.x, this.x);
            zk.T(0, 0, i << 1, okVar.y, this.y);
            this.z = i;
        }
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.y[(iD << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.y[(iD << 1) + 1] : obj2;
    }

    public Object h(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.z)) {
            p70.s(pa3.g(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.y;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.x;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                zk.S(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.y;
                zk.T(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.y;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.x = Arrays.copyOf(iArr, i7);
            this.y = Arrays.copyOf(this.y, i7 << 1);
            if (i2 != this.z) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                zk.S(0, 0, i, iArr, this.x);
                zk.T(0, 0, i3, objArr, this.y);
            }
            if (i < i4) {
                int i8 = i + 1;
                zk.S(i, i8, i2, iArr, this.x);
                zk.T(i3, i8 << 1, i2 << 1, objArr, this.y);
            }
        }
        if (i2 != this.z) {
            throw new ConcurrentModificationException();
        }
        this.z = i4;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.x;
        Object[] objArr = this.y;
        int i = this.z;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public Object i(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.z) {
            z = true;
        }
        if (!z) {
            p70.s(pa3.g(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.y;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        return this.z <= 0;
    }

    public final Object j(int i) {
        boolean z = false;
        if (i >= 0 && i < this.z) {
            z = true;
        }
        if (z) {
            return this.y[(i << 1) + 1];
        }
        p70.s(pa3.g(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public Object put(Object obj, Object obj2) {
        int i = this.z;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(iHashCode, obj) : e();
        if (iC >= 0) {
            int i2 = (iC << 1) + 1;
            Object[] objArr = this.y;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iC;
        int[] iArr = this.x;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.x = Arrays.copyOf(iArr, i4);
            this.y = Arrays.copyOf(this.y, i4 << 1);
            if (i != this.z) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.x;
            int i5 = i3 + 1;
            zk.S(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.y;
            zk.T(i5 << 1, i3 << 1, this.z << 1, objArr2, objArr2);
        }
        int i6 = this.z;
        if (i == i6) {
            int[] iArr3 = this.x;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.y;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.z = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !t73.d(obj2, j(iD))) {
            return false;
        }
        h(iD);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !t73.d(obj2, j(iD))) {
            return false;
        }
        i(iD, obj3);
        return true;
    }

    public final int size() {
        return this.z;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.z * 28);
        sb.append('{');
        int i = this.z;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objF = f(i2);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objJ = j(i2);
            if (objJ != sb) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return h(iD);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return i(iD, obj2);
        }
        return null;
    }
}
