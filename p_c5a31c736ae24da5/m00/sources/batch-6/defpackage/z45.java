package defpackage;

import android.media.AudioManager;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z45 implements Function1 {
    public final /* synthetic */ int x;
    public final Object y;

    public z45(if4 if4Var, am5 am5Var, bq6 bq6Var, ib3 ib3Var) {
        this.x = 1;
        this.y = if4Var;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0114 */
    /* JADX WARN: Code duplicated, block: B:55:0x012e */
    public final Object invoke(Object obj) {
        boolean zEquals;
        ei7 ei7VarI;
        int i = this.x;
        boolean z = false;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                AudioManager audioManager = ((a55) obj2).b;
                return y14.R(new Pair("interrupted", Boolean.valueOf((audioManager != null ? audioManager.getMode() : 0) != 0)));
            case 1:
                ((bo3) obj).getClass();
                af1.f((if4) obj2);
                return null;
            case 2:
                my5 my5Var = (my5) obj2;
                Method method = (Method) obj;
                if (!method.isSynthetic()) {
                    if (my5Var.a.isEnum()) {
                        String name = method.getName();
                        if (t73.d(name, "values")) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            parameterTypes.getClass();
                            if (parameterTypes.length == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (t73.d(name, "valueOf")) {
                            zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                        } else {
                            zEquals = false;
                        }
                        if (!zEquals) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                vn3 type = ((bs7) fb0Var.K().get(((bs7) obj2).D)).getType();
                type.getClass();
                return type;
            case 4:
                dz6 dz6Var = (dz6) obj2;
                di7 di7Var = (di7) obj;
                ai7 ai7Var = di7Var.a;
                ib3 ib3Var = di7Var.b;
                Set set = ib3Var.e;
                if (set != null && set.contains(ai7Var.a())) {
                    return dz6Var.f(ib3Var);
                }
                bq6 bq6VarZ = ai7Var.Z();
                bq6VarZ.getClass();
                LinkedHashSet<ai7> linkedHashSet = new LinkedHashSet();
                ml6.m(bq6VarZ, bq6VarZ, linkedHashSet, set);
                int iQ = y14.Q(il0.j0(linkedHashSet, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (ai7 ai7Var2 : linkedHashSet) {
                    if (set == null || !set.contains(ai7Var2)) {
                        Set set2 = ib3Var.e;
                        ei7VarI = ta4.i(ai7Var2, ib3Var, dz6Var, dz6Var.g(ai7Var2, ib3.a(ib3Var, null, false, set2 != null ? ml6.H(set2, ai7Var) : ml6.O(ai7Var), null, 47)));
                    } else {
                        ei7VarI = oi7.l(ai7Var2, ib3Var);
                    }
                    linkedHashMap.put(ai7Var2.o(), ei7VarI);
                }
                ji7 ji7Var = new ji7(new yy6(1, linkedHashMap));
                List upperBounds = ai7Var.getUpperBounds();
                upperBounds.getClass();
                fl6 fl6VarO = dz6Var.o(ji7Var, upperBounds, ib3Var);
                if (fl6VarO.x.isEmpty()) {
                    return dz6Var.f(ib3Var);
                }
                if (fl6VarO.x.F == 1) {
                    return (vn3) gl0.Q0(fl6VarO);
                }
                p70.s("Should only be one computed upper bound if no need to intersect all bounds");
                return null;
            default:
                vn3 vn3Var = (vn3) obj2;
                ((nf4) obj).getClass();
                return vn3Var;
        }
    }

    public /* synthetic */ z45(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
