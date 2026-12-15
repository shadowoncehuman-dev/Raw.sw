package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w56 extends d3 implements RandomAccess {
    public int A;
    public final Object[] x;
    public final int y;
    public int z;

    public w56(int i, Object[] objArr) {
        this.x = objArr;
        if (i < 0) {
            p70.q(pa3.g(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.y = objArr.length;
            this.A = i;
        } else {
            StringBuilder sbL = d37.l("ring buffer filled size: ", i, " cannot be larger than the buffer size: ");
            sbL.append(objArr.length);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
    }

    public final int a() {
        return this.A;
    }

    public final void b() {
        if (900 > this.A) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 900, size = " + this.A).toString());
        }
        int i = this.z;
        int i2 = this.y;
        int i3 = (i + 900) % i2;
        Object[] objArr = this.x;
        if (i > i3) {
            Arrays.fill(objArr, i, i2, (Object) null);
            Arrays.fill(objArr, 0, i3, (Object) null);
        } else {
            Arrays.fill(objArr, i, i3, (Object) null);
        }
        this.z = i3;
        this.A -= 900;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.A;
        if (i < 0 || i >= i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return null;
        }
        return this.x[(this.z + i) % this.y];
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new v56(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.A;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.A;
        int i3 = this.z;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.x;
            if (i5 >= i2 || i3 >= this.y) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }
}
