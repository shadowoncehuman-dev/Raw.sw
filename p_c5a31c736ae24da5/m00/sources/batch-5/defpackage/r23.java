package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ViewTreeObserver;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.enums.ContentFit;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r23 implements h77 {
    public gz2 A = gz2.z;
    public int B = -1;
    public int C = -1;
    public int D = -1;
    public int E = -1;
    public int F = -1;
    public ContentFit G;
    public h26 H;
    public final dr6 I;
    public final WeakReference x;
    public boolean y;
    public boolean z;

    public r23(WeakReference weakReference) {
        this.x = weakReference;
        this.I = new dr6(weakReference);
    }

    public final h26 c() {
        return this.H;
    }

    public final void d() {
        synchronized (this) {
            int i = this.F;
            if (i >= 0) {
                xq7.v(i, "[ExpoImage] load new image");
                this.F = -1;
            }
        }
    }

    public final void e(nq6 nq6Var) {
        dr6 dr6Var = this.I;
        dr6Var.getClass();
        dr6Var.b.remove(nq6Var);
    }

    public final void f(nq6 nq6Var) throws Throwable {
        if (this.x.get() == null) {
            nq6Var.g(Integer.MIN_VALUE, Integer.MIN_VALUE);
            return;
        }
        dr6 dr6Var = this.I;
        ArrayList arrayList = dr6Var.b;
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) dr6Var.a.get();
        if (expoImageViewWrapper == null) {
            return;
        }
        int iD = dr6Var.d();
        int iC = dr6Var.c();
        if ((iD > 0 || iD == Integer.MIN_VALUE) && (iC > 0 || iC == Integer.MIN_VALUE)) {
            nq6Var.g(iD, iC);
            return;
        }
        if (!arrayList.contains(nq6Var)) {
            arrayList.add(nq6Var);
        }
        if (dr6Var.c == null) {
            ViewTreeObserver viewTreeObserver = expoImageViewWrapper.getViewTreeObserver();
            ju0 ju0Var = new ju0(dr6Var);
            dr6Var.c = ju0Var;
            viewTreeObserver.addOnPreDrawListener(ju0Var);
        }
    }

    public final void g(h26 h26Var) {
        this.H = h26Var;
    }

    public final void i(Object obj) {
        Object obj2;
        Drawable drawable = (Drawable) obj;
        Object obj3 = this.x.get();
        if (obj3 == null) {
            d();
            Log.w("ExpoImage", "The `ExpoImageViewWrapper` was deallocated, but the target wasn't canceled in time.");
            return;
        }
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) obj3;
        h26 h26Var = this.H;
        boolean z = false;
        if (h26Var instanceof ThumbnailRequestCoordinator) {
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = (ThumbnailRequestCoordinator) h26Var;
            try {
                Field declaredField = thumbnailRequestCoordinator.getClass().getDeclaredField("full");
                declaredField.setAccessible(true);
                obj2 = declaredField.get(thumbnailRequestCoordinator);
            } catch (Throwable th) {
                Log.e("ExpoImage", "Couldn't receive the `full` field", th);
                obj2 = null;
            }
            h26 h26Var2 = (h26) obj2;
            if (h26Var2 != null && !h26Var2.isComplete()) {
                z = true;
            }
        }
        if (!z) {
            d();
        }
        expoImageViewWrapper.onResourceReady(this, drawable, z);
    }

    public final void j() {
        d();
    }

    public final void m() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.x.get();
        if (expoImageViewWrapper != null) {
            expoImageViewWrapper.onTargetCleared(this);
        }
    }

    public final void a() {
    }

    public final void b() {
    }

    public final void l() {
    }
}
