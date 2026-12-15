package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class cc0 extends ic0 {
    public final /* synthetic */ int e = 0;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public cc0(Field field, boolean z, boolean z2) {
        Class cls = Void.TYPE;
        cls.getClass();
        super(field, cls, z2 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()});
        this.f = z;
    }

    @Override // defpackage.sb0
    public Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        d(objArr);
        ((Field) this.a).set(this.c != null ? zk.d0(objArr) : null, zk.l0(objArr));
        return Unit.INSTANCE;
    }

    @Override // defpackage.ic0
    public void d(Object[] objArr) {
        switch (this.e) {
            case BinaryTag.BOOLEAN /* 0 */:
                objArr.getClass();
                super.d(objArr);
                if (this.f && zk.l0(objArr) == null) {
                    p70.s("null is not allowed as a value for this property.");
                    break;
                }
                break;
            default:
                super.d(objArr);
                break;
        }
    }

    public Object f(Object obj, Object[] objArr) {
        objArr.getClass();
        return this.f ? Unit.INSTANCE : ((Method) this.a).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cc0(Method method, boolean z, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        genericReturnType.getClass();
        super(method, genericReturnType, z ? method.getDeclaringClass() : null, typeArr);
        this.f = genericReturnType.equals(Void.TYPE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ cc0(Method method, boolean z, int i) {
        z = (i & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        this(method, z, genericParameterTypes);
    }
}
