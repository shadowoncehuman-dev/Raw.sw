package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class im extends tw {
    public final /* synthetic */ int h;
    public final Function i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im(String str, kd[] kdVarArr, Function function, int i) {
        super(str, kdVarArr);
        this.h = i;
        this.i = function;
    }

    public final void a(mh mhVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        mhVar.getClass();
        str.getClass();
        WeakReference weakReference = new WeakReference(mhVar);
        boolean zD = d();
        boolean z = ((hd) this).e;
        kd[] kdVarArr = ((hd) this).b;
        ArrayList arrayList = new ArrayList(kdVarArr.length);
        for (kd kdVar : kdVarArr) {
            arrayList.add(((hh7) kdVar.c.getValue()).c());
        }
        jSDecoratorsBridgingObject.registerAsyncFunction(((hd) this).a, zD, z, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new fm(weakReference, str, this, mhVar, 0));
    }

    public void h(Object[] objArr, cd5 cd5Var, mh mhVar) {
        int i = this.h;
        Function function = this.i;
        mhVar.getClass();
        switch (i) {
            case 0:
                ((Function2) function).invoke(hd.b(this, objArr, mhVar), cd5Var);
                break;
            default:
                cd5Var.resolve(((Function1) function).invoke(hd.b(this, objArr, mhVar)));
                break;
        }
    }
}
