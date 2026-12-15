package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uk implements sg7 {
    public final /* synthetic */ int x;

    public /* synthetic */ uk(int i) {
        this.x = i;
    }

    public final rg7 a(vp2 vp2Var, li7 li7Var) {
        switch (this.x) {
            case 0:
                Type type = li7Var.b;
                boolean z = type instanceof GenericArrayType;
                if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
                return new vk(vp2Var, vp2Var.c(new li7(genericComponentType)), hl0.L(genericComponentType));
            case 1:
                if (li7Var.a == Date.class) {
                    return new pv6(2);
                }
                return null;
            case 2:
                if (li7Var.a == Object.class) {
                    return new xu4(vp2Var);
                }
                return null;
            case 3:
                if (li7Var.a == java.sql.Date.class) {
                    return new pv6(0);
                }
                return null;
            case 4:
                if (li7Var.a == Time.class) {
                    return new pv6(1);
                }
                return null;
            case 5:
                if (li7Var.a == Timestamp.class) {
                    return new qv6(vp2Var.c(new li7(Date.class)), 0);
                }
                return null;
            default:
                Class superclass = li7Var.a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                return new r14(superclass);
        }
    }
}
