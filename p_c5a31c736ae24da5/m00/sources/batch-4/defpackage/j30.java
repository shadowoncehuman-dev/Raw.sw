package defpackage;

import kotlin.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j30 extends im {
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j30(String str, kd[] kdVarArr, Function1 function1, int i) {
        super(str, kdVarArr, function1, 1);
        this.j = i;
    }

    @Override // defpackage.im
    public final void h(Object[] objArr, cd5 cd5Var, mh mhVar) {
        int i = this.j;
        Function function = this.i;
        mhVar.getClass();
        switch (i) {
            case 0:
                cd5Var.a(((Boolean) ((Function1) function).invoke(hd.b(this, objArr, mhVar))).booleanValue());
                break;
            case 1:
                cd5Var.c(((Number) ((Function1) function).invoke(hd.b(this, objArr, mhVar))).doubleValue());
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                cd5Var.d(((Number) ((Function1) function).invoke(hd.b(this, objArr, mhVar))).floatValue());
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                cd5Var.b(((Number) ((Function1) function).invoke(hd.b(this, objArr, mhVar))).intValue());
                break;
            default:
                cd5Var.resolve((String) ((Function1) function).invoke(hd.b(this, objArr, mhVar)));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j30(String str, kd[] kdVarArr, Function1 function1, boolean z, int i) {
        super(str, kdVarArr, function1, 1);
        this.j = i;
    }
}
