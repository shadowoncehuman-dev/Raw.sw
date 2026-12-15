package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e47 extends i47 implements Function2 {
    public nv0 A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ PromiseImpl D;
    public final /* synthetic */ f47 E;
    public final /* synthetic */ String F;
    public final /* synthetic */ Object[] G;
    public final /* synthetic */ mh H;
    public f47 x;
    public String y;
    public PromiseImpl z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e47(PromiseImpl promiseImpl, f47 f47Var, String str, Object[] objArr, mh mhVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.D = promiseImpl;
        this.E = f47Var;
        this.F = str;
        this.G = objArr;
        this.H = mhVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        e47 e47Var = new e47(this.D, this.E, this.F, this.G, this.H, rt0Var);
        e47Var.C = obj;
        return e47Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((e47) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [e47, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v8, types: [hd] */
    public final Object invokeSuspend(Object obj) {
        ok0 th;
        CodedException unexpectedException;
        CodedException codedException;
        CodedException codedException2;
        PromiseImpl promiseImpl;
        nv0 nv0Var = (nv0) this.C;
        int i = this.B;
        ?? r3 = 1;
        PromiseImpl promiseImpl2 = this.D;
        try {
            try {
                if (i == 0) {
                    tn2.C(obj);
                    f47 f47Var = this.E;
                    String str = this.F;
                    Object[] objArr = this.G;
                    mh mhVar = this.H;
                    try {
                        dk2 dk2Var = f47Var.h;
                        Object[] objArrB = hd.b(f47Var, objArr, mhVar);
                        this.C = null;
                        this.x = f47Var;
                        this.y = str;
                        this.z = promiseImpl2;
                        this.A = nv0Var;
                        this.B = 1;
                        Object objG = dk2Var.g(nv0Var, objArrB, this);
                        ov0 ov0Var = ov0.x;
                        if (objG == ov0Var) {
                            return ov0Var;
                        }
                        obj = objG;
                        this = f47Var;
                        r3 = str;
                        promiseImpl = promiseImpl2;
                    } catch (Throwable th2) {
                        th = th2;
                        this = f47Var;
                        r3 = str;
                        if (th instanceof CodedException) {
                            codedException2 = (CodedException) th;
                        } else {
                            codedException2 = th instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", th.getMessage(), th.getCause()) : new UnexpectedException(th);
                        }
                        throw new nk2(((hd) this).a, r3, codedException2);
                    }
                } else {
                    if (i != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nv0Var = this.A;
                    promiseImpl = this.z;
                    String str2 = this.y;
                    f47 f47Var2 = this.x;
                    tn2.C(obj);
                    r3 = str2;
                    this = f47Var2;
                }
                if (zj4.u(nv0Var)) {
                    promiseImpl.resolve(obj);
                }
            } catch (Throwable th3) {
                if (promiseImpl2.a.get()) {
                    throw th3;
                }
                if (th3 instanceof CodedException) {
                    codedException = (CodedException) th3;
                } else {
                    if (th3 instanceof ok0) {
                        ok0 ok0Var = (ok0) th3;
                        unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th3);
                    }
                    codedException = unexpectedException;
                }
                promiseImpl2.g(codedException);
            }
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
