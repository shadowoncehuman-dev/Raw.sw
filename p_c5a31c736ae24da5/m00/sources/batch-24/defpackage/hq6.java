package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.testranker.android.MainActivity;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hq6 implements f6 {
    public Object x;

    public hq6(MainActivity mainActivity) {
        ba5 av6Var = Build.VERSION.SDK_INT >= 31 ? new av6(mainActivity) : new ba5(mainActivity);
        av6Var.y0();
        this.x = av6Var;
    }

    public static hq6 b(String str) {
        return new hq6((TextUtils.isEmpty(str) || str.length() > 1) ? pj8.y : uj8.e(str.charAt(0)));
    }

    public boolean a() {
        yg8 yg8Var = ((ni8) this.x).C;
        ni8.g(yg8Var);
        return Log.isLoggable(yg8Var.q1(), 3);
    }

    public boolean f(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.x;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.d;
        int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = nw7.a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        return true;
    }

    public /* synthetic */ hq6(Object obj) {
        this.x = obj;
    }
}
