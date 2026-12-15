package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import defpackage.il0;
import io.sentry.android.replay.b0;
import io.sentry.android.replay.u;
import io.sentry.g1;
import io.sentry.p2;
import io.sentry.protocol.w;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c {
    public static final /* synthetic */ wj3[] u = {new ji4(c.class, "recorderConfig", "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0), new ji4(c.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0), new ji4(c.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0), new ji4(c.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0), new ji4(c.class, "currentSegment", "getCurrentSegment()I", 0), new ji4(c.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0), new ji4(c.class, "isFlushed", "isFlushed()Z", 0)};
    public final r6 a;
    public final g1 b;
    public final io.sentry.transport.f c;
    public final ScheduledExecutorService d;
    public final ScheduledExecutorService e;
    public final x40 f;
    public final AtomicBoolean g;
    public io.sentry.android.replay.j h;
    public final b i;
    public final b j;
    public final AtomicLong k;
    public final b l;
    public final b m;
    public final b n;
    public final b o;
    public final b p;
    public final ConcurrentLinkedDeque q;
    public final Object r;
    public final LinkedHashSet s;
    public final LinkedHashSet t;

    public c(r6 r6Var, g1 g1Var, io.sentry.transport.f fVar, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2) {
        r6Var.getClass();
        fVar.getClass();
        scheduledExecutorService.getClass();
        scheduledExecutorService2.getClass();
        this.a = r6Var;
        this.b = g1Var;
        this.c = fVar;
        this.d = scheduledExecutorService;
        this.e = scheduledExecutorService2;
        fVar.getClass();
        x40 x40Var = new x40();
        x40Var.z = fVar;
        x40Var.A = new LinkedHashMap(10);
        this.f = x40Var;
        this.g = new AtomicBoolean(false);
        this.i = new b(this, this, 4);
        this.j = new b(this, this, 5);
        this.k = new AtomicLong();
        this.l = new b(this, this, 6);
        this.m = new b(w.y, this, this);
        this.n = new b(this, this, 1);
        this.o = new b(this, this, 2);
        this.p = new b(this, this, 3);
        this.q = new ConcurrentLinkedDeque();
        this.r = new Object();
        this.s = new LinkedHashSet();
        this.t = new LinkedHashSet();
    }

    public static k c(c cVar, long j, Date date, w wVar, int i, int i2, int i3, int i4, int i5) {
        List listB1;
        List listB2;
        b bVar = cVar.o;
        wj3[] wj3VarArr = u;
        s6 s6Var = (s6) bVar.a(wj3VarArr[5], cVar);
        io.sentry.android.replay.j jVar = cVar.h;
        String str = (String) cVar.l.a(wj3VarArr[2], cVar);
        ConcurrentLinkedDeque concurrentLinkedDeque = cVar.q;
        wVar.getClass();
        s6Var.getClass();
        concurrentLinkedDeque.getClass();
        synchronized (cVar.r) {
            listB1 = gl0.b1(cVar.s);
            listB2 = gl0.b1(cVar.t);
            cVar.s.clear();
            cVar.t.clear();
        }
        return h.a(cVar.b, cVar.a, j, date, wVar, i, i2, i3, s6Var, jVar, i4, i5, str, null, concurrentLinkedDeque, listB1, listB2);
    }

    public abstract void a(boolean z, Function1 function1);

    public abstract c b();

    public abstract void d(Function1 function1);

    public final w e() {
        return (w) this.m.a(u[3], this);
    }

    public final int f() {
        return ((Number) this.n.a(u[4], this)).intValue();
    }

    public final b0 g() {
        return (b0) this.i.a(u[0], this);
    }

    public abstract void h(b0 b0Var);

    public abstract void i(u uVar);

    /* JADX WARN: Code duplicated, block: B:16:0x0031 */
    /* JADX WARN: Code duplicated, block: B:47:0x0161 */
    /* JADX WARN: Code duplicated, block: B:50:0x0172 */
    /* JADX WARN: Code duplicated, block: B:51:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:54:0x01b1 */
    public void j(MotionEvent motionEvent) {
        int pointerId;
        int iFindPointerIndex;
        List listS;
        int pointerId2;
        int iFindPointerIndex2;
        long j;
        b0 b0VarG = g();
        if (b0VarG != null) {
            x40 x40Var = this.f;
            io.sentry.transport.f fVar = (io.sentry.transport.f) x40Var.z;
            LinkedHashMap linkedHashMap = (LinkedHashMap) x40Var.A;
            float f = b0VarG.d;
            float f2 = b0VarG.c;
            int actionMasked = motionEvent.getActionMasked();
            int i = 10;
            int i2 = -1;
            if (actionMasked == 0) {
                pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
                if (iFindPointerIndex != -1) {
                    listS = null;
                } else {
                    linkedHashMap.put(Integer.valueOf(pointerId), new ArrayList(10));
                    io.sentry.rrweb.g gVar = new io.sentry.rrweb.g();
                    ((io.sentry.rrweb.b) gVar).y = fVar.d();
                    gVar.C = motionEvent.getX(iFindPointerIndex) * f2;
                    gVar.D = motionEvent.getY(iFindPointerIndex) * f;
                    gVar.B = 0;
                    gVar.F = pointerId;
                    gVar.A = io.sentry.rrweb.f.TouchStart;
                    listS = hl0.S(gVar);
                }
            } else if (actionMasked == 1) {
                pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId2);
                if (iFindPointerIndex2 != -1) {
                    listS = null;
                } else {
                    linkedHashMap.remove(Integer.valueOf(pointerId2));
                    io.sentry.rrweb.g gVar2 = new io.sentry.rrweb.g();
                    ((io.sentry.rrweb.b) gVar2).y = fVar.d();
                    gVar2.C = motionEvent.getX(iFindPointerIndex2) * f2;
                    gVar2.D = motionEvent.getY(iFindPointerIndex2) * f;
                    gVar2.B = 0;
                    gVar2.F = pointerId2;
                    gVar2.A = io.sentry.rrweb.f.TouchEnd;
                    listS = hl0.S(gVar2);
                }
            } else if (actionMasked == 2) {
                long jD = fVar.d();
                long j2 = x40Var.y;
                long j3 = 0;
                if (j2 == 0 || j2 + 50 <= jD) {
                    x40Var.y = jD;
                    Set<Integer> setKeySet = linkedHashMap.keySet();
                    setKeySet.getClass();
                    for (Integer num : setKeySet) {
                        num.getClass();
                        int iFindPointerIndex3 = motionEvent.findPointerIndex(num.intValue());
                        if (iFindPointerIndex3 == i2) {
                            j = j3;
                        } else {
                            j = j3;
                            if (x40Var.x == j) {
                                x40Var.x = jD;
                            }
                            Object obj = linkedHashMap.get(num);
                            obj.getClass();
                            io.sentry.rrweb.h hVar = new io.sentry.rrweb.h();
                            hVar.y = motionEvent.getX(iFindPointerIndex3) * f2;
                            hVar.z = motionEvent.getY(iFindPointerIndex3) * f;
                            hVar.x = 0;
                            hVar.A = jD - x40Var.x;
                            ((Collection) obj).add(hVar);
                        }
                        j3 = j;
                        i2 = -1;
                    }
                    long j4 = j3;
                    long j5 = jD - x40Var.x;
                    if (j5 > 500) {
                        ArrayList arrayList = new ArrayList(linkedHashMap.size());
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            int iIntValue = ((Number) entry.getKey()).intValue();
                            ArrayList<io.sentry.rrweb.h> arrayList2 = (ArrayList) entry.getValue();
                            if (!arrayList2.isEmpty()) {
                                io.sentry.rrweb.i iVar = new io.sentry.rrweb.i();
                                ((io.sentry.rrweb.b) iVar).y = jD;
                                ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, i));
                                for (io.sentry.rrweb.h hVar2 : arrayList2) {
                                    hVar2.A -= j5;
                                    arrayList3.add(hVar2);
                                    iVar = iVar;
                                }
                                io.sentry.rrweb.i iVar2 = iVar;
                                iVar2.B = arrayList3;
                                iVar2.A = iIntValue;
                                arrayList.add(iVar2);
                                Object obj2 = linkedHashMap.get(Integer.valueOf(iIntValue));
                                obj2.getClass();
                                ((ArrayList) obj2).clear();
                                i = 10;
                            }
                        }
                        x40Var.x = j4;
                        listS = arrayList;
                    } else {
                        listS = null;
                    }
                } else {
                    listS = null;
                }
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
                    if (iFindPointerIndex != -1) {
                        linkedHashMap.put(Integer.valueOf(pointerId), new ArrayList(10));
                        io.sentry.rrweb.g gVar3 = new io.sentry.rrweb.g();
                        ((io.sentry.rrweb.b) gVar3).y = fVar.d();
                        gVar3.C = motionEvent.getX(iFindPointerIndex) * f2;
                        gVar3.D = motionEvent.getY(iFindPointerIndex) * f;
                        gVar3.B = 0;
                        gVar3.F = pointerId;
                        gVar3.A = io.sentry.rrweb.f.TouchStart;
                        listS = hl0.S(gVar3);
                    }
                } else if (actionMasked == 6) {
                    pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId2);
                    if (iFindPointerIndex2 != -1) {
                        linkedHashMap.remove(Integer.valueOf(pointerId2));
                        io.sentry.rrweb.g gVar4 = new io.sentry.rrweb.g();
                        ((io.sentry.rrweb.b) gVar4).y = fVar.d();
                        gVar4.C = motionEvent.getX(iFindPointerIndex2) * f2;
                        gVar4.D = motionEvent.getY(iFindPointerIndex2) * f;
                        gVar4.B = 0;
                        gVar4.F = pointerId2;
                        gVar4.A = io.sentry.rrweb.f.TouchEnd;
                        listS = hl0.S(gVar4);
                    }
                }
                listS = null;
            } else {
                linkedHashMap.clear();
                io.sentry.rrweb.g gVar5 = new io.sentry.rrweb.g();
                ((io.sentry.rrweb.b) gVar5).y = fVar.d();
                gVar5.C = motionEvent.getX() * f2;
                gVar5.D = motionEvent.getY() * f;
                gVar5.B = 0;
                gVar5.F = 0;
                gVar5.A = io.sentry.rrweb.f.TouchCancel;
                listS = hl0.S(gVar5);
            }
            if (listS != null) {
                ml0.n0(this.q, listS);
            }
        }
    }

    public abstract void k();

    public final void l(int i) {
        wj3 wj3Var = u[4];
        Integer numValueOf = Integer.valueOf(i);
        b bVar = this.n;
        bVar.getClass();
        wj3Var.getClass();
        Object andSet = bVar.b.getAndSet(numValueOf);
        if (t73.d(andSet, numValueOf)) {
            return;
        }
        sv5 sv5Var = new sv5(andSet, numValueOf, bVar.d, 1);
        c cVar = bVar.c;
        r6 r6Var = cVar.a;
        if (r6Var.getThreadChecker().c()) {
            cVar.e.submit(new io.sentry.android.replay.util.i(new p2(2, sv5Var), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            sv5Var.invoke();
        } catch (Throwable th) {
            r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
        }
    }

    public final void m(b0 b0Var) {
        wj3 wj3Var = u[0];
        b bVar = this.i;
        bVar.getClass();
        wj3Var.getClass();
        Object andSet = bVar.b.getAndSet(b0Var);
        if (t73.d(andSet, b0Var)) {
            return;
        }
        a aVar = new a(andSet, b0Var, bVar.d, 1);
        c cVar = bVar.c;
        r6 r6Var = cVar.a;
        if (r6Var.getThreadChecker().c()) {
            cVar.e.submit(new io.sentry.android.replay.util.i(new p2(5, aVar), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            aVar.invoke();
        } catch (Throwable th) {
            r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
        }
    }

    public final void n(Date date) {
        wj3 wj3Var = u[1];
        b bVar = this.j;
        bVar.getClass();
        wj3Var.getClass();
        Object andSet = bVar.b.getAndSet(date);
        if (t73.d(andSet, date)) {
            return;
        }
        a aVar = new a(andSet, date, bVar.d, 2);
        c cVar = bVar.c;
        r6 r6Var = cVar.a;
        if (r6Var.getThreadChecker().c()) {
            cVar.e.submit(new io.sentry.android.replay.util.i(new p2(6, aVar), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            aVar.invoke();
        } catch (Throwable th) {
            r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
        }
    }

    public void o(int i, w wVar, s6 s6Var) {
        wVar.getClass();
        this.h = new io.sentry.android.replay.j(this.a, wVar);
        wj3[] wj3VarArr = u;
        wj3 wj3Var = wj3VarArr[3];
        b bVar = this.m;
        bVar.getClass();
        wj3Var.getClass();
        Object andSet = bVar.b.getAndSet(wVar);
        if (!t73.d(andSet, wVar)) {
            a aVar = new a(andSet, wVar, bVar.d, 0);
            c cVar = bVar.c;
            r6 r6Var = cVar.a;
            if (r6Var.getThreadChecker().c()) {
                cVar.e.submit(new io.sentry.android.replay.util.i(new p2(1, aVar), "CaptureStrategy.runInBackground"));
            } else {
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }
        }
        l(i);
        if (s6Var == null) {
            s6Var = this instanceof o ? s6.SESSION : s6.BUFFER;
        }
        s6Var.getClass();
        wj3 wj3Var2 = wj3VarArr[5];
        b bVar2 = this.o;
        bVar2.getClass();
        wj3Var2.getClass();
        Object andSet2 = bVar2.b.getAndSet(s6Var);
        if (!t73.d(andSet2, s6Var)) {
            sv5 sv5Var = new sv5(andSet2, s6Var, bVar2.d, 2);
            c cVar2 = bVar2.c;
            r6 r6Var2 = cVar2.a;
            if (r6Var2.getThreadChecker().c()) {
                cVar2.e.submit(new io.sentry.android.replay.util.i(new p2(3, sv5Var), "CaptureStrategy.runInBackground"));
            } else {
                try {
                    sv5Var.invoke();
                } catch (Throwable th2) {
                    r6Var2.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                }
            }
        }
        n(new Date());
        this.k.set(this.c.d());
    }

    public abstract void p();
}
