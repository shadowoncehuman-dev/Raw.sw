package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fl0 implements sg7 {
    public final /* synthetic */ int x;
    public final jm4 y;

    public /* synthetic */ fl0(jm4 jm4Var, int i) {
        this.x = i;
        this.y = jm4Var;
    }

    public static rg7 b(jm4 jm4Var, vp2 vp2Var, li7 li7Var, tc3 tc3Var) {
        rg7 rg7VarA;
        Object objT0 = jm4Var.j(new li7(tc3Var.value())).t0();
        boolean zNullSafe = tc3Var.nullSafe();
        if (objT0 instanceof rg7) {
            rg7VarA = (rg7) objT0;
        } else {
            if (!(objT0 instanceof sg7)) {
                q80.e("Invalid attempt to bind an instance of ", objT0.getClass().getName(), " as a @JsonAdapter for ", hl0.f0(li7Var.b), ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                return null;
            }
            rg7VarA = ((sg7) objT0).a(vp2Var, li7Var);
        }
        return (rg7VarA == null || !zNullSafe) ? rg7VarA : new qv6(rg7VarA, 3);
    }

    public final rg7 a(vp2 vp2Var, li7 li7Var) {
        Type[] actualTypeArguments;
        int i = this.x;
        Type type = Object.class;
        jm4 jm4Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Type type2 = li7Var.b;
                Class cls = li7Var.a;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                q23.h(Collection.class.isAssignableFrom(cls));
                Type typeA0 = hl0.a0(type2, cls, hl0.J(type2, cls, Collection.class), new HashMap());
                type = typeA0 instanceof ParameterizedType ? ((ParameterizedType) typeA0).getActualTypeArguments()[0] : Object.class;
                return new vk(vp2Var, type, vp2Var.c(new li7(type)), jm4Var.j(li7Var));
            case NotificationsService.ERROR_CODE /* 1 */:
                tc3 tc3Var = (tc3) li7Var.a.getAnnotation(tc3.class);
                if (tc3Var == null) {
                    return null;
                }
                return b(jm4Var, vp2Var, li7Var, tc3Var);
            default:
                Type type3 = li7Var.b;
                Class cls2 = li7Var.a;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type3 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    q23.h(Map.class.isAssignableFrom(cls2));
                    Type typeA1 = hl0.a0(type3, cls2, hl0.J(type3, cls2, Map.class), new HashMap());
                    actualTypeArguments = typeA1 instanceof ParameterizedType ? ((ParameterizedType) typeA1).getActualTypeArguments() : new Type[]{type, type};
                }
                Type type4 = actualTypeArguments[0];
                rg7 rg7VarC = (type4 == Boolean.TYPE || type4 == Boolean.class) ? vg7.c : vp2Var.c(new li7(type4));
                rg7 rg7VarC2 = vp2Var.c(new li7(actualTypeArguments[1]));
                ou4 ou4VarJ = jm4Var.j(li7Var);
                Type[] typeArr = actualTypeArguments;
                return new r14(this, vp2Var, typeArr[0], rg7VarC, typeArr[1], rg7VarC2, ou4VarJ);
        }
    }
}
