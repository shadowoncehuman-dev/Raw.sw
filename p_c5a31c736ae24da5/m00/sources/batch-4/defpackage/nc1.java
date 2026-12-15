package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import javax.inject.Provider;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nc1 implements n12, l27 {
    public static nc1 D;
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public nc1(int i) {
        this.x = i;
        switch (i) {
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                this.C = new LinkedHashMap();
                this.z = "GET";
                this.A = new rr5(18);
                break;
            default:
                this.y = new Object();
                this.C = new c7(10, this);
                this.A = new ArrayList();
                this.B = new ArrayList();
                this.z = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public static void b() throws nt7 {
        if (!gu7.f.isEmpty()) {
            throw new nt7("Cannot clear cache while there are active players", null);
        }
        if (t73.d(Looper.myLooper(), Looper.getMainLooper())) {
            Log.w("ExpoVideo", "Clearing cache on the main thread, this might cause performance issues");
        }
    }

    public static nc1 i(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        nc1 nc1Var = new nc1(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) nc1Var.B)) {
            try {
                ((ArrayDeque) nc1Var.B).clear();
                String string = ((SharedPreferences) nc1Var.y).getString((String) nc1Var.z, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) nc1Var.A)) {
                    String[] strArrSplit = string.split((String) nc1Var.A, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) nc1Var.B).add(str);
                        }
                    }
                    return nc1Var;
                }
                return nc1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((rr5) this.A).G(str, str2);
    }

    public sa6 c() {
        Map mapUnmodifiableMap;
        jv2 jv2Var = (jv2) this.y;
        if (jv2Var == null) {
            a66.m("url == null");
            return null;
        }
        String str = (String) this.z;
        fr2 fr2VarK = ((rr5) this.A).K();
        k26 k26Var = (k26) this.B;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.C;
        byte[] bArr = rq7.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = er1.x;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            mapUnmodifiableMap.getClass();
        }
        return new sa6(jv2Var, str, fr2VarK, k26Var, mapUnmodifiableMap);
    }

    public int d(long j) {
        long[] jArr = (long[]) this.z;
        int iB = sq7.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public long e(int i) {
        return ((long[]) this.z)[i];
    }

    public void f(aa0 aa0Var) {
        aa0Var.getClass();
        String string = aa0Var.toString();
        if (string.length() == 0) {
            ((rr5) this.A).S("Cache-Control");
        } else {
            l("Cache-Control", string);
        }
    }

    public void g(q1 q1Var) {
        synchronized (this.y) {
            ((ArrayList) this.A).remove(q1Var);
        }
    }

    public Object get() {
        return new sa1((Executor) ((Provider) this.y).get(), (kd4) ((Provider) this.z).get(), (n21) ((zu4) this.A).get(), (b86) ((Provider) this.B).get(), (b86) ((Provider) this.C).get());
    }

    public List h(long j) {
        kg7 kg7Var = (kg7) this.y;
        Map map = (Map) this.A;
        HashMap map2 = (HashMap) this.B;
        HashMap map3 = (HashMap) this.C;
        ArrayList<Pair> arrayList = new ArrayList();
        kg7Var.g(j, kg7Var.h, arrayList);
        TreeMap treeMap = new TreeMap();
        kg7Var.i(j, false, kg7Var.h, treeMap);
        kg7Var.h(j, map, map2, kg7Var.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                ng7 ng7Var = (ng7) map2.get(pair.first);
                ng7Var.getClass();
                arrayList2.add(new ly0(null, null, null, bitmapDecodeByteArray, ng7Var.c, 0, ng7Var.e, ng7Var.b, 0, Integer.MIN_VALUE, -3.4028235E38f, ng7Var.f, ng7Var.g, false, -16777216, ng7Var.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            ng7 ng7Var2 = (ng7) map2.get(entry.getKey());
            ng7Var2.getClass();
            ky0 ky0Var = (ky0) entry.getValue();
            CharSequence charSequence = ky0Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (pd1 pd1Var : (pd1[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pd1.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(pd1Var), spannableStringBuilder.getSpanEnd(pd1Var), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == '\n') {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = ng7Var2.c;
            int i9 = ng7Var2.d;
            ky0Var.e = f;
            ky0Var.f = i9;
            ky0Var.g = ng7Var2.e;
            ky0Var.h = ng7Var2.b;
            ky0Var.l = ng7Var2.f;
            float f2 = ng7Var2.i;
            int i10 = ng7Var2.h;
            ky0Var.k = f2;
            ky0Var.j = i10;
            ky0Var.p = ng7Var2.j;
            arrayList2.add(ky0Var.a());
        }
        return arrayList2;
    }

    public int j() {
        return ((long[]) this.z).length;
    }

    public File k() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.A;
        String string = sharedPreferences.getString("cacheDir", null);
        if (string == null) {
            string = dr0.e();
            sharedPreferences.edit().putString("cacheDir", string).commit();
        }
        Context context = (Context) ((WeakReference) this.y).get();
        if (context == null) {
            of7.o();
            return null;
        }
        File file = new File(new File(context.getCacheDir(), "ExpoVideoCache"), string);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public void l(String str, String str2) {
        str.getClass();
        str2.getClass();
        rr5 rr5Var = (rr5) this.A;
        rr5Var.getClass();
        un2.h(str);
        un2.i(str2, str);
        rr5Var.S(str);
        rr5Var.I(str, str2);
    }

    public void m(String str, k26 k26Var) {
        str.getClass();
        if (str.length() <= 0) {
            p70.s("method.isEmpty() == true");
            return;
        }
        if (k26Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                p70.q(dr0.j("method ", str, " must have a request body."));
                return;
            }
        } else if (!v05.W(str)) {
            p70.q(dr0.j("method ", str, " must not have a request body."));
            return;
        }
        this.z = str;
        this.B = k26Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015b */
    /* JADX WARN: Code duplicated, block: B:102:0x0149 */
    /* JADX WARN: Code duplicated, block: B:104:0x0193 */
    /* JADX WARN: Code duplicated, block: B:72:0x0141 */
    /* JADX WARN: Code duplicated, block: B:76:0x014f */
    /* JADX WARN: Code duplicated, block: B:7:0x0027 */
    /* JADX WARN: Code duplicated, block: B:81:0x0169 */
    /* JADX WARN: Code duplicated, block: B:82:0x016b */
    /* JADX WARN: Code duplicated, block: B:86:0x017f */
    /* JADX WARN: Code duplicated, block: B:90:0x0195 */
    /* JADX WARN: Code duplicated, block: B:91:0x019a */
    /* JADX WARN: Code duplicated, block: B:94:0x01a7 */
    public Object n(tt0 tt0Var) throws Throwable {
        xw0 xw0Var;
        Object z46Var;
        List list;
        long j;
        List list2;
        long j2;
        Integer numY;
        File[] fileArrListFiles;
        Iterator it;
        Long l;
        Long l2;
        long jLongValue;
        long jMax;
        Context context;
        WeakReference weakReference = (WeakReference) ((pm4) this.A).y;
        File file = (File) ((z98) this.y).y;
        if (tt0Var instanceof xw0) {
            xw0Var = (xw0) tt0Var;
            int i = xw0Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                xw0Var.B = i - Integer.MIN_VALUE;
            } else {
                xw0Var = new xw0(this, tt0Var);
            }
        } else {
            xw0Var = new xw0(this, tt0Var);
        }
        Object obj = xw0Var.z;
        int i2 = xw0Var.B;
        List<File> listX0 = dr1.x;
        if (i2 == 0) {
            tn2.C(obj);
            int iMyPid = Process.myPid();
            File[] fileArrListFiles2 = file.listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    wz5 wz5Var = bw0.c;
                    String name = file2.getName();
                    name.getClass();
                    n21 n21VarA = wz5Var.a(name);
                    if (n21VarA != null && ((numY = t17.Y((String) ((g24) n21VarA.u()).get(1))) == null || numY.intValue() != iMyPid)) {
                        file2.delete();
                    }
                }
            }
            j18 j18Var = (j18) this.z;
            if (Build.VERSION.SDK_INT < 30) {
                list = listX0;
            } else {
                try {
                    z46Var = j18Var.C();
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (a56.a(z46Var) != null) {
                    z46Var = listX0;
                }
                list = (List) z46Var;
            }
            Context context2 = (Context) weakReference.get();
            j = context2 != null ? context2.getSharedPreferences("dev.expo.app-metrics", 0).getLong("lastProcessedExitMillis", 0L) : 0L;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((bx1) obj2).d > j) {
                    arrayList.add(obj2);
                }
            }
            File[] fileArrListFiles3 = file.listFiles(new cw0());
            List listX1 = fileArrListFiles3 != null ? zk.x0(fileArrListFiles3) : listX0;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listX1.iterator();
            while (it2.hasNext()) {
                c25 c25VarN = z98.n((File) it2.next());
                if (c25VarN != null) {
                    arrayList2.add(c25VarN);
                }
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                xw0Var.x = list;
                xw0Var.y = j;
                xw0Var.B = 1;
                Object objO = o(arrayList, arrayList2, xw0Var);
                Object obj3 = ov0.x;
                if (objO == obj3) {
                    return obj3;
                }
                list2 = list;
                j2 = j;
            }
            fileArrListFiles = file.listFiles(new cw0());
            if (fileArrListFiles != null) {
                listX0 = zk.x0(fileArrListFiles);
            }
            for (File file3 : listX0) {
                if (z98.n(file3) == null) {
                    file3.delete();
                }
            }
            it = list.iterator();
            if (!it.hasNext()) {
                l = new Long(((bx1) it.next()).d);
                loop1: while (true) {
                    l2 = l;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        l = new Long(((bx1) it.next()).d);
                    } while (l2.compareTo(l) >= 0);
                }
            } else {
                l2 = null;
            }
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = j;
            }
            jMax = Math.max(jLongValue, j);
            context = (Context) weakReference.get();
            if (context != null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.app-metrics", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong("lastProcessedExitMillis", jMax);
                editorEdit.commit();
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = xw0Var.y;
        list2 = xw0Var.x;
        tn2.C(obj);
        list = list2;
        j = j2;
        fileArrListFiles = file.listFiles(new cw0());
        if (fileArrListFiles != null) {
            listX0 = zk.x0(fileArrListFiles);
        }
        while (r1.hasNext()) {
            if (z98.n(file3) == null) {
                file3.delete();
            }
        }
        it = list.iterator();
        if (!it.hasNext()) {
            l = new Long(((bx1) it.next()).d);
            loop1: while (true) {
                l2 = l;
                do {
                    if (it.hasNext()) {
                        break loop1;
                        break loop1;
                    }
                    l = new Long(((bx1) it.next()).d);
                } while (l2.compareTo(l) >= 0);
            }
        } else {
            l2 = null;
        }
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = j;
        }
        jMax = Math.max(jLongValue, j);
        context = (Context) weakReference.get();
        if (context != null) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("dev.expo.app-metrics", 0);
            sharedPreferences2.getClass();
            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
            editorEdit2.putLong("lastProcessedExitMillis", jMax);
            editorEdit2.commit();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008f */
    /* JADX WARN: Code duplicated, block: B:25:0x009f */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:40:0x0105 */
    /* JADX WARN: Code duplicated, block: B:43:0x011c */
    /* JADX WARN: Code duplicated, block: B:47:0x017e */
    /* JADX WARN: Code duplicated, block: B:7:0x001c */
    /* JADX WARN: Code duplicated, block: B:81:0x00cd */
    /* JADX WARN: Code duplicated, block: B:83:0x00ca */
    /* JADX WARN: Code duplicated, block: B:84:0x00ca */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x017e -> B:48:0x0185). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public java.lang.Object o(java.util.ArrayList r24, java.util.ArrayList r25, tt0 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc1.o(java.util.ArrayList, java.util.ArrayList, tt0):java.lang.Object");
    }

    public void p(long j) throws nt7 {
        b();
        ((pp6) this.C).k();
        ((SharedPreferences) this.A).edit().putLong("cacheSize", j).apply();
        this.B = new hq3(j);
        this.C = new pp6(k(), (hq3) this.B, (oy6) this.z);
    }

    public void q(Class cls, Object obj) {
        cls.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.C;
        if (obj == null) {
            linkedHashMap.remove(cls);
            return;
        }
        if (linkedHashMap.isEmpty()) {
            this.C = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.C;
        Object objCast = cls.cast(obj);
        objCast.getClass();
        linkedHashMap2.put(cls, objCast);
    }

    public void r(String str) {
        str.getClass();
        if (u17.h0(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (u17.h0(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        iv2 iv2Var = new iv2(0);
        iv2Var.g(null, str);
        this.y = iv2Var.b();
    }

    public void s(URL url) {
        String string = url.toString();
        string.getClass();
        iv2 iv2Var = new iv2(0);
        iv2Var.g(null, string);
        this.y = iv2Var.b();
    }

    public String toString() {
        switch (this.x) {
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                StringBuilder sb = new StringBuilder("KmVersionRequirement(kind=");
                dn3 dn3Var = (dn3) this.y;
                if (dn3Var == null) {
                    t73.J("kind");
                    throw null;
                }
                sb.append(dn3Var);
                sb.append(", level=");
                cn3 cn3Var = (cn3) this.z;
                if (cn3Var == null) {
                    t73.J("level");
                    throw null;
                }
                sb.append(cn3Var);
                sb.append(", version=");
                bn3 bn3Var = (bn3) this.C;
                if (bn3Var == null) {
                    t73.J("version");
                    throw null;
                }
                sb.append(bn3Var);
                sb.append(", errorCode=");
                sb.append((Integer) this.A);
                sb.append(", message=");
                return d37.k(sb, (String) this.B, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ nc1(boolean z) {
        this.x = 5;
    }

    public nc1(ReactApplicationContext reactApplicationContext) {
        this.x = 8;
        this.y = new WeakReference(reactApplicationContext);
        oy6 oy6Var = new oy6(reactApplicationContext.getApplicationContext(), "exoplayer_internal.db", null, 1);
        this.z = oy6Var;
        SharedPreferences sharedPreferences = reactApplicationContext.getSharedPreferences("ExpoVideoCache", 0);
        this.A = sharedPreferences;
        this.B = new hq3(sharedPreferences.getLong("cacheSize", 1073741824L));
        this.C = new pp6(k(), (hq3) this.B, oy6Var);
    }

    public /* synthetic */ nc1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
        this.C = obj5;
    }

    public nc1(kg7 kg7Var, HashMap map, HashMap map2, HashMap map3) {
        this.x = 7;
        this.y = kg7Var;
        this.B = map2;
        this.C = map3;
        this.A = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        kg7Var.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.z = jArr;
    }

    public nc1(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.x = 6;
        this.B = new ArrayDeque();
        this.y = sharedPreferences;
        this.z = "topic_operation_queue";
        this.A = ",";
        this.C = scheduledThreadPoolExecutor;
    }
}
