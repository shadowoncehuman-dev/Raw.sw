package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o90 {
    public final /* synthetic */ int a;
    public ArrayList b;

    public o90(int i) {
        this.a = 1;
        this.b = new ArrayList(i);
    }

    public void a(n90 n90Var) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        int i = 0;
        while (true) {
            int size = this.b.size();
            ArrayList arrayList = this.b;
            if (i >= size) {
                arrayList.add(n90Var);
                return;
            } else {
                if (((n90) arrayList.get(i)).a.b > n90Var.a.b) {
                    this.b.add(i, n90Var);
                    return;
                }
                i++;
            }
        }
    }

    public void b(Object obj) {
        this.b.add(obj);
    }

    public void c(o90 o90Var) {
        if (o90Var.b == null) {
            return;
        }
        if (this.b == null) {
            this.b = new ArrayList(o90Var.b.size());
        }
        Iterator it = o90Var.b.iterator();
        while (it.hasNext()) {
            a((n90) it.next());
        }
    }

    public void d(Object obj) {
        ArrayList arrayList = this.b;
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (this.b == null) {
                    return "";
                }
                StringBuilder sb = new StringBuilder();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    sb.append(((n90) it.next()).toString());
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public o90() {
        this.a = 0;
        this.b = null;
    }
}
