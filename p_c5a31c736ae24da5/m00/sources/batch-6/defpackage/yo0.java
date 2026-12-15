package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yo0 implements Iterator, ni3 {
    public final /* synthetic */ int x;
    public Iterator y;
    public final Object z;

    public yo0(Iterator it, Iterator it2) {
        this.x = 0;
        it.getClass();
        it2.getClass();
        this.y = it;
        this.z = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                return this.y.hasNext() || ((Iterator) this.z).hasNext();
            case 1:
                return this.y.hasNext();
            default:
                return this.y.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                Iterator it = this.y;
                return it.hasNext() ? it.next() : ((Iterator) obj).next();
            case 1:
                return ((se7) obj).b.invoke(this.y.next());
            default:
                Object next = this.y.next();
                ArrayList arrayList = (ArrayList) obj;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                a3 a3Var = viewGroup != null ? new a3(7, viewGroup) : null;
                if (a3Var == null || !a3Var.hasNext()) {
                    while (!this.y.hasNext() && !arrayList.isEmpty()) {
                        this.y = (Iterator) gl0.J0(arrayList);
                        ml0.q0(arrayList);
                    }
                } else {
                    arrayList.add(this.y);
                    this.y = a3Var;
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public yo0(a3 a3Var) {
        this.x = 2;
        this.z = new ArrayList();
        this.y = a3Var;
    }

    public yo0(se7 se7Var) {
        this.x = 1;
        this.z = se7Var;
        this.y = se7Var.a.iterator();
    }
}
