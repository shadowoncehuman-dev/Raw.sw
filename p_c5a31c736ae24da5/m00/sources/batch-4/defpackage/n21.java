package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.bumptech.glide.load.ImageHeaderParser;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.testranker.android.R;
import expo.modules.image.Image;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.SourceMap;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n21 implements ql1, r9, f46, ReadableMapKeySetIterator, y13, g53 {
    public static volatile n21 A;
    public static final Object B = new Object();
    public static final Object C = new Object();
    public Object x;
    public Object y;
    public Object z;

    public n21(Context context, int i) {
        switch (i) {
            case 14:
                this.y = new to4(20);
                this.z = context;
                break;
            default:
                this.z = context.getApplicationContext();
                this.y = new HashSet();
                this.x = new HashMap();
                break;
        }
    }

    public static n21 v(Context context) {
        if (A == null) {
            synchronized (B) {
                try {
                    if (A == null) {
                        A = new n21(context, 1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return A;
    }

    public String A() {
        if (!w()) {
            of7.c();
            return null;
        }
        String str = (String) this.z;
        this.z = null;
        return str;
    }

    public synchronized void B(q50 q50Var) {
        try {
            q50 q50Var2 = q50Var.a;
            q50 q50Var3 = q50Var.d;
            if (q50Var2 != null) {
                q50Var2.d = q50Var3;
            }
            if (q50Var3 != null) {
                q50Var3.a = q50Var2;
            }
            q50Var.a = null;
            q50Var.d = null;
            if (q50Var == ((q50) this.y)) {
                this.y = q50Var3;
            }
            if (q50Var == ((q50) this.z)) {
                this.z = q50Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void C(q9 q9Var) {
        g75 g75Var = (g75) ((HashMap) this.x).remove(q9Var);
        g75Var.getClass();
        y91 y91Var = (y91) ((z91) this.z).p.get(g75Var);
        if (y91Var != null) {
            synchronized (y91Var) {
                y91Var.d--;
            }
        }
    }

    public void D(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.x).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.z) == null) {
            return;
        }
        aj.h(loudnessCodecController, mediaCodec);
    }

    public void E(pu puVar, int i, boolean z) {
        lu luVar = (lu) this.z;
        Context context = (Context) this.x;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = puVar.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        hb5 hb5Var = puVar.c;
        adler32.update(byteBufferAllocate.putInt(kb5.a(hb5Var)).array());
        byte[] bArr = puVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    f66.k("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", puVar);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((b86) this.y).e().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(kb5.a(hb5Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(luVar.a(hb5Var, jLongValue, i));
            Set set = ((mu) luVar.b.get(hb5Var)).c;
            if (set.contains(rd6.x)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(rd6.z)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(rd6.y)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", kb5.a(hb5Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {puVar, Integer.valueOf(value), Long.valueOf(luVar.a(hb5Var, jLongValue, i)), lValueOf, Integer.valueOf(i)};
            String strR = f66.r("JobInfoScheduler");
            if (Log.isLoggable(strR, 3)) {
                Log.d(strR, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void F(int i) {
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.z;
        if (loudnessCodecController != null) {
            aj.g(loudnessCodecController);
            this.z = null;
        }
        LoudnessCodecController loudnessCodecControllerD = aj.d(i, new a04(this));
        this.z = loudnessCodecControllerD;
        Iterator it = ((HashSet) this.x).iterator();
        while (it.hasNext()) {
            if (!aj.j(loudnessCodecControllerD, (MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public void G(String str) {
        if (str != null) {
            this.x = str;
        } else {
            of7.p("Null backendName");
        }
    }

    public void H(pr0 pr0Var, int i, int i2, int i3) {
        pr0Var.getClass();
        int i4 = ((or0) pr0Var).b0;
        int i5 = ((or0) pr0Var).c0;
        ((or0) pr0Var).b0 = 0;
        ((or0) pr0Var).c0 = 0;
        pr0Var.O(i2);
        pr0Var.L(i3);
        if (i4 < 0) {
            ((or0) pr0Var).b0 = 0;
        } else {
            ((or0) pr0Var).b0 = i4;
        }
        if (i5 < 0) {
            ((or0) pr0Var).c0 = 0;
        } else {
            ((or0) pr0Var).c0 = i5;
        }
        pr0 pr0Var2 = (pr0) this.z;
        pr0Var2.t0 = i;
        pr0Var2.U();
    }

    public void I(pr0 pr0Var) {
        ArrayList arrayList = (ArrayList) this.x;
        arrayList.clear();
        int size = pr0Var.q0.size();
        for (int i = 0; i < size; i++) {
            or0 or0Var = (or0) pr0Var.q0.get(i);
            int[] iArr = or0Var.p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(or0Var);
            }
        }
        pr0Var.s0.a = true;
    }

    @Override // defpackage.r9
    public synchronized void a(x40 x40Var) {
        ((z91) this.z).c.a(x40Var);
        while (x40Var != null) {
            q9 q9Var = (q9) x40Var.z;
            q9Var.getClass();
            C(q9Var);
            x40Var = (x40) x40Var.A;
            if (x40Var == null || ((q9) x40Var.z) == null) {
                x40Var = null;
            }
        }
    }

    public Drawable b(bk0 bk0Var) {
        try {
            ej2.z();
            if (!(bk0Var instanceof t71)) {
                ql1 ql1Var = (ql1) this.y;
                if (ql1Var != null && ql1Var.j(bk0Var)) {
                    return ((ql1) this.y).b(bk0Var);
                }
                ql1 ql1Var2 = (ql1) this.z;
                if (ql1Var2 == null || !ql1Var2.j(bk0Var)) {
                    return null;
                }
                return ((ql1) this.z).b(bk0Var);
            }
            t71 t71Var = (t71) bk0Var;
            Bitmap bitmap = t71Var.B;
            if (bitmap == null || bitmap.isRecycled()) {
                return null;
            }
            try {
                BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) this.x, bitmap);
                if ((t71Var.D == 0 || t71Var.D == -1) && (t71Var.E == 1 || t71Var.E == 0)) {
                    return bitmapDrawable;
                }
                return new qy4(bitmapDrawable, t71Var.D, t71Var.E);
            } catch (IllegalStateException unused) {
                return null;
            }
        } finally {
            ej2.z();
        }
    }

    public Uri c() {
        return (Uri) this.x;
    }

    @Override // defpackage.y13
    public int e() {
        List list = (List) this.z;
        rw5 rw5Var = (rw5) ((jm4) this.x).y;
        rw5Var.reset();
        return t78.A(list, rw5Var, (c71) this.y);
    }

    public Uri f() {
        return (Uri) this.z;
    }

    @Override // defpackage.r9
    public synchronized void g(q9 q9Var) {
        ((z91) this.z).c.g(q9Var);
        C(q9Var);
    }

    public ClipDescription getDescription() {
        return (ClipDescription) this.y;
    }

    @Override // defpackage.r9
    public synchronized q9 h() {
        q9 q9VarH;
        q9VarH = ((z91) this.z).c.h();
        ((HashMap) this.x).put(q9VarH, (g75) this.y);
        y91 y91Var = (y91) ((z91) this.z).p.get((g75) this.y);
        if (y91Var != null) {
            synchronized (y91Var) {
                y91Var.d++;
            }
        }
        return q9VarH;
    }

    public boolean hasNextKey() {
        return ((String) this.z) != null;
    }

    @Override // defpackage.y13
    public Bitmap i(BitmapFactory.Options options) {
        rw5 rw5Var = (rw5) ((jm4) this.x).y;
        rw5Var.reset();
        return bj2.g(rw5Var, options, this);
    }

    public boolean j(bk0 bk0Var) {
        return true;
    }

    @Override // defpackage.r9
    public synchronized void k() {
        ((z91) this.z).c.k();
    }

    @Override // defpackage.y13
    public boolean l() {
        List list = (List) this.z;
        rw5 rw5Var = (rw5) ((jm4) this.x).y;
        rw5Var.reset();
        c71 c71Var = (c71) this.y;
        rw5Var.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                boolean zF = ((vz2) list.get(i)).f(rw5Var, c71Var);
                rw5Var.reset();
                if (zF) {
                    return true;
                }
            } catch (Throwable th) {
                rw5Var.reset();
                throw th;
            }
        }
        return false;
    }

    public Object m() {
        return null;
    }

    @Override // defpackage.y13
    public void n() {
        rw5 rw5Var = (rw5) ((jm4) this.x).y;
        synchronized (rw5Var) {
            rw5Var.z = rw5Var.x.length;
        }
    }

    public String nextKey() {
        String str = (String) this.z;
        str.getClass();
        t();
        return str;
    }

    @Override // defpackage.y13
    public ImageHeaderParser.ImageType o() {
        List list = (List) this.z;
        rw5 rw5Var = (rw5) ((jm4) this.x).y;
        rw5Var.reset();
        return t78.F(list, rw5Var, (c71) this.y);
    }

    @Override // defpackage.r9
    public synchronized int p() {
        return ((z91) this.z).c.y;
    }

    public pu q() {
        String strConcat = ((String) this.x) == null ? " backendName" : "";
        if (((hb5) this.z) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new pu((String) this.x, (byte[]) this.y, (hb5) this.z);
        }
        a66.m("Missing required properties:".concat(strConcat));
        return null;
    }

    public void r(Bundle bundle) {
        HashSet hashSet = (HashSet) this.y;
        String string = ((Context) this.z).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (w43.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new fz6(e);
            }
        }
    }

    public Object s(Class cls, HashSet hashSet) {
        Object objCreate;
        HashMap map = (HashMap) this.x;
        try {
            if (xq7.B()) {
                Trace.beginSection(xq7.V(cls.getSimpleName()));
            }
            if (hashSet.contains(cls)) {
                throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
            }
            if (map.containsKey(cls)) {
                objCreate = map.get(cls);
            } else {
                hashSet.add(cls);
                try {
                    w43 w43Var = (w43) cls.getDeclaredConstructor(null).newInstance(null);
                    List<Class> listDependencies = w43Var.dependencies();
                    if (!listDependencies.isEmpty()) {
                        for (Class cls2 : listDependencies) {
                            if (!map.containsKey(cls2)) {
                                s(cls2, hashSet);
                            }
                        }
                    }
                    objCreate = w43Var.create((Context) this.z);
                    hashSet.remove(cls);
                    map.put(cls, objCreate);
                } catch (Throwable th) {
                    throw new fz6(th);
                }
            }
            Trace.endSection();
            return objCreate;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public void t() {
        ReadableMapKeySetIterator readableMapKeySetIterator = (ReadableMapKeySetIterator) this.x;
        while (readableMapKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIterator.nextKey();
            this.z = strNextKey;
            if (((y82) this.y).a(strNextKey)) {
                return;
            }
        }
        this.z = null;
    }

    public List u() {
        if (((g24) this.z) == null) {
            this.z = new g24(this);
        }
        g24 g24Var = (g24) this.z;
        g24Var.getClass();
        return g24Var;
    }

    public boolean w() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.y;
        if (((String) this.z) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.z = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.x).readLine();
                this.z = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.z = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object x(tt0 tt0Var) throws Throwable {
        h03 h03Var;
        ImageLoadOptions imageLoadOptions = (ImageLoadOptions) this.z;
        if (tt0Var instanceof h03) {
            h03Var = (h03) tt0Var;
            int i = h03Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                h03Var.z = i - Integer.MIN_VALUE;
            } else {
                h03Var = new h03(this, tt0Var);
            }
        } else {
            h03Var = new h03(this, tt0Var);
        }
        Object objF = h03Var.x;
        int i2 = h03Var.z;
        try {
            if (i2 == 0) {
                tn2.C(objF);
                ReactApplicationContext reactApplicationContextF = ((mh) this.x).b.f();
                if (reactApplicationContextF == null) {
                    of7.o();
                    return null;
                }
                co2 co2VarCreateGlideModelProvider = ((SourceMap) this.y).createGlideModelProvider(reactApplicationContextF);
                Object objA = co2VarCreateGlideModelProvider != null ? co2VarCreateGlideModelProvider.a() : null;
                ra1 ra1Var = xj1.a;
                m91 m91Var = m91.x;
                c10 c10Var = new c10(reactApplicationContextF, objA, this, null);
                h03Var.z = 1;
                objF = qj8.F(m91Var, c10Var, h03Var);
                ov0 ov0Var = ov0.x;
                if (objF == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(objF);
            }
            Drawable drawable = (Drawable) objF;
            if ((drawable instanceof BitmapDrawable) && imageLoadOptions.getTintColor() != null) {
                ((BitmapDrawable) drawable).setTint(imageLoadOptions.getTintColor().intValue());
            }
            drawable.getClass();
            return new Image(drawable);
        } catch (Exception e) {
            throw new e03(dr0.i("Failed to load the image: ", e.getMessage()), null);
        }
    }

    public boolean y(int i, or0 or0Var, yc5 yc5Var) {
        gz gzVar = (gz) this.y;
        int[] iArr = or0Var.p0;
        int[] iArr2 = or0Var.t;
        gzVar.a = iArr[0];
        gzVar.b = iArr[1];
        gzVar.c = or0Var.q();
        gzVar.d = or0Var.k();
        gzVar.i = false;
        gzVar.j = i;
        boolean z = gzVar.a == 3;
        boolean z2 = gzVar.b == 3;
        boolean z3 = z && or0Var.W > 0.0f;
        boolean z4 = z2 && or0Var.W > 0.0f;
        if (z3 && iArr2[0] == 4) {
            gzVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            gzVar.b = 1;
        }
        yc5Var.d(or0Var, gzVar);
        or0Var.O(gzVar.e);
        or0Var.L(gzVar.f);
        or0Var.E = gzVar.h;
        or0Var.I(gzVar.g);
        gzVar.j = 0;
        return gzVar.i;
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        Drawable drawable = (Drawable) p36Var.get();
        if (drawable instanceof BitmapDrawable) {
            return ((sw) this.y).z(y10.b((x10) this.x, ((BitmapDrawable) drawable).getBitmap()), hy4Var);
        }
        if (drawable instanceof bn2) {
            return ((lp1) this.z).z(p36Var, hy4Var);
        }
        return null;
    }

    public void d() {
    }

    public n21(String str, String str2, String str3) {
        this.x = str;
        this.y = str3 == null ? "" : str3;
        this.z = str2;
    }

    public n21(mh mhVar, SourceMap sourceMap, ImageLoadOptions imageLoadOptions) {
        mhVar.getClass();
        sourceMap.getClass();
        this.x = mhVar;
        this.y = sourceMap;
        this.z = imageLoadOptions;
    }

    public n21(int i) {
        switch (i) {
            case 25:
                p70 p70Var = p70.z;
                this.x = new HashSet();
                this.y = p70Var;
                break;
            default:
                this.x = new SparseArray();
                break;
        }
    }

    public n21(re reVar) {
        SharedPreferences sharedPreferences = reVar.getSharedPreferences("expo.modules.kotlin.PersistentDataManager", 0);
        sharedPreferences.getClass();
        this.x = sharedPreferences;
        this.y = new Bundle();
        this.z = new z47(new jd(14, this));
    }

    public /* synthetic */ n21(Object obj, Object obj2, Object obj3) {
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
    }

    public n21(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.x = matcher;
        this.y = charSequence;
    }

    public n21(hs1 hs1Var, nq6 nq6Var, ls1 ls1Var) {
        this.z = hs1Var;
        this.y = nq6Var;
        this.x = ls1Var;
    }

    public n21(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.y = arrayDeque;
        this.x = bufferedReader;
    }
}
