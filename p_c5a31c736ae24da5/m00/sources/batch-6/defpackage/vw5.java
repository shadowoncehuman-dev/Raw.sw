package defpackage;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vw5 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b(int i) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((jx5) ((Observable) this).mObservers.get(size)).a;
            recyclerView.i(null);
            k8 k8Var = recyclerView.B;
            ArrayList arrayList = (ArrayList) k8Var.c;
            arrayList.add(k8Var.n(null, 4, i, 1));
            k8Var.a |= 4;
            if (arrayList.size() == 1) {
                if (RecyclerView.Z0 && recyclerView.Q && recyclerView.P) {
                    sw5 sw5Var = recyclerView.F;
                    WeakHashMap weakHashMap = nw7.a;
                    recyclerView.postOnAnimation(sw5Var);
                } else {
                    recyclerView.a0 = true;
                    recyclerView.requestLayout();
                }
            }
        }
    }
}
