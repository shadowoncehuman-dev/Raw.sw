package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o53 extends f38 {
    public final View a;
    public int b;
    public int c;
    public final int[] d;

    public o53(View view) {
        super(0);
        this.d = new int[2];
        this.a = view;
    }

    public final void onEnd(m38 m38Var) {
        this.a.setTranslationY(0.0f);
    }

    public final void onPrepare(m38 m38Var) {
        View view = this.a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        this.b = iArr[1];
    }

    public final h48 onProgress(h48 h48Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m38 m38Var = (m38) it.next();
            if ((m38Var.a.d() & 8) != 0) {
                this.a.setTranslationY(ic.c(m38Var.a.c(), this.c, 0));
                break;
            }
        }
        return h48Var;
    }

    public final e38 onStart(m38 m38Var, e38 e38Var) {
        View view = this.a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        int i = this.b - iArr[1];
        this.c = i;
        view.setTranslationY(i);
        return e38Var;
    }
}
