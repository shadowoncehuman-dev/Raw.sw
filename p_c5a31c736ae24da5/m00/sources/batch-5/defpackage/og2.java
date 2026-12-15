package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class og2 extends tx7 {
    public static final ng2 h = new ng2(0);
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public og2(boolean z) {
        this.e = z;
    }

    public final void b() {
        if (kg2.L(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(uf2 uf2Var, boolean z) {
        if (kg2.L(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + uf2Var);
        }
        e(uf2Var.B, z);
    }

    public final void d(String str, boolean z) {
        if (kg2.L(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap map = this.c;
        og2 og2Var = (og2) map.get(str);
        if (og2Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(og2Var.c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    og2Var.d((String) it.next(), true);
                }
            }
            og2Var.b();
            map.remove(str);
        }
        HashMap map2 = this.d;
        yx7 yx7Var = (yx7) map2.get(str);
        if (yx7Var != null) {
            yx7Var.a();
            map2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && og2.class == obj.getClass()) {
            og2 og2Var = (og2) obj;
            if (this.b.equals(og2Var.b) && this.c.equals(og2Var.c) && this.d.equals(og2Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final void f(uf2 uf2Var) {
        if (this.g) {
            if (kg2.L(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(uf2Var.B) == null || !kg2.L(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + uf2Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
