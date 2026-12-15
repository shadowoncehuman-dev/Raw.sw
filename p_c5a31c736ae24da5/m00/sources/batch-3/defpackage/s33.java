package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s33 extends y23 implements Set {
    public static final /* synthetic */ int z = 0;
    public transient e33 y;

    public static int i(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            t78.f("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static s33 j(int i, Object... objArr) {
        if (i == 0) {
            return n06.G;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new xq6(obj);
        }
        int i2 = i(i);
        Object[] objArr2 = new Object[i2];
        int i3 = i2 - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                of7.p(pa3.g(i6, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iA = tn2.A(iHashCode);
            while (true) {
                int i7 = iA & i3;
                Object obj3 = objArr2[i7];
                if (obj3 == null) {
                    objArr[i5] = obj2;
                    objArr2[i7] = obj2;
                    i4 += iHashCode;
                    i5++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i5, i, (Object) null);
        if (i5 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new xq6(obj4);
        }
        if (i(i5) < i2 / 2) {
            return j(i5, objArr);
        }
        int length = objArr.length;
        if (i5 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new n06(i4, i3, i5, objArr, objArr2);
    }

    public static s33 k(Collection collection) {
        if ((collection instanceof s33) && !(collection instanceof SortedSet)) {
            s33 s33Var = (s33) collection;
            if (!s33Var.g()) {
                return s33Var;
            }
        }
        Object[] array = collection.toArray();
        return j(array.length, array);
    }

    public static void m(String str, String str2, String str3, String str4, String str5, String str6, Object... objArr) {
        t78.f("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        j(length, objArr2);
    }

    public e33 a() {
        e33 e33Var = this.y;
        if (e33Var != null) {
            return e33Var;
        }
        e33 e33VarL = l();
        this.y = e33VarL;
        return e33VarL;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof s33) && (this instanceof n06) && (((s33) obj) instanceof n06) && ((n06) this).B != obj.hashCode()) {
            return false;
        }
        return ej2.i(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return ej2.s(this);
    }

    public e33 l() {
        Object[] array = toArray(y23.x);
        c33 c33Var = e33.y;
        return e33.i(array.length, array);
    }
}
