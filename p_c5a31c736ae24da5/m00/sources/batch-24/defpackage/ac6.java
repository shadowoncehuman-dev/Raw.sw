package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ac6 extends tt0 implements ub2 {
    public fv0 A;
    public rt0 B;
    public final ub2 x;
    public final fv0 y;
    public final int z;

    public ac6(ub2 ub2Var, fv0 fv0Var) {
        super(en0.z, ar1.x);
        this.x = ub2Var;
        this.y = fv0Var;
        this.z = ((Number) fv0Var.fold(0, new im0(16))).intValue();
    }

    @Override // defpackage.ub2
    public final Object d(Object obj, rt0 rt0Var) {
        try {
            Object objE = e(rt0Var, obj);
            return objE == ov0.x ? objE : Unit.INSTANCE;
        } catch (Throwable th) {
            this.A = new nl1(rt0Var.getContext(), th);
            throw th;
        }
    }

    public final Object e(rt0 rt0Var, Object obj) {
        fv0 context = rt0Var.getContext();
        qx4.l(context);
        fv0 fv0Var = this.A;
        if (fv0Var != context) {
            if (fv0Var instanceof nl1) {
                throw new IllegalStateException(n17.T("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((nl1) fv0Var).y + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new l82(4, this))).intValue() != this.z) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.y + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.A = context;
        }
        this.B = rt0Var;
        dk2 dk2Var = cc6.a;
        ub2 ub2Var = this.x;
        ub2Var.getClass();
        Object objG = dk2Var.g(ub2Var, obj, this);
        if (!t73.d(objG, ov0.x)) {
            this.B = null;
        }
        return objG;
    }

    @Override // defpackage.bx, defpackage.pv0
    public final pv0 getCallerFrame() {
        rt0 rt0Var = this.B;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    @Override // defpackage.tt0, defpackage.rt0
    public final fv0 getContext() {
        fv0 fv0Var = this.A;
        return fv0Var == null ? ar1.x : fv0Var;
    }

    @Override // defpackage.bx
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.bx
    public final Object invokeSuspend(Object obj) {
        Throwable thA = a56.a(obj);
        if (thA != null) {
            this.A = new nl1(getContext(), thA);
        }
        rt0 rt0Var = this.B;
        if (rt0Var != null) {
            rt0Var.resumeWith(obj);
        }
        return ov0.x;
    }
}
