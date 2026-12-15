package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vk extends rg7 {
    public static final uk d = new uk(0);
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final Object c;

    public vk(vp2 vp2Var, rg7 rg7Var, Class cls) {
        this.b = new r14(vp2Var, rg7Var, cls);
        this.c = cls;
    }

    public final Object a(re3 re3Var) {
        int i = this.a;
        Collection collection = null;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                Class cls = (Class) obj2;
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                re3Var.t0();
                while (re3Var.hasNext()) {
                    arrayList.add(((rg7) ((r14) obj).c).a(re3Var));
                }
                re3Var.n0();
                int size = arrayList.size();
                if (!cls.isPrimitive()) {
                    return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
                }
                Object objNewInstance = Array.newInstance((Class<?>) cls, size);
                for (int i2 = 0; i2 < size; i2++) {
                    Array.set(objNewInstance, i2, arrayList.get(i2));
                }
                return objNewInstance;
            case 1:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                } else {
                    collection = (Collection) ((ou4) obj2).t0();
                    re3Var.t0();
                    while (re3Var.hasNext()) {
                        collection.add(((rg7) ((r14) obj).c).a(re3Var));
                    }
                    re3Var.n0();
                }
                return collection;
            default:
                Class cls2 = (Class) obj2;
                Object objA = ((tg7) obj).z.a(re3Var);
                if (objA == null || cls2.isInstance(objA)) {
                    return objA;
                }
                throw new te3("Expected a " + cls2.getName() + " but was " + objA.getClass().getName() + "; at path " + re3Var.q(true));
        }
    }

    public final void b(df3 df3Var, Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                if (obj == null) {
                    df3Var.w();
                } else {
                    df3Var.t0();
                    int length = Array.getLength(obj);
                    for (int i2 = 0; i2 < length; i2++) {
                        ((r14) obj2).b(df3Var, Array.get(obj, i2));
                    }
                    df3Var.n0();
                }
                break;
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    df3Var.w();
                } else {
                    df3Var.t0();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((r14) obj2).b(df3Var, it.next());
                    }
                    df3Var.n0();
                }
                break;
            default:
                ((tg7) obj2).z.b(df3Var, obj);
                break;
        }
    }

    public vk(vp2 vp2Var, Type type, rg7 rg7Var, ou4 ou4Var) {
        this.b = new r14(vp2Var, rg7Var, type);
        this.c = ou4Var;
    }

    public vk(tg7 tg7Var, Class cls) {
        this.b = tg7Var;
        this.c = cls;
    }
}
