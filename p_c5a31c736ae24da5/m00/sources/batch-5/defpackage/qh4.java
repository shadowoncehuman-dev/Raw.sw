package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qh4 implements g95 {
    public final LinkedList a;

    public qh4(ArrayList arrayList) {
        this.a = new LinkedList(arrayList);
    }

    public final s71 a(Bitmap bitmap, k45 k45Var) {
        LinkedList linkedList = this.a;
        k45Var.getClass();
        s71 s71VarA = null;
        try {
            Iterator it = linkedList.iterator();
            s71 s71VarClone = null;
            while (it.hasNext()) {
                s71VarA = ((g95) it.next()).a(s71VarClone != null ? (Bitmap) s71VarClone.J() : bitmap, k45Var);
                s71.w(s71VarClone);
                s71VarClone = s71VarA.clone();
            }
            if (s71VarA != null) {
                s71 s71VarClone2 = s71VarA.clone();
                s71VarA.close();
                return s71VarClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + linkedList.size()).toString());
        } catch (Throwable th) {
            s71.w(null);
            throw th;
        }
    }

    public final ja0 b() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(il0.j0(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((g95) it.next()).b());
        }
        return new fh4(arrayList);
    }

    public final String getName() {
        return dr0.j("MultiPostProcessor (", gl0.H0(this.a, ",", null, null, null, 62), ")");
    }
}
