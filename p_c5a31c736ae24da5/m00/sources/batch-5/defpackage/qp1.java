package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qp1 {
    public static final long[] f = new long[0];
    public final /* synthetic */ int a;
    public long b;
    public Object c;
    public Object d;
    public final Object e;

    public qp1(pj6 pj6Var, x73 x73Var) {
        this.a = 0;
        pj6Var.getClass();
        this.c = pj6Var;
        this.d = x73Var;
        int iD = pj6Var.d();
        if (iD <= 64) {
            this.b = iD != 64 ? (-1) << iD : 0L;
            this.e = f;
            return;
        }
        this.b = 0L;
        int i = (iD - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iD & 63) != 0) {
            jArr[i - 1] = (-1) << iD;
        }
        this.e = jArr;
    }

    public static qp1 c(uc8 uc8Var) {
        String str = uc8Var.x;
        String str2 = uc8Var.z;
        return new qp1(uc8Var.A, uc8Var.y.f(), str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x002c */
    /* JADX WARN: Code duplicated, block: B:31:0x0031 */
    public boolean a(u8 u8Var, qv5 qv5Var, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.e).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            uv5 uv5Var = (uv5) it.next();
            uv5Var.getClass();
            synchronized (uv5Var) {
                try {
                    if (z) {
                        if (!(uv5Var.g != null)) {
                            continue;
                        } else if (uv5Var.h(u8Var, arrayList)) {
                            qv5Var.b(uv5Var);
                            return true;
                        }
                    } else if (uv5Var.h(u8Var, arrayList)) {
                        qv5Var.b(uv5Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public int b(uv5 uv5Var, long j) {
        byte[] bArr = rq7.a;
        ArrayList arrayList = uv5Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + uv5Var.b.a.i + " was leaked. Did you forget to close a response body?";
                j45 j45Var = j45.a;
                j45.a.j(((ov5) reference).a, str);
                arrayList.remove(i);
                uv5Var.j = true;
                if (arrayList.isEmpty()) {
                    uv5Var.q = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0100 */
    /* JADX WARN: Code duplicated, block: B:90:0x01f9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v34, types: [android.util.Pair] */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public zh8 d(String str, zh8 zh8Var) throws Throwable {
        Throwable th;
        ?? r5;
        SQLiteException e;
        zh8 zh8Var2;
        long j;
        Cursor cursorRawQuery;
        ?? r0;
        Object obj;
        Pair pair;
        String strR = zh8Var.r();
        List listO = zh8Var.o();
        ua8 ua8Var = (ua8) this.e;
        fp8 fp8Var = ((eo8) ua8Var).z;
        fp8 fp8Var2 = ((eo8) ua8Var).z;
        ni8 ni8Var = (ni8) ((ko8) ua8Var).y;
        fp8Var.i0();
        ei8 ei8VarO1 = dh8.o1("_eid", zh8Var);
        Long l = (Long) (ei8VarO1 == null ? null : dh8.v1(ei8VarO1));
        if (l != null) {
            if (strR.equals("_ep")) {
                fp8Var.i0();
                ei8 ei8VarO2 = dh8.o1("_en", zh8Var);
                String str2 = (String) (ei8VarO2 == null ? null : dh8.v1(ei8VarO2));
                if (TextUtils.isEmpty(str2)) {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.E.c(l, "Extra parameter without an event name. eventId");
                    return null;
                }
                if (((zh8) this.c) == null || ((Long) this.d) == null || l.longValue() != ((Long) this.d).longValue()) {
                    ec8 ec8Var = fp8Var.z;
                    fp8.R(ec8Var);
                    ni8 ni8Var2 = (ni8) ((ko8) ec8Var).y;
                    ec8Var.f1();
                    ec8Var.h1();
                    try {
                        try {
                            cursorRawQuery = ec8Var.V1().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    zh8Var2 = null;
                                    try {
                                        try {
                                            Pair pairCreate = Pair.create((zh8) ((yh8) dh8.T1(zh8.y(), cursorRawQuery.getBlob(0))).d(), Long.valueOf(cursorRawQuery.getLong(1)));
                                            cursorRawQuery.close();
                                            pair = pairCreate;
                                        } catch (SQLiteException e2) {
                                            e = e2;
                                            j = 0;
                                            yg8 yg8Var2 = ni8Var2.C;
                                            ni8.g(yg8Var2);
                                            yg8Var2.D.c(e, "Error selecting main event");
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            r0 = zh8Var2;
                                        }
                                    } catch (IOException e3) {
                                        yg8 yg8Var3 = ni8Var2.C;
                                        ni8.g(yg8Var3);
                                        j = 0;
                                        try {
                                            yg8Var3.D.e(yg8.o1(str), l, e3, "Failed to merge main event. appId, eventId");
                                        } catch (SQLiteException e4) {
                                            e = e4;
                                            yg8 yg8Var4 = ni8Var2.C;
                                            ni8.g(yg8Var4);
                                            yg8Var4.D.c(e, "Error selecting main event");
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            r0 = zh8Var2;
                                            if (r0 != 0) {
                                            }
                                            yg8 yg8Var5 = ni8Var.C;
                                            ni8.g(yg8Var5);
                                            yg8Var5.E.d(str2, l, "Extra parameter without existing main event. eventName, eventId");
                                            return zh8Var2;
                                        }
                                        cursorRawQuery.close();
                                        r0 = zh8Var2;
                                    }
                                } else {
                                    yg8 yg8Var6 = ni8Var2.C;
                                    ni8.g(yg8Var6);
                                    yg8Var6.L.b("Main event not found");
                                    cursorRawQuery.close();
                                    pair = null;
                                    zh8Var2 = null;
                                }
                                j = 0;
                                r0 = pair;
                            } catch (SQLiteException e5) {
                                e = e5;
                                zh8Var2 = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = strR;
                            if (r5 != 0) {
                                r5.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e6) {
                        e = e6;
                        zh8Var2 = null;
                        j = 0;
                        cursorRawQuery = null;
                    } catch (Throwable th3) {
                        th = th3;
                        r5 = 0;
                        if (r5 != 0) {
                            r5.close();
                        }
                        throw th;
                    }
                    if (r0 != 0 || (obj = ((Pair) r0).first) == null) {
                        yg8 yg8Var7 = ni8Var.C;
                        ni8.g(yg8Var7);
                        yg8Var7.E.d(str2, l, "Extra parameter without existing main event. eventName, eventId");
                        return zh8Var2;
                    }
                    this.c = (zh8) obj;
                    this.b = ((Long) ((Pair) r0).second).longValue();
                    fp8Var2.i0();
                    this.d = (Long) dh8.p1("_eid", (zh8) this.c);
                } else {
                    j = 0;
                }
                long j2 = this.b - 1;
                this.b = j2;
                if (j2 <= j) {
                    ec8 ec8Var2 = fp8Var2.z;
                    fp8.R(ec8Var2);
                    ni8 ni8Var3 = (ni8) ((ko8) ec8Var2).y;
                    ec8Var2.f1();
                    yg8 yg8Var8 = ni8Var3.C;
                    ni8.g(yg8Var8);
                    yg8Var8.L.c(str, "Clearing complex main event info. appId");
                    try {
                        ec8Var2.V1().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e7) {
                        yg8 yg8Var9 = ni8Var3.C;
                        ni8.g(yg8Var9);
                        yg8Var9.D.c(e7, "Error clearing complex main event");
                    }
                } else {
                    ec8 ec8Var3 = fp8Var2.z;
                    fp8.R(ec8Var3);
                    ec8Var3.x1(str, l, this.b, (zh8) this.c);
                }
                ArrayList arrayList = new ArrayList();
                for (ei8 ei8Var : ((zh8) this.c).o()) {
                    fp8Var2.i0();
                    if (dh8.o1(ei8Var.p(), zh8Var) == null) {
                        arrayList.add(ei8Var);
                    }
                }
                if (arrayList.isEmpty()) {
                    yg8 yg8Var10 = ni8Var.C;
                    ni8.g(yg8Var10);
                    yg8Var10.E.c(str2, "No unique parameters in main event. eventName");
                } else {
                    arrayList.addAll(listO);
                    listO = arrayList;
                }
                strR = str2;
            } else {
                this.d = l;
                this.c = zh8Var;
                fp8Var.i0();
                ei8 ei8VarO3 = dh8.o1("_epc", zh8Var);
                Serializable serializableV1 = ei8VarO3 == null ? null : dh8.v1(ei8VarO3);
                long jLongValue = ((Long) (serializableV1 != null ? serializableV1 : 0L)).longValue();
                this.b = jLongValue;
                if (jLongValue <= 0) {
                    yg8 yg8Var11 = ni8Var.C;
                    ni8.g(yg8Var11);
                    yg8Var11.E.c(strR, "Complex event with zero extra param count. eventName");
                } else {
                    ec8 ec8Var4 = fp8Var.z;
                    fp8.R(ec8Var4);
                    ec8Var4.x1(str, l, this.b, zh8Var);
                }
            }
        }
        yh8 yh8Var = (yh8) zh8Var.h();
        yh8Var.b();
        ((zh8) ((xl8) yh8Var).y).E(strR);
        yh8Var.b();
        ((zh8) ((xl8) yh8Var).y).C();
        yh8Var.b();
        ((zh8) ((xl8) yh8Var).y).B(listO);
        return (zh8) yh8Var.d();
    }

    public uc8 e() {
        return new uc8((String) this.c, new sc8(new Bundle((Bundle) this.e)), (String) this.d, this.b);
    }

    public String toString() {
        switch (this.a) {
            case 3:
                String str = (String) this.d;
                String string = ((Bundle) this.e).toString();
                int length = String.valueOf(str).length();
                String str2 = (String) this.c;
                StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
                dr0.s(sb, "origin=", str, ",name=", str2);
                return bv0.j(sb, ",params=", string);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ qp1(ua8 ua8Var) {
        this.a = 4;
        this.e = ua8Var;
    }

    public qp1(long j, Bundle bundle, String str, String str2) {
        this.a = 3;
        this.c = str;
        this.d = str2;
        this.e = bundle;
        this.b = j;
    }

    public qp1(e87 e87Var) {
        this.a = 2;
        e87Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.b = 300000000000L;
        this.c = e87Var.e();
        this.d = new dj1(this, bv0.j(new StringBuilder(), rq7.g, " ConnectionPool"), 2);
        this.e = new ConcurrentLinkedQueue();
    }

    public qp1(String str, String str2, n62 n62Var) {
        this.a = 1;
        this.c = str;
        this.d = str2;
        this.e = n62Var;
        this.b = -1L;
    }
}
