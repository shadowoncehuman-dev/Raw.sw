package io.sentry;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.widget.Button;
import android.widget.Toast;
import defpackage.m17;
import defpackage.t73;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SentryPerformanceProvider;
import io.sentry.android.replay.ReplayIntegration;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class z6 implements g7, h4, io.sentry.android.core.i2, i7, io.sentry.util.f, e6, c4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ z6(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public void a(x3 x3Var) {
        ((e1) this.y).W(new x3());
    }

    public void b() {
        FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.y;
        WeakReference weakReference = feedbackShakeIntegration.B;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        Boolean bool = io.sentry.android.core.h0.B.A;
        if (activity == null || feedbackShakeIntegration.z == null || !feedbackShakeIntegration.A || feedbackShakeIntegration.e(activity) || Boolean.TRUE.equals(bool)) {
            return;
        }
        activity.runOnUiThread(new wp5(feedbackShakeIntegration, 28, activity));
    }

    public Object c() {
        io.sentry.cache.tape.j jVar;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 7:
                j5 j5Var = (j5) obj;
                int i2 = SentryPerformanceProvider.C;
                return j5Var;
            case 13:
                return ((io.sentry.cache.c) obj).x.getSerializer();
            case 14:
                io.sentry.cache.g gVar = (io.sentry.cache.g) obj;
                SentryAndroidOptions sentryAndroidOptions = gVar.a;
                File fileB = io.sentry.cache.a.b(sentryAndroidOptions, ".scope-cache");
                if (fileB == null) {
                    sentryAndroidOptions.getLogger().t(r5.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
                    return new io.sentry.cache.tape.b();
                }
                File file = new File(fileB, "breadcrumbs.json");
                try {
                    int maxBreadcrumbs = sentryAndroidOptions.getMaxBreadcrumbs();
                    RandomAccessFile randomAccessFileI = io.sentry.cache.tape.j.i(file, false);
                    try {
                        jVar = new io.sentry.cache.tape.j(file, randomAccessFileI, maxBreadcrumbs, false);
                    } catch (Throwable th) {
                        randomAccessFileI.close();
                        throw th;
                    }
                    break;
                } catch (IOException unused) {
                    try {
                        file.delete();
                        int maxBreadcrumbs2 = sentryAndroidOptions.getMaxBreadcrumbs();
                        RandomAccessFile randomAccessFileI2 = io.sentry.cache.tape.j.i(file, false);
                        try {
                            jVar = new io.sentry.cache.tape.j(file, randomAccessFileI2, maxBreadcrumbs2, false);
                        } catch (Throwable th2) {
                            randomAccessFileI2.close();
                            throw th2;
                        }
                    } catch (IOException e) {
                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to create breadcrumbs queue", e);
                        return new io.sentry.cache.tape.b();
                    }
                    break;
                }
                return new io.sentry.cache.tape.e(jVar, new d(gVar));
            default:
                return Boolean.valueOf(io.sentry.util.h.b("androidx.core.app.FrameMetricsAggregator", (ILogger) obj));
        }
    }

    @Override // io.sentry.g7
    public void d(e7 e7Var) {
        b7 b7Var = (b7) this.y;
        o oVar = b7Var.q;
        if (oVar != null) {
            oVar.b(e7Var);
        }
        a7 a7Var = b7Var.f;
        o7 o7Var = b7Var.r;
        if (o7Var.g == null) {
            if (a7Var.a) {
                b7Var.u(a7Var.b, null);
                return;
            }
            return;
        }
        if (o7Var.f) {
            ListIterator listIterator = b7Var.c.listIterator();
            while (listIterator.hasNext()) {
                e7 e7Var2 = (e7) listIterator.next();
                if (!e7Var2.f && e7Var2.b == null) {
                    return;
                }
            }
        }
        b7Var.q();
    }

    public h5 e(h5 h5Var, l0 l0Var) {
        e6 e6Var = (e6) this.y;
        io.sentry.protocol.u uVar = h5Var.z;
        if (uVar != null) {
            String str = uVar.x;
            str.getClass();
            if (str.equals("sentry.java.android.react-native")) {
                h5Var.b("event.origin", "android");
                h5Var.b("event.environment", "java");
            } else if (str.equals("sentry.native.android.react-native")) {
                h5Var.b("event.origin", "android");
                h5Var.b("event.environment", "native");
            }
        }
        return e6Var != null ? ((z6) e6Var).e(h5Var, l0Var) : h5Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 */
    public void h(Object obj) {
        long j;
        int columnIndex;
        io.sentry.android.core.e eVar = (io.sentry.android.core.e) this.y;
        Uri uri = (Uri) obj;
        if (uri != null) {
            io.sentry.android.core.p2 p2Var = (io.sentry.android.core.p2) eVar.x;
            r6 r6Var = (r6) eVar.y;
            Button button = (Button) eVar.z;
            l5 l5Var = p2Var.A;
            try {
                Cursor cursorQuery = p2Var.getContext().getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_size")) == -1 || cursorQuery.isNull(columnIndex)) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            j = -1;
                        } else {
                            j = cursorQuery.getLong(columnIndex);
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } else {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    j = -1;
                }
            } catch (Throwable th3) {
                io.sentry.util.c.t(th3);
                r6Var.getLogger().m(r5.WARNING, "Unable to determine the size of the selected screenshot, the attachment size limit is applied when the feedback is captured.", th3);
            }
            if (j <= r6Var.getMaxAttachmentSize()) {
                p2Var.E = uri;
                l5Var.getClass();
                button.setText("Remove screenshot");
            } else {
                r6Var.getLogger().t(r5.WARNING, "Selected screenshot is larger than the maxAttachmentSize of %d bytes, dropping it.", new Object[]{Long.valueOf(r6Var.getMaxAttachmentSize())});
                Context context = p2Var.getContext();
                l5Var.getClass();
                Toast.makeText(context, "Screenshot is too large", 0).show();
            }
        }
    }

    public void l(e1 e1Var) {
        d7 d7VarX;
        Date date;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 2:
                e1Var.P(new m60((q1) obj, 26, e1Var));
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 6:
            case 7:
            default:
                e1Var.W((x3) obj);
                break;
            case 4:
                AtomicLong atomicLong = ((io.sentry.android.core.h1) obj).x;
                if (atomicLong.get() == 0 && (d7VarX = e1Var.x()) != null && (date = d7VarX.x) != null) {
                    atomicLong.set(date.getTime());
                    break;
                }
                break;
            case 5:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                d7 d7VarX2 = e1Var.x();
                if (d7VarX2 != null && d7VarX2.x != null) {
                    atomicBoolean.set(true);
                    break;
                }
                break;
            case 8:
                e1Var.P(new io.sentry.android.core.internal.gestures.d((io.sentry.android.core.internal.gestures.h) obj, 1, e1Var));
                break;
            case 9:
                ((q1[]) obj)[0] = e1Var.n();
                break;
            case 10:
                int i2 = ReplayIntegration.N;
                e1Var.getClass();
                e1Var.k(((io.sentry.android.replay.n) obj).c);
                break;
            case 11:
                int i3 = ReplayIntegration.N;
                e1Var.getClass();
                if (t73.d(e1Var.i(), (io.sentry.protocol.w) obj)) {
                    e1Var.k(io.sentry.protocol.w.y);
                }
                break;
            case 12:
                io.sentry.android.replay.capture.o oVar = (io.sentry.android.replay.capture.o) obj;
                e1Var.getClass();
                e1Var.k(oVar.e());
                String strO = e1Var.O();
                String strH0 = strO != null ? m17.H0(strO, '.') : null;
                io.sentry.android.replay.capture.b bVar = ((io.sentry.android.replay.capture.c) oVar).l;
                wj3 wj3Var = io.sentry.android.replay.capture.c.u[2];
                bVar.getClass();
                wj3Var.getClass();
                Object andSet = bVar.b.getAndSet(strH0);
                if (!t73.d(andSet, strH0)) {
                    io.sentry.android.replay.capture.a aVar = new io.sentry.android.replay.capture.a(andSet, strH0, bVar.d, 3);
                    io.sentry.android.replay.capture.c cVar = bVar.c;
                    r6 r6Var = cVar.a;
                    if (r6Var.getThreadChecker().c()) {
                        cVar.e.submit(new io.sentry.android.replay.util.i(new p2(7, aVar), "CaptureStrategy.runInBackground"));
                    } else {
                        try {
                            aVar.invoke();
                        } catch (Throwable th) {
                            r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                            return;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ z6(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj2;
    }
}
