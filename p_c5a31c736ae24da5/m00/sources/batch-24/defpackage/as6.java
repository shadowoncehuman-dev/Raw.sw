package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class as6 extends x3 {
    public static final /* synthetic */ int z = 0;
    public Object x;
    public int y;

    public as6(int i) {
    }

    @Override // defpackage.x3
    public final int a() {
        return this.y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object obj2;
        int i = this.y;
        if (i == 0) {
            this.x = obj;
        } else {
            Object obj3 = this.x;
            if (i == 1) {
                if (t73.d(obj3, obj)) {
                    return false;
                }
                this.x = new Object[]{this.x, obj};
            } else if (i < 5) {
                obj3.getClass();
                Object[] objArr = (Object[]) obj3;
                if (zk.R(obj, objArr)) {
                    return false;
                }
                int i2 = this.y;
                if (i2 == 4) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(objArrCopyOf.length));
                    zk.r0(objArrCopyOf, linkedHashSet);
                    linkedHashSet.add(obj);
                    obj2 = linkedHashSet;
                } else {
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i2 + 1);
                    objArrCopyOf2[objArrCopyOf2.length - 1] = obj;
                    obj2 = objArrCopyOf2;
                }
                this.x = obj2;
            } else {
                obj3.getClass();
                if (!yh7.g(obj3).add(obj)) {
                    return false;
                }
            }
        }
        this.y++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.x = null;
        this.y = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (a() == 0) {
            return false;
        }
        if (a() == 1) {
            return t73.d(this.x, obj);
        }
        int iA = a();
        Object obj2 = this.x;
        if (iA < 5) {
            obj2.getClass();
            return zk.R(obj, (Object[]) obj2);
        }
        obj2.getClass();
        return ((Set) obj2).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.y;
        if (i == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        Object obj = this.x;
        if (i == 1) {
            return new lj6(1, obj);
        }
        if (i < 5) {
            obj.getClass();
            return new zr6((Object[]) obj);
        }
        obj.getClass();
        return yh7.g(obj).iterator();
    }
}
