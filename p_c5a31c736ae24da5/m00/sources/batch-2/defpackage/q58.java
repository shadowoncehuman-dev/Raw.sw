package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.testranker.android.R;
import expo.modules.updates.db.UpdatesDatabase;
import io.sentry.a2;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class q58 {
    public static final af8 a = new af8(4);
    public static final af8 b = new af8(5);
    public static final ic3 c = new ic3("NONE", 1);
    public static final ic3 d = new ic3("PENDING", 1);

    public static zt3 A(jy1 jy1Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = jy1Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (jy1Var.a(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new zt3(1, 0, length, i);
    }

    public static final void A0(ReactApplicationContext reactApplicationContext, int i, String str, long j) {
        InspectorNetworkReporter.reportResponseEnd(str, j);
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.addNull();
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static ln7 B(ki0 ki0Var, u56 u56Var, u56 u56Var2) {
        u56Var.getClass();
        u56Var2.getClass();
        if (!(u56Var instanceof bq6)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(ki0Var);
            sb.append(", ");
            p70.q(bv0.e(iz5.a, ki0Var.getClass(), sb));
            return null;
        }
        if (u56Var2 instanceof bq6) {
            return l70.k((bq6) u56Var, (bq6) u56Var2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(ki0Var);
        sb2.append(", ");
        p70.q(bv0.e(iz5.a, ki0Var.getClass(), sb2));
        return null;
    }

    public static final void B0(ReactApplicationContext reactApplicationContext, int i, String str, String str2, int i2, Map map, long j) {
        str.getClass();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        InspectorNetworkReporter.reportResponseStart(str, str2 == null ? "" : str2, i2, map, j);
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i);
            writableArrayCreateArray.pushInt(i2);
            writableArrayCreateArray.pushMap(Arguments.fromBundle(bundle));
            writableArrayCreateArray.pushString(str2);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final yy6 C(if4 if4Var, if4 if4Var2) {
        if4Var.getClass();
        if4Var2.getClass();
        if4Var.p0().size();
        if4Var2.p0().size();
        List listP0 = if4Var.p0();
        listP0.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(((ai7) it.next()).o());
        }
        List listP1 = if4Var2.p0();
        listP1.getClass();
        ArrayList arrayList2 = new ArrayList(il0.j0(listP1, 10));
        Iterator it2 = listP1.iterator();
        while (it2.hasNext()) {
            bq6 bq6VarZ = ((ai7) it2.next()).Z();
            bq6VarZ.getClass();
            arrayList2.add(new xy6(bq6VarZ));
        }
        return new yy6(1, x14.a0(gl0.h1(arrayList, arrayList2)));
    }

    public static int D0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return ((eh7) fh7Var).getParameters().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return 0;
    }

    public static tx7 E(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                of7.n(pa3.i("Cannot create an instance of ", cls));
                return null;
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (tx7) objNewInstance;
            } catch (IllegalAccessException e) {
                a66.h(pa3.i("Cannot create an instance of ", cls), e);
                return null;
            } catch (InstantiationException e2) {
                a66.h(pa3.i("Cannot create an instance of ", cls), e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            a66.h(pa3.i("Cannot create an instance of ", cls), e3);
            return null;
        }
    }

    public static d50 E0(Context context, ReadableMap readableMap) {
        Integer num;
        Integer numValueOf;
        if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
            return null;
        }
        float f = (float) readableMap.getDouble("offsetX");
        float f2 = (float) readableMap.getDouble("offsetY");
        if (readableMap.hasKey("color")) {
            ReadableType type = readableMap.getType("color");
            int i = c50.a[type.ordinal()];
            if (i == 1) {
                numValueOf = Integer.valueOf(readableMap.getInt("color"));
            } else {
                if (i != 2) {
                    throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                }
                numValueOf = ColorPropConverter.getColor(readableMap.getMap("color"), context);
            }
            num = numValueOf;
        } else {
            num = null;
        }
        return new d50(f, f2, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [do3] */
    public static final o58 F(Context context, hp0 hp0Var) {
        b66 b66VarK;
        context.getClass();
        ExecutorService executorService = (ExecutorService) hp0Var.f;
        fk6 fk6Var = new fk6();
        fk6Var.z = new Handler(Looper.getMainLooper());
        fk6Var.A = new h30(2, fk6Var);
        tj6 tj6Var = new tj6(executorService, 0);
        fk6Var.x = tj6Var;
        fk6Var.y = to.h(tj6Var);
        final Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        tj6 tj6Var2 = (tj6) fk6Var.x;
        tj6Var2.getClass();
        ck4 ck4Var = (ck4) hp0Var.g;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        ck4Var.getClass();
        if (z) {
            b66VarK = new b66(applicationContext, WorkDatabase.class, null);
            b66VarK.i = true;
        } else {
            b66VarK = u53.k(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            b66VarK.h = new u37() { // from class: do3
                @Override // defpackage.u37
                public v37 e(ip6 ip6Var) {
                    String str = (String) ip6Var.d;
                    w50 w50Var = (w50) ip6Var.e;
                    w50Var.getClass();
                    if (str != null && str.length() != 0) {
                        return new yi2(applicationContext, str, w50Var, true, true);
                    }
                    p70.s("Must set a non-null database name to a configuration that uses the no backup directory.");
                    return null;
                }
            };
        }
        b66VarK.f = tj6Var2;
        b66VarK.d.add(new oi0(ck4Var));
        b66VarK.a(new ge4[]{he4.h});
        b66VarK.a(new ge4[]{new e36(applicationContext, 2, 3)});
        b66VarK.a(new ge4[]{he4.i});
        b66VarK.a(new ge4[]{he4.j});
        b66VarK.a(new ge4[]{new e36(applicationContext, 5, 6)});
        b66VarK.a(new ge4[]{he4.k});
        b66VarK.a(new ge4[]{he4.l});
        b66VarK.a(new ge4[]{he4.m});
        b66VarK.a(new ge4[]{new e36(applicationContext)});
        b66VarK.a(new ge4[]{new e36(applicationContext, 10, 11)});
        b66VarK.a(new ge4[]{he4.d});
        b66VarK.a(new ge4[]{he4.e});
        b66VarK.a(new ge4[]{he4.f});
        b66VarK.a(new ge4[]{he4.g});
        b66VarK.p = false;
        b66VarK.q = true;
        WorkDatabase workDatabase = (WorkDatabase) b66VarK.b();
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        r57 r57Var = new r57(applicationContext2, fk6Var);
        sb5 sb5Var = new sb5(context.getApplicationContext(), hp0Var, fk6Var, workDatabase);
        int i = p58.x;
        String str = td6.a;
        t57 t57Var = new t57(context, workDatabase, hp0Var);
        sz4.a(context, SystemJobService.class, true);
        fa2.m().a(td6.a, "Created SystemJobScheduler and enabled SystemJobService");
        return new o58(context.getApplicationContext(), hp0Var, fk6Var, workDatabase, hl0.T(new qd6[]{t57Var, new rp2(context, hp0Var, r57Var, sb5Var, new b57(sb5Var, fk6Var), fk6Var)}), sb5Var, r57Var);
    }

    public static Set F0(ki0 ki0Var, u56 u56Var) {
        eh7 eh7VarX = ki0Var.x(u56Var);
        if (eh7VarX instanceof q63) {
            return ((q63) eh7VarX).a;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
        return null;
    }

    public static ei7 G0(hd0 hd0Var) {
        hd0Var.getClass();
        if (hd0Var instanceof fo4) {
            return ((fo4) hd0Var).a;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(hd0Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, hd0Var.getClass(), sb));
        return null;
    }

    public static String H(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i2)) != -1) {
            sb.append(str.substring(i2, iIndexOf));
            sb.append(objArr[i]);
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append(str.substring(i2));
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i3 = i + 1; i3 < objArr.length; i3++) {
                sb.append(", ");
                sb.append(objArr[i3]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final ByteBuffer H0(ByteBuffer byteBuffer, InputStream inputStream) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStream.available() + byteBuffer.remaining());
        byteBufferAllocateDirect.put(byteBuffer);
        ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStream);
        while (byteBufferAllocateDirect.hasRemaining() && readableByteChannelNewChannel.read(byteBufferAllocateDirect) >= 0) {
        }
        byte[] bArrT = a51.t(inputStream);
        if (!byteBufferAllocateDirect.hasRemaining() && bArrT.length == 0) {
            byteBufferAllocateDirect.rewind();
            return byteBufferAllocateDirect;
        }
        byteBufferAllocateDirect.flip();
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(byteBufferAllocateDirect.remaining() + bArrT.length);
        byteBufferAllocateDirect2.put(byteBufferAllocateDirect);
        byteBufferAllocateDirect2.put(bArrT);
        byteBufferAllocateDirect2.rewind();
        return byteBufferAllocateDirect2;
    }

    public static ei7 I(zn3 zn3Var, int i) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            return (ei7) ((vn3) zn3Var).z().get(i);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return null;
    }

    public static final void I0(bo7 bo7Var, UpdatesDatabase updatesDatabase, File file, rn7 rn7Var, zu4 zu4Var) {
        updatesDatabase.getClass();
        if (rn7Var == null) {
            Log.d("q58", "Tried to reap while no update was launched; aborting");
            return;
        }
        ArrayList<rn7> arrayListC = updatesDatabase.y().c();
        int i = hj7.g;
        JSONObject jSONObjectR = hj7.r(m93.B, updatesDatabase, bo7Var);
        fa2 fa2Var = (fa2) zu4Var.A;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (rn7 rn7Var2 : arrayListC) {
            if (t73.d(rn7Var2.d, rn7Var.d) && rn7Var2.b.before(rn7Var.b)) {
                arrayList.add(rn7Var2);
                arrayList2.add(rn7Var2);
            }
        }
        int i2 = fa2Var.x - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (vv.y((rn7) obj, jSONObjectR)) {
                arrayList3.add(obj);
            }
        }
        Set setE1 = gl0.e1(gl0.X0(i2, gl0.W0(arrayList3, new y94(16))));
        if (setE1.size() < i2) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (!setE1.contains((rn7) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            setE1.addAll(gl0.X0(i2 - setE1.size(), gl0.W0(arrayList4, new y94(17))));
        }
        arrayList.removeAll(setE1);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((rn7) obj3).i != vn7.z) {
                arrayList5.add(obj3);
            }
        }
        updatesDatabase.y().a(arrayList5);
        nl nlVarW = updatesDatabase.w();
        e66 e66Var = nlVarW.a;
        e66Var.c();
        try {
            ArrayList<ql> arrayListB = nlVarW.b();
            e66Var.u();
            e66Var.h();
            ArrayList<ql> arrayList6 = new ArrayList();
            for (ql qlVar : arrayListB) {
                if (qlVar.l) {
                    String str = qlVar.i;
                    if (str != null && !u17.h0(str, "file:///android_res/", false) && !u17.h0(str, "file:///android_asset/", false)) {
                        if (tp7.d(str)) {
                            File file2 = new File(file, str);
                            try {
                                if (file2.exists() && !file2.delete()) {
                                    Log.e("q58", "Failed to delete asset with URL " + qlVar.d + " at path " + file2);
                                    arrayList6.add(qlVar);
                                }
                            } catch (Exception e) {
                                Log.e("q58", "Failed to delete asset with URL " + qlVar.d + " at path " + file2, e);
                                arrayList6.add(qlVar);
                            }
                        } else {
                            Log.e("q58", "Refusing to delete asset with URL " + qlVar.d + " at unsafe path " + str);
                        }
                    }
                } else {
                    Log.e("q58", "Tried to delete asset with URL " + qlVar.d + " but it was not marked for deletion");
                }
            }
            for (ql qlVar2 : arrayList6) {
                File file3 = new File(file, qlVar2.i);
                try {
                    if (file3.exists() && !file3.delete()) {
                        Log.e("q58", "Retried and failed again deleting asset with URL " + qlVar2.d + " at path " + file3);
                    }
                } catch (Exception e2) {
                    Log.e("q58", "Retried and failed again deleting asset with URL " + qlVar2.d + " at path " + file3, e2);
                }
            }
        } catch (Throwable th) {
            e66Var.h();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0178 */
    /* JADX WARN: Code duplicated, block: B:114:0x017c */
    /* JADX WARN: Code duplicated, block: B:119:0x018f */
    /* JADX WARN: Code duplicated, block: B:128:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:129:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab */
    /* JADX WARN: Code duplicated, block: B:90:0x013a */
    public static sz2 K(InputStream inputStream) throws IOException {
        int iU;
        boolean z;
        sz2 sz2Var;
        sz2 sz2Var2;
        inputStream.getClass();
        tz2 tz2Var = (tz2) tz2.d.getValue();
        tz2Var.getClass();
        int i = tz2Var.a;
        byte[] bArr = new byte[i];
        if (inputStream.markSupported()) {
            try {
                inputStream.mark(i);
                iU = l70.u(inputStream, bArr, i);
                inputStream.reset();
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        } else {
            iU = l70.u(inputStream, bArr, i);
        }
        tz2Var.b.getClass();
        int i2 = 0;
        if (iU >= 20) {
            byte[] bArr2 = k28.a;
            if (k28.b(0, bArr, bArr2)) {
                byte[] bArr3 = k28.b;
                if (k28.b(8, bArr, bArr3)) {
                    if (iU < 20 || !k28.b(0, bArr, bArr2) || !k28.b(8, bArr, bArr3)) {
                        a66.m("Check failed.");
                        sz2Var = null;
                    } else if (k28.b(12, bArr, k28.c)) {
                        sz2Var = i91.f;
                    } else if (k28.b(12, bArr, k28.d)) {
                        sz2Var = i91.g;
                    } else if (iU >= 21) {
                        byte[] bArr4 = k28.e;
                        if (k28.b(12, bArr, bArr4)) {
                            boolean zB = k28.b(12, bArr, bArr4);
                            boolean z2 = (bArr[20] & 2) == 2;
                            if (zB && z2) {
                                sz2Var = i91.j;
                            } else {
                                sz2Var = (k28.b(12, bArr, bArr4) && ((bArr[20] & 16) == 16)) ? i91.i : i91.h;
                            }
                        } else {
                            sz2Var = sz2.c;
                        }
                    } else {
                        sz2Var = sz2.c;
                    }
                }
            }
            if (t73.d(sz2Var, i91.m) && !tz2Var.c) {
                sz2Var = sz2.c;
            }
            sz2Var2 = sz2.c;
            if (sz2Var != sz2Var2) {
                return sz2Var;
            }
            return sz2Var2;
        }
        byte[] bArr5 = k28.a;
        byte[] bArr6 = h91.b;
        if (iU < 3 || !lq7.z(0, bArr, bArr6)) {
            byte[] bArr7 = h91.d;
            if (iU >= 8 && lq7.z(0, bArr, bArr7)) {
                sz2Var = i91.b;
            } else if (iU >= 6 && (lq7.L(bArr, h91.f) || lq7.L(bArr, h91.g))) {
                sz2Var = i91.c;
            } else {
                byte[] bArr8 = h91.h;
                if (iU < bArr8.length ? false : lq7.z(0, bArr, bArr8)) {
                    sz2Var = i91.d;
                } else {
                    byte[] bArr9 = h91.j;
                    if (iU < bArr9.length ? false : lq7.z(0, bArr, bArr9)) {
                        sz2Var = i91.e;
                    } else {
                        if (iU >= 12) {
                            if ((bArr.length < 4 ? -1 : ((bArr[1] & 255) << 16) | ((bArr[0] & 255) << 24) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) >= 8 && lq7.z(4, bArr, h91.r)) {
                                z = lq7.z(8, bArr, h91.s);
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            sz2Var = i91.n;
                        } else if (iU >= 12 && bArr[3] >= 8 && lq7.z(4, bArr, h91.l)) {
                            byte[][] bArr10 = h91.m;
                            int length = bArr10.length;
                            while (true) {
                                if (i2 < length) {
                                    if (lq7.z(8, bArr, bArr10[i2])) {
                                        sz2Var = i91.k;
                                    } else {
                                        i2++;
                                    }
                                } else if (iU < 4 && lq7.L(bArr, h91.q)) {
                                    sz2Var = i91.m;
                                } else if (iU >= h91.p || !(lq7.L(bArr, h91.n) || lq7.L(bArr, h91.o))) {
                                    sz2Var = sz2.c;
                                } else {
                                    sz2Var = i91.l;
                                }
                            }
                        } else if (iU < 4) {
                            if (iU >= h91.p) {
                                sz2Var = sz2.c;
                            } else {
                                sz2Var = sz2.c;
                            }
                        } else if (iU >= h91.p) {
                            sz2Var = sz2.c;
                        } else {
                            sz2Var = sz2.c;
                        }
                    }
                }
            }
        } else {
            sz2Var = i91.a;
        }
        if (t73.d(sz2Var, i91.m)) {
            sz2Var = sz2.c;
        }
        sz2Var2 = sz2.c;
        if (sz2Var != sz2Var2) {
            return sz2Var;
        }
        return sz2Var2;
    }

    public static ai7 L(fh7 fh7Var, int i) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            Object obj = ((eh7) fh7Var).getParameters().get(i);
            obj.getClass();
            return (ai7) obj;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return null;
    }

    public static List M(fh7 fh7Var) {
        if (fh7Var instanceof eh7) {
            List parameters = ((eh7) fh7Var).getParameters();
            parameters.getClass();
            return parameters;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return null;
    }

    public static ln7 O(ki0 ki0Var, ei7 ei7Var) {
        ei7Var.getClass();
        if (ki0Var.c0(ei7Var)) {
            return null;
        }
        if (ei7Var instanceof ei7) {
            return ei7Var.b().d0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ei7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, ei7Var.getClass(), sb));
        return null;
    }

    public static ai7 P(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            li0 li0VarA = ((eh7) fh7Var).a();
            if (li0VarA instanceof ai7) {
                return (ai7) li0VarA;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return null;
    }

    public static qi7 Q(ei7 ei7Var) {
        ei7Var.getClass();
        if (ei7Var instanceof ei7) {
            fs7 fs7VarA = ei7Var.a();
            fs7VarA.getClass();
            return ej2.g(fs7VarA);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ei7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, ei7Var.getClass(), sb));
        return null;
    }

    public static boolean R(zn3 zn3Var, nf2 nf2Var) {
        zn3Var.getClass();
        nf2Var.getClass();
        if (zn3Var instanceof vn3) {
            return ((vn3) zn3Var).getAnnotations().p(nf2Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return false;
    }

    public static boolean S(ai7 ai7Var, fh7 fh7Var) {
        if (fh7Var == null ? true : fh7Var instanceof eh7) {
            return ml6.x(ai7Var, (eh7) fh7Var, null);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ai7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, ai7Var.getClass(), sb));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ji0 S0(ki0 ki0Var, u56 u56Var) {
        if (u56Var instanceof bq6) {
            vn3 vn3Var = (vn3) u56Var;
            return new ji0(ki0Var, new ji7(gh7.b.j(vn3Var.L(), vn3Var.z())));
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
        return null;
    }

    public static boolean T(u56 u56Var, u56 u56Var2) {
        u56Var.getClass();
        u56Var2.getClass();
        if (!(u56Var instanceof bq6)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(u56Var);
            sb.append(", ");
            p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
            return false;
        }
        if (u56Var2 instanceof bq6) {
            return ((bq6) u56Var).z() == ((bq6) u56Var2).z();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(u56Var2);
        sb2.append(", ");
        p70.q(bv0.e(iz5.a, u56Var2.getClass(), sb2));
        return false;
    }

    public static Collection T0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            Collection collectionB = ((eh7) fh7Var).b();
            collectionB.getClass();
            return collectionB;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return null;
    }

    public static fo4 U0(kd0 kd0Var) {
        if (kd0Var instanceof eo4) {
            return ((eo4) kd0Var).z;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(kd0Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, kd0Var.getClass(), sb));
        return null;
    }

    public static eh7 V0(u56 u56Var) {
        u56Var.getClass();
        if (u56Var instanceof bq6) {
            return ((bq6) u56Var).L();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
        return null;
    }

    public static bq6 W0(ab2 ab2Var) {
        if (ab2Var instanceof ab2) {
            return ab2Var.z;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ab2Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, ab2Var.getClass(), sb));
        return null;
    }

    public static boolean X(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return gn3.I((eh7) fh7Var, uy6.a);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static zn3 X0(ki0 ki0Var, zn3 zn3Var) {
        if (zn3Var instanceof u56) {
            return ki0Var.R((u56) zn3Var);
        }
        if (zn3Var instanceof ab2) {
            ab2 ab2Var = (ab2) zn3Var;
            return ki0Var.w0(ki0Var.R(ki0Var.w(ab2Var)), ki0Var.R(ki0Var.r(ab2Var)));
        }
        a66.m("sealed");
        return null;
    }

    public static boolean Y(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return ((eh7) fh7Var).a() instanceof if4;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static bq6 Y0(u56 u56Var, boolean z) {
        u56Var.getClass();
        if (u56Var instanceof bq6) {
            return ((bq6) u56Var).o0(z);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
        return null;
    }

    public static boolean Z(fh7 fh7Var) {
        if (fh7Var instanceof eh7) {
            li0 li0VarA = ((eh7) fh7Var).a();
            if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
            return (if4Var == null || if4Var.p() != ze4.y || if4Var.q() == wh0.z || if4Var.q() == wh0.A || if4Var.q() == wh0.B) ? false : true;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static void Z0(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iH1 = h1(parcel, i);
        parcel.writeBundle(bundle);
        i1(parcel, iH1);
    }

    public static final uh0 a(String str) {
        nf2 nf2Var = ry6.a;
        return new uh0(ry6.h, vi4.e(str));
    }

    public static boolean a0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return ((eh7) fh7Var).c();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static void a1(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iH1 = h1(parcel, i);
        parcel.writeStrongBinder(iBinder);
        i1(parcel, iH1);
    }

    public static final uh0 b(String str) {
        nf2 nf2Var = ry6.a;
        return new uh0(ry6.a, vi4.e(str));
    }

    public static boolean b0(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            return a51.n((vn3) zn3Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return false;
    }

    public static void b1(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int iH1 = h1(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        i1(parcel, iH1);
    }

    public static final uh0 c(String str) {
        nf2 nf2Var = ry6.a;
        return new uh0(ry6.c, vi4.e(str));
    }

    public static boolean c0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            li0 li0VarA = ((eh7) fh7Var).a();
            if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
            return (if4Var != null ? if4Var.k0() : null) instanceof z43;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static void c1(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int iH1 = h1(parcel, i);
        parcel.writeString(str);
        i1(parcel, iH1);
    }

    public static final void d(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iQ = y14.Q(il0.j0(setEntrySet, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
    }

    public static boolean d0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return fh7Var instanceof q63;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static void d1(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iH1 = h1(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        i1(parcel, iH1);
    }

    public static final uh0 e(vi4 vi4Var) {
        nf2 nf2Var = ry6.a;
        uh0 uh0Var = ry6.l;
        return new uh0(uh0Var.a, vi4.e(vi4Var.c().concat(uh0Var.f().c())));
    }

    public static boolean e0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return fh7Var instanceof o73;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static void e1(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iH1 = h1(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        i1(parcel, iH1);
    }

    public static final uh0 f(String str) {
        nf2 nf2Var = ry6.a;
        return new uh0(ry6.b, vi4.e(str));
    }

    public static boolean f0(zn3 zn3Var) {
        zn3Var.getClass();
        return (zn3Var instanceof bq6) && ((bq6) zn3Var).N();
    }

    public static int f1(int i) {
        int[] iArr = {1, 2, 3};
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }

    public static final uh0 g(uh0 uh0Var) {
        nf2 nf2Var = ry6.a;
        return new uh0(ry6.a, vi4.e("U".concat(uh0Var.f().c())));
    }

    public static boolean g0(byte b2) {
        return b2 > -65;
    }

    public static void g1(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static boolean h(fh7 fh7Var, fh7 fh7Var2) {
        fh7Var.getClass();
        fh7Var2.getClass();
        if (!(fh7Var instanceof eh7)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(fh7Var);
            sb.append(", ");
            p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
            return false;
        }
        if (fh7Var2 instanceof eh7) {
            return fh7Var.equals(fh7Var2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(fh7Var2);
        sb2.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var2.getClass(), sb2));
        return false;
    }

    public static boolean h0(fh7 fh7Var) {
        fh7Var.getClass();
        if (fh7Var instanceof eh7) {
            return gn3.I((eh7) fh7Var, uy6.b);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(fh7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, fh7Var.getClass(), sb));
        return false;
    }

    public static int h1(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static int i(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            return ((vn3) zn3Var).z().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return 0;
    }

    public static boolean i0(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            return oi7.e((vn3) zn3Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return false;
    }

    public static void i1(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static yg7 j(u56 u56Var) {
        u56Var.getClass();
        if (u56Var instanceof bq6) {
            return (yg7) u56Var;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j0(dq6 dq6Var) {
        if (dq6Var instanceof vn3) {
            return gn3.G((vn3) dq6Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(dq6Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, dq6Var.getClass(), sb));
        return false;
    }

    public static kd0 k(ki0 ki0Var, dq6 dq6Var) {
        dq6Var.getClass();
        if (dq6Var instanceof bq6) {
            if (dq6Var instanceof fq6) {
                return ki0Var.F(((fq6) dq6Var).y);
            }
            if (dq6Var instanceof eo4) {
                return (eo4) dq6Var;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(dq6Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, dq6Var.getClass(), sb));
        return null;
    }

    public static boolean k0(kd0 kd0Var) {
        if (kd0Var instanceof eo4) {
            return ((eo4) kd0Var).D;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(kd0Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, kd0Var.getClass(), sb));
        return false;
    }

    public static sc1 l(u56 u56Var) {
        u56Var.getClass();
        if (u56Var instanceof bq6) {
            if (u56Var instanceof sc1) {
                return (sc1) u56Var;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
        return null;
    }

    public static boolean l0(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            return zn3Var instanceof fm5;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return false;
    }

    public static ab2 m(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            ln7 ln7VarD0 = ((vn3) zn3Var).d0();
            if (ln7VarD0 instanceof ab2) {
                return (ab2) ln7VarD0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return null;
    }

    public static boolean m0(ei7 ei7Var) {
        ei7Var.getClass();
        if (ei7Var instanceof ei7) {
            return ei7Var.c();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ei7Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, ei7Var.getClass(), sb));
        return false;
    }

    public static bq6 n(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            ln7 ln7VarD0 = ((vn3) zn3Var).d0();
            if (ln7VarD0 instanceof bq6) {
                return (bq6) ln7VarD0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return null;
    }

    public static void n0(u56 u56Var) {
        u56Var.getClass();
        if (u56Var instanceof bq6) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
    }

    public static xy6 o(zn3 zn3Var) {
        zn3Var.getClass();
        if (zn3Var instanceof vn3) {
            return new xy6((vn3) zn3Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return null;
    }

    public static void o0(u56 u56Var) {
        u56Var.getClass();
        if (u56Var instanceof bq6) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(u56Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
    }

    public static bq6 p0(ab2 ab2Var) {
        if (ab2Var instanceof ab2) {
            return ab2Var.y;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ab2Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, ab2Var.getClass(), sb));
        return null;
    }

    public static bq6 q(u56 u56Var) {
        List listZ;
        ArrayList arrayList;
        ao3 ao3Var;
        if (!(u56Var instanceof bq6)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(u56Var);
            sb.append(", ");
            p70.q(bv0.e(iz5.a, u56Var.getClass(), sb));
            return null;
        }
        bq6 bq6Var = (bq6) u56Var;
        if (bq6Var.z().size() == bq6Var.L().getParameters().size() && ((listZ = bq6Var.z()) == null || !listZ.isEmpty())) {
            Iterator it = listZ.iterator();
            while (it.hasNext()) {
                fs7 fs7VarA = ((ei7) it.next()).a();
                fs7 fs7Var = fs7.z;
                if (fs7VarA != fs7Var) {
                    List parameters = bq6Var.L().getParameters();
                    parameters.getClass();
                    ArrayList<Pair> arrayListH1 = gl0.h1(listZ, parameters);
                    arrayList = new ArrayList(il0.j0(arrayListH1, 10));
                    for (Pair pair : arrayListH1) {
                        ei7 xy6Var = (ei7) pair.x;
                        ai7 ai7Var = (ai7) pair.y;
                        if (xy6Var.a() != fs7Var) {
                            ln7 ln7VarD0 = (xy6Var.c() || xy6Var.a() != fs7.A) ? null : xy6Var.b().d0();
                            ai7Var.getClass();
                            xy6Var = new xy6(new eo4(ed0.x, new fo4(xy6Var, null, ai7Var, 6), ln7VarD0, null, false, 56));
                        }
                        arrayList.add(xy6Var);
                    }
                    ji7 ji7Var = new ji7(gh7.b.j(bq6Var.L(), arrayList));
                    int size = listZ.size();
                    for (int i = 0; i < size; i++) {
                        ei7 ei7Var = (ei7) listZ.get(i);
                        ei7 ei7Var2 = (ei7) arrayList.get(i);
                        if (ei7Var.a() != fs7Var) {
                            List upperBounds = ((ai7) bq6Var.L().getParameters().get(i)).getUpperBounds();
                            upperBounds.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (true) {
                                boolean zHasNext = it2.hasNext();
                                ao3Var = ao3.a;
                                if (!zHasNext) {
                                    break;
                                }
                                arrayList2.add(ao3Var.a(ji7Var.f((vn3) it2.next(), fs7Var).d0()));
                            }
                            if (!ei7Var.c() && ei7Var.a() == fs7.B) {
                                arrayList2.add(ao3Var.a(ei7Var.b().d0()));
                            }
                            vn3 vn3VarB = ei7Var2.b();
                            vn3VarB.getClass();
                            fo4 fo4Var = ((eo4) vn3VarB).z;
                            fo4Var.getClass();
                            fo4Var.b = new if1(2, arrayList2);
                        }
                    }
                }
            }
            arrayList = null;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return l70.G(bq6Var.J(), bq6Var.L(), arrayList, bq6Var.N());
        }
        return null;
    }

    public static ln7 q0(kd0 kd0Var) {
        if (kd0Var instanceof eo4) {
            return ((eo4) kd0Var).A;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(kd0Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, kd0Var.getClass(), sb));
        return null;
    }

    public static ed0 r(kd0 kd0Var) {
        if (kd0Var instanceof eo4) {
            return ((eo4) kd0Var).y;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(kd0Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, kd0Var.getClass(), sb));
        return null;
    }

    public static ln7 r0(zn3 zn3Var) {
        if (zn3Var instanceof ln7) {
            return pb6.I((ln7) zn3Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zn3Var);
        sb.append(", ");
        p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb));
        return null;
    }

    public static void s(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        a66.i();
    }

    public static final LinkedHashMap s0(fr2 fr2Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = fr2Var.size();
        for (int i = 0; i < size; i++) {
            String strB = fr2Var.b(i);
            if (linkedHashMap.containsKey(strB)) {
                linkedHashMap.put(strB, linkedHashMap.get(strB) + ", " + fr2Var.f(i));
            } else {
                linkedHashMap.put(strB, fr2Var.f(i));
            }
        }
        return linkedHashMap;
    }

    public static void t(String str, boolean z) {
        if (z) {
            return;
        }
        p70.s(str);
    }

    public static void u(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        p70.s(H(str, objArr));
    }

    public static final void u0(ReactApplicationContext reactApplicationContext, int i, String str, WritableMap writableMap, byte[] bArr) {
        writableMap.getClass();
        bArr.getClass();
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        InspectorNetworkReporter.maybeStoreResponseBody(str, strEncodeToString, true);
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i);
            writableArrayCreateArray.pushMap(writableMap);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static void v(Object obj, String str) {
        if (obj != null) {
            return;
        }
        of7.p(str);
    }

    public static final void v0(ReactApplicationContext reactApplicationContext, int i, String str, String str2, String str3) {
        str3.getClass();
        InspectorNetworkReporter.maybeStoreResponseBody(str, str2 == null ? "" : str2, str3.equals("base64"));
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.add(str2);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static void w(boolean z) {
        if (z) {
            return;
        }
        a2.f();
    }

    public static void y(w21 w21Var) {
        if (w21Var != null) {
            try {
                w21Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final void z0(ReactApplicationContext reactApplicationContext, int i, String str, String str2, Throwable th) {
        str.getClass();
        InspectorNetworkReporter.reportRequestFailed(str, false);
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.add(str2);
            if (t73.d(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public boolean C0() {
        return false;
    }

    public abstract String D();

    public abstract void G(boolean z);

    public abstract int J();

    public abstract void J0(ColorDrawable colorDrawable);

    public abstract void K0(boolean z);

    public abstract void L0(boolean z);

    public abstract void M0(float f);

    public abstract Context N();

    public abstract void N0(Drawable drawable);

    public abstract void O0(boolean z);

    public abstract void P0(CharSequence charSequence);

    public abstract void Q0(CharSequence charSequence);

    public lr7 R0(d74 d74Var) {
        return null;
    }

    public void U(w76 w76Var, Object obj) {
        w76Var.getClass();
        j86 j86VarB0 = w76Var.B0(D());
        try {
            p(j86VarB0, obj);
            j86VarB0.v0();
            j93.e(j86VarB0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public void V(w76 w76Var, ArrayList arrayList) {
        w76Var.getClass();
        j86 j86VarB0 = w76Var.B0(D());
        try {
            for (Object obj : arrayList) {
                if (obj != null) {
                    p(j86VarB0, obj);
                    j86VarB0.v0();
                    j86VarB0.reset();
                }
            }
            j93.e(j86VarB0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public boolean W() {
        return false;
    }

    public abstract void p(j86 j86Var, Object obj);

    public abstract void t0();

    public boolean x() {
        return false;
    }

    public abstract boolean x0(int i, KeyEvent keyEvent);

    public boolean y0(KeyEvent keyEvent) {
        return false;
    }

    public abstract boolean z();

    public void w0() {
    }
}
