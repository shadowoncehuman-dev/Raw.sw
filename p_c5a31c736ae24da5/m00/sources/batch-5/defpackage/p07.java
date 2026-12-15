package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManager;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p07 implements ll1, yw7, xw4 {
    public Object x;
    public Object y;

    public /* synthetic */ p07(Object obj, Object obj2) {
        this.x = obj;
        this.y = obj2;
    }

    public void a(MenuItem menuItem, v67 v67Var) {
        View childAt;
        menuItem.getClass();
        v67Var.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            gu5.w(menuItem, v67Var.getTabBarItemAccessibilityLabel());
        }
        int itemId = menuItem.getItemId();
        ViewGroup menuViewGroup = ((wy0) this.x).getMenuViewGroup();
        menuViewGroup.getClass();
        int i = 0;
        while (true) {
            if (i >= menuViewGroup.getChildCount()) {
                childAt = null;
                break;
            }
            int i2 = i + 1;
            childAt = menuViewGroup.getChildAt(i);
            if (childAt == null) {
                a66.a();
                return;
            } else if (childAt.getId() == itemId) {
                break;
            } else {
                i = i2;
            }
        }
        if (childAt != null) {
            childAt.setTag(v67Var.getTabBarItemTestID());
            nw7.p(childAt, new vs5(11, v67Var));
        }
    }

    public void c() {
        rw5 rw5Var = (rw5) this.x;
        synchronized (rw5Var) {
            rw5Var.z = rw5Var.x.length;
        }
    }

    public void g(x10 x10Var, Bitmap bitmap) throws IOException {
        IOException iOException = ((ov1) this.y).y;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            x10Var.g(bitmap);
            throw iOException;
        }
    }

    public void o0(View view, String str, Object obj) {
        view.getClass();
        str.getClass();
        bx7 bx7Var = (bx7) this.y;
        ViewManager viewManager = (ViewManager) this.x;
        bx7Var.getClass();
        rx7 rx7Var = (rx7) bx7Var.a.get(str);
        if (rx7Var != null) {
            String str2 = rx7Var.a;
            try {
                Context context = view.getContext();
                context.getClass();
                Object objA = rx7Var.a(obj, context);
                Integer num = rx7Var.d;
                Method method = rx7Var.c;
                if (num == null) {
                    method.invoke(viewManager, view, objA);
                } else {
                    method.invoke(viewManager, view, num, objA);
                }
            } catch (Throwable th) {
                g12.e(ViewManager.class, "Error while updating prop " + str2, th);
                throw new JSApplicationIllegalArgumentException(pa3.l("Error while updating property '", str2, "' of a view managed by: ", viewManager.getName()), th);
            }
        }
    }

    public void onComplete(p77 p77Var) {
        ((Map) ((ca7) this.y).y).remove((t77) this.x);
    }

    /* JADX INFO: renamed from: y, reason: from bridge method before code generation */
    public void i0(View view, String str, ReadableArray readableArray) {
        view.getClass();
        str.getClass();
        readableArray.getClass();
    }

    public /* synthetic */ p07(Object obj, Object obj2, boolean z) {
        this.y = obj;
        this.x = obj2;
    }

    public p07(ax5 ax5Var) {
        this.x = ax5Var;
    }
}
