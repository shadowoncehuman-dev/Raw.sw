package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Surface;
import com.ajit.reactnativetruecaller.TruecallerModule;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.google.firebase.FirebaseCommonRegistrar;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.e;
import io.sentry.android.core.i2;
import io.sentry.android.core.p2;
import io.sentry.b7;
import io.sentry.e1;
import io.sentry.e4;
import io.sentry.h4;
import io.sentry.q1;
import io.sentry.r4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class m60 implements yn0, nt3, mt3, d12, xw4, r44, w74, bs0, v84, TracingStateListener, qt0, z76, gc7, p47, i7, y47, e4, h4, i2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ m60(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public int a(Object obj) {
        Context context = (Context) this.y;
        ue2 ue2Var = (ue2) this.z;
        l44 l44Var = (l44) obj;
        String str = l44Var.b;
        return ((str.equals(ue2Var.n) || str.equals(s44.c(ue2Var))) && l44Var.c(context, ue2Var, false) && l44Var.d(ue2Var)) ? 1 : 0;
    }

    public void accept(Object obj) {
        int i = this.x;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (i) {
            case 11:
                x84 x84Var = (x84) obj3;
                vd7 vd7VarB = (vd7) obj2;
                p75 p75Var = (p75) obj;
                x84Var.getClass();
                i33 i33Var = vd7VarB.H;
                if (!i33Var.isEmpty()) {
                    ud7 ud7VarC = vd7VarB.a().c();
                    em7 em7VarH = i33Var.e().h();
                    while (em7VarH.hasNext()) {
                        rd7 rd7Var = (rd7) em7VarH.next();
                        md7 md7Var = (md7) x84Var.j.E.get(rd7Var.a.b);
                        if (md7Var == null || rd7Var.a.a != md7Var.a) {
                            ud7VarC.a(rd7Var);
                        } else {
                            ud7VarC.a(new rd7(md7Var, rd7Var.b));
                        }
                    }
                    vd7VarB = ud7VarC.b();
                }
                p75Var.J(vd7VarB);
                break;
            case 12:
                r64 r64Var = (r64) obj2;
                l74 l74Var = (l74) ((x84) obj3).g.get();
                if (l74Var != null && !l74Var.j()) {
                    l74Var.g(r64Var, false);
                    break;
                }
                break;
            case 13:
                x84 x84Var2 = (x84) obj3;
                Surface surface = (Surface) obj2;
                p75 p75Var2 = (p75) obj;
                ((l74) x84Var2.g.get()).getClass();
                if (surface != null) {
                    w84 w84Var = new w84(surface);
                    x84Var2.l = w84Var;
                    p75Var2.O(w84Var);
                } else {
                    p75Var2.O(null);
                    x84Var2.l = null;
                }
                break;
            default:
                qi2 qi2Var = (qi2) obj3;
                ((g94) obj).i(qi2Var.y, (z84) qi2Var.z, (b64) obj2);
                break;
        }
    }

    public Object apply(Object obj) {
        b86 b86Var = (b86) this.y;
        pu puVar = (pu) this.z;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        yt ytVar = b86Var.A;
        ArrayList arrayListQ = b86Var.q(sQLiteDatabase, puVar, ytVar.b);
        for (hb5 hb5Var : hb5.values()) {
            if (hb5Var != puVar.c) {
                int size = ytVar.b - arrayListQ.size();
                if (size <= 0) {
                    break;
                }
                n21 n21VarA = pu.a();
                n21VarA.G(puVar.a);
                if (hb5Var == null) {
                    of7.p("Null priority");
                    return null;
                }
                n21VarA.z = hb5Var;
                n21VarA.y = puVar.b;
                arrayListQ.addAll(b86Var.q(sQLiteDatabase, n21VarA.q(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayListQ.size(); i++) {
            sb.append(((hu) arrayListQ.get(i)).a);
            if (i < arrayListQ.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new a86(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListQ.listIterator();
        while (listIterator.hasNext()) {
            hu huVar = (hu) listIterator.next();
            long j2 = huVar.a;
            if (map.containsKey(Long.valueOf(j2))) {
                sa6 sa6VarC = huVar.c.c();
                for (a86 a86Var : (Set) map.get(Long.valueOf(j2))) {
                    sa6VarC.s(a86Var.a, a86Var.b);
                }
                listIterator.set(new hu(j2, huVar.b, sa6VarC.x()));
            }
        }
        return arrayListQ;
    }

    public void b() {
        Activity activity;
        p2 p2Var = (p2) this.y;
        WeakReference weakReference = (WeakReference) this.z;
        if (r4.c().l().getFeedbackOptions().i.w() || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.runOnUiThread(new wp5(p2Var, 29, activity));
    }

    public void c(r64 r64Var) {
        int i = this.x;
        Object obj = this.z;
        x74 x74Var = (x74) this.y;
        switch (i) {
            case 9:
                ((lm0) obj).f(x74Var.g.t);
                break;
            default:
                String str = ((g54) obj).x;
                if (TextUtils.isEmpty(str)) {
                    q40.I("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                } else {
                    p75 p75Var = x74Var.g.t;
                    if (p75Var.m0(17)) {
                        kb7 kb7VarY0 = p75Var.y0();
                        jb7 jb7Var = new jb7();
                        for (int i2 = 0; i2 < kb7VarY0.o(); i2++) {
                            if (TextUtils.equals(kb7VarY0.m(i2, jb7Var, 0L).b.a, str)) {
                                p75Var.L(i2);
                            }
                        }
                    } else {
                        q40.I("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    }
                }
                break;
        }
    }

    public Object d(sa6 sa6Var) {
        int i = this.x;
        Object obj = this.z;
        String str = (String) this.y;
        switch (i) {
            case 1:
                kn0 kn0Var = (kn0) obj;
                try {
                    Trace.beginSection(str);
                    return kn0Var.f.d(sa6Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) sa6Var.a(Context.class);
                int i2 = ((c82) obj).x;
                String strValueOf = "";
                switch (i2) {
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new cu(str, strValueOf);
        }
    }

    public a12[] e() {
        ga1 ga1Var = (ga1) this.y;
        ue2 ue2Var = (ue2) this.z;
        return new a12[]{ga1Var.c.e(ue2Var) ? new q27(ga1Var.c.k(ue2Var), null) : new fa1(ue2Var)};
    }

    public Object f(p77 p77Var) {
        ba5 ba5Var = (ba5) this.y;
        String str = (String) this.z;
        synchronized (ba5Var) {
            ((ok) ba5Var.y).remove(str);
        }
        return p77Var;
    }

    public void g(q1 q1Var) {
        int i = this.x;
        Object obj = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 25:
                e1 e1Var = (e1) obj;
                if (q1Var == ((b7) obj2)) {
                    e1Var.s();
                }
                break;
            default:
                e1 e1Var2 = (e1) obj;
                if (q1Var == ((q1) obj2)) {
                    e1Var2.s();
                }
                break;
        }
    }

    public void h(Object obj) {
        TruecallerModule.a((TruecallerModule) this.y, (xf2) this.z, (h7) obj);
    }

    @Override // defpackage.nt3
    public void i(Object obj, ua2 ua2Var) {
        z9 z9Var = (z9) obj;
        z9Var.i((q55) this.z, new d74(ua2Var, ((y61) this.y).B));
    }

    public void invoke(Object obj) {
        int i = this.x;
        Object obj2 = this.z;
        y9 y9Var = (y9) this.y;
        switch (i) {
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                ((z9) obj).h(y9Var, (b64) obj2);
                break;
            default:
                ((z9) obj).g(y9Var, (ue2) obj2);
                break;
        }
    }

    public Object k() {
        int i = this.x;
        Object obj = this.z;
        yh yhVar = (yh) this.y;
        switch (i) {
            case 23:
                Iterable iterable = (Iterable) obj;
                b86 b86Var = (b86) yhVar.c;
                b86Var.getClass();
                if (iterable.iterator().hasNext()) {
                    b86Var.e().compileStatement("DELETE FROM events WHERE _id in ".concat(b86.G(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((b86) yhVar.i).w(((Integer) entry.getValue()).intValue(), zw3.D, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    public void l(e1 e1Var) {
        e1Var.P(new e((ActivityLifecycleIntegration) this.y, e1Var, (q1) this.z));
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        int i2 = this.x;
        Object obj = this.z;
        v84 v84Var = (v84) this.y;
        switch (i2) {
            case 14:
                return l74Var.j() ? vv.w(new vk6(-100)) : sq7.b0((et3) v84Var.m(l74Var, r64Var, i), new fm(l74Var, r64Var, (g84) obj, 6));
            default:
                return l74Var.j() ? vv.w(new vk6(-100)) : sq7.b0((et3) v84Var.m(l74Var, r64Var, i), new fm(l74Var, r64Var, (u84) obj, 7));
        }
    }

    public void onComplete(p77 p77Var) {
        ((os1) this.y).a((Intent) this.z);
    }

    public boolean onMenuItemClick(MenuItem menuItem) {
        Map map = (Map) this.y;
        a02 a02Var = (a02) this.z;
        String str = (String) map.get(Integer.valueOf(menuItem.getItemId()));
        if (str == null) {
            return true;
        }
        a02Var.invoke(str, menuItem);
        return true;
    }

    public void onStateChanged(TracingState tracingState, boolean z) {
        ReactHostImpl reactHostImpl = (ReactHostImpl) this.y;
        ReactHostInspectorTarget reactHostInspectorTarget = (ReactHostInspectorTarget) this.z;
        AtomicInteger atomicInteger = ReactHostImpl.y;
        tracingState.getClass();
        int i = ip5.a[tracingState.ordinal()];
        if (i == 1 || i == 2) {
            if (InspectorFlags.getFrameRecordingEnabled()) {
                FrameTimingsObserver frameTimingsObserver = new FrameTimingsObserver(z, new i1(22, reactHostInspectorTarget));
                Activity activityB = reactHostImpl.b();
                frameTimingsObserver.setCurrentWindow(activityB != null ? activityB.getWindow() : null);
                frameTimingsObserver.start();
                reactHostImpl.u = frameTimingsObserver;
                return;
            }
            return;
        }
        if (i != 3) {
            c82.b();
            return;
        }
        FrameTimingsObserver frameTimingsObserver2 = reactHostImpl.u;
        if (frameTimingsObserver2 != null) {
            frameTimingsObserver2.stop();
        }
        reactHostImpl.u = null;
    }

    public /* synthetic */ m60(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }
}
