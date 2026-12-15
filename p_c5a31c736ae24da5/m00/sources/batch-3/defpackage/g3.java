package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g3 implements Iterator {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x = 0;
    public final Iterator y;
    public Object z;

    public g3(p3 p3Var) {
        this.A = p3Var;
        Collection collection = p3Var.y;
        this.z = collection;
        this.y = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        p3 p3Var = (p3) this.A;
        p3Var.b();
        if (p3Var.y != ((Collection) this.z)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                break;
            default:
                a();
                break;
        }
        return this.y.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Iterator it = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Map.Entry entry = (Map.Entry) it.next();
                this.z = (Collection) entry.getValue();
                return ((h3) this.A).a(entry);
            case NotificationsService.ERROR_CODE /* 1 */:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.z = entry2;
                return entry2.getKey();
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.x;
        Object obj = this.A;
        Iterator it = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                t78.r("no calls to next() since the last call to remove()", ((Collection) this.z) != null);
                it.remove();
                ((h3) obj).A.C -= ((Collection) this.z).size();
                ((Collection) this.z).clear();
                this.z = null;
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                t78.r("no calls to next() since the last call to remove()", ((Map.Entry) this.z) != null);
                Collection collection = (Collection) ((Map.Entry) this.z).getValue();
                it.remove();
                ((i3) obj).y.C -= collection.size();
                collection.clear();
                this.z = null;
                break;
            default:
                it.remove();
                p3 p3Var = (p3) obj;
                p3Var.B.C--;
                p3Var.c();
                break;
        }
    }

    public g3(p3 p3Var, ListIterator listIterator) {
        this.A = p3Var;
        this.z = p3Var.y;
        this.y = listIterator;
    }

    public g3(i3 i3Var, Iterator it) {
        this.y = it;
        this.A = i3Var;
    }

    public g3(h3 h3Var) {
        this.A = h3Var;
        this.y = h3Var.z.entrySet().iterator();
    }
}
