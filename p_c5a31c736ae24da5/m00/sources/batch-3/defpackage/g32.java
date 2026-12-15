package defpackage;

import android.content.Context;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g32 extends t78 {
    public final Context A;
    public final bo7 B;
    public final ax5 C;
    public final UpdatesDatabase D;
    public final File E;
    public final bo0 F;
    public final zu4 G;
    public final rn7 H;
    public final nv0 I;
    public final kr1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g32(Context context, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, File file, bo0 bo0Var, zu4 zu4Var, rn7 rn7Var, nt0 nt0Var, kr1 kr1Var) {
        super(16);
        context.getClass();
        ax5Var.getClass();
        updatesDatabase.getClass();
        nt0Var.getClass();
        this.A = context;
        this.B = bo7Var;
        this.C = ax5Var;
        this.D = updatesDatabase;
        this.E = file;
        this.F = bo0Var;
        this.G = zu4Var;
        this.H = rn7Var;
        this.I = nt0Var;
        this.J = kr1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
    
        if (Q((ju3) r9, r8, r1) == r6) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O(cj2 r8, rt0 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "Failed to download new update: "
            boolean r1 = r9 instanceof e32
            if (r1 == 0) goto L15
            r1 = r9
            e32 r1 = (e32) r1
            int r2 = r1.A
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.A = r2
            goto L1c
        L15:
            e32 r1 = new e32
            tt0 r9 = (tt0) r9
            r1.<init>(r7, r9)
        L1c:
            java.lang.Object r9 = r1.y
            int r2 = r1.A
            r3 = 0
            r4 = 2
            r5 = 1
            ov0 r6 = ov0.x
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L37
            cj2 r8 = r1.x
            tn2.C(r9)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            goto L68
        L31:
            r7 = move-exception
            goto L97
        L33:
            r9 = move-exception
            goto L6c
        L35:
            r7 = move-exception
            goto L96
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r7)
            return r3
        L3d:
            cj2 r8 = r1.x
            tn2.C(r9)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            goto L5b
        L43:
            tn2.C(r9)
            fp7 r9 = new fp7
            r9.<init>()
            r8.t(r9)
            expo.modules.updates.db.UpdatesDatabase r9 = r7.D     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            r1.x = r8     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            r1.A = r5     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.Object r9 = r7.R(r9, r8, r1)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            if (r9 != r6) goto L5b
            goto L67
        L5b:
            ju3 r9 = (ju3) r9     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            r1.x = r8     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            r1.A = r4     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.Object r7 = r7.Q(r9, r8, r1)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L35
            if (r7 != r6) goto L68
        L67:
            return r6
        L68:
            r8.s()
            goto L93
        L6c:
            ax5 r1 = r7.C     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "Failed to download new update"
            ho7 r4 = defpackage.ho7.None     // Catch: java.lang.Throwable -> L31
            r1.getClass()     // Catch: java.lang.Throwable -> L31
            r1.b(r2, r9, r4, r3)     // Catch: java.lang.Throwable -> L31
            jp7 r1 = new jp7     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = qs5.A(r9)     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Throwable -> L31
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31
            r8.t(r1)     // Catch: java.lang.Throwable -> L31
            kr1 r7 = r7.J     // Catch: java.lang.Throwable -> L31
            yx2 r0 = new yx2     // Catch: java.lang.Throwable -> L31
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L31
            r7.invoke(r0)     // Catch: java.lang.Throwable -> L31
            goto L68
        L93:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L96:
            throw r7     // Catch: java.lang.Throwable -> L31
        L97:
            r8.s()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g32.O(cj2, rt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014 */
    public final Object Q(ju3 ju3Var, cj2 cj2Var, tt0 tt0Var) {
        d32 d32Var;
        if (tt0Var instanceof d32) {
            d32Var = (d32) tt0Var;
            int i = d32Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                d32Var.A = i - Integer.MIN_VALUE;
            } else {
                d32Var = new d32(this, tt0Var);
            }
        } else {
            d32Var = new d32(this, tt0Var);
        }
        d32 d32Var2 = d32Var;
        Object objS = d32Var2.y;
        int i2 = d32Var2.A;
        if (i2 == 0) {
            tn2.C(objS);
            d32Var2.x = cj2Var;
            d32Var2.A = 1;
            objS = g16.t.s(this.A, this.B, this.C, this.D, this.G, this.E, this.H, ju3Var, d32Var2);
            ov0 ov0Var = ov0.x;
            if (objS == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cj2Var = d32Var2.x;
            tn2.C(objS);
        }
        pb5 pb5Var = (pb5) objS;
        rn7 rn7Var = pb5Var.a;
        boolean z = pb5Var.b;
        kr1 kr1Var = this.J;
        if (z) {
            cj2Var.t(new hp7(16, qp7.I));
            kr1Var.invoke(new ay2());
        } else if (rn7Var == null) {
            cj2Var.t(new gp7());
            kr1Var.invoke(new zx2());
        } else {
            cj2Var.t(new ip7(rn7Var.e));
            kr1Var.invoke(new cy2(rn7Var));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object R(UpdatesDatabase updatesDatabase, cj2 cj2Var, tt0 tt0Var) throws Exception {
        f32 f32Var;
        if (tt0Var instanceof f32) {
            f32Var = (f32) tt0Var;
            int i = f32Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f32Var.z = i - Integer.MIN_VALUE;
            } else {
                f32Var = new f32(this, tt0Var);
            }
        } else {
            f32Var = new f32(this, tt0Var);
        }
        Object objD = f32Var.x;
        int i2 = f32Var.z;
        try {
            if (i2 == 0) {
                tn2.C(objD);
                g16 g16Var = new g16(this.A, this.B, this.C, updatesDatabase, this.F, this.E, this.H, this.I);
                g16Var.o = new i1(8, cj2Var);
                i1 i1Var = new i1(9, this);
                f32Var.z = 1;
                objD = g16Var.d(i1Var, f32Var);
                ov0 ov0Var = ov0.x;
                if (objD == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(objD);
            }
            return (ju3) objD;
        } catch (CancellationException e) {
            ax5.d(this.C, "Remote loader cancelled during fetch update procedure");
            throw e;
        }
    }

    public final String y() {
        return "timer-fetch-update";
    }
}
