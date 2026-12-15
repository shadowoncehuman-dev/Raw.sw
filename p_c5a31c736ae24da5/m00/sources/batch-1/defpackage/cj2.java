package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.Spatializer;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bumptech.glide.a;
import com.bumptech.glide.module.AppGlideModule;
import com.facebook.animated.gif.GifFrame;
import com.facebook.animated.gif.GifImage;
import com.truecaller.android.sdk.common.models.TrueProfile;
import expo.modules.appmetrics.storage.SessionSharedObject;
import expo.modules.video.player.VideoPlayer;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cj2 implements j10, ib0, fo2, c12 {
    public Object A;
    public Object B;
    public final /* synthetic */ int x;
    public boolean y;
    public final Object z;

    public cj2(Context context, cc1 cc1Var, Boolean bool) {
        this.x = 4;
        AudioManager audioManagerM = context == null ? null : to.m(context);
        if (audioManagerM == null || (bool != null && bool.booleanValue())) {
            this.z = null;
            this.y = false;
            this.A = null;
            this.B = null;
            return;
        }
        Spatializer spatializerB = n5.b(audioManagerM);
        this.z = spatializerB;
        this.y = n5.a(spatializerB) != 0;
        xb1 xb1Var = new xb1(cc1Var);
        this.B = xb1Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        Handler handler = new Handler(looperMyLooper);
        this.A = handler;
        n5.g(spatializerB, new fs(handler, 0), xb1Var);
    }

    public static void c(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = fArr2[10] / fSqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3;
    }

    public String A() {
        if (!this.y) {
            this.y = true;
            ph8 ph8Var = (ph8) this.B;
            this.A = ph8Var.k1().getString((String) this.z, null);
        }
        return (String) this.A;
    }

    public void B(String str) {
        SharedPreferences.Editor editorEdit = ((ph8) this.B).k1().edit();
        editorEdit.putString((String) this.z, str);
        editorEdit.apply();
        this.A = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0051 -> B:23:0x0053). Please report as a decompilation issue!!! */
    @Override // defpackage.ib0
    public void D(xa0 xa0Var, l46 l46Var) {
        String str;
        o46 o46Var = l46Var.c;
        if (o46Var != null) {
            try {
                Map map = (Map) new vp2().b(o46Var.p(), Map.class);
                if (map == null) {
                    str = "Unknown error";
                } else if (map.containsKey("message")) {
                    Object obj = map.get("message");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = "Unknown error";
                    }
                } else if (map.containsKey("errors")) {
                    Object obj2 = map.get("errors");
                    if (!(obj2 instanceof List) || ((List) obj2).isEmpty()) {
                        str = "Unknown error";
                    } else {
                        Object obj3 = ((List) obj2).get(0);
                        if (obj3 instanceof String) {
                            str = (String) obj3;
                        } else {
                            str = "Unknown error";
                        }
                    }
                } else {
                    str = "Unknown error";
                }
            } catch (te3 | wd3 unused) {
            }
            if (this.y && "internal service error".equals(str)) {
                this.y = false;
                at7 at7Var = (at7) this.B;
                String str2 = (String) this.z;
                TrueProfile trueProfile = (TrueProfile) this.A;
                at7Var.a.a("Bearer " + str2, trueProfile).i(this);
            }
        }
    }

    public void a() {
        switch (this.x) {
            case 5:
                ej1 ej1Var = (ej1) this.B;
                synchronized (ej1Var) {
                    try {
                        if (this.y) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (t73.d(((aj1) this.z).g, this)) {
                            ej1Var.i(this, false);
                        }
                        this.y = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                fj1.e((fj1) this.B, this, false);
                return;
        }
    }

    public void b() {
        ej1 ej1Var = (ej1) this.B;
        synchronized (ej1Var) {
            try {
                if (this.y) {
                    throw new IllegalStateException("Check failed.");
                }
                if (t73.d(((aj1) this.z).g, this)) {
                    ej1Var.i(this, true);
                }
                this.y = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.j10
    public synchronized void clear() {
        try {
            s71.w((s71) this.B);
            this.B = null;
            int size = ((SparseArray) this.A).size();
            int i = 0;
            while (true) {
                SparseArray sparseArray = (SparseArray) this.A;
                if (i < size) {
                    s71.w((s71) sparseArray.valueAt(i));
                    i++;
                } else {
                    sparseArray.clear();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d() {
        aj1 aj1Var = (aj1) this.z;
        if (t73.d(aj1Var.g, this)) {
            ej1 ej1Var = (ej1) this.B;
            if (ej1Var.H) {
                ej1Var.i(this, false);
            } else {
                aj1Var.f = true;
            }
        }
    }

    @Override // defpackage.j10
    public synchronized boolean e(int i) {
        boolean zContainsKey;
        r57 r57Var = (r57) this.z;
        uv0 uv0Var = (uv0) r57Var.z;
        nb nbVar = new nb((cc) r57Var.y, i);
        g04 g04Var = (g04) uv0Var;
        synchronized (g04Var) {
            qi2 qi2Var = g04Var.y;
            synchronized (qi2Var) {
                zContainsKey = ((LinkedHashMap) qi2Var.A).containsKey(nbVar);
            }
        }
        return zContainsKey;
    }

    public h54 f(UUID uuid, cx1 cx1Var) throws i54 {
        String str;
        String str2 = cx1Var.b;
        if (this.y || TextUtils.isEmpty(str2)) {
            str2 = (String) this.A;
        }
        if (TextUtils.isEmpty(str2)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            t78.o(uri, "The uri must be set.");
            throw new i54(new f31(uri, 0L, 1, null, map, 0L, -1L, null, 0), uri, l06.D, 0L, new IllegalStateException("No license URL"));
        }
        HashMap map2 = new HashMap();
        UUID uuid2 = a90.e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = a90.c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map2.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map2.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.B)) {
            map2.putAll((HashMap) this.B);
        }
        return zj4.q(((qv4) this.z).m(), str2, cx1Var.a, map2);
    }

    @Override // defpackage.j10
    public synchronized void g(int i, s71 s71Var) {
        Throwable th;
        s71 s71VarM0;
        s71Var.getClass();
        try {
            q33 q33Var = q33.d;
            int i2 = t71.F;
            s71VarM0 = s71.m0(new t71(s71Var, q33Var, 0, 0));
            if (s71VarM0 == null) {
                s71.w(s71VarM0);
                return;
            }
            try {
                r57 r57Var = (r57) this.z;
                s71 s71VarC = ((g04) ((uv0) r57Var.z)).c(new nb((cc) r57Var.y, i), s71VarM0, (z98) r57Var.A);
                if (s71.Z(s71VarC)) {
                    s71.w((s71) ((SparseArray) this.A).get(i));
                    ((SparseArray) this.A).put(i, s71VarC);
                    g12.l(cj2.class, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.A);
                }
                s71VarM0.close();
            } catch (Throwable th2) {
                th = th2;
                s71.w(s71VarM0);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            s71VarM0 = null;
        }
    }

    @Override // defpackage.fo2
    public Object get() {
        if (this.y) {
            a66.m("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        Trace.beginSection(xq7.V("Glide registry"));
        this.y = true;
        try {
            return hl0.s((a) this.z, (List) this.A, (AppGlideModule) this.B);
        } finally {
            this.y = false;
            Trace.endSection();
        }
    }

    @Override // defpackage.j10
    public synchronized void h(int i, s71 s71Var) {
        Throwable th;
        s71 s71VarM0;
        s71Var.getClass();
        w(i);
        try {
            q33 q33Var = q33.d;
            int i2 = t71.F;
            s71VarM0 = s71.m0(new t71(s71Var, q33Var, 0, 0));
            if (s71VarM0 != null) {
                try {
                    s71.w((s71) this.B);
                    r57 r57Var = (r57) this.z;
                    this.B = ((g04) ((uv0) r57Var.z)).c(new nb((cc) r57Var.y, i), s71VarM0, (z98) r57Var.A);
                } catch (Throwable th2) {
                    th = th2;
                    s71.w(s71VarM0);
                    throw th;
                }
            }
            s71.w(s71VarM0);
        } catch (Throwable th3) {
            th = th3;
            s71VarM0 = null;
        }
    }

    @Override // defpackage.j10
    public synchronized s71 i() {
        return s9.K(s71.q((s71) this.B));
    }

    public h54 j(dx1 dx1Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), dx1Var.a, "\"}".getBytes(charset)};
        long length = 0;
        for (int i = 0; i < 3; i++) {
            length += (long) bArr[i].length;
        }
        int i2 = (int) length;
        t78.c(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i2));
        byte[] bArr2 = new byte[i2];
        int length2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            byte[] bArr3 = bArr[i3];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr3.length;
        }
        w21 w21VarM = ((qv4) this.z).m();
        String str = dx1Var.b;
        String string = u94.i.toString();
        String strValueOf = String.valueOf(i2);
        ek8.d("Content-Length", strValueOf);
        return zj4.q(w21VarM, str, bArr2, l06.f(2, new Object[]{"Content-Type", string, "Content-Length", strValueOf}, null));
    }

    public sp7 k() throws Exception {
        if (this.y) {
            throw new Exception("Cannot get state after procedure completion");
        }
        return ((rp7) ((d66) ((k71) this.B).z).x).e;
    }

    public File l() {
        File file;
        synchronized (((fj1) this.B)) {
            try {
                bj1 bj1Var = (bj1) this.z;
                if (bj1Var.f != this) {
                    throw new IllegalStateException();
                }
                if (!bj1Var.e) {
                    ((boolean[]) this.A)[0] = true;
                }
                file = bj1Var.d[0];
                ((fj1) this.B).x.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    @Override // defpackage.j10
    public synchronized s71 m() {
        if (!this.y) {
            return null;
        }
        return s9.K(((r57) this.z).y());
    }

    @Override // defpackage.j10
    public synchronized s71 n(int i) {
        r57 r57Var;
        r57Var = (r57) this.z;
        return s9.K(((g04) ((uv0) r57Var.z)).get(new nb((cc) r57Var.y, i)));
    }

    @Override // defpackage.c12
    public void o() {
        SparseArray sparseArray = (SparseArray) this.A;
        ((c12) this.z).o();
        if (this.y) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((y27) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public boolean p(kb kbVar) {
        Rect rect = ((ib) this.z).d;
        return kbVar.a == 0 && kbVar.b == 0 && kbVar.c == rect.width() && kbVar.d == rect.height();
    }

    public boolean q(int i) {
        if (i != 0) {
            kb[] kbVarArr = ((ib) this.z).g;
            kb kbVar = kbVarArr[i];
            kb kbVar2 = kbVarArr[i - 1];
            kbVar.getClass();
            if (kbVar2.e != 2 || !p(kbVar2)) {
                return false;
            }
        }
        return true;
    }

    public yq6 r(int i) {
        um umVarD;
        ej1 ej1Var = (ej1) this.B;
        synchronized (ej1Var) {
            try {
                if (this.y) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!t73.d(((aj1) this.z).g, this)) {
                    return new d20();
                }
                if (!((aj1) this.z).e) {
                    boolean[] zArr = (boolean[]) this.A;
                    zArr.getClass();
                    zArr[i] = true;
                }
                File file = (File) ((aj1) this.z).d.get(i);
                try {
                    file.getClass();
                    try {
                        umVarD = q40.D(file);
                    } catch (FileNotFoundException unused) {
                        file.getParentFile().mkdirs();
                        umVarD = q40.D(file);
                    }
                    return new m22(umVarD, new cv0(ej1Var, 1, this));
                } catch (FileNotFoundException unused2) {
                    return new d20();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s() {
        this.y = true;
        i62 i62Var = (i62) this.z;
        long jCurrentTimeMillis = System.currentTimeMillis() - i62Var.a;
        ((lx3) i62Var.b).b(ix3.z, (String) ((tw0) i62Var.c).invoke(Long.valueOf(jCurrentTimeMillis)), null);
        ak4.D(jCurrentTimeMillis, bo1.MILLISECONDS);
        ((wz6) this.A).b.N(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:147:0x0432 */
    public void t(ko8 ko8Var) throws Exception {
        xo7 xo7VarA;
        io7 io7Var;
        Map mapP;
        Object next;
        pp7 pp7Var;
        Map map;
        Date date;
        Date date2;
        zd4 zd4Var;
        if (this.y) {
            throw new Exception("Cannot set state after procedure completion");
        }
        rp7 rp7Var = (rp7) ((d66) ((k71) this.B).z).x;
        Set set = (Set) rp7.g.get(rp7Var.e);
        if (set == null) {
            set = ir1.x;
        }
        qp7 qp7Var = (qp7) ko8Var.y;
        if (!set.contains(qp7Var)) {
            rp7Var.b(ko8Var);
            return;
        }
        sp7 sp7Var = (sp7) rp7.h.get(qp7Var);
        if (sp7Var == null) {
            sp7Var = sp7.x;
        }
        if (!rp7Var.c.contains(sp7Var)) {
            rp7Var.b(ko8Var);
            return;
        }
        rp7Var.e = sp7Var;
        xo7 xo7Var = rp7Var.f;
        boolean z = ko8Var instanceof op7;
        if (z) {
            xo7VarA = xo7.a(xo7Var, true, false, false, false, false, 0.0d, null, null, null, null, null, null, null, null, 65534);
        } else if (ko8Var instanceof lp7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, 0.0d, null, null, null, null, null, null, null, null, 65534);
        } else if (ko8Var instanceof ap7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, true, false, 0.0d, null, null, null, null, null, null, null, null, 65527);
        } else if (ko8Var instanceof bp7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, 0.0d, null, null, null, null, null, new Date(), null, null, 54005);
        } else if (ko8Var instanceof cp7) {
            xo7VarA = xo7.a(xo7Var, false, true, false, false, false, 0.0d, null, null, new yo7(((cp7) ko8Var).z), null, null, new Date(), null, null, 54005);
        } else if (ko8Var instanceof dp7) {
            xo7VarA = xo7.a(xo7Var, false, true, false, false, false, 0.0d, ((dp7) ko8Var).z, null, null, null, null, new Date(), null, null, 54005);
        } else if (ko8Var instanceof ep7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, 0.0d, null, null, null, new zo7(((ep7) ko8Var).z), null, new Date(), null, null, 55287);
        } else if (ko8Var instanceof fp7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, true, 0.0d, null, null, null, null, null, null, new Date(), null, 16335);
        } else if (ko8Var instanceof kp7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, ((kp7) ko8Var).z, null, null, null, null, null, null, null, null, 65503);
        } else if (ko8Var instanceof gp7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, 1.0d, null, null, null, null, null, null, null, null, 12235);
        } else if (ko8Var instanceof hp7) {
            xo7VarA = xo7.a(xo7Var, false, false, true, false, false, 0.0d, null, null, null, null, null, null, null, null, 12267);
        } else if (ko8Var instanceof ip7) {
            JSONObject jSONObject = ((ip7) ko8Var).z;
            xo7VarA = xo7.a(xo7Var, false, true, true, false, false, 0.0d, jSONObject, jSONObject, null, null, null, null, null, new Date(), 26857);
        } else if (ko8Var instanceof jp7) {
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, 0.0d, null, null, null, null, new zo7(((jp7) ko8Var).z), null, null, null, 12271);
        } else {
            if (!(ko8Var instanceof np7)) {
                c82.b();
                return;
            }
            xo7VarA = xo7.a(xo7Var, false, false, false, false, false, 0.0d, null, null, null, null, null, null, null, null, 65471);
        }
        rp7Var.f = xo7VarA;
        boolean z2 = ko8Var instanceof kp7;
        if (!z2) {
            rp7Var.a.c("Updates state change: " + qp7Var + ", context = " + xo7VarA.c(), ho7.y, null, null);
        }
        WeakReference weakReference = yh7.d;
        if (weakReference != null && (io7Var = (io7) weakReference.get()) != null && (io7Var instanceof nr1)) {
            LinkedHashMap linkedHashMap = ((nr1) io7Var).n;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                wi wiVar = (wi) linkedHashMap.get((String) it.next());
                if (wiVar != null) {
                    if (ko8Var instanceof ip7) {
                        mapP = x14.U(new Pair[]{new Pair("type", "downloadCompleteWithUpdate"), new Pair("manifest", tn2.G(((ip7) ko8Var).z))});
                    } else if (ko8Var instanceof dp7) {
                        mapP = x14.U(new Pair[]{new Pair("type", "checkCompleteWithUpdate"), new Pair("manifest", tn2.G(((dp7) ko8Var).z))});
                    } else if (ko8Var instanceof cp7) {
                        mapP = bv0.p("type", "checkCompleteWithRollback");
                    } else if (ko8Var instanceof ep7) {
                        Pair pair = new Pair("type", "checkError");
                        String str = ((ep7) ko8Var).z;
                        str.getClass();
                        mapP = x14.U(new Pair[]{pair, new Pair("errorMessage", str)});
                    } else if (ko8Var instanceof jp7) {
                        Pair pair2 = new Pair("type", "downloadError");
                        String str2 = ((jp7) ko8Var).z;
                        str2.getClass();
                        mapP = x14.U(new Pair[]{pair2, new Pair("errorMessage", str2)});
                    } else if (z2) {
                        mapP = x14.U(new Pair[]{new Pair("type", "downloadProgress"), new Pair("progress", Double.valueOf(((kp7) ko8Var).z))});
                    } else {
                        if (!(ko8Var instanceof ap7) && !(ko8Var instanceof bp7) && !(ko8Var instanceof fp7) && !(ko8Var instanceof gp7) && !(ko8Var instanceof hp7) && !(ko8Var instanceof np7) && !z && !(ko8Var instanceof lp7)) {
                            c82.b();
                            return;
                        }
                        mapP = bv0.p("type", ((qp7) ko8Var.y).x);
                    }
                    Object obj = mapP.get("type");
                    String str3 = obj instanceof String ? (String) obj : null;
                    if (str3 == null) {
                        pp7Var = null;
                    } else {
                        Iterator it2 = mp7.A.iterator();
                        do {
                            a3 a3Var = (a3) it2;
                            if (!a3Var.hasNext()) {
                                next = null;
                                break;
                            }
                            next = a3Var.next();
                        } while (!((mp7) next).x.equals(str3));
                        mp7 mp7Var = (mp7) next;
                        if (mp7Var == null) {
                            pp7Var = null;
                        } else {
                            pp7Var = new pp7(mp7Var);
                        }
                    }
                    if ((pp7Var != null ? pp7Var.a : null) != mp7.y) {
                        continue;
                    } else {
                        u77 u77Var = wiVar.b;
                        if (u77Var == null) {
                            t73.J("updatesMonitoring");
                            throw null;
                        }
                        wo7 wo7Var = wiVar.c;
                        Object context = wo7Var != null ? wo7Var.getContext() : null;
                        qo7 qo7Var = context instanceof qo7 ? (qo7) context : null;
                        if (qo7Var == null || (map = qo7Var.h) == null) {
                            zd4Var = null;
                        } else {
                            Object obj2 = map.get("id");
                            String str4 = obj2 instanceof String ? (String) obj2 : null;
                            if (str4 == null || (date = qo7Var.o) == null || (date2 = qo7Var.p) == null || qo7Var.l <= 0.0d) {
                                zd4Var = null;
                            } else {
                                zd4Var = new zd4(((SessionSharedObject) u77Var.x).D, eb7.c(), "updates", "updateDownloadTime", (date2.getTime() - date.getTime()) / 1000.0d, null, str4, null, 321);
                            }
                        }
                        if (zd4Var != null) {
                            qj8.q(wiVar.getAppContext().g, null, null, new ii(wiVar, zd4Var, null, 1), 3);
                        }
                    }
                }
            }
        }
        rp7Var.c();
    }

    @Override // defpackage.c12
    public pd7 u(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.A;
        c12 c12Var = (c12) this.z;
        if (i2 != 3) {
            this.y = true;
            return c12Var.u(i, i2);
        }
        y27 y27Var = (y27) sparseArray.get(i);
        if (y27Var != null) {
            return y27Var;
        }
        y27 y27Var2 = new y27(c12Var.u(i, i2), (t27) this.B);
        sparseArray.put(i, y27Var2);
        return y27Var2;
    }

    @Override // defpackage.c12
    public void v(zh6 zh6Var) {
        ((c12) this.z).v(zh6Var);
    }

    public synchronized void w(int i) {
        s71 s71Var = (s71) ((SparseArray) this.A).get(i);
        if (s71Var != null) {
            ((SparseArray) this.A).delete(i);
            s71Var.close();
            g12.l(cj2.class, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.A);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a */
    public void x(int i, Bitmap bitmap) {
        int i2;
        Paint paint = (Paint) this.B;
        rr5 rr5Var = (rr5) this.A;
        ib ibVar = (ib) this.z;
        kb[] kbVarArr = ibVar.g;
        boolean z = this.y;
        if (z) {
            Canvas canvas = new Canvas(bitmap);
            GifImage gifImage = ibVar.c;
            GifFrame gifFrameD = gifImage.d(i);
            kb kbVarG = gifImage.g(i);
            kb kbVarG2 = i != 0 ? gifImage.g(i - 1) : null;
            try {
                if (gifFrameD.d() > 0 && gifFrameD.c() > 0) {
                    ibVar.e(canvas, gifFrameD, kbVarG, kbVarG2);
                    return;
                }
                return;
            } finally {
                gifFrameD.a();
            }
        }
        Canvas canvas2 = new Canvas(bitmap);
        int i3 = 0;
        canvas2.drawColor(0, PorterDuff.Mode.SRC);
        if (q(i)) {
            i3 = i;
        } else {
            for (int i4 = i - 1; i4 >= 0; i4--) {
                kb kbVar = kbVarArr[i4];
                int i5 = kbVar.e;
                if (i5 == 1) {
                    i2 = 1;
                } else if (i5 != 2) {
                    i2 = i5 == 3 ? 3 : 4;
                } else if (p(kbVar)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                int iY = bv0.y(i2);
                if (iY == 0) {
                    kb kbVar2 = kbVarArr[i4];
                    s71 s71VarN = ((j10) ((hb) rr5Var.y).y).n(i4);
                    if (s71VarN != null) {
                        try {
                            canvas2.drawBitmap((Bitmap) s71VarN.J(), 0.0f, 0.0f, (Paint) null);
                            if (kbVar2.e == 2) {
                                int i6 = kbVar2.a;
                                int i7 = kbVar2.b;
                                canvas2.drawRect(i6, i7, i6 + kbVar2.c, i7 + kbVar2.d, paint);
                            }
                            i3 = i4 + 1;
                            if (!z) {
                                s71VarN.close();
                                break;
                            }
                            break;
                        } catch (Throwable th) {
                            if (z) {
                                throw th;
                            }
                            s71VarN.close();
                            throw th;
                        }
                    }
                    if (q(i4)) {
                        i3 = i4;
                        break;
                    }
                } else if (iY == 1) {
                    i3 = i4 + 1;
                    break;
                } else {
                    if (iY == 3) {
                        i3 = i4;
                        break;
                    }
                }
            }
        }
        for (int i8 = i3; i8 < i; i8++) {
            kb kbVar3 = kbVarArr[i8];
            int i9 = kbVar3.e;
            if (i9 != 3) {
                ibVar.c(canvas2, i8);
                if (i9 == 2) {
                    int i10 = kbVar3.a;
                    int i11 = kbVar3.b;
                    canvas2.drawRect(i10, i11, i10 + kbVar3.c, kbVar3.d + i11, paint);
                }
            }
        }
        kbVarArr[i].getClass();
        ibVar.c(canvas2, i);
    }

    public void y() throws Exception {
        if (this.y) {
            throw new Exception("Cannot reset state after procedure completion");
        }
        rp7 rp7Var = (rp7) ((d66) ((k71) this.B).z).x;
        rp7Var.e = sp7.x;
        xo7 xo7Var = rp7Var.f;
        xo7 xo7Var2 = new xo7(false, false, false, false, false, false, xo7Var.g + 1, null, null, null, null, null, 0.0d, null, xo7Var.o + 1, null, null);
        rp7Var.f = xo7Var2;
        rp7Var.a.c("Updates state change: reset, context = " + xo7Var2.c(), ho7.y, null, null);
        rp7Var.c();
    }

    public void z(boolean z) {
        if (z == this.y) {
            return;
        }
        p57 p57Var = (p57) this.B;
        if (z) {
            p57Var.c(new zn(this, 0));
            this.y = true;
        } else {
            p57Var.c(new zn(this, 1));
            this.y = false;
        }
    }

    @Override // defpackage.ib0
    public void P(xa0 xa0Var, Throwable th) {
    }

    public /* synthetic */ cj2(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
    }

    public cj2(ph8 ph8Var, String str) {
        this.x = 15;
        this.B = ph8Var;
        lq7.i(str);
        this.z = str;
    }

    public cj2(r57 r57Var, boolean z) {
        this.x = 0;
        this.z = r57Var;
        this.y = z;
        this.A = new SparseArray();
    }

    public cj2() {
        this.x = 7;
        this.z = new float[16];
        this.A = new float[16];
        this.B = new z40();
    }

    public cj2(wq6 wq6Var) {
        this.x = 9;
        wq6Var.getClass();
        this.z = (l71) wq6Var.y;
        this.A = new u7(19, this);
        this.B = (dk4) wq6Var.z;
        this.y = wq6Var.x;
    }

    public cj2(c12 c12Var, t27 t27Var) {
        this.x = 13;
        this.z = c12Var;
        this.B = t27Var;
        this.A = new SparseArray();
    }

    public cj2(String str, TrueProfile trueProfile, at7 at7Var) {
        this.x = 3;
        this.z = str;
        this.A = trueProfile;
        this.B = at7Var;
        this.y = true;
    }

    public cj2(Context context, Looper looper, Looper looper2, rx1 rx1Var, j57 j57Var) {
        this.x = 2;
        this.z = context.getApplicationContext();
        this.B = j57Var.a(looper, null);
        this.A = new ao(this, j57Var.a(looper2, null), rx1Var);
    }

    public cj2(ib ibVar, boolean z, rr5 rr5Var) {
        this.x = 1;
        this.z = ibVar;
        this.A = rr5Var;
        this.y = z;
        Paint paint = new Paint();
        this.B = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public cj2(String str, boolean z, qv4 qv4Var) {
        this.x = 8;
        t78.g((z && TextUtils.isEmpty(str)) ? false : true);
        this.z = qv4Var;
        this.A = str;
        this.y = z;
        this.B = new HashMap();
    }

    public cj2(ep2 ep2Var, vq6 vq6Var) {
        this.x = 11;
        this.B = new km4(3, this);
        this.A = ep2Var;
        this.z = vq6Var;
    }

    public cj2(fj1 fj1Var, bj1 bj1Var) {
        this.x = 6;
        this.B = fj1Var;
        this.z = bj1Var;
        this.A = bj1Var.e ? null : new boolean[fj1Var.D];
    }

    public cj2(ej1 ej1Var, aj1 aj1Var) {
        boolean[] zArr;
        this.x = 5;
        this.B = ej1Var;
        this.z = aj1Var;
        if (aj1Var.e) {
            zArr = null;
        } else {
            ej1Var.getClass();
            zArr = new boolean[2];
        }
        this.A = zArr;
    }

    public cj2(VideoPlayer videoPlayer, mh mhVar) {
        this.x = 14;
        mhVar.getClass();
        this.z = mhVar;
        this.A = new WeakReference(videoPlayer);
        this.y = true;
        qj8.q(mhVar.h, null, null, new bv7(this, null, 1), 3);
    }
}
