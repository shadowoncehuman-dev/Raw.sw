package defpackage;

import android.app.Activity;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.Display;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import io.sentry.a2;
import java.io.File;
import java.io.FileInputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class uo4 implements t40, ev0, ss1, x93, e11, fs6, yb4, d57, ou4, ni2, o12, f46 {
    public static uo4 y;
    public final /* synthetic */ int x;
    public static final uo4 z = new uo4(1);
    public static final /* synthetic */ uo4 A = new uo4(2);
    public static final uo4 B = new uo4(3);
    public static final uo4 C = new uo4(5);
    public static final uo4 D = new uo4(6);
    public static final uo4 E = new uo4(8);
    public static final uo4 F = new uo4(9);
    public static final uo4 G = new uo4(12);

    public /* synthetic */ uo4(int i) {
        this.x = i;
    }

    public static final void c(TextPaint textPaint, int i, int i2, String str, String str2, String str3, AssetManager assetManager, int i3) {
        int i4 = iz0.E;
        Typeface typefaceC = yh7.c(yh7.d(textPaint.getTypeface(), i, i2, str3, assetManager), i3);
        textPaint.setFontFeatureSettings(str);
        textPaint.setTypeface(typefaceC);
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                gu5.o(textPaint, str2);
            } catch (IllegalArgumentException e) {
                gu5.n(textPaint);
                g12.t("ReactNative", "Invalid fontVariationSettings: " + str2, e);
            }
        }
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(true);
    }

    public static final void f(double[] dArr) {
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            dArr[i] = 0.0d;
        }
    }

    public static final m46 g(m46 m46Var) {
        if ((m46Var != null ? m46Var.D : null) == null) {
            return m46Var;
        }
        k46 k46VarP = m46Var.p();
        k46VarP.g = null;
        return k46VarP.a();
    }

    public static Object h(int i, Object obj) {
        to4 to4Var = to4.E;
        boolean z2 = (i & 4) == 0;
        if (obj == null || (obj instanceof Unit)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return un2.U((Bundle) obj, to4Var);
        }
        if (obj instanceof Object[]) {
            return un2.T((Object[]) obj, to4Var);
        }
        if ((obj instanceof int[]) || (obj instanceof float[]) || (obj instanceof double[]) || (obj instanceof boolean[]) || (obj instanceof long[])) {
            return obj;
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.a.put(obj);
        }
        if (obj instanceof Map) {
            return z2 ? un2.a0((Map) obj) : un2.V((Map) obj, to4Var);
        }
        if (obj instanceof Enum) {
            return un2.W((Enum) obj);
        }
        if (obj instanceof Record) {
            return un2.X((Record) obj, to4Var);
        }
        if (obj instanceof URI) {
            String string = ((URI) obj).toString();
            string.getClass();
            return string;
        }
        if (obj instanceof URL) {
            String string2 = ((URL) obj).toString();
            string2.getClass();
            return string2;
        }
        if (obj instanceof Uri) {
            String string3 = ((Uri) obj).toString();
            string3.getClass();
            return string3;
        }
        if (obj instanceof File) {
            String absolutePath = ((File) obj).getAbsolutePath();
            absolutePath.getClass();
            return absolutePath;
        }
        if (obj instanceof Pair) {
            return un2.S((Pair) obj, to4Var);
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof yn1) {
            return Double.valueOf(yn1.h(((yn1) obj).x));
        }
        if (obj instanceof gm5) {
            return ((gm5) obj).a();
        }
        if (obj instanceof Collection) {
            return z2 ? un2.Y((Collection) obj) : un2.R((Collection) obj, to4Var);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0085 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:56:0x00c1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static z l(bq6 bq6Var, l4 l4Var, int i, dh7 dh7Var, boolean z2, boolean z3) {
        if4 if4VarC;
        Boolean bool;
        eh7 eh7VarL;
        Boolean bool2;
        sw swVar;
        xy6 xy6VarK;
        ?? r3 = 0;
        dh7 dh7Var2 = dh7.z;
        boolean z4 = dh7Var != dh7Var2;
        boolean z5 = (z3 && z2) ? false : true;
        Object obj = null;
        if (!z4 && bq6Var.z().isEmpty()) {
            return new z(null, 1, false);
        }
        li0 li0VarA = bq6Var.L().a();
        if (li0VarA == null) {
            return new z(null, 1, false);
        }
        lb3 lb3Var = (lb3) l4Var.invoke(Integer.valueOf(i));
        ed edVar = rh7.a;
        if (dh7Var == dh7Var2 || !(li0VarA instanceof if4)) {
            if4VarC = null;
        } else if (lb3Var.b == ci4.x && dh7Var == dh7.x) {
            if4 if4Var = (if4) li0VarA;
            String str = gb3.a;
            of2 of2VarG = ye1.g(if4Var);
            HashMap map = gb3.j;
            if (map.containsKey(of2VarG)) {
                nf2 nf2Var = (nf2) map.get(ye1.g(if4Var));
                if (nf2Var == null) {
                    a2.k(if4Var, " is not a mutable collection", "Given class ");
                    return null;
                }
                if4VarC = af1.e(if4Var).j(nf2Var);
            } else if (lb3Var.b == ci4.y) {
                if4VarC = null;
            } else {
                if4VarC = null;
            }
        } else if (lb3Var.b == ci4.y || dh7Var != dh7.y) {
            if4VarC = null;
        } else {
            if4 if4Var2 = (if4) li0VarA;
            String str2 = gb3.a;
            if (gb3.k.containsKey(ye1.g(if4Var2))) {
                if4VarC = pr2.c(if4Var2);
            } else {
                if4VarC = null;
            }
        }
        if (dh7Var == dh7Var2) {
            bool = null;
        } else {
            yq4 yq4Var = lb3Var.a;
            int i2 = yq4Var == null ? -1 : qh7.a[yq4Var.ordinal()];
            if (i2 == 1) {
                bool = Boolean.TRUE;
            } else if (i2 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (if4VarC == null || (eh7VarL = if4VarC.o()) == null) {
            eh7VarL = bq6Var.L();
        }
        int i3 = i + 1;
        List listZ = bq6Var.z();
        List parameters = eh7VarL.getParameters();
        parameters.getClass();
        Iterator it = listZ.iterator();
        Iterator it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(il0.j0(listZ, 10), il0.j0(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            ai7 ai7Var = (ai7) it2.next();
            ei7 ei7Var = (ei7) next;
            if (z5) {
                bool2 = bool;
                if (!ei7Var.c()) {
                    swVar = m(ei7Var.b().d0(), l4Var, i3, z3);
                } else if (((lb3) l4Var.invoke(Integer.valueOf(i3))).a == yq4.x) {
                    ln7 ln7VarD0 = ei7Var.b().d0();
                    swVar = new sw(1, 8, l70.k(f66.v(ln7VarD0).o0(r3), f66.E(ln7VarD0).o0(true)));
                } else {
                    swVar = new sw(1, 8, null);
                }
            } else {
                bool2 = bool;
                swVar = new sw(r3, 8, obj);
            }
            i3 += swVar.y;
            vn3 vn3Var = (vn3) swVar.z;
            if (vn3Var != null) {
                fs7 fs7VarA = ei7Var.a();
                fs7VarA.getClass();
                xy6VarK = ml6.h(vn3Var, fs7VarA, ai7Var);
            } else if (if4VarC == null || ei7Var.c()) {
                xy6VarK = if4VarC != null ? oi7.k(ai7Var) : null;
            } else {
                vn3 vn3VarB = ei7Var.b();
                vn3VarB.getClass();
                fs7 fs7VarA2 = ei7Var.a();
                fs7VarA2.getClass();
                xy6VarK = ml6.h(vn3VarB, fs7VarA2, ai7Var);
            }
            arrayList.add(xy6VarK);
            bool = bool2;
            r3 = 0;
            obj = null;
        }
        Boolean bool3 = bool;
        int i4 = i3 - i;
        if (if4VarC == null && bool3 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((ei7) it3.next()) == null);
            }
            return new z(null, i4, false);
        }
        cd annotations = bq6Var.getAnnotations();
        ed edVar2 = rh7.b;
        if (if4VarC == null) {
            edVar2 = null;
        }
        ed edVar3 = rh7.a;
        if (bool3 == null) {
            edVar3 = null;
        }
        ArrayList arrayListC0 = zk.c0(new cd[]{annotations, edVar2, edVar3});
        int size = arrayListC0.size();
        if (size == 0) {
            a66.m("At least one Annotations object expected");
            return null;
        }
        zg7 zg7VarD0 = hl0.d0(size != 1 ? new ed(1, gl0.b1(arrayListC0)) : (cd) gl0.R0(arrayListC0));
        List listZ2 = bq6Var.z();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listZ2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(il0.j0(arrayList, 10), il0.j0(listZ2, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            ei7 ei7Var2 = (ei7) it5.next();
            ei7 ei7Var3 = (ei7) next2;
            if (ei7Var3 != null) {
                ei7Var2 = ei7Var3;
            }
            arrayList2.add(ei7Var2);
        }
        bq6 bq6VarG = l70.G(zg7VarD0, eh7VarL, arrayList2, bool3 != null ? bool3.booleanValue() : bq6Var.N());
        if (lb3Var.c) {
            bq6VarG = new tp4(bq6VarG);
        }
        return new z(bq6VarG, i4, bool3 != null && lb3Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060 */
    /* JADX WARN: Code duplicated, block: B:32:0x0062 */
    /* JADX WARN: Code duplicated, block: B:33:0x0064 */
    /* JADX WARN: Code duplicated, block: B:35:0x006a */
    public static sw m(ln7 ln7Var, l4 l4Var, int i, boolean z2) {
        ln7 ln7VarK;
        Object objD = null;
        if (a51.n(ln7Var)) {
            return new sw(1, 8, null);
        }
        if (!(ln7Var instanceof ab2)) {
            if (!(ln7Var instanceof bq6)) {
                c82.b();
                return null;
            }
            z zVarL = l((bq6) ln7Var, l4Var, i, dh7.z, false, z2);
            boolean z3 = zVarL.b;
            ln7 ln7VarD = (bq6) zVarL.c;
            if (z3) {
                ln7VarD = sn2.D(ln7Var, ln7VarD);
            }
            return new sw(zVarL.a, 8, ln7VarD);
        }
        boolean z4 = ln7Var instanceof fm5;
        ab2 ab2Var = (ab2) ln7Var;
        bq6 bq6Var = ab2Var.z;
        bq6 bq6Var2 = ab2Var.y;
        z zVarL2 = l(bq6Var2, l4Var, i, dh7.x, z4, z2);
        z zVarL3 = l(ab2Var.z, l4Var, i, dh7.y, z4, z2);
        bq6 bq6Var3 = (bq6) zVarL3.c;
        bq6 bq6Var4 = (bq6) zVarL2.c;
        if (bq6Var4 != null || bq6Var3 != null) {
            if (zVarL2.b) {
                if (bq6Var3 != null) {
                    if (bq6Var4 == null) {
                        bq6Var4 = bq6Var3;
                    }
                    ln7VarK = l70.k(bq6Var4, bq6Var3);
                } else {
                    bq6Var4.getClass();
                    ln7VarK = bq6Var4;
                }
                objD = sn2.D(ln7Var, ln7VarK);
            } else {
                bq6 bq6Var5 = bq6Var4;
                if (zVarL3.b) {
                    if (bq6Var3 != null) {
                        if (bq6Var4 == null) {
                            bq6Var4 = bq6Var3;
                        }
                        ln7VarK = l70.k(bq6Var4, bq6Var3);
                    } else {
                        bq6Var4.getClass();
                        ln7VarK = bq6Var4;
                    }
                    objD = sn2.D(ln7Var, ln7VarK);
                } else if (z4) {
                    bq6 bq6Var6 = bq6Var4;
                    if (bq6Var4 == null) {
                        bq6Var6 = bq6Var2;
                    }
                    if (bq6Var3 != null) {
                        bq6Var = bq6Var3;
                    }
                    objD = new fm5(bq6Var6, bq6Var);
                } else {
                    if (bq6Var4 == null) {
                        bq6Var5 = bq6Var2;
                    }
                    if (bq6Var3 != null) {
                        bq6Var = bq6Var3;
                    }
                    objD = l70.k(bq6Var5, bq6Var);
                }
            }
        }
        return new sw(zVarL2.a, 8, objD);
    }

    public static ex6 n(Object obj) {
        return obj != null ? new dx6(obj) : cx6.a;
    }

    public static boolean o(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static Object p(Object obj, to4 to4Var) {
        to4Var.getClass();
        if (obj == null || (obj instanceof Unit)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return un2.U((Bundle) obj, to4Var);
        }
        if (obj instanceof Object[]) {
            return un2.T((Object[]) obj, to4Var);
        }
        int i = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            WritableArray writableArrayCreateArray = Arguments.createArray();
            int length = iArr.length;
            while (i < length) {
                writableArrayCreateArray.pushInt(iArr[i]);
                i++;
            }
            return writableArrayCreateArray;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            WritableArray writableArrayCreateArray2 = Arguments.createArray();
            int length2 = jArr.length;
            while (i < length2) {
                writableArrayCreateArray2.pushLong(jArr[i]);
                i++;
            }
            return writableArrayCreateArray2;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            WritableArray writableArrayCreateArray3 = Arguments.createArray();
            int length3 = fArr.length;
            while (i < length3) {
                writableArrayCreateArray3.pushDouble(fArr[i]);
                i++;
            }
            return writableArrayCreateArray3;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            WritableArray writableArrayCreateArray4 = Arguments.createArray();
            int length4 = dArr.length;
            while (i < length4) {
                writableArrayCreateArray4.pushDouble(dArr[i]);
                i++;
            }
            return writableArrayCreateArray4;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            WritableArray writableArrayCreateArray5 = Arguments.createArray();
            int length5 = zArr.length;
            while (i < length5) {
                writableArrayCreateArray5.pushBoolean(zArr[i]);
                i++;
            }
            return writableArrayCreateArray5;
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.a.put(obj);
        }
        if (obj instanceof Map) {
            return un2.V((Map) obj, to4Var);
        }
        if (obj instanceof Enum) {
            return un2.W((Enum) obj);
        }
        if (obj instanceof Record) {
            return un2.X((Record) obj, to4Var);
        }
        if (obj instanceof URI) {
            String string = ((URI) obj).toString();
            string.getClass();
            return string;
        }
        if (obj instanceof URL) {
            String string2 = ((URL) obj).toString();
            string2.getClass();
            return string2;
        }
        if (obj instanceof Uri) {
            String string3 = ((Uri) obj).toString();
            string3.getClass();
            return string3;
        }
        if (obj instanceof File) {
            String absolutePath = ((File) obj).getAbsolutePath();
            absolutePath.getClass();
            return absolutePath;
        }
        if (obj instanceof Pair) {
            return un2.S((Pair) obj, to4Var);
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof yn1) {
            return Double.valueOf(yn1.h(((yn1) obj).x));
        }
        if (obj instanceof gm5) {
            return ((gm5) obj).a();
        }
        return obj instanceof Collection ? un2.R((Collection) obj, to4Var) : obj;
    }

    public static ii4 q(FileInputStream fileInputStream) throws sv0 {
        byte[] bArr;
        try {
            ia5 ia5VarO = ia5.o(fileInputStream);
            ii4 ii4Var = new ii4(false);
            ea5[] ea5VarArr = (ea5[]) Arrays.copyOf(new ea5[0], 0);
            ii4Var.b();
            if (ea5VarArr.length > 0) {
                ea5 ea5Var = ea5VarArr[0];
                throw null;
            }
            Map mapM = ia5VarO.m();
            mapM.getClass();
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                ma5 ma5Var = (ma5) entry.getValue();
                str.getClass();
                ma5Var.getClass();
                int iC = ma5Var.C();
                switch (iC == 0 ? -1 : fa5.a[bv0.y(iC)]) {
                    case -1:
                        throw new sv0("Value case is null.", null);
                    case 0:
                    default:
                        c82.b();
                        return null;
                    case 1:
                        ii4Var.d(new da5(str), Boolean.valueOf(ma5Var.t()));
                        break;
                    case 2:
                        ii4Var.d(new da5(str), Float.valueOf(ma5Var.x()));
                        break;
                    case 3:
                        ii4Var.d(new da5(str), Double.valueOf(ma5Var.w()));
                        break;
                    case 4:
                        ii4Var.d(new da5(str), Integer.valueOf(ma5Var.y()));
                        break;
                    case 5:
                        ii4Var.d(new da5(str), Long.valueOf(ma5Var.z()));
                        break;
                    case 6:
                        da5 da5Var = new da5(str);
                        String strA = ma5Var.A();
                        strA.getClass();
                        ii4Var.d(da5Var, strA);
                        break;
                    case 7:
                        da5 da5Var2 = new da5(str);
                        y63 y63VarN = ma5Var.B().n();
                        y63VarN.getClass();
                        ii4Var.d(da5Var2, gl0.f1(y63VarN));
                        break;
                    case 8:
                        da5 da5Var3 = new da5(str);
                        u80 u80VarU = ma5Var.u();
                        int size = u80VarU.size();
                        if (size == 0) {
                            bArr = a73.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            u80VarU.d(bArr2, size);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        ii4Var.d(da5Var3, bArr);
                        break;
                    case 9:
                        throw new sv0("Value not set.", null);
                }
            }
            return new ii4(new LinkedHashMap(ii4Var.a()), true);
        } catch (k83 e) {
            throw new sv0("Unable to parse preferences proto.", e);
        }
    }

    public static md2 r(String str, String str2, ReactApplicationContext reactApplicationContext) throws CodedException {
        str.getClass();
        str2.getClass();
        if (u17.h0(str, "asset://", false)) {
            return new kd2(reactApplicationContext, str.substring(9));
        }
        String path = Uri.parse(str).getPath();
        if (path == null) {
            throw new q42(dr0.j("File '", str, "' doesn't exist"), null);
        }
        File file = new File(path);
        if (file.length() != 0) {
            return new ld2(file);
        }
        throw new CodedException(dr0.j("Font file for ", str2, " is empty. Make sure the local file path is correctly populated."), null);
    }

    public static Unit s(Object obj, u50 u50Var) {
        yl2 yl2VarA;
        Map mapA = ((ii4) obj).a();
        ga5 ga5VarN = ia5.n();
        for (Map.Entry entry : mapA.entrySet()) {
            da5 da5Var = (da5) entry.getKey();
            Object value = entry.getValue();
            String str = da5Var.a;
            if (value instanceof Boolean) {
                la5 la5VarD = ma5.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                la5VarD.c();
                ma5.q((ma5) ((rl2) la5VarD).y, zBooleanValue);
                yl2VarA = la5VarD.a();
            } else if (value instanceof Float) {
                la5 la5VarD2 = ma5.D();
                float fFloatValue = ((Number) value).floatValue();
                la5VarD2.c();
                ma5.r((ma5) ((rl2) la5VarD2).y, fFloatValue);
                yl2VarA = la5VarD2.a();
            } else if (value instanceof Double) {
                la5 la5VarD3 = ma5.D();
                double dDoubleValue = ((Number) value).doubleValue();
                la5VarD3.c();
                ma5.o((ma5) ((rl2) la5VarD3).y, dDoubleValue);
                yl2VarA = la5VarD3.a();
            } else if (value instanceof Integer) {
                la5 la5VarD4 = ma5.D();
                int iIntValue = ((Number) value).intValue();
                la5VarD4.c();
                ma5.s((ma5) ((rl2) la5VarD4).y, iIntValue);
                yl2VarA = la5VarD4.a();
            } else if (value instanceof Long) {
                la5 la5VarD5 = ma5.D();
                long jLongValue = ((Number) value).longValue();
                la5VarD5.c();
                ma5.l((ma5) ((rl2) la5VarD5).y, jLongValue);
                yl2VarA = la5VarD5.a();
            } else if (value instanceof String) {
                la5 la5VarD6 = ma5.D();
                la5VarD6.c();
                ma5.m((ma5) ((rl2) la5VarD6).y, (String) value);
                yl2VarA = la5VarD6.a();
            } else if (value instanceof Set) {
                la5 la5VarD7 = ma5.D();
                ja5 ja5VarO = ka5.o();
                ja5VarO.c();
                ka5.l((ka5) ((rl2) ja5VarO).y, (Set) value);
                la5VarD7.c();
                ma5.n((ma5) ((rl2) la5VarD7).y, (ka5) ja5VarO.a());
                yl2VarA = la5VarD7.a();
            } else {
                if (!(value instanceof byte[])) {
                    a66.m("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                la5 la5VarD8 = ma5.D();
                byte[] bArr = (byte[]) value;
                u80 u80VarC = u80.c(bArr, 0, bArr.length);
                la5VarD8.c();
                ma5.p((ma5) ((rl2) la5VarD8).y, u80VarC);
                yl2VarA = la5VarD8.a();
            }
            ga5VarN.getClass();
            str.getClass();
            ga5VarN.c();
            ia5.l((ia5) ((rl2) ga5VarN).y).put(str, (ma5) yl2VarA);
        }
        ia5 ia5Var = (ia5) ga5VarN.a();
        int iA = ia5Var.a(null);
        Logger logger = vk0.f;
        if (iA > 4096) {
            iA = 4096;
        }
        vk0 vk0Var = new vk0(u50Var, iA);
        ia5Var.b(vk0Var);
        if (vk0Var.d > 0) {
            vk0Var.k();
        }
        return Unit.INSTANCE;
    }

    public boolean Q(jb4 jb4Var) {
        return false;
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 5:
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    return FollyDynamicExtensionConverter.a.put(bArr);
                }
                return null;
            default:
                Long l = (Long) obj;
                if (l != null) {
                    return Double.valueOf(l.longValue());
                }
                return null;
        }
    }

    public Object create() {
        return new ArrayList();
    }

    public Rect d(Activity activity) {
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!activity.isInMultiWindowMode()) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
                return rect;
            }
            int i2 = rect.right + dimensionPixelSize;
            if (i2 == point.x) {
                rect.right = i2;
            }
        }
        return rect;
    }

    public Iterable e(Object obj) {
        Collection collectionI;
        fb0 fb0Var = (fb0) obj;
        switch (this.x) {
            case 8:
                wj3[] wj3VarArr = of3.E;
                return fb0Var.a().i();
            default:
                return (fb0Var == null || (collectionI = fb0Var.i()) == null) ? dr1.x : collectionI;
        }
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 5:
                return i56.B;
            default:
                return i56.A;
        }
    }

    public Boolean i() {
        return null;
    }

    public List j(Executor executor) {
        return Collections.singletonList(new q71(executor));
    }

    public List k() {
        return Collections.EMPTY_LIST;
    }

    public Object t0() {
        return new LinkedHashMap();
    }

    public String toString() {
        switch (this.x) {
            case 9:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        gi2 gi2Var = (gi2) p36Var.get();
        boolean zBooleanValue = ((Boolean) hy4Var.c(zb.d)).booleanValue();
        if (gi2Var instanceof o) {
            p pVar = new p((o) gi2Var);
            ((ph2) pVar).F = false;
            ((ph2) pVar).H = zBooleanValue;
            return new sh2(pVar, pVar, 0);
        }
        if (gi2Var instanceof k18) {
            l18 l18Var = new l18((k18) gi2Var);
            ((ph2) l18Var).F = false;
            ((ph2) l18Var).H = zBooleanValue;
            return new sh2(l18Var, l18Var, 1);
        }
        if (gi2Var instanceof zm2) {
            an2 an2Var = new an2((zm2) gi2Var);
            ((ph2) an2Var).F = false;
            ((ph2) an2Var).H = zBooleanValue;
            return new sh2(an2Var, an2Var, 2);
        }
        if (!(gi2Var instanceof q0)) {
            return null;
        }
        r0 r0Var = new r0((q0) gi2Var);
        ((ph2) r0Var).F = false;
        ((ph2) r0Var).H = zBooleanValue;
        return new sh2(r0Var, r0Var, 3);
    }

    public void a(xf2 xf2Var) {
    }

    public void b(jb4 jb4Var, boolean z2) {
    }
}
