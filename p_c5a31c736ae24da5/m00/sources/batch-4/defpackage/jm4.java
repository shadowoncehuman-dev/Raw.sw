package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.Window;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import com.facebook.react.runtime.ReactInstance;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.CookieHandler;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jm4 implements yb4, jv4, ko3, l26, i7, q21, du0, ib0, dd5, JSBundleLoaderDelegate {
    public static volatile jm4 A;
    public static final Object z = new Object();
    public final /* synthetic */ int x;
    public Object y;

    public jm4(int i, byte b) {
        this.x = i;
        switch (i) {
            case 21:
                this.y = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                Map map = Collections.EMPTY_MAP;
                this.y = Collections.EMPTY_LIST;
                break;
        }
    }

    public static String g(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public static String i(String str, j42 j42Var, boolean z2) {
        String strConcat = j42Var.x;
        if (z2) {
            strConcat = ".temp".concat(strConcat);
        }
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strConcat.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return dr0.j("lottie_cache_", strReplaceAll, strConcat);
    }

    public static jm4 m(Context context) {
        jm4 jm4Var;
        synchronized (z) {
            try {
                if (A == null) {
                    Context applicationContext = context.getApplicationContext();
                    jm4 jm4Var2 = new jm4((char) 0, 1);
                    s58 s58Var = new s58(20, false);
                    s58Var.y = applicationContext;
                    s58Var.z = applicationContext.getContentResolver();
                    jm4Var2.y = s58Var;
                    A = jm4Var2;
                }
                jm4Var = A;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jm4Var;
    }

    public List B(jv2 jv2Var) {
        String strSubstring;
        dr1 dr1Var = dr1.x;
        jv2Var.getClass();
        try {
            Map<String, List<String>> map = ((CookieHandler) this.y).get(jv2Var.i(), er1.x);
            map.getClass();
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                    value.getClass();
                    if (value.isEmpty()) {
                        continue;
                    } else {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            str.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            int length = str.length();
                            int i = 0;
                            while (i < length) {
                                int iF = rq7.f(str, i, length, ";,");
                                int iE = rq7.e(str, '=', i, iF);
                                int iM = rq7.m(i, iE, str);
                                String strSubstring2 = str.substring(iM, rq7.n(iM, iE, str));
                                if (!u17.h0(strSubstring2, "$", false)) {
                                    if (iE < iF) {
                                        int iM2 = rq7.m(iE + 1, iF, str);
                                        strSubstring = str.substring(iM2, rq7.n(iM2, iF, str));
                                    } else {
                                        strSubstring = "";
                                    }
                                    if (u17.h0(strSubstring, "\"", false) && u17.a0(strSubstring, "\"", false)) {
                                        strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                                    }
                                    if (!t73.d(m17.O0(strSubstring2).toString(), strSubstring2)) {
                                        p70.s("name is not trimmed");
                                        return null;
                                    }
                                    if (!t73.d(m17.O0(strSubstring).toString(), strSubstring)) {
                                        p70.s("value is not trimmed");
                                        return null;
                                    }
                                    String str2 = jv2Var.d;
                                    str2.getClass();
                                    String strH = zj4.H(str2);
                                    if (strH == null) {
                                        p70.s("unexpected domain: ".concat(str2));
                                        return null;
                                    }
                                    arrayList2.add(new cu0(strSubstring2, strSubstring, 253402300799999L, strH, "/", false, false, false, false));
                                }
                                i = iF + 1;
                            }
                            arrayList.addAll(arrayList2);
                        }
                    }
                }
            }
            if (arrayList == null) {
                return dr1Var;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
            return listUnmodifiableList;
        } catch (IOException e) {
            j45 j45Var = j45.a;
            j45 j45Var2 = j45.a;
            StringBuilder sb = new StringBuilder("Loading cookies failed for ");
            jv2 jv2VarH = jv2Var.h("/...");
            jv2VarH.getClass();
            sb.append(jv2VarH);
            String string = sb.toString();
            j45Var2.getClass();
            j45.i(string, 5, e);
            return dr1Var;
        }
    }

    public void D(xa0 xa0Var, l46 l46Var) {
        xc0 xc0Var = (xc0) this.y;
        if (!l46Var.a.i()) {
            xc0Var.resumeWith(new z46(new bv2(l46Var)));
            return;
        }
        Object obj = l46Var.b;
        if (obj != null) {
            xc0Var.resumeWith(obj);
            return;
        }
        Object objCast = u83.class.cast(((Map) xa0Var.q0().C).get(u83.class));
        objCast.getClass();
        u83 u83Var = (u83) objCast;
        xc0Var.resumeWith(new z46(new qn3("Response from " + u83Var.a.getName() + '.' + u83Var.c.getName() + " was null but response body type was declared as non-null")));
    }

    public void P(xa0 xa0Var, Throwable th) {
        ((xc0) this.y).resumeWith(new z46(th));
    }

    public boolean Q(jb4 jb4Var) {
        Window.Callback callback;
        qf qfVar = (qf) this.y;
        if (jb4Var != jb4Var.k() || !qfVar.c0 || (callback = qfVar.I.getCallback()) == null || qfVar.n0) {
            return true;
        }
        callback.onMenuOpened(108, jb4Var);
        return true;
    }

    public void T(Object obj) {
        p00 p00Var = (p00) this.y;
        if (((Boolean) obj).booleanValue()) {
            p00Var.a0(1);
            p00Var.b0();
            x00 x00Var = p00Var.u0;
            if (x00Var.v == null) {
                x00Var.v = new gi4();
            }
            x00.h(x00Var.v, Boolean.FALSE);
        }
    }

    @Override // defpackage.ko3
    public void a(Exception exc) {
        qt1 qt1Var = (qt1) this.y;
        qt1Var.post(new e(qt1Var, 23, exc));
    }

    public void b(jb4 jb4Var, boolean z2) {
        pf pfVar;
        qf qfVar = (qf) this.y;
        jb4 jb4VarK = jb4Var.k();
        int i = 0;
        boolean z3 = jb4VarK != jb4Var;
        if (z3) {
            jb4Var = jb4VarK;
        }
        pf[] pfVarArr = qfVar.i0;
        int length = pfVarArr != null ? pfVarArr.length : 0;
        while (true) {
            if (i < length) {
                pfVar = pfVarArr[i];
                if (pfVar != null && pfVar.h == jb4Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                pfVar = null;
                break;
            }
        }
        if (pfVar != null) {
            if (!z3) {
                qfVar.t(pfVar, z2);
            } else {
                qfVar.r(pfVar.a, pfVar, jb4VarK);
                qfVar.t(pfVar, true);
            }
        }
    }

    public void c() {
        ((rw5) this.y).i();
    }

    public Object d() {
        rw5 rw5Var = (rw5) this.y;
        rw5Var.reset();
        return rw5Var;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0297 */
    public void e(int i, int i2, b12 b12Var) throws b15 {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long j;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        v34 v34Var = (v34) this.y;
        gs7 gs7Var = v34Var.b;
        SparseArray sparseArray = v34Var.c;
        y05 y05Var = v34Var.k;
        y05 y05Var2 = v34Var.i;
        int i14 = 2;
        int i15 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (v34Var.O != 2) {
                    return;
                }
                u34 u34Var = (u34) sparseArray.get(v34Var.U);
                int i16 = v34Var.X;
                y05 y05Var3 = v34Var.p;
                if (i16 != 4 || !"V_VP9".equals(u34Var.c)) {
                    b12Var.t(i2);
                    return;
                } else {
                    y05Var3.K(i2);
                    b12Var.readFully(y05Var3.a, 0, i2);
                    return;
                }
            }
            if (i == 16877) {
                v34Var.h(i);
                u34 u34Var2 = v34Var.y;
                int i17 = u34Var2.h;
                if (i17 != 1685485123 && i17 != 1685480259) {
                    b12Var.t(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                u34Var2.P = bArr;
                b12Var.readFully(bArr, 0, i2);
                return;
            }
            if (i == 16981) {
                v34Var.h(i);
                byte[] bArr2 = new byte[i2];
                v34Var.y.j = bArr2;
                b12Var.readFully(bArr2, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                b12Var.readFully(bArr3, 0, i2);
                v34Var.h(i);
                v34Var.y.k = new od7(1, 0, 0, bArr3);
                return;
            }
            if (i == 21419) {
                Arrays.fill(y05Var.a, (byte) 0);
                b12Var.readFully(y05Var.a, 4 - i2, i2);
                y05Var.N(0);
                v34Var.A = (int) y05Var.C();
                return;
            }
            if (i == 25506) {
                v34Var.h(i);
                byte[] bArr4 = new byte[i2];
                v34Var.y.l = bArr4;
                b12Var.readFully(bArr4, 0, i2);
                return;
            }
            if (i != 30322) {
                throw b15.a(null, "Unexpected id: " + i);
            }
            v34Var.h(i);
            byte[] bArr5 = new byte[i2];
            v34Var.y.x = bArr5;
            b12Var.readFully(bArr5, 0, i2);
            return;
        }
        int i18 = 8;
        if (v34Var.O == 0) {
            v34Var.U = (int) gs7Var.h(b12Var, false, true, 8);
            v34Var.V = gs7Var.b;
            v34Var.Q = -9223372036854775807L;
            v34Var.O = 1;
            y05Var2.K(0);
        }
        u34 u34Var3 = (u34) sparseArray.get(v34Var.U);
        if (u34Var3 == null) {
            b12Var.t(i2 - v34Var.V);
            v34Var.O = 0;
            return;
        }
        u34Var3.a0.getClass();
        if (v34Var.O == 1) {
            v34Var.l(b12Var, 3);
            int i19 = (y05Var2.a[2] & 6) >> 1;
            if (i19 == 0) {
                v34Var.S = 1;
                int[] iArr2 = v34Var.T;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                }
                v34Var.T = iArr2;
                iArr2[0] = (i2 - v34Var.V) - 3;
            } else {
                v34Var.l(b12Var, 4);
                int i20 = (y05Var2.a[3] & 255) + 1;
                v34Var.S = i20;
                int[] iArr3 = v34Var.T;
                if (iArr3 == null) {
                    iArr3 = new int[i20];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i20) {
                        iArr3 = new int[Math.max(iArr3.length * 2, i20)];
                    }
                }
                v34Var.T = iArr3;
                if (i19 == 2) {
                    int i21 = (i2 - v34Var.V) - 4;
                    int i22 = v34Var.S;
                    Arrays.fill(iArr3, 0, i22, i21 / i22);
                } else {
                    if (i19 == 1) {
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = i3;
                        while (true) {
                            i10 = v34Var.S - 1;
                            iArr = v34Var.T;
                            if (i23 >= i10) {
                                break;
                            }
                            iArr[i23] = 0;
                            while (true) {
                                i11 = i25 + 1;
                                v34Var.l(b12Var, i11);
                                int i26 = y05Var2.a[i25] & 255;
                                int[] iArr4 = v34Var.T;
                                i12 = iArr4[i23] + i26;
                                iArr4[i23] = i12;
                                if (i26 != 255) {
                                    break;
                                } else {
                                    i25 = i11;
                                }
                            }
                            i24 += i12;
                            i23++;
                            i25 = i11;
                        }
                        iArr[i10] = ((i2 - v34Var.V) - i25) - i24;
                    } else {
                        if (i19 != 3) {
                            throw b15.a(null, "Unexpected lacing value: " + i19);
                        }
                        int i27 = 0;
                        int i28 = 0;
                        int i29 = i3;
                        while (true) {
                            int i30 = v34Var.S - 1;
                            int[] iArr5 = v34Var.T;
                            if (i27 >= i30) {
                                i4 = i14;
                                i5 = i15;
                                iArr5[i30] = ((i2 - v34Var.V) - i29) - i28;
                                break;
                            }
                            iArr5[i27] = i15;
                            int i31 = i29 + 1;
                            v34Var.l(b12Var, i31);
                            if (y05Var2.a[i29] == 0) {
                                throw b15.a(null, "No valid varint length mask found");
                            }
                            int i32 = i15;
                            while (true) {
                                if (i32 >= i18) {
                                    i6 = i18;
                                    i7 = i14;
                                    i8 = i15;
                                    j = 0;
                                    i9 = i31;
                                    break;
                                }
                                i6 = i18;
                                int i33 = 1 << (7 - i32);
                                i8 = i15;
                                if ((y05Var2.a[i29] & i33) != 0) {
                                    i9 = i31 + i32;
                                    v34Var.l(b12Var, i9);
                                    i7 = i14;
                                    j = (~i33) & y05Var2.a[i29] & 255;
                                    while (i31 < i9) {
                                        j = (j << i6) | ((long) (y05Var2.a[i31] & 255));
                                        i31++;
                                    }
                                    if (i27 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i32 * 7) + 6)) - 1;
                                    break;
                                }
                                i32++;
                                i15 = i8;
                                i18 = i6;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw b15.a(null, "EBML lacing sample size out of range.");
                            }
                            int i34 = (int) j;
                            int[] iArr6 = v34Var.T;
                            if (i27 != 0) {
                                i34 += iArr6[i27 - 1];
                            }
                            iArr6[i27] = i34;
                            i28 += i34;
                            i27++;
                            i29 = i9;
                            i15 = i8;
                            i18 = i6;
                            i14 = i7;
                        }
                    }
                    byte[] bArr6 = y05Var2.a;
                    v34Var.P = v34Var.n((bArr6[1] & 255) | (bArr6[i5] << 8)) + v34Var.M;
                    if (u34Var3.e != 1 || (i == 163 && (y05Var2.a[i4] & 128) == 128)) {
                        i13 = 1;
                    } else {
                        i13 = i5;
                    }
                    v34Var.W = i13;
                    v34Var.O = i4;
                    v34Var.R = i5;
                }
            }
            i4 = 2;
            i5 = 0;
            byte[] bArr7 = y05Var2.a;
            v34Var.P = v34Var.n((bArr7[1] & 255) | (bArr7[i5] << 8)) + v34Var.M;
            if (u34Var3.e != 1) {
                i13 = 1;
            } else {
                i13 = 1;
            }
            v34Var.W = i13;
            v34Var.O = i4;
            v34Var.R = i5;
        }
        if (i == 163) {
            while (true) {
                int i35 = v34Var.R;
                if (i35 >= v34Var.S) {
                    v34Var.O = 0;
                    return;
                }
                v34Var.i(u34Var3, ((long) ((v34Var.R * u34Var3.f) / 1000)) + v34Var.P, v34Var.W, v34Var.o(b12Var, u34Var3, v34Var.T[i35], false), 0);
                v34Var.R++;
            }
        } else {
            while (true) {
                int i36 = v34Var.R;
                if (i36 >= v34Var.S) {
                    return;
                }
                int[] iArr7 = v34Var.T;
                iArr7[i36] = v34Var.o(b12Var, u34Var3, iArr7[i36], true);
                v34Var.R++;
            }
        }
    }

    public void f(Bundle bundle) {
        ((cd5) this.y).resolve(bundle);
    }

    public void h(Object obj) {
        Map map = (Map) obj;
        kg2 kg2Var = (kg2) this.y;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        gg2 gg2Var = (gg2) kg2Var.F.pollFirst();
        if (gg2Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = gg2Var.x;
            if (kg2Var.c.y(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0115 */
    public ou4 j(li7 li7Var) {
        ou4 an0Var;
        String str;
        ou4 bu0Var;
        Type type = li7Var.b;
        Class cls = li7Var.a;
        Map map = Collections.EMPTY_MAP;
        ou4 vo4Var = null;
        if (map.get(type) != null) {
            q80.b();
            return null;
        }
        if (map.get(cls) != null) {
            q80.b();
            return null;
        }
        if (EnumSet.class.isAssignableFrom(cls)) {
            an0Var = new z98(9, type);
        } else {
            an0Var = cls == EnumMap.class ? new an0(type) : null;
        }
        if (an0Var != null) {
            return an0Var;
        }
        List list = Collections.EMPTY_LIST;
        ek8.r();
        if (Modifier.isAbstract(cls.getModifiers())) {
            bu0Var = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                vl8 vl8Var = nz5.a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + nz5.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                }
                bu0Var = str != null ? new bu0(str) : new no2(declaredConstructor);
            } catch (NoSuchMethodException unused) {
                bu0Var = null;
            }
        }
        if (bu0Var != null) {
            return bu0Var;
        }
        int i = 18;
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                vo4Var = new s9(18);
            } else if (Set.class.isAssignableFrom(cls)) {
                vo4Var = new v60(18);
            } else {
                vo4Var = Queue.class.isAssignableFrom(cls) ? new o71(18) : new lp1(i);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                vo4Var = new pr2(18);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                vo4Var = new so4(i);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                vo4Var = new to4(18);
            } else if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                Objects.requireNonNull(type2);
                Type typeJ = hl0.j(type2);
                Class clsL = hl0.L(typeJ);
                typeJ.hashCode();
                if (String.class.isAssignableFrom(clsL)) {
                    vo4Var = new vo4(18);
                } else {
                    vo4Var = new uo4(18);
                }
            } else {
                vo4Var = new vo4(18);
            }
        }
        if (vo4Var != null) {
            return vo4Var;
        }
        String strG = g(cls);
        return strG != null ? new zr0(strG, 0) : new rr5(8, cls);
    }

    public void k(jv2 jv2Var, List list) {
        jv2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cu0 cu0Var = (cu0) it.next();
            cu0Var.getClass();
            arrayList.add(cu0Var.a(true));
        }
        try {
            ((CookieHandler) this.y).put(jv2Var.i(), y14.R(new Pair("Set-Cookie", arrayList)));
        } catch (IOException e) {
            j45 j45Var = j45.a;
            j45 j45Var2 = j45.a;
            StringBuilder sb = new StringBuilder("Saving cookies failed for ");
            jv2 jv2VarH = jv2Var.h("/...");
            jv2VarH.getClass();
            sb.append(jv2VarH);
            String string = sb.toString();
            j45Var2.getClass();
            j45.i(string, 5, e);
        }
    }

    public File l(String str) {
        File file = new File(p(), i(str, j42.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(p(), i(str, j42.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(p(), i(str, j42.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public void loadScriptFromAssets(AssetManager assetManager, String str, boolean z2) {
        assetManager.getClass();
        str.getClass();
        ReactInstance reactInstance = (ReactInstance) this.y;
        reactInstance.a.b.set(str);
        ReactInstance.a(reactInstance, assetManager, str);
    }

    public void loadScriptFromFile(String str, String str2, boolean z2) {
        str.getClass();
        str2.getClass();
        ReactInstance reactInstance = (ReactInstance) this.y;
        reactInstance.a.b.set(str2);
        ReactInstance.b(reactInstance, str, str2);
    }

    public void loadSplitBundleFromFile(String str, String str2) {
        str.getClass();
        str2.getClass();
        ReactInstance.b((ReactInstance) this.y, str, str2);
    }

    public void n(int i, long j) throws b15 {
        v34 v34Var = (v34) this.y;
        if (i == 240) {
            if (v34Var.z) {
                return;
            }
            v34Var.g(i);
            if (v34Var.H == -1) {
                v34Var.H = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (v34Var.z) {
                return;
            }
            v34Var.g(i);
            if (v34Var.G == -1) {
                v34Var.G = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw b15.a(null, "ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw b15.a(null, "ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    v34Var.h(i);
                    v34Var.y.e = 2;
                    return;
                }
                if (i2 == 2) {
                    v34Var.h(i);
                    v34Var.y.e = 1;
                    return;
                } else if (i2 == 17) {
                    v34Var.h(i);
                    v34Var.y.e = 3;
                    return;
                } else if (i2 != 33) {
                    v34Var.h(i);
                    v34Var.y.e = -1;
                    return;
                } else {
                    v34Var.h(i);
                    v34Var.y.e = 5;
                    return;
                }
            case 136:
                v34Var.h(i);
                v34Var.y.Y = j == 1;
                return;
            case 155:
                v34Var.Q = v34Var.n(j);
                return;
            case 159:
                v34Var.h(i);
                v34Var.y.Q = (int) j;
                return;
            case 176:
                v34Var.h(i);
                v34Var.y.n = (int) j;
                return;
            case 179:
                if (v34Var.z) {
                    return;
                }
                v34Var.g(i);
                v34Var.E = v34Var.n(j);
                return;
            case 186:
                v34Var.h(i);
                v34Var.y.o = (int) j;
                return;
            case 215:
                v34Var.h(i);
                v34Var.y.d = (int) j;
                return;
            case 231:
                v34Var.M = v34Var.n(j);
                return;
            case 238:
                v34Var.X = (int) j;
                return;
            case 247:
                if (v34Var.z) {
                    return;
                }
                v34Var.g(i);
                v34Var.F = (int) j;
                return;
            case 251:
                v34Var.Y = true;
                return;
            case 16871:
                v34Var.h(i);
                v34Var.y.h = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw b15.a(null, "ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw b15.a(null, "DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw b15.a(null, "EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw b15.a(null, "ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw b15.a(null, "AESSettingsCipherMode " + j + " not supported");
            case 21420:
                v34Var.B = j + v34Var.s;
                return;
            case 21432:
                int i3 = (int) j;
                v34Var.h(i);
                if (i3 == 0) {
                    v34Var.y.y = 0;
                    return;
                }
                if (i3 == 1) {
                    v34Var.y.y = 2;
                    return;
                } else if (i3 == 3) {
                    v34Var.y.y = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    v34Var.y.y = 3;
                    return;
                }
            case 21680:
                v34Var.h(i);
                v34Var.y.q = (int) j;
                return;
            case 21682:
                v34Var.h(i);
                v34Var.y.s = (int) j;
                return;
            case 21690:
                v34Var.h(i);
                v34Var.y.r = (int) j;
                return;
            case 21930:
                v34Var.h(i);
                v34Var.y.X = j == 1;
                return;
            case 21938:
                v34Var.h(i);
                u34 u34Var = v34Var.y;
                u34Var.z = true;
                u34Var.p = (int) j;
                return;
            case 21998:
                v34Var.h(i);
                v34Var.y.g = (int) j;
                return;
            case 22186:
                v34Var.h(i);
                v34Var.y.T = j;
                return;
            case 22203:
                v34Var.h(i);
                v34Var.y.U = j;
                return;
            case 25188:
                v34Var.h(i);
                v34Var.y.R = (int) j;
                return;
            case 30114:
                v34Var.Z = j;
                return;
            case 30321:
                v34Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    v34Var.y.t = 0;
                    return;
                }
                if (i4 == 1) {
                    v34Var.y.t = 1;
                    return;
                } else if (i4 == 2) {
                    v34Var.y.t = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    v34Var.y.t = 3;
                    return;
                }
            case 2352003:
                v34Var.h(i);
                v34Var.y.f = (int) j;
                return;
            case 2807729:
                v34Var.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        v34Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            v34Var.y.C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            v34Var.y.C = 1;
                            return;
                        }
                    case 21946:
                        v34Var.h(i);
                        int iG = sl0.g((int) j);
                        if (iG != -1) {
                            v34Var.y.B = iG;
                            return;
                        }
                        return;
                    case 21947:
                        v34Var.h(i);
                        v34Var.y.z = true;
                        int iF = sl0.f((int) j);
                        if (iF != -1) {
                            v34Var.y.A = iF;
                            return;
                        }
                        return;
                    case 21948:
                        v34Var.h(i);
                        v34Var.y.D = (int) j;
                        return;
                    case 21949:
                        v34Var.h(i);
                        v34Var.y.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public boolean o(y74 y74Var) {
        s58 s58Var = (s58) this.y;
        a84 a84Var = y74Var.a;
        Context context = (Context) s58Var.y;
        int i = a84Var.b;
        String str = a84Var.a;
        int i2 = a84Var.c;
        if (context.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", i, i2) == 0) {
            return true;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(str, 0) != null) {
                if (s58Var.l(a84Var, "android.permission.STATUS_BAR_SERVICE") || s58Var.l(a84Var, "android.permission.MEDIA_CONTENT_CONTROL") || i2 == 1000 || i2 == Process.myUid()) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) s58Var.z, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                        if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            q40.j("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override // defpackage.ko3
    public void onSuccess() {
        qt1 qt1Var = (qt1) this.y;
        qt1Var.post(new ot1(qt1Var, 1));
    }

    public File p() {
        File file = new File(((do3) this.y).x.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public void q(long j, long j2, int i) throws b15 {
        v34 v34Var = (v34) this.y;
        v34Var.j0.getClass();
        if (i == 160) {
            v34Var.Y = false;
            v34Var.Z = 0L;
            return;
        }
        if (i == 174) {
            u34 u34Var = new u34();
            u34Var.n = -1;
            u34Var.o = -1;
            u34Var.p = -1;
            u34Var.q = -1;
            u34Var.r = -1;
            u34Var.s = 0;
            u34Var.t = -1;
            u34Var.u = 0.0f;
            u34Var.v = 0.0f;
            u34Var.w = 0.0f;
            u34Var.x = null;
            u34Var.y = -1;
            u34Var.z = false;
            u34Var.A = -1;
            u34Var.B = -1;
            u34Var.C = -1;
            u34Var.D = 1000;
            u34Var.E = 200;
            u34Var.F = -1.0f;
            u34Var.G = -1.0f;
            u34Var.H = -1.0f;
            u34Var.I = -1.0f;
            u34Var.J = -1.0f;
            u34Var.K = -1.0f;
            u34Var.L = -1.0f;
            u34Var.M = -1.0f;
            u34Var.N = -1.0f;
            u34Var.O = -1.0f;
            u34Var.Q = 1;
            u34Var.R = -1;
            u34Var.S = 8000;
            u34Var.T = 0L;
            u34Var.U = 0L;
            u34Var.W = false;
            u34Var.Y = true;
            u34Var.Z = "eng";
            v34Var.y = u34Var;
            u34Var.a = v34Var.w;
            return;
        }
        if (i == 183) {
            if (v34Var.z) {
                return;
            }
            v34Var.g(i);
            v34Var.F = -1;
            v34Var.G = -1L;
            v34Var.H = -1L;
            return;
        }
        if (i == 187) {
            if (v34Var.z) {
                return;
            }
            v34Var.g(i);
            v34Var.E = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            v34Var.A = -1;
            v34Var.B = -1L;
            return;
        }
        if (i == 20533) {
            v34Var.h(i);
            v34Var.y.i = true;
            return;
        }
        if (i == 21968) {
            v34Var.h(i);
            v34Var.y.z = true;
            return;
        }
        if (i == 408125543) {
            long j3 = v34Var.s;
            if (j3 != -1 && j3 != j) {
                throw b15.a(null, "Multiple Segment elements not supported");
            }
            v34Var.s = j;
            v34Var.r = j2;
            return;
        }
        if (i == 475249515) {
            if (v34Var.z) {
                return;
            }
            v34Var.D = true;
        } else if (i == 524531317 && !v34Var.z) {
            if (v34Var.d && v34Var.K != -1) {
                v34Var.J = true;
            } else {
                v34Var.j0.v(new tu(v34Var.v));
                v34Var.z = true;
            }
        }
    }

    public void r(int i, String str) throws b15 {
        v34 v34Var = (v34) this.y;
        if (i == 134) {
            v34Var.h(i);
            v34Var.y.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                v34Var.w = str.equals("webm");
                return;
            }
            throw b15.a(null, "DocType " + str + " not supported");
        }
        if (i == 21358) {
            v34Var.h(i);
            v34Var.y.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            v34Var.h(i);
            v34Var.y.Z = str;
        }
    }

    @Override // defpackage.l26
    public k26 s(wv0 wv0Var) {
        return new wv0(wv0Var, 0, (i62) this.y);
    }

    public void setSourceURLs(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((ReactInstance) this.y).a.b.set(str);
    }

    public File t(String str, InputStream inputStream, j42 j42Var) throws IOException {
        File file = new File(p(), i(str, j42Var, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    public String toString() {
        switch (this.x) {
            case 9:
                return Collections.EMPTY_MAP.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jm4(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public jm4(InputStream inputStream, c71 c71Var) {
        this.x = 18;
        rw5 rw5Var = new rw5(inputStream, c71Var);
        this.y = rw5Var;
        rw5Var.mark(5242880);
    }

    public jm4(bo2 bo2Var) {
        this.x = 17;
        this.y = Collections.unmodifiableMap(new HashMap(bo2Var.a));
    }

    public jm4(ta4 ta4Var) {
        this.x = 8;
        this.y = new no2(ta4Var);
    }

    public jm4(CookieHandler cookieHandler) {
        this.x = 19;
        cookieHandler.getClass();
        this.y = cookieHandler;
    }

    public /* synthetic */ jm4(char c, int i) {
        this.x = i;
    }

    public jm4(int i) {
        this.x = 24;
        this.y = new pz6(new int[i]);
    }
}
