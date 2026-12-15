package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import com.github.penfeizhou.animation.io.Reader;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jl2 implements Runnable {
    public final /* synthetic */ int x;
    public Object y;
    public final Object z;

    public jl2(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.x = 20;
        this.z = swipeDismissBehavior;
        this.y = view;
    }

    private final void a() {
        y58 y58Var;
        sb5 sb5Var = ((k57) this.z).x.f;
        String str = (String) this.y;
        synchronized (sb5Var.k) {
            try {
                h68 h68VarC = sb5Var.c(str);
                y58Var = h68VarC != null ? h68VarC.z : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (y58Var == null || !y58Var.b()) {
            return;
        }
        synchronized (((k57) this.z).z) {
            ((k57) this.z).C.put(hm5.R(y58Var), y58Var);
            k57 k57Var = (k57) this.z;
            ((k57) this.z).D.put(hm5.R(y58Var), h58.a(k57Var.E, y58Var, (hv0) k57Var.y.y, k57Var));
        }
    }

    private final void b() {
        Throwable e;
        String str = (String) this.y;
        h68 h68Var = (h68) this.z;
        y58 y58Var = h68Var.z;
        try {
            try {
                it3 it3Var = (it3) h68Var.M.get();
                if (it3Var == null) {
                    fa2.m().k(h68.O, y58Var.c + " returned a null result. Treating it as a failure.");
                } else {
                    fa2.m().a(h68.O, y58Var.c + " returned a " + it3Var + ".");
                    h68Var.C = it3Var;
                }
                h68Var.b();
            } catch (InterruptedException e2) {
                e = e2;
                fa2.m().l(h68.O, str + " failed because it threw an exception/error", e);
                h68Var.b();
            } catch (CancellationException e3) {
                fa2 fa2VarM = fa2.m();
                String str2 = h68.O;
                String str3 = str + " was cancelled";
                if (fa2VarM.x <= 4) {
                    Log.i(str2, str3, e3);
                }
                h68Var.b();
            } catch (ExecutionException e4) {
                e = e4;
                fa2.m().l(h68.O, str + " failed because it threw an exception/error", e);
                h68Var.b();
            }
        } catch (Throwable th) {
            h68Var.b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x003c */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        ((java.lang.Runnable) r10.y).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        oj6.C.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.y), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r10.y = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.z     // Catch: java.lang.Throwable -> L58
            oj6 r2 = (oj6) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.y     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.z     // Catch: java.lang.Throwable -> L20
            oj6 r0 = (oj6) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.z     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
            goto L46
        L20:
            r10 = move-exception
            goto L7d
        L22:
            long r6 = r0.A     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.A = r6     // Catch: java.lang.Throwable -> L20
            r0.z = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.z     // Catch: java.lang.Throwable -> L20
            oj6 r4 = (oj6) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.y     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.y = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r10 = r10.z     // Catch: java.lang.Throwable -> L20
            oj6 r10 = (oj6) r10     // Catch: java.lang.Throwable -> L20
            r10.z = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.y     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
        L55:
            r10.y = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r10 = move-exception
            goto L7f
        L5a:
            r0 = move-exception
            goto L7a
        L5c:
            r3 = move-exception
            java.util.logging.Logger r4 = oj6.C     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r10.y     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5a
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L7a:
            r10.y = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L7d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L58
        L7f:
            if (r1 == 0) goto L88
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L88:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl2.c():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable e;
        hb4 hb4Var;
        tv2 tv2Var;
        tv2 kr8Var;
        int i = 0;
        Throwable th = null;
        try {
            try {
                switch (this.x) {
                    case 0:
                        il2 il2Var = (il2) this.z;
                        Future future = (Future) this.y;
                        if (future instanceof s2) {
                            s2 s2Var = (s2) future;
                            if (s2Var instanceof j2) {
                                Object obj = s2Var.x;
                                if (obj instanceof z1) {
                                    th = ((z1) obj).a;
                                }
                            }
                            if (th != null) {
                                il2Var.g(th);
                                return;
                            }
                        }
                        try {
                            il2Var.onSuccess(vv.s(future));
                            return;
                        } catch (ExecutionException e2) {
                            il2Var.g(e2.getCause());
                            return;
                        } catch (Throwable th2) {
                            il2Var.g(th2);
                            return;
                        }
                    case 1:
                        ((e41) this.y).a((n1) this.z);
                        return;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        r6 r6Var = (r6) this.y;
                        v6 v6Var = (v6) this.z;
                        jb4 jb4Var = v6Var.z;
                        if (jb4Var != null && (hb4Var = jb4Var.e) != null) {
                            hb4Var.o(jb4Var);
                        }
                        View view = (View) v6Var.E;
                        if (view != null && view.getWindowToken() != null) {
                            if (r6Var.b()) {
                                v6Var.Q = r6Var;
                            } else if (((tb4) r6Var).f != null) {
                                r6Var.d(0, 0, false, false);
                                v6Var.Q = r6Var;
                            }
                        }
                        v6Var.S = null;
                        return;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        ((f7) this.y).x = this.z;
                        return;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        ((Application) this.y).unregisterActivityLifecycleCallbacks((f7) this.z);
                        return;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        Object obj2 = this.z;
                        Object obj3 = this.y;
                        try {
                            Method method = g7.d;
                            if (method != null) {
                                method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                            } else {
                                g7.e.invoke(obj3, obj2, Boolean.FALSE);
                            }
                            return;
                        } catch (RuntimeException e3) {
                            if (e3.getClass() == RuntimeException.class && e3.getMessage() != null && e3.getMessage().startsWith("Unable to stop")) {
                                throw e3;
                            }
                            return;
                        } catch (Throwable th3) {
                            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                            return;
                        }
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        x00 x00Var = ((p00) this.z).u0;
                        if (x00Var.c == null) {
                            x00Var.c = new u00();
                        }
                        x00Var.c.x((t00) this.y);
                        return;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        fv6 fv6Var = (fv6) this.y;
                        Typeface typeface = (Typeface) this.z;
                        ve2 ve2Var = (ve2) fv6Var.x;
                        if (ve2Var != null) {
                            ve2Var.s(typeface);
                            return;
                        }
                        return;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        fa2 fa2VarM = fa2.m();
                        String str = zc1.e;
                        StringBuilder sb = new StringBuilder("Scheduling work ");
                        y58 y58Var = (y58) this.y;
                        sb.append(y58Var.a);
                        fa2VarM.a(str, sb.toString());
                        ((zc1) this.z).a.e(new y58[]{y58Var});
                        return;
                    case 9:
                        yq2 yq2VarA = yq2.a();
                        yq2VarA.getClass();
                        hl0.g();
                        yq2VarA.d.set(true);
                        ((aa2) this.z).y.y = true;
                        ((aa2) this.z).x.getViewTreeObserver().removeOnDrawListener((aa2) this.y);
                        ((aa2) this.z).y.x.clear();
                        return;
                    case 10:
                        try {
                            if (((gi2) this.z).n == null) {
                                gi2 gi2Var = (gi2) this.z;
                                Reader reader = gi2Var.p;
                                if (reader == null) {
                                    ByteBuffer byteBuffer = gi2Var.a.x;
                                    byteBuffer.position(0);
                                    gi2Var.p = gi2Var.h(new j18(byteBuffer));
                                } else {
                                    reader.reset();
                                }
                                gi2 gi2Var2 = (gi2) this.z;
                                gi2Var2.k(gi2Var2.p(gi2Var2.p));
                            }
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            e.printStackTrace();
                            ((gi2) this.z).n = gi2.s;
                        } catch (OutOfMemoryError e5) {
                            e = e5;
                            e.printStackTrace();
                            ((gi2) this.z).n = gi2.s;
                        }
                        return;
                    case 11:
                        zn2 zn2Var = (zn2) this.z;
                        if (zn2Var.d) {
                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                        }
                        try {
                            ((Runnable) this.y).run();
                            return;
                        } catch (Throwable th4) {
                            zn2Var.c.getClass();
                            if (Log.isLoggable("GlideExecutor", 6)) {
                                Log.e("GlideExecutor", "Request threw uncaught throwable", th4);
                                return;
                            }
                            return;
                        }
                    case 12:
                        ej2.u((jn3) this.y).resumeWith(tn2.f((Throwable) this.z));
                        return;
                    case 13:
                        while (true) {
                            try {
                                ((Runnable) this.y).run();
                            } catch (Throwable th5) {
                                e74.u(ar1.x, th5);
                            }
                            Runnable runnableO0 = ((nr3) this.z).o0();
                            if (runnableO0 == null) {
                                return;
                            }
                            this.y = runnableO0;
                            i++;
                            if (i >= 16) {
                                nr3 nr3Var = (nr3) this.z;
                                if (qs5.L(nr3Var.y, nr3Var)) {
                                    nr3 nr3Var2 = (nr3) this.z;
                                    qs5.K(nr3Var2.y, nr3Var2, this);
                                    return;
                                }
                            }
                            break;
                        }
                        break;
                    case 14:
                        sm smVar = (sm) this.z;
                        Object obj4 = this.y;
                        boolean z = smVar.z.get();
                        q98 q98Var = smVar.B;
                        if (z) {
                            if (q98Var.h == smVar) {
                                SystemClock.uptimeMillis();
                                q98Var.h = null;
                                q98Var.b();
                            }
                        } else if (q98Var.g != smVar) {
                            if (q98Var.h == smVar) {
                                SystemClock.uptimeMillis();
                                q98Var.h = null;
                                q98Var.b();
                            }
                        } else if (!q98Var.c) {
                            SystemClock.uptimeMillis();
                            q98Var.g = null;
                            tu3 tu3Var = q98Var.a;
                            if (tu3Var != null) {
                                if (Looper.myLooper() == Looper.getMainLooper()) {
                                    tu3Var.i(obj4);
                                } else {
                                    tu3Var.g(obj4);
                                }
                            }
                        }
                        smVar.y = 3;
                        return;
                    case 15:
                        ((cd2) this.y).accept(this.z);
                        return;
                    case 16:
                        ((xc0) this.z).E((nw1) this.y, Unit.INSTANCE);
                        return;
                    case 17:
                        try {
                            c();
                            return;
                        } catch (Error e6) {
                            synchronized (((oj6) this.z).y) {
                                ((oj6) this.z).z = 1;
                                throw e6;
                            }
                        }
                    case 18:
                        sj6 sj6Var = (sj6) this.z;
                        try {
                            ((Runnable) this.y).run();
                            return;
                        } finally {
                            sj6Var.a();
                        }
                    case 19:
                        try {
                            ((Runnable) this.z).run();
                            synchronized (((tj6) this.y).B) {
                                ((tj6) this.y).a();
                                break;
                            }
                            return;
                        } catch (Throwable th6) {
                            synchronized (((tj6) this.y).B) {
                                ((tj6) this.y).a();
                                throw th6;
                            }
                        }
                    case 20:
                        qw7 qw7Var = ((SwipeDismissBehavior) this.z).a;
                        if (qw7Var == null || !qw7Var.g()) {
                            return;
                        }
                        ((View) this.y).postOnAnimation(this);
                        return;
                    case 21:
                        a();
                        return;
                    case 22:
                        u77 u77Var = (u77) this.y;
                        s77 s77Var = (s77) u77Var.x;
                        try {
                            if (s77Var.g(((Callable) this.z).call())) {
                                return;
                            } else {
                                throw new IllegalStateException("Cannot set the result of a completed task.");
                            }
                        } catch (CancellationException unused) {
                            if (s77Var.f()) {
                                return;
                            }
                            a66.m("Cannot cancel a completed task.");
                            return;
                        } catch (Exception e7) {
                            u77Var.b(e7);
                            return;
                        }
                    case 23:
                        ka7 ka7Var = ((ja7) this.z).c;
                        Pair pair = (Pair) this.y;
                        ax axVar = (ax) pair.first;
                        ky kyVar = (ky) pair.second;
                        kyVar.c.g(kyVar, "ThrottlingProducer", null);
                        ka7Var.a.b(new ja7(ka7Var, axVar), kyVar);
                        return;
                    case 24:
                        View view2 = (View) this.y;
                        ly7 ly7Var = (ly7) this.z;
                        int i2 = ly7Var.c;
                        String str2 = ly7Var.h;
                        try {
                            if ("tmpfile".equals(str2) && -1 == i2) {
                                ly7.c(ly7Var, view2);
                                return;
                            }
                            if (!"tmpfile".equals(str2) || -1 == i2) {
                                if (!"base64".equals(str2) && !"zip-base64".equals(str2)) {
                                    if ("data-uri".equals(str2)) {
                                        ly7.b(ly7Var, view2);
                                        return;
                                    }
                                    return;
                                }
                                ly7.a(ly7Var, view2);
                                return;
                            }
                            File file = ly7Var.g;
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                ly7Var.g(view2, fileOutputStream);
                                fileOutputStream.close();
                                ly7Var.i.resolve(Uri.fromFile(file).toString());
                                return;
                            } catch (Throwable th7) {
                                fileOutputStream.close();
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            r41 r41Var = ly7.n;
                            Log.e("ly7", "Failed to capture view snapshot", th8);
                            ly7Var.m("Failed to capture view snapshot: " + (th8.getMessage() != null ? th8.getMessage() : th8.toString()), th8);
                            return;
                        }
                    case 25:
                        if (((t2) ((k58) this.z).x).x instanceof w1) {
                            return;
                        }
                        try {
                            sd2 sd2Var = (sd2) ((ol6) this.y).get();
                            if (sd2Var == null) {
                                throw new IllegalStateException("Worker was marked important (" + ((k58) this.z).z.c + ") but did not provide ForegroundInfo");
                            }
                            fa2.m().a(k58.D, "Updating notification for " + ((k58) this.z).z.c);
                            k58 k58Var = (k58) this.z;
                            ol6 ol6Var = k58Var.x;
                            l58 l58Var = k58Var.B;
                            Context context = k58Var.y;
                            UUID uuid = k58Var.A.y.a;
                            l58Var.getClass();
                            ol6 ol6Var2 = new ol6();
                            l58Var.a.w(new eq4(l58Var, ol6Var2, uuid, sd2Var, context, 1));
                            ol6Var.k(ol6Var2);
                            return;
                        } catch (Throwable th9) {
                            ((k58) this.z).x.j(th9);
                            return;
                        }
                    case 26:
                        if (((t2) ((h68) this.z).M).x instanceof w1) {
                            return;
                        }
                        try {
                            ((et3) this.y).get();
                            fa2.m().a(h68.O, "Starting work for " + ((h68) this.z).z.c);
                            h68 h68Var = (h68) this.z;
                            h68Var.M.k(h68Var.A.d());
                            return;
                        } catch (Throwable th10) {
                            ((h68) this.z).M.j(th10);
                            return;
                        }
                    case 27:
                        b();
                        return;
                    case 28:
                        xp0 xp0Var = (xp0) this.y;
                        u9 u9Var = (u9) this.z;
                        ud udVar = (ud) u9Var.z;
                        d88 d88Var = (d88) ((zo2) u9Var.C).G.get((de) u9Var.x);
                        if (d88Var == null) {
                            return;
                        }
                        if (xp0Var.y != 0) {
                            d88Var.o(xp0Var, null);
                            return;
                        }
                        u9Var.y = true;
                        if (udVar.j()) {
                            if (!u9Var.y || (tv2Var = (tv2) u9Var.A) == null) {
                                return;
                            }
                            udVar.k(tv2Var, (Set) u9Var.B);
                            return;
                        }
                        try {
                            udVar.k(null, udVar.a());
                            return;
                        } catch (SecurityException e8) {
                            Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                            udVar.b("Failed to get service from broker.");
                            d88Var.o(new xp0(10, null, null), null);
                            return;
                        }
                    default:
                        n88 n88Var = (n88) this.z;
                        b98 b98Var = (b98) this.y;
                        xp0 xp0Var2 = b98Var.y;
                        if (xp0Var2.y == 0) {
                            k98 k98Var = b98Var.z;
                            lq7.l(k98Var);
                            xp0 xp0Var3 = k98Var.z;
                            if (xp0Var3.y != 0) {
                                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(xp0Var3)), new Exception());
                                n88Var.n.d(xp0Var3);
                                n88Var.m.n();
                                return;
                            }
                            u9 u9Var2 = n88Var.n;
                            IBinder iBinder = k98Var.y;
                            if (iBinder == null) {
                                kr8Var = null;
                            } else {
                                int i3 = g6.h;
                                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                kr8Var = iInterfaceQueryLocalInterface instanceof tv2 ? (tv2) iInterfaceQueryLocalInterface : new kr8(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                            Set set = n88Var.k;
                            u9Var2.getClass();
                            if (kr8Var == null || set == null) {
                                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                                u9Var2.d(new xp0(4, null, null));
                            } else {
                                u9Var2.A = kr8Var;
                                u9Var2.B = set;
                                if (u9Var2.y) {
                                    ((ud) u9Var2.z).k(kr8Var, set);
                                }
                            }
                        } else {
                            n88Var.n.d(xp0Var2);
                        }
                        n88Var.m.n();
                        return;
                }
            } catch (Throwable th11) {
                nr3 nr3Var3 = (nr3) this.z;
                synchronized (nr3Var3.C) {
                    nr3.D.decrementAndGet(nr3Var3);
                    throw th11;
                }
            }
        } finally {
            LockSupport.unpark((Thread) this.y);
        }
    }

    public String toString() {
        String str;
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                t58 t58Var = new t58(jl2.class.getSimpleName(), 28);
                be1 be1Var = new be1(23, false);
                ((be1) t58Var.A).z = be1Var;
                t58Var.A = be1Var;
                be1Var.y = (il2) obj;
                return t58Var.toString();
            case 17:
                Runnable runnable = (Runnable) this.y;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i2 = ((oj6) obj).z;
                if (i2 == 1) {
                    str = "IDLE";
                } else if (i2 == 2) {
                    str = "QUEUING";
                } else if (i2 != 3) {
                    str = i2 != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jl2(Object obj, Object obj2, int i, boolean z) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    public jl2(oj6 oj6Var) {
        this.x = 17;
        this.z = oj6Var;
    }

    public /* synthetic */ jl2(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }
}
