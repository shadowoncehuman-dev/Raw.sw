package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cq3 extends AbstractList implements RandomAccess, dq3 {
    public static final hm7 y = new hm7(new cq3());
    public final ArrayList x;

    public cq3(dq3 dq3Var) {
        this.x = new ArrayList(dq3Var.size());
        addAll(dq3Var);
    }

    @Override // defpackage.dq3
    public final List B() {
        return Collections.unmodifiableList(this.x);
    }

    @Override // defpackage.dq3
    public final w80 K(int i) {
        w80 tt3Var;
        ArrayList arrayList = this.x;
        Object obj = arrayList.get(i);
        if (obj instanceof w80) {
            tt3Var = (w80) obj;
        } else if (obj instanceof String) {
            try {
                tt3Var = new tt3(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                a66.h("UTF-8 not supported?", e);
                return null;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            tt3Var = new tt3(bArr2);
        }
        if (tt3Var != obj) {
            arrayList.set(i, tt3Var);
        }
        return tt3Var;
    }

    @Override // defpackage.dq3
    public final hm7 Z() {
        return new hm7(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.x.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection instanceof dq3) {
            collection = ((dq3) collection).B();
        }
        boolean zAddAll = this.x.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.x.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.x;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof w80) {
            w80 w80Var = (w80) obj;
            String strN = w80Var.n();
            if (w80Var.h()) {
                arrayList.set(i, strN);
            }
            return strN;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = z63.a;
        try {
            String str = new String(bArr, "UTF-8");
            if (t78.N(bArr, 0, bArr.length) == 0) {
                arrayList.set(i, str);
            }
            return str;
        } catch (UnsupportedEncodingException e) {
            a66.h("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // defpackage.dq3
    public final void m0(tt3 tt3Var) {
        this.x.add(tt3Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object objRemove = this.x.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof w80) {
            return ((w80) objRemove).n();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = z63.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            a66.h("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Object obj2 = this.x.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof w80) {
            return ((w80) obj2).n();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = z63.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            a66.h("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.x.size();
    }

    public cq3() {
        this.x = new ArrayList();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.x.size(), collection);
    }
}
