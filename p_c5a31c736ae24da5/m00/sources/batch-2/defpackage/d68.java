package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.RemoteException;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Base64;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import expo.modules.appmetrics.memory.MemoryUsageSnapshot;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d68 implements n10, u72, oq1, jb0, e46, xq4, n12 {
    public static final vx4 A = new vx4();
    public static final ux4 B = new ux4();
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public d68(int i) {
        this.x = i;
        switch (i) {
            case 3:
                this.y = new Rect();
                this.z = new Rect();
                break;
            case 8:
                this.y = new WeakReference(null);
                this.z = new WeakReference(null);
                break;
            case 11:
                this.y = new LinkedList();
                break;
            case 16:
                this.y = new HashMap();
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                this.y = new AtomicReference();
                this.z = new ok(0);
                break;
            default:
                this.y = new gi4();
                this.z = new ol6();
                z(B);
                break;
        }
    }

    public static void j(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 0 || cCharAt > 127) {
                throw new z05(String.format("Invalid character in field line at position %d: '%c' (0x%04x) (input: %s)", Integer.valueOf(i), Character.valueOf(cCharAt), Integer.valueOf(cCharAt), str), null);
            }
        }
    }

    public static String r(char c) {
        String str;
        if (c == '\t') {
            str = "HTAB";
        } else {
            str = "'" + c + "'";
        }
        return String.format("%s (\\u%04x)", str, Integer.valueOf(c));
    }

    public void A(ReactContext reactContext) {
        fa2 fa2Var = (fa2) this.y;
        if (reactContext != null) {
            int iOrdinal = ((LifecycleState) this.z).ordinal();
            if (iOrdinal == 1) {
                fa2Var.i("ReactContext.onHostDestroy()", null);
                reactContext.onHostDestroy();
            } else if (iOrdinal == 2) {
                fa2Var.i("ReactContext.onHostPause()", null);
                reactContext.onHostPause();
                fa2Var.i("ReactContext.onHostDestroy()", null);
                reactContext.onHostDestroy();
            }
        }
        this.z = LifecycleState.x;
    }

    public void B(int i, int i2) {
        int[] iArr = (int[]) this.y;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        n(i3);
        int[] iArr2 = (int[]) this.y;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.y, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.z;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jy6 jy6Var = (jy6) ((ArrayList) this.z).get(size);
            int i4 = jy6Var.x;
            if (i4 >= i) {
                jy6Var.x = i4 + i2;
            }
        }
    }

    public void C(int i, int i2) {
        int[] iArr = (int[]) this.y;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        n(i3);
        int[] iArr2 = (int[]) this.y;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.y;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.z;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jy6 jy6Var = (jy6) ((ArrayList) this.z).get(size);
            int i4 = jy6Var.x;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.z).remove(size);
                } else {
                    jy6Var.x = i4 - i2;
                }
            }
        }
    }

    public void D(int i) {
        mr8 mr8Var = (mr8) this.z;
        xc0 xc0Var = (xc0) this.y;
        if (xc0Var.t() instanceof mp4) {
            if (i == 0) {
                try {
                    xc0Var.resumeWith(String.valueOf(mr8Var.b().a.getString("install_referrer")));
                } catch (RemoteException e) {
                    xc0Var.resumeWith(new z46(new mj("ERR_APPLICATION_INSTALL_REFERRER_REMOTE_EXCEPTION", "RemoteException getting install referrer information. This may happen if the process hosting the remote object is no longer available.", e)));
                }
            } else if (i != 2) {
                xc0Var.resumeWith(new z46(new lj(pa3.g(i, "General error retrieving the install referrer: response code "), null)));
            } else {
                xc0Var.resumeWith(new z46(new oj("The current Play Store app doesn't provide the installation referrer API, or the Play Store may not be installed.", null)));
            }
            mr8Var.a = 3;
            if (((s53) mr8Var.d) != null) {
                a51.p("Unbinding from service.");
                ((Context) mr8Var.b).unbindService((s53) mr8Var.d);
                mr8Var.d = null;
            }
            mr8Var.c = null;
        }
    }

    public j18 E() {
        Object m30Var;
        Object c53Var;
        CharBuffer charBuffer = (CharBuffer) this.y;
        while (charBuffer.hasRemaining() && charBuffer.charAt(0) == ' ') {
            g();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = false;
        while (charBuffer.hasRemaining() && !z) {
            String strX = x();
            if (F() == '=') {
                g();
                if (F() != '(') {
                    m30Var = w().c(y());
                } else {
                    if (t() != '(') {
                        throw m("Inner List must start with '(': " + ((Object) charBuffer));
                    }
                    ArrayList arrayList = new ArrayList();
                    boolean z2 = false;
                    while (charBuffer.hasRemaining() && !z2) {
                        while (charBuffer.hasRemaining() && charBuffer.charAt(0) == ' ') {
                            g();
                        }
                        if (F() == ')') {
                            g();
                            z2 = true;
                        } else {
                            arrayList.add(w().c(y()));
                            char cF = F();
                            if (cF == 65535) {
                                throw m("Missing data in Inner List");
                            }
                            if (cF != ' ' && cF != ')') {
                                throw m("Expected SP or ')' in Inner List, got: ".concat(r(cF)));
                            }
                        }
                    }
                    if (!z2) {
                        throw m("Inner List must end with ')': " + ((Object) charBuffer));
                    }
                    t05 t05VarY = y();
                    c53 c53Var2 = new c53(arrayList, t05.y);
                    m30Var = c53Var2;
                    if (!t05VarY.x.isEmpty()) {
                        c53Var = new c53(c53Var2.x, t05VarY);
                        m30Var = c53Var;
                    }
                }
            } else {
                m30 m30Var2 = m30.z;
                t05 t05VarY2 = y();
                m30Var2.getClass();
                c53Var = m30Var2;
                if (t05VarY2.x.isEmpty()) {
                    m30Var = c53Var;
                } else {
                    m30Var = new m30(m30Var2.x, t05VarY2);
                }
            }
            linkedHashMap.put(strX, m30Var);
            while (charBuffer.hasRemaining() && " \t".indexOf(charBuffer.charAt(0)) >= 0) {
                g();
            }
            if (charBuffer.hasRemaining()) {
                char c = charBuffer.get();
                if (c != ',') {
                    i();
                    throw m("Expected COMMA in Dictionary, found: ".concat(r(c)));
                }
                while (charBuffer.hasRemaining() && " \t".indexOf(charBuffer.charAt(0)) >= 0) {
                    g();
                }
                if (!charBuffer.hasRemaining()) {
                    throw m("Found trailing COMMA in Dictionary");
                }
            } else {
                z = true;
            }
        }
        j18 j18Var = new j18(linkedHashMap);
        while (charBuffer.hasRemaining() && charBuffer.charAt(0) == ' ') {
            g();
        }
        if (!charBuffer.hasRemaining()) {
            return j18Var;
        }
        charBuffer.position();
        throw m("Extra characters in string parsed as Dictionary");
    }

    public char F() {
        CharBuffer charBuffer = (CharBuffer) this.y;
        if (charBuffer.hasRemaining()) {
            return charBuffer.charAt(0);
        }
        return (char) 65535;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    public Object G(String str, tt0 tt0Var) {
        va4 va4Var;
        if (tt0Var instanceof va4) {
            va4Var = (va4) tt0Var;
            int i = va4Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                va4Var.A = i - Integer.MIN_VALUE;
            } else {
                va4Var = new va4(this, tt0Var);
            }
        } else {
            va4Var = new va4(this, tt0Var);
        }
        Object obj = va4Var.y;
        int i2 = va4Var.A;
        if (i2 != 0) {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MemoryUsageSnapshot memoryUsageSnapshot = va4Var.x;
            tn2.C(obj);
            return memoryUsageSnapshot;
        }
        tn2.C(obj);
        Object systemService = ((ReactApplicationContext) this.y).getSystemService("activity");
        systemService.getClass();
        ((ActivityManager) systemService).getMemoryInfo(new ActivityManager.MemoryInfo());
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        Runtime runtime = Runtime.getRuntime();
        MemoryUsageSnapshot memoryUsageSnapshot2 = new MemoryUsageSnapshot(((long) memoryInfo.getTotalPss()) * 1024, runtime.freeMemory(), runtime.totalMemory() - runtime.freeMemory());
        if (str != null) {
            List<zd4> metrics = memoryUsageSnapshot2.toMetrics(str);
            sk6 sk6Var = (sk6) this.z;
            va4Var.x = memoryUsageSnapshot2;
            va4Var.A = 1;
            Object objA = sk6Var.a(metrics, str, va4Var);
            ov0 ov0Var = ov0.x;
            if (objA == ov0Var) {
                return ov0Var;
            }
        }
        return memoryUsageSnapshot2;
    }

    public pd7 H(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.y;
            if (i2 >= iArr.length) {
                q40.l("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new ii1();
            }
            if (i == iArr[i2]) {
                return ((rc6[]) this.z)[i2];
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void I(es0 es0Var) {
        boolean zL;
        WeakReference weakReference = (WeakReference) this.y;
        weakReference.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            zL = l24.l(weakReference, (FrameLayout) es0Var);
        } else {
            Object obj = weakReference.get();
            zL = obj != null && obj == es0Var;
        }
        if (zL) {
            ((WeakReference) this.y).clear();
        }
    }

    public void J(int i, z40 z40Var) throws IOException {
        Iterator it = (Iterator) this.y;
        while (true) {
            Map.Entry entry = (Map.Entry) this.z;
            if (entry == null || ((vl2) entry.getKey()).x >= i) {
                return;
            }
            vl2 vl2Var = (vl2) ((Map.Entry) this.z).getKey();
            Object value = ((Map.Entry) this.z).getValue();
            o32 o32Var = o32.c;
            a58 a58Var = vl2Var.y;
            int i2 = vl2Var.x;
            if (vl2Var.z) {
                for (Object obj : (List) value) {
                    if (a58Var == a58.B) {
                        z40Var.e0(i2, 3);
                        ((s3) obj).f(z40Var);
                        z40Var.e0(i2, 4);
                    } else {
                        z40Var.e0(i2, a58Var.y);
                        o32.k(z40Var, a58Var, obj);
                    }
                }
            } else if (a58Var == a58.B) {
                z40Var.e0(i2, 3);
                ((s3) value).f(z40Var);
                z40Var.e0(i2, 4);
            } else {
                z40Var.e0(i2, a58Var.y);
                o32.k(z40Var, a58Var, value);
            }
            if (it.hasNext()) {
                this.z = (Map.Entry) it.next();
            } else {
                this.z = null;
            }
        }
    }

    @Override // defpackage.oq1
    public Object a() {
        return (mm7) this.y;
    }

    @Override // defpackage.n10
    public et3 b(Uri uri) {
        Uri uri2;
        t58 t58Var = (t58) this.z;
        if (t58Var == null || (uri2 = (Uri) t58Var.z) == null || !uri2.equals(uri)) {
            et3 et3VarB = ((y21) this.y).b(uri);
            this.z = new t58(uri, et3VarB);
            return et3VarB;
        }
        et3 et3Var = (et3) ((t58) this.z).A;
        et3Var.getClass();
        return et3Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003d */
    /* JADX WARN: Code duplicated, block: B:33:0x004d */
    public void c(Object obj) {
        boolean z;
        z98 z98Var;
        ja0 ja0Var;
        r57 r57Var;
        g04 g04Var = (g04) this.z;
        tv0 tv0Var = (tv0) this.y;
        synchronized (g04Var) {
            synchronized (g04Var) {
                z = false;
                q58.w(tv0Var.c > 0);
                tv0Var.c--;
            }
            s71.w(g04Var.i(tv0Var));
            if (!z) {
                tv0Var = null;
            }
            if (tv0Var != null && (z98Var = tv0Var.e) != null) {
                ja0Var = (ja0) tv0Var.a;
                r57Var = (r57) z98Var.y;
                synchronized (r57Var) {
                    ((LinkedHashSet) r57Var.B).add(ja0Var);
                }
            }
            g04Var.g();
            g04Var.e();
        }
        synchronized (g04Var) {
            try {
                if (!tv0Var.d && tv0Var.c == 0) {
                    g04Var.x.R(tv0Var.a, tv0Var);
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s71.w(g04Var.i(tv0Var));
        if (!z) {
            tv0Var = null;
        }
        if (tv0Var != null) {
            ja0Var = (ja0) tv0Var.a;
            r57Var = (r57) z98Var.y;
            synchronized (r57Var) {
                ((LinkedHashSet) r57Var.B).add(ja0Var);
            }
        }
        g04Var.g();
        g04Var.e();
    }

    public void d(File file) {
        be1 be1VarO = hb.o((hb) this.z, file);
        if (be1VarO == null || ((String) be1VarO.y) != ".cnt") {
            return;
        }
        ((ArrayList) this.y).add(new c81(file, (String) be1VarO.z));
    }

    public void g() {
        CharBuffer charBuffer = (CharBuffer) this.y;
        charBuffer.position(charBuffer.position() + 1);
    }

    public Object get() {
        ck4 ck4Var = new ck4(11);
        ck4 ck4Var2 = new ck4(10);
        Object obj = ((Provider) this.y).get();
        Provider provider = (Provider) this.z;
        return new b86(ck4Var, ck4Var2, yt.f, (wd6) obj, provider);
    }

    @Override // defpackage.oq1
    public boolean h(CharSequence charSequence, int i, int i2, dj7 dj7Var) {
        if ((dj7Var.c & 4) > 0) {
            return true;
        }
        if (((mm7) this.y) == null) {
            this.y = new mm7(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((o71) this.z).getClass();
        ((mm7) this.y).setSpan(new ej7(dj7Var), i, i2, 33);
        return true;
    }

    public void i() {
        CharBuffer charBuffer = (CharBuffer) this.y;
        charBuffer.position(charBuffer.position() - 1);
    }

    @Override // defpackage.n10
    public et3 k(d64 d64Var) {
        Uri uri;
        byte[] bArr;
        t58 t58Var = (t58) this.z;
        if (t58Var != null && (((uri = (Uri) t58Var.z) != null && uri.equals(d64Var.m)) || ((bArr = (byte[]) t58Var.y) != null && Arrays.equals(bArr, d64Var.k)))) {
            et3 et3Var = (et3) ((t58) this.z).A;
            et3Var.getClass();
            return et3Var;
        }
        et3 et3VarK = ((y21) this.y).k(d64Var);
        if (et3VarK == null) {
            return null;
        }
        this.z = new t58(d64Var, et3VarK);
        return et3VarK;
    }

    public void l() {
        switch (this.x) {
            case 14:
                this.y = null;
                this.z = null;
                break;
            default:
                int[] iArr = (int[]) this.y;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                this.z = null;
                break;
        }
    }

    public z05 m(String str) {
        CharBuffer charBuffer = (CharBuffer) this.y;
        z05.a(charBuffer);
        charBuffer.position();
        return new z05(str, null);
    }

    public void n(int i) {
        int[] iArr = (int[]) this.y;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.y = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.y = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.y;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    @Override // defpackage.n10
    public et3 o(byte[] bArr) {
        byte[] bArr2;
        t58 t58Var = (t58) this.z;
        if (t58Var == null || (bArr2 = (byte[]) t58Var.y) == null || !Arrays.equals(bArr2, bArr)) {
            et3 et3VarO = ((y21) this.y).o(bArr);
            this.z = new t58(bArr, et3VarO);
            return et3VarO;
        }
        et3 et3Var = (et3) ((t58) this.z).A;
        et3Var.getClass();
        return et3Var;
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        if (((qv5) ya0Var).M) {
            ((cd5) this.y).resolve(null);
            return;
        }
        String str = o62.a;
        Log.e(str, String.valueOf(iOException.getMessage()));
        ((cd5) this.y).reject(str, iOException.getMessage(), iOException);
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        Bundle bundle = new Bundle();
        o46 o46Var = m46Var.D;
        n62 n62Var = (n62) this.z;
        bundle.putString("body", o46Var != null ? o46Var.G() : null);
        bundle.putInt("status", m46Var.A);
        bundle.putBundle("headers", n62.g(n62Var, m46Var.C));
        m46Var.close();
        ((cd5) this.y).resolve(bundle);
    }

    public void p(cs0 cs0Var) {
        Object obj = this.z;
        if (obj != null) {
            cs0Var.apply(obj);
        } else {
            ((LinkedList) this.y).add(cs0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047 */
    /* JADX WARN: Code duplicated, block: B:26:0x0048 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    public ViewGroup q(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ViewGroup viewGroupA;
        viewGroup.getClass();
        ViewGroup viewGroup3 = (ViewGroup) ((WeakReference) this.z).get();
        if (viewGroup3 != null) {
            return viewGroup3;
        }
        es0 es0Var = (es0) ((WeakReference) this.y).get();
        if (es0Var != null && (viewGroupA = es0Var.a()) != null) {
            return viewGroupA;
        }
        while (viewGroup != 0) {
            if (!(viewGroup instanceof ScrollView) && !(viewGroup instanceof NestedScrollView)) {
                if (!(viewGroup instanceof ViewGroup)) {
                    break;
                }
                ViewGroup viewGroup4 = (ViewGroup) viewGroup;
                if (viewGroup4.getChildCount() == 0) {
                    break;
                }
                viewGroup = viewGroup4.getChildAt(0);
            } else {
                viewGroup2 = (ViewGroup) viewGroup;
                if (viewGroup2 != null) {
                    return viewGroup2;
                }
                return null;
            }
        }
        viewGroup2 = null;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        return null;
    }

    public void s(String str, String str2, Function1 function1) {
        LinkedHashMap linkedHashMap = ((bi0) this.z).a;
        hp6 hp6Var = new hp6(this, str, str2);
        function1.invoke(hp6Var);
        String str3 = (String) this.y;
        ArrayList arrayList = hp6Var.b;
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).x);
        }
        String strI = (String) hp6Var.c.x;
        strI.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('(');
        sb.append(gl0.H0(arrayList2, "", null, null, di3.W, 30));
        sb.append(')');
        if (strI.length() > 1) {
            strI = d37.i(';', "L", strI);
        }
        sb.append(strI);
        String str4 = str3 + '.' + sb.toString();
        ph7 ph7Var = (ph7) hp6Var.c.y;
        ArrayList arrayList3 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((ph7) ((Pair) it2.next()).y);
        }
        linkedHashMap.put(str4, new r95(ph7Var, arrayList3, hp6Var.a));
    }

    public char t() {
        CharBuffer charBuffer = (CharBuffer) this.y;
        if (charBuffer.hasRemaining()) {
            return charBuffer.get();
        }
        return (char) 65535;
    }

    public synchronized Map u() {
        try {
            if (((Map) this.z) == null) {
                this.z = Collections.unmodifiableMap(new HashMap((HashMap) this.y));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.z;
    }

    public ArrayList v(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.y;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            ArrayList arrayList = new ArrayList(cursorZ.getCount());
            while (cursorZ.moveToNext()) {
                arrayList.add(cursorZ.isNull(0) ? null : cursorZ.getString(0));
            }
            return arrayList;
        } finally {
            cursorZ.close();
            i66VarC.p();
        }
    }

    public y83 w() {
        int i;
        CharBuffer charBuffer = (CharBuffer) this.y;
        if (!charBuffer.hasRemaining()) {
            throw m("Empty string found when parsing Bare Item");
        }
        char cF = F();
        boolean z = false;
        if (vj8.q(cF) || cF == '-') {
            StringBuilder sb = new StringBuilder(20);
            if (charBuffer.hasRemaining() && charBuffer.charAt(0) == '-') {
                g();
                i = -1;
            } else {
                i = 1;
            }
            if (!charBuffer.hasRemaining() || "0123456789".indexOf(charBuffer.charAt(0)) < 0) {
                throw m("Illegal start for Integer or Decimal: '" + ((Object) charBuffer) + "'");
            }
            boolean z2 = false;
            while (charBuffer.hasRemaining() && !z) {
                char cF2 = F();
                if (vj8.q(cF2)) {
                    sb.append(cF2);
                    g();
                } else if (z2 || cF2 != '.') {
                    z = true;
                } else {
                    if (sb.length() > 12) {
                        throw m("Illegal position for decimal point in Decimal after '" + ((Object) sb) + "'");
                    }
                    sb.append(cF2);
                    g();
                    z2 = true;
                }
                if (sb.length() > (z2 ? 16 : 15)) {
                    i();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(z2 ? "Decimal" : "Integer");
                    sb2.append(" too long: ");
                    sb2.append(sb.length());
                    sb2.append(" characters");
                    throw m(sb2.toString());
                }
            }
            if (!z2) {
                return new p63(((long) i) * Long.parseLong(sb.toString()), t05.y);
            }
            int iIndexOf = sb.indexOf(".");
            int length = (sb.length() - iIndexOf) - 1;
            if (length < 1) {
                i();
                throw m("Decimal must not end in '.'");
            }
            if (length == 1) {
                sb.append("00");
            } else if (length == 2) {
                sb.append("0");
            } else if (length > 3) {
                i();
                throw m("Maximum number of fractional digits is 3, found: " + length + ", in: " + ((Object) sb));
            }
            sb.deleteCharAt(iIndexOf);
            return new e51(((long) i) * Long.parseLong(sb.toString()), t05.y);
        }
        if (cF == '\"') {
            if (t() != '\"') {
                throw m("String must start with double quote: '" + ((Object) charBuffer) + "'");
            }
            StringBuilder sb3 = new StringBuilder(charBuffer.length());
            while (charBuffer.hasRemaining()) {
                if (((List) this.z).contains(Integer.valueOf(charBuffer.position()))) {
                    throw m("String crosses field line boundary at position " + charBuffer.position());
                }
                char c = charBuffer.get();
                if (c == '\\') {
                    char cT = t();
                    if (cT == 65535) {
                        throw m("Incomplete escape sequence at position " + charBuffer.position());
                    }
                    if (cT != '\"' && cT != '\\') {
                        i();
                        throw m("Invalid escape sequence character '" + cT + "' at position " + charBuffer.position());
                    }
                    sb3.append(cT);
                } else {
                    if (c == '\"') {
                        return c17.b(sb3.toString());
                    }
                    if (c < ' ' || c >= 127) {
                        throw m("Invalid character in String at position " + charBuffer.position());
                    }
                    sb3.append(c);
                }
            }
            throw m("Closing DQUOTE missing");
        }
        if (cF == '?') {
            char cT2 = t();
            if (cT2 == 65535) {
                throw m("Missing data in Boolean");
            }
            if (cT2 != '?') {
                i();
                throw m(String.format("Boolean must start with question mark, got '%c'", Character.valueOf(cT2)));
            }
            char cT3 = t();
            if (cT3 == 65535) {
                throw m("Missing data in Boolean");
            }
            if (cT3 == '0' || cT3 == '1') {
                return cT3 == '1' ? m30.z : m30.A;
            }
            i();
            throw m(String.format("Expected '0' or '1' in Boolean, found '%c'", Character.valueOf(cT3)));
        }
        if (cF == '*' || vj8.p(cF)) {
            char cT4 = t();
            if (cT4 != '*' && !vj8.p(cT4)) {
                throw m("Token must start with ALPHA or *: '" + ((Object) charBuffer) + "'");
            }
            StringBuilder sb4 = new StringBuilder(charBuffer.length());
            sb4.append(cT4);
            while (charBuffer.hasRemaining() && !z) {
                char cF3 = F();
                if (cF3 <= ' ' || cF3 >= 127 || "\"(),;<=>?@[\\]{}".indexOf(cF3) >= 0) {
                    z = true;
                } else {
                    g();
                    sb4.append(cF3);
                }
            }
            return new l80(sb4.toString(), t05.y);
        }
        if (cF != ':') {
            throw m("Unexpected start character in Bare Item: ".concat(r(cF)));
        }
        if (t() != ':') {
            throw m("Byte Sequence must start with colon: " + ((Object) charBuffer));
        }
        StringBuilder sb5 = new StringBuilder(charBuffer.length());
        boolean z3 = false;
        while (charBuffer.hasRemaining() && !z3) {
            char c2 = charBuffer.get();
            if (c2 == ':') {
                z3 = true;
            } else {
                if (!vj8.p(c2) && !vj8.q(c2) && c2 != '+' && c2 != '/' && c2 != '=') {
                    throw m("Invalid Byte Sequence Character '" + c2 + "' at position " + charBuffer.position());
                }
                sb5.append(c2);
            }
        }
        if (!z3) {
            throw m("Byte Sequence must end with COLON: '" + ((Object) sb5) + "'");
        }
        try {
            return new l80(Base64.decode(sb5.toString(), 0), t05.y);
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            z05.a(charBuffer);
            charBuffer.position();
            throw new z05(message, e);
        }
    }

    public String x() {
        char cT = t();
        if (cT == 65535) {
            throw m("Missing data in Key");
        }
        if (cT != '*' && !vj8.s(cT)) {
            i();
            throw m("Key must start with LCALPHA or '*': ".concat(r(cT)));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(cT);
        boolean z = false;
        while (((CharBuffer) this.y).hasRemaining() && !z) {
            char cF = F();
            if (vj8.s(cF) || vj8.q(cF) || cF == '_' || cF == '-' || cF == '.' || cF == '*') {
                sb.append(cF);
                g();
            } else {
                z = true;
            }
        }
        return sb.toString();
    }

    public t05 y() {
        CharBuffer charBuffer = (CharBuffer) this.y;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = false;
        while (charBuffer.hasRemaining() && !z) {
            if (F() != ';') {
                z = true;
            } else {
                g();
                while (charBuffer.hasRemaining() && charBuffer.charAt(0) == ' ') {
                    g();
                }
                String strX = x();
                y83 y83VarW = m30.z;
                if (F() == '=') {
                    g();
                    y83VarW = w();
                }
                linkedHashMap.put(strX, y83VarW);
            }
        }
        return new t05(linkedHashMap);
    }

    public void z(ua1 ua1Var) {
        ol6 ol6Var = (ol6) this.z;
        ((gi4) this.y).g(ua1Var);
        if (ua1Var instanceof vx4) {
            ol6Var.i((vx4) ua1Var);
        } else if (ua1Var instanceof tx4) {
            ol6Var.j(((tx4) ua1Var).h);
        }
    }

    public void e(File file) {
    }

    public void f(File file) {
    }

    public /* synthetic */ d68(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public /* synthetic */ d68(Object obj, Object obj2, int i, boolean z) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    public d68(fa2 fa2Var) {
        this.x = 26;
        this.y = fa2Var;
        this.z = LifecycleState.x;
    }

    public d68(ph4 ph4Var) {
        this.x = 19;
        this.y = new HashMap();
        this.z = ph4Var;
    }

    public d68(WorkDatabase_Impl workDatabase_Impl) {
        this.x = 0;
        this.y = workDatabase_Impl;
        this.z = new ae1(workDatabase_Impl, false, 6);
        new a68(workDatabase_Impl, 3);
    }

    public d68(List list) {
        this.x = 7;
        this.y = list;
        this.z = new z47(new jd(8, this));
    }

    public d68(String str) {
        this.x = 25;
        Objects.requireNonNull(str, "input must not be null");
        List<String> listSingletonList = Collections.singletonList(str);
        List arrayList = Collections.EMPTY_LIST;
        Objects.requireNonNull(listSingletonList, "fieldLines must not be null");
        String str2 = null;
        StringBuilder sbM = null;
        for (String str3 : listSingletonList) {
            if (str2 == null) {
                j(str3);
                str2 = str3;
            } else {
                sbM = sbM == null ? bv0.m(str2) : sbM;
                arrayList = arrayList.size() == 0 ? new ArrayList() : arrayList;
                arrayList.add(Integer.valueOf(sbM.length()));
                sbM.append(",");
                j(str3);
                sbM.append(str3);
            }
        }
        if (str2 == null && sbM == null) {
            throw new z05("Empty input", null);
        }
        this.y = CharBuffer.wrap(sbM != null ? sbM : str2);
        this.z = arrayList;
    }

    public /* synthetic */ d68(int i, boolean z) {
        this.x = i;
    }

    public d68(y21 y21Var) {
        this.x = 6;
        this.y = y21Var;
    }

    public d68(Map map) {
        this.x = 24;
        this.y = map;
        this.z = new iw3("Java nullability annotation states").c(new c1(28, this));
    }

    public d68(hb hbVar) {
        this.x = 10;
        this.z = hbVar;
        this.y = new ArrayList();
    }

    public d68(fc fcVar) {
        this.x = 2;
        this.z = fcVar;
    }

    public d68(g06 g06Var, int[] iArr) {
        this.x = 23;
        this.y = e33.k(g06Var);
        this.z = iArr;
    }

    public d68(ul2 ul2Var) {
        this.x = 15;
        o32 o32Var = ul2Var.x;
        o32Var.getClass();
        Iterator it = ((ik) o32Var.a.entrySet()).iterator();
        this.y = it;
        if (it.hasNext()) {
            this.z = (Map.Entry) it.next();
        }
    }
}
