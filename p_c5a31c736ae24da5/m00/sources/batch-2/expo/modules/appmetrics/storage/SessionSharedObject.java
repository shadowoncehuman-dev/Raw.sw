package expo.modules.appmetrics.storage;

import defpackage.dr0;
import expo.modules.kotlin.sharedobjects.SharedObject;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/appmetrics/storage/SessionSharedObject;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SessionSharedObject extends SharedObject {
    public final nv0 A;
    public final String B;
    public final fi C;
    public final String D;
    public final String E;
    public final z47 F;
    public final sk6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionSharedObject(sk6 sk6Var, nv0 nv0Var, String str, fi fiVar, r04 r04Var) {
        super(r04Var);
        nv0Var.getClass();
        this.z = sk6Var;
        this.A = nv0Var;
        this.B = "main";
        this.C = fiVar;
        this.D = dr0.e();
        this.E = str;
        this.F = new z47(new gf4(12, this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r6 == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D0(java.util.List r7, tt0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof wk6
            if (r0 == 0) goto L13
            r0 = r8
            wk6 r0 = (wk6) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            wk6 r0 = new wk6
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 2
            r4 = 1
            ov0 r5 = ov0.x
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            tn2.C(r8)
            goto L71
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r6)
            return r2
        L31:
            java.util.List r7 = r0.x
            tn2.C(r8)
            goto L45
        L37:
            tn2.C(r8)
            r0.x = r7
            r0.A = r4
            java.lang.Object r8 = r6.F0(r0)
            if (r8 != r5) goto L45
            goto L70
        L45:
            r0.x = r2
            r0.A = r3
            sk6 r8 = r6.z
            expo.modules.appmetrics.storage.MetricsDatabase r8 = r8.b
            uw3 r8 = r8.x()
            java.lang.String r6 = r6.D
            java.util.ArrayList r6 = sk6.h(r6, r7)
            e66 r7 = r8.a
            sw0 r1 = new sw0
            r2 = 3
            r1.<init>(r8, r2, r6)
            r6 = 0
            java.lang.Object r6 = g07.y(r0, r7, r1, r6, r4)
            if (r6 != r5) goto L67
            goto L69
        L67:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L69:
            if (r6 != r5) goto L6c
            goto L6e
        L6c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L6e:
            if (r6 != r5) goto L71
        L70:
            return r5
        L71:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.appmetrics.storage.SessionSharedObject.D0(java.util.List, tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r6.z.a(r7, r6.D, r0) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E0(java.util.List r7, tt0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof xk6
            if (r0 == 0) goto L13
            r0 = r8
            xk6 r0 = (xk6) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            xk6 r0 = new xk6
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 2
            r4 = 1
            ov0 r5 = ov0.x
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            tn2.C(r8)
            goto L54
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r6)
            return r2
        L31:
            java.util.List r7 = r0.x
            tn2.C(r8)
            goto L45
        L37:
            tn2.C(r8)
            r0.x = r7
            r0.A = r4
            java.lang.Object r8 = r6.F0(r0)
            if (r8 != r5) goto L45
            goto L53
        L45:
            r0.x = r2
            r0.A = r3
            sk6 r8 = r6.z
            java.lang.String r6 = r6.D
            java.lang.Object r6 = r8.a(r7, r6, r0)
            if (r6 != r5) goto L54
        L53:
            return r5
        L54:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.appmetrics.storage.SessionSharedObject.E0(java.util.List, tt0):java.lang.Object");
    }

    public final Object F0(tt0 tt0Var) {
        Object objM0 = ((wb3) this.F.getValue()).m0(tt0Var);
        return objM0 == ov0.x ? objM0 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object G0(tt0 tt0Var) {
        yk6 yk6Var;
        if (tt0Var instanceof yk6) {
            yk6Var = (yk6) tt0Var;
            int i = yk6Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yk6Var.z = i - Integer.MIN_VALUE;
            } else {
                yk6Var = new yk6(this, tt0Var);
            }
        } else {
            yk6Var = new yk6(this, tt0Var);
        }
        Object objF = yk6Var.x;
        int i2 = yk6Var.z;
        if (i2 == 0) {
            tn2.C(objF);
            yk6Var.z = 1;
            objF = this.z.f(this.D, yk6Var);
            ov0 ov0Var = ov0.x;
            if (objF == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objF);
        }
        ik6 ik6Var = (ik6) objF;
        if (ik6Var != null) {
            return ik6Var.c;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object H0(tt0 tt0Var) {
        zk6 zk6Var;
        if (tt0Var instanceof zk6) {
            zk6Var = (zk6) tt0Var;
            int i = zk6Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk6Var.z = i - Integer.MIN_VALUE;
            } else {
                zk6Var = new zk6(this, tt0Var);
            }
        } else {
            zk6Var = new zk6(this, tt0Var);
        }
        Object objF = zk6Var.x;
        int i2 = zk6Var.z;
        if (i2 == 0) {
            tn2.C(objF);
            zk6Var.z = 1;
            objF = this.z.f(this.D, zk6Var);
            ov0 ov0Var = ov0.x;
            if (objF == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objF);
        }
        ik6 ik6Var = (ik6) objF;
        return Boolean.valueOf(ik6Var != null ? ik6Var.d : true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r5 == r4) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I0(tt0 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof al6
            if (r0 == 0) goto L13
            r0 = r6
            al6 r0 = (al6) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            al6 r0 = new al6
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.x
            int r1 = r0.z
            r2 = 2
            r3 = 1
            ov0 r4 = ov0.x
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            tn2.C(r6)
            goto L6a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r5)
            r5 = 0
            return r5
        L31:
            tn2.C(r6)
            goto L41
        L35:
            tn2.C(r6)
            r0.z = r3
            java.lang.Object r6 = r5.F0(r0)
            if (r6 != r4) goto L41
            goto L69
        L41:
            r0.z = r2
            sk6 r6 = r5.z
            expo.modules.appmetrics.storage.MetricsDatabase r6 = r6.b
            mk6 r6 = r6.z()
            java.lang.String r1 = defpackage.eb7.c()
            e66 r6 = r6.a
            w04 r2 = new w04
            java.lang.String r5 = r5.D
            r2.<init>(r1, r3, r5)
            r5 = 0
            java.lang.Object r5 = g07.y(r0, r6, r2, r5, r3)
            if (r5 != r4) goto L60
            goto L62
        L60:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L62:
            if (r5 != r4) goto L65
            goto L67
        L65:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L67:
            if (r5 != r4) goto L6a
        L69:
            return r4
        L6a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.appmetrics.storage.SessionSharedObject.I0(tt0):java.lang.Object");
    }
}
