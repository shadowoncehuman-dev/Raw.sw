package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseIntArray;
import expo.modules.notifications.service.NotificationsService;
import io.sentry.a2;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hv7 implements v27, tc8 {
    public final Object x;
    public final Object y;

    public hv7(int i) {
        switch (i) {
            case 2:
                vo2 vo2Var = vo2.e;
                this.x = new SparseIntArray();
                this.y = vo2Var;
                break;
            case 5:
                this.x = new TreeMap();
                this.y = new TreeMap();
                break;
            default:
                this.x = new y05();
                this.y = new l28();
                break;
        }
    }

    public void a(nv7 nv7Var) {
        Handler handler = (Handler) this.x;
        if (handler != null) {
            handler.post(new wp5(this, 16, nv7Var));
        }
    }

    public Object b() {
        String string;
        dk8 dk8Var = (dk8) this.x;
        String str = (String) this.y;
        Context context = (Context) dk8Var.z;
        context.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        oc7 oc7Var = mj8.a;
        String str2 = null;
        if (contentResolver == null) {
            oc7Var.getClass();
            a66.m("ContentResolver needed with GservicesDelegateSupplier.init()");
            return null;
        }
        synchronized (oc7Var) {
            try {
                HashMap map = (HashMap) oc7Var.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) oc7Var.b;
                if (map == null) {
                    atomicBoolean.set(false);
                    oc7Var.c = new HashMap(16, 1.0f);
                    oc7Var.h = new Object();
                    contentResolver.registerContentObserver(oj8.a, true, new qy0(oc7Var));
                } else if (atomicBoolean.getAndSet(false)) {
                    ((HashMap) oc7Var.c).clear();
                    ((HashMap) oc7Var.d).clear();
                    ((HashMap) oc7Var.e).clear();
                    ((HashMap) oc7Var.f).clear();
                    ((HashMap) oc7Var.g).clear();
                    oc7Var.h = new Object();
                }
                Object obj = oc7Var.h;
                if (((HashMap) oc7Var.c).containsKey(str)) {
                    String str3 = (String) ((HashMap) oc7Var.c).get(str);
                    if (str3 != null) {
                        str2 = str3;
                    }
                    return str2;
                }
                try {
                    Uri uri = oj8.a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new tj8("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new tj8("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (oc7Var) {
                                    try {
                                        if (obj == oc7Var.h) {
                                            ((HashMap) oc7Var.c).put(str, string);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } catch (Throwable th2) {
                                if (cursorQuery == null) {
                                    throw th2;
                                }
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (RemoteException e) {
                            throw new tj8("ContentProvider query failed", e);
                        }
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                } catch (tj8 unused) {
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public void d(fk6 fk6Var, zu4 zu4Var) {
        al8 al8Var = new al8(zu4Var);
        TreeMap treeMap = (TreeMap) this.x;
        for (Integer num : treeMap.keySet()) {
            na8 na8VarA = ((na8) zu4Var.z).a();
            vb8 vb8VarE = ((tb8) treeMap.get(num)).e(fk6Var, Collections.singletonList(al8Var));
            int iM = vb8VarE instanceof gb8 ? oc8.M(((gb8) vb8VarE).x.doubleValue()) : -1;
            if (iM == 2 || iM == -1) {
                zu4Var.z = na8VarA;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.y;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            vb8 vb8VarE2 = ((tb8) treeMap2.get((Integer) it.next())).e(fk6Var, Collections.singletonList(al8Var));
            if (vb8VarE2 instanceof gb8) {
                oc8.M(((gb8) vb8VarE2).x.doubleValue());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x024d */
    /* JADX WARN: Code duplicated, block: B:131:0x0258 */
    /* JADX WARN: Code duplicated, block: B:133:0x0261 */
    /* JADX WARN: Code duplicated, block: B:134:0x026b */
    /* JADX WARN: Code duplicated, block: B:136:0x0273 */
    /* JADX WARN: Code duplicated, block: B:138:0x027b */
    /* JADX WARN: Code duplicated, block: B:139:0x027f */
    /* JADX WARN: Code duplicated, block: B:141:0x0287 */
    /* JADX WARN: Code duplicated, block: B:142:0x028c */
    /* JADX WARN: Code duplicated, block: B:144:0x0294 */
    /* JADX WARN: Code duplicated, block: B:150:0x02a7 */
    /* JADX WARN: Code duplicated, block: B:152:0x02ac */
    /* JADX WARN: Code duplicated, block: B:154:0x02b4 */
    /* JADX WARN: Code duplicated, block: B:156:0x02bc */
    /* JADX WARN: Code duplicated, block: B:157:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:159:0x02c9 */
    /* JADX WARN: Code duplicated, block: B:160:0x02d1 */
    /* JADX WARN: Code duplicated, block: B:162:0x02d9 */
    /* JADX WARN: Code duplicated, block: B:164:0x02e1 */
    /* JADX WARN: Code duplicated, block: B:165:0x02e6 */
    /* JADX WARN: Code duplicated, block: B:167:0x02ef */
    /* JADX WARN: Code duplicated, block: B:169:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:170:0x02fb */
    /* JADX WARN: Code duplicated, block: B:172:0x0303 */
    /* JADX WARN: Code duplicated, block: B:174:0x0313 */
    /* JADX WARN: Code duplicated, block: B:175:0x032c */
    /* JADX WARN: Code duplicated, block: B:178:0x033d */
    /* JADX WARN: Code duplicated, block: B:181:0x0346 */
    /* JADX WARN: Code duplicated, block: B:182:0x0348 */
    /* JADX WARN: Code duplicated, block: B:185:0x0351 */
    /* JADX WARN: Code duplicated, block: B:186:0x0353 */
    /* JADX WARN: Code duplicated, block: B:189:0x035c */
    /* JADX WARN: Code duplicated, block: B:193:0x0364 */
    /* JADX WARN: Code duplicated, block: B:194:0x0368 */
    /* JADX WARN: Code duplicated, block: B:195:0x036d */
    /* JADX WARN: Code duplicated, block: B:240:0x0360 */
    /* JADX WARN: Code duplicated, block: B:269:0x037e */
    /* JADX WARN: Code duplicated, block: B:272:0x037e */
    /* JADX WARN: Code duplicated, block: B:275:0x037e */
    /* JADX WARN: Code duplicated, block: B:277:0x037e */
    /* JADX WARN: Code duplicated, block: B:279:0x037e */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x0313, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    public void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        n28 n28VarD;
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        byte b;
        int i3;
        boolean z;
        hv7 hv7Var = this;
        y05 y05Var = (y05) hv7Var.x;
        y05Var.L(bArr, i + i2);
        y05Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            u28.d(y05Var);
            while (!TextUtils.isEmpty(y05Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z2 = false;
                int i4 = -1;
                int i5 = 0;
                byte b2 = -1;
                while (true) {
                    int i6 = 1;
                    if (b2 == -1) {
                        i5 = y05Var.b;
                        String strN = y05Var.n(StandardCharsets.UTF_8);
                        if (strN == null) {
                            b2 = 0;
                        } else if ("STYLE".equals(strN)) {
                            b2 = 2;
                        } else {
                            b2 = strN.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        y05Var.N(i5);
                        if (b2 == 0) {
                            aw4 aw4Var = new aw4();
                            aw4Var.x = Collections.unmodifiableList(new ArrayList(arrayList2));
                            aw4Var.y = new long[arrayList2.size() * 2];
                            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                                n28 n28Var = (n28) arrayList2.get(i7);
                                int i8 = i7 * 2;
                                long[] jArr = (long[]) aw4Var.y;
                                jArr[i8] = n28Var.b;
                                jArr[i8 + 1] = n28Var.c;
                            }
                            long[] jArr2 = (long[]) aw4Var.y;
                            long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
                            aw4Var.z = jArrCopyOf;
                            Arrays.sort(jArrCopyOf);
                            tn2.F(aw4Var, u27Var, bs0Var);
                            return;
                        }
                        if (b2 == 1) {
                            while (!TextUtils.isEmpty(y05Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str = null;
                            if (b2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    p70.s("A style block was found after the first cue.");
                                    return;
                                }
                                y05Var.n(StandardCharsets.UTF_8);
                                l28 l28Var = (l28) hv7Var.y;
                                y05 y05Var2 = l28Var.a;
                                StringBuilder sb = l28Var.b;
                                sb.setLength(0);
                                int i9 = y05Var.b;
                                while (!TextUtils.isEmpty(y05Var.n(StandardCharsets.UTF_8))) {
                                }
                                y05Var2.L(y05Var.a, y05Var.b);
                                y05Var2.N(i9);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    l28.c(y05Var2);
                                    if (y05Var2.a() >= 5 && "::cue".equals(y05Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i10 = y05Var2.b;
                                        String strB = l28.b(y05Var2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            y05Var2.N(i10);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i11 = y05Var2.b;
                                                int i12 = y05Var2.c;
                                                int i13 = z2 ? 1 : 0;
                                                while (i11 < i12 && i13 == 0) {
                                                    int i14 = i11 + 1;
                                                    i13 = ((char) y05Var2.a[i11]) == ')' ? i6 : z2 ? 1 : 0;
                                                    i11 = i14;
                                                }
                                                strTrim = y05Var2.y((i11 - 1) - y05Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(l28.b(y05Var2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(l28.b(y05Var2, sb))) {
                                        m28 m28Var = new m28();
                                        m28Var.a = "";
                                        m28Var.b = "";
                                        m28Var.c = Collections.EMPTY_SET;
                                        m28Var.d = "";
                                        m28Var.e = str;
                                        m28Var.g = z2;
                                        m28Var.i = z2;
                                        m28Var.j = i4;
                                        m28Var.k = i4;
                                        m28Var.l = i4;
                                        m28Var.m = i4;
                                        m28Var.n = i4;
                                        m28Var.p = i4;
                                        m28Var.q = z2;
                                        if (!strTrim.isEmpty()) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i4) {
                                                Matcher matcher2 = l28.c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i6);
                                                    strGroup2.getClass();
                                                    m28Var.d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z2 ? 1 : 0, iIndexOf);
                                            }
                                            String str2 = sq7.a;
                                            String[] strArrSplit = strTrim.split("\\.", i4);
                                            String str3 = strArrSplit[z2 ? 1 : 0];
                                            int iIndexOf2 = str3.indexOf(35);
                                            if (iIndexOf2 != i4) {
                                                m28Var.b = str3.substring(z2 ? 1 : 0, iIndexOf2);
                                                m28Var.a = str3.substring(iIndexOf2 + 1);
                                            } else {
                                                m28Var.b = str3;
                                            }
                                            if (strArrSplit.length > i6) {
                                                int length = strArrSplit.length;
                                                t78.g(length <= strArrSplit.length ? i6 : z2 ? 1 : 0);
                                                m28Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i6, length)));
                                            }
                                        }
                                        ?? r8 = z2 ? 1 : 0;
                                        String strB2 = str;
                                        while (r8 == 0) {
                                            int i15 = y05Var2.b;
                                            strB2 = l28.b(y05Var2, sb);
                                            ?? r15 = (strB2 == null || "}".equals(strB2)) ? i6 : z2;
                                            if (r15 == 0) {
                                                y05Var2.N(i15);
                                                l28.c(y05Var2);
                                                String strA = l28.a(y05Var2, sb);
                                                if (!strA.isEmpty() && ":".equals(l28.b(y05Var2, sb))) {
                                                    l28.c(y05Var2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (z3) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i16 = y05Var2.b;
                                                            String strB3 = l28.b(y05Var2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                y05Var2.N(i16);
                                                                z3 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                            }
                                                        }
                                                    }
                                                    if (string != null && !string.isEmpty()) {
                                                        int i17 = y05Var2.b;
                                                        String strB4 = l28.b(y05Var2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                m28Var.f = ul0.a(string, true);
                                                                m28Var.g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                m28Var.h = ul0.a(string, true);
                                                                m28Var.i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    m28Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    m28Var.p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string)) {
                                                                    z = true;
                                                                } else {
                                                                    z = true;
                                                                }
                                                                m28Var.q = z;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    m28Var.k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                m28Var.e = ml6.Q(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    m28Var.l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    m28Var.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = l28.d.matcher(ml6.Q(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b = 0;
                                                                            }
                                                                            switch (b) {
                                                                                case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 3;
                                                                                    break;
                                                                                case NotificationsService.ERROR_CODE /* 1 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    a2.f();
                                                                                    return;
                                                                            }
                                                                            String strGroup3 = matcher.group(i3);
                                                                            strGroup3.getClass();
                                                                            m28Var.o = Float.parseFloat(strGroup3);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b = 1;
                                                                            }
                                                                            switch (b) {
                                                                                case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 3;
                                                                                    break;
                                                                                case NotificationsService.ERROR_CODE /* 1 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    a2.f();
                                                                                    return;
                                                                            }
                                                                            String strGroup4 = matcher.group(i3);
                                                                            strGroup4.getClass();
                                                                            m28Var.o = Float.parseFloat(strGroup4);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b = 2;
                                                                            }
                                                                            switch (b) {
                                                                                case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 3;
                                                                                    break;
                                                                                case NotificationsService.ERROR_CODE /* 1 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    a2.f();
                                                                                    return;
                                                                            }
                                                                            String strGroup5 = matcher.group(i3);
                                                                            strGroup5.getClass();
                                                                            m28Var.o = Float.parseFloat(strGroup5);
                                                                            break;
                                                                    }
                                                                    b = -1;
                                                                    switch (b) {
                                                                        case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                            i3 = 1;
                                                                            m28Var.n = 3;
                                                                            break;
                                                                        case NotificationsService.ERROR_CODE /* 1 */:
                                                                            i3 = 1;
                                                                            m28Var.n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i3 = 1;
                                                                            m28Var.n = 1;
                                                                            break;
                                                                        default:
                                                                            a2.f();
                                                                            return;
                                                                    }
                                                                    String strGroup6 = matcher.group(i3);
                                                                    strGroup6.getClass();
                                                                    m28Var.o = Float.parseFloat(strGroup6);
                                                                } else {
                                                                    q40.I("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else if ("}".equals(strB4)) {
                                                            y05Var2.N(i17);
                                                            if ("color".equals(strA)) {
                                                                m28Var.f = ul0.a(string, true);
                                                                m28Var.g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                m28Var.h = ul0.a(string, true);
                                                                m28Var.i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    m28Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    m28Var.p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string) || string.startsWith("digits")) {
                                                                    z = true;
                                                                } else {
                                                                    z = false;
                                                                }
                                                                m28Var.q = z;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    m28Var.k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                m28Var.e = ml6.Q(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    m28Var.l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    m28Var.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = l28.d.matcher(ml6.Q(string));
                                                                if (matcher.matches()) {
                                                                    q40.I("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b = 0;
                                                                            }
                                                                            switch (b) {
                                                                                case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 3;
                                                                                    break;
                                                                                case NotificationsService.ERROR_CODE /* 1 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    a2.f();
                                                                                    return;
                                                                            }
                                                                            String strGroup7 = matcher.group(i3);
                                                                            strGroup7.getClass();
                                                                            m28Var.o = Float.parseFloat(strGroup7);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b = 1;
                                                                            }
                                                                            switch (b) {
                                                                                case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 3;
                                                                                    break;
                                                                                case NotificationsService.ERROR_CODE /* 1 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    a2.f();
                                                                                    return;
                                                                            }
                                                                            String strGroup8 = matcher.group(i3);
                                                                            strGroup8.getClass();
                                                                            m28Var.o = Float.parseFloat(strGroup8);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b = 2;
                                                                            }
                                                                            switch (b) {
                                                                                case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 3;
                                                                                    break;
                                                                                case NotificationsService.ERROR_CODE /* 1 */:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    m28Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    a2.f();
                                                                                    return;
                                                                            }
                                                                            String strGroup9 = matcher.group(i3);
                                                                            strGroup9.getClass();
                                                                            m28Var.o = Float.parseFloat(strGroup9);
                                                                            break;
                                                                    }
                                                                    b = -1;
                                                                    switch (b) {
                                                                        case NotificationsService.SUCCESS_CODE /* 0 */:
                                                                            i3 = 1;
                                                                            m28Var.n = 3;
                                                                            break;
                                                                        case NotificationsService.ERROR_CODE /* 1 */:
                                                                            i3 = 1;
                                                                            m28Var.n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i3 = 1;
                                                                            m28Var.n = 1;
                                                                            break;
                                                                        default:
                                                                            a2.f();
                                                                            return;
                                                                    }
                                                                    String strGroup10 = matcher.group(i3);
                                                                    strGroup10.getClass();
                                                                    m28Var.o = Float.parseFloat(strGroup10);
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            r8 = r15;
                                            z2 = false;
                                            i6 = 1;
                                        }
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(m28Var);
                                        }
                                        z2 = false;
                                        i4 = -1;
                                        str = null;
                                        i6 = 1;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b2 == 3) {
                                Pattern pattern = s28.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String strN2 = y05Var.n(charset);
                                if (strN2 == null) {
                                    n28VarD = null;
                                } else {
                                    Pattern pattern2 = s28.a;
                                    Matcher matcher3 = pattern2.matcher(strN2);
                                    if (matcher3.matches()) {
                                        n28VarD = s28.d(null, matcher3, y05Var, arrayList);
                                    } else {
                                        n28VarD = null;
                                        String strN3 = y05Var.n(charset);
                                        if (strN3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strN3);
                                            if (matcher4.matches()) {
                                                n28VarD = s28.d(strN2.trim(), matcher4, y05Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (n28VarD != null) {
                                    arrayList2.add(n28VarD);
                                }
                            }
                            hv7Var = this;
                        }
                    }
                }
            }
        } catch (b15 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public int g() {
        return 1;
    }

    public fk6 n(vb8 vb8Var) {
        fk6 fk6VarX = ((fk6) this.x).X();
        String str = (String) this.y;
        fk6VarX.a0(str, vb8Var);
        ((HashMap) fk6VarX.A).put(str, Boolean.TRUE);
        return fk6VarX;
    }

    public /* synthetic */ hv7(Object obj, String str) {
        this.x = obj;
        this.y = str;
    }

    public hv7(Handler handler, rx1 rx1Var) {
        if (rx1Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.x = handler;
        this.y = rx1Var;
    }
}
