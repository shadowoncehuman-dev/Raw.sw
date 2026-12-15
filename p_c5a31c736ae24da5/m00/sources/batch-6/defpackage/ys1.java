package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Enumerable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ys1 extends no1 {
    public final Class a;
    public final Enum[] b;
    public final ArrayList c;

    public ys1(Class cls) {
        this.a = cls;
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            p70.s("Passed type is not an enum type");
            throw null;
        }
        Enum[] enumArr = (Enum[]) enumConstants;
        if (enumArr.length == 0) {
            p70.s("Passed enum type is empty");
            throw null;
        }
        this.b = enumArr;
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                arrayList.add(field);
            }
        }
        this.c = arrayList;
        if (Enumerable.class.isAssignableFrom(this.a)) {
            return;
        }
        su0.a.a("Enum '" + this.a.getSimpleName() + "' should inherit from " + iz5.a.b(Enumerable.class) + ".");
    }

    public final boolean a() {
        return false;
    }

    public final ExpectedType c() {
        return new ExpectedType(new aw0[]{aw0.F, aw0.B});
    }

    public final Object e(Object obj, mh mhVar, boolean z) throws z33 {
        ArrayList arrayList = this.c;
        boolean zIsEmpty = arrayList.isEmpty();
        Enum[] enumArr = this.b;
        if (zIsEmpty) {
            return h((String) obj, enumArr);
        }
        if (arrayList.size() == 1) {
            return g(obj, enumArr, (Field) gl0.B0(arrayList));
        }
        throw new z33(obj.getClass(), this.a);
    }

    public final Object f(Dynamic dynamic, mh mhVar, boolean z) throws DynamicCastException, z33 {
        ArrayList arrayList = this.c;
        boolean zIsEmpty = arrayList.isEmpty();
        Enum[] enumArr = this.b;
        Class cls = String.class;
        if (zIsEmpty) {
            String strAsString = dynamic.asString();
            if (strAsString != null) {
                return h(strAsString, enumArr);
            }
            throw new DynamicCastException(dr0.j("Could not cast dynamic value to '", cls.getCanonicalName(), "'."), null);
        }
        if (arrayList.size() == 1) {
            return g(dynamic, enumArr, (Field) gl0.B0(arrayList));
        }
        ReadableType type = dynamic.getType();
        type.getClass();
        switch (hv5.a[type.ordinal()]) {
            case 1:
                cls = Object.class;
                break;
            case 2:
                cls = Boolean.TYPE;
                break;
            case 3:
                cls = Number.class;
                break;
            case 4:
                break;
            case 5:
                cls = ReadableMap.class;
                break;
            case 6:
                cls = ReadableArray.class;
                break;
            default:
                c82.b();
                return null;
        }
        throw new z33(cls, this.a);
    }

    public final Enum g(Object obj, Enum[] enumArr, Field field) {
        Object objValueOf;
        Enum r4;
        field.setAccessible(true);
        Class<?> type = field.getType();
        type.getClass();
        if (obj instanceof Dynamic) {
            objValueOf = type.equals(String.class) ? ((Dynamic) obj).asString() : Integer.valueOf(((Dynamic) obj).asInt());
        } else if (type.equals(String.class)) {
            objValueOf = (String) obj;
        } else {
            objValueOf = obj instanceof Double ? Integer.valueOf((int) ((Number) obj).doubleValue()) : (Integer) obj;
        }
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r4 = null;
                break;
            }
            r4 = enumArr[i];
            if (t73.d(field.get(r4), objValueOf)) {
                break;
            }
            i++;
        }
        if (r4 != null) {
            return r4;
        }
        String simpleName = this.a.getSimpleName();
        String name = field.getName();
        StringBuilder sb = new StringBuilder("Couldn't convert '");
        sb.append(obj);
        sb.append("' to ");
        sb.append(simpleName);
        sb.append(" where ");
        p70.q(bv0.j(sb, name, " is the enum parameter"));
        return null;
    }

    public final Enum h(String str, Enum[] enumArr) throws xs1 {
        Enum r3;
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r3 = null;
                break;
            }
            r3 = enumArr[i];
            if (t73.d(r3.name(), str)) {
                break;
            }
            i++;
        }
        if (r3 != null) {
            return r3;
        }
        throw new xs1("'" + ((Object) str) + "' is not present in " + this.a.getSimpleName() + " enum, it must be one of: " + zk.k0(enumArr, ", ", null, null, new ul(18), 30), null);
    }
}
