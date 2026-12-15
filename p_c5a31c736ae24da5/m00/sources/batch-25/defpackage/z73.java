package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z73 extends AbstractList implements RandomAccess, Serializable {
    public final int[] x;
    public final int y;
    public final int z;

    public z73(int i, int i2, int[] iArr) {
        this.x = iArr;
        this.y = i;
        this.z = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return ml6.z(this.x, ((Integer) obj).intValue(), this.y, this.z) != -1;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z73)) {
            return super.equals(obj);
        }
        z73 z73Var = (z73) obj;
        int size = size();
        if (z73Var.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.x[this.y + i] != z73Var.x[z73Var.y + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        t78.l(i, size());
        return Integer.valueOf(this.x[this.y + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.y; i2 < this.z; i2++) {
            i = (i * 31) + this.x[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.z;
        int[] iArr = this.x;
        int i2 = this.y;
        int iZ = ml6.z(iArr, iIntValue, i2, i);
        if (iZ >= 0) {
            return iZ - i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i2 = this.z;
            do {
                i2--;
                i = this.y;
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
            } while (this.x[i2] != iIntValue);
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Integer num = (Integer) obj;
        t78.l(i, size());
        int i2 = this.y + i;
        int[] iArr = this.x;
        int i3 = iArr[i2];
        num.getClass();
        iArr[i2] = num.intValue();
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.z - this.y;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        t78.q(i, i2, size());
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        int i3 = this.y;
        return new z73(i + i3, i3 + i2, this.x);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.x;
        int i = this.y;
        sb.append(iArr[i]);
        while (true) {
            i++;
            if (i >= this.z) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i]);
        }
    }
}
