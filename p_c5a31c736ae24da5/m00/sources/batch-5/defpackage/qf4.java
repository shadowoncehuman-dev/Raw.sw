package defpackage;

import android.os.Trace;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qf4 {
    public final hf4 a;
    public final String b;
    public final mf4 c;
    public boolean d;
    public final z47 e = new z47(new gf4(1, this));

    public qf4(hf4 hf4Var, String str) {
        this.a = hf4Var;
        this.b = str;
        this.c = hf4Var.definition();
    }

    public static final void a(qf4 qf4Var, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, mh mhVar, p76 p76Var) {
        mh mhVar2;
        p76 p76Var2;
        jSDecoratorsBridgingObject.registerProperty("__expo_module_name__", false, new ExpectedType[0], new t92(qf4Var.c(), 2), false, new ExpectedType[0], null);
        mf4 mf4Var = qf4Var.c;
        su4 su4Var = mf4Var.b;
        jSDecoratorsBridgingObject.b(su4Var);
        String str = mf4Var.a;
        jSDecoratorsBridgingObject.c(su4Var, str, mhVar);
        jSDecoratorsBridgingObject.d(su4Var, mhVar);
        Map map = mf4Var.c;
        map.getClass();
        if (map.isEmpty()) {
            mhVar2 = mhVar;
            p76Var2 = p76Var;
        } else {
            Trace.beginSection(xq7.V("[ExpoModulesCore] Attaching view prototypes"));
            try {
                JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(p76Var.c());
                for (Map.Entry entry : map.entrySet()) {
                    mh mhVar3 = mhVar;
                    p76 p76Var3 = p76Var;
                    jSDecoratorsBridgingObject2.g((xw7) entry.getValue(), str, (String) entry.getKey(), mhVar3, p76Var3);
                    mhVar = mhVar3;
                    p76Var = p76Var3;
                }
                mhVar2 = mhVar;
                p76Var2 = p76Var;
                jSDecoratorsBridgingObject.registerObject("ViewPrototypes", jSDecoratorsBridgingObject2);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        List list = mf4Var.f;
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        Trace.beginSection(xq7.V("[ExpoModulesCore] Attaching classes"));
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSDecoratorsBridgingObject.a((nh0) it.next(), mhVar2, p76Var2);
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void b(String str, Object[] objArr, ij3 ij3Var) throws nk2 {
        CodedException unexpectedException;
        try {
            tw twVar = (tw) this.c.g.get(str);
            if (twVar == null) {
                throw new vd4("Method does not exist.", null);
            }
            if (twVar instanceof im) {
                ((im) twVar).h(objArr, ij3Var, this.a.getAppContext());
                return;
            }
            throw new IllegalStateException("Cannot call a " + twVar + " method in test context");
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof ok0) {
                ok0 ok0Var = (ok0) th;
                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new nk2(str, c(), unexpectedException);
        }
    }

    public final String c() {
        String str = this.b;
        return str == null ? this.c.a : str;
    }

    public final void d(fv1 fv1Var) {
        wu1 wu1Var = (wu1) this.c.d.get(fv1Var);
        if (wu1Var == null) {
            return;
        }
        fz fzVar = wu1Var instanceof fz ? (fz) wu1Var : null;
        if (fzVar != null) {
            fzVar.a.invoke();
        }
    }

    public final void e(fv1 fv1Var, Object obj, Object obj2) {
        wu1 wu1Var = (wu1) this.c.d.get(fv1Var);
        if (wu1Var == null) {
            return;
        }
        xu1 xu1Var = wu1Var instanceof xu1 ? (xu1) wu1Var : null;
        if (xu1Var != null) {
            xu1Var.a.invoke(obj, obj2);
        }
    }
}
