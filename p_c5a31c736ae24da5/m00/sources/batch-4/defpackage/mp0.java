package defpackage;

import android.view.View;
import com.facebook.react.modules.devloading.DevLoadingModule;
import io.github.expo.modules.v2.async.AsyncContext;
import io.github.expo.modules.v2.events.Event;
import io.github.expo.modules.v2.types.TypeDescriptor;
import io.sentry.ILogger;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.protocol.j0;
import io.sentry.protocol.k0;
import io.sentry.r5;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mp0 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ mp0(r57 r57Var, op0 op0Var, AtomicBoolean atomicBoolean, pp0 pp0Var, AtomicBoolean atomicBoolean2) {
        this.x = 0;
        this.y = r57Var;
        this.z = op0Var;
        this.A = atomicBoolean;
        this.C = pp0Var;
        this.B = atomicBoolean2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.C;
        Object obj2 = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        switch (i) {
            case 0:
                ((op0) obj4).run().h(new np0((r57) obj5, (AtomicBoolean) obj3, (pp0) obj, (AtomicBoolean) obj2), zh1.x);
                break;
            case 1:
                DevLoadingModule.a((DevLoadingModule) obj5, (String) obj4, (Double) obj3, (Double) obj2, (Boolean) obj);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Event.a((AsyncContext) obj5, (Event) obj4, (String) obj3, (TypeDescriptor) obj2, obj);
                break;
            default:
                AtomicReference atomicReference = (AtomicReference) obj5;
                View view = (View) obj4;
                List list = (List) obj3;
                CountDownLatch countDownLatch = (CountDownLatch) obj2;
                ILogger iLogger = (ILogger) obj;
                try {
                    ArrayList arrayList = new ArrayList(1);
                    j0 j0Var = new j0("android_view_system", arrayList);
                    k0 k0VarF = ViewHierarchyEventProcessor.f(view);
                    arrayList.add(k0VarF);
                    ViewHierarchyEventProcessor.d(view, k0VarF, list);
                    atomicReference.set(j0Var);
                    countDownLatch.countDown();
                } catch (Throwable th) {
                    iLogger.m(r5.ERROR, "Failed to process view hierarchy.", th);
                }
                break;
        }
    }

    public /* synthetic */ mp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
        this.C = obj5;
    }
}
