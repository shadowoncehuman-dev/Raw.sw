package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ga3 {
    public static final /* synthetic */ wj3[] d = {iz5.a.g(new wd5(hb0.NO_RECEIVER, ga3.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    public final String a;
    public final ThreadLocal b;
    public final g31 c;

    public ga3(Context context, String str) {
        no2 no2Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final int i = 0;
        rr5 rr5Var = new rr5(27, new Function1(this) { // from class: fa3
            public final /* synthetic */ ga3 y;

            {
                this.y = this;
            }

            public final Object invoke(Object obj) {
                int i2 = i;
                ga3 ga3Var = this.y;
                switch (i2) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        sv0 sv0Var = (sv0) obj;
                        sv0Var.getClass();
                        Log.w(iz5.a.b(ga3.class).j(), "CorruptionException in " + ga3Var.a + " DataStore running in process " + Process.myPid(), sv0Var);
                        return new ii4(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ga3Var.a;
                        LinkedHashSet linkedHashSet = wn6.a;
                        linkedHashSet.getClass();
                        return hl0.S(new vn6(context2, str2, xn6.a, new li(26, null, linkedHashSet), new wp(3, null)));
                }
            }
        });
        final int i2 = 1;
        Function1 function1 = new Function1(this) { // from class: fa3
            public final /* synthetic */ ga3 y;

            {
                this.y = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                ga3 ga3Var = this.y;
                switch (i3) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        sv0 sv0Var = (sv0) obj;
                        sv0Var.getClass();
                        Log.w(iz5.a.b(ga3.class).j(), "CorruptionException in " + ga3Var.a + " DataStore running in process " + Process.myPid(), sv0Var);
                        return new ii4(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ga3Var.a;
                        LinkedHashSet linkedHashSet = wn6.a;
                        linkedHashSet.getClass();
                        return hl0.S(new vn6(context2, str2, xn6.a, new li(26, null, linkedHashSet), new wp(3, null)));
                }
            }
        };
        ra1 ra1Var = xj1.a;
        nt0 nt0VarC = zj4.c(m91.x.plus(a51.a()));
        jn4 jn4Var = new jn4(str, rr5Var, function1, nt0VarC);
        d[0].getClass();
        no2 no2Var2 = (no2) jn4Var.d;
        if (no2Var2 == null) {
            synchronized (jn4Var.c) {
                try {
                    if (((no2) jn4Var.d) == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        List list = (List) function1.invoke(applicationContext);
                        uq0 uq0Var = new uq0(applicationContext, 1, jn4Var);
                        list.getClass();
                        jn4Var.d = new no2(new no2(new c41(new i52(new h52(2, uq0Var)), hl0.S(new ii(14, null, list)), rr5Var, nt0VarC)));
                    }
                    no2Var = (no2) jn4Var.d;
                    no2Var.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            no2Var2 = no2Var;
        }
        this.c = no2Var2;
    }

    public final void a(Function1 function1) {
    }
}
