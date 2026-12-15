package defpackage;

import android.view.ViewGroup;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class df7 {
    public static final qt a = new qt();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, ze7 ze7Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (ze7Var == null) {
            ze7Var = a;
        }
        ze7 ze7VarK = ze7Var.k();
        c(viewGroup, ze7VarK);
        viewGroup.setTag(R.id.transition_current_scene, null);
        cf7 cf7Var = new cf7();
        cf7Var.x = ze7VarK;
        cf7Var.y = viewGroup;
        viewGroup.addOnAttachStateChangeListener(cf7Var);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(cf7Var);
    }

    public static ok b() {
        ok okVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (okVar = (ok) weakReference.get()) != null) {
            return okVar;
        }
        ok okVar2 = new ok(0);
        threadLocal.set(new WeakReference(okVar2));
        return okVar2;
    }

    public static void c(ViewGroup viewGroup, ze7 ze7Var) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ze7) it.next()).A(viewGroup);
            }
        }
        if (ze7Var != null) {
            ze7Var.h(viewGroup, true);
        }
        if (viewGroup.getTag(R.id.transition_current_scene) == null) {
            return;
        }
        q80.b();
    }
}
