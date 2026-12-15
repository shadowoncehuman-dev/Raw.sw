package defpackage;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cr0 implements Runnable {
    public Object A;
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public cr0(bn8 bn8Var, AtomicReference atomicReference, uq8 uq8Var) {
        this.x = 18;
        this.y = atomicReference;
        this.z = uq8Var;
        Objects.requireNonNull(bn8Var);
        this.A = bn8Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012d */
    /* JADX WARN: Code duplicated, block: B:43:0x0133 */
    /* JADX WARN: Code duplicated, block: B:44:0x0144 */
    /* JADX WARN: Code duplicated, block: B:46:0x014a */
    /* JADX WARN: Code duplicated, block: B:48:0x0150 */
    /* JADX WARN: Code duplicated, block: B:51:0x0172 */
    /* JADX WARN: Code duplicated, block: B:54:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:61:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:63:0x01fa */
    /* JADX WARN: Code duplicated, block: B:65:0x0202 */
    /* JADX WARN: Code duplicated, block: B:66:0x020b */
    /* JADX WARN: Code duplicated, block: B:73:0x0255 */
    /* JADX WARN: Code duplicated, block: B:92:? */
    private final void a() throws Throwable {
        Throwable th;
        SQLiteException e;
        int i;
        int i2;
        Cursor cursorQuery;
        ip8 ip8Var;
        String str;
        int i3;
        fp8 fp8Var;
        cp8 cp8Var;
        fp8 fp8Var2;
        ec8 ec8Var;
        Long lValueOf;
        ContentValues contentValues;
        yg8 yg8Var;
        jj8 jj8Var = (jj8) this.y;
        uq8 uq8Var = (uq8) this.z;
        bb8 bb8Var = (bb8) this.A;
        fp8 fp8Var3 = jj8Var.g;
        fp8Var3.x();
        String str2 = uq8Var.x;
        lq7.l(str2);
        HashMap map = fp8Var3.b0;
        fp8Var3.z().f1();
        fp8Var3.k0();
        ec8 ec8Var2 = fp8Var3.z;
        fp8.R(ec8Var2);
        long j = bb8Var.x;
        long j2 = bb8Var.z;
        ec8Var2.f1();
        ec8Var2.h1();
        Cursor cursor = null;
        ip8VarH1 = null;
        ip8 ip8VarH1 = null;
        try {
            cursorQuery = ec8Var2.V1().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j)}, null, null, null, "1");
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(1);
                        lq7.l(string);
                        try {
                            try {
                                try {
                                    fp8Var3 = fp8Var3;
                                    i2 = 1;
                                    cursorQuery = cursorQuery;
                                    i = 4;
                                    j2 = j2;
                                    try {
                                        ip8VarH1 = ec8Var2.H1(string, j, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                                        cursorQuery.close();
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        cursorQuery = cursorQuery;
                                        try {
                                            yg8 yg8Var2 = ((ni8) ((ko8) ec8Var2).y).C;
                                            ni8.g(yg8Var2);
                                            yg8Var2.D.d(Long.valueOf(j), e, "Error to querying MeasurementBatch from upload_queue. rowId");
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    i2 = 1;
                                    i = 4;
                                    cursorQuery = cursorQuery;
                                    try {
                                        yg8 yg8Var3 = ((ni8) ((ko8) ec8Var2).y).C;
                                        ni8.g(yg8Var3);
                                        yg8Var3.D.d(Long.valueOf(j), e, "Error to querying MeasurementBatch from upload_queue. rowId");
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        ip8Var = ip8VarH1;
                                        if (ip8Var == null) {
                                            fp8Var3.q().G.d(str2, Long.valueOf(j), "[sgtm] Queued batch doesn't exist. appId, rowId");
                                            return;
                                        }
                                        str = ip8Var.c;
                                        i3 = bb8Var.y;
                                        if (i3 == i2) {
                                            fp8Var = fp8Var3;
                                            if (i3 == 3) {
                                                cp8Var = (cp8) map.get(str);
                                                if (cp8Var == null) {
                                                    cp8Var = new cp8(fp8Var);
                                                    map.put(str, cp8Var);
                                                } else {
                                                    cp8Var.b += i2;
                                                    cp8Var.c = cp8Var.a();
                                                }
                                                fp8Var.h0().getClass();
                                                fp8Var.q().L.e(str2, str, Long.valueOf((cp8Var.c - System.currentTimeMillis()) / 1000), "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds");
                                            }
                                            ec8 ec8Var3 = fp8Var.z;
                                            fp8.R(ec8Var3);
                                            Long lValueOf2 = Long.valueOf(bb8Var.x);
                                            ec8Var3.s1(lValueOf2);
                                            fp8Var.q().L.d(str2, lValueOf2, "[sgtm] increased batch retry count after failed client upload. appId, rowId");
                                            return;
                                        }
                                        if (map.containsKey(str)) {
                                            map.remove(str);
                                        }
                                        fp8Var2 = fp8Var3;
                                        ec8 ec8Var4 = fp8Var2.z;
                                        fp8.R(ec8Var4);
                                        Long lValueOf3 = Long.valueOf(j);
                                        ec8Var4.n1(lValueOf3);
                                        fp8Var2.q().L.d(str2, lValueOf3, "[sgtm] queued batch deleted after successful client upload. appId, rowId");
                                        if (j2 > 0) {
                                            ec8Var = fp8Var2.z;
                                            fp8.R(ec8Var);
                                            ni8 ni8Var = (ni8) ((ko8) ec8Var).y;
                                            ec8Var.f1();
                                            ec8Var.h1();
                                            lValueOf = Long.valueOf(j2);
                                            contentValues = new ContentValues();
                                            contentValues.put("upload_type", Integer.valueOf(i2));
                                            s9 s9Var = ni8Var.H;
                                            yg8Var = ni8Var.C;
                                            s9Var.getClass();
                                            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                            try {
                                                if (ec8Var.V1().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j2), str2, String.valueOf(i)}) != 1) {
                                                    ni8.g(yg8Var);
                                                    yg8Var.G.d(str2, lValueOf, "Google Signal pending batch not updated. appId, rowId");
                                                }
                                                fp8Var2.q().L.d(str2, Long.valueOf(j2), "[sgtm] queued Google Signal batch updated. appId, signalRowId");
                                                fp8Var2.o(str2);
                                            } catch (SQLiteException e4) {
                                                ni8.g(yg8Var);
                                                yg8Var.D.e(str2, Long.valueOf(j2), e4, "Failed to update google Signal pending batch. appid, rowId");
                                                throw e4;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (SQLiteException e5) {
                                e = e5;
                                i2 = 1;
                            }
                        } catch (SQLiteException e6) {
                            e = e6;
                            fp8Var3 = fp8Var3;
                            i = 4;
                            i2 = 1;
                            cursorQuery = cursorQuery;
                            j2 = j2;
                        }
                    } else {
                        fp8Var3 = fp8Var3;
                        i = 4;
                        j2 = j2;
                        i2 = 1;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                    fp8Var3 = fp8Var3;
                    i = 4;
                    j2 = j2;
                    i2 = 1;
                    cursorQuery = cursorQuery;
                }
            } catch (Throwable th5) {
                th = th5;
                cursorQuery = cursorQuery;
            }
        } catch (SQLiteException e8) {
            e = e8;
            fp8Var3 = fp8Var3;
            i = 4;
            j2 = j2;
            i2 = 1;
            cursorQuery = null;
        } catch (Throwable th6) {
            th = th6;
        }
        ip8Var = ip8VarH1;
        if (ip8Var == null) {
            fp8Var3.q().G.d(str2, Long.valueOf(j), "[sgtm] Queued batch doesn't exist. appId, rowId");
            return;
        }
        str = ip8Var.c;
        i3 = bb8Var.y;
        if (i3 == i2) {
            fp8Var = fp8Var3;
            if (i3 == 3) {
                cp8Var = (cp8) map.get(str);
                if (cp8Var == null) {
                    cp8Var = new cp8(fp8Var);
                    map.put(str, cp8Var);
                } else {
                    cp8Var.b += i2;
                    cp8Var.c = cp8Var.a();
                }
                fp8Var.h0().getClass();
                fp8Var.q().L.e(str2, str, Long.valueOf((cp8Var.c - System.currentTimeMillis()) / 1000), "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds");
            }
            ec8 ec8Var5 = fp8Var.z;
            fp8.R(ec8Var5);
            Long lValueOf4 = Long.valueOf(bb8Var.x);
            ec8Var5.s1(lValueOf4);
            fp8Var.q().L.d(str2, lValueOf4, "[sgtm] increased batch retry count after failed client upload. appId, rowId");
            return;
        }
        if (map.containsKey(str)) {
            map.remove(str);
        }
        fp8Var2 = fp8Var3;
        ec8 ec8Var6 = fp8Var2.z;
        fp8.R(ec8Var6);
        Long lValueOf5 = Long.valueOf(j);
        ec8Var6.n1(lValueOf5);
        fp8Var2.q().L.d(str2, lValueOf5, "[sgtm] queued batch deleted after successful client upload. appId, rowId");
        if (j2 > 0) {
            ec8Var = fp8Var2.z;
            fp8.R(ec8Var);
            ni8 ni8Var2 = (ni8) ((ko8) ec8Var).y;
            ec8Var.f1();
            ec8Var.h1();
            lValueOf = Long.valueOf(j2);
            contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(i2));
            s9 s9Var2 = ni8Var2.H;
            yg8Var = ni8Var2.C;
            s9Var2.getClass();
            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
            try {
                if (ec8Var.V1().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j2), str2, String.valueOf(i)}) != 1) {
                    ni8.g(yg8Var);
                    yg8Var.G.d(str2, lValueOf, "Google Signal pending batch not updated. appId, rowId");
                }
                fp8Var2.q().L.d(str2, Long.valueOf(j2), "[sgtm] queued Google Signal batch updated. appId, signalRowId");
                fp8Var2.o(str2);
            } catch (SQLiteException e9) {
                ni8.g(yg8Var);
                yg8Var.D.e(str2, Long.valueOf(j2), e9, "Failed to update google Signal pending batch. appid, rowId");
                throw e9;
            }
        }
    }

    private final void b() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = (AtomicReference) this.y;
        synchronized (atomicReference2) {
            try {
                try {
                    bn8 bn8Var = (bn8) this.A;
                    ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
                    ph8 ph8Var = ni8Var.B;
                    ni8.e(ph8Var);
                    if (ph8Var.n1().i(sj8.z)) {
                        bg8 bg8Var = bn8Var.B;
                        if (bg8Var != null) {
                            atomicReference2.set(bg8Var.v((uq8) this.z));
                            String str = (String) atomicReference2.get();
                            if (str != null) {
                                fl8 fl8Var = ((ni8) ((ko8) bn8Var).y).J;
                                ni8.f(fl8Var);
                                fl8Var.E.set(str);
                                ph8 ph8Var2 = ni8Var.B;
                                ni8.e(ph8Var2);
                                ph8Var2.E.B(str);
                            }
                            bn8Var.t1();
                            atomicReference = (AtomicReference) this.y;
                            atomicReference.notify();
                            return;
                        }
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        yg8Var.D.b("Failed to get app instance id");
                    } else {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.I.b("Analytics storage consent denied; will not get app instance id");
                        fl8 fl8Var2 = ((ni8) ((ko8) bn8Var).y).J;
                        ni8.f(fl8Var2);
                        fl8Var2.E.set(null);
                        ph8 ph8Var3 = ni8Var.B;
                        ni8.e(ph8Var3);
                        ph8Var3.E.B(null);
                        atomicReference2.set(null);
                    }
                    atomicReference2.notify();
                } catch (RemoteException e) {
                    yg8 yg8Var3 = ((ni8) ((ko8) ((bn8) this.A)).y).C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.c(e, "Failed to get app instance id");
                    atomicReference = (AtomicReference) this.y;
                }
            } catch (Throwable th) {
                ((AtomicReference) this.y).notify();
                throw th;
            }
        }
    }

    private final void c() {
        qp8 qp8Var;
        ud8 ud8Var = (ud8) this.z;
        bn8 bn8Var = (bn8) this.A;
        String strV = null;
        try {
            try {
                ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
                ph8 ph8Var = ni8Var.B;
                yg8 yg8Var = ni8Var.C;
                ni8.e(ph8Var);
                if (ph8Var.n1().i(sj8.z)) {
                    bg8 bg8Var = bn8Var.B;
                    if (bg8Var == null) {
                        ni8.g(yg8Var);
                        yg8Var.D.b("Failed to get app instance id");
                        qp8Var = ni8Var.F;
                    } else {
                        strV = bg8Var.v((uq8) this.y);
                        if (strV != null) {
                            fl8 fl8Var = ni8Var.J;
                            ni8.f(fl8Var);
                            fl8Var.E.set(strV);
                            ni8.e(ph8Var);
                            ph8Var.E.B(strV);
                        }
                        bn8Var.t1();
                        qp8Var = ((ni8) ((ko8) bn8Var).y).F;
                    }
                } else {
                    ni8.g(yg8Var);
                    yg8Var.I.b("Analytics storage consent denied; will not get app instance id");
                    fl8 fl8Var2 = ni8Var.J;
                    ni8.f(fl8Var2);
                    fl8Var2.E.set(null);
                    ni8.e(ph8Var);
                    ph8Var.E.B(null);
                    qp8Var = ni8Var.F;
                }
            } catch (RemoteException e) {
                yg8 yg8Var2 = ((ni8) ((ko8) bn8Var).y).C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "Failed to get app instance id");
            }
            ni8.e(qp8Var);
            qp8Var.O1(strV, ud8Var);
        } catch (Throwable th) {
            qp8 qp8Var2 = ((ni8) ((ko8) bn8Var).y).F;
            ni8.e(qp8Var2);
            qp8Var2.O1(null, ud8Var);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:210:0x049a */
    /* JADX WARN: Code duplicated, block: B:214:0x04a2 */
    /* JADX WARN: Code duplicated, block: B:284:0x065c */
    /* JADX WARN: Code duplicated, block: B:326:0x0657 */
    /* JADX WARN: Code duplicated, block: B:378:? */
    /* JADX WARN: Code duplicated, block: B:388:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r2v83 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OverScroller overScroller;
        Throwable th;
        ?? r2;
        IOException e;
        Throwable th2;
        FileOutputStream fileOutputStream;
        Exception e2;
        Exception e3;
        StringBuilder sbM;
        String string;
        int i;
        or8 or8VarF;
        sc8 sc8Var;
        ?? D0 = 5;
        int i2 = 0;
        InputStream inputStream = null;
        Object objCall = null;
        inputStream = null;
        InputStream inputStream2 = null;
        inputStream = null;
        inputStream = null;
        inputStream = null;
        inputStream = null;
        switch (this.x) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.A;
                Context context = (Context) this.z;
                Intent intent = (Intent) this.y;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    fa2.m().a(ConstraintProxyUpdateReceiver.a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    sz4.a(context, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                    sz4.a(context, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                    sz4.a(context, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                    sz4.a(context, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.y;
                AppBarLayout$BaseBehavior appBarLayout$BaseBehavior = (AppBarLayout$BaseBehavior) this.A;
                View view = (View) this.z;
                if (view == null || (overScroller = appBarLayout$BaseBehavior.d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    appBarLayout$BaseBehavior.F(coordinatorLayout, view, appBarLayout$BaseBehavior.d.getCurrY());
                    view.postOnAnimation(this);
                    return;
                }
                oe oeVar = (oe) view;
                appBarLayout$BaseBehavior.G(coordinatorLayout, oeVar);
                if (oeVar.I) {
                    oeVar.g(oeVar.h(AppBarLayout$BaseBehavior.A(coordinatorLayout)));
                    return;
                }
                return;
            case 2:
                mv2 mv2Var = (mv2) this.A;
                lv2 lv2Var = (lv2) this.y;
                s58 s58Var = (s58) this.z;
                try {
                    try {
                        Uri uri = ((b32) lv2Var).b.a.b;
                        uri.getClass();
                        D0 = mv2Var.d0(uri, 5);
                        try {
                            lv2Var.g = mv2Var.i.now();
                            if (D0 != 0) {
                                inputStream = D0.getInputStream();
                                s58Var.q(inputStream, -1);
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    break;
                                } catch (IOException unused) {
                                }
                            }
                            if (D0 == 0) {
                                return;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            s58Var.p(e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    break;
                                } catch (IOException unused2) {
                                }
                            }
                            if (D0 == 0) {
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = D0;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                break;
                            } catch (IOException unused3) {
                            }
                        }
                        if (r2 != 0) {
                            throw th;
                        }
                        r2.disconnect();
                        throw th;
                    }
                    break;
                } catch (IOException e5) {
                    e = e5;
                    D0 = 0;
                } catch (Throwable th4) {
                    th = th4;
                    r2 = 0;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            break;
                        } catch (IOException unused4) {
                        }
                    }
                    if (r2 != 0) {
                        throw th;
                    }
                    r2.disconnect();
                    throw th;
                }
                D0.disconnect();
                return;
            case 3:
                String str = (String) this.y;
                String str2 = (String) this.z;
                Promise promise = (Promise) this.A;
                try {
                    HashMap map = new HashMap();
                    map.put("md5", "MD5");
                    map.put("sha1", "SHA-1");
                    map.put("sha224", "SHA-224");
                    map.put("sha256", "SHA-256");
                    map.put("sha384", "SHA-384");
                    map.put("sha512", "SHA-512");
                    if (!map.containsKey(str2)) {
                        promise.reject("EINVAL", "Invalid algorithm '" + str2 + "', must be one of md5, sha1, sha224, sha256, sha384, sha512");
                        return;
                    }
                    if (!str.startsWith("content://") && new File(fr5.b(str)).isDirectory()) {
                        promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
                        return;
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance((String) map.get(str2));
                    InputStream inputStreamF = rq5.f(str);
                    if (inputStreamF == null) {
                        promise.reject("ENOENT", "No such file '" + str + "'");
                        return;
                    }
                    byte[] bArr = new byte[1048576];
                    while (true) {
                        int i3 = inputStreamF.read(bArr);
                        if (i3 == -1) {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArrDigest = messageDigest.digest();
                            int length = bArrDigest.length;
                            while (i2 < length) {
                                sb.append(String.format("%02x", Byte.valueOf(bArrDigest[i2])));
                                i2++;
                            }
                            promise.resolve(sb.toString());
                            return;
                        }
                        messageDigest.update(bArr, 0, i3);
                    }
                } catch (Exception e6) {
                    e6.printStackTrace();
                    promise.reject("EUNSPECIFIED", e6.getLocalizedMessage());
                    return;
                }
                break;
            case 4:
                String str3 = (String) this.y;
                ReadableArray readableArray = (ReadableArray) this.z;
                Promise promise2 = (Promise) this.A;
                try {
                    String strB = fr5.b(str3);
                    File file = new File(strB);
                    if (!file.createNewFile()) {
                        promise2.reject("EEXIST", "File at path `" + strB + "` already exists");
                        return;
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    byte[] bArr2 = new byte[readableArray.size()];
                    while (i2 < readableArray.size()) {
                        bArr2[i2] = (byte) readableArray.getInt(i2);
                        i2++;
                    }
                    fileOutputStream2.write(bArr2);
                    promise2.resolve(strB);
                    return;
                } catch (Exception e7) {
                    promise2.reject("EUNSPECIFIED", e7.getLocalizedMessage());
                    return;
                }
            case 5:
                String str4 = (String) this.y;
                String str5 = (String) this.z;
                Callback callback = (Callback) this.A;
                String strB2 = fr5.b(str5);
                try {
                    InputStream inputStreamF2 = rq5.f(str4);
                    try {
                        if (inputStreamF2 == null) {
                            callback.invoke(new Object[]{"Source file at path`" + str4 + "` does not exist or can not be opened"});
                            if (inputStreamF2 == null) {
                                return;
                            }
                        } else if (new File(strB2).exists() || new File(strB2).createNewFile()) {
                            fileOutputStream = new FileOutputStream(strB2);
                            try {
                                byte[] bArr3 = new byte[10240];
                                while (true) {
                                    int i4 = inputStreamF2.read(bArr3);
                                    if (i4 > 0) {
                                        fileOutputStream.write(bArr3, 0, i4);
                                    } else {
                                        try {
                                            inputStreamF2.close();
                                            fileOutputStream.close();
                                            string = "";
                                        } catch (Exception e8) {
                                            e3 = e8;
                                            sbM = new StringBuilder("");
                                            sbM.append(e3.getLocalizedMessage());
                                            string = sbM.toString();
                                        }
                                    }
                                    if (string != "") {
                                        callback.invoke(new Object[]{string});
                                        return;
                                    } else {
                                        callback.invoke(new Object[0]);
                                        return;
                                    }
                                }
                            } catch (Exception e9) {
                                e2 = e9;
                                inputStream2 = inputStreamF2;
                                try {
                                    String str6 = "" + e2.getLocalizedMessage();
                                    try {
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        string = str6;
                                    } catch (Exception e10) {
                                        e3 = e10;
                                        sbM = bv0.m(str6);
                                        sbM.append(e3.getLocalizedMessage());
                                        string = sbM.toString();
                                    }
                                    break;
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    try {
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        if (fileOutputStream != null) {
                                            throw th2;
                                        }
                                        fileOutputStream.close();
                                        throw th2;
                                    } catch (Exception e11) {
                                        e11.getLocalizedMessage();
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th6) {
                                th2 = th6;
                                inputStream2 = inputStreamF2;
                                try {
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (fileOutputStream != null) {
                                        throw th2;
                                    }
                                    fileOutputStream.close();
                                    throw th2;
                                } catch (Exception e12) {
                                    e12.getLocalizedMessage();
                                    throw th2;
                                }
                            }
                        } else {
                            callback.invoke(new Object[]{"Destination file at '" + strB2 + "' already exists"});
                        }
                        try {
                            inputStreamF2.close();
                            return;
                        } catch (Exception e13) {
                            e13.getLocalizedMessage();
                            return;
                        }
                    } catch (Exception e14) {
                        e2 = e14;
                        fileOutputStream = null;
                    } catch (Throwable th7) {
                        th2 = th7;
                        fileOutputStream = null;
                    }
                } catch (Exception e15) {
                    e2 = e15;
                    fileOutputStream = null;
                } catch (Throwable th8) {
                    th2 = th8;
                    fileOutputStream = null;
                }
                break;
            case 6:
                ReadableArray readableArray2 = (ReadableArray) this.y;
                int size = readableArray2.size();
                String[] strArr = new String[size];
                String[] strArr2 = new String[size];
                while (i2 < size) {
                    ReadableMap map2 = readableArray2.getMap(i2);
                    if (map2.hasKey("path")) {
                        strArr[i2] = map2.getString("path");
                        if (map2.hasKey("mime")) {
                            strArr2[i2] = map2.getString("mime");
                        } else {
                            strArr2[i2] = null;
                        }
                    }
                    i2++;
                }
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.z;
                Callback callback2 = (Callback) this.A;
                try {
                    MediaScannerConnection.scanFile(reactApplicationContext, strArr, strArr2, new qq5(callback2));
                    return;
                } catch (Exception e16) {
                    callback2.invoke(new Object[]{e16.getLocalizedMessage(), null});
                    return;
                }
            case 7:
                try {
                    objCall = ((bd2) this.y).call();
                    break;
                } catch (Exception unused5) {
                }
                ((Handler) this.A).post(new jl2((cd2) this.z, 15, objCall));
                return;
            case 8:
                xc0 xc0Var = (xc0) this.y;
                try {
                    qj8.y(xc0Var.B.minusKey(uo4.A), new t62((e66) this.z, xc0Var, (c01) this.A, null, 3));
                    return;
                } catch (Throwable th9) {
                    xc0Var.n(th9);
                    return;
                }
            case 9:
                ((sb5) this.y).g((cz6) this.z, (dz6) this.A);
                return;
            case 10:
                u77 u77Var = (u77) this.y;
                s77 s77Var = (s77) u77Var.x;
                try {
                    ((st0) this.z).a((s77) this.A);
                    if (s77Var.g(null)) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused6) {
                    if (s77Var.f()) {
                        return;
                    }
                    a66.m("Cannot cancel a completed task.");
                    return;
                } catch (Exception e17) {
                    u77Var.b(e17);
                    return;
                }
            case 11:
                h98 h98Var = (h98) this.y;
                qi2 qi2Var = (qi2) this.A;
                if (qi2Var.y > 0) {
                    Bundle bundle = (Bundle) qi2Var.A;
                    h98Var.c(bundle != null ? bundle.getBundle((String) this.z) : null);
                }
                if (qi2Var.y >= 2) {
                    h98Var.f();
                }
                if (qi2Var.y >= 3) {
                    h98Var.e();
                }
                if (qi2Var.y >= 4) {
                    h98Var.g();
                }
                if (qi2Var.y >= 5) {
                    h98Var.d();
                    return;
                }
                return;
            case 12:
                hk0 hk0Var = (hk0) this.y;
                Intent intent2 = hk0Var.x;
                String stringExtra = intent2.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    or8VarF = q23.r(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    Intent intent3 = hk0Var.x;
                    String stringExtra2 = intent3.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent3.getStringExtra("message_id");
                    }
                    bundle2.putString("google.message_id", stringExtra2);
                    Intent intent4 = hk0Var.x;
                    Integer numValueOf = intent4.hasExtra("google.product_id") ? Integer.valueOf(intent4.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle2.putInt("google.product_id", numValueOf.intValue());
                    }
                    Context context2 = (Context) this.z;
                    bundle2.putBoolean("supports_message_handled", true);
                    mr8 mr8VarE = mr8.e(context2);
                    synchronized (mr8VarE) {
                        i = mr8VarE.a;
                        mr8VarE.a = i + 1;
                    }
                    or8VarF = mr8VarE.f(new vq8(i, 2, bundle2, 0));
                }
                or8VarF.a(af8.y, new fv6((CountDownLatch) this.A));
                return;
            case 13:
                fp8 fp8Var = ((jj8) this.A).g;
                fp8Var.x();
                hb8 hb8Var = (hb8) this.y;
                Object objB = hb8Var.z.b();
                uq8 uq8Var = (uq8) this.z;
                if (objB == null) {
                    fp8Var.X(hb8Var, uq8Var);
                    return;
                } else {
                    fp8Var.W(hb8Var, uq8Var);
                    return;
                }
            case 14:
                uc8 uc8Var = (uc8) this.y;
                uq8 uq8Var2 = (uq8) this.z;
                jj8 jj8Var = (jj8) this.A;
                jj8Var.getClass();
                fp8 fp8Var2 = jj8Var.g;
                if ("_cmp".equals(uc8Var.x) && (sc8Var = uc8Var.y) != null) {
                    Bundle bundle3 = sc8Var.x;
                    if (bundle3.size() != 0) {
                        String string2 = bundle3.getString("_cis");
                        if ("referrer broadcast".equals(string2) || "referrer API".equals(string2)) {
                            fp8Var2.q().J.c(uc8Var.toString(), "Event has been filtered ");
                            uc8Var = new uc8("_cmpx", sc8Var, uc8Var.z, uc8Var.A);
                        }
                    }
                }
                String str7 = uc8Var.x;
                ai8 ai8Var = fp8Var2.x;
                dh8 dh8Var = fp8Var2.D;
                fp8.R(ai8Var);
                String str8 = uq8Var2.x;
                md8 md8Var = TextUtils.isEmpty(str8) ? null : (md8) ai8Var.H.h(str8);
                if (md8Var == null) {
                    fp8Var2.q().L.c(uq8Var2.x, "EES not loaded for");
                    fp8Var2.x();
                    fp8Var2.e(uc8Var, uq8Var2);
                    return;
                }
                try {
                    zu4 zu4Var = md8Var.c;
                    fp8.R(dh8Var);
                    HashMap mapW1 = dh8.W1(uc8Var.y.f(), true);
                    String strI = to.I(str7, sn2.f, sn2.d);
                    if (strI == null) {
                        strI = str7;
                    }
                    if (md8Var.a(new na8(strI, uc8Var.A, mapW1))) {
                        if (((na8) zu4Var.z).equals((na8) zu4Var.y)) {
                            fp8Var2.x();
                            fp8Var2.e(uc8Var, uq8Var2);
                        } else {
                            fp8Var2.q().L.c(str7, "EES edited event");
                            fp8.R(dh8Var);
                            uc8 uc8VarK1 = dh8.k1((na8) zu4Var.z);
                            fp8Var2.x();
                            fp8Var2.e(uc8VarK1, uq8Var2);
                        }
                        if (((ArrayList) zu4Var.A).isEmpty()) {
                            return;
                        }
                        for (na8 na8Var : (ArrayList) zu4Var.A) {
                            fp8Var2.q().L.c(na8Var.a, "EES logging created event");
                            fp8.R(dh8Var);
                            uc8 uc8VarK2 = dh8.k1(na8Var);
                            fp8Var2.x();
                            fp8Var2.e(uc8VarK2, uq8Var2);
                        }
                        return;
                    }
                } catch (ee8 unused7) {
                    fp8Var2.q().D.d(uq8Var2.y, str7, "EES error. appId, eventName");
                }
                fp8Var2.q().L.c(str7, "EES was not applied to event");
                fp8Var2.x();
                fp8Var2.e(uc8Var, uq8Var2);
                return;
            case 15:
                jj8 jj8Var2 = (jj8) this.A;
                jj8Var2.g.x();
                jj8Var2.g.c((String) this.z, (uc8) this.y);
                return;
            case 16:
                fp8 fp8Var3 = ((jj8) this.A).g;
                fp8Var3.x();
                kp8 kp8Var = (kp8) this.y;
                Object objB2 = kp8Var.b();
                uq8 uq8Var3 = (uq8) this.z;
                if (objB2 == null) {
                    fp8Var3.U(kp8Var.y, uq8Var3);
                    return;
                } else {
                    fp8Var3.T(kp8Var, uq8Var3);
                    return;
                }
            case 17:
                a();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                b();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                c();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                bn8 bn8Var = (bn8) this.y;
                uq8 uq8Var4 = (uq8) this.z;
                bb8 bb8Var = (bb8) this.A;
                ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
                bg8 bg8Var = bn8Var.B;
                if (bg8Var == null) {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.D.b("[sgtm] Discarding data. Failed to update batch upload status.");
                    return;
                }
                try {
                    bg8Var.l(uq8Var4, bb8Var);
                    bn8Var.t1();
                    return;
                } catch (RemoteException e18) {
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.d(Long.valueOf(bb8Var.x), e18, "[sgtm] Failed to update batch upload status, rowId, exception");
                    return;
                }
            default:
                ax5 ax5Var = (ax5) this.y;
                yg8 yg8Var3 = (yg8) this.z;
                JobParameters jobParameters = (JobParameters) this.A;
                yg8Var3.L.b("AppMeasurementJobService processed last upload request.");
                ((fn8) ((Service) ax5Var.x)).c(jobParameters);
                return;
        }
    }

    public /* synthetic */ cr0(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.x = i;
        this.A = obj;
        this.y = obj2;
        this.z = obj3;
    }

    public /* synthetic */ cr0(Context context, hk0 hk0Var, CountDownLatch countDownLatch) {
        this.x = 12;
        this.z = context;
        this.y = hk0Var;
        this.A = countDownLatch;
    }

    public /* synthetic */ cr0(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    public /* synthetic */ cr0() {
        this.x = 7;
    }

    public cr0(sb5 sb5Var, cz6 cz6Var, dz6 dz6Var) {
        this.x = 9;
        sb5Var.getClass();
        this.y = sb5Var;
        this.z = cz6Var;
        this.A = dz6Var;
    }
}
