package defpackage;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.MaterialToolbar;
import expo.modules.video.VideoView;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vj8 {
    public static UserManager a = null;
    public static volatile boolean b = false;
    public static final float[] c = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final y94 d = new y94(25);
    public static String e;
    public static int f;
    public static Boolean g;

    public static void A(p85 p85Var, long j) {
        q58.s(Boolean.valueOf(j >= 0));
        while (j > 0) {
            long jSkip = p85Var.skip(j);
            if (jSkip <= 0) {
                if (p85Var.read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j -= jSkip;
        }
    }

    public static int B(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static vb8 C(Object obj) {
        if (obj == null) {
            return vb8.q;
        }
        if (obj instanceof String) {
            return new ac8((String) obj);
        }
        if (obj instanceof Double) {
            return new gb8((Double) obj);
        }
        if (obj instanceof Long) {
            return new gb8(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new gb8(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new ab8((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                p70.s("Invalid value type");
                return null;
            }
            wa8 wa8Var = new wa8();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                wa8Var.r(wa8Var.n(), C(it.next()));
            }
            return wa8Var;
        }
        pb8 pb8Var = new pb8();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            vb8 vb8VarC = C(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                pb8Var.f((String) string, vb8VarC);
            }
        }
        return pb8Var;
    }

    public static vb8 D(kj8 kj8Var) {
        if (kj8Var == null) {
            return vb8.p;
        }
        int iW = kj8Var.w() - 1;
        if (iW == 1) {
            return kj8Var.q() ? new ac8(kj8Var.r()) : vb8.w;
        }
        if (iW == 2) {
            return kj8Var.u() ? new gb8(Double.valueOf(kj8Var.v())) : new gb8(null);
        }
        if (iW == 3) {
            return kj8Var.s() ? new ab8(Boolean.valueOf(kj8Var.t())) : new ab8(null);
        }
        if (iW != 4) {
            p70.s("Unknown type found. Cannot convert entity");
            return null;
        }
        List listO = kj8Var.o();
        ArrayList arrayList = new ArrayList();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(D((kj8) it.next()));
        }
        return new wb8(kj8Var.p(), arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037 */
    public static final sb0 a(yj3 yj3Var, boolean z) {
        cg3 cg3Var;
        Method method;
        sb0 dc0Var;
        sg3 sg3Var;
        sb0 fc0Var;
        if (hi3.x.b(yj3Var.w().F)) {
            return la7.a;
        }
        uh0 uh0Var = t76.a;
        xq7 xq7VarB = t76.b(yj3Var.w().x());
        if (xq7VarB instanceof ng3) {
            ng3 ng3Var = (ng3) xq7VarB;
            wi4 wi4Var = ng3Var.l;
            ug3 ug3Var = ng3Var.k;
            if (z) {
                if (ug3Var.i()) {
                    sg3Var = ug3Var.B;
                } else {
                    sg3Var = null;
                }
            } else if ((ug3Var.y & 8) == 8) {
                sg3Var = ug3Var.C;
            } else {
                sg3Var = null;
            }
            Method methodO = sg3Var != null ? yj3Var.w().D.o(wi4Var.getString(sg3Var.z), wi4Var.getString(sg3Var.A)) : null;
            if (methodO != null) {
                if (!Modifier.isStatic(methodO.getModifiers())) {
                    fc0Var = yj3Var.u() ? new dc0(methodO, yj3Var.w().w()) : new hc0(6, 0, methodO, false);
                } else if (yj3Var.w().x().getAnnotations().p(uq7.a)) {
                    fc0Var = yj3Var.u() ? new ec0(methodO, false, 4) : new hc0(4, 1, methodO, true);
                } else {
                    fc0Var = yj3Var.u() ? new fc0(methodO, false, yj3Var.w().w()) : new hc0(6, 2, methodO, false);
                }
                dc0Var = fc0Var;
            } else if (a53.d(yj3Var.w().x()) && t73.d(yj3Var.w().x().getVisibility(), cf1.d)) {
                Class clsE = x78.E(yj3Var.w().x().h());
                if (clsE == null) {
                    throw new rn3("Underlying property of inline class " + yj3Var.w() + " should have a field");
                }
                Method methodR = x78.r(clsE, yj3Var.w().x());
                dc0Var = yj3Var.u() ? new e73(methodR, yj3Var.w().w()) : new f73(methodR, hl0.S(methodR.getDeclaringClass()));
            } else {
                Field field = (Field) yj3Var.w().H.getValue();
                if (field == null) {
                    c82.s(yj3Var.w(), "No accessors or field is found for property ");
                    return null;
                }
                dc0Var = d(yj3Var, z, field);
            }
        } else if (xq7VarB instanceof lg3) {
            dc0Var = d(yj3Var, z, ((lg3) xq7VarB).i);
        } else {
            if (!(xq7VarB instanceof mg3)) {
                if (!(xq7VarB instanceof og3)) {
                    c82.b();
                    return null;
                }
                if (z) {
                    cg3Var = ((og3) xq7VarB).i;
                } else {
                    cg3Var = ((og3) xq7VarB).j;
                    if (cg3Var == null) {
                        c82.s(yj3Var.w(), "No setter found for property ");
                        return null;
                    }
                }
                hi3 hi3Var = yj3Var.w().D;
                eg3 eg3Var = cg3Var.h;
                Method methodO2 = hi3Var.o(eg3Var.e, eg3Var.f);
                if (methodO2 != null) {
                    Modifier.isStatic(methodO2.getModifiers());
                    return yj3Var.u() ? new dc0(methodO2, yj3Var.w().w()) : new hc0(6, 0, methodO2, false);
                }
                c82.s(yj3Var.w(), "No accessor found for property ");
                return null;
            }
            if (z) {
                method = ((mg3) xq7VarB).i;
            } else {
                mg3 mg3Var = (mg3) xq7VarB;
                method = mg3Var.j;
                if (method == null) {
                    c82.s(mg3Var.i, "No source found for setter of Java method property: ");
                    return null;
                }
            }
            dc0Var = yj3Var.u() ? new dc0(method, yj3Var.w().w()) : new hc0(method);
        }
        return x78.i(yj3Var.v(), dc0Var, false);
    }

    public static void b(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                of7.p(pa3.g(i2, "at index "));
                return;
            }
        }
    }

    public static void c(String str) {
        if (str == null || str.length() == 0) {
            p70.s("Key can not be null or empty");
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ((i == 0 && cCharAt != '*' && !s(cCharAt)) || (!s(cCharAt) && !q(cCharAt) && cCharAt != '_' && cCharAt != '-' && cCharAt != '.' && cCharAt != '*')) {
                jf4.m("Invalid character in key at position %d: '%c' (0x%04x)", new Object[]{Integer.valueOf(i), Character.valueOf(cCharAt), Integer.valueOf(cCharAt)});
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b */
    /* JADX WARN: Code duplicated, block: B:29:0x0089 */
    /* JADX WARN: Code duplicated, block: B:31:0x009d */
    /* JADX WARN: Code duplicated, block: B:32:0x009f */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4 */
    public static final ic0 d(yj3 yj3Var, boolean z, Field field) {
        rd5 rd5VarX = yj3Var.w().x();
        f51 f51VarH = rd5VarX.h();
        f51VarH.getClass();
        if (ye1.l(f51VarH)) {
            f51 f51VarH2 = f51VarH.h();
            if ((ye1.m(f51VarH2, wh0.y) || ye1.m(f51VarH2, wh0.B)) && (!(rd5VarX instanceof zf1) || !bh3.d(((zf1) rd5VarX).Y))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (yj3Var.w().x().getAnnotations().p(uq7.a)) {
                        if (z) {
                        }
                    }
                    if (z) {
                        if (yj3Var.u()) {
                        }
                    }
                    if (yj3Var.u()) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (yj3Var.w().x().getAnnotations().p(uq7.a)) {
                return z ? new xb0(field, false, 2) : new bc0(field, e(yj3Var), false, 2);
            }
            if (z) {
                return yj3Var.u() ? new wb0(field, false) : new xb0(field, true, 1);
            }
            return yj3Var.u() ? new ac0(field, e(yj3Var), false) : new bc0(field, e(yj3Var), true, 1);
        }
        if (z) {
            if (yj3Var.u()) {
                return new vb0(field, yj3Var.w().w());
            }
            field.getClass();
            return new xb0(field, true, 0);
        }
        if (yj3Var.u()) {
            return new zb0(field, e(yj3Var), yj3Var.w().w());
        }
        boolean zE = e(yj3Var);
        field.getClass();
        return new bc0(field, zE, true, 0);
    }

    public static final boolean e(yj3 yj3Var) {
        return !oi7.e(yj3Var.w().x().getType());
    }

    public static final Collection f(Collection collection, Collection collection2) {
        collection2.getClass();
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static String g(ql qlVar) {
        qlVar.getClass();
        String strConcat = qlVar.b;
        String str = "";
        if (strConcat == null) {
            strConcat = "";
        } else if (!u17.h0(strConcat, ".", false)) {
            strConcat = ".".concat(strConcat);
        }
        String str2 = qlVar.n;
        if (str2 != null) {
            return dr0.j("file:///android_asset/", str2, strConcat);
        }
        String str3 = qlVar.p;
        if (str3 == null || qlVar.o == null) {
            return null;
        }
        Float f2 = qlVar.q;
        if (t73.b(0.75f, f2)) {
            str = "-ldpi";
        } else if (t73.b(1.0f, f2)) {
            str = "-mdpi";
        } else if (t73.b(1.5f, f2)) {
            str = "-hdpi";
        } else if (t73.b(2.0f, f2)) {
            str = "-xhdpi";
        } else if (t73.b(3.0f, f2)) {
            str = "-xxhdpi";
        } else if (t73.b(4.0f, f2)) {
            str = "-xxxhdpi";
        }
        StringBuilder sbO = dr0.o("file:///android_res/", str3, str, "/", qlVar.o);
        sbO.append(strConcat);
        return sbO.toString();
    }

    public static final void h(EventDispatcher eventDispatcher, VideoView videoView, MotionEvent motionEvent, xc7 xc7Var) {
        yc7 yc7Var;
        eventDispatcher.getClass();
        xc7Var.getClass();
        if (motionEvent == null) {
            return;
        }
        try {
            d95 d95Var = wc7.f;
            int iS = t73.s(videoView);
            int id = videoView.getId();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                yc7Var = yc7.START;
            } else if (actionMasked != 1) {
                yc7Var = actionMasked != 2 ? yc7.CANCEL : yc7.MOVE;
            } else {
                yc7Var = yc7.END;
            }
            eventDispatcher.e(hj7.D(iS, id, yc7Var, motionEvent, motionEvent.getEventTime(), motionEvent.getX(), motionEvent.getY(), xc7Var));
        } catch (RuntimeException e2) {
            Log.e("EventDispatcherUtils", "Error dispatching touch event", e2);
        }
    }

    public static ColorStateList i(Context context, zu4 zu4Var, int i) {
        int resourceId;
        ColorStateList colorStateListY;
        TypedArray typedArray = (TypedArray) zu4Var.z;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListY = lq7.y(context, resourceId)) == null) ? zu4Var.d(i) : colorStateListY;
    }

    public static ColorStateList j(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListY;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListY = lq7.y(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListY;
    }

    public static final int k(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHighlight});
        typedArrayObtainStyledAttributes.getClass();
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public static Drawable l(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableO;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableO = l70.o(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableO;
    }

    public static String m() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        if (e == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                e = Application.getProcessName();
            } else {
                int iMyPid = f;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        try {
                            StringBuilder sb = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                            sb.append("/proc/");
                            sb.append(iMyPid);
                            sb.append("/cmdline");
                            String string = sb.toString();
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(string));
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                try {
                                    String line = bufferedReader.readLine();
                                    lq7.l(line);
                                    strTrim = line.trim();
                                } catch (IOException unused) {
                                    if (bufferedReader != null) {
                                    }
                                    e = strTrim;
                                    return e;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th3;
                            }
                        } catch (IOException unused3) {
                            bufferedReader = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        bufferedReader.close();
                    } catch (IOException unused4) {
                    }
                }
                e = strTrim;
            }
        }
        return e;
    }

    public static ArrayList n(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < materialToolbar.getChildCount(); i++) {
            View childAt = materialToolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static int o(Context context, int i) {
        if (i == 0) {
            return 0;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, vh5.A);
        TypedValue typedValue = new TypedValue();
        boolean value = typedArrayObtainStyledAttributes.getValue(4, typedValue);
        if (!value) {
            value = typedArrayObtainStyledAttributes.getValue(2, typedValue);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!value) {
            return 0;
        }
        int complexUnit = typedValue.getComplexUnit();
        int i2 = typedValue.data;
        return complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i2) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i2, context.getResources().getDisplayMetrics());
    }

    public static boolean p(char c2) {
        if (c2 < 'A' || c2 > 'Z') {
            return c2 >= 'a' && c2 <= 'z';
        }
        return true;
    }

    public static boolean q(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public static boolean r(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean s(char c2) {
        return c2 >= 'a' && c2 <= 'z';
    }

    public static gz5 t(fb0 fb0Var, pj2 pj2Var) {
        if (pj2Var != null) {
            return new gz5(fb0Var, pj2Var);
        }
        p70.s("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
        return null;
    }

    public static final yr6 u(ArrayList arrayList) {
        yr6 yr6Var = new yr6();
        for (Object obj : arrayList) {
            ja4 ja4Var = (ja4) obj;
            if (ja4Var != null && ja4Var != ia4.b) {
                yr6Var.add(obj);
            }
        }
        return yr6Var;
    }

    public static ra v(String str) {
        str.getClass();
        if (!u17.h0(str, "file:///android_res/", false)) {
            return u17.h0(str, "file:///android_asset/", false) ? new ra(m17.H0(str, '/'), null, null) : new ra(null, null, null);
        }
        List<String> pathSegments = Uri.parse(str).getPathSegments();
        if (pathSegments.size() < 3) {
            throw new a83("Invalid resource file path: ".concat(str));
        }
        String str2 = pathSegments.get(1);
        str2.getClass();
        String strJ0 = m17.J0(str2, '-');
        String str3 = pathSegments.get(2);
        str3.getClass();
        String str4 = pathSegments.get(2);
        str4.getClass();
        return new ra(null, strJ0, m17.L0('.', str3, str4));
    }

    public static a70 w(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        l63 l63Var = new l63(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(il0.j0(l63Var, 10));
        Iterator it = l63Var.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                int[] iArrA1 = gl0.a1(arrayList);
                int[] iArrCopyOf = Arrays.copyOf(iArrA1, iArrA1.length);
                return new a70(Arrays.copyOf(iArrCopyOf, iArrCopyOf.length));
            }
            k63Var.nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
    }

    public static long x(y05 y05Var, int i, int i2) {
        y05Var.N(i);
        if (y05Var.a() < 5) {
            return -9223372036854775807L;
        }
        int iM = y05Var.m();
        if ((8388608 & iM) != 0 || ((2096896 & iM) >> 8) != i2 || (iM & 32) == 0 || y05Var.A() < 7 || y05Var.a() < 7 || (y05Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        y05Var.k(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static Uri y(Uri uri) {
        if (!uri.isHierarchical() || uri.getQueryParameter("CMCD") == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals("CMCD")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str, it.next());
                }
            }
        }
        return builderBuildUpon.build();
    }

    public abstract void z(boolean z);
}
