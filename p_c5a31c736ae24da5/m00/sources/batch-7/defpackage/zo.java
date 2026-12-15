package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zo extends y46 implements Function2 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.y = i;
        this.B = obj;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.y;
        Object obj2 = this.B;
        switch (i) {
            case 0:
                zo zoVar = new zo(0, rt0Var, (bq) obj2);
                zoVar.A = obj;
                return zoVar;
            default:
                zo zoVar2 = new zo(1, rt0Var, (View) obj2);
                zoVar2.A = obj;
                return zoVar2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        ej6 ej6Var = (ej6) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.y) {
            case 0:
                break;
        }
        return ((zo) create(ej6Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.y;
        ov0 ov0Var = ov0.x;
        Object obj2 = this.B;
        switch (i) {
            case 0:
                bq bqVar = (bq) obj2;
                ej6 ej6Var = (ej6) this.A;
                int i2 = this.z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                    } else {
                        if (i2 != 2) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj);
                    }
                    return Unit.INSTANCE;
                }
                tn2.C(obj);
                Collection collectionValues = bqVar.c.values();
                collectionValues.getClass();
                this.A = ej6Var;
                this.z = 1;
                if (ej6Var.c(collectionValues, this) == ov0Var) {
                    return ov0Var;
                }
                Collection collectionValues2 = bqVar.e.values();
                collectionValues2.getClass();
                this.A = null;
                this.z = 2;
                if (ej6Var.c(collectionValues2, this) == ov0Var) {
                    return ov0Var;
                }
                return Unit.INSTANCE;
            default:
                View view = (View) obj2;
                int i3 = this.z;
                if (i3 == 0) {
                    tn2.C(obj);
                    ej6 ej6Var2 = (ej6) this.A;
                    this.A = ej6Var2;
                    this.z = 1;
                    ej6Var2.b(view, this);
                    return ov0Var;
                }
                if (i3 == 1) {
                    ej6 ej6Var3 = (ej6) this.A;
                    tn2.C(obj);
                    if (view instanceof ViewGroup) {
                        this.A = null;
                        this.z = 2;
                        ej6Var3.getClass();
                        Object objD = ej6Var3.d(new yo0(new a3(7, (ViewGroup) view)), this);
                        if (objD != ov0Var) {
                            objD = Unit.INSTANCE;
                        }
                        if (objD == ov0Var) {
                            return ov0Var;
                        }
                    }
                } else {
                    if (i3 != 2) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
