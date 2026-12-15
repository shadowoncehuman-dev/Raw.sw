package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eh2 implements Runnable {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ ArrayList B;
    public final /* synthetic */ int x;
    public final /* synthetic */ ArrayList y;
    public final /* synthetic */ ArrayList z;

    public eh2(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.x = i;
        this.y = arrayList;
        this.z = arrayList2;
        this.A = arrayList3;
        this.B = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i = 0; i < this.x; i++) {
            View view = (View) this.y.get(i);
            String str = (String) this.z.get(i);
            WeakHashMap weakHashMap = nw7.a;
            view.setTransitionName(str);
            ((View) this.A.get(i)).setTransitionName((String) this.B.get(i));
        }
    }
}
