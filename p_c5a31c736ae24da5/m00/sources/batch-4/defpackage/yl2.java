package defpackage;

import io.sentry.a2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class yl2 extends t3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, yl2> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected bm7 unknownFields;

    public yl2() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
        this.memoizedSerializedSize = -1;
        this.unknownFields = bm7.f;
    }

    public static yl2 d(Class cls) {
        yl2 yl2Var = defaultInstanceMap.get(cls);
        if (yl2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                yl2Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                c82.m("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (yl2Var != null) {
            return yl2Var;
        }
        yl2 yl2Var2 = (yl2) ((yl2) zm7.d(cls)).c(6);
        if (yl2Var2 != null) {
            defaultInstanceMap.put(cls, yl2Var2);
            return yl2Var2;
        }
        a2.f();
        return null;
    }

    public static Object e(Method method, yl2 yl2Var, Object... objArr) {
        try {
            return method.invoke(yl2Var, objArr);
        } catch (IllegalAccessException e) {
            a66.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            a66.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(yl2 yl2Var, boolean z) {
        byte bByteValue = ((Byte) yl2Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        rg5 rg5Var = rg5.c;
        rg5Var.getClass();
        boolean zD = rg5Var.a(yl2Var.getClass()).d(yl2Var);
        if (z) {
            yl2Var.c(2);
        }
        return zD;
    }

    public static void j(Class cls, yl2 yl2Var) {
        yl2Var.h();
        defaultInstanceMap.put(cls, yl2Var);
    }

    @Override // defpackage.t3
    public final int a(ud6 ud6Var) {
        int i;
        int i2;
        if (g()) {
            if (ud6Var == null) {
                rg5 rg5Var = rg5.c;
                rg5Var.getClass();
                i2 = rg5Var.a(getClass()).i(this);
            } else {
                i2 = ud6Var.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            a66.m(pa3.g(i2, "serialized size must be non-negative, was "));
            return UNINITIALIZED_HASH_CODE;
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (ud6Var == null) {
            rg5 rg5Var2 = rg5.c;
            rg5Var2.getClass();
            i = rg5Var2.a(getClass()).i(this);
        } else {
            i = ud6Var.i(this);
        }
        k(i);
        return i;
    }

    @Override // defpackage.t3
    public final void b(vk0 vk0Var) {
        rg5 rg5Var = rg5.c;
        rg5Var.getClass();
        ud6 ud6VarA = rg5Var.a(getClass());
        pm4 pm4Var = vk0Var.a;
        if (pm4Var == null) {
            pm4Var = new pm4(vk0Var);
        }
        ud6VarA.g(this, pm4Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        rg5 rg5Var = rg5.c;
        rg5Var.getClass();
        return rg5Var.a(getClass()).e(this, (yl2) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            rg5 rg5Var = rg5.c;
            rg5Var.getClass();
            return rg5Var.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            rg5 rg5Var2 = rg5.c;
            rg5Var2.getClass();
            this.memoizedHashCode = rg5Var2.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    public final yl2 i() {
        return (yl2) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            a66.m(pa3.g(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = sc4.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        sc4.c(this, sb, UNINITIALIZED_HASH_CODE);
        return sb.toString();
    }
}
