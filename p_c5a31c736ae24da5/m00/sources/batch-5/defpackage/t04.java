package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t04 implements UIManagerListener {
    public WeakReference A;
    public Rect B;
    public boolean C;
    public final FrameLayout x;
    public final boolean y;
    public s04 z;

    public t04(FrameLayout frameLayout, boolean z) {
        this.x = frameLayout;
        this.y = z;
    }

    public final void a() {
        float y;
        int height;
        s04 s04Var = this.z;
        if (s04Var == null) {
            return;
        }
        FrameLayout frameLayout = this.x;
        uu5 uu5Var = (uu5) frameLayout.getChildAt(0);
        if (uu5Var == null) {
            return;
        }
        boolean z = this.y;
        int scrollX = z ? frameLayout.getScrollX() : frameLayout.getScrollY();
        int childCount = uu5Var.getChildCount();
        for (int i = s04Var.a; i < childCount; i++) {
            View childAt = uu5Var.getChildAt(i);
            if (z) {
                y = childAt.getX();
                height = childAt.getWidth();
            } else {
                y = childAt.getY();
                height = childAt.getHeight();
            }
            if (y + height > scrollX || i == uu5Var.getChildCount() - 1) {
                this.A = new WeakReference(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.B = rect;
                return;
            }
        }
    }

    public final UIManager b() {
        ReactContext reactContext = (ReactContext) this.x.getContext();
        if (reactContext == null) {
            a66.m("Required value was null.");
            return null;
        }
        UIManager uIManagerT = t73.t(reactContext);
        if (uIManagerT != null) {
            return uIManagerT;
        }
        a66.m("Required value was null.");
        return null;
    }

    public final void c() {
        if (this.C) {
            return;
        }
        this.C = true;
        b().addUIManagerEventListener(this);
    }

    public final void d() {
        if (this.C) {
            this.C = false;
            b().removeUIManagerEventListener(this);
        }
    }

    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void didMountItems(UIManager uIManager) {
        Rect rect;
        View view;
        uIManager.getClass();
        s04 s04Var = this.z;
        if (s04Var == null) {
            return;
        }
        Integer num = s04Var.b;
        WeakReference weakReference = this.A;
        if (weakReference == null || (rect = this.B) == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        Rect rect2 = new Rect();
        view.getHitRect(rect2);
        boolean z = this.y;
        FrameLayout frameLayout = this.x;
        if (z) {
            int i = rect2.left - rect.left;
            if (i != 0) {
                int scrollX = frameLayout.getScrollX();
                ct5 ct5Var = (ct5) frameLayout;
                ct5Var.b(i + scrollX, frameLayout.getScrollY());
                this.B = rect2;
                if (num == null || scrollX > num.intValue()) {
                    return;
                }
                ct5Var.c(0, frameLayout.getScrollY());
                return;
            }
            return;
        }
        int i2 = rect2.top - rect.top;
        if (i2 != 0) {
            int scrollY = frameLayout.getScrollY();
            ct5 ct5Var2 = (ct5) frameLayout;
            ct5Var2.b(frameLayout.getScrollX(), i2 + scrollY);
            this.B = rect2;
            if (num == null || scrollY > num.intValue()) {
                return;
            }
            ct5Var2.c(frameLayout.getScrollX(), 0);
        }
    }

    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
        UiThreadUtil.runOnUiThread(new lt1(20, this));
    }

    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
        a();
    }
}
