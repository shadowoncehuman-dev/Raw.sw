package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.ContentInfo;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.testranker.android.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import javax.inject.Provider;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class pm4 implements yg, qs0, gu3, lh0, wo7, n12, jv4, i7, zt0, jb0, ib0, kk2, dd5 {
    public static final int[] z = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
    public final /* synthetic */ int x;
    public final Object y;

    public pm4(int i) {
        this.x = i;
        switch (i) {
            case 5:
                this.y = new CopyOnWriteArrayList();
                break;
            case 7:
                TimeUnit.MINUTES.getClass();
                this.y = new qp1(e87.h);
                break;
            case 22:
                this.y = new af4(500L);
                break;
            default:
                this.y = new b40(4);
                break;
        }
    }

    @Override // defpackage.ib0
    public void D(xa0 xa0Var, l46 l46Var) {
        boolean zI = l46Var.a.i();
        xc0 xc0Var = (xc0) this.y;
        if (zI) {
            xc0Var.resumeWith(l46Var.b);
        } else {
            xc0Var.resumeWith(new z46(new bv2(l46Var)));
        }
    }

    @Override // defpackage.ib0
    public void P(xa0 xa0Var, Throwable th) {
        ((xc0) this.y).resumeWith(new z46(th));
    }

    @Override // defpackage.jv4
    public void T(Object obj) {
        Integer num = (Integer) obj;
        f92 f92Var = (f92) this.y;
        Handler handler = f92Var.J0;
        c7 c7Var = f92Var.K0;
        handler.removeCallbacks(c7Var);
        int iIntValue = num.intValue();
        if (f92Var.O0 != null) {
            int i = f92Var.L0.w;
            Context contextQ = f92Var.q();
            Drawable drawable = null;
            if (contextQ == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i == 0 && iIntValue == 1) {
                    drawable = contextQ.getDrawable(i2);
                } else {
                    if (i == 1 && iIntValue == 2) {
                        i2 = 2131231134;
                    } else if ((i == 2 && iIntValue == 1) || (i == 1 && iIntValue == 3)) {
                    }
                    drawable = contextQ.getDrawable(i2);
                }
            }
            if (drawable != null) {
                f92Var.O0.setImageDrawable(drawable);
                if ((i != 0 || iIntValue != 1) && ((i == 1 && iIntValue == 2) || (i == 2 && iIntValue == 1))) {
                    d92.a(drawable);
                }
                f92Var.L0.w = iIntValue;
            }
        }
        int iIntValue2 = num.intValue();
        TextView textView = f92Var.P0;
        if (textView != null) {
            textView.setTextColor(iIntValue2 == 2 ? f92Var.M0 : f92Var.N0);
        }
        handler.postDelayed(c7Var, 2000L);
    }

    @Override // defpackage.qs0
    public void a(Uri uri) {
        ym.u((ContentInfo.Builder) this.y, uri);
    }

    @Override // defpackage.kk2
    public Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        v14 v14Var = (v14) this.y;
        v14Var.getClass();
        entry.getClass();
        return new t14(entry, v14Var);
    }

    @Override // defpackage.qs0
    public void b(int i) {
        ym.t((ContentInfo.Builder) this.y, i);
    }

    @Override // defpackage.qs0
    public ts0 build() {
        return new ts0(new rr5(ym.l((ContentInfo.Builder) this.y)));
    }

    @Override // defpackage.gu3
    public void e(iu3 iu3Var, long j, long j2, boolean z2) {
        ((y11) this.y).A((d15) iu3Var, j, j2);
    }

    @Override // defpackage.dd5
    public void f(Bundle bundle) {
        ((cd5) this.y).resolve(bundle);
    }

    @Override // javax.inject.Provider
    public Object get() {
        String packageName = ((Context) ((Provider) this.y).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        of7.p("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // defpackage.wo7
    public Object getContext() {
        fy2 fy2VarK = eo7.k();
        nr1 nr1Var = fy2VarK instanceof nr1 ? (nr1) fy2VarK : null;
        if (nr1Var == null) {
            return null;
        }
        xo7 xo7Var = nr1Var.h.f;
        z47 z47Var = xo7.r;
        boolean z2 = xo7Var.b;
        boolean z3 = xo7Var.c;
        boolean z4 = xo7Var.d;
        boolean z5 = xo7Var.e;
        boolean z6 = xo7Var.f;
        int i = xo7Var.g;
        JSONObject jSONObject = xo7Var.h;
        LinkedHashMap linkedHashMapB = jSONObject != null ? bj4.b(jSONObject) : null;
        JSONObject jSONObject2 = xo7Var.i;
        LinkedHashMap linkedHashMapB2 = jSONObject2 != null ? bj4.b(jSONObject2) : null;
        yo7 yo7Var = xo7Var.j;
        po7 po7Var = yo7Var != null ? new po7(yo7Var.a) : null;
        zo7 zo7Var = xo7Var.k;
        Map mapP = zo7Var != null ? bv0.p("message", zo7Var.a) : null;
        zo7 zo7Var2 = xo7Var.l;
        return new qo7(z2, z3, z4, z5, z6, i, linkedHashMapB, linkedHashMapB2, po7Var, mapP, zo7Var2 != null ? bv0.p("message", zo7Var2.a) : null, xo7Var.m, xo7Var.n, xo7Var.o, xo7Var.p, xo7Var.q);
    }

    @Override // defpackage.i7
    public void h(Object obj) {
        h7 h7Var = (h7) obj;
        kg2 kg2Var = (kg2) this.y;
        gg2 gg2Var = (gg2) kg2Var.F.pollLast();
        if (gg2Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = gg2Var.x;
        int i = gg2Var.y;
        uf2 uf2VarY = kg2Var.c.y(str);
        if (uf2VarY != null) {
            uf2VarY.A(i, h7Var.x, h7Var.y);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    public Object i(Object obj) {
        o46 o46Var = (o46) obj;
        re3 re3Var = new re3(o46Var.p());
        re3Var.y = false;
        try {
            Object objA = ((rg7) this.y).a(re3Var);
            if (re3Var.o0() != 10) {
                throw new wd3("JSON document was not fully consumed.");
            }
            o46Var.close();
            return objA;
        } catch (Throwable th) {
            o46Var.close();
            throw th;
        }
    }

    @Override // defpackage.gu3
    public void j(iu3 iu3Var, long j, long j2) {
        d15 d15Var = (d15) iu3Var;
        y11 y11Var = (y11) this.y;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        y11Var.J.getClass();
        y11Var.N.H(au3Var, d15Var.z);
        o11 o11Var = (o11) d15Var.C;
        o11 o11Var2 = y11Var.d0;
        int size = o11Var2 == null ? 0 : o11Var2.m.size();
        long j4 = o11Var.b(0).b;
        int i = 0;
        while (i < size && y11Var.d0.b(i).b < j4) {
            i++;
        }
        if (o11Var.d) {
            if (size - i > o11Var.m.size()) {
                q40.I("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = y11Var.j0;
                if (j5 == -9223372036854775807L || o11Var.h * 1000 > j5) {
                    y11Var.i0 = 0;
                } else {
                    q40.I("DashMediaSource", "Loaded stale dynamic manifest: " + o11Var.h + ", " + y11Var.j0);
                }
            }
            int i2 = y11Var.i0;
            y11Var.i0 = i2 + 1;
            if (i2 < y11Var.J.t(d15Var.z)) {
                y11Var.a0.postDelayed(y11Var.S, Math.min((y11Var.i0 - 1) * 1000, 5000));
                return;
            } else {
                y11Var.Z = new r11();
                return;
            }
        }
        y11Var.d0 = o11Var;
        y11Var.e0 = o11Var.d & y11Var.e0;
        y11Var.f0 = j - j2;
        y11Var.g0 = j;
        y11Var.k0 += i;
        synchronized (y11Var.Q) {
            try {
                if (d15Var.y.a.equals(y11Var.b0)) {
                    Uri uriY = y11Var.d0.k;
                    if (uriY == null) {
                        uriY = vj8.y(d15Var.A.z);
                    }
                    y11Var.b0 = uriY;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        o11 o11Var3 = y11Var.d0;
        if (!o11Var3.d || y11Var.h0 != -9223372036854775807L) {
            y11Var.C(true);
            return;
        }
        hi4 hi4Var = o11Var3.i;
        if (hi4Var == null) {
            y11Var.z();
            return;
        }
        String str = hi4Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                y11Var.h0 = sq7.R(hi4Var.c) - y11Var.g0;
                y11Var.C(true);
                return;
            } catch (b15 e) {
                y11Var.B(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            y11Var.D(hi4Var, new w11());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            y11Var.D(hi4Var, new wo4(19));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            y11Var.z();
        } else {
            y11Var.B(new IOException("Unsupported UTC timing scheme"));
        }
    }

    public void k(int i, boolean z2) {
        b40 b40Var = (b40) this.y;
        if (z2) {
            b40Var.a(i);
        } else {
            b40Var.getClass();
        }
    }

    public void l(StringBuilder sb, Iterator it) {
        ic3 ic3Var = (ic3) this.y;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ic3.c(entry.getKey()));
            sb.append("=");
            sb.append(ic3.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) ic3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ic3.c(entry2.getKey()));
                sb.append("=");
                sb.append(ic3.c(entry2.getValue()));
            }
        }
    }

    @Override // defpackage.gu3
    public void m(iu3 iu3Var, long j, long j2, int i) {
        au3 au3Var;
        d15 d15Var = (d15) iu3Var;
        y11 y11Var = (y11) this.y;
        if (i == 0) {
            long j3 = d15Var.x;
            au3Var = new au3(d15Var.y, j);
        } else {
            long j4 = d15Var.x;
            f31 f31Var = d15Var.y;
            h07 h07Var = d15Var.A;
            au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        }
        y11Var.N.M(au3Var, d15Var.z, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public no2 n(String str) {
        Class<?> cls;
        dz5 dz5VarH;
        ClassLoader classLoader = (ClassLoader) this.y;
        str.getClass();
        try {
            cls = Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null || (dz5VarH = qj8.h(cls)) == null) {
            return null;
        }
        return new no2(dz5VarH);
    }

    public vz3 o(Context context, String str, InputStream inputStream, String str2, String str3) {
        vz3 vz3VarG;
        j42 j42Var;
        jm4 jm4Var = (jm4) this.y;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            mx3.a();
            j42 j42Var2 = j42.z;
            vz3VarG = str3 != null ? ez3.g(context, new ZipInputStream(new FileInputStream(jm4Var.t(str, inputStream, j42Var2))), str) : ez3.g(context, new ZipInputStream(inputStream), null);
            j42Var = j42Var2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            mx3.a();
            j42Var = j42.A;
            vz3VarG = str3 != null ? ez3.d(new GZIPInputStream(new FileInputStream(jm4Var.t(str, inputStream, j42Var))), str) : ez3.d(new GZIPInputStream(inputStream), null);
        } else {
            mx3.a();
            j42Var = j42.y;
            vz3VarG = str3 != null ? ez3.d(new FileInputStream(jm4Var.t(str, inputStream, j42Var).getAbsolutePath()), str) : ez3.d(inputStream, null);
        }
        if (str3 != null && vz3VarG.a != null) {
            File file = new File(jm4Var.p(), jm4.i(str, j42Var, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            mx3.a();
            if (!zRenameTo) {
                mx3.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return vz3VarG;
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        switch (this.x) {
            case 17:
                if (!((qv5) ya0Var).M) {
                    ((InspectorNetworkRequestListener) this.y).onError(iOException.getMessage());
                    break;
                }
                break;
            default:
                ((nl6) this.y).l(iOException);
                break;
        }
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 17:
                InspectorNetworkRequestListener inspectorNetworkRequestListener = (InspectorNetworkRequestListener) obj;
                fr2 fr2Var = m46Var.C;
                HashMap map = new HashMap();
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                comparator.getClass();
                TreeSet treeSet = new TreeSet(comparator);
                int size = fr2Var.size();
                for (int i2 = 0; i2 < size; i2++) {
                    treeSet.add(fr2Var.b(i2));
                }
                Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
                setUnmodifiableSet.getClass();
                for (String str : setUnmodifiableSet) {
                    map.put(str, fr2Var.a(str));
                }
                inspectorNetworkRequestListener.onHeaders(m46Var.A, map);
                try {
                    o46 o46Var = m46Var.D;
                    try {
                        if (o46Var != null) {
                            InputStream inputStreamE = o46Var.e();
                            byte[] bArr = new byte[8192];
                            while (true) {
                                try {
                                    int i3 = inputStreamE.read(bArr);
                                    if (i3 != -1) {
                                        inspectorNetworkRequestListener.onData(new String(bArr, 0, i3, qf0.a));
                                    } else {
                                        inputStreamE.close();
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        qj8.f(inputStreamE, th);
                                        throw th2;
                                    }
                                }
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    qj8.f(o46Var, th);
                                    throw th3;
                                }
                            }
                        }
                        inspectorNetworkRequestListener.onCompletion();
                        qj8.f(o46Var, null);
                        return;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            qj8.f(o46Var, th4);
                            throw th5;
                        }
                    }
                } catch (IOException e) {
                    inspectorNetworkRequestListener.onError(e.getMessage());
                    return;
                }
            default:
                ((nl6) obj).k(m46Var);
                return;
        }
    }

    public int p() {
        return ((ib) this.y).c.e();
    }

    public kh0 q(uh0 uh0Var) {
        kh0 kh0VarQ;
        uh0Var.getClass();
        rz4 rz4Var = (rz4) this.y;
        nf2 nf2Var = uh0Var.a;
        nf2Var.getClass();
        ArrayList<oz4> arrayList = new ArrayList();
        rz4Var.b(nf2Var, arrayList);
        for (oz4 oz4Var : arrayList) {
            if ((oz4Var instanceof f70) && (kh0VarQ = ((f70) oz4Var).G.q(uh0Var)) != null) {
                return kh0VarQ;
            }
        }
        return null;
    }

    public int r() {
        return ((ib) this.y).c.i();
    }

    @Override // defpackage.wo7
    public void remove() {
        fy2 fy2VarK = eo7.k();
        nr1 nr1Var = fy2VarK instanceof nr1 ? (nr1) fy2VarK : null;
        if (nr1Var != null) {
            String str = (String) this.y;
            LinkedHashMap linkedHashMap = nr1Var.n;
            if (linkedHashMap.containsKey(str)) {
                linkedHashMap.remove(str);
            }
        }
    }

    public void s(Exception exc) {
        q40.m("MediaCodecAudioRenderer", "Audio sink error", exc);
        d74 d74Var = ((i44) this.y).g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new hr(d74Var, exc, 8));
        }
    }

    @Override // defpackage.qs0
    public void setExtras(Bundle bundle) {
        ym.v((ContentInfo.Builder) this.y, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f */
    public void t(rx5 rx5Var, jl jlVar, jl jlVar2) {
        boolean zG;
        RecyclerView recyclerView = (RecyclerView) this.y;
        rx5Var.n(false);
        t91 t91Var = (t91) recyclerView.l0;
        if (jlVar != null) {
            t91Var.getClass();
            int i = jlVar.a;
            int i2 = jlVar2.a;
            if (i == i2 && jlVar.b == jlVar2.b) {
                t91Var.l(rx5Var);
                rx5Var.a.setAlpha(0.0f);
                t91Var.i.add(rx5Var);
                zG = true;
            } else {
                zG = t91Var.g(rx5Var, i, jlVar.b, i2, jlVar2.b);
            }
        } else {
            t91Var.l(rx5Var);
            rx5Var.a.setAlpha(0.0f);
            t91Var.i.add(rx5Var);
            zG = true;
        }
        if (zG) {
            recyclerView.T();
        }
    }

    public void u(rx5 rx5Var, jl jlVar, jl jlVar2) {
        boolean zG;
        RecyclerView recyclerView = (RecyclerView) this.y;
        recyclerView.z.m(rx5Var);
        recyclerView.f(rx5Var);
        rx5Var.n(false);
        t91 t91Var = (t91) recyclerView.l0;
        t91Var.getClass();
        int i = jlVar.a;
        int i2 = jlVar.b;
        View view = rx5Var.a;
        int left = jlVar2 == null ? view.getLeft() : jlVar2.a;
        int top = jlVar2 == null ? view.getTop() : jlVar2.b;
        if (rx5Var.h() || (i == left && i2 == top)) {
            t91Var.l(rx5Var);
            t91Var.h.add(rx5Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = t91Var.g(rx5Var, i, i2, left, top);
        }
        if (zG) {
            recyclerView.T();
        }
    }

    public void v(int i, Object obj, ud6 ud6Var) {
        vk0 vk0Var = (vk0) this.y;
        vk0Var.B(i, 3);
        ud6Var.g((t3) obj, vk0Var.a);
        vk0Var.B(i, 4);
    }

    @Override // defpackage.gu3
    public x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        d15 d15Var = (d15) iu3Var;
        y11 y11Var = (y11) this.y;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        int i2 = d15Var.z;
        y11Var.J.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof b15) || (cause instanceof FileNotFoundException) || (cause instanceof xu2) || (cause instanceof mu3) || ((cause instanceof z21) && ((z21) cause).x == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        x53 x53Var = jMin == -9223372036854775807L ? t58.D : new x53(0, jMin, false);
        y11Var.N.K(au3Var, i2, iOException, !x53Var.a());
        return x53Var;
    }

    @Override // defpackage.yg
    public void c(int i) {
    }

    @Override // defpackage.yg
    public void d(int i) {
    }

    @Override // defpackage.yg
    public void g(int i, float f) {
    }

    public pm4(ReactApplicationContext reactApplicationContext) {
        this.x = 25;
        this.y = new WeakReference(reactApplicationContext);
    }

    public pm4(wo4 wo4Var) {
        this.x = 11;
        this.y = new l71(2, Boolean.FALSE);
    }

    public pm4(vk0 vk0Var) {
        this.x = 6;
        a73.a(vk0Var, "output");
        this.y = vk0Var;
        vk0Var.a = this;
    }

    public pm4(vp2 vp2Var, rg7 rg7Var) {
        this.x = 16;
        this.y = rg7Var;
    }

    public pm4(jm4 jm4Var, s9 s9Var) {
        this.x = 0;
        this.y = jm4Var;
    }

    public /* synthetic */ pm4(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public pm4(ClipData clipData, int i) {
        this.x = 8;
        this.y = ym.k(clipData, i);
    }
}
