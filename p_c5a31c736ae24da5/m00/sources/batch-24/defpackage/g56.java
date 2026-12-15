package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g56 implements InvocationHandler {
    public final Object[] a = new Object[0];
    public final /* synthetic */ Class b;
    public final /* synthetic */ sa6 c;

    public g56(sa6 sa6Var, Class cls) {
        this.c = sa6Var;
        this.b = cls;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0065 */
    /* JADX WARN: Code duplicated, block: B:54:0x0074 */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        hv2 hv2VarB;
        Object obj2;
        Class cls = this.b;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.a;
        }
        Object[] objArr2 = objArr;
        kl4 kl4Var = i45.b;
        if (kl4Var.i(method)) {
            return kl4Var.h(method, cls, obj, objArr2);
        }
        sa6 sa6Var = this.c;
        while (true) {
            Object objPutIfAbsent = ((ConcurrentHashMap) sa6Var.y).get(method);
            if (objPutIfAbsent instanceof hv2) {
                hv2VarB = (hv2) objPutIfAbsent;
                break;
            }
            if (objPutIfAbsent == null) {
                Object obj3 = new Object();
                synchronized (obj3) {
                    try {
                        objPutIfAbsent = ((ConcurrentHashMap) sa6Var.y).putIfAbsent(method, obj3);
                        if (objPutIfAbsent != null) {
                            synchronized (objPutIfAbsent) {
                                try {
                                    obj2 = ((ConcurrentHashMap) sa6Var.y).get(method);
                                    if (obj2 == null) {
                                        hv2 hv2Var = (hv2) obj2;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            hv2VarB = hv2Var;
                            break;
                        }
                        try {
                            hv2VarB = hv2.b(sa6Var, cls, method);
                            ((ConcurrentHashMap) sa6Var.y).put(method, hv2VarB);
                            break;
                        } catch (Throwable th2) {
                            ((ConcurrentHashMap) sa6Var.y).remove(method);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    obj2 = ((ConcurrentHashMap) sa6Var.y).get(method);
                    if (obj2 == null) {
                        hv2 hv2Var2 = (hv2) obj2;
                        hv2VarB = hv2Var2;
                        break;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return hv2VarB.a(new wv4(hv2VarB.a, obj, objArr2, hv2VarB.b, hv2VarB.c), objArr2);
    }
}
