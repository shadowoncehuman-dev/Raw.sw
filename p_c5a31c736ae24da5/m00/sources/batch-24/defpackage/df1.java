package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import defpackage.df1;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.threaddump.b;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.b0;
import io.sentry.android.replay.i0;
import io.sentry.android.replay.screenshot.g;
import io.sentry.android.replay.screenshot.h;
import io.sentry.android.replay.screenshot.i;
import io.sentry.android.replay.util.c;
import io.sentry.android.replay.util.f;
import io.sentry.config.a;
import io.sentry.d;
import io.sentry.m5;
import io.sentry.r5;
import io.sentry.v6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class df1 implements i {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;
    public final Object p;
    public final Object q;
    public final Object r;
    public final Object s;
    public final Object t;

    public df1(i0 i0Var, ReplayIntegration replayIntegration, SentryAndroidOptions sentryAndroidOptions, b0 b0Var, c cVar, h52 h52Var) {
        i0Var.getClass();
        this.a = replayIntegration;
        this.b = sentryAndroidOptions;
        this.c = b0Var;
        this.d = h52Var;
        this.e = i0Var.B;
        this.f = i0Var.A;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(b0Var.a, b0Var.b, sentryAndroidOptions.getSessionReplay().q ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        bitmapCreateBitmap.getClass();
        this.g = bitmapCreateBitmap;
        h hVar = new h(this, 0);
        fq3 fq3Var = fq3.z;
        this.h = ej2.A(fq3Var, hVar);
        this.i = new AtomicBoolean(false);
        this.j = new f();
        this.k = new AtomicBoolean(false);
        this.l = new AtomicInteger(0);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = ej2.A(fq3Var, g.x);
        this.p = ej2.A(fq3Var, new h(this, 1));
        this.q = new Rect();
        this.r = new RectF();
        this.s = new int[2];
        this.t = new int[2];
    }

    public static final void f(AtomicInteger atomicInteger, final df1 df1Var, final View view, final b[] bVarArr, final io.sentry.android.replay.viewhierarchy.h hVar, final int i, final int i2, final boolean z) {
        if (atomicInteger.decrementAndGet() == 0 && ((ScheduledExecutorService) df1Var.e).submit(new io.sentry.android.replay.util.i(new Runnable() { // from class: io.sentry.android.replay.screenshot.f
            /* JADX WARN: Code duplicated, block: B:18:0x00a6 */
            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                int i4;
                df1 df1Var2 = this.x;
                int i5 = i;
                int i6 = i2;
                View view2 = view;
                io.sentry.android.replay.viewhierarchy.h hVar2 = hVar;
                boolean z2 = z;
                try {
                    boolean z3 = ((AtomicBoolean) df1Var2.m).get();
                    io.sentry.android.core.internal.threaddump.b[] bVarArr2 = bVarArr;
                    if (!z3 && !((Bitmap) df1Var2.g).isRecycled()) {
                        int i7 = 0;
                        for (int length = bVarArr2.length; i7 < length; length = length) {
                            io.sentry.android.core.internal.threaddump.b bVar = bVarArr2[i7];
                            if (bVar != null) {
                                Bitmap bitmap = (Bitmap) bVar.c;
                                if (bitmap.isRecycled()) {
                                    i3 = i5;
                                    i4 = i6;
                                } else {
                                    Canvas canvas = (Canvas) ((Lazy) df1Var2.p).getValue();
                                    Paint paint = (Paint) ((Lazy) df1Var2.o).getValue();
                                    Rect rect = (Rect) df1Var2.q;
                                    RectF rectF = (RectF) df1Var2.r;
                                    int i8 = bVar.a;
                                    int i9 = bVar.b;
                                    i3 = i5;
                                    b0 b0Var = (b0) df1Var2.c;
                                    i4 = i6;
                                    float f = b0Var.c;
                                    float f2 = b0Var.d;
                                    canvas.getClass();
                                    paint.getClass();
                                    rect.getClass();
                                    rectF.getClass();
                                    float f3 = (i8 - i3) * f;
                                    float f4 = (i9 - i4) * f2;
                                    rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                    rectF.set(f3, f4, (bitmap.getWidth() * f) + f3, (bitmap.getHeight() * f2) + f4);
                                    canvas.drawBitmap(bitmap, rect, rectF, paint);
                                    bitmap.recycle();
                                }
                            } else {
                                i3 = i5;
                                i4 = i6;
                            }
                            i7++;
                            i5 = i3;
                            i6 = i4;
                        }
                        df1Var2.d(view2, hVar2, z2);
                        df1Var2.h();
                        return;
                    }
                    ((SentryAndroidOptions) df1Var2.b).getLogger().t(r5.DEBUG, "PixelCopyStrategy is closed, skipping compositing", new Object[0]);
                    for (io.sentry.android.core.internal.threaddump.b bVar2 : bVarArr2) {
                        if (bVar2 != null) {
                            Bitmap bitmap2 = (Bitmap) bVar2.c;
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                        }
                    }
                    df1Var2.h();
                } catch (Throwable th) {
                    df1Var2.h();
                    throw th;
                }
            }
        }, "screenshot_recorder.composite")) == null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    Bitmap bitmap = (Bitmap) bVar.c;
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            }
            df1Var.h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.i
    public boolean a() {
        return ((AtomicBoolean) this.i).get();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [io.sentry.android.core.internal.util.m] */
    @Override // io.sentry.android.replay.screenshot.i
    public void b(final View view) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.b;
        Window windowR = a.r(view);
        if (windowR == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        final int i = 1;
        if (!((AtomicBoolean) this.n).compareAndSet(false, true)) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "PixelCopyStrategy capture is already in flight, skipping", new Object[0]);
            ((h52) this.d).invoke();
            return;
        }
        if (((AtomicBoolean) this.m).get()) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            h();
            return;
        }
        try {
            ((AtomicBoolean) this.k).set(false);
            m5.o(windowR, (Bitmap) this.g, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.core.internal.util.m
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i2) {
                    int i3 = i;
                    Object obj = view;
                    Object obj2 = this;
                    switch (i3) {
                        case BinaryTag.BOOLEAN /* 0 */:
                            ((AtomicInteger) obj2).set(i2);
                            ((CountDownLatch) obj).countDown();
                            break;
                        default:
                            df1 df1Var = (df1) obj2;
                            View view2 = (View) obj;
                            AtomicBoolean atomicBoolean = (AtomicBoolean) df1Var.m;
                            AtomicBoolean atomicBoolean2 = (AtomicBoolean) df1Var.i;
                            AtomicInteger atomicInteger = (AtomicInteger) df1Var.l;
                            SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) df1Var.b;
                            if (atomicBoolean.get()) {
                                sentryAndroidOptions2.getLogger().t(r5.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
                                df1Var.h();
                            } else if (i2 == 0) {
                                boolean z = ((AtomicBoolean) df1Var.k).get();
                                if (z && atomicInteger.incrementAndGet() <= 1) {
                                    sentryAndroidOptions2.getLogger().t(r5.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
                                    atomicBoolean2.set(false);
                                    df1Var.h();
                                } else {
                                    try {
                                        v6 sessionReplay = sentryAndroidOptions2.getSessionReplay();
                                        sessionReplay.getClass();
                                        io.sentry.android.replay.viewhierarchy.h hVarM = io.sentry.config.a.m(view2, null, sessionReplay);
                                        ArrayList arrayList = sentryAndroidOptions2.getSessionReplay().q ? new ArrayList() : null;
                                        v6 sessionReplay2 = sentryAndroidOptions2.getSessionReplay();
                                        sessionReplay2.getClass();
                                        ILogger logger = sentryAndroidOptions2.getLogger();
                                        logger.getClass();
                                        io.sentry.config.a.E(view2, hVarM, sessionReplay2, logger, arrayList);
                                        if (arrayList != null && !arrayList.isEmpty()) {
                                            ((h52) df1Var.d).invoke();
                                            df1Var.e(view2, arrayList, hVarM, !z);
                                        }
                                        if (((ScheduledExecutorService) df1Var.e).submit(new io.sentry.android.replay.util.i(new qx1(df1Var, view2, hVarM, z), "screenshot_recorder.mask")) == null) {
                                            df1Var.h();
                                        }
                                    } catch (RuntimeException e) {
                                        sentryAndroidOptions2.getLogger().m(r5.WARNING, "Failed to process replay frame", e);
                                        df1Var.h();
                                    }
                                }
                            } else {
                                sentryAndroidOptions2.getLogger().t(r5.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i2));
                                atomicInteger.set(0);
                                atomicBoolean2.set(false);
                                df1Var.h();
                            }
                            break;
                    }
                }
            }, (Handler) ((d) this.f).x);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to capture replay recording", th);
            ((AtomicInteger) this.l).set(0);
            ((AtomicBoolean) this.i).set(false);
            h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.i
    public void c() {
        if (((AtomicBoolean) this.n).compareAndSet(false, true)) {
            if (!((AtomicBoolean) this.i).get() || ((Bitmap) this.g).isRecycled()) {
                h();
            } else if (((ScheduledExecutorService) this.e).submit(new io.sentry.android.replay.util.i(new io.sentry.android.replay.screenshot.d(this, 1), "PixelCopyStrategy.emit")) == null) {
                h();
            }
        }
    }

    @Override // io.sentry.android.replay.screenshot.i
    public void close() {
        ((AtomicBoolean) this.m).set(true);
        ((AtomicInteger) this.l).set(0);
        g();
    }

    public void d(View view, io.sentry.android.replay.viewhierarchy.h hVar, boolean z) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.b;
        Bitmap bitmap = (Bitmap) this.g;
        if (((AtomicBoolean) this.m).get() || bitmap.isRecycled()) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
            return;
        }
        ((f) this.j).e(bitmap, hVar, (Matrix) ((Lazy) this.h).getValue());
        sentryAndroidOptions.getReplayController().getClass();
        ((ReplayIntegration) this.a).I0(bitmap);
        ((AtomicBoolean) this.i).set(true);
        ((AtomicBoolean) this.k).set(false);
        if (z) {
            ((AtomicInteger) this.l).set(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c5 */
    public void e(final View view, ArrayList arrayList, final io.sentry.android.replay.viewhierarchy.h hVar, final boolean z) {
        b[] bVarArr;
        Throwable th;
        final df1 df1Var;
        SurfaceHolder holder;
        df1 df1Var2 = this;
        int[] iArr = (int[]) df1Var2.t;
        int[] iArr2 = (int[]) df1Var2.s;
        view.getLocationOnScreen(iArr2);
        char c = 0;
        int i = iArr2[0];
        int i2 = iArr2[1];
        b[] bVarArr2 = new b[arrayList.size()];
        AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
        Iterator it = arrayList.iterator();
        final b[] bVarArr3 = bVarArr2;
        final int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            SurfaceView surfaceView = (SurfaceView) ((io.sentry.android.replay.viewhierarchy.f) it.next()).h.get();
            final Bitmap bitmapCreateBitmap = null;
            Surface surface = (surfaceView == null || (holder = surfaceView.getHolder()) == null) ? null : holder.getSurface();
            if (surfaceView == null || surface == null) {
                df1Var2 = this;
                bVarArr = bVarArr3;
                f(atomicInteger, df1Var2, view, bVarArr, hVar, i, i2, z);
                bVarArr3 = bVarArr;
            } else if (surface.isValid()) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                    try {
                        surfaceView.getLocationOnScreen(iArr);
                        try {
                            final int i5 = iArr[c];
                            final int i6 = i;
                            try {
                                final int i7 = iArr[1];
                                final int i8 = i2;
                                final AtomicInteger atomicInteger2 = atomicInteger;
                                df1Var = this;
                                try {
                                    PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.e
                                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                        public final void onPixelCopyFinished(int i9) {
                                            df1 df1Var3 = this.a;
                                            boolean z2 = ((AtomicBoolean) df1Var3.m).get();
                                            Bitmap bitmap = bitmapCreateBitmap;
                                            io.sentry.android.core.internal.threaddump.b[] bVarArr4 = bVarArr3;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            View view2 = view;
                                            io.sentry.android.replay.viewhierarchy.h hVar2 = hVar;
                                            int i10 = i6;
                                            int i11 = i8;
                                            boolean z3 = z;
                                            if (z2) {
                                                bitmap.recycle();
                                                df1.f(atomicInteger3, df1Var3, view2, bVarArr4, hVar2, i10, i11, z3);
                                                return;
                                            }
                                            if (i9 == 0) {
                                                bVarArr4[i3] = new io.sentry.android.core.internal.threaddump.b(i5, i7, bitmap);
                                            } else {
                                                bitmap.recycle();
                                                ((SentryAndroidOptions) df1Var3.b).getLogger().t(r5.INFO, "Failed to capture SurfaceView: %d", Integer.valueOf(i9));
                                            }
                                            df1.f(atomicInteger3, df1Var3, view2, bVarArr4, hVar2, i10, i11, z3);
                                        }
                                    };
                                    atomicInteger = atomicInteger2;
                                    i = i6;
                                    i2 = i8;
                                    try {
                                        PixelCopy.request(surfaceView, bitmapCreateBitmap, onPixelCopyFinishedListener, (Handler) ((d) df1Var.f).x);
                                        atomicInteger = atomicInteger;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bitmapCreateBitmap = bitmapCreateBitmap;
                                        ((SentryAndroidOptions) df1Var.b).getLogger().m(r5.WARNING, "Failed to capture SurfaceView", th);
                                        if (bitmapCreateBitmap != null) {
                                            bitmapCreateBitmap.recycle();
                                        }
                                        df1 df1Var3 = df1Var;
                                        atomicInteger = atomicInteger;
                                        bVarArr = bVarArr3;
                                        f(atomicInteger, df1Var3, view, bVarArr, hVar, i, i2, z);
                                        bVarArr3 = bVarArr;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    atomicInteger = atomicInteger2;
                                    i = i6;
                                    i2 = i8;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                i = i6;
                                df1Var = this;
                                bitmapCreateBitmap = bitmapCreateBitmap;
                                ((SentryAndroidOptions) df1Var.b).getLogger().m(r5.WARNING, "Failed to capture SurfaceView", th);
                                if (bitmapCreateBitmap != null) {
                                    bitmapCreateBitmap.recycle();
                                }
                                df1 df1Var4 = df1Var;
                                atomicInteger = atomicInteger;
                                bVarArr = bVarArr3;
                                f(atomicInteger, df1Var4, view, bVarArr, hVar, i, i2, z);
                                bVarArr3 = bVarArr;
                                c = 0;
                                df1Var2 = this;
                                i3 = i4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        atomicInteger = atomicInteger;
                        df1Var = df1Var2;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    atomicInteger = atomicInteger;
                    df1Var = df1Var2;
                }
            } else {
                bVarArr = bVarArr3;
                f(atomicInteger, df1Var2, view, bVarArr, hVar, i, i2, z);
                bVarArr3 = bVarArr;
            }
            c = 0;
            df1Var2 = this;
            i3 = i4;
        }
    }

    public void g() {
        if (((AtomicBoolean) this.n).compareAndSet(false, true)) {
            io.sentry.android.replay.util.i iVar = new io.sentry.android.replay.util.i(new io.sentry.android.replay.screenshot.d(this, 0), "PixelCopyStrategy.close");
            if (((ScheduledExecutorService) this.e).submit(iVar) == null) {
                iVar.run();
            }
        }
    }

    public void h() {
        ((AtomicBoolean) this.n).set(false);
        if (((AtomicBoolean) this.m).get()) {
            g();
        }
    }

    @Override // io.sentry.android.replay.screenshot.i
    public void onContentChanged() {
        ((AtomicBoolean) this.k).set(true);
    }

    public df1(iw3 iw3Var, nf4 nf4Var, lh0 lh0Var, kc kcVar, rz4 rz4Var, st1 st1Var, bb2 bb2Var, Iterable iterable, r57 r57Var, s8 s8Var, m45 m45Var, q02 q02Var, jo4 jo4Var, kl4 kl4Var, List list, ss1 ss1Var) {
        pr2 pr2Var = pr2.A;
        v60 v60Var = v60.H;
        lp1 lp1Var = lp1.H;
        nf4Var.getClass();
        q02Var.getClass();
        jo4Var.getClass();
        ss1Var.getClass();
        this.a = iw3Var;
        this.b = nf4Var;
        this.c = pr2Var;
        this.d = lh0Var;
        this.e = kcVar;
        this.f = rz4Var;
        this.g = v60Var;
        this.h = st1Var;
        this.i = lp1Var;
        this.j = bb2Var;
        this.k = iterable;
        this.l = r57Var;
        this.m = vt0.a;
        this.n = s8Var;
        this.o = m45Var;
        this.p = q02Var;
        this.q = jo4Var;
        this.r = list;
        this.s = ss1Var;
        this.t = new sh0(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public df1(iw3 iw3Var, nf4 nf4Var, pm4 pm4Var, d74 d74Var, rz4 rz4Var, Iterable iterable, r57 r57Var, s8 s8Var, m45 m45Var, q02 q02Var, jo4 jo4Var, kl4 kl4Var, int i) {
        jo4 jo4Var2;
        so4 so4Var = so4.C;
        ss1 ss1Var = vo4.H;
        if ((i & 65536) != 0) {
            jo4.b.getClass();
            jo4Var2 = io4.b;
        } else {
            jo4Var2 = jo4Var;
        }
        this(iw3Var, nf4Var, pm4Var, d74Var, rz4Var, st1.g, so4Var, iterable, r57Var, s8Var, m45Var, q02Var, jo4Var2, kl4Var, hl0.S(gc1.a), (i & 524288) != 0 ? uo4.B : ss1Var);
    }
}
