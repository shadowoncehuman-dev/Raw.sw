package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import expo.modules.haptics.HapticsModule;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m21 extends i47 implements Function1 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m21(int i, rt0 rt0Var, Object obj) {
        super(1, rt0Var);
        this.x = i;
        this.z = obj;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                return new m21(0, rt0Var, (vn6) obj);
            case 1:
                return new m21(1, rt0Var, (fy0) obj);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new m21(2, rt0Var, (HapticsModule) obj);
            default:
                return new m21(3, rt0Var, (uk4) obj);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                break;
        }
        return ((m21) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Context context;
        int i = this.x;
        Object obj2 = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return Unit.INSTANCE;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                vn6 vn6Var = (vn6) obj2;
                this.y = 1;
                SharedPreferences.Editor editorEdit = ((SharedPreferences) vn6Var.e.getValue()).edit();
                Set set = vn6Var.f;
                if (set == null) {
                    editorEdit.clear();
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        editorEdit.remove((String) it.next());
                    }
                }
                if (!editorEdit.commit()) {
                    c82.l("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) vn6Var.e.getValue()).getAll().isEmpty() && (context = vn6Var.c) != null) {
                    tn6.a(context, vn6Var.d);
                }
                if (set != null) {
                    set.clear();
                }
                if (Unit.INSTANCE == ov0Var) {
                    return ov0Var;
                }
                return Unit.INSTANCE;
            case 1:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object objInvoke = ((fy0) obj2).invoke(this);
                    return objInvoke == ov0Var ? ov0Var : objInvoke;
                }
                if (i3 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    if (((HapticsModule) obj2).selectionAsync(this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i4 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object columnNamesAsync = ((uk4) obj2).getColumnNamesAsync(this);
                    return columnNamesAsync == ov0Var ? ov0Var : columnNamesAsync;
                }
                if (i5 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
