package defpackage;

import android.os.Bundle;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lw5 implements br3 {
    public final /* synthetic */ int x;
    public final Object y;

    public lw5(ir3 ir3Var, cy6 cy6Var) {
        this.x = 5;
        ir3Var.getClass();
        cy6Var.getClass();
        this.y = cy6Var;
        ir3Var.a(this);
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        View view;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                fd6 fd6Var = (fd6) obj;
                if (uq3Var != uq3.ON_CREATE) {
                    p70.g("Next event must be ON_CREATE");
                    return;
                }
                gr3Var.j().f(this);
                Bundle bundleX = fd6Var.h().x("androidx.savedstate.Restarter");
                if (bundleX == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleX.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    a66.m("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, lw5.class.getClassLoader()).asSubclass(dd6.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(fd6Var instanceof zx7)) {
                                    jf4.i(fd6Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                yx7 yx7VarE = ((zx7) fd6Var).e();
                                d74 d74VarH = fd6Var.h();
                                yx7VarE.getClass();
                                LinkedHashMap linkedHashMap = yx7VarE.a;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    str2.getClass();
                                    tx7 tx7Var = (tx7) linkedHashMap.get(str2);
                                    if (tx7Var != null) {
                                        sn2.e(tx7Var, d74VarH, fd6Var.j());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    d74VarH.b0();
                                }
                            } catch (Exception e) {
                                a66.h(dr0.i("Failed to instantiate ", str), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        a66.h(dr0.j("Class ", str, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                xf2 xf2Var = (xf2) obj;
                if (((un0) xf2Var).B == null) {
                    qn0 qn0Var = (qn0) xf2Var.getLastNonConfigurationInstance();
                    if (qn0Var != null) {
                        ((un0) xf2Var).B = qn0Var.a;
                    }
                    if (((un0) xf2Var).B == null) {
                        ((un0) xf2Var).B = new yx7();
                    }
                }
                ((tn0) xf2Var).x.f(this);
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                new HashMap();
                ol2[] ol2VarArr = (ol2[]) obj;
                if (ol2VarArr.length > 0) {
                    ol2 ol2Var = ol2VarArr[0];
                    throw null;
                }
                if (ol2VarArr.length <= 0) {
                    return;
                }
                ol2 ol2Var2 = ol2VarArr[0];
                throw null;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (uq3Var != uq3.ON_STOP || (view = ((uf2) obj).e0) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                if (uq3Var != uq3.ON_CREATE) {
                    jf4.i(uq3Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    gr3Var.j().f(this);
                    ((bd6) obj).b();
                    return;
                }
            default:
                yv7 yv7Var = (yv7) obj;
                switch (zx6.a[uq3Var.ordinal()]) {
                    case 1:
                        yv7Var.c();
                        return;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        yv7Var.b();
                        return;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        yv7Var.d();
                        return;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        yv7Var.a();
                        return;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        gr3Var.j().f(this);
                        return;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        return;
                    default:
                        c82.b();
                        return;
                }
        }
    }

    public /* synthetic */ lw5(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
