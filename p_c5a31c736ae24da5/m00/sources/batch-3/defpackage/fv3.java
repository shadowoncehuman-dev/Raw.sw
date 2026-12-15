package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.HandlerThread;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fv3 {
    public final Context a;
    public final bo7 b;
    public final UpdatesDatabase c;
    public final File d;
    public final bo0 e;
    public final zu4 f;
    public final ax5 g;
    public final fv6 h;
    public final nt0 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final HandlerThread o;
    public n41 p;
    public n41 q;

    public fv3(Context context, bo7 bo7Var, UpdatesDatabase updatesDatabase, File file, bo0 bo0Var, zu4 zu4Var, ax5 ax5Var, fv6 fv6Var, nt0 nt0Var) {
        context.getClass();
        this.a = context;
        this.b = bo7Var;
        this.c = updatesDatabase;
        this.d = file;
        this.e = bo0Var;
        this.f = zu4Var;
        this.g = ax5Var;
        this.h = fv6Var;
        this.i = nt0Var;
        this.o = new HandlerThread("expo-updates-timer");
    }

    public final synchronized void a(Exception exc) {
        try {
            if (this.m) {
                return;
            }
            this.m = true;
            n41 n41Var = this.p;
            this.q = n41Var;
            if (!this.k || n41Var == null || n41Var.i == null) {
                fv6 fv6Var = this.h;
                Exception exc2 = exc == null ? new Exception("LoaderTask encountered an unexpected error and could not launch an update.") : exc;
                hz6 hz6Var = (hz6) fv6Var.x;
                ax5 ax5Var = hz6Var.G;
                ax5Var.b("UpdatesController loaderTask onFailure", exc2, ho7.None, null);
                hz6Var.K = new po4(hz6Var.A, ax5Var, exc2, hz6Var.I);
                hz6Var.L = exc2;
                hz6.Q(hz6Var);
            } else {
                fv6 fv6Var2 = this.h;
                n41Var.getClass();
                boolean z = this.n;
                hz6 hz6Var2 = (hz6) fv6Var2.x;
                if (hz6Var2.N == nt1.y && z) {
                    hz6Var2.N = nt1.x;
                }
                hz6Var2.K = n41Var;
                hz6.Q(hz6Var2);
            }
            if (!this.l) {
                synchronized (this) {
                    this.l = true;
                    this.o.quitSafely();
                }
            }
            if (exc != null) {
                this.g.b("Unexpected error encountered while loading this app", exc, ho7.Unknown, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
    
        if (r4.d(r0, r2) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00eb, code lost:
    
        if (r1.h(r3, r2) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ff, code lost:
    
        if (r4.h(r3, r2) == r12) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010e, code lost:
    
        if (r4.h(r3, r2) == r12) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [n41, rn7] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4, types: [n41, rn7] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(tt0 r18) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv3.b(tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object c(tt0 tt0Var) {
        cv3 cv3Var;
        if (tt0Var instanceof cv3) {
            cv3Var = (cv3) tt0Var;
            int i = cv3Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cv3Var.z = i - Integer.MIN_VALUE;
            } else {
                cv3Var = new cv3(this, tt0Var);
            }
        } else {
            cv3Var = new cv3(this, tt0Var);
        }
        Object obj = cv3Var.x;
        Object obj2 = ov0.x;
        int i2 = cv3Var.z;
        try {
            if (i2 == 0) {
                tn2.C(obj);
                cv3Var.z = 1;
                if (d(cv3Var) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
            }
            synchronized (this) {
                this.k = true;
            }
            a(null);
            this.j = false;
            e();
            this.h.a();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            a(e2);
            this.j = false;
            e();
            this.h.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x01be */
    /* JADX WARN: Code duplicated, block: B:135:0x01c8 */
    /* JADX WARN: Code duplicated, block: B:145:0x0140 */
    /* JADX WARN: Code duplicated, block: B:155:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:65:0x0105 */
    /* JADX WARN: Code duplicated, block: B:71:0x013e */
    /* JADX WARN: Code duplicated, block: B:75:0x0144 */
    /* JADX WARN: Code duplicated, block: B:82:0x0151 */
    /* JADX WARN: Code duplicated, block: B:8:0x0018 */
    /* JADX WARN: Code duplicated, block: B:93:0x0164 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ax5] */
    /* JADX WARN: Type inference failed for: r2v5, types: [fv6] */
    /* JADX WARN: Type inference failed for: r2v8, types: [fv6] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ax5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [wb3] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [wb3] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String, rn7] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String, rn7] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$OOoooOoOo0OO
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final Object d(tt0 tt0Var) throws Throwable {
        dv3 dv3Var;
        Throwable th;
        CancellationException cancellationException;
        Exception e;
        ?? r7;
        Exception e2;
        String message;
        wb3 wb3VarQ;
        rn7 rn7Var;
        n41 n41Var;
        fv6 fv6Var;
        CancellationException cancellationException2;
        wb3 wb3Var;
        n41 n41Var2;
        UpdatesDatabase updatesDatabase;
        wb3 wb3Var2;
        CancellationException cancellationException3;
        ju3 ju3Var;
        de4 de4Var;
        Context context;
        bo7 bo7Var;
        ax5 ax5Var;
        UpdatesDatabase updatesDatabase2;
        zu4 zu4Var;
        File file;
        n41 n41Var3;
        rn7 rn7Var2;
        rn7 rn7Var3;
        if (tt0Var instanceof dv3) {
            dv3Var = (dv3) tt0Var;
            int i = dv3Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                dv3Var.C = i - Integer.MIN_VALUE;
            } else {
                dv3Var = new dv3(this, tt0Var);
            }
        } else {
            dv3Var = new dv3(this, tt0Var);
        }
        dv3 dv3Var2 = dv3Var;
        Object objD = dv3Var2.A;
        ov0 ov0Var = ov0.x;
        int i2 = dv3Var2.C;
        ?? r4 = 2;
        ?? r5 = 2;
        ?? r6 = 2;
        try {
            try {
                try {
                    if (i2 == 0) {
                        tn2.C(objD);
                        cj2 cj2Var = ((hz6) this.h.x).J;
                        if (cj2Var == null) {
                            t73.J("procedureContext");
                            throw null;
                        }
                        cj2Var.t(new ap7());
                        Context context2 = this.a;
                        bo7 bo7Var2 = this.b;
                        ax5 ax5Var2 = this.g;
                        UpdatesDatabase updatesDatabase3 = this.c;
                        bo0 bo0Var = this.e;
                        File file2 = this.d;
                        n41 n41Var4 = this.p;
                        g16 g16Var = new g16(context2, bo7Var2, ax5Var2, updatesDatabase3, bo0Var, file2, n41Var4 != null ? n41Var4.i : null, this.i);
                        g16Var.o = new vu3(this, 0);
                        wb3VarQ = qj8.q(this.i, null, null, new ii(g16Var, this, null, 20), 3);
                        try {
                            vu3 vu3Var = new vu3(this, 1);
                            dv3Var2.x = wb3VarQ;
                            dv3Var2.C = 1;
                            objD = g16Var.d(vu3Var, dv3Var2);
                            if (objD != ov0Var) {
                                try {
                                    ju3Var = (ju3) objD;
                                    de4Var = g16.t;
                                    context = this.a;
                                    CancellationException cancellationException4 = null;
                                    try {
                                        bo7Var = this.b;
                                        ax5Var = this.g;
                                        try {
                                            updatesDatabase2 = this.c;
                                            zu4Var = this.f;
                                            try {
                                                file = this.d;
                                                n41Var3 = this.p;
                                                if (n41Var3 != null) {
                                                    try {
                                                        rn7Var2 = n41Var3.i;
                                                    } catch (Exception e3) {
                                                        e2 = e3;
                                                        r7 = 0;
                                                        message = e2.getMessage();
                                                        if (message != null) {
                                                            this.h.d(av3.x, r7, e2);
                                                            this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                        } else {
                                                            this.h.d(av3.x, r7, e2);
                                                            this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                        }
                                                        throw e2;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        r6 = wb3VarQ;
                                                        cancellationException = null;
                                                        r6.i(cancellationException);
                                                        throw th;
                                                    }
                                                } else {
                                                    rn7Var2 = null;
                                                }
                                                dv3Var2.x = wb3VarQ;
                                                dv3Var2.C = 2;
                                                rn7Var3 = rn7Var2;
                                                wb3Var2 = wb3VarQ;
                                                try {
                                                    objD = de4Var.s(context, bo7Var, ax5Var, updatesDatabase2, zu4Var, file, rn7Var3, ju3Var, dv3Var2);
                                                    if (objD != ov0Var) {
                                                        wb3Var = wb3Var2;
                                                        try {
                                                            rn7Var = ((pb5) objD).a;
                                                            Context context3 = this.a;
                                                            bo7 bo7Var3 = this.b;
                                                            File file3 = this.d;
                                                            bo0 bo0Var2 = this.e;
                                                            n41Var2 = new n41(context3, bo7Var3, file3, bo0Var2, this.f, this.g, this.i);
                                                            updatesDatabase = this.c;
                                                            dv3Var2.x = wb3Var;
                                                            dv3Var2.y = rn7Var;
                                                            dv3Var2.z = n41Var2;
                                                            dv3Var2.C = 3;
                                                            if (n41Var2.h(updatesDatabase, dv3Var2) != ov0Var) {
                                                                n41Var = n41Var2;
                                                                r4 = wb3Var;
                                                                try {
                                                                    synchronized (this) {
                                                                        try {
                                                                            if (!this.m) {
                                                                                this.p = n41Var;
                                                                                this.n = true;
                                                                            }
                                                                            fv6Var = this.h;
                                                                            if (rn7Var == null) {
                                                                                cancellationException2 = null;
                                                                                fv6Var.d(av3.y, null, null);
                                                                            } else {
                                                                                cancellationException2 = null;
                                                                                fv6Var.d(av3.z, rn7Var, null);
                                                                            }
                                                                            r4.i(cancellationException2);
                                                                            return Unit.INSTANCE;
                                                                        } catch (Throwable th3) {
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    r7 = bo0Var2;
                                                                }
                                                            }
                                                        } catch (Exception e5) {
                                                            e2 = e5;
                                                            r7 = 0;
                                                            message = e2.getMessage();
                                                            if (message != null) {
                                                                this.h.d(av3.x, r7, e2);
                                                                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                            } else {
                                                                this.h.d(av3.x, r7, e2);
                                                                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                            }
                                                            throw e2;
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e2 = e6;
                                                    r7 = 0;
                                                    message = e2.getMessage();
                                                    if (message != null) {
                                                        this.h.d(av3.x, r7, e2);
                                                        this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                    } else {
                                                        this.h.d(av3.x, r7, e2);
                                                        this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                    }
                                                    throw e2;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    cancellationException3 = null;
                                                    r6 = wb3Var2;
                                                    cancellationException = cancellationException3;
                                                    r6.i(cancellationException);
                                                    throw th;
                                                }
                                            } catch (Exception e7) {
                                                e2 = e7;
                                                wb3Var2 = wb3VarQ;
                                                r7 = 0;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                wb3Var2 = wb3VarQ;
                                                cancellationException3 = null;
                                            }
                                        } catch (Exception e8) {
                                            e2 = e8;
                                            wb3Var2 = wb3VarQ;
                                            r7 = 0;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            wb3Var2 = wb3VarQ;
                                            cancellationException3 = null;
                                        }
                                    } catch (Exception e9) {
                                        e2 = e9;
                                        wb3Var2 = wb3VarQ;
                                        r7 = cancellationException4;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        wb3Var2 = wb3VarQ;
                                        cancellationException3 = cancellationException4;
                                    }
                                } catch (Exception e10) {
                                    e2 = e10;
                                    wb3Var2 = wb3VarQ;
                                    r7 = 0;
                                } catch (Throwable th8) {
                                    th = th8;
                                    wb3Var2 = wb3VarQ;
                                    cancellationException3 = null;
                                }
                            }
                            return ov0Var;
                        } catch (Exception e11) {
                            e2 = e11;
                            r7 = 0;
                            message = e2.getMessage();
                            if (message != null) {
                                this.h.d(av3.x, r7, e2);
                                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                            } else {
                                this.h.d(av3.x, r7, e2);
                                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                            }
                            throw e2;
                        } catch (Throwable th9) {
                            th = th9;
                            cancellationException = null;
                            r6 = wb3VarQ;
                            r6.i(cancellationException);
                            throw th;
                        }
                    }
                    if (i2 != 1) {
                        try {
                            if (i2 == 2) {
                                wb3 wb3Var3 = dv3Var2.x;
                                try {
                                    tn2.C(objD);
                                    wb3Var = wb3Var3;
                                    try {
                                        rn7Var = ((pb5) objD).a;
                                        Context context4 = this.a;
                                        bo7 bo7Var4 = this.b;
                                        File file4 = this.d;
                                        bo0 bo0Var3 = this.e;
                                        n41Var2 = new n41(context4, bo7Var4, file4, bo0Var3, this.f, this.g, this.i);
                                        updatesDatabase = this.c;
                                        dv3Var2.x = wb3Var;
                                        dv3Var2.y = rn7Var;
                                        dv3Var2.z = n41Var2;
                                        dv3Var2.C = 3;
                                        if (n41Var2.h(updatesDatabase, dv3Var2) != ov0Var) {
                                            n41Var = n41Var2;
                                            r4 = wb3Var;
                                            try {
                                                synchronized (this) {
                                                    try {
                                                        if (!this.m) {
                                                            this.p = n41Var;
                                                            this.n = true;
                                                        }
                                                        fv6Var = this.h;
                                                        if (rn7Var == null) {
                                                            cancellationException2 = null;
                                                            fv6Var.d(av3.y, null, null);
                                                        } else {
                                                            cancellationException2 = null;
                                                            fv6Var.d(av3.z, rn7Var, null);
                                                        }
                                                        r4.i(cancellationException2);
                                                        return Unit.INSTANCE;
                                                    } catch (Throwable th10) {
                                                        throw th10;
                                                    }
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                r7 = bo0Var3;
                                            }
                                        }
                                        return ov0Var;
                                    } catch (Exception e13) {
                                        e2 = e13;
                                        r7 = 0;
                                        message = e2.getMessage();
                                        if (message != null) {
                                            this.h.d(av3.x, r7, e2);
                                            this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                        } else {
                                            this.h.d(av3.x, r7, e2);
                                            this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                        }
                                        throw e2;
                                    }
                                } catch (Exception e14) {
                                    e2 = e14;
                                    r7 = 0;
                                    message = e2.getMessage();
                                    if (message != null || !m17.j0(message, "Loaded new update but it failed to launch", false)) {
                                        this.h.d(av3.x, r7, e2);
                                        this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                    }
                                    throw e2;
                                }
                            }
                            if (i2 != 3) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            n41Var = dv3Var2.z;
                            rn7Var = dv3Var2.y;
                            wb3 wb3Var4 = dv3Var2.x;
                            try {
                                tn2.C(objD);
                                r4 = wb3Var4;
                                try {
                                    synchronized (this) {
                                        try {
                                            if (!this.m) {
                                                this.p = n41Var;
                                                this.n = true;
                                            }
                                        } catch (Throwable th11) {
                                            throw th11;
                                        }
                                    }
                                    fv6Var = this.h;
                                    if (rn7Var == null) {
                                        cancellationException2 = null;
                                        fv6Var.d(av3.y, null, null);
                                    } else {
                                        cancellationException2 = null;
                                        fv6Var.d(av3.z, rn7Var, null);
                                    }
                                    r4.i(cancellationException2);
                                    return Unit.INSTANCE;
                                } catch (Exception e15) {
                                    e = e15;
                                    r7 = bo0Var3;
                                }
                            } catch (Exception e16) {
                                e = e16;
                                r7 = 0;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            cancellationException = null;
                            r6 = r5;
                            r6.i(cancellationException);
                            throw th;
                        }
                    } else {
                        wb3VarQ = dv3Var2.x;
                        try {
                            tn2.C(objD);
                            try {
                                ju3Var = (ju3) objD;
                                de4Var = g16.t;
                                context = this.a;
                                CancellationException cancellationException5 = null;
                                try {
                                    bo7Var = this.b;
                                    ax5Var = this.g;
                                    try {
                                        updatesDatabase2 = this.c;
                                        zu4Var = this.f;
                                        try {
                                            file = this.d;
                                            n41Var3 = this.p;
                                            if (n41Var3 != null) {
                                                try {
                                                    rn7Var2 = n41Var3.i;
                                                } catch (Exception e17) {
                                                    e2 = e17;
                                                    r7 = 0;
                                                    message = e2.getMessage();
                                                    if (message != null) {
                                                        this.h.d(av3.x, r7, e2);
                                                        this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                    } else {
                                                        this.h.d(av3.x, r7, e2);
                                                        this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                    }
                                                    throw e2;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    r6 = wb3VarQ;
                                                    cancellationException = null;
                                                    r6.i(cancellationException);
                                                    throw th;
                                                }
                                            } else {
                                                rn7Var2 = null;
                                            }
                                            dv3Var2.x = wb3VarQ;
                                            dv3Var2.C = 2;
                                            rn7Var3 = rn7Var2;
                                            wb3Var2 = wb3VarQ;
                                            try {
                                                objD = de4Var.s(context, bo7Var, ax5Var, updatesDatabase2, zu4Var, file, rn7Var3, ju3Var, dv3Var2);
                                                if (objD != ov0Var) {
                                                    wb3Var = wb3Var2;
                                                    try {
                                                        rn7Var = ((pb5) objD).a;
                                                        Context context5 = this.a;
                                                        bo7 bo7Var5 = this.b;
                                                        File file5 = this.d;
                                                        bo0 bo0Var4 = this.e;
                                                        n41Var2 = new n41(context5, bo7Var5, file5, bo0Var4, this.f, this.g, this.i);
                                                        updatesDatabase = this.c;
                                                        dv3Var2.x = wb3Var;
                                                        dv3Var2.y = rn7Var;
                                                        dv3Var2.z = n41Var2;
                                                        dv3Var2.C = 3;
                                                        if (n41Var2.h(updatesDatabase, dv3Var2) != ov0Var) {
                                                            n41Var = n41Var2;
                                                            r4 = wb3Var;
                                                            try {
                                                                synchronized (this) {
                                                                    try {
                                                                        if (!this.m) {
                                                                            this.p = n41Var;
                                                                            this.n = true;
                                                                        }
                                                                        fv6Var = this.h;
                                                                        if (rn7Var == null) {
                                                                            cancellationException2 = null;
                                                                            fv6Var.d(av3.y, null, null);
                                                                        } else {
                                                                            cancellationException2 = null;
                                                                            fv6Var.d(av3.z, rn7Var, null);
                                                                        }
                                                                        r4.i(cancellationException2);
                                                                        return Unit.INSTANCE;
                                                                    } catch (Throwable th14) {
                                                                        throw th14;
                                                                    }
                                                                }
                                                            } catch (Exception e18) {
                                                                e = e18;
                                                                r7 = bo0Var4;
                                                            }
                                                        }
                                                    } catch (Exception e19) {
                                                        e2 = e19;
                                                        r7 = 0;
                                                        message = e2.getMessage();
                                                        if (message != null) {
                                                            this.h.d(av3.x, r7, e2);
                                                            this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                        } else {
                                                            this.h.d(av3.x, r7, e2);
                                                            this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                        }
                                                        throw e2;
                                                    }
                                                }
                                                return ov0Var;
                                            } catch (Exception e20) {
                                                e2 = e20;
                                                r7 = 0;
                                                message = e2.getMessage();
                                                if (message != null) {
                                                    this.h.d(av3.x, r7, e2);
                                                    this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                } else {
                                                    this.h.d(av3.x, r7, e2);
                                                    this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                                                }
                                                throw e2;
                                            } catch (Throwable th15) {
                                                th = th15;
                                                cancellationException3 = null;
                                                r6 = wb3Var2;
                                                cancellationException = cancellationException3;
                                                r6.i(cancellationException);
                                                throw th;
                                            }
                                        } catch (Exception e21) {
                                            e2 = e21;
                                            wb3Var2 = wb3VarQ;
                                            r7 = 0;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            wb3Var2 = wb3VarQ;
                                            cancellationException3 = null;
                                        }
                                    } catch (Exception e22) {
                                        e2 = e22;
                                        wb3Var2 = wb3VarQ;
                                        r7 = 0;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        wb3Var2 = wb3VarQ;
                                        cancellationException3 = null;
                                    }
                                } catch (Exception e23) {
                                    e2 = e23;
                                    wb3Var2 = wb3VarQ;
                                    r7 = cancellationException5;
                                } catch (Throwable th18) {
                                    th = th18;
                                    wb3Var2 = wb3VarQ;
                                    cancellationException3 = cancellationException5;
                                }
                            } catch (Exception e110) {
                                e2 = e110;
                                wb3Var2 = wb3VarQ;
                                r7 = 0;
                            } catch (Throwable th19) {
                                th = th19;
                                wb3Var2 = wb3VarQ;
                                cancellationException3 = null;
                            }
                        } catch (Exception e24) {
                            e2 = e24;
                            r7 = 0;
                            message = e2.getMessage();
                            if (message != null) {
                                this.h.d(av3.x, r7, e2);
                                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                            } else {
                                this.h.d(av3.x, r7, e2);
                                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
                            }
                            throw e2;
                        } catch (Throwable th20) {
                            th = th20;
                            r5 = wb3VarQ;
                            cancellationException = null;
                            r6 = r5;
                            r6.i(cancellationException);
                            throw th;
                        }
                    }
                } catch (Exception e25) {
                    e = e25;
                    r7 = 0;
                }
            } catch (Throwable th21) {
                th = th21;
            }
        } catch (Throwable th22) {
            th = th22;
            cancellationException = null;
            r6 = r4;
        }
        try {
            this.h.d(av3.x, r7, e);
            this.g.b("Loaded new update but it failed to launch", e, ho7.UpdateFailedToLoad, r7);
            throw e;
        } catch (Exception e26) {
            e2 = e26;
            message = e2.getMessage();
            if (message != null) {
                this.h.d(av3.x, r7, e2);
                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
            } else {
                this.h.d(av3.x, r7, e2);
                this.g.b("Failed to download remote update", e2, ho7.UpdateFailedToLoad, r7);
            }
            throw e2;
        }
    }

    public final void e() {
        synchronized (this) {
            try {
                n41 n41Var = this.q;
                rn7 rn7Var = n41Var != null ? n41Var.i : null;
                if (rn7Var != null) {
                    q58.I0(this.b, this.c, this.d, rn7Var, this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff */
    /* JADX WARN: Code duplicated, block: B:70:0x0100 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object f(tt0 tt0Var) {
        ev3 ev3Var;
        Exception e;
        Exception exc;
        boolean z;
        int i;
        if (tt0Var instanceof ev3) {
            ev3Var = (ev3) tt0Var;
            int i2 = ev3Var.C;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ev3Var.C = i2 - Integer.MIN_VALUE;
            } else {
                ev3Var = new ev3(this, tt0Var);
            }
        } else {
            ev3Var = new ev3(this, tt0Var);
        }
        Object obj = ev3Var.A;
        Object obj2 = ov0.x;
        int i3 = ev3Var.C;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    i = ev3Var.y;
                    z = ev3Var.x;
                    tn2.C(obj);
                } else if (i3 == 2 || i3 == 3) {
                    int i4 = ev3Var.y;
                    boolean z2 = ev3Var.x;
                    tn2.C(obj);
                } else {
                    if (i3 != 4) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    exc = ev3Var.z;
                    tn2.C(obj);
                    e = exc;
                    ax5 ax5Var = this.g;
                    ho7 ho7Var = ho7.UpdateFailedToLoad;
                    e.getClass();
                    ax5Var.b("Failed to launch embedded or launchable update", e, ho7Var, null);
                }
                return Unit.INSTANCE;
            }
            tn2.C(obj);
            this.j = true;
            z47 z47Var = tp7.a;
            bo7 bo7Var = this.b;
            ax5 ax5Var2 = this.g;
            Context context = this.a;
            context.getClass();
            int iOrdinal = bo7Var.f.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                z = false;
            } else {
                if (iOrdinal == 2) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        ax5Var2.b("Could not determine active network connection is metered; not checking for updates", new Exception("Null ConnectivityManager system service"), ho7.Unknown, null);
                        z = false;
                    } else if (connectivityManager.isActiveNetworkMetered()) {
                        z = false;
                    }
                } else if (iOrdinal != 3) {
                    c82.b();
                    return null;
                }
                z = true;
            }
            i = this.b.e;
            if (i <= 0 || !z) {
                this.l = true;
            } else {
                this.o.start();
                new Handler(this.o.getLooper()).postDelayed(new lt1(14, this), i);
            }
            ev3Var.x = z;
            ev3Var.y = i;
            ev3Var.C = 1;
            if (b(ev3Var) == obj2) {
            }
            return obj2;
            n41 n41Var = this.p;
            n41Var.getClass();
            if (n41Var.i != null) {
                n41 n41Var2 = this.p;
                n41Var2.getClass();
                n41Var2.i.getClass();
            }
            synchronized (this) {
                this.k = true;
                synchronized (this) {
                    try {
                        if (this.k && this.l) {
                            a(null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    ev3Var.x = z;
                    ev3Var.y = i;
                    ev3Var.C = 3;
                    if (c(ev3Var) == obj2) {
                        return obj2;
                    }
                } else {
                    this.j = false;
                    e();
                    this.h.a();
                }
                return Unit.INSTANCE;
            }
            if (z) {
                ev3Var.x = z;
                ev3Var.y = i;
                ev3Var.C = 3;
                if (c(ev3Var) == obj2) {
                    return obj2;
                }
            } else {
                this.j = false;
                e();
                this.h.a();
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            e = e3;
            if (2 != 0) {
                ev3Var.z = e;
                ev3Var.x = true;
                ev3Var.y = i3;
                ev3Var.C = 4;
                if (c(ev3Var) != obj2) {
                    exc = e;
                }
                return obj2;
            }
            a(e);
            this.j = false;
            this.h.a();
        }
        return Unit.INSTANCE;
    }
}
