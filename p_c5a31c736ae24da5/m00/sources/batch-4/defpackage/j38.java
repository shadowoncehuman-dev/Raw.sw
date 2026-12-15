package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j38 extends WindowInsetsAnimation.Callback {
    public final f38 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public j38(f38 f38Var) {
        super(f38Var.getDispatchMode());
        this.d = new HashMap();
        this.a = f38Var;
    }

    public final m38 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        m38 m38Var = (m38) map.get(windowInsetsAnimation);
        if (m38Var != null) {
            return m38Var;
        }
        m38 m38Var2 = new m38(0, null, 0L);
        m38Var2.a = new k38(windowInsetsAnimation);
        map.put(windowInsetsAnimation, m38Var2);
        return m38Var2;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.onEnd(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.onPrepare(a(windowInsetsAnimation));
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationL = ar5.l(list.get(size));
            m38 m38VarA = a(windowInsetsAnimationL);
            m38VarA.a.e(ar5.C(windowInsetsAnimationL));
            this.c.add(m38VarA);
        }
        return this.a.onProgress(h48.g(null, windowInsets), this.b).f();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        e38 e38VarOnStart = this.a.onStart(a(windowInsetsAnimation), new e38(bounds));
        e38VarOnStart.getClass();
        ar5.p();
        return ar5.j(e38VarOnStart.a.e(), e38VarOnStart.b.e());
    }
}
