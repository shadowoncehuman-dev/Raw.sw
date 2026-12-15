package defpackage;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.InvalidArgsNumberException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hd {
    public final String a;
    public final kd[] b;
    public boolean c;
    public lh7 d;
    public boolean e;
    public final int f;

    public hd(String str, kd[] kdVarArr) {
        List listY0;
        str.getClass();
        this.a = str;
        this.b = kdVarArr;
        this.e = true;
        if (kdVarArr.length == 0) {
            listY0 = dr1.x;
        } else {
            listY0 = zk.y0(kdVarArr);
            Collections.reverse(listY0);
        }
        Iterator it = listY0.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (!((kd) it.next()).a.a.isNullable()) {
                break;
            } else {
                i++;
            }
        }
        this.f = i >= 0 ? this.b.length - i : 0;
    }

    public static Object[] b(hd hdVar, Object[] objArr, mh mhVar) throws yj, InvalidArgsNumberException {
        CodedException unexpectedException;
        CodedException codedException;
        kd[] kdVarArr = hdVar.b;
        mhVar.getClass();
        int i = hdVar.f;
        if (i > objArr.length || objArr.length > kdVarArr.length) {
            int length = objArr.length;
            int length2 = kdVarArr.length;
            throw new InvalidArgsNumberException(i < length2 ? dr0.l(dr0.n(length, "Received ", length2, " arguments, but ", " was expected and at least "), i, " is required") : dr0.f(length, "Received ", length2, " arguments, but ", " was expected"), null);
        }
        Object[] objArr2 = kdVarArr.length == objArr.length ? objArr : new Object[kdVarArr.length];
        int length3 = objArr.length;
        for (int i2 = 0; i2 < length3; i2++) {
            Object obj = objArr[i2];
            kd kdVar = kdVarArr[i2];
            try {
                kdVar.getClass();
                z47 z47Var = kdVar.c;
                objArr2[i2] = (!((hh7) z47Var.getValue()).a() || (obj instanceof Dynamic)) ? ((hh7) z47Var.getValue()).b(obj, mhVar, false) : obj;
            } catch (Throwable th) {
                if (th instanceof CodedException) {
                    codedException = (CodedException) th;
                } else {
                    if (th instanceof ok0) {
                        ok0 ok0Var = (ok0) th;
                        unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    codedException = unexpectedException;
                }
                lh7 lh7Var = kdVar.a;
                String strValueOf = String.valueOf(obj != null ? obj.getClass() : null);
                lh7Var.getClass();
                int i3 = i2 + 1;
                int i4 = i3 % 100;
                String str = "th";
                if (11 > i4 || i4 >= 14) {
                    int i5 = i3 % 10;
                    if (i5 == 1) {
                        str = "st";
                    } else if (i5 == 2) {
                        str = "nd";
                    } else if (i5 == 3) {
                        str = "rd";
                    }
                }
                StringBuilder sb = new StringBuilder("The ");
                sb.append(i3 + str);
                sb.append(" argument cannot be cast to type ");
                sb.append(lh7Var);
                sb.append(" (received ");
                throw new yj(bv0.j(sb, strValueOf, ")"), codedException);
            }
        }
        return objArr2;
    }

    public abstract void a(mh mhVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str);

    public final ArrayList c() {
        kd[] kdVarArr = this.b;
        ArrayList arrayList = new ArrayList(kdVarArr.length);
        for (kd kdVar : kdVarArr) {
            arrayList.add(((hh7) kdVar.c.getValue()).c());
        }
        return arrayList;
    }

    public final boolean d() {
        kd kdVar;
        lh7 lh7Var;
        Class clsA;
        em5 em5Var;
        Class clsA2;
        if (!this.c || (kdVar = (kd) zk.e0(this.b)) == null || (lh7Var = kdVar.a) == null || (clsA = lh7Var.a.a()) == null) {
            return false;
        }
        if (clsA.equals(JavaScriptObject.class)) {
            return true;
        }
        lh7 lh7Var2 = this.d;
        if (lh7Var2 == null || (em5Var = lh7Var2.a) == null || (clsA2 = em5Var.a()) == null) {
            return false;
        }
        return clsA.equals(clsA2);
    }

    public final void e() {
        this.c = true;
    }

    public final void f(lh7 lh7Var) {
        this.d = lh7Var;
    }
}
