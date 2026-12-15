package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gm implements pj2 {
    public final /* synthetic */ Object[] A;
    public final /* synthetic */ mh B;
    public final /* synthetic */ PromiseImpl x;
    public final /* synthetic */ im y;
    public final /* synthetic */ String z;

    public /* synthetic */ gm(PromiseImpl promiseImpl, im imVar, String str, Object[] objArr, mh mhVar) {
        this.x = promiseImpl;
        this.y = imVar;
        this.z = str;
        this.A = objArr;
        this.B = mhVar;
    }

    public final Object invoke() {
        CodedException unexpectedException;
        CodedException codedException;
        CodedException codedException2;
        PromiseImpl promiseImpl = this.x;
        im imVar = this.y;
        String str = this.z;
        try {
            imVar.h(this.A, promiseImpl, this.B);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                if (th instanceof CodedException) {
                    codedException2 = (CodedException) th;
                } else {
                    codedException2 = th instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th).getMessage(), ((ok0) th).getCause()) : new UnexpectedException(th);
                }
                throw new nk2(imVar.a, str, codedException2);
            } catch (Throwable th2) {
                if (promiseImpl.a.get()) {
                    throw th2;
                }
                if (th2 instanceof CodedException) {
                    codedException = (CodedException) th2;
                } else {
                    if (th2 instanceof ok0) {
                        ok0 ok0Var = (ok0) th2;
                        unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th2);
                    }
                    codedException = unexpectedException;
                }
                promiseImpl.g(codedException);
            }
        }
    }
}
