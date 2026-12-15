package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sw7 {
    public final WeakReference a;

    public sw7(l02 l02Var) {
        this.a = new WeakReference(l02Var);
    }

    public final wq6 a(View view, wj3 wj3Var) {
        view.getClass();
        wj3Var.getClass();
        View view2 = (View) this.a.get();
        if (view2 == null) {
            a66.m(dr0.j("Can't send the '", wj3Var.getName(), "' event from the view that is deallocated"));
            return null;
        }
        String name = wj3Var.getName();
        name.getClass();
        wq6 wq6Var = new wq6();
        wq6Var.y = name;
        wq6Var.z = view2;
        return wq6Var;
    }
}
