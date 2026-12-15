package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f47 extends tw {
    public final dk2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f47(String str, kd[] kdVarArr, dk2 dk2Var) {
        super(str, kdVarArr);
        str.getClass();
        this.h = dk2Var;
    }

    @Override // defpackage.hd
    public final void a(mh mhVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        mhVar.getClass();
        str.getClass();
        WeakReference weakReference = new WeakReference(mhVar);
        boolean zD = d();
        boolean z = this.e;
        kd[] kdVarArr = this.b;
        ArrayList arrayList = new ArrayList(kdVarArr.length);
        for (kd kdVar : kdVarArr) {
            arrayList.add(((hh7) kdVar.c.getValue()).c());
        }
        jSDecoratorsBridgingObject.registerAsyncFunction(this.a, zD, z, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new fm(weakReference, str, this, mhVar, 13));
    }
}
