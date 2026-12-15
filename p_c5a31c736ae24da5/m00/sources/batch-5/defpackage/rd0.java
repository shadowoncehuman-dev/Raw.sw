package defpackage;

import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.reactnativecommunity.webview.RNCWebViewMessagingModule;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rd0 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public rd0(fl8 fl8Var, AtomicReference atomicReference, String str, String str2) {
        this.x = 7;
        this.y = atomicReference;
        this.z = str;
        this.A = str2;
        Objects.requireNonNull(fl8Var);
        this.B = fl8Var;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03c0 */
    /* JADX WARN: Code duplicated, block: B:109:0x03d5 */
    /* JADX WARN: Code duplicated, block: B:114:0x0425 */
    /* JADX WARN: Code duplicated, block: B:117:0x0476 */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        go8 go8Var;
        ji8 ji8Var;
        int i;
        byte[] bArrM = null;
        switch (this.x) {
            case 0:
                td0 td0Var = (td0) ((rr5) this.B).y;
                mb4 mb4Var = (mb4) this.z;
                sd0 sd0Var = (sd0) this.y;
                if (sd0Var != null) {
                    td0Var.X = true;
                    sd0Var.b.c(false);
                    td0Var.X = false;
                }
                if (mb4Var.isEnabled() && mb4Var.hasSubMenu()) {
                    ((jb4) this.A).q(mb4Var, null, 4);
                    return;
                }
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                oi5 oi5Var = (oi5) this.y;
                oi5 oi5Var2 = (oi5) this.B;
                RNCWebViewMessagingModule rNCWebViewMessagingModule = oi5Var2.D;
                qi5 qi5Var = oi5Var2.E;
                if (qi5Var == null) {
                    return;
                }
                WritableMap writableMapA = qi5Var.a(oi5Var, (String) this.z);
                writableMapA.putString("data", (String) this.A);
                if (rNCWebViewMessagingModule == null) {
                    oi5Var2.a(oi5Var, new km5(zi5.a(oi5Var), writableMapA, 8, false));
                    return;
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("nativeEvent", writableMapA);
                writableNativeMap.putString("messagingModuleName", oi5Var2.C);
                rNCWebViewMessagingModule.onMessage(writableNativeMap);
                return;
            case 2:
                String str = (String) this.y;
                String str2 = (String) this.z;
                String str3 = (String) this.A;
                Promise promise = (Promise) this.B;
                try {
                    String strB = fr5.b(str);
                    File file = new File(strB);
                    boolean zCreateNewFile = file.createNewFile();
                    if (str3.equals("uri")) {
                        File file2 = new File(str2.replace("ReactNativeBlobUtil-file://", ""));
                        if (!file2.exists()) {
                            promise.reject("ENOENT", "Source file : " + str2 + " does not exist");
                            return;
                        }
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[10240];
                        for (int i2 = fileInputStream.read(bArr); i2 > 0; i2 = fileInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        fileInputStream.close();
                        fileOutputStream.close();
                    } else {
                        if (!zCreateNewFile) {
                            promise.reject("EEXIST", "File `" + strB + "` already exists");
                            return;
                        }
                        new FileOutputStream(file).write(fr5.c(str2, str3));
                    }
                    promise.resolve(strB);
                    return;
                } catch (Exception e) {
                    promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
                    return;
                }
            case 3:
                i38.i((View) this.y, (m38) this.z, (e38) this.A);
                ((ValueAnimator) this.B).start();
                return;
            case 4:
                jj8 jj8Var = (jj8) this.y;
                String str4 = (String) this.z;
                jo8 jo8Var = (jo8) this.A;
                hg8 hg8Var = (hg8) this.B;
                fp8 fp8Var = jj8Var.g;
                fp8Var.x();
                fp8Var.z().f1();
                fp8Var.k0();
                ec8 ec8Var = fp8Var.z;
                fp8.R(ec8Var);
                List<ip8> listL1 = ec8Var.l1(str4, jo8Var, ((Integer) xf8.B.a(null)).intValue());
                ArrayList arrayList = new ArrayList();
                for (ip8 ip8Var : listL1) {
                    String str5 = ip8Var.c;
                    long j = ip8Var.h;
                    long j2 = ip8Var.a;
                    if (fp8Var.n(str4, str5)) {
                        int i3 = ip8Var.i;
                        if (i3 > 0) {
                            if (i3 <= ((Integer) xf8.z.a(bArrM)).intValue()) {
                                long jMin = Math.min(((Long) xf8.x.a(bArrM)).longValue() * (1 << (i3 - 1)), ((Long) xf8.y.a(bArrM)).longValue());
                                fp8Var.h0().getClass();
                                if (System.currentTimeMillis() >= jMin + j) {
                                    bundle = new Bundle();
                                    for (Map.Entry entry : ip8Var.d.entrySet()) {
                                        bundle.putString((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    long j3 = ip8Var.a;
                                    mi8 mi8Var = ip8Var.b;
                                    go8Var = new go8(j3, mi8Var.a(), ip8Var.c, bundle, ip8Var.e.x, ip8Var.g, "");
                                    try {
                                        ji8Var = (ji8) dh8.T1(mi8.v(), go8Var.y);
                                        for (i = 0; i < ((mi8) ((xl8) ji8Var).y).p(); i++) {
                                            oi8 oi8Var = (oi8) ((mi8) ((xl8) ji8Var).y).q(i).h();
                                            fp8Var.h0().getClass();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            oi8Var.b();
                                            ((qi8) ((xl8) oi8Var).y).e0(jCurrentTimeMillis);
                                            ji8Var.b();
                                            ((mi8) ((xl8) ji8Var).y).x(i, (qi8) oi8Var.d());
                                        }
                                        go8Var.y = ((mi8) ji8Var.d()).a();
                                        if (Log.isLoggable(fp8Var.q().q1(), 2)) {
                                            dh8 dh8Var = fp8Var.D;
                                            fp8.R(dh8Var);
                                            go8Var.D = dh8Var.J1((mi8) ji8Var.d());
                                        }
                                        arrayList.add(go8Var);
                                    } catch (lm8 unused) {
                                        fp8Var.q().G.c(str4, "Failed to parse queued batch. appId");
                                    }
                                }
                            }
                            fp8Var.q().L.e(str4, Long.valueOf(j2), Long.valueOf(j), "[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis");
                        } else {
                            bundle = new Bundle();
                            while (r3.hasNext()) {
                                bundle.putString((String) entry.getKey(), (String) entry.getValue());
                            }
                            long j4 = ip8Var.a;
                            mi8 mi8Var2 = ip8Var.b;
                            go8Var = new go8(j4, mi8Var2.a(), ip8Var.c, bundle, ip8Var.e.x, ip8Var.g, "");
                            try {
                                ji8Var = (ji8) dh8.T1(mi8.v(), go8Var.y);
                                while (i < ((mi8) ((xl8) ji8Var).y).p()) {
                                    oi8 oi8Var2 = (oi8) ((mi8) ((xl8) ji8Var).y).q(i).h();
                                    fp8Var.h0().getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    oi8Var2.b();
                                    ((qi8) ((xl8) oi8Var2).y).e0(jCurrentTimeMillis2);
                                    ji8Var.b();
                                    ((mi8) ((xl8) ji8Var).y).x(i, (qi8) oi8Var2.d());
                                }
                                go8Var.y = ((mi8) ji8Var.d()).a();
                                if (Log.isLoggable(fp8Var.q().q1(), 2)) {
                                    dh8 dh8Var2 = fp8Var.D;
                                    fp8.R(dh8Var2);
                                    go8Var.D = dh8Var2.J1((mi8) ji8Var.d());
                                }
                                arrayList.add(go8Var);
                            } catch (lm8 unused2) {
                                fp8Var.q().G.c(str4, "Failed to parse queued batch. appId");
                            }
                        }
                        bArrM = null;
                    } else {
                        fp8Var.q().L.e(str4, Long.valueOf(j2), ip8Var.c, "[sgtm] batch skipped due to destination in backoff. appId, rowId, url");
                    }
                }
                try {
                    hg8Var.C(new mo8(arrayList));
                    fp8Var.q().L.d(str4, Integer.valueOf(arrayList.size()), "[sgtm] Sending queued upload batches to client. appId, count");
                    return;
                } catch (RemoteException e2) {
                    fp8Var.q().D.d(str4, e2, "[sgtm] Failed to return upload batches for app");
                    return;
                }
            case 5:
                bn8 bn8VarJ = ((AppMeasurementDynamiteService) this.B).g.j();
                ud8 ud8Var = (ud8) this.y;
                uc8 uc8Var = (uc8) this.z;
                String str6 = (String) this.A;
                bn8VarJ.f1();
                bn8VarJ.h1();
                ni8 ni8Var = (ni8) ((ko8) bn8VarJ).y;
                qp8 qp8Var = ni8Var.F;
                ni8.e(qp8Var);
                if (wo2.b.b(((ni8) ((ko8) qp8Var).y).x, 12451000) == 0) {
                    bn8VarJ.u1(new rd0(bn8VarJ, uc8Var, str6, ud8Var, 9));
                    return;
                }
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.G.b("Not bundling data. Service unavailable or out of date");
                qp8 qp8Var2 = ni8Var.F;
                ni8.e(qp8Var2);
                qp8Var2.R1(ud8Var, new byte[0]);
                return;
            case 6:
                jj8 jj8Var2 = (jj8) this.y;
                Bundle bundle2 = (Bundle) this.z;
                String str7 = (String) this.A;
                uq8 uq8Var = (uq8) this.B;
                fp8 fp8Var2 = jj8Var2.g;
                boolean zQ1 = fp8Var2.b0().q1(null, xf8.V0);
                if (bundle2.isEmpty() && zQ1) {
                    ec8 ec8Var2 = fp8Var2.z;
                    fp8.R(ec8Var2);
                    ec8Var2.f1();
                    ec8Var2.h1();
                    try {
                        ec8Var2.V1().execSQL("delete from default_event_params where app_id=?", new String[]{str7});
                        return;
                    } catch (SQLiteException e3) {
                        yg8 yg8Var2 = ((ni8) ((ko8) ec8Var2).y).C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.c(e3, "Error clearing default event params");
                        return;
                    }
                }
                ec8 ec8Var3 = fp8Var2.z;
                fp8.R(ec8Var3);
                ni8 ni8Var2 = (ni8) ((ko8) ec8Var3).y;
                ec8Var3.f1();
                ec8Var3.h1();
                x71 x71Var = new x71((ni8) ((ko8) ec8Var3).y, "", str7, "dep", 0L, 0L, bundle2);
                dh8 dh8Var3 = ((eo8) ec8Var3).z.D;
                fp8.R(dh8Var3);
                byte[] bArrA = dh8Var3.I1(x71Var).a();
                yg8 yg8Var3 = ni8Var2.C;
                ni8.g(yg8Var3);
                yg8Var3.L.d(str7, Integer.valueOf(bArrA.length), "Saving default event parameters, appId, data size");
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str7);
                contentValues.put("parameters", bArrA);
                try {
                    if (ec8Var3.V1().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        ni8.g(yg8Var3);
                        yg8Var3.D.c(yg8.o1(str7), "Failed to insert default event parameters (got -1). appId");
                    }
                } catch (SQLiteException e4) {
                    ni8.g(yg8Var3);
                    yg8Var3.D.d(yg8.o1(str7), e4, "Error storing default event parameters. appId");
                }
                ec8 ec8Var4 = fp8Var2.z;
                fp8.R(ec8Var4);
                long j5 = uq8Var.a0;
                try {
                    if (ec8Var4.R1(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str7, String.valueOf(j5)}) <= 0 && ec8Var4.R1(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str7, String.valueOf(j5)}) > 0) {
                        ec8 ec8Var5 = fp8Var2.z;
                        fp8.R(ec8Var5);
                        ec8Var5.y1(str7, Long.valueOf(j5), null, bundle2);
                        return;
                    }
                    return;
                } catch (SQLiteException e5) {
                    yg8 yg8Var4 = ((ni8) ((ko8) ec8Var4).y).C;
                    ni8.g(yg8Var4);
                    yg8Var4.D.c(e5, "Error checking backfill conditions");
                    return;
                }
            case 7:
                String str8 = (String) this.z;
                String str9 = (String) this.A;
                bn8 bn8VarJ2 = ((ni8) ((ko8) ((fl8) this.B)).y).j();
                AtomicReference atomicReference = (AtomicReference) this.y;
                bn8VarJ2.f1();
                bn8VarJ2.h1();
                bn8VarJ2.u1(new eq4(bn8VarJ2, atomicReference, str8, str9, bn8VarJ2.w1(false), 3));
                return;
            case 8:
                bn8 bn8VarJ3 = ((AppMeasurementDynamiteService) this.B).g.j();
                ud8 ud8Var2 = (ud8) this.y;
                String str10 = (String) this.z;
                String str11 = (String) this.A;
                bn8VarJ3.f1();
                bn8VarJ3.h1();
                bn8VarJ3.u1(new eq4(bn8VarJ3, str10, str11, bn8VarJ3.w1(false), ud8Var2));
                return;
            case 9:
                ud8 ud8Var3 = (ud8) this.A;
                bn8 bn8Var = (bn8) this.B;
                try {
                    try {
                        bg8 bg8Var = bn8Var.B;
                        if (bg8Var != null) {
                            bArrM = bg8Var.m((String) this.z, (uc8) this.y);
                            bn8Var.t1();
                            qp8 qp8Var3 = ((ni8) ((ko8) bn8Var).y).F;
                            ni8.e(qp8Var3);
                            qp8Var3.R1(ud8Var3, bArrM);
                            return;
                        }
                        ni8 ni8Var3 = (ni8) ((ko8) bn8Var).y;
                        yg8 yg8Var5 = ni8Var3.C;
                        ni8.g(yg8Var5);
                        yg8Var5.D.b("Discarding data. Failed to send event to service to bundle");
                        qp8 qp8Var4 = ni8Var3.F;
                        ni8.e(qp8Var4);
                        qp8Var4.R1(ud8Var3, null);
                        return;
                    } catch (RemoteException e6) {
                        yg8 yg8Var6 = ((ni8) ((ko8) bn8Var).y).C;
                        ni8.g(yg8Var6);
                        yg8Var6.D.c(e6, "Failed to send event to the service to bundle");
                    }
                } catch (Throwable th) {
                    qp8 qp8Var5 = ((ni8) ((ko8) bn8Var).y).F;
                    ni8.e(qp8Var5);
                    qp8Var5.R1(ud8Var3, null);
                    throw th;
                }
                break;
            case 10:
                bn8 bn8Var2 = (bn8) this.y;
                AtomicReference atomicReference2 = (AtomicReference) this.z;
                uq8 uq8Var2 = (uq8) this.A;
                Bundle bundle3 = (Bundle) this.B;
                synchronized (atomicReference2) {
                    try {
                        bg8 bg8Var2 = bn8Var2.B;
                        if (bg8Var2 != null) {
                            bg8Var2.y(uq8Var2, bundle3, new zl8(bn8Var2, atomicReference2));
                            bn8Var2.t1();
                            return;
                        } else {
                            yg8 yg8Var7 = ((ni8) ((ko8) bn8Var2).y).C;
                            ni8.g(yg8Var7);
                            yg8Var7.D.b("Failed to request trigger URIs; not connected to service");
                            return;
                        }
                    } catch (RemoteException e7) {
                        yg8 yg8Var8 = ((ni8) ((ko8) bn8Var2).y).C;
                        ni8.g(yg8Var8);
                        yg8Var8.D.c(e7, "Failed to request trigger URIs; remote exception");
                        atomicReference2.notifyAll();
                    }
                }
                break;
            case 11:
                bn8 bn8Var3 = (bn8) this.y;
                AtomicReference atomicReference3 = (AtomicReference) this.z;
                uq8 uq8Var3 = (uq8) this.A;
                jo8 jo8Var2 = (jo8) this.B;
                synchronized (atomicReference3) {
                    try {
                        bg8 bg8Var3 = bn8Var3.B;
                        if (bg8Var3 != null) {
                            bg8Var3.t(uq8Var3, jo8Var2, new am8(bn8Var3, atomicReference3));
                            bn8Var3.t1();
                            return;
                        } else {
                            yg8 yg8Var9 = ((ni8) ((ko8) bn8Var3).y).C;
                            ni8.g(yg8Var9);
                            yg8Var9.D.b("[sgtm] Failed to get upload batches; not connected to service");
                            return;
                        }
                    } catch (RemoteException e8) {
                        yg8 yg8Var10 = ((ni8) ((ko8) bn8Var3).y).C;
                        ni8.g(yg8Var10);
                        yg8Var10.D.c(e8, "[sgtm] Failed to get upload batches; remote exception");
                        atomicReference3.notifyAll();
                    }
                }
                break;
            default:
                fp8 fp8Var3 = (fp8) ((d66) this.B).x;
                qp8 qp8VarJ0 = fp8Var3.j0();
                fp8Var3.h0().getClass();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                String str12 = (String) this.y;
                uc8 uc8VarI1 = qp8VarJ0.I1((String) this.z, (Bundle) this.A, "auto", jCurrentTimeMillis3, false);
                lq7.l(uc8VarI1);
                fp8Var3.c(str12, uc8VarI1);
                return;
        }
    }

    public /* synthetic */ rd0(Object obj, Object obj2, Object obj3, Object obj4, int i, boolean z) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    public /* synthetic */ rd0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.x = i;
        this.B = obj;
        this.y = obj2;
        this.z = obj3;
        this.A = obj4;
    }
}
