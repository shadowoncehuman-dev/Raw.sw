package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tm0 extends AbstractMap implements Serializable {
    public static final Object G = new Object();
    public transient Object[] A;
    public transient int B;
    public transient int C;
    public transient rm0 D;
    public transient rm0 E;
    public transient u3 F;
    public transient Object x;
    public transient int[] y;
    public transient Object[] z;

    public static tm0 a() {
        tm0 tm0Var = new tm0();
        tm0Var.B = Math.min(Math.max(3, 1), 1073741823);
        return tm0Var;
    }

    public static tm0 b(int i) {
        tm0 tm0Var = new tm0();
        t78.f("Expected size must be >= 0", i >= 0);
        tm0Var.B = Math.min(Math.max(i, 1), 1073741823);
        return tm0Var;
    }

    public final Map c() {
        Object obj = this.x;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.B += 32;
        Map mapC = c();
        if (mapC != null) {
            this.B = Math.min(Math.max(size(), 3), 1073741823);
            mapC.clear();
            this.x = null;
            this.C = 0;
            return;
        }
        Arrays.fill(j(), 0, this.C, (Object) null);
        Arrays.fill(k(), 0, this.C, (Object) null);
        Object obj = this.x;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(i(), 0, this.C, 0);
        this.C = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.containsKey(obj);
        }
        return e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.containsValue(obj);
        }
        for (int i = 0; i < this.C; i++) {
            if (vl8.g(obj, k()[i])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.B & 31)) - 1;
    }

    public final int e(Object obj) {
        if (g()) {
            return -1;
        }
        int iB = tn2.B(obj);
        int iD = d();
        Object obj2 = this.x;
        Objects.requireNonNull(obj2);
        int iK = l70.K(iB & iD, obj2);
        if (iK == 0) {
            return -1;
        }
        int i = ~iD;
        int i2 = iB & i;
        do {
            int i3 = iK - 1;
            int i4 = i()[i3];
            if ((i4 & i) == i2 && vl8.g(obj, j()[i3])) {
                return i3;
            }
            iK = i4 & iD;
        } while (iK != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        rm0 rm0Var = this.E;
        if (rm0Var != null) {
            return rm0Var;
        }
        rm0 rm0Var2 = new rm0(this, 0);
        this.E = rm0Var2;
        return rm0Var2;
    }

    public final void f(int i, int i2) {
        Object obj = this.x;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        Object[] objArrJ = j();
        Object[] objArrK = k();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrJ[i] = null;
            objArrK[i] = null;
            iArrI[i] = 0;
            return;
        }
        Object obj2 = objArrJ[i3];
        objArrJ[i] = obj2;
        objArrK[i] = objArrK[i3];
        objArrJ[i3] = null;
        objArrK[i3] = null;
        iArrI[i] = iArrI[i3];
        iArrI[i3] = 0;
        int iB = tn2.B(obj2) & i2;
        int iK = l70.K(iB, obj);
        if (iK == size) {
            l70.L(iB, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iK - 1;
            int i5 = iArrI[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrI[i4] = l70.s(i5, i + 1, i2);
                return;
            }
            iK = i6;
        }
    }

    public final boolean g() {
        return this.x == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.get(obj);
        }
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        return k()[iE];
    }

    public final Object h(Object obj) {
        if (!g()) {
            int iD = d();
            Object obj2 = this.x;
            Objects.requireNonNull(obj2);
            int iY = l70.y(obj, null, iD, obj2, i(), j(), null);
            if (iY != -1) {
                Object obj3 = k()[iY];
                f(iY, iD);
                this.C--;
                this.B += 32;
                return obj3;
            }
        }
        return G;
    }

    public final int[] i() {
        int[] iArr = this.y;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.z;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] k() {
        Object[] objArr = this.A;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        rm0 rm0Var = this.D;
        if (rm0Var != null) {
            return rm0Var;
        }
        rm0 rm0Var2 = new rm0(this, 1);
        this.D = rm0Var2;
        return rm0Var2;
    }

    public final int l(int i, int i2, int i3, int i4) {
        Object objI = l70.i(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            l70.L(i3 & i5, i4 + 1, objI);
        }
        Object obj = this.x;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        for (int i6 = 0; i6 <= i; i6++) {
            int iK = l70.K(i6, obj);
            while (iK != 0) {
                int i7 = iK - 1;
                int i8 = iArrI[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iK2 = l70.K(i10, objI);
                l70.L(i10, iK, objI);
                iArrI[i7] = l70.s(i9, iK2, i5);
                iK = i8 & i;
            }
        }
        this.x = objI;
        this.B = l70.s(this.B, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00eb */
    /* JADX WARN: Code duplicated, block: B:42:0x0100 */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fe -> B:37:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm0.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.remove(obj);
        }
        Object objH = h(obj);
        if (objH == G) {
            return null;
        }
        return objH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapC = c();
        return mapC != null ? mapC.size() : this.C;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        u3 u3Var = this.F;
        if (u3Var != null) {
            return u3Var;
        }
        u3 u3Var2 = new u3(2, this);
        this.F = u3Var2;
        return u3Var2;
    }
}
