package defpackage;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class xe2 implements wt0 {
    public final ArrayList x = new ArrayList(2);

    public final void a(Object obj, String str) {
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                wt0 wt0Var = (wt0) arrayList.get(i);
                if (wt0Var != null) {
                    wt0Var.a(obj, str);
                }
            } catch (Exception e) {
                c("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    public final synchronized void b(wt0 wt0Var) {
        this.x.add(wt0Var);
    }

    public final synchronized void c(String str, Exception exc) {
        Log.e("FdingControllerListener", str, exc);
    }

    public final synchronized void d(String str, Object obj, Animatable animatable) {
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            try {
                wt0 wt0Var = (wt0) this.x.get(i);
                if (wt0Var != null) {
                    wt0Var.d(str, obj, animatable);
                }
            } catch (Exception e) {
                c("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    public final synchronized void g(String str, Throwable th) {
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            try {
                wt0 wt0Var = (wt0) this.x.get(i);
                if (wt0Var != null) {
                    wt0Var.g(str, th);
                }
            } catch (Exception e) {
                c("InternalListener exception in onFailure", e);
            }
        }
    }

    public final synchronized void h(Object obj, String str) {
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            try {
                wt0 wt0Var = (wt0) this.x.get(i);
                if (wt0Var != null) {
                    wt0Var.h(obj, str);
                }
            } catch (Exception e) {
                c("InternalListener exception in onSubmit", e);
            }
        }
    }

    public final synchronized void j(String str) {
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            try {
                wt0 wt0Var = (wt0) this.x.get(i);
                if (wt0Var != null) {
                    wt0Var.j(str);
                }
            } catch (Exception e) {
                c("InternalListener exception in onRelease", e);
            }
        }
    }

    public final synchronized void n(String str, Throwable th) {
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            try {
                wt0 wt0Var = (wt0) this.x.get(i);
                if (wt0Var != null) {
                    wt0Var.n(str, th);
                }
            } catch (Exception e) {
                c("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }
}
