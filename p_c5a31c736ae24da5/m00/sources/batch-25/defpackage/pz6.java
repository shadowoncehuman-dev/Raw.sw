package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pz6 extends j4 implements sb2, hl2, nz6, mn6, ub2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater B = AtomicReferenceFieldUpdater.newUpdater(pz6.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long C = b.a.objectFieldOffset(pz6.class.getDeclaredField("_state$volatile"));
    public int A;
    private volatile /* synthetic */ Object _state$volatile;

    public pz6(Object obj) {
        this._state$volatile = obj;
    }

    public final sb2 a(fv0 fv0Var, int i, c60 c60Var) {
        return (((i < 0 || i >= 2) && i != -2) || c60Var != c60.y) ? pb6.o(this, fv0Var, i, c60Var) : this;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:73:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [qz6] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [k4] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [qz6] */
    /* JADX WARN: Type inference failed for: r1v7, types: [qz6] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [j4] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [pz6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, pz6] */
    /* JADX WARN: Type inference failed for: r8v7, types: [pz6] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00bf -> B:31:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object b(ub2 r13, rt0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz6.b(ub2, rt0):java.lang.Object");
    }

    public final Object d(Object obj, rt0 rt0Var) {
        if (obj == null) {
            obj = sn2.b;
        }
        i(null, obj);
        return Unit.INSTANCE;
    }

    @Override // defpackage.j4
    public final k4 e() {
        return new qz6();
    }

    @Override // defpackage.j4
    public final k4[] f() {
        return new qz6[2];
    }

    public final Object h() {
        ic3 ic3Var = sn2.b;
        B.getClass();
        Object objectVolatile = b.a.getObjectVolatile(this, C);
        if (objectVolatile == ic3Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean i(Object obj, Object obj2) {
        int i;
        k4[] k4VarArr;
        ic3 ic3Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = B;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !t73.d(obj3, obj)) {
                return false;
            }
            if (t73.d(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.A;
            if ((i2 & 1) != 0) {
                this.A = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.A = i3;
            k4[] k4VarArr2 = this.x;
            while (true) {
                qz6[] qz6VarArr = (qz6[]) k4VarArr2;
                if (qz6VarArr != null) {
                    for (qz6 qz6Var : qz6VarArr) {
                        if (qz6Var != null) {
                            AtomicReference atomicReference = qz6Var.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (ic3Var = q58.d)) {
                                    break;
                                }
                                ic3 ic3Var2 = q58.c;
                                if (obj4 != ic3Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, ic3Var2)) {
                                            ((xc0) obj4).resumeWith(Unit.INSTANCE);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, ic3Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.A;
                    if (i == i3) {
                        this.A = i3 + 1;
                        return true;
                    }
                    k4VarArr = this.x;
                }
                k4VarArr2 = k4VarArr;
                i3 = i;
            }
        }
    }
}
