package defpackage;

import android.os.Looper;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.jni.worklets.Worklet;
import io.sentry.a2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wa3 extends jp4 {
    public final /* synthetic */ int a;
    public final Object b;

    public wa3(lh7 lh7Var, int i) {
        this.a = i;
        lh7Var.getClass();
        switch (i) {
            case 1:
                this.b = lh7Var;
                break;
            default:
                this.b = lh7Var;
                break;
        }
    }

    public final boolean a() {
        switch (this.a) {
        }
        return false;
    }

    public final ExpectedType c() {
        switch (this.a) {
            case 0:
                return new ExpectedType(new aw0[]{aw0.S});
            case 1:
                return new ExpectedType(new aw0[]{aw0.B, aw0.Q});
            default:
                return ((a80) this.b).c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [dr1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    public final Object d(Object obj, mh mhVar, boolean z) throws uv1, zv1, aw1 {
        View viewResolveView;
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                JavaScriptFunction javaScriptFunction = (JavaScriptFunction) obj;
                lh7 lh7Var = (lh7) obj2;
                em5 em5Var = lh7Var.a;
                boolean z2 = em5Var instanceof cm5;
                ?? arrayList = dr1.x;
                if (!z2) {
                    if (em5Var instanceof bm5) {
                        ArrayList arrayList2 = ((bm5) em5Var).d;
                        arrayList = new ArrayList(il0.j0(arrayList2, 10));
                        int i2 = 0;
                        for (Object obj3 : arrayList2) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList.add(new lh7((em5) obj3, new kp(i2, 2, lh7Var)));
                            i2 = i3;
                        }
                    } else if (!t73.d(em5Var, dm5.a)) {
                        c82.b();
                        return null;
                    }
                }
                Object objB0 = gl0.B0(arrayList);
                if (objB0 != null) {
                    return javaScriptFunction;
                }
                p70.s("Required value was null.");
                return null;
            case 1:
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    String name = Thread.currentThread().getName();
                    name.getClass();
                    String name2 = Looper.getMainLooper().getThread().getName();
                    name2.getClass();
                    throw new uv1(name, name2);
                }
                int iIntValue = ((Integer) obj).intValue();
                r04 r04Var = mhVar.b;
                if (r04Var == null) {
                    throw new zv1();
                }
                ReactApplicationContext reactApplicationContextF = r04Var.f();
                if (reactApplicationContextF != null) {
                    UIManager uIManagerT = t73.t(reactApplicationContextF);
                    viewResolveView = uIManagerT != null ? uIManagerT.resolveView(iIntValue) : null;
                    if (viewResolveView == null) {
                        viewResolveView = null;
                    }
                } else {
                    viewResolveView = null;
                }
                if (viewResolveView != null) {
                    return viewResolveView;
                }
                Class clsA = ((lh7) obj2).a.a();
                clsA.getClass();
                throw new aw1("Unable to find the " + clsA + " view with tag " + iIntValue, null);
            default:
                Serializable serializable = (Serializable) ((a80) obj2).d(obj, mhVar, z);
                wj6 wj6Var = serializable.x;
                if (wj6Var == wj6.Worklet) {
                    return new Worklet(serializable);
                }
                a2.k(wj6Var, ".", "Expected Serializable of type Worklet but got ");
                return null;
        }
    }

    public wa3(a80 a80Var) {
        this.a = 2;
        this.b = a80Var;
    }
}
