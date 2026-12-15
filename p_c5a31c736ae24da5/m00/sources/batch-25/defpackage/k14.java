package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k14 implements Map, Serializable, ni3 {
    public static final k14 K;
    public int[] A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public l14 G;
    public m14 H;
    public l14 I;
    public boolean J;
    public Object[] x;
    public Object[] y;
    public int[] z;

    static {
        k14 k14Var = new k14(0);
        k14Var.J = true;
        K = k14Var;
    }

    public k14(int i) {
        if (i < 0) {
            p70.s("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.x = objArr;
        this.y = null;
        this.z = iArr;
        this.A = new int[iHighestOneBit];
        this.B = 2;
        this.C = 0;
        this.D = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iJ = j(obj);
            int i = this.B * 2;
            int length = this.A.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.A;
                int i3 = iArr[iJ];
                if (i3 <= 0) {
                    int i4 = this.C;
                    Object[] objArr = this.x;
                    if (i4 >= objArr.length) {
                        g(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.C = i5;
                    objArr[i4] = obj;
                    this.z[i4] = iJ;
                    iArr[iJ] = i5;
                    this.F++;
                    this.E++;
                    if (i2 > this.B) {
                        this.B = i2;
                    }
                    return i4;
                }
                if (t73.d(this.x[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    k(this.A.length * 2);
                    break;
                }
                iJ = iJ == 0 ? this.A.length - 1 : iJ - 1;
            }
        }
    }

    public final k14 b() {
        c();
        this.J = true;
        if (this.F > 0) {
            return this;
        }
        k14 k14Var = K;
        k14Var.getClass();
        return k14Var;
    }

    public final void c() {
        if (this.J) {
            p70.b();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.C - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.z;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.A[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        j93.R(this.x, 0, this.C);
        Object[] objArr = this.y;
        if (objArr != null) {
            j93.R(objArr, 0, this.C);
        }
        this.F = 0;
        this.C = 0;
        this.E++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.y;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.C;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.z;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.x;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.A[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        j93.R(this.x, i3, i);
        if (objArr != null) {
            j93.R(objArr, i3, this.C);
        }
        this.C = i3;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        l14 l14Var = this.I;
        if (l14Var != null) {
            return l14Var;
        }
        l14 l14Var2 = new l14(this, 0);
        this.I = l14Var2;
        return l14Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.F == map.size() && f(map.entrySet());
    }

    public final boolean f(Collection collection) {
        boolean zD;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iH = h(entry.getKey());
                    if (iH < 0) {
                        zD = false;
                    } else {
                        Object[] objArr = this.y;
                        objArr.getClass();
                        zD = t73.d(objArr[iH], entry.getValue());
                    }
                    if (!zD) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final void g(int i) {
        Object[] objArr = this.x;
        int length = objArr.length;
        int i2 = this.C;
        int i3 = length - i2;
        int i4 = i2 - this.F;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.x = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.y;
            this.y = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.z = Arrays.copyOf(this.z, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.A.length) {
                k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.y;
        objArr.getClass();
        return objArr[iH];
    }

    public final int h(Object obj) {
        int iJ = j(obj);
        int i = this.B;
        while (true) {
            int i2 = this.A[iJ];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (t73.d(this.x[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iJ = iJ == 0 ? this.A.length - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        h14 h14Var = new h14(this, 0);
        int i = 0;
        while (h14Var.hasNext()) {
            int i2 = ((j14) h14Var).x;
            k14 k14Var = (k14) ((j14) h14Var).A;
            if (i2 >= k14Var.C) {
                of7.c();
                return 0;
            }
            ((j14) h14Var).x = i2 + 1;
            ((j14) h14Var).y = i2;
            Object obj = k14Var.x[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = k14Var.y;
            objArr.getClass();
            Object obj2 = objArr[((j14) h14Var).y];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            h14Var.f();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        int i = this.C;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.z[i] >= 0) {
                Object[] objArr = this.y;
                objArr.getClass();
                if (t73.d(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.F == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.D;
    }

    public final void k(int i) {
        int[] iArr;
        this.E++;
        int i2 = 0;
        if (this.C > this.F) {
            d(false);
        }
        this.A = new int[i];
        this.D = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.C) {
            int i3 = i2 + 1;
            int iJ = j(this.x[i2]);
            int i4 = this.B;
            while (true) {
                iArr = this.A;
                if (iArr[iJ] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    a66.m("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iJ = iJ == 0 ? iArr.length - 1 : iJ - 1;
            }
            iArr[iJ] = i3;
            this.z[i2] = iJ;
            i2 = i3;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        l14 l14Var = this.G;
        if (l14Var != null) {
            return l14Var;
        }
        l14 l14Var2 = new l14(this, 1);
        this.G = l14Var2;
        return l14Var2;
    }

    public final void l(int i) {
        Object[] objArr = this.x;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.y;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.z[i];
        int i2 = this.B * 2;
        int length2 = this.A.length / 2;
        if (i2 > length2) {
            i2 = length2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = length;
        do {
            length = length == 0 ? this.A.length - 1 : length - 1;
            i4++;
            int i6 = this.B;
            int[] iArr = this.A;
            if (i4 > i6) {
                iArr[i5] = 0;
            } else {
                int i7 = iArr[length];
                if (i7 == 0) {
                    iArr[i5] = 0;
                } else {
                    if (i7 < 0) {
                        iArr[i5] = -1;
                    } else {
                        int i8 = i7 - 1;
                        int iJ = j(this.x[i8]) - length;
                        int[] iArr2 = this.A;
                        if ((iJ & (iArr2.length - 1)) >= i4) {
                            iArr2[i5] = i7;
                            this.z[i8] = i5;
                        }
                        i3--;
                    }
                    i5 = length;
                    i4 = 0;
                    i3--;
                }
            }
            this.z[i] = -1;
            this.F--;
            this.E++;
        } while (i3 >= 0);
        this.A[i5] = -1;
        this.z[i] = -1;
        this.F--;
        this.E++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.y;
        if (objArr == null) {
            int length = this.x.length;
            if (length < 0) {
                p70.s("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.y = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.y;
            if (objArr == null) {
                int length = this.x.length;
                if (length < 0) {
                    p70.s("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.y = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!t73.d(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.y;
        objArr.getClass();
        Object obj2 = objArr[iH];
        l(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.F;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.F * 3) + 2);
        sb.append("{");
        int i = 0;
        h14 h14Var = new h14(this, 0);
        while (h14Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = ((j14) h14Var).x;
            k14 k14Var = (k14) ((j14) h14Var).A;
            if (i2 >= k14Var.C) {
                of7.c();
                return null;
            }
            ((j14) h14Var).x = i2 + 1;
            ((j14) h14Var).y = i2;
            Object obj = k14Var.x[i2];
            if (obj == k14Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = k14Var.y;
            objArr.getClass();
            Object obj2 = objArr[((j14) h14Var).y];
            if (obj2 == k14Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            h14Var.f();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        m14 m14Var = this.H;
        if (m14Var != null) {
            return m14Var;
        }
        m14 m14Var2 = new m14(this);
        this.H = m14Var2;
        return m14Var2;
    }

    public k14() {
        this(8);
    }
}
