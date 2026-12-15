package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rs6 extends c8 {
    public View b;

    /* JADX WARN: Type inference failed for: r3v0, types: [qs6] */
    public final void a() {
        View view = this.b;
        WindowInsetsController windowInsetsControllerM = view != null ? ar5.m(view) : null;
        if (windowInsetsControllerM == null) {
            super.a();
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ?? r3 = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: qs6
            @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
            public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i) {
                atomicBoolean.set((i & 8) != 0);
            }
        };
        ar5.v(windowInsetsControllerM, r3);
        if (!atomicBoolean.get() && view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        ar5.B(windowInsetsControllerM, r3);
        ar5.A(windowInsetsControllerM, ar5.x());
    }

    public final void b() {
        View view = this.b;
        if (view != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
        }
        WindowInsetsController windowInsetsControllerM = view != null ? ar5.m(view) : null;
        if (windowInsetsControllerM != null) {
            ar5.u(windowInsetsControllerM, ar5.x());
        }
        super.b();
    }
}
