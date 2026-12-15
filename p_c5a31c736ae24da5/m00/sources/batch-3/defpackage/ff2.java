package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ff2 implements w26 {
    public final ArrayList a;

    public ff2(Set set) {
        if (set == null) {
            this.a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.a = arrayList;
        for (Object obj : set) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
    }

    public final void a(pl6 pl6Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).a(pl6Var);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    public final void b(ky kyVar) {
        kyVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).b(kyVar);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    public final void c(ky kyVar, String str) {
        kyVar.getClass();
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).c(kyVar, str);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e);
            }
        }
    }

    public final void d(ky kyVar, String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).d(kyVar, str);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    public final void e(ky kyVar, String str, Throwable th, Map map) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).e(kyVar, str, th, map);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    public final boolean f(ky kyVar, String str) {
        kyVar.getClass();
        str.getClass();
        ArrayList arrayList = this.a;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((w26) it.next()).f(kyVar, str)) {
                return true;
            }
        }
        return false;
    }

    public final void g(ky kyVar, String str, Map map) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).g(kyVar, str, map);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    public final void h(ky kyVar, String str, boolean z) {
        kyVar.getClass();
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).h(kyVar, str, z);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    public final void i(ky kyVar, Throwable th) {
        kyVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).i(kyVar, th);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    public final void j(ky kyVar) {
        kyVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).j(kyVar);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    public final void k(ky kyVar) {
        kyVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((w26) it.next()).k(kyVar);
            } catch (Exception e) {
                g12.h("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }
}
