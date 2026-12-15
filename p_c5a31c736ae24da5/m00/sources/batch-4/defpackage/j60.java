package defpackage;

import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j60 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j60(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws InterruptedException {
        int i = this.a;
        or1 or1Var = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                n60 n60Var = (n60) obj2;
                qp6 qp6Var = (qp6) obj;
                if (((AtomicBoolean) obj3).get()) {
                    throw new CancellationException();
                }
                ly6 ly6Var = n60Var.g;
                uo4 uo4Var = n60Var.f;
                or1 or1VarB = ly6Var.b(qp6Var);
                String str = qp6Var.a;
                if (or1VarB == null) {
                    g12.n("Did not find image for %s in staging area", str, n60.class);
                    uo4Var.getClass();
                    try {
                        jm4 jm4VarC = n60Var.c(qp6Var);
                        if (jm4VarC != null) {
                            s71 s71VarM0 = s71.m0((wa4) jm4VarC.y);
                            s71VarM0.getClass();
                            try {
                                or1 or1Var2 = new or1(s71VarM0);
                                s71VarM0.close();
                                or1Var = or1Var2;
                            } catch (Throwable th) {
                                s71VarM0.close();
                                throw th;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return or1Var;
                }
                g12.n("Found image for %s in staging area", str, n60.class);
                uo4Var.getClass();
                or1Var = or1VarB;
                if (Thread.interrupted()) {
                    g12.a.getClass();
                    if (vo4.l(2)) {
                        vo4.o(n60.class.getSimpleName(), 2, "Host thread was interrupted, decreasing reference count");
                    }
                    or1Var.close();
                    throw new InterruptedException();
                }
                return or1Var;
            case 1:
                return ((gd1) obj3).x.submit(new e((Callable) obj2, 21, (r21) obj));
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                String str2 = (String) obj;
                WorkDatabase workDatabase = ((sb5) obj3).e;
                ((ArrayList) obj2).addAll(workDatabase.C().v(str2));
                return workDatabase.B().h(str2);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj3;
                String str3 = (String) obj2;
                Exception exc = (Exception) obj;
                o77 o77Var = reactHostImpl.w;
                if (o77Var == null) {
                    return reactHostImpl.e(str3);
                }
                reactHostImpl.n.i("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
                return o77Var.b(new xo5(reactHostImpl, str3, exc), reactHostImpl.d);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                hf8 hf8Var = FirebaseAnalytics.getInstance(((yl7) obj3).a).a;
                hf8Var.getClass();
                hf8Var.a(new ne8(hf8Var, (String) null, (String) obj2, (Bundle) obj, false));
                return null;
            default:
                hf8 hf8Var2 = FirebaseAnalytics.getInstance(((yl7) obj3).a).a;
                hf8Var2.getClass();
                hf8Var2.a(new ne8(hf8Var2, (String) null, (String) obj2, obj, false));
                return null;
        }
    }
}
