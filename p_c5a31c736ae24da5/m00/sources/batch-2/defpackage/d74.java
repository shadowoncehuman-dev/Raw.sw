package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.razorpay.rn.RazorpayModuleImpl;
import com.testranker.android.R;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import io.sentry.ILogger;
import io.sentry.r5;
import io.sentry.react.k;
import io.sentry.react.l;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d74 implements kc, uc, x36, ab0, c15, i03, lh0, kk2, jb0, h21 {
    public static final String[] A = {RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "length", "last_touch_timestamp"};
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public d74(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        this.x = 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            p70.s("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = c44.a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (listQueryBroadcastReceivers.size() > 1) {
                q40.I("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                q40.u("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            this.y = new a74(context, str, bundle);
        } else if (i2 >= 28) {
            this.y = new z64(context, str, bundle);
        } else {
            this.y = new y64(context, str, bundle);
        }
        Looper looperMyLooper = Looper.myLooper();
        d0(new u64(), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        ((y64) this.y).a.setMediaButtonReceiver(pendingIntent);
        this.z = new j18(context, this);
    }

    public static void b(d74 d74Var, lk0 lk0Var) {
        d74Var.getClass();
        for (Map.Entry entry : new HashMap((HashMap) d74Var.y).entrySet()) {
            if (entry.getKey() != null) {
                q80.b();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!z(lk0Var, list).equals(z((lk0) d74Var.z, list))) {
                    throw null;
                }
            }
        }
        d74Var.z = lk0Var;
    }

    public static lk0 z(lk0 lk0Var, List list) {
        lk0Var.getClass();
        Map map = lk0Var.a;
        HashMap map2 = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                map2.remove(str);
            }
        }
        return new lk0(map2);
    }

    public void A(f61 f61Var) {
        synchronized (f61Var) {
        }
        Handler handler = (Handler) this.y;
        if (handler != null) {
            handler.post(new e(this, 6, f61Var));
        }
    }

    public void B(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.B(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void C(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        kg2 kg2Var = (kg2) this.y;
        xf2 xf2Var = kg2Var.w.I;
        uf2 uf2Var2 = kg2Var.y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.C(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void D(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.D(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void E(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.E(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void F(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.F(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void G(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.G(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void H(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        kg2 kg2Var = (kg2) this.y;
        xf2 xf2Var = kg2Var.w.I;
        uf2 uf2Var2 = kg2Var.y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.H(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void I(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.I(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void J(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.J(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void K(uf2 uf2Var, Bundle bundle, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.K(uf2Var, bundle, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void L(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.L(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void M(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.M(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
        }
    }

    public void N(uf2 uf2Var, View view, boolean z) {
        uf2Var.getClass();
        view.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.N(uf2Var, view, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            l lVar = ag2Var.a;
            ILogger iLogger = lVar.c;
            if (!"com.swmansion.rnscreens.ScreenStackFragment".equals(uf2Var.getClass().getCanonicalName())) {
                iLogger.t(r5.DEBUG, "Fragment is not a ScreenStackFragment, won't listen for the first draw.", new Object[0]);
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() == 0) {
                    iLogger.t(r5.WARNING, "Fragment view has no children, won't listen for the first draw.", new Object[0]);
                } else {
                    View childAt = viewGroup.getChildAt(0);
                    if (childAt == null || !(childAt.getContext() instanceof ReactContext)) {
                        iLogger.t(r5.WARNING, "Fragment view has no ReactContext, won't listen for the first draw.", new Object[0]);
                    } else if (childAt.getId() == -1) {
                        iLogger.t(r5.WARNING, "Screen has no id, won't listen for the first draw.", new Object[0]);
                    } else {
                        EventDispatcher eventDispatcherN = t73.n(t73.q(childAt));
                        k kVar = new k(lVar, eventDispatcherN, uf2Var, view);
                        eventDispatcherN.h(kVar);
                        lVar.d.put(uf2Var, kVar);
                    }
                }
            } else {
                iLogger.t(r5.WARNING, "Fragment view is not a ViewGroup, won't listen for the first draw.", new Object[0]);
            }
        }
    }

    public void O(uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        uf2 uf2Var2 = ((kg2) this.y).y;
        if (uf2Var2 != null) {
            uf2Var2.s().o.O(uf2Var, true);
        }
        for (ag2 ag2Var : (CopyOnWriteArrayList) this.z) {
            if (z) {
                ag2Var.getClass();
            }
            HashMap map = ag2Var.a.d;
            k kVar = (k) map.get(uf2Var);
            if (kVar != null) {
                kVar.a.a(kVar);
                map.remove(uf2Var);
            }
        }
    }

    public void P(String str, PrintWriter printWriter) {
        uu3 uu3Var = (uu3) this.z;
        if (uu3Var.b.d() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String strConcat = str.concat("    ");
            for (int i = 0; i < uu3Var.b.d(); i++) {
                tu3 tu3Var = (tu3) uu3Var.b.e(i);
                printWriter.print(str);
                printWriter.print("  #");
                rt6 rt6Var = uu3Var.b;
                if (rt6Var.x) {
                    eo7.a(rt6Var);
                }
                printWriter.print(rt6Var.y[i]);
                printWriter.print(": ");
                printWriter.println(tu3Var.toString());
                printWriter.print(strConcat);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(strConcat);
                printWriter.print("mLoader=");
                printWriter.println(tu3Var.l);
                q98 q98Var = tu3Var.l;
                String strConcat2 = strConcat.concat("  ");
                q98Var.getClass();
                printWriter.print(strConcat2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(q98Var.a);
                if (q98Var.b || q98Var.e) {
                    printWriter.print(strConcat2);
                    printWriter.print("mStarted=");
                    printWriter.print(q98Var.b);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(q98Var.e);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (q98Var.c || q98Var.d) {
                    printWriter.print(strConcat2);
                    printWriter.print("mAbandoned=");
                    printWriter.print(q98Var.c);
                    printWriter.print(" mReset=");
                    printWriter.println(q98Var.d);
                }
                if (q98Var.g != null) {
                    printWriter.print(strConcat2);
                    printWriter.print("mTask=");
                    printWriter.print(q98Var.g);
                    printWriter.print(" waiting=");
                    q98Var.g.getClass();
                    printWriter.println(false);
                }
                if (q98Var.h != null) {
                    printWriter.print(strConcat2);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(q98Var.h);
                    printWriter.print(" waiting=");
                    q98Var.h.getClass();
                    printWriter.println(false);
                }
                if (tu3Var.n != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mCallbacks=");
                    printWriter.println(tu3Var.n);
                    b40 b40Var = tu3Var.n;
                    String strConcat3 = strConcat.concat("  ");
                    b40Var.getClass();
                    printWriter.print(strConcat3);
                    printWriter.print("mDeliveredData=");
                    printWriter.println(b40Var.y);
                }
                printWriter.print(strConcat);
                printWriter.print("mData=");
                q98 q98Var2 = tu3Var.l;
                Object obj = ((gi4) tu3Var).e;
                Object obj2 = obj != gi4.k ? obj : null;
                q98Var2.getClass();
                StringBuilder sb = new StringBuilder(64);
                if (obj2 == null) {
                    sb.append("null");
                } else {
                    Class<?> cls = obj2.getClass();
                    sb.append(cls.getSimpleName());
                    sb.append("{");
                    sb.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb.append("}");
                }
                printWriter.println(sb.toString());
                printWriter.print(strConcat);
                printWriter.print("mStarted=");
                printWriter.println(((gi4) tu3Var).c > 0);
            }
        }
    }

    public CctBackendFactory Q(String str) {
        Bundle bundle;
        Map map;
        if (((Map) this.z) == null) {
            Context context = (Context) this.y;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    bundle = null;
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                        bundle = null;
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map2 = new HashMap();
                for (String str2 : bundle.keySet()) {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof String) && str2.startsWith("backend:")) {
                        for (String str3 : ((String) obj).split(",", -1)) {
                            String strTrim = str3.trim();
                            if (!strTrim.isEmpty()) {
                                map2.put(strTrim, str2.substring(8));
                            }
                        }
                    }
                }
                map = map2;
            }
            this.z = map;
        }
        String str4 = (String) ((Map) this.z).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public HashMap R() throws j41 {
        try {
            ((String) this.z).getClass();
            Cursor cursorQuery = ((oy6) this.y).getReadableDatabase().query((String) this.z, A, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new fa0(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    public ed6 S() {
        ed6 ed6Var;
        jj2 jj2Var = (jj2) this.y;
        synchronized (((xe4) jj2Var.f)) {
            Iterator it = ((LinkedHashMap) jj2Var.g).entrySet().iterator();
            do {
                ed6Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                ed6 ed6Var2 = (ed6) entry.getValue();
                if (t73.d(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    ed6Var = ed6Var2;
                }
            } while (ed6Var == null);
        }
        return ed6Var;
    }

    public void T(long j) throws j41 {
        oy6 oy6Var = (oy6) this.y;
        try {
            String hexString = Long.toHexString(j);
            this.z = "ExoPlayerCacheFileMetadata" + hexString;
            if (ft7.a(oy6Var.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = oy6Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    ft7.b(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.z));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.z) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    public sc U(he5 he5Var, wi4 wi4Var) {
        he5Var.getClass();
        wi4Var.getClass();
        return ((ba5) this.z).A0(he5Var, wi4Var);
    }

    public void V(lr7 lr7Var) {
        fk6 fk6Var = (fk6) this.y;
        ((ActionMode.Callback) fk6Var.x).onDestroyActionMode(fk6Var.z(lr7Var));
        qf qfVar = (qf) this.z;
        if (qfVar.S != null) {
            qfVar.I.getDecorView().removeCallbacks(qfVar.T);
        }
        if (qfVar.R != null) {
            cy7 cy7Var = qfVar.U;
            if (cy7Var != null) {
                cy7Var.b();
            }
            cy7 cy7VarB = nw7.b(qfVar.R);
            cy7VarB.a(0.0f);
            qfVar.U = cy7VarB;
            cy7VarB.d(new ef(2, this));
        }
        qfVar.Q = null;
        ViewGroup viewGroup = qfVar.X;
        WeakHashMap weakHashMap = nw7.a;
        viewGroup.requestApplyInsets();
        qfVar.J();
    }

    public boolean W(lr7 lr7Var, Menu menu) {
        ViewGroup viewGroup = ((qf) this.z).X;
        WeakHashMap weakHashMap = nw7.a;
        viewGroup.requestApplyInsets();
        fk6 fk6Var = (fk6) this.y;
        ActionMode.Callback callback = (ActionMode.Callback) fk6Var.x;
        n37 n37VarZ = fk6Var.z(lr7Var);
        np6 np6Var = (np6) fk6Var.A;
        Menu cc4Var = (Menu) np6Var.get(menu);
        if (cc4Var == null) {
            cc4Var = new cc4((Context) fk6Var.y, (jb4) menu);
            np6Var.put(menu, cc4Var);
        }
        return callback.onPrepareActionMode(n37VarZ, cc4Var);
    }

    public void X(Exception exc, boolean z) {
        this.z = null;
        HashSet hashSet = (HashSet) this.y;
        e33 e33VarK = e33.k(hashSet);
        hashSet.clear();
        c33 c33VarListIterator = e33VarK.listIterator(0);
        while (c33VarListIterator.hasNext()) {
            h81 h81Var = (h81) c33VarListIterator.next();
            h81Var.getClass();
            h81Var.j(exc, z ? 1 : 3);
        }
    }

    public void Y(h81 h81Var) {
        ((HashSet) this.y).add(h81Var);
        if (((h81) this.z) != null) {
            return;
        }
        this.z = h81Var;
        dx1 dx1VarF = h81Var.b.f();
        h81Var.z = dx1VarF;
        e81 e81Var = h81Var.s;
        String str = sq7.a;
        dx1VarF.getClass();
        e81Var.getClass();
        e81Var.obtainMessage(1, new f81(au3.g.getAndIncrement(), true, SystemClock.elapsedRealtime(), dx1VarF)).sendToTarget();
    }

    public void Z(String str, ed6 ed6Var) {
        ed6Var.getClass();
        jj2 jj2Var = (jj2) this.y;
        synchronized (((xe4) jj2Var.f)) {
            if (((LinkedHashMap) jj2Var.g).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ((LinkedHashMap) jj2Var.g).put(str, ed6Var);
        }
    }

    @Override // defpackage.i03
    public void a(Exception exc) {
        CodedException unexpectedException;
        CodedException codedException;
        xc0 xc0Var = (xc0) this.y;
        String string = ((Uri) this.z).toString();
        string.getClass();
        if (exc instanceof CodedException) {
            codedException = (CodedException) exc;
        } else {
            if (exc instanceof ok0) {
                ok0 ok0Var = (ok0) exc;
                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
            } else {
                unexpectedException = new UnexpectedException(exc);
            }
            codedException = unexpectedException;
        }
        xc0Var.resumeWith(new z46(new r03("Could not load the image: ".concat(string), codedException)));
    }

    public void a0(Set set) throws j41 {
        ((String) this.z).getClass();
        try {
            SQLiteDatabase writableDatabase = ((oy6) this.y).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.z, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    public Object apply(Object obj) {
        return ((kk2) ((rr5) this.y).y).apply(obj);
    }

    public void b0() {
        if (!((jj2) this.y).c) {
            a66.m("Can not perform this action after onSaveInstanceState");
            return;
        }
        pe peVar = (pe) this.z;
        if (peVar == null) {
            peVar = new pe(this);
        }
        this.z = peVar;
        try {
            lq3.class.getDeclaredConstructor(null);
            pe peVar2 = (pe) this.z;
            if (peVar2 != null) {
                ((LinkedHashSet) peVar2.b).add(lq3.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + lq3.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public List c(jg5 jg5Var, s3 s3Var, int i) {
        List list;
        z60 z60Var = (z60) this.y;
        s3Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (s3Var instanceof ne5) {
            list = (List) ((ne5) s3Var).k(z60Var.b);
        } else if (s3Var instanceof af5) {
            list = (List) ((af5) s3Var).k(z60Var.d);
        } else {
            if (!(s3Var instanceof if5)) {
                c82.q(s3Var, "Unknown message: ");
                return null;
            }
            int iY = bv0.y(i);
            if (iY == 1) {
                list = (List) ((if5) s3Var).k(z60Var.e);
            } else if (iY == 2) {
                list = (List) ((if5) s3Var).k(z60Var.f);
            } else {
                if (iY != 3) {
                    a66.m("Unsupported callable kind with property proto");
                    return null;
                }
                list = (List) ((if5) s3Var).k(z60Var.g);
            }
        }
        if (list == null) {
            list = dr1.x;
        }
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(U((he5) it.next(), (wi4) jg5Var.b));
        }
        return arrayList;
    }

    public void c0(long j, String str, long j2) throws j41 {
        ((String) this.z).getClass();
        try {
            SQLiteDatabase writableDatabase = ((oy6) this.y).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow((String) this.z, null, contentValues);
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    public Object d(jg5 jg5Var, if5 if5Var, vn3 vn3Var) {
        if5Var.getClass();
        return null;
    }

    public void d0(w64 w64Var, Handler handler) {
        y64 y64Var = (y64) this.y;
        synchronized (y64Var.d) {
            y64Var.l = w64Var;
            y64Var.a.setCallback(w64Var.b, handler);
            synchronized (w64Var.a) {
                try {
                    w64Var.d = new WeakReference(y64Var);
                    j9 j9Var = w64Var.e;
                    if (j9Var != null) {
                        j9Var.removeCallbacksAndMessages(null);
                    }
                    w64Var.e = new j9(w64Var, handler.getLooper(), 5);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void e(Exception exc) {
        et6 et6Var = (et6) this.z;
        cf4 cf4Var = (cf4) this.y;
        cf4 cf4Var2 = et6Var.C;
        if (cf4Var2 == null || cf4Var2 != cf4Var) {
            return;
        }
        et6 et6Var2 = (et6) this.z;
        cf4 cf4Var3 = (cf4) this.y;
        s51 s51Var = et6Var2.y;
        d21 d21Var = et6Var2.D;
        i21 i21Var = cf4Var3.c;
        s51Var.a(d21Var, exc, i21Var, i21Var.f());
    }

    public void e0(f55 f55Var) {
        RemoteCallbackList remoteCallbackList;
        y64 y64Var = (y64) this.y;
        y64Var.g = f55Var;
        synchronized (y64Var.d) {
            int iBeginBroadcast = y64Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = y64Var.f;
                if (iBeginBroadcast < 0) {
                    break;
                }
                try {
                    ((iw2) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).g(f55Var);
                } catch (RemoteException | SecurityException e) {
                    q40.m("MediaSessionCompat", "Dead object in setPlaybackState.", e);
                }
                iBeginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = y64Var.a;
        if (f55Var.I == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(f55Var.x, f55Var.y, f55Var.A, f55Var.E);
            builder.setBufferedPosition(f55Var.z);
            builder.setActions(f55Var.B);
            builder.setErrorMessage(f55Var.D);
            for (e55 e55Var : f55Var.F) {
                e55Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(e55Var.x, e55Var.y, e55Var.z);
                builder2.setExtras(e55Var.A);
                PlaybackState.CustomAction customActionBuild = builder2.build();
                if (customActionBuild != null) {
                    builder.addCustomAction(customActionBuild);
                }
            }
            builder.setActiveQueueItemId(f55Var.G);
            builder.setExtras(f55Var.H);
            f55Var.I = builder.build();
        }
        mediaSession.setPlaybackState(f55Var.I);
    }

    public List f(jg5 jg5Var, if5 if5Var) {
        if5Var.getClass();
        ((z60) this.y).getClass();
        return new ArrayList(il0.j0(dr1.x, 10));
    }

    public void f0() {
        synchronized (this) {
            ((AtomicInteger) this.y).decrementAndGet();
            if (((AtomicInteger) this.y).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public ArrayList g(sf5 sf5Var, wi4 wi4Var) {
        sf5Var.getClass();
        wi4Var.getClass();
        Iterable iterable = (List) sf5Var.k(((z60) this.y).k);
        if (iterable == null) {
            iterable = dr1.x;
        }
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(U((he5) it.next(), wi4Var));
        }
        return arrayList;
    }

    public Object h(jg5 jg5Var, if5 if5Var, vn3 vn3Var) {
        if5Var.getClass();
        ee5 ee5Var = (ee5) x78.o(if5Var, ((z60) this.y).i);
        if (ee5Var == null) {
            return null;
        }
        return ((ba5) this.z).Z0(vn3Var, ee5Var, (wi4) jg5Var.b);
    }

    public ArrayList i(xf5 xf5Var, wi4 wi4Var) {
        xf5Var.getClass();
        wi4Var.getClass();
        Iterable iterable = (List) xf5Var.k(((z60) this.y).l);
        if (iterable == null) {
            iterable = dr1.x;
        }
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(U((he5) it.next(), wi4Var));
        }
        return arrayList;
    }

    public List j(jg5 jg5Var, ve5 ve5Var) {
        jg5Var.getClass();
        Iterable iterable = (List) ve5Var.k(((z60) this.y).h);
        if (iterable == null) {
            iterable = dr1.x;
        }
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(U((he5) it.next(), (wi4) jg5Var.b));
        }
        return arrayList;
    }

    public List k(jg5 jg5Var, if5 if5Var) {
        if5Var.getClass();
        ((z60) this.y).getClass();
        return new ArrayList(il0.j0(dr1.x, 10));
    }

    public Type l() {
        return (Type) this.y;
    }

    public boolean m(Object obj, File file, hy4 hy4Var) {
        return ((f10) this.z).m(new y10((x10) this.y, ((BitmapDrawable) ((p36) obj).get()).getBitmap()), file, hy4Var);
    }

    public Object n(wv4 wv4Var) {
        Executor executor = (Executor) this.z;
        return executor == null ? wv4Var : new p71(executor, wv4Var);
    }

    public List o(jg5 jg5Var, s3 s3Var, int i) {
        String str;
        z60 z60Var = (z60) this.y;
        s3Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (s3Var instanceof af5) {
            z60Var.getClass();
        } else {
            if (!(s3Var instanceof if5)) {
                c82.q(s3Var, "Unknown message: ");
                return null;
            }
            int iY = bv0.y(i);
            if (iY != 1 && iY != 2 && iY != 3) {
                if (i == 1) {
                    str = "FUNCTION";
                } else if (i == 2) {
                    str = "PROPERTY";
                } else if (i != 3) {
                    str = i != 4 ? "null" : "PROPERTY_SETTER";
                } else {
                    str = "PROPERTY_GETTER";
                }
                throw new IllegalStateException("Unsupported callable kind with property proto for receiver annotations: ".concat(str).toString());
            }
            z60Var.getClass();
        }
        return new ArrayList(il0.j0(dr1.x, 10));
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        switch (this.x) {
            case 25:
                try {
                    ((ib0) this.y).P((wv4) this.z, iOException);
                } catch (Throwable th) {
                    vl8.M(th);
                    th.printStackTrace();
                    return;
                }
                break;
            default:
                ((bw5) this.y).c(iOException, null);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0176 */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb */
    /* JADX WARN: Code duplicated, block: B:81:0x0171 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public void onResponse(ya0 ya0Var, m46 m46Var) {
        bw5 bw5Var;
        ?? r14;
        ?? r15;
        String strSubstring;
        switch (this.x) {
            case 25:
                ib0 ib0Var = (ib0) this.y;
                wv4 wv4Var = (wv4) this.z;
                try {
                    try {
                        ib0Var.D(wv4Var, wv4Var.c(m46Var));
                        return;
                    } catch (Throwable th) {
                        vl8.M(th);
                        th.printStackTrace();
                        return;
                    }
                } catch (Throwable th2) {
                    vl8.M(th2);
                    try {
                        ib0Var.P(wv4Var, th2);
                        return;
                    } catch (Throwable th3) {
                        vl8.M(th3);
                        th3.printStackTrace();
                        return;
                    }
                }
            default:
                ew1 ew1Var = m46Var.J;
                try {
                    ((bw5) this.y).a(m46Var, ew1Var);
                    tv5 tv5VarD = ew1Var.d();
                    fr2 fr2Var = m46Var.C;
                    int size = fr2Var.size();
                    int i = 0;
                    int i2 = 0;
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    ?? r16 = 0;
                    Integer numY = null;
                    Integer numY2 = null;
                    while (i2 < size) {
                        if (u17.b0(fr2Var.b(i2), "Sec-WebSocket-Extensions", true)) {
                            String strF = fr2Var.f(i2);
                            int i3 = i;
                            int i4 = 1;
                            r16 = r16;
                            while (i3 < strF.length()) {
                                int iG = rq7.g(strF, ',', i3, i, 4);
                                int iE = rq7.e(strF, ';', i3, iG);
                                int iM = rq7.m(i3, iE, strF);
                                String strSubstring2 = strF.substring(iM, rq7.n(iM, iE, strF));
                                int i5 = iE + 1;
                                if (strSubstring2.equalsIgnoreCase("permessage-deflate")) {
                                    if (z) {
                                        r15 = i4;
                                    }
                                    i3 = i5;
                                    r14 = r15;
                                    while (i3 < iG) {
                                        int iE2 = rq7.e(strF, ';', i3, iG);
                                        int iE3 = rq7.e(strF, '=', i3, iE2);
                                        int iM2 = rq7.m(i3, iE3, strF);
                                        String strSubstring3 = strF.substring(iM2, rq7.n(iM2, iE3, strF));
                                        if (iE3 < iE2) {
                                            int iM3 = rq7.m(iE3 + 1, iE2, strF);
                                            strSubstring = strF.substring(iM3, rq7.n(iM3, iE2, strF));
                                            iG = iG;
                                            size = size;
                                            if (strSubstring.length() >= 2 && u17.h0(strSubstring, "\"", false) && u17.a0(strSubstring, "\"", false)) {
                                                strSubstring = strSubstring.substring(i4, strSubstring.length() - 1);
                                            }
                                        } else {
                                            iG = iG;
                                            size = size;
                                            strSubstring = null;
                                        }
                                        i3 = iE2 + 1;
                                        ?? r17 = r14;
                                        if (strSubstring3.equalsIgnoreCase("client_max_window_bits")) {
                                            if (numY != null) {
                                                r17 = 1;
                                            }
                                            numY = strSubstring != null ? t17.Y(strSubstring) : null;
                                            if (numY == null) {
                                                r17 = 1;
                                            }
                                        } else if (strSubstring3.equalsIgnoreCase("client_no_context_takeover")) {
                                            if (z2) {
                                                r17 = 1;
                                            }
                                            if (strSubstring != null) {
                                                r17 = 1;
                                            }
                                            z2 = true;
                                        } else if (strSubstring3.equalsIgnoreCase("server_max_window_bits")) {
                                            if (numY2 != null) {
                                                r17 = 1;
                                            }
                                            numY2 = strSubstring != null ? t17.Y(strSubstring) : null;
                                            if (numY2 == null) {
                                                r17 = 1;
                                            }
                                        } else {
                                            r17 = r14;
                                            if (strSubstring3.equalsIgnoreCase("server_no_context_takeover")) {
                                                if (z3) {
                                                    r17 = 1;
                                                }
                                                if (strSubstring != null) {
                                                    r17 = 1;
                                                }
                                                z3 = true;
                                            } else {
                                                r17 = 1;
                                            }
                                        }
                                        i4 = 1;
                                        r14 = r17;
                                    }
                                    i = 0;
                                    z = true;
                                } else {
                                    i3 = i5;
                                    i = 0;
                                    r14 = 1;
                                }
                                i4 = 1;
                                r16 = r14;
                            }
                        }
                        i2++;
                        i = i;
                        fr2Var = fr2Var;
                        size = size;
                        r16 = r16;
                    }
                    ((bw5) this.y).d = new r18(z, numY, z2, numY2, z3, r16);
                    if (r16 != 0 || numY != null) {
                        bw5Var = (bw5) this.y;
                        synchronized (bw5Var) {
                            bw5Var.o.clear();
                            bw5Var.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                        }
                    } else if (numY2 != null) {
                        l63 l63Var = new l63(8, 15, 1);
                        int iIntValue = numY2.intValue();
                        if (8 > iIntValue || iIntValue > ((j63) l63Var).y) {
                            bw5Var = (bw5) this.y;
                            synchronized (bw5Var) {
                                bw5Var.o.clear();
                                bw5Var.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                            }
                        }
                    }
                    try {
                        ((bw5) this.y).d(rq7.g + " WebSocket " + ((jv2) ((sa6) this.z).y).g(), tv5VarD);
                        bw5 bw5Var2 = (bw5) this.y;
                        bw5Var2.a.D(bw5Var2, m46Var);
                        ((bw5) this.y).e();
                        return;
                    } catch (Exception e) {
                        ((bw5) this.y).c(e, null);
                        return;
                    }
                } catch (IOException e2) {
                    ((bw5) this.y).c(e2, m46Var);
                    rq7.c(m46Var);
                    if (ew1Var != null) {
                        ew1Var.a(-1L, true, true, null);
                        return;
                    }
                    return;
                }
        }
    }

    @Override // defpackage.x36
    public int p(hy4 hy4Var) {
        return 2;
    }

    public kh0 q(uh0 uh0Var) {
        uh0Var.getClass();
        pm4 pm4Var = (pm4) this.y;
        rf1 rf1Var = (rf1) this.z;
        ((pr2) rf1Var.c().c).getClass();
        dz5 dz5VarK = x78.k(pm4Var, uh0Var, td4.g);
        if (dz5VarK == null) {
            return null;
        }
        by5.a(dz5VarK.a).equals(uh0Var);
        return rf1Var.g(dz5VarK);
    }

    public Object r(Uri uri, a31 a31Var) {
        v82 v82Var = (v82) ((c15) this.y).r(uri, a31Var);
        List list = (List) this.z;
        return (list == null || list.isEmpty()) ? v82Var : (v82) v82Var.a(list);
    }

    public void s(Object obj) {
        et6 et6Var = (et6) this.z;
        cf4 cf4Var = (cf4) this.y;
        cf4 cf4Var2 = et6Var.C;
        if (cf4Var2 == null || cf4Var2 != cf4Var) {
            return;
        }
        et6 et6Var2 = (et6) this.z;
        cf4 cf4Var3 = (cf4) this.y;
        qi1 qi1Var = et6Var2.x.p;
        if (obj == null || !qi1Var.a(cf4Var3.c.f())) {
            s51 s51Var = et6Var2.y;
            rk3 rk3Var = cf4Var3.a;
            i21 i21Var = cf4Var3.c;
            s51Var.c(rk3Var, obj, i21Var, i21Var.f(), et6Var2.D);
            return;
        }
        et6Var2.B = obj;
        s51 s51Var2 = et6Var2.y;
        s51Var2.e0 = 2;
        ls1 ls1Var = s51Var2.M;
        (ls1Var.J ? ls1Var.F : ls1Var.E).execute(s51Var2);
    }

    @Override // defpackage.i03
    public void t(Bitmap bitmap) {
        ((xc0) this.y).resumeWith(bitmap);
    }

    public String toString() {
        switch (this.x) {
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                return (String) this.y;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((gr3) this.y).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 26:
                String string = "[ ";
                if (((ts6) this.y) != null) {
                    for (int i = 0; i < 9; i++) {
                        StringBuilder sbM = bv0.m(string);
                        sbM.append(((ts6) this.y).E[i]);
                        sbM.append(" ");
                        string = sbM.toString();
                    }
                }
                StringBuilder sbO = pa3.o(string, "] ");
                sbO.append((ts6) this.y);
                return sbO.toString();
            default:
                return super.toString();
        }
    }

    public ArrayList u(hg5 hg5Var) {
        hg5Var.getClass();
        Iterable iterable = (List) hg5Var.e.k(((z60) this.y).c);
        if (iterable == null) {
            iterable = dr1.x;
        }
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(U((he5) it.next(), (wi4) ((jg5) hg5Var).b));
        }
        return arrayList;
    }

    public List v(jg5 jg5Var, s3 s3Var, int i, int i2, ag5 ag5Var) {
        s3Var.getClass();
        if (i == 0) {
            throw null;
        }
        Iterable iterable = (List) ag5Var.k(((z60) this.y).j);
        if (iterable == null) {
            iterable = dr1.x;
        }
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(U((he5) it.next(), (wi4) jg5Var.b));
        }
        return arrayList;
    }

    public boolean w() {
        synchronized (this) {
            if (((AtomicBoolean) this.z).get()) {
                return false;
            }
            ((AtomicInteger) this.y).incrementAndGet();
            return true;
        }
    }

    public Bundle x(String str) {
        jj2 jj2Var = (jj2) this.y;
        if (!jj2Var.b) {
            a66.m("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = (Bundle) jj2Var.h;
        if (bundle == null) {
            return null;
        }
        Bundle bundleC = bundle.containsKey(str) ? t78.C(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            jj2Var.h = null;
        }
        return bundleC;
    }

    public boolean y(int i) {
        return ((ua2) this.y).a.get(i);
    }

    public /* synthetic */ d74(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    public /* synthetic */ d74(Object obj, Object obj2, int i, boolean z) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public d74(nf4 nf4Var, r57 r57Var, z60 z60Var) {
        this.x = 3;
        nf4Var.getClass();
        z60Var.getClass();
        this.y = z60Var;
        this.z = new ba5(nf4Var, r57Var);
    }

    public d74(kg2 kg2Var) {
        this.x = 15;
        this.y = kg2Var;
        this.z = new CopyOnWriteArrayList();
    }

    public d74(sw4 sw4Var) {
        this.x = 8;
        this.y = new AtomicInteger(0);
        this.z = new AtomicBoolean(false);
    }

    public d74(jb5 jb5Var) {
        this.x = 26;
        this.z = jb5Var;
    }

    public d74(gr3 gr3Var, yx7 yx7Var) {
        this.x = 20;
        this.y = gr3Var;
        yx7Var.getClass();
        bx0 bx0Var = bx0.b;
        bx0Var.getClass();
        fk6 fk6Var = new fk6(yx7Var, uu3.d, bx0Var);
        nh3 nh3VarB = iz5.a.b(uu3.class);
        String strE = nh3VarB.e();
        if (strE != null) {
            this.z = (uu3) fk6Var.E(nh3VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strE));
        } else {
            p70.s("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public d74(Context context, int i) {
        this.x = i;
        switch (i) {
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                this.z = null;
                this.y = context;
                break;
            default:
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(oc8.B(R.attr.materialCalendarStyle, context, c34.class.getCanonicalName()).data, vh5.t);
                vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
                vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
                vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
                vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
                ColorStateList colorStateListJ = vj8.j(context, typedArrayObtainStyledAttributes, 7);
                this.y = vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
                vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
                this.z = vo4.j(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
                new Paint().setColor(colorStateListJ.getDefaultColor());
                typedArrayObtainStyledAttributes.recycle();
                break;
        }
    }

    public d74(ua2 ua2Var, SparseArray sparseArray) {
        this.x = 2;
        this.y = ua2Var;
        SparseBooleanArray sparseBooleanArray = ua2Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int iB = ua2Var.b(i);
            y9 y9Var = (y9) sparseArray.get(iB);
            y9Var.getClass();
            sparseArray2.append(iB, y9Var);
        }
        this.z = sparseArray2;
    }

    public d74(ArrayList arrayList, ArrayList arrayList2) {
        this.x = 16;
        int size = arrayList.size();
        this.y = new int[size];
        this.z = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.y)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.z)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public d74(int i, int i2) {
        this.x = 16;
        this.y = new int[]{i, i2};
        this.z = new float[]{0.0f, 1.0f};
    }

    public d74(int i, int i2, int i3) {
        this.x = 16;
        this.y = new int[]{i, i2, i3};
        this.z = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ d74(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public d74(g06 g06Var, int[] iArr) {
        this.x = 24;
        this.y = e33.k(g06Var);
        this.z = iArr;
    }

    public d74(String str) {
        this.x = 19;
        str.getClass();
        this.y = str;
        this.z = new ArrayList(0);
        nd4.a.getClass();
        List listA = md4.a();
        new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((nd4) it.next()).getClass();
        }
    }

    public d74(int i) {
        this.x = i;
        switch (i) {
            case 13:
                this.y = new HashMap();
                this.z = lk0.b;
                break;
            default:
                this.y = new HashSet();
                break;
        }
    }
}
