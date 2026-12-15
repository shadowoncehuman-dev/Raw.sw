package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.AudioFormat;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.Animation;
import android.widget.AbsSeekBar;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class be1 implements se, x76, jw5, it2, fp2 {
    public static final int[] A = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public be1(int i) {
        this.x = i;
        switch (i) {
            case 4:
                this.y = new CopyOnWriteArrayList();
                this.z = new WeakReference(null);
                break;
            case 9:
                this.y = new HashMap();
                this.z = new ArrayList();
                break;
            case 12:
                this.y = new HashMap();
                this.z = new k66(12);
                break;
            case 13:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
                this.y = byteArrayOutputStream;
                this.z = new DataOutputStream(byteArrayOutputStream);
                break;
            case 19:
                this.y = new ArrayList(0);
                this.z = new ArrayList(0);
                break;
            case 28:
                this.y = new e71(1000L);
                this.z = lq7.M(10, new yk4(5));
                break;
            default:
                this.y = Choreographer.getInstance();
                this.z = Looper.myLooper();
                break;
        }
    }

    public static be1 t(InputStream inputStream) throws IOException {
        String str;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte b = dataInputStream.readByte();
        if (b == 1) {
            str = "arm64-v8a";
        } else if (b == 2) {
            str = "armeabi-v7a";
        } else if (b == 3) {
            str = "x86_64";
        } else {
            if (b != 4) {
                of7.n(pa3.g(b, "Unrecognized arch id: "));
                return null;
            }
            str = "x86";
        }
        int i = dataInputStream.readShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr = new byte[dataInputStream.readShort() & 65535];
            dataInputStream.readFully(bArr);
            arrayList.add(new String(bArr, StandardCharsets.UTF_8));
        }
        return new be1(str, arrayList);
    }

    @Override // defpackage.it2
    public c15 a(et2 et2Var, at2 at2Var) {
        return new d74(((it2) this.y).a(et2Var, at2Var), (List) this.z, 14, false);
    }

    @Override // defpackage.se
    public void b(iw4 iw4Var) {
        ((CopyOnWriteArrayList) this.y).remove(iw4Var);
    }

    @Override // defpackage.x76
    public w76 c(String str) {
        Throwable th;
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        de1 de1Var = (de1) this.z;
        if (!str.equals(":memory:")) {
            str = ((h41) de1Var.c).a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        kw1 kw1Var = new kw1(str, (de1Var.a || de1Var.b || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = kw1Var.a;
        reentrantLock.lock();
        ba5 ba5Var = kw1Var.b;
        if (ba5Var != null) {
            try {
                ba5Var.O0();
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
        }
        try {
            try {
                if (de1Var.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                w76 w76VarC = ((x76) this.y).c(str);
                if (de1Var.a) {
                    if (((h41) de1Var.c).g == c66.z) {
                        v05.K(w76VarC, "PRAGMA synchronous = NORMAL");
                    } else {
                        v05.K(w76VarC, "PRAGMA synchronous = FULL");
                    }
                    de1.f(w76VarC);
                    ((kx) de1Var.d).w(w76VarC);
                } else {
                    try {
                        de1Var.b = true;
                        de1.a(de1Var, w76VarC);
                        de1Var.b = false;
                    } catch (Throwable th3) {
                        de1Var.b = false;
                        throw th3;
                    }
                }
                if (ba5Var != null && (fileChannel2 = (FileChannel) ba5Var.y) != null) {
                    try {
                        fileChannel2.close();
                        ba5Var.y = null;
                    } catch (Throwable th4) {
                        ba5Var.y = null;
                        throw th4;
                    }
                }
                reentrantLock.unlock();
                return w76VarC;
            } catch (Throwable th5) {
                if (ba5Var != null && (fileChannel = (FileChannel) ba5Var.y) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        ba5Var.y = null;
                    }
                }
                throw th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        th = th6;
        try {
            if (z) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th7) {
            reentrantLock.unlock();
            throw th7;
        }
    }

    public void d(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.y).add(pa3.n(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // defpackage.x76
    public boolean e() {
        return ((x76) this.y).e();
    }

    public void f(iw4 iw4Var) {
        ((CopyOnWriteArrayList) this.y).add(iw4Var);
        re reVar = (re) ((WeakReference) this.z).get();
        if (reVar != null) {
            reVar.runOnUiThread(new e(iw4Var, 1, reVar));
        }
    }

    public void g(Object obj, String str) {
        HashMap map = (HashMap) this.y;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.z).remove(str);
    }

    @Override // defpackage.it2
    public c15 h() {
        return new d74(((it2) this.y).h(), (List) this.z, 14, false);
    }

    public byte[] i(ev1 ev1Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.z;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.y;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(ev1Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(ev1Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(ev1Var.c);
            dataOutputStream.writeLong(ev1Var.d);
            dataOutputStream.write(ev1Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            c82.o(e);
            return null;
        }
    }

    @Override // defpackage.jw5
    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        String str = ((Context) this.y).getApplicationInfo().sourceDir;
        if (!new File(str).exists()) {
            StringBuilder sbN = bv0.n("Base apk does not exist: ", str, ". ");
            ((sw) this.z).H(sbN);
            throw new oo4(sbN.toString(), unsatisfiedLinkError);
        }
        Log.w("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
        return false;
    }

    public uf4 k(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        is5 is5Var = new is5();
        is5Var.a = new ArrayList();
        List<nz4> list = (List) this.y;
        for (nz4 nz4Var : list) {
            arrayList.addAll(nz4Var.createInternalModules(reactApplicationContext));
            if (nz4Var instanceof cs5) {
                is5Var.a.add((cs5) nz4Var);
            }
        }
        arrayList.add(is5Var);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((nz4) it.next()).createSingletonModules(reactApplicationContext));
        }
        return new uf4(arrayList, arrayList2);
    }

    @Override // defpackage.fp2
    public Shader l(float f, float f2) throws Throwable {
        Throwable th;
        double d;
        double degrees;
        float[] fArr;
        Pair pair;
        Pair pair2;
        t73 t73Var = (t73) this.y;
        if (t73Var instanceof qr3) {
            degrees = ((qr3) t73Var).d;
            th = null;
            d = 270.0d;
        } else {
            if (!(t73Var instanceof rr3)) {
                c82.b();
                return null;
            }
            double d2 = f;
            th = null;
            d = 270.0d;
            double d3 = f2;
            int iOrdinal = ((rr3) t73Var).d.ordinal();
            if (iOrdinal == 0) {
                degrees = 90.0d - Math.toDegrees(Math.atan(d2 / d3));
            } else if (iOrdinal == 1) {
                degrees = Math.toDegrees(Math.atan(d2 / d3)) + 90.0d;
            } else if (iOrdinal == 2) {
                degrees = Math.toDegrees(Math.atan(d2 / d3)) + 270.0d;
            } else {
                if (iOrdinal != 3) {
                    c82.b();
                    return null;
                }
                degrees = Math.toDegrees(Math.atan(d3 / d2)) + 180.0d;
            }
        }
        double d4 = degrees % 360.0d;
        if (d4 < 0.0d) {
            d4 += 360.0d;
        }
        if (d4 == 0.0d) {
            pair = new Pair(new float[]{0.0f, f2}, new float[]{0.0f, 0.0f});
        } else {
            if (d4 == 90.0d) {
                pair2 = new Pair(new float[]{0.0f, 0.0f}, new float[]{f, 0.0f});
            } else if (d4 == 180.0d) {
                pair = new Pair(new float[]{0.0f, 0.0f}, new float[]{0.0f, f2});
            } else if (d4 == d) {
                pair2 = new Pair(new float[]{f, 0.0f}, new float[]{0.0f, 0.0f});
            } else {
                float fTan = (float) Math.tan(Math.toRadians(90.0d - d4));
                float f3 = (-1.0f) / fTan;
                float f4 = f2 / 2.0f;
                float f5 = f / 2.0f;
                if (d4 < 90.0d) {
                    fArr = new float[]{f5, f4};
                } else if (d4 < 180.0d) {
                    fArr = new float[]{f5, -f4};
                } else {
                    fArr = d4 < d ? new float[]{-f5, -f4} : new float[]{-f5, f4};
                }
                float f6 = fArr[1] - (fArr[0] * f3);
                float f7 = f6 / (fTan - f3);
                float f8 = (f3 * f7) + f6;
                pair = new Pair(new float[]{f5 - f7, f4 + f8}, new float[]{f5 + f7, f4 - f8});
            }
            pair = pair2;
        }
        float[] fArr2 = (float[]) pair.x;
        float[] fArr3 = (float[]) pair.y;
        float f9 = fArr3[0] - fArr2[0];
        float f10 = fArr3[1] - fArr2[1];
        ArrayList arrayListQ = x78.q((ArrayList) this.z, (float) Math.sqrt((f10 * f10) + (f9 * f9)));
        int[] iArr = new int[arrayListQ.size()];
        float[] fArr4 = new float[arrayListQ.size()];
        int i = 0;
        for (Object obj : arrayListQ) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw th;
            }
            rb5 rb5Var = (rb5) obj;
            Integer num = rb5Var.a;
            Float f11 = rb5Var.b;
            if (num != null && f11 != null) {
                iArr[i] = num.intValue();
                fArr4[i] = f11.floatValue();
            }
            i = i2;
        }
        return new LinearGradient(fArr2[0], fArr2[1], fArr3[0], fArr3[1], iArr, fArr4, Shader.TileMode.CLAMP);
    }

    public dq m(ue2 ue2Var, yn ynVar) {
        boolean zBooleanValue;
        ue2Var.getClass();
        int i = ue2Var.G;
        ynVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return dq.d;
        }
        Context context = (Context) this.y;
        Boolean bool = (Boolean) this.z;
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = to.m(context).getParameters("offloadVariableRateSupported");
                this.z = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.z = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) this.z).booleanValue();
        }
        String str = ue2Var.n;
        str.getClass();
        int iD = je4.d(str, ue2Var.k);
        if (iD == 0 || i2 < sq7.r(iD)) {
            return dq.d;
        }
        int iS = sq7.s(ue2Var.F);
        if (iS == 0) {
            return dq.d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i).setChannelMask(iS).setEncoding(iD).build();
            if (i2 < 31) {
                if (!e20.q(audioFormatBuild, ynVar.b())) {
                    return dq.d;
                }
                cq cqVar = new cq();
                cqVar.a = true;
                cqVar.c = zBooleanValue;
                return cqVar.a();
            }
            int iA = ym.a(audioFormatBuild, ynVar.b());
            if (iA == 0) {
                return dq.d;
            }
            cq cqVar2 = new cq();
            if (i2 > 32 && iA == 2) {
                z = true;
            }
            cqVar2.a = true;
            cqVar2.b = z;
            cqVar2.c = zBooleanValue;
            return cqVar2.a();
        } catch (IllegalArgumentException unused) {
            return dq.d;
        }
    }

    public File n() {
        if (((File) this.y) == null) {
            synchronized (this) {
                try {
                    if (((File) this.y) == null) {
                        String str = "PersistedInstallation." + ((l92) this.z).f() + ".json";
                        l92 l92Var = (l92) this.z;
                        l92Var.a();
                        File file = new File(l92Var.a.getNoBackupFilesDir(), str);
                        this.y = file;
                        if (file.exists()) {
                            return (File) this.y;
                        }
                        l92 l92Var2 = (l92) this.z;
                        l92Var2.a();
                        File file2 = new File(l92Var2.a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.y)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.y;
    }

    public ArrayList o(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.y;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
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

    public String p(rk3 rk3Var) {
        String str;
        synchronized (((e71) this.y)) {
            str = (String) ((e71) this.y).a(rk3Var);
        }
        if (str == null) {
            kc6 kc6Var = (kc6) ((t58) this.z).f();
            try {
                rk3Var.b(kc6Var.x);
                byte[] bArrDigest = kc6Var.x.digest();
                char[] cArr = hl0.b;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        byte b = bArrDigest[i];
                        int i2 = i * 2;
                        char[] cArr2 = hl0.a;
                        cArr[i2] = cArr2[(b & 255) >>> 4];
                        cArr[i2 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((t58) this.z).c(kc6Var);
            } catch (Throwable th) {
                ((t58) this.z).c(kc6Var);
                throw th;
            }
        }
        synchronized (((e71) this.y)) {
            ((e71) this.y).d(rk3Var, str);
        }
        return str;
    }

    public boolean q(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.y;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            boolean z = false;
            if (cursorZ.moveToFirst()) {
                z = cursorZ.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorZ.close();
            i66VarC.p();
        }
    }

    public void r(ju juVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", juVar.a);
            jSONObject.put("Status", bv0.y(juVar.b));
            jSONObject.put("AuthToken", juVar.c);
            jSONObject.put("RefreshToken", juVar.d);
            jSONObject.put("TokenCreationEpochInSecs", juVar.f);
            jSONObject.put("ExpiresInSecs", juVar.e);
            jSONObject.put("FisError", juVar.g);
            l92 l92Var = (l92) this.z;
            l92Var.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", l92Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(n())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void s(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.y;
        zu4 zu4VarK = zu4.k(i, 0, absSeekBar.getContext(), attributeSet, A);
        Drawable drawableH = zu4VarK.h(0);
        if (drawableH != null) {
            if (drawableH instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableH;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableX = x(animationDrawable.getFrame(i2), true);
                    drawableX.setLevel(10000);
                    animationDrawable2.addFrame(drawableX, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableH = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableH);
        }
        Drawable drawableH2 = zu4VarK.h(1);
        if (drawableH2 != null) {
            absSeekBar.setProgressDrawable(x(drawableH2, false));
        }
        zu4VarK.l();
    }

    public String toString() {
        switch (this.x) {
            case 11:
                return ((String) this.y) + "(" + ((String) this.z) + ")";
            case 25:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.z.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.y;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ju u() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(n());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = ju.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i3 = bv0.A(5)[iOptInt];
        if (i3 == 0) {
            of7.p("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i3 != 0) {
            return new ju(strOptString, i3, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i3 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        p70.r(sb, "Missing required properties:");
        return null;
    }

    public void v(String str) {
        ri1 ri1Var;
        synchronized (this) {
            try {
                ri1Var = (ri1) ((HashMap) this.y).get(str);
                xq7.j(ri1Var, "Argument must not be null");
                int i = ri1Var.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + ri1Var.b);
                }
                int i2 = i - 1;
                ri1Var.b = i2;
                if (i2 == 0) {
                    ri1 ri1Var2 = (ri1) ((HashMap) this.y).remove(str);
                    if (!ri1Var2.equals(ri1Var)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + ri1Var + ", but actually removed: " + ri1Var2 + ", safeKey: " + str);
                    }
                    k66 k66Var = (k66) this.z;
                    synchronized (((ArrayDeque) k66Var.x)) {
                        try {
                            if (((ArrayDeque) k66Var.x).size() < 10) {
                                ((ArrayDeque) k66Var.x).offer(ri1Var2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ri1Var.a.unlock();
    }

    public hn w() throws IOException {
        File file = (File) this.z;
        File file2 = (File) this.y;
        if (file2.exists()) {
            if (file.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file)) {
                q40.I("AtomicFile", "Couldn't rename file " + file2 + " to backup file " + file);
            }
        }
        try {
            return new hn(file2);
        } catch (FileNotFoundException e) {
            File parentFile = file2.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException(dr0.h(file2, "Couldn't create "), e);
            }
            try {
                return new hn(file2);
            } catch (FileNotFoundException e2) {
                throw new IOException(dr0.h(file2, "Couldn't create "), e2);
            }
        }
    }

    public Drawable x(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.z) == null) {
                this.z = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = x(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public /* synthetic */ be1(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public be1(int i, Object obj) {
        this.x = i;
        switch (i) {
            case 29:
                this.y = obj;
                this.z = Thread.currentThread();
                break;
            default:
                this.z = obj;
                this.y = new ArrayList();
                break;
        }
    }

    public be1(qa4 qa4Var, s85 s85Var) {
        this.x = 22;
        s85Var.getClass();
        this.y = qa4Var;
        this.z = s85Var;
    }

    public be1(WorkDatabase_Impl workDatabase_Impl) {
        this.x = 0;
        this.y = workDatabase_Impl;
        this.z = new ae1(workDatabase_Impl, false, 0);
    }

    public be1(String str, ArrayList arrayList) {
        this.x = 21;
        this.y = str;
        this.z = Collections.unmodifiableList(arrayList);
    }

    public be1(AbsSeekBar absSeekBar) {
        this.x = 1;
        this.y = absSeekBar;
    }

    public be1(File file) {
        this.x = 5;
        this.y = file;
        this.z = new File(file.getPath() + ".bak");
    }

    public be1(de1 de1Var, x76 x76Var) {
        this.x = 6;
        x76Var.getClass();
        this.z = de1Var;
        this.y = x76Var;
    }

    public be1(Context context) {
        this.x = 10;
        this.y = context == null ? null : context.getApplicationContext();
    }

    public be1(l92 l92Var) {
        this.x = 26;
        this.z = l92Var;
    }

    public be1(sa6 sa6Var, HashMap map, HashMap map2) {
        this.x = 2;
        this.y = sa6Var;
        this.z = map;
    }

    public be1(Animation animation) {
        this.x = 15;
        this.y = animation;
        this.z = null;
    }

    public be1(Animator animator) {
        this.x = 15;
        this.y = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.z = animatorSet;
        animatorSet.play(animator);
    }

    public /* synthetic */ be1(int i, boolean z) {
        this.x = i;
    }

    public be1(g06 g06Var, int[] iArr) {
        this.x = 24;
        this.y = e33.k(g06Var);
        this.z = iArr;
    }
}
