package defpackage;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface cl4 {
    boolean a();

    boolean b(List list, fl4 fl4Var);

    boolean c(MotionEvent motionEvent);

    boolean d();

    void e(fl4 fl4Var, int i);

    void f(fl4 fl4Var);

    boolean g();

    default boolean h(View view) {
        view.getClass();
        return view.isPressed();
    }

    void i(MotionEvent motionEvent);

    Boolean j(mm2 mm2Var);

    boolean k(boolean z);

    Boolean l(View view, MotionEvent motionEvent);

    void m(MotionEvent motionEvent);
}
