package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sc7 {
    public final Context a;
    public final hd4 b;
    public final sa6 c;
    public final FirebaseMessaging d;
    public final ScheduledThreadPoolExecutor f;
    public final qc7 h;
    public final ok e = new ok(0);
    public boolean g = false;

    public sc7(FirebaseMessaging firebaseMessaging, hd4 hd4Var, qc7 qc7Var, sa6 sa6Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.d = firebaseMessaging;
        this.b = hd4Var;
        this.h = qc7Var;
        this.c = sa6Var;
        this.a = context;
        this.f = scheduledThreadPoolExecutor;
    }

    public static void a(or8 or8Var) throws IOException {
        try {
            q23.e(or8Var, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        }
    }

    public final void b(String str) throws IOException {
        String strA = this.d.a();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        sa6 sa6Var = this.c;
        a(sa6Var.P(sa6Var.I0(strA, "/topics/" + str, bundle)));
    }

    public final void c(String str) throws IOException {
        String strA = this.d.a();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        sa6 sa6Var = this.c;
        a(sa6Var.P(sa6Var.I0(strA, "/topics/" + str, bundle)));
    }

    public final or8 d(pc7 pc7Var) {
        ArrayDeque arrayDeque;
        qc7 qc7Var = this.h;
        synchronized (qc7Var) {
            nc1 nc1Var = qc7Var.a;
            String str = pc7Var.c;
            nc1Var.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) nc1Var.A)) {
                synchronized (((ArrayDeque) nc1Var.B)) {
                    if (((ArrayDeque) nc1Var.B).add(str)) {
                        ((ScheduledThreadPoolExecutor) nc1Var.C).execute(new h35(15, nc1Var));
                    }
                }
            }
        }
        t77 t77Var = new t77();
        synchronized (this.e) {
            try {
                String str2 = pc7Var.c;
                if (this.e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.e.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(t77Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return t77Var.a;
    }

    public final synchronized void e(boolean z) {
        this.g = z;
    }

    public final void f() {
        boolean z;
        if (this.h.a() != null) {
            synchronized (this) {
                z = this.g;
            }
            if (z) {
                return;
            }
            h(0L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0093, please report this as an issue */
    public final boolean g() throws IOException {
        pc7 pc7VarA;
        while (true) {
            synchronized (this) {
                try {
                    pc7VarA = this.h.a();
                    if (pc7VarA == null) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                String str = pc7VarA.b;
                String str2 = pc7VarA.a;
                int iHashCode = str.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode == 85 && str.equals("U")) {
                        c(str2);
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                        }
                    } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Unknown topic operation" + pc7VarA + ".");
                    }
                } else if (str.equals("S")) {
                    b(str2);
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Unknown topic operation" + pc7VarA + ".");
                }
                qc7 qc7Var = this.h;
                synchronized (qc7Var) {
                    try {
                        nc1 nc1Var = qc7Var.a;
                        String str3 = pc7VarA.c;
                        synchronized (((ArrayDeque) nc1Var.B)) {
                            try {
                                if (((ArrayDeque) nc1Var.B).remove(str3)) {
                                    ((ScheduledThreadPoolExecutor) nc1Var.C).execute(new h35(15, nc1Var));
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                synchronized (this.e) {
                    try {
                        String str4 = pc7VarA.c;
                        if (this.e.containsKey(str4)) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.e.get(str4);
                            t77 t77Var = (t77) arrayDeque.poll();
                            if (t77Var != null) {
                                t77Var.b(null);
                            }
                            if (arrayDeque.isEmpty()) {
                                this.e.remove(str4);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (IOException e) {
                if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e.getMessage())) {
                    if (e.getMessage() != null) {
                        throw e;
                    }
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                    return false;
                }
                Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
                return false;
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    public final void h(long j) {
        this.f.schedule(new uc7(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), 28800L)), j, TimeUnit.SECONDS);
        e(true);
    }
}
