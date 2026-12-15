package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.testranker.android.R;
import expo.modules.appmetrics.logevents.Severity;
import expo.modules.clipboard.ClipboardFileProvider;
import expo.modules.clipboard.GetImageOptions;
import expo.modules.clipboard.ImageFormat;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class oc8 implements md6 {
    public static ClassLoader a;
    public static Thread b;
    public static final ep2 c = new ep2(new c82(15));
    public static final int[] d = {R.attr.colorPrimary};
    public static final int[] e = {R.attr.colorPrimaryVariant};
    public static Paint f;

    public static boolean A(Context context, int i, boolean z) {
        TypedValue typedValueZ = z(context, i);
        if (typedValueZ == null || typedValueZ.type != 18) {
            return z;
        }
        return typedValueZ.data != 0;
    }

    public static TypedValue B(int i, Context context, String str) {
        TypedValue typedValueZ = z(context, i);
        if (typedValueZ != null) {
            return typedValueZ;
        }
        jf4.m("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i)});
        return null;
    }

    public static TypedValue C(View view, int i) {
        return B(i, view.getContext(), view.getClass().getCanonicalName());
    }

    public static void D(Context context, Intent intent) throws zo6 {
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers == null) {
            listQueryBroadcastReceivers = Collections.EMPTY_LIST;
        }
        if (listQueryBroadcastReceivers.size() == 0) {
            throw new zo6("unable to resolve intent: " + intent.toString());
        }
        for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
            Intent intent2 = new Intent(intent);
            if (resolveInfo != null) {
                intent2.setPackage(resolveInfo.resolvePackageName);
                context.sendBroadcast(intent2);
            }
        }
    }

    public static nf2 E(vi4 vi4Var) {
        vi4Var.getClass();
        String strB = vi4Var.b();
        strB.getClass();
        return new nf2(new of2(strB, nf2.c.a, vi4Var));
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:80:0x00b7 */
    public static synchronized ClassLoader F() {
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        if (a == null) {
            Thread thread2 = b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = b.getContextClassLoader();
                    } catch (SecurityException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 41);
                        sb.append("Failed to get thread context classloader ");
                        sb.append(message);
                        Log.w("DynamiteLoaderV2CL", sb.toString());
                    }
                }
                a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i = 0;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i2];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i++;
                                }
                                if (thread == null) {
                                    try {
                                        tm tmVar = new tm(threadGroup, "GmsDynamite");
                                        try {
                                            tmVar.setContextClassLoader(null);
                                            tmVar.start();
                                            thread = tmVar;
                                        } catch (SecurityException e4) {
                                            e2 = e4;
                                            thread = tmVar;
                                            String message2 = e2.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb2.append("Failed to enumerate thread/threadgroup ");
                                            sb2.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb2.toString());
                                        }
                                    } catch (SecurityException e5) {
                                        e2 = e5;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (SecurityException e6) {
                            e2 = e6;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        try {
                            contextClassLoader = b.getContextClassLoader();
                        } catch (SecurityException e7) {
                            String message3 = e7.getMessage();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(message3).length() + 41);
                            sb3.append("Failed to get thread context classloader ");
                            sb3.append(message3);
                            Log.w("DynamiteLoaderV2CL", sb3.toString());
                        }
                    }
                }
                a = contextClassLoader;
            }
        }
        return a;
    }

    public static void G(String str, int i, List list) {
        if (list.size() == i) {
            return;
        }
        of7.h(str, i, " operation requires ", list.size());
    }

    public static void H(String str, int i, List list) {
        if (list.size() >= i) {
            return;
        }
        of7.h(str, i, " operation requires at least ", list.size());
    }

    public static void I(String str, int i, ArrayList arrayList) {
        if (arrayList.size() <= i) {
            return;
        }
        of7.h(str, i, " operation requires at most ", arrayList.size());
    }

    public static boolean J(vb8 vb8Var) {
        if (vb8Var == null) {
            return false;
        }
        Double dG = vb8Var.g();
        return !dG.isNaN() && dG.doubleValue() >= 0.0d && dG.equals(Double.valueOf(Math.floor(dG.doubleValue())));
    }

    public static vc8 K(String str) {
        vc8 vc8Var;
        if (str == null || str.isEmpty()) {
            vc8Var = null;
        } else {
            vc8Var = (vc8) vc8.I0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (vc8Var != null) {
            return vc8Var;
        }
        p70.s(dr0.i("Unsupported commandId ", str));
        return null;
    }

    public static boolean L(vb8 vb8Var, vb8 vb8Var2) {
        if (!vb8Var.getClass().equals(vb8Var2.getClass())) {
            return false;
        }
        if ((vb8Var instanceof bc8) || (vb8Var instanceof sb8)) {
            return true;
        }
        if (vb8Var instanceof gb8) {
            if (Double.isNaN(vb8Var.g().doubleValue()) || Double.isNaN(vb8Var2.g().doubleValue())) {
                return false;
            }
            return vb8Var.g().equals(vb8Var2.g());
        }
        if (vb8Var instanceof ac8) {
            return vb8Var.j().equals(vb8Var2.j());
        }
        if (vb8Var instanceof ab8) {
            return vb8Var.b().equals(vb8Var2.b());
        }
        return vb8Var == vb8Var2;
    }

    public static int M(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2) || d2 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2))) % 4.294967296E9d);
    }

    public static double N(double d2) {
        if (Double.isNaN(d2)) {
            return 0.0d;
        }
        if (Double.isInfinite(d2) || d2 == 0.0d || d2 == 0.0d) {
            return d2;
        }
        return ((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2));
    }

    public static Object O(vb8 vb8Var) {
        if (vb8.q.equals(vb8Var)) {
            return null;
        }
        if (vb8.p.equals(vb8Var)) {
            return "";
        }
        if (vb8Var instanceof pb8) {
            return P((pb8) vb8Var);
        }
        if (!(vb8Var instanceof wa8)) {
            return !vb8Var.g().isNaN() ? vb8Var.g() : vb8Var.j();
        }
        ArrayList arrayList = new ArrayList();
        wa8 wa8Var = (wa8) vb8Var;
        int i = 0;
        while (i < wa8Var.n()) {
            if (i >= wa8Var.n()) {
                a66.k(dr0.m(new StringBuilder(String.valueOf(i).length() + 21), "Out of bounds index: ", i));
                return null;
            }
            int i2 = i + 1;
            Object objO = O(wa8Var.o(i));
            if (objO != null) {
                arrayList.add(objO);
            }
            i = i2;
        }
        return arrayList;
    }

    public static HashMap P(pb8 pb8Var) {
        HashMap map = new HashMap();
        for (String str : new ArrayList(pb8Var.x.keySet())) {
            Object objO = O(pb8Var.a(str));
            if (objO != null) {
                map.put(str, objO);
            }
        }
        return map;
    }

    public static void Q(fk6 fk6Var) {
        int iM = M(fk6Var.b0("runtime.counter").g().doubleValue() + 1.0d);
        if (iM <= 1000000) {
            fk6Var.Z("runtime.counter", new gb8(Double.valueOf(iM)));
        } else {
            a66.m("Instructions allowed exceeded");
        }
    }

    public static boolean b(BitmapFactory.Options options) {
        if (Build.VERSION.SDK_INT == 34 && options.inPreferredConfig == b02.e()) {
            return ((Boolean) c.get()).booleanValue();
        }
        return false;
    }

    public static void c(Canvas canvas, Context context, int i, int i2) {
        if (f == null) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.blue_noise);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setAlpha(38);
            canvas2.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
            Paint paint2 = new Paint();
            f = paint2;
            paint2.setAntiAlias(true);
            f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            Paint paint3 = f;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint3.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        }
        canvas.drawRect(0.0f, 0.0f, i, i2, f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object d(Context context, Uri uri, tt0 tt0Var) throws Throwable {
        bj0 bj0Var;
        if (tt0Var instanceof bj0) {
            bj0Var = (bj0) tt0Var;
            int i = bj0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bj0Var.y = i - Integer.MIN_VALUE;
            } else {
                bj0Var = new bj0(tt0Var);
            }
        } else {
            bj0Var = new bj0(tt0Var);
        }
        Object objF = bj0Var.x;
        int i2 = bj0Var.y;
        rt0 rt0Var = null;
        if (i2 == 0) {
            tn2.C(objF);
            ra1 ra1Var = xj1.a;
            m91 m91Var = m91.x;
            kh khVar = new kh(context, 3, uri);
            bj0Var.y = 1;
            objF = qj8.F(m91Var, new li(18, rt0Var, khVar), bj0Var);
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
        objF.getClass();
        return objF;
    }

    public static void e(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.N, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                h(context, e, "Theme.MaterialComponents");
            }
        }
        h(context, d, "Theme.AppCompat");
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        of7.p(str);
    }

    public static void g(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.N, i, i2);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            int length = iArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i3], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i3++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        p70.s("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    public static void h(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i)) {
                typedArrayObtainStyledAttributes.recycle();
                p70.s(dr0.j("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:117:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:65:0x018d */
    /* JADX WARN: Code duplicated, block: B:71:0x01cb */
    /* JADX WARN: Code duplicated, block: B:78:0x0201 */
    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    /* JADX WARN: Code duplicated, block: B:80:0x0216 */
    /* JADX WARN: Code duplicated, block: B:81:0x021f */
    /* JADX WARN: Code duplicated, block: B:84:0x0261 */
    public static final Object i(ReactApplicationContext reactApplicationContext, String str, File file, tt0 tt0Var) throws Throwable {
        cj0 cj0Var;
        String strConcat;
        Context context;
        Bitmap bitmap;
        ImageFormat imageFormat;
        File file2;
        File[] fileArrListFiles;
        ImageFormat imageFormat2;
        Context context2;
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        jd jdVar;
        File file3;
        Context context3;
        BufferedOutputStream bufferedOutputStream2;
        Throwable th2;
        yi0 yi0VarB;
        String canonicalPath;
        Map.Entry entry;
        String path;
        String strSubstring;
        String path2;
        if (tt0Var instanceof cj0) {
            cj0Var = (cj0) tt0Var;
            int i = cj0Var.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                cj0Var.D = i - Integer.MIN_VALUE;
            } else {
                cj0Var = new cj0(tt0Var);
            }
        } else {
            cj0Var = new cj0(tt0Var);
        }
        Object obj = cj0Var.C;
        int i2 = cj0Var.D;
        rt0 rt0Var = null;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(obj);
            str.getClass();
            try {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                if (bitmapDecodeByteArray == null) {
                    throw new RuntimeException("Failed to convert base64 into Bitmap");
                }
                String strSubstring2 = str.substring(0, 8);
                ImageFormat imageFormat3 = u17.h0(strSubstring2, "iVBORw0K", false) ? ImageFormat.PNG : u17.h0(strSubstring2, "/9j/", false) ? ImageFormat.JPG : ImageFormat.JPG;
                file.getClass();
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file4 : fileArrListFiles) {
                        if (file4.isDirectory()) {
                            k82.K(file4);
                        } else {
                            file4.delete();
                        }
                    }
                }
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                String strConcat2 = "copied_image".concat(zk.j0(bArr, "", new ul(7), 30));
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = strConcat2.getBytes(qf0.a);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                bArrDigest.getClass();
                String strJ0 = zk.j0(bArrDigest, "", new ul(8), 30);
                int i3 = aj0.a[imageFormat3.ordinal()];
                if (i3 == 1) {
                    strConcat = strJ0.concat(".png");
                } else {
                    if (i3 != 2) {
                        c82.b();
                        return null;
                    }
                    strConcat = strJ0.concat(".jpeg");
                }
                File file5 = new File(file, strConcat);
                context = reactApplicationContext;
                cj0Var.x = context;
                cj0Var.y = bitmapDecodeByteArray;
                cj0Var.z = imageFormat3;
                cj0Var.A = file5;
                cj0Var.D = 1;
                ra1 ra1Var = xj1.a;
                if (qj8.F(m91.x, new li(18, rt0Var, new zi0(file5, 1)), cj0Var) != ov0Var) {
                    bitmap = bitmapDecodeByteArray;
                    imageFormat = imageFormat3;
                    file2 = file5;
                }
                return ov0Var;
            } catch (RuntimeException e2) {
                throw new e83("Invalid base64 image: " + ((Object) str.substring(0, Math.min(str.length(), 32)).concat(str.length() > 32 ? "..." : "")), e2);
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bufferedOutputStream2 = cj0Var.B;
                file3 = cj0Var.A;
                context3 = cj0Var.x;
                try {
                    tn2.C(obj);
                    qj8.f(bufferedOutputStream2, null);
                    File file6 = ClipboardFileProvider.z;
                    String str2 = context3.getApplicationInfo().packageName + ".ClipboardFileProvider";
                    file3.getClass();
                    yi0VarB = t78.B(context3, str2);
                    try {
                        canonicalPath = file3.getCanonicalPath();
                        canonicalPath.getClass();
                        entry = null;
                        for (Object obj2 : yi0VarB.b.entrySet()) {
                            obj2.getClass();
                            Map.Entry entry2 = (Map.Entry) obj2;
                            path2 = ((File) entry2.getValue()).getPath();
                            path2.getClass();
                            if (!u17.h0(canonicalPath, path2, false) && (entry == null || path2.length() > ((File) entry.getValue()).getPath().length())) {
                                entry = entry2;
                            }
                        }
                        if (entry == null) {
                            jf4.o(canonicalPath, "Failed to find configured root that contains ");
                            return null;
                        }
                        path = ((File) entry.getValue()).getPath();
                        path.getClass();
                        if (u17.a0(path, "/", false)) {
                            strSubstring = canonicalPath.substring(path.length());
                        } else {
                            strSubstring = canonicalPath.substring(path.length() + 1);
                        }
                        ClipData clipDataNewUri = ClipData.newUri(context3.getContentResolver(), "image", new Uri.Builder().scheme("content").authority(yi0VarB.a).encodedPath(bv0.i(Uri.encode((String) entry.getKey()), "/", Uri.encode(strSubstring, "/"))).build());
                        clipDataNewUri.getClass();
                        return clipDataNewUri;
                    } catch (IOException unused) {
                        p70.s(dr0.h(file3, "Failed to resolve canonical path for "));
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        qj8.f(bufferedOutputStream, th2);
                        throw th4;
                    }
                }
            }
            file2 = cj0Var.A;
            imageFormat2 = cj0Var.z;
            bitmap = cj0Var.y;
            context2 = cj0Var.x;
            tn2.C(obj);
            bufferedOutputStream = new BufferedOutputStream((FileOutputStream) obj);
            try {
                bitmap.compress(imageFormat2.getCompressFormat(), 100, bufferedOutputStream);
                jdVar = new jd(9, bufferedOutputStream);
                cj0Var.x = context2;
                cj0Var.y = null;
                cj0Var.z = null;
                cj0Var.A = file2;
                cj0Var.B = bufferedOutputStream;
                cj0Var.D = 3;
                if (ve2.A(jdVar, cj0Var) != ov0Var) {
                    file3 = file2;
                    context3 = context2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    qj8.f(bufferedOutputStream2, null);
                    File file7 = ClipboardFileProvider.z;
                    String str3 = context3.getApplicationInfo().packageName + ".ClipboardFileProvider";
                    file3.getClass();
                    yi0VarB = t78.B(context3, str3);
                    try {
                        canonicalPath = file3.getCanonicalPath();
                        canonicalPath.getClass();
                        entry = null;
                        while (r2.hasNext()) {
                            obj2.getClass();
                            Map.Entry entry3 = (Map.Entry) obj2;
                            path2 = ((File) entry3.getValue()).getPath();
                            path2.getClass();
                            if (!u17.h0(canonicalPath, path2, false)) {
                            }
                        }
                        if (entry == null) {
                            jf4.o(canonicalPath, "Failed to find configured root that contains ");
                            return null;
                        }
                        path = ((File) entry.getValue()).getPath();
                        path.getClass();
                        if (u17.a0(path, "/", false)) {
                            strSubstring = canonicalPath.substring(path.length());
                        } else {
                            strSubstring = canonicalPath.substring(path.length() + 1);
                        }
                        ClipData clipDataNewUri2 = ClipData.newUri(context3.getContentResolver(), "image", new Uri.Builder().scheme("content").authority(yi0VarB.a).encodedPath(bv0.i(Uri.encode((String) entry.getKey()), "/", Uri.encode(strSubstring, "/"))).build());
                        clipDataNewUri2.getClass();
                        return clipDataNewUri2;
                    } catch (IOException unused2) {
                        p70.s(dr0.h(file3, "Failed to resolve canonical path for "));
                        return null;
                    }
                }
                return ov0Var;
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                try {
                    throw th2;
                } catch (Throwable th6) {
                    qj8.f(bufferedOutputStream, th2);
                    throw th6;
                }
            }
        }
        file2 = cj0Var.A;
        ImageFormat imageFormat4 = cj0Var.z;
        bitmap = cj0Var.y;
        Context context4 = cj0Var.x;
        tn2.C(obj);
        imageFormat = imageFormat4;
        context = context4;
        zi0 zi0Var = new zi0(file2, 0);
        cj0Var.x = context;
        cj0Var.y = bitmap;
        cj0Var.z = imageFormat;
        cj0Var.A = file2;
        cj0Var.D = 2;
        Object objA = ve2.A(zi0Var, cj0Var);
        if (objA != ov0Var) {
            Context context5 = context;
            imageFormat2 = imageFormat;
            obj = objA;
            context2 = context5;
            bufferedOutputStream = new BufferedOutputStream((FileOutputStream) obj);
            try {
                bitmap.compress(imageFormat2.getCompressFormat(), 100, bufferedOutputStream);
                jdVar = new jd(9, bufferedOutputStream);
                cj0Var.x = context2;
                cj0Var.y = null;
                cj0Var.z = null;
                cj0Var.A = file2;
                cj0Var.B = bufferedOutputStream;
                cj0Var.D = 3;
                if (ve2.A(jdVar, cj0Var) != ov0Var) {
                    file3 = file2;
                    context3 = context2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    qj8.f(bufferedOutputStream2, null);
                    File file8 = ClipboardFileProvider.z;
                    String str4 = context3.getApplicationInfo().packageName + ".ClipboardFileProvider";
                    file3.getClass();
                    yi0VarB = t78.B(context3, str4);
                    try {
                        canonicalPath = file3.getCanonicalPath();
                        canonicalPath.getClass();
                        entry = null;
                        while (r2.hasNext()) {
                            obj2.getClass();
                            Map.Entry entry4 = (Map.Entry) obj2;
                            path2 = ((File) entry4.getValue()).getPath();
                            path2.getClass();
                            if (!u17.h0(canonicalPath, path2, false)) {
                            }
                        }
                        if (entry == null) {
                            jf4.o(canonicalPath, "Failed to find configured root that contains ");
                            return null;
                        }
                        path = ((File) entry.getValue()).getPath();
                        path.getClass();
                        if (u17.a0(path, "/", false)) {
                            strSubstring = canonicalPath.substring(path.length());
                        } else {
                            strSubstring = canonicalPath.substring(path.length() + 1);
                        }
                        ClipData clipDataNewUri3 = ClipData.newUri(context3.getContentResolver(), "image", new Uri.Builder().scheme("content").authority(yi0VarB.a).encodedPath(bv0.i(Uri.encode((String) entry.getKey()), "/", Uri.encode(strSubstring, "/"))).build());
                        clipDataNewUri3.getClass();
                        return clipDataNewUri3;
                    } catch (IOException unused3) {
                        p70.s(dr0.h(file3, "Failed to resolve canonical path for "));
                        return null;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                th2 = th;
                try {
                    throw th2;
                } catch (Throwable th8) {
                    qj8.f(bufferedOutputStream, th2);
                    throw th8;
                }
            }
        }
        return ov0Var;
    }

    public static final ArrayList j(ArrayList arrayList, List list, tk2 tk2Var) {
        vn3 vn3VarF;
        list.getClass();
        arrayList.size();
        list.size();
        ArrayList<Pair> arrayListH1 = gl0.h1(arrayList, list);
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayListH1, 10));
        for (Pair pair : arrayListH1) {
            vn3 vn3Var = (vn3) pair.x;
            bs7 bs7Var = (bs7) pair.y;
            int i = bs7Var.D;
            cd annotations = bs7Var.getAnnotations();
            vi4 name = bs7Var.getName();
            name.getClass();
            boolean zK1 = bs7Var.k1();
            boolean z = bs7Var.F;
            boolean z2 = bs7Var.G;
            if (bs7Var.H != null) {
                int i2 = af1.a;
                nf4 nf4VarD = ye1.d(tk2Var);
                nf4VarD.getClass();
                vn3VarF = nf4VarD.g().f(vn3Var);
            } else {
                vn3VarF = null;
            }
            vn3 vn3Var2 = vn3VarF;
            dt6 dt6VarE = bs7Var.e();
            dt6VarE.getClass();
            arrayList2.add(new bs7(tk2Var, null, i, annotations, name, vn3Var, zK1, z, z2, vn3Var2, dt6VarE));
        }
        return arrayList2;
    }

    public static ad2 k(Context context) {
        ProviderInfo providerInfo;
        yc2 yc2Var;
        ApplicationInfo applicationInfo;
        int i = 20;
        so4 n81Var = Build.VERSION.SDK_INT >= 28 ? new n81(i) : new so4(i);
        PackageManager packageManager = context.getPackageManager();
        qj8.e(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            yc2Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrF0 = n81Var.F0(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrF0) {
                    arrayList.add(signature.toByteArray());
                }
                yc2Var = new yc2(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                yc2Var = null;
            }
        }
        if (yc2Var == null) {
            return null;
        }
        return new ad2(new zc2(context, yc2Var));
    }

    public static ObjectAnimator l(View view, hf7 hf7Var, int i, int i2, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, kr6 kr6Var) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) hf7Var.b.getTag(R.id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - i) + translationX;
            f3 = (iArr[1] - i2) + translationY;
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f5));
        if7 if7Var = new if7(view, hf7Var.b, translationX, translationY);
        kr6Var.a(if7Var);
        objectAnimatorOfPropertyValuesHolder.addListener(if7Var);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static final hk3 m(zh3 zh3Var, List list, boolean z, List list2) {
        li0 li0VarD;
        zg7 zg7Var;
        xy6 xy6Var;
        zh3Var.getClass();
        list.getClass();
        list2.getClass();
        ai3 ai3Var = zh3Var instanceof ai3 ? (ai3) zh3Var : null;
        if (ai3Var == null || (li0VarD = ai3Var.d()) == null) {
            StringBuilder sb = new StringBuilder("Cannot create type for an unsupported classifier: ");
            sb.append(zh3Var);
            Class<?> cls = zh3Var.getClass();
            sb.append(" (");
            sb.append(cls);
            sb.append(')');
            throw new rn3(sb.toString());
        }
        eh7 eh7VarO = li0VarD.o();
        eh7VarO.getClass();
        List parameters = eh7VarO.getParameters();
        parameters.getClass();
        if (parameters.size() != list.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + list.size() + " were provided.");
        }
        if (list2.isEmpty()) {
            zg7.y.getClass();
            zg7Var = zg7.z;
        } else {
            zg7.y.getClass();
            zg7Var = zg7.z;
        }
        List parameters2 = eh7VarO.getParameters();
        parameters2.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            lk3 lk3Var = (lk3) obj;
            hk3 hk3Var = (hk3) lk3Var.b;
            vn3 vn3Var = hk3Var != null ? hk3Var.x : null;
            mk3 mk3Var = lk3Var.a;
            int i3 = mk3Var == null ? -1 : bi3.a[mk3Var.ordinal()];
            if (i3 == -1) {
                Object obj2 = parameters2.get(i);
                obj2.getClass();
                xy6Var = new xy6((ai7) obj2);
            } else if (i3 == 1) {
                vn3Var.getClass();
                xy6Var = new xy6(vn3Var, fs7.z);
            } else if (i3 == 2) {
                vn3Var.getClass();
                xy6Var = new xy6(vn3Var, fs7.A);
            } else {
                if (i3 != 3) {
                    c82.b();
                    return null;
                }
                vn3Var.getClass();
                xy6Var = new xy6(vn3Var, fs7.B);
            }
            arrayList.add(xy6Var);
            i = i2;
        }
        return new hk3(l70.G(zg7Var, eh7VarO, arrayList, z), null);
    }

    public static String n(int i) {
        if (i == 1) {
            return "topError";
        }
        if (i == 2) {
            return "topLoad";
        }
        if (i == 3) {
            return "topLoadEnd";
        }
        if (i == 4) {
            return "topLoadStart";
        }
        if (i == 5) {
            return "topProgress";
        }
        throw new IllegalStateException(("Invalid image event: " + i).toString());
    }

    public static final Field o(wj3 wj3Var) {
        wj3Var.getClass();
        dk3 dk3VarC = uq7.c(wj3Var);
        if (dk3VarC != null) {
            return (Field) dk3VarC.H.getValue();
        }
        return null;
    }

    public static final Method p(ki3 ki3Var) {
        sb0 sb0VarO;
        ki3Var.getClass();
        mh3 mh3VarA = uq7.a(ki3Var);
        Member memberB = (mh3VarA == null || (sb0VarO = mh3VarA.o()) == null) ? null : sb0VarO.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static final tp3 q(if4 if4Var) {
        if4 if4Var2;
        if4Var.getClass();
        int i = af1.a;
        Iterator it = if4Var.Z().L().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                if4Var2 = null;
                break;
            }
            vn3 vn3Var = (vn3) it.next();
            if (!gn3.y(vn3Var)) {
                li0 li0VarA = vn3Var.L().a();
                if (ye1.m(li0VarA, wh0.x) || ye1.m(li0VarA, wh0.z)) {
                    li0VarA.getClass();
                    if4Var2 = (if4) li0VarA;
                    break;
                }
            }
        }
        if (if4Var2 == null) {
            return null;
        }
        ja4 ja4VarL = if4Var2.L();
        tp3 tp3Var = ja4VarL instanceof tp3 ? (tp3) ja4VarL : null;
        return tp3Var == null ? q(if4Var2) : tp3Var;
    }

    public static ResolveInfo r(xf2 xf2Var) {
        return xf2Var.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static String t(r7 r7Var) {
        r7Var.getClass();
        if (r7Var instanceof p7) {
            return "image/*";
        }
        if (r7Var instanceof q7) {
            return "video/*";
        }
        if (r7Var instanceof o7) {
            return null;
        }
        c82.b();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object u(ReactApplicationContext reactApplicationContext, Uri uri, GetImageOptions getImageOptions, tt0 tt0Var) throws Throwable {
        dj0 dj0Var;
        ImageFormat imageFormat;
        Bitmap bitmap;
        ByteArrayOutputStream byteArrayOutputStream;
        if (tt0Var instanceof dj0) {
            dj0Var = (dj0) tt0Var;
            int i = dj0Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                dj0Var.C = i - Integer.MIN_VALUE;
            } else {
                dj0Var = new dj0(tt0Var);
            }
        } else {
            dj0Var = new dj0(tt0Var);
        }
        Object objD = dj0Var.B;
        int i2 = dj0Var.C;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(objD);
            dj0Var.x = getImageOptions;
            dj0Var.C = 1;
            objD = d(reactApplicationContext, uri, dj0Var);
            if (objD != ov0Var) {
            }
            return ov0Var;
        }
        if (i2 == 1) {
            getImageOptions = dj0Var.x;
            tn2.C(objD);
        } else {
            if (i2 != 2) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteArrayOutputStream = dj0Var.A;
            imageFormat = dj0Var.z;
            bitmap = dj0Var.y;
            tn2.C(objD);
        }
        return new h23(dr0.j("data:", imageFormat.getMimeType(), ";base64,") + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0), bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmap2 = (Bitmap) objD;
        imageFormat = getImageOptions.getImageFormat();
        int jpegQuality = (int) (getImageOptions.getJpegQuality() * 100.0d);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        bitmap2.compress(imageFormat.getCompressFormat(), jpegQuality, byteArrayOutputStream2);
        dj0Var.x = null;
        dj0Var.y = bitmap2;
        dj0Var.z = imageFormat;
        dj0Var.A = byteArrayOutputStream2;
        dj0Var.C = 2;
        if (g07.D(dj0Var) != ov0Var) {
            bitmap = bitmap2;
            byteArrayOutputStream = byteArrayOutputStream2;
            return new h23(dr0.j("data:", imageFormat.getMimeType(), ";base64,") + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0), bitmap.getWidth(), bitmap.getHeight());
        }
        return ov0Var;
    }

    public static final ex3 v(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        k14 k14Var = new k14();
        k14Var.put("expo.error.source", str2);
        k14Var.put("expo.error.is_fatal", Boolean.valueOf(z));
        k14Var.put("exception.type", str3);
        k14Var.put("exception.message", str4);
        k14Var.put("exception.stacktrace", str5);
        if (str6 != null) {
            k14Var.put("expo.error.component_stack", str6);
        }
        k14 k14VarB = k14Var.b();
        String rawValue = (z ? Severity.FATAL : Severity.ERROR).getRawValue();
        rc3 rc3Var = sc3.d;
        ek3 ek3VarSerializer = ge3.Companion.serializer();
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(k14VarB.F));
        for (Map.Entry entry : (l14) k14VarB.entrySet()) {
            linkedHashMap.put(entry.getKey(), hm5.j0(entry.getValue()));
        }
        return new ex3(str, str7, "js.exception", null, rawValue, rc3Var.d(ek3VarSerializer, new ge3(linkedHashMap)), 0, 145);
    }

    public static TypedArray w(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        e(context, attributeSet, i, i2);
        g(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    public static zu4 x(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        e(context, attributeSet, i, i2);
        g(context, attributeSet, iArr, i, i2, iArr2);
        return new zu4(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static qi2 y(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zH0 = u17.h0(str, "HTTP/1.", false);
        vg5 vg5Var = vg5.y;
        if (zH0) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                vg5Var = vg5.z;
            }
        } else {
            if (!u17.h0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new qi2(vg5Var, i3, strSubstring, 17);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static TypedValue z(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    @Override // defpackage.md6
    public Matrix a(Matrix matrix, Rect rect, int i, int i2, float f2, float f3) {
        s(matrix, rect, i, i2, f2, f3, rect.width() / i, rect.height() / i2);
        return matrix;
    }

    public abstract void s(Matrix matrix, Rect rect, int i, int i2, float f2, float f3, float f4, float f5);
}
