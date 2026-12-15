package expo.modules.kotlin.sharedobjects;

import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "", "getSharedObjectId", "()I", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SharedObject {
    public int x = 0;
    public WeakReference y;

    public SharedObject(p76 p76Var) {
        this.y = new WeakReference(p76Var);
    }

    /* JADX INFO: renamed from: getSharedObjectId, reason: from getter */
    private final int getX() {
        return this.x;
    }

    public final void m0(String str, Object obj) {
        str.getClass();
        o0(str, new Object[]{obj});
    }

    public final void o0(String str, Object[] objArr) {
        p76 p76Var;
        SharedObject sharedObjectZ;
        int i = this.x;
        p76 p76Var2 = (p76) this.y.get();
        JavaScriptWeakObject javaScriptWeakObject = null;
        if (p76Var2 != null && (sharedObjectZ = p76Var2.e().Z(i)) != null) {
            qi2 qi2VarE = p76Var2.e();
            qi2VarE.getClass();
            synchronized (qi2VarE) {
                Pair pair = (Pair) ((LinkedHashMap) qi2VarE.A).get(new rn6(sharedObjectZ.x));
                javaScriptWeakObject = pair != null ? (JavaScriptWeakObject) pair.y : null;
            }
        }
        if (javaScriptWeakObject == null || (p76Var = (p76) this.y.get()) == null) {
            return;
        }
        JSIContext jSIContextD = p76Var.d();
        try {
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList.add(uo4.h(2, obj));
            }
            JNIUtils.emitEvent(javaScriptWeakObject, jSIContextD, str, arrayList.toArray(new Object[0]));
        } catch (Throwable th) {
            lx3 lx3Var = su0.a;
            String str2 = "Unable to send event '" + str + "' by shared object of type " + getClass().getSimpleName();
            lx3Var.getClass();
            lx3Var.b(ix3.D, str2, th);
        }
    }

    public int q0() {
        return 0;
    }

    public final mh u0() {
        p76 p76Var = (p76) this.y.get();
        if (p76Var != null) {
            return p76Var.a();
        }
        return null;
    }

    public void x0() {
        Z();
    }

    public void Z() {
    }
}
