package defpackage;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.PromiseImpl;
import expo.modules.notifications.service.NotificationsService;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.b;
import io.sentry.android.core.c;
import io.sentry.android.core.d;
import io.sentry.android.core.e;
import io.sentry.android.core.internal.gestures.h;
import io.sentry.b7;
import io.sentry.c7;
import io.sentry.d4;
import io.sentry.d7;
import io.sentry.e1;
import io.sentry.e4;
import io.sentry.e7;
import io.sentry.g7;
import io.sentry.h5;
import io.sentry.hints.a;
import io.sentry.l0;
import io.sentry.o;
import io.sentry.protocol.n;
import io.sentry.protocol.r;
import io.sentry.protocol.w;
import io.sentry.q1;
import io.sentry.r5;
import io.sentry.v4;
import io.sentry.w4;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fm implements JNIAsyncFunctionBody, y47, zb1, c37, w74, dm, bs0, fq5, z76, JNIFunctionBody, sm7, d4, g7, e4 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ fm(x74 x74Var, jk6 jk6Var, Bundle bundle, ResultReceiver resultReceiver) {
        this.x = 5;
        this.y = x74Var;
        this.z = bundle;
        this.A = resultReceiver;
    }

    public or8 G(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.z;
        String str = (String) this.y;
        i62 i62Var = (i62) this.A;
        String str2 = (String) obj;
        g36 g36VarE = FirebaseMessaging.e(firebaseMessaging.b);
        String strF = firebaseMessaging.f();
        String strA = firebaseMessaging.i.a();
        synchronized (g36VarE) {
            String strA2 = i62.a(System.currentTimeMillis(), str2, strA);
            if (strA2 != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) g36VarE.x).edit();
                editorEdit.putString(g36.c(strF, str), strA2);
                editorEdit.commit();
            }
        }
        if (i62Var == null || !str2.equals((String) i62Var.b)) {
            l92 l92Var = firebaseMessaging.a;
            l92Var.a();
            if ("[DEFAULT]".equals(l92Var.b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    l92Var.a();
                    sb.append(l92Var.b);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str2);
                new ba5(firebaseMessaging.b, 1).W0(intent);
            }
        }
        return q23.r(str2);
    }

    @Override // defpackage.sm7
    public Object a() {
        return ((Method) this.y).invoke(this.z, (Class) this.A);
    }

    public void accept(Object obj) {
        qi2 qi2Var = (qi2) this.y;
        ((g94) obj).j(qi2Var.y, (z84) this.z, (b64) this.A);
    }

    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object m74apply(Object obj) throws Throwable {
        long jInsert;
        Throwable th;
        Cursor cursor;
        b86 b86Var;
        zw3 zw3Var;
        int i = this.x;
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        zw3 zw3Var2 = zw3.A;
        int i6 = 1;
        int i7 = 2;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        int i8 = 0;
        switch (i) {
            case 10:
                b86 b86Var2 = (b86) obj4;
                xt xtVar = (xt) obj3;
                qr1 qr1Var = xtVar.c;
                String str = xtVar.a;
                pu puVar = (pu) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = b86Var2.e().compileStatement("PRAGMA page_size").simpleQueryForLong() * b86Var2.e().compileStatement("PRAGMA page_count").simpleQueryForLong();
                yt ytVar = b86Var2.A;
                if (jSimpleQueryForLong >= ytVar.a) {
                    b86Var2.w(1L, zw3Var2, str);
                    return -1L;
                }
                Long lI = b86.i(sQLiteDatabase, puVar);
                if (lI != null) {
                    jInsert = lI.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", puVar.a);
                    contentValues.put("priority", Integer.valueOf(kb5.a(puVar.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = puVar.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i9 = ytVar.e;
                byte[] bArr2 = qr1Var.b;
                boolean z = bArr2.length <= i9;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(xtVar.d));
                contentValues2.put("uptime_ms", Long.valueOf(xtVar.e));
                contentValues2.put("payload_encoding", qr1Var.a.a);
                contentValues2.put("code", xtVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i9));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i10 - 1) * i9, Math.min(i10 * i9, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(xtVar.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 11:
                b86 b86Var3 = (b86) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                pu puVar2 = (pu) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i11 = cursor2.getInt(7) != 0 ? i6 : 0;
                    sa6 sa6Var = new sa6(i7);
                    sa6Var.D = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        of7.p("Null transportName");
                        return null;
                    }
                    sa6Var.y = string;
                    sa6Var.B = Long.valueOf(cursor2.getLong(i7));
                    sa6Var.C = Long.valueOf(cursor2.getLong(3));
                    if (i11 != 0) {
                        String string2 = cursor2.getString(4);
                        sa6Var.A = new qr1(string2 == null ? b86.C : new yr1(string2), cursor2.getBlob(5));
                        b86Var = b86Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        yr1 yr1Var = string3 == null ? b86.C : new yr1(string3);
                        Cursor cursorQuery = b86Var3.e().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int i12 = 0;
                            int length2 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                b86 b86Var4 = b86Var3;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                    length2 += bArr4.length;
                                    i12++;
                                    cursorQuery = cursor;
                                    b86Var3 = b86Var4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            b86Var = b86Var3;
                            cursorQuery.close();
                            sa6Var.A = new qr1(yr1Var, bArr3);
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        sa6Var.z = Integer.valueOf(cursor2.getInt(6));
                    }
                    arrayList.add(new hu(j, puVar2, sa6Var.x()));
                    b86Var3 = b86Var;
                    i6 = 1;
                    i7 = 2;
                }
                return null;
            default:
                b86 b86Var5 = (b86) obj4;
                HashMap map = (HashMap) obj3;
                fk6 fk6Var = (fk6) obj2;
                ArrayList arrayList3 = (ArrayList) fk6Var.z;
                Cursor cursor3 = (Cursor) obj;
                b86Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i8);
                    int i13 = cursor3.getInt(1);
                    zw3 zw3Var3 = zw3.y;
                    if (i13 == 0) {
                        zw3Var = zw3Var3;
                    } else if (i13 == 1) {
                        zw3Var3 = zw3.z;
                        zw3Var = zw3Var3;
                    } else if (i13 == 2) {
                        zw3Var = zw3Var2;
                    } else {
                        if (i13 == i5) {
                            zw3Var3 = zw3.B;
                        } else if (i13 == i4) {
                            zw3Var3 = zw3.C;
                        } else if (i13 == i3) {
                            zw3Var3 = zw3.D;
                        } else if (i13 == i2) {
                            zw3Var3 = zw3.E;
                        } else {
                            f66.k("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i13));
                        }
                        zw3Var = zw3Var3;
                    }
                    long j2 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new ax3(j2, zw3Var));
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                    i8 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i14 = gx3.c;
                    new ArrayList();
                    arrayList3.add(new gx3((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jI = b86Var5.y.i();
                SQLiteDatabase sQLiteDatabaseE = b86Var5.e();
                sQLiteDatabaseE.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseE.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        fb7 fb7Var = new fb7(cursorRawQuery.getLong(0), jI);
                        cursorRawQuery.close();
                        sQLiteDatabaseE.setTransactionSuccessful();
                        sQLiteDatabaseE.endTransaction();
                        fk6Var.y = fb7Var;
                        fk6Var.A = new oo2(new n07(b86Var5.e().compileStatement("PRAGMA page_size").simpleQueryForLong() * b86Var5.e().compileStatement("PRAGMA page_count").simpleQueryForLong(), yt.f.a));
                        fk6Var.x = (String) b86Var5.B.get();
                        return new xi0((fb7) fk6Var.y, Collections.unmodifiableList(arrayList3), (oo2) fk6Var.A, (String) fk6Var.x);
                    } catch (Throwable th4) {
                        cursorRawQuery.close();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    sQLiteDatabaseE.endTransaction();
                    throw th5;
                }
        }
    }

    public void b(d7 d7Var) {
        ConcurrentHashMap concurrentHashMap;
        w4 w4Var = (w4) this.y;
        h5 h5Var = (h5) this.z;
        l0 l0Var = (l0) this.A;
        if (d7Var == null) {
            w4Var.b.getLogger().t(r5.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        String strE = null;
        c7 c7Var = h5Var.f() != null ? c7.Crashed : null;
        boolean z = c7.Crashed == c7Var || h5Var.g();
        r rVar = ((v4) h5Var).A;
        String str = (rVar == null || (concurrentHashMap = rVar.C) == null || !concurrentHashMap.containsKey("user-agent")) ? null : (String) ((v4) h5Var).A.C.get("user-agent");
        Object objB = l0Var.b("sentry:typeCheckHint");
        if (objB instanceof a) {
            strE = ((a) objB).e();
            c7Var = c7.Abnormal;
        }
        if (!d7Var.d(c7Var, str, z, strE) || d7Var.D == c7.Ok) {
            return;
        }
        d7Var.b();
    }

    @Override // defpackage.w74
    public void c(r64 r64Var) {
        x74 x74Var = (x74) this.y;
        Bundle bundle = (Bundle) this.z;
        ResultReceiver resultReceiver = (ResultReceiver) this.A;
        l74 l74Var = x74Var.g;
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        u23 u23VarN = l74Var.n(r64Var);
        if (resultReceiver != null) {
            u23VarN.h(new j03(u23VarN, 13, resultReceiver), zh1.x);
        }
    }

    public void d(e7 e7Var) {
        c cVarB;
        b7 b7Var = (b7) this.y;
        g7 g7Var = (g7) this.z;
        AtomicReference atomicReference = (AtomicReference) this.A;
        if (g7Var != null) {
            g7Var.d(e7Var);
        }
        e eVar = b7Var.r.i;
        if (eVar != null) {
            ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) eVar.x;
            WeakReference weakReference = (WeakReference) eVar.y;
            String str = (String) eVar.z;
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                d dVar = activityLifecycleIntegration.O;
                w wVarP = b7Var.p();
                io.sentry.util.a aVar = dVar.f;
                aVar.e();
                try {
                    if (dVar.c()) {
                        c cVar = null;
                        dVar.d(new b(dVar, activity, 1), null);
                        c cVar2 = (c) dVar.d.remove(activity);
                        if (cVar2 != null && (cVarB = dVar.b()) != null) {
                            cVar = new c(cVarB.a - cVar2.a, cVarB.b - cVar2.b, cVarB.c - cVar2.c);
                        }
                        if (cVar != null) {
                            int i = cVar.c;
                            int i2 = cVar.b;
                            int i3 = cVar.a;
                            if (i3 != 0 || i2 != 0 || i != 0) {
                                n nVar = new n(Integer.valueOf(i3), "none");
                                n nVar2 = new n(Integer.valueOf(i2), "none");
                                n nVar3 = new n(Integer.valueOf(i), "none");
                                HashMap map = new HashMap();
                                map.put("frames_total", nVar);
                                map.put("frames_slow", nVar2);
                                map.put("frames_frozen", nVar3);
                                dVar.c.put(wVarP, map);
                            }
                        }
                    }
                    aVar.close();
                } catch (Throwable th) {
                    try {
                        aVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.A;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", new Object[]{str});
                }
            }
        }
        o oVar = b7Var.q;
        if (oVar != null) {
            atomicReference.set(oVar.f(b7Var));
        }
    }

    public void g(q1 q1Var) {
        h hVar = (h) this.y;
        e1 e1Var = (e1) this.z;
        q1 q1Var2 = (q1) this.A;
        if (q1Var == null) {
            e1Var.R(q1Var2);
        } else {
            hVar.z.getLogger().t(r5.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", new Object[]{q1Var2.getName()});
        }
    }

    @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
    public void invoke(Object[] objArr, PromiseImpl promiseImpl) {
        nt0 nt0Var;
        int i = this.x;
        rh5 rh5Var = rh5.y;
        rh5 rh5Var2 = rh5.x;
        Object obj = this.A;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                im imVar = (im) obj2;
                mh mhVar = (mh) obj;
                objArr.getClass();
                promiseImpl.getClass();
                gm gmVar = new gm(promiseImpl, imVar, (String) obj3, objArr, mhVar);
                rh5 rh5Var3 = imVar.g;
                if (rh5Var3 == rh5Var) {
                    qj8.q(mhVar.g, null, null, new hm(gmVar, null, 0), 3);
                } else if (rh5Var3 != rh5Var2) {
                    c82.b();
                } else {
                    qj8.q(mhVar.h, null, null, new hm(gmVar, null, 1), 3);
                }
                break;
            default:
                String str = (String) obj3;
                f47 f47Var = (f47) obj2;
                mh mhVar2 = (mh) obj;
                objArr.getClass();
                promiseImpl.getClass();
                rh5 rh5Var4 = f47Var.g;
                if (rh5Var4 == rh5Var2) {
                    nt0Var = mhVar2.h;
                } else if (rh5Var4 != rh5Var) {
                    c82.b();
                } else {
                    nt0Var = mhVar2.g;
                }
                qj8.q(nt0Var, null, null, new e47(promiseImpl, f47Var, str, objArr, mhVar2, null), 3);
                break;
        }
    }

    @Override // defpackage.zb1
    public g06 j(int i, md7 md7Var, int[] iArr) {
        wb1 wb1Var = (wb1) this.z;
        String str = (String) this.y;
        String str2 = (String) this.A;
        b33 b33VarJ = e33.j();
        for (int i2 = 0; i2 < md7Var.a; i2++) {
            b33VarJ.c(new yb1(i, md7Var, i2, wb1Var, iArr[i2], str, str2));
        }
        return b33VarJ.g();
    }

    public Object k() {
        sa1 sa1Var = (sa1) this.y;
        pu puVar = (pu) this.z;
        xt xtVar = (xt) this.A;
        b86 b86Var = sa1Var.d;
        b86Var.getClass();
        hb5 hb5Var = puVar.c;
        String str = xtVar.a;
        String str2 = puVar.a;
        String strR = f66.r("SQLiteEventStore");
        if (Log.isLoggable(strR, 3)) {
            Log.d(strR, "Storing event with priority=" + hb5Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) b86Var.p(new fm(b86Var, xtVar, puVar, 10))).getClass();
        sa1Var.a.E(puVar, 1, false);
        return null;
    }

    public /* synthetic */ fm(int i, Object obj, Object obj2, String str) {
        this.x = i;
        this.z = obj;
        this.y = str;
        this.A = obj2;
    }

    public /* synthetic */ fm(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    public /* synthetic */ fm(WeakReference weakReference, String str, tw twVar, mh mhVar, int i) {
        this.x = i;
        this.y = str;
        this.z = twVar;
        this.A = mhVar;
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) throws nk2 {
        CodedException unexpectedException;
        u47 u47Var = (u47) this.z;
        String str = (String) this.y;
        mh mhVar = (mh) this.A;
        objArr.getClass();
        try {
            return u47Var.g.a.S(u47Var.g(objArr, mhVar));
        } catch (Throwable th) {
            if (!(th instanceof CodedException)) {
                if (th instanceof ok0) {
                    ok0 ok0Var = (ok0) th;
                    unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
            } else {
                unexpectedException = (CodedException) th;
            }
            throw new nk2(u47Var.a, str, unexpectedException);
        }
    }

    public et3 apply(Object obj) {
        int i = this.x;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (i) {
            case 6:
                l74 l74Var = (l74) obj4;
                Handler handler = l74Var.l;
                j03 j03Var = new j03(l74Var, (r64) obj3, new cs(l74Var, (g84) obj2, (s64) obj, 15));
                vk6 vk6Var = new vk6(0);
                String str = sq7.a;
                nl6 nl6Var = new nl6();
                sq7.S(handler, new cs(nl6Var, j03Var, vk6Var, 22));
                return nl6Var;
            default:
                l74 l74Var2 = (l74) obj4;
                r64 r64Var = (r64) obj3;
                Handler handler2 = l74Var2.l;
                j03 j03Var2 = new j03(l74Var2, r64Var, new np0(l74Var2, (u84) obj2, r64Var, (List) obj, 6));
                vk6 vk6Var2 = new vk6(0);
                String str2 = sq7.a;
                nl6 nl6Var2 = new nl6();
                sq7.S(handler2, new cs(nl6Var2, j03Var2, vk6Var2, 22));
                return nl6Var2;
        }
    }
}
