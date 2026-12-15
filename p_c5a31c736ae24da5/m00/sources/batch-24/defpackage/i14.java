package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i14 implements Map.Entry, ni3 {
    public final k14 x;
    public final int y;
    public final int z;

    public i14(k14 k14Var, int i) {
        k14Var.getClass();
        this.x = k14Var;
        this.y = i;
        this.z = k14Var.E;
    }

    public final void a() {
        if (this.x.E != this.z) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return t73.d(entry.getKey(), getKey()) && t73.d(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.x.x[this.y];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.x.y;
        objArr.getClass();
        return objArr[this.y];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        k14 k14Var = this.x;
        k14Var.c();
        Object[] objArr = k14Var.y;
        if (objArr == null) {
            int length = k14Var.x.length;
            if (length < 0) {
                p70.s("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            k14Var.y = objArr;
        }
        int i = this.y;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
