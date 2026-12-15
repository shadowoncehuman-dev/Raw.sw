package defpackage;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.bumptech.glide.a;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.bumptech.glide.module.AppGlideModule;
import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hl0 {
    public static volatile Handler c = null;
    public static boolean h = false;
    public static Method i = null;
    public static boolean j = false;
    public static Field k;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] b = new char[64];
    public static final Type[] d = new Type[0];
    public static final r93 e = new r93();
    public static final q93 f = new q93();
    public static final ph4 g = new ph4(11);

    public static ud5 A(rd5 rd5Var, cd cdVar, boolean z, dt6 dt6Var) {
        if (cdVar == null) {
            a(18);
            throw null;
        }
        if (dt6Var != null) {
            return new ud5(rd5Var, cdVar, rd5Var.p(), rd5Var.getVisibility(), z, false, false, 1, null, dt6Var);
        }
        a(19);
        throw null;
    }

    public static ms3 B() {
        return new ms3(10);
    }

    public static yd5 C(rd5 rd5Var, cd cdVar, cd cdVar2, boolean z, bf1 bf1Var, dt6 dt6Var) {
        if (cdVar == null) {
            a(8);
            throw null;
        }
        if (cdVar2 == null) {
            a(9);
            throw null;
        }
        if (bf1Var == null) {
            a(10);
            throw null;
        }
        if (dt6Var == null) {
            a(11);
            throw null;
        }
        yd5 yd5Var = new yd5(rd5Var, cdVar, rd5Var.p(), bf1Var, z, false, false, 1, null, dt6Var);
        yd5Var.K = yd5.l1(yd5Var, rd5Var.getType(), cdVar2);
        return yd5Var;
    }

    public static boolean D(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = nw7.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = mw7.d;
        mw7 mw7Var = (mw7) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (mw7Var == null) {
            mw7Var = new mw7();
            mw7Var.a = null;
            mw7Var.b = null;
            mw7Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, mw7Var);
        }
        WeakReference weakReference2 = mw7Var.c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        mw7Var.c = new WeakReference(keyEvent);
        if (mw7Var.b == null) {
            mw7Var.b = new SparseArray();
        }
        SparseArray sparseArray = mw7Var.b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        throw d37.h(size, arrayList);
    }

    public static boolean E(wk3 wk3Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (wk3Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return wk3Var.f(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!h) {
                            try {
                                i = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            h = true;
                        }
                        Method method = i;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (nw7.d(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!j) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        k = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    j = true;
                }
                Field field = k;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                        onKeyListener = null;
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (nw7.d(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && nw7.d(view, keyEvent)) || wk3Var.f(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public static boolean F(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean G(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return G(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        if (typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName())) {
            return true;
        }
        return false;
    }

    public static int H(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    public static int I(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i2 = pq7.a[config.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2 && i2 != 3) {
                return i2 != 4 ? 4 : 8;
            }
        }
        return i3;
    }

    public static Type J(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return J(cls.getGenericInterfaces()[i2], interfaces[i2], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return J(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static int K(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static Class L(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            q23.h(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) L(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return L(((WildcardType) type).getUpperBounds()[0]);
        }
        of7.k(type, "> is of type ", type == null ? "null" : type.getClass().getName(), "Expected a Class, ParameterizedType, or GenericArrayType, but <");
        return null;
    }

    public static ArrayList M(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Handler N() {
        if (c == null) {
            synchronized (hl0.class) {
                try {
                    if (c == null) {
                        c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static int O(int i2, int i3) {
        return (i3 * 31) + i2;
    }

    public static int P(int i2, Object obj) {
        return O(obj == null ? 0 : obj.hashCode(), i2);
    }

    public static boolean Q(tk2 tk2Var) {
        if (tk2Var.k() != 4) {
            return false;
        }
        f51 f51VarH = tk2Var.h();
        int i2 = ye1.a;
        return ye1.m(f51VarH, wh0.z);
    }

    public static boolean R(int i2, int i3) {
        if (i2 > 0 || i2 == Integer.MIN_VALUE) {
            return i3 > 0 || i3 == Integer.MIN_VALUE;
        }
        return false;
    }

    public static List S(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List T(Object... objArr) {
        objArr.getClass();
        if (objArr.length <= 0) {
            return dr1.x;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List U(Object obj) {
        return obj != null ? S(obj) : dr1.x;
    }

    public static ArrayList V(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ak(objArr, true));
    }

    public static final List W(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : S(list.get(0));
        }
        return dr1.x;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065 */
    public static ArrayList X(y05 y05Var) {
        char c2;
        ArrayList arrayList;
        boolean z;
        int i2;
        Object wc5Var;
        y05 y05Var2 = y05Var;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (y05Var2.A() == 0) {
            char c3 = 7;
            y05Var2.O(7);
            int iM = y05Var2.m();
            boolean z2 = true;
            if (iM == 1684433976) {
                y05 y05Var3 = new y05();
                Inflater inflater = new Inflater(true);
                try {
                    if (!sq7.I(y05Var2, y05Var3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    y05Var2 = y05Var3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iM == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i3 = y05Var2.b;
            int i4 = y05Var2.c;
            while (i3 < i4) {
                int iM2 = y05Var2.m() + i3;
                if (iM2 > i3 && iM2 <= i4) {
                    if (y05Var2.m() == 1835365224) {
                        int iM3 = y05Var2.m();
                        if (iM3 > 10000) {
                            c2 = c3;
                            ArrayList arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z = z2;
                            i2 = i4;
                            wc5Var = arrayList4;
                        } else {
                            float[] fArr = new float[iM3];
                            for (int i5 = 0; i5 < iM3; i5++) {
                                fArr[i5] = Float.intBitsToFloat(y05Var2.m());
                            }
                            int iM4 = y05Var2.m();
                            if (iM4 > 32000) {
                                c2 = c3;
                                ArrayList arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z = z2;
                                i2 = i4;
                                wc5Var = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c2 = c3;
                                ArrayList arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iM3) * 2.0d) / dLog);
                                z = z2;
                                byte[] bArr = y05Var2.a;
                                be0 be0Var = new be0(bArr, bArr.length);
                                be0Var.q(y05Var2.b * 8);
                                float[] fArr2 = new float[iM4 * 5];
                                int i6 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList7 = arrayList6;
                                int i7 = 0;
                                int i8 = 0;
                                while (true) {
                                    if (i7 < iM4) {
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 < i6) {
                                                int i10 = iArr[i9];
                                                int i11 = be0Var.i(iCeil);
                                                int i12 = ((i11 >> 1) ^ (-(i11 & 1))) + i10;
                                                if (i12 < iM3 && i12 >= 0) {
                                                    fArr2[i8] = fArr[i12];
                                                    iArr[i9] = i12;
                                                    i9++;
                                                    i8++;
                                                    i6 = 5;
                                                }
                                            } else {
                                                i7++;
                                                i6 = 5;
                                            }
                                        }
                                    } else {
                                        be0Var.q((be0Var.g() + 7) & (-8));
                                        int i13 = 32;
                                        int i14 = be0Var.i(32);
                                        z40[] z40VarArr = new z40[i14];
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < i14) {
                                                int i16 = be0Var.i(8);
                                                int i17 = be0Var.i(8);
                                                int i18 = be0Var.i(i13);
                                                if (i18 <= 128000) {
                                                    int i19 = i14;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iM4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[i18 * 3];
                                                    float[] fArr5 = new float[i18 * 2];
                                                    i2 = i4;
                                                    int i20 = 0;
                                                    int i21 = 0;
                                                    while (true) {
                                                        if (i20 < i18) {
                                                            int i22 = be0Var.i(iCeil2);
                                                            be0 be0Var2 = be0Var;
                                                            int i23 = ((i22 >> 1) ^ (-(i22 & 1))) + i21;
                                                            if (i23 >= 0 && i23 < iM4) {
                                                                int i24 = i20 * 3;
                                                                int i25 = i23 * 5;
                                                                fArr4[i24] = fArr3[i25];
                                                                fArr4[i24 + 1] = fArr3[i25 + 1];
                                                                fArr4[i24 + 2] = fArr3[i25 + 2];
                                                                int i26 = i20 * 2;
                                                                fArr5[i26] = fArr3[i25 + 3];
                                                                fArr5[i26 + 1] = fArr3[i25 + 4];
                                                                i20++;
                                                                i21 = i23;
                                                                be0Var = be0Var2;
                                                            }
                                                        } else {
                                                            z40VarArr[i15] = new z40(i16, i17, fArr4, fArr5);
                                                            i15++;
                                                            i14 = i19;
                                                            fArr2 = fArr3;
                                                            i4 = i2;
                                                            be0Var = be0Var;
                                                            i13 = 32;
                                                        }
                                                    }
                                                }
                                                wc5Var = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i2 = i4;
                                                wc5Var = new wc5(z40VarArr);
                                                arrayList = arrayList7;
                                            }
                                        }
                                    }
                                    i2 = i4;
                                    wc5Var = arrayList7;
                                    arrayList = arrayList7;
                                }
                            }
                        }
                        if (wc5Var == null) {
                            return arrayList;
                        }
                        arrayList3.add(wc5Var);
                    } else {
                        c2 = c3;
                        arrayList = arrayList2;
                        z = z2;
                        i2 = i4;
                    }
                    y05Var2.N(iM2);
                    i3 = iM2;
                    c3 = c2;
                    z2 = z;
                    arrayList2 = arrayList;
                    i4 = i2;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }

    public static final void Y(lp1 lp1Var, qo4 qo4Var, oz4 oz4Var, vi4 vi4Var) {
        lp1Var.getClass();
        qo4Var.getClass();
        oz4Var.getClass();
        vi4Var.getClass();
        String str = ((pz4) oz4Var).C.a.a;
        vi4Var.b().getClass();
        str.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e */
    public static final zg7 Z(zg7 zg7Var, cd cdVar) {
        zg7 zg7VarV;
        zg7Var.getClass();
        if (gd.a(zg7Var) == cdVar) {
            return zg7Var;
        }
        fd fdVar = (fd) gd.b.o(gd.a[0], zg7Var);
        if (fdVar != null) {
            if (zg7Var.isEmpty()) {
                zg7VarV = zg7Var;
            } else {
                nk nkVar = zg7Var.x;
                ArrayList arrayList = new ArrayList();
                for (Object obj : nkVar) {
                    if (!t73.d((fd) obj, fdVar)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == zg7Var.x.a()) {
                    zg7VarV = zg7Var;
                } else {
                    zg7.y.getClass();
                    zg7VarV = b57.v(arrayList);
                }
            }
            if (zg7VarV != null) {
                zg7Var = zg7VarV;
            }
        }
        if (cdVar.iterator().hasNext() || !cdVar.isEmpty()) {
            fd fdVar2 = new fd(cdVar);
            b57 b57Var = zg7.y;
            nh3 nh3VarB = iz5.a.b(fd.class);
            b57Var.getClass();
            String strE = nh3VarB.e();
            strE.getClass();
            if (zg7Var.x.get(b57Var.x(strE)) == null) {
                return zg7Var.isEmpty() ? new zg7(S(fdVar2)) : b57.v(gl0.O0(gl0.b1(zg7Var), fdVar2));
            }
        }
        return zg7Var;
    }

    public static /* synthetic */ void a(int i2) {
        String str = (i2 == 12 || i2 == 23 || i2 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i2 == 12 || i2 == 23 || i2 == 25) ? 2 : 3];
        switch (i2) {
            case NotificationsService.ERROR_CODE /* 1 */:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i2 == 12) {
            objArr[1] = "createSetter";
        } else if (i2 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i2 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i2) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 != 12 && i2 != 23 && i2 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0054 */
    /* JADX WARN: Code duplicated, block: B:41:0x007f */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 */
    /* JADX WARN: Code duplicated, block: B:46:0x0095 */
    /* JADX WARN: Code duplicated, block: B:47:0x009b */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:54:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:59:0x00df */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe */
    /* JADX WARN: Code duplicated, block: B:68:0x0105 */
    /* JADX WARN: Code duplicated, block: B:70:0x0116 */
    /* JADX WARN: Code duplicated, block: B:76:0x0127 */
    /* JADX WARN: Code duplicated, block: B:77:0x012e */
    /* JADX WARN: Code duplicated, block: B:92:0x00d0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [d] */
    /* JADX WARN: Type inference failed for: r11v4, types: [d] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Type a0(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeA0;
        Type[] upperBounds2;
        Type typeA1;
        Type[] lowerBounds2;
        Type typeA2;
        boolean z;
        Type[] actualTypeArguments;
        int length;
        Type cVar;
        Type typeA3;
        Type genericComponentType;
        Type typeA4;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i2 = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (typeA0 instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) typeA0).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{typeA0};
                                }
                                type2 = new d(upperBounds2, d);
                                break;
                            }
                            typeA1 = a0(type, cls, lowerBounds[0], map);
                            if (typeA1 != lowerBounds[0]) {
                                break;
                            }
                            if (typeA1 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeA1).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeA1};
                            }
                            type2 = new d(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeA2 = a0(type, cls, ownerType, map);
                        z = !Objects.equals(typeA2, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i2 < length) {
                            typeA3 = a0(type, cls, actualTypeArguments[i2], map);
                            if (Objects.equals(typeA3, actualTypeArguments[i2])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i2] = typeA3;
                            }
                            i2++;
                        }
                        if (z) {
                            break;
                        }
                        cVar = new c(typeA2, type2.getRawType(), actualTypeArguments);
                        type2 = cVar;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeA4 = a0(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeA4)) {
                        cVar = new b(typeA4);
                        type2 = cVar;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeA0 = a0(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (typeA0 instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) typeA0).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{typeA0};
                                    }
                                    type2 = new d(upperBounds2, d);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeA1 = a0(type, cls, lowerBounds[0], map);
                            if (typeA1 != lowerBounds[0]) {
                                break;
                            }
                            if (typeA1 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeA1).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeA1};
                            }
                            type2 = new d(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeA2 = a0(type, cls, ownerType2, map);
                        z = !Objects.equals(typeA2, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i2 < length) {
                            typeA3 = a0(type, cls, actualTypeArguments[i2], map);
                            if (Objects.equals(typeA3, actualTypeArguments[i2])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i2] = typeA3;
                            }
                            i2++;
                        }
                        if (z) {
                            break;
                        }
                        cVar = new c(typeA2, type2.getRawType(), actualTypeArguments);
                        type2 = cVar;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeA4 = a0(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeA4)) {
                        break;
                    }
                    cVar = new b(typeA4);
                    type2 = cVar;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeA5 = a0(type, cls, componentType, map);
                if (!Objects.equals(componentType, typeA5)) {
                    cVar = new b(typeA5);
                    type2 = cVar;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 == null) {
                type2 = typeVariable;
            } else {
                Type typeJ = J(type, cls, cls4);
                if (typeJ instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i2 >= length2) {
                            of7.c();
                            return null;
                        }
                        if (typeVariable.equals(typeParameters[i2])) {
                            type2 = ((ParameterizedType) typeJ).getActualTypeArguments()[i2];
                            break;
                        }
                        i2++;
                    }
                } else {
                    type2 = typeVariable;
                }
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    public static Object b(Object obj, String str) {
        HashMap map = (HashMap) obj;
        if (!map.containsKey(str)) {
            return e;
        }
        Object obj2 = map.get(str);
        return obj2 == null ? f : obj2;
    }

    public static String b0(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static final nf2 c(nf2 nf2Var, String str) {
        return nf2Var.a(vi4.e(str));
    }

    public static void c0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static void d(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = g93.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = o45.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final zg7 d0(cd cdVar) {
        cdVar.getClass();
        if (cdVar.isEmpty()) {
            zg7.y.getClass();
            return zg7.z;
        }
        b57 b57Var = zg7.y;
        List listS = S(new fd(cdVar));
        b57Var.getClass();
        return b57.v(listS);
    }

    public static final void e(int i2, StringBuilder sb) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("?");
            if (i3 < i2 - 1) {
                sb.append(",");
            }
        }
    }

    public static t58 e0(Object obj) {
        return new t58(obj.getClass().getSimpleName(), 29);
    }

    public static ArrayList f(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ak(objArr, true));
    }

    public static String f0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static void g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        p70.s("You must call this method on the main thread");
    }

    public static lr7 g0(or1 or1Var) {
        or1Var.getClass();
        InputStream inputStreamW = or1Var.w();
        try {
            if (inputStreamW == null) {
                return new jr7(false, "No input stream available");
            }
            try {
                kn2 kn2VarA = kn2.a(inputStreamW);
                ArrayList arrayList = kn2VarA.e;
                boolean z = kn2VarA.f;
                if (!z) {
                    throw new IllegalStateException("getScreenWidth called before decode");
                }
                int i2 = kn2VarA.c;
                if (!z) {
                    throw new IllegalStateException("getScreenHeight called before decode");
                }
                int i3 = kn2VarA.d;
                if (i2 <= 0 || i3 <= 0) {
                    jr7 jr7Var = new jr7(false, "GIF invalid logical screen size: " + i2 + " x " + i3);
                    inputStreamW.close();
                    return jr7Var;
                }
                int i4 = i2 * i3;
                if (!z) {
                    throw new IllegalStateException("getFrameCount called before decode");
                }
                int size = i4 * arrayList.size();
                if (size <= 100000000) {
                    inputStreamW.close();
                    return jr7.A;
                }
                if (!kn2VarA.f) {
                    throw new IllegalStateException("getFrameCount called before decode");
                }
                jr7 jr7Var2 = new jr7(false, "GIF too large: " + i2 + " x " + i3 + " x " + arrayList.size() + " frames = " + size + " pixels");
                inputStreamW.close();
                return jr7Var2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(inputStreamW, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            return new jr7(false, dr0.i("Error parsing GIF: ", e2.getMessage()));
        }
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int h0(int i2) {
        return (i2 >>> 1) ^ (-(i2 & 1));
    }

    public static ms3 i(ms3 ms3Var) {
        ms3Var.g();
        ms3Var.z = true;
        return ms3Var.y > 0 ? ms3Var : ms3.A;
    }

    public static long i0(long j2) {
        return (j2 >>> 1) ^ (-(1 & j2));
    }

    public static Type j(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new b(j(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new c(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new b(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new d(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void k(long j2, String str) {
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j2 + ") must be >= 0");
    }

    public static void l(Type type) {
        q23.h(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static void m(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static Uri n(String str, Context context) {
        a46 a46Var = a46.a;
        context.getClass();
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        u17.f0(lowerCase, "-", "_");
        int iA = a46Var.a(context, str, "drawable");
        if (iA != 0) {
            return Uri.parse("res:/" + iA);
        }
        int iA2 = a46Var.a(context, str, "raw");
        if (iA2 == 0) {
            return u17.h0(str, "asset:/", false) ? Uri.parse("file:///android_asset/".concat(m17.z0(str, "asset:/"))) : Uri.parse("file:///android_asset/".concat(str));
        }
        return Uri.parse("res:/" + iA2);
    }

    public static int o(nx5 nx5Var, kx kxVar, View view, View view2, cx5 cx5Var, boolean z) {
        if (cx5Var.v() == 0 || nx5Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(cx5.H(view) - cx5.H(view2)) + 1;
        }
        return Math.min(kxVar.r(), kxVar.h(view2) - kxVar.k(view));
    }

    public static int p(nx5 nx5Var, kx kxVar, View view, View view2, cx5 cx5Var, boolean z, boolean z2) {
        if (cx5Var.v() == 0 || nx5Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (nx5Var.b() - Math.max(cx5.H(view), cx5.H(view2))) - 1) : Math.max(0, Math.min(cx5.H(view), cx5.H(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(kxVar.h(view2) - kxVar.k(view)) / (Math.abs(cx5.H(view) - cx5.H(view2)) + 1))) + (kxVar.q() - kxVar.k(view)));
        }
        return iMax;
    }

    public static int q(nx5 nx5Var, kx kxVar, View view, View view2, cx5 cx5Var, boolean z) {
        if (cx5Var.v() == 0 || nx5Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return nx5Var.b();
        }
        return (int) (((kxVar.h(view2) - kxVar.k(view)) / (Math.abs(cx5.H(view) - cx5.H(view2)) + 1)) * nx5Var.b());
    }

    public static wk2 r(pk2 pk2Var, boolean z) {
        String lowerCase;
        pk2Var.getClass();
        List list = pk2Var.H;
        wk2 wk2Var = new wk2(pk2Var, null, 1, z);
        so3 so3VarN = pk2Var.N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ai7) obj).C() != fs7.A) {
                break;
            }
            arrayList.add(obj);
        }
        bl blVarG1 = gl0.g1(arrayList);
        ArrayList arrayList2 = new ArrayList(il0.j0(blVarG1, 10));
        Iterator it = blVarG1.iterator();
        while (true) {
            hn1 hn1Var = (hn1) it;
            if (!hn1Var.y.hasNext()) {
                bq6 bq6VarZ = ((ai7) gl0.J0(list)).Z();
                ze4 ze4Var = ze4.B;
                bf1 bf1Var = cf1.e;
                dr1 dr1Var = dr1.x;
                wk2Var.w1(null, so3VarN, dr1Var, dr1Var, arrayList2, bq6VarZ, ze4Var, bf1Var);
                wk2 wk2Var2 = wk2Var;
                ((vk2) wk2Var2).U = true;
                return wk2Var2;
            }
            o43 o43Var = (o43) hn1Var.next();
            int i2 = o43Var.a;
            ai7 ai7Var = (ai7) o43Var.b;
            String strB = ai7Var.getName().b();
            strB.getClass();
            if (strB.equals("T")) {
                lowerCase = "instance";
            } else if (strB.equals("E")) {
                lowerCase = NotificationsService.RECEIVER_KEY;
            } else {
                lowerCase = strB.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            wk2 wk2Var3 = wk2Var;
            bd bdVar = pr2.y;
            vi4 vi4VarE = vi4.e(lowerCase);
            bq6 bq6VarZ2 = ai7Var.Z();
            bq6VarZ2.getClass();
            arrayList2.add(new bs7(wk2Var3, null, i2, bdVar, vi4VarE, bq6VarZ2, false, false, false, null, dt6.l));
            wk2Var = wk2Var3;
        }
    }

    public static e06 s(a aVar, List list, AppGlideModule appGlideModule) {
        t36 e10Var;
        t36 f80Var;
        byte b2;
        Class cls;
        int i2;
        x10 x10Var = aVar.y;
        c71 c71Var = aVar.B;
        wn2 wn2Var = aVar.A;
        Context applicationContext = wn2Var.getApplicationContext();
        jm4 jm4Var = wn2Var.g;
        e06 e06Var = new e06();
        l91 l91Var = new l91();
        za zaVar = e06Var.g;
        synchronized (zaVar) {
            zaVar.x.add(l91Var);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 27) {
            zw1 zw1Var = new zw1();
            za zaVar2 = e06Var.g;
            synchronized (zaVar2) {
                zaVar2.x.add(zw1Var);
            }
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = e06Var.e();
        h80 h80Var = new h80(applicationContext, arrayListE, x10Var, c71Var);
        t36 st7Var = new st7(x10Var, new ta4(11));
        ml1 ml1Var = new ml1(e06Var.e(), resources.getDisplayMetrics(), x10Var, c71Var);
        if (i3 < 28 || !((Map) jm4Var.y).containsKey(ml6.class)) {
            t36 e80Var = new e80(ml1Var, 0);
            e10Var = new e10(ml1Var, 2, c71Var);
            f80Var = e80Var;
        } else {
            t36 f80Var2 = new f80(1);
            f80Var = new f80(0);
            e10Var = f80Var2;
        }
        if (i3 >= 28) {
            e06Var.d("Animation", InputStream.class, Drawable.class, new pb(new s58(arrayListE, 2, c71Var), 1));
            b2 = 0;
            e06Var.d("Animation", ByteBuffer.class, Drawable.class, new pb(new s58(arrayListE, 2, c71Var), 0));
        } else {
            b2 = 0;
        }
        t36 v36Var = new v36(applicationContext);
        x36 f10Var = new f10(c71Var);
        f46 swVar = new sw(1, b2);
        f46 lp1Var = new lp1(26);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        e06Var.a(ByteBuffer.class, new v60(16));
        e06Var.a(InputStream.class, new ax5(c71Var));
        t36 t36Var = f80Var;
        e06Var.d("Bitmap", ByteBuffer.class, Bitmap.class, t36Var);
        e06Var.d("Bitmap", InputStream.class, Bitmap.class, e10Var);
        String str = Build.FINGERPRINT;
        if ("robolectric".equals(str)) {
            cls = ParcelFileDescriptor.class;
        } else {
            t36 e80Var2 = new e80(ml1Var, 1);
            cls = ParcelFileDescriptor.class;
            e06Var.d("Bitmap", cls, Bitmap.class, e80Var2);
        }
        e06Var.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new st7(x10Var, new yk4(10)));
        e06Var.d("Bitmap", cls, Bitmap.class, st7Var);
        ef4 ef4Var = sl7.b;
        e06Var.c(Bitmap.class, Bitmap.class, ef4Var);
        e06Var.d("Bitmap", Bitmap.class, Bitmap.class, new d80(3));
        e06Var.b(Bitmap.class, f10Var);
        e06Var.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new e10(resources, t36Var));
        e06Var.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new e10(resources, e10Var));
        e06Var.d("BitmapDrawable", cls, BitmapDrawable.class, new e10(resources, st7Var));
        e06Var.b(BitmapDrawable.class, new d74(x10Var, f10Var, 6, false));
        e06Var.d("Animation", InputStream.class, bn2.class, new zu(arrayListE, h80Var, c71Var));
        e06Var.d("Animation", ByteBuffer.class, bn2.class, h80Var);
        e06Var.b(bn2.class, new pr2(26));
        e06Var.c(sy6.class, sy6.class, ef4Var);
        e06Var.d("Bitmap", sy6.class, Bitmap.class, new m10(2, x10Var));
        e06Var.d("legacy_append", Uri.class, Drawable.class, v36Var);
        e06Var.d("legacy_append", Uri.class, Bitmap.class, new e10(v36Var, 1, x10Var));
        e06Var.j(new i80(0));
        e06Var.c(File.class, ByteBuffer.class, new sl7(5));
        e06Var.c(File.class, InputStream.class, new l42(new v60(25)));
        e06Var.d("legacy_append", File.class, File.class, new d80(1));
        e06Var.c(File.class, cls, new l42(new s9(25)));
        e06Var.c(File.class, File.class, ef4Var);
        e06Var.j(new j53(c71Var));
        if ("robolectric".equals(str)) {
            i2 = 2;
        } else {
            i2 = 2;
            e06Var.j(new i80(2));
        }
        ef4 bi1Var = new bi1(applicationContext, i2);
        ef4 bi1Var2 = new bi1(applicationContext, 0);
        ef4 bi1Var3 = new bi1(applicationContext, 1);
        Class cls2 = Integer.TYPE;
        e06Var.c(cls2, InputStream.class, bi1Var);
        e06Var.c(Integer.class, InputStream.class, bi1Var);
        e06Var.c(cls2, AssetFileDescriptor.class, bi1Var2);
        e06Var.c(Integer.class, AssetFileDescriptor.class, bi1Var2);
        e06Var.c(cls2, Drawable.class, bi1Var3);
        e06Var.c(Integer.class, Drawable.class, bi1Var3);
        e06Var.c(Uri.class, InputStream.class, new bi1(applicationContext, 7));
        e06Var.c(Uri.class, AssetFileDescriptor.class, new bi1(applicationContext, 6));
        ef4 b46Var = new b46(resources, 2);
        ef4 b46Var2 = new b46(resources, 0);
        ef4 b46Var3 = new b46(resources, 1);
        e06Var.c(Integer.class, Uri.class, b46Var);
        e06Var.c(cls2, Uri.class, b46Var);
        e06Var.c(Integer.class, AssetFileDescriptor.class, b46Var2);
        e06Var.c(cls2, AssetFileDescriptor.class, b46Var2);
        e06Var.c(Integer.class, InputStream.class, b46Var3);
        e06Var.c(cls2, InputStream.class, b46Var3);
        e06Var.c(String.class, InputStream.class, new f41(0));
        e06Var.c(Uri.class, InputStream.class, new f41(0));
        e06Var.c(String.class, InputStream.class, new sl7(10));
        e06Var.c(String.class, cls, new sl7(9));
        e06Var.c(String.class, AssetFileDescriptor.class, new sl7(8));
        e06Var.c(Uri.class, InputStream.class, new am(applicationContext.getAssets(), 1));
        e06Var.c(Uri.class, AssetFileDescriptor.class, new am(applicationContext.getAssets(), 0));
        e06Var.c(Uri.class, InputStream.class, new bi1(applicationContext, 4));
        e06Var.c(Uri.class, InputStream.class, new bi1(applicationContext, 5));
        if (i3 >= 29) {
            e06Var.c(Uri.class, InputStream.class, new ih5(applicationContext, InputStream.class));
            e06Var.c(Uri.class, cls, new ih5(applicationContext, cls));
        }
        boolean zContainsKey = ((Map) jm4Var.y).containsKey(un2.class);
        e06Var.c(Uri.class, InputStream.class, new aq7(contentResolver, zContainsKey, 2));
        e06Var.c(Uri.class, cls, new aq7(contentResolver, zContainsKey, 1));
        e06Var.c(Uri.class, AssetFileDescriptor.class, new aq7(contentResolver, zContainsKey, 0));
        e06Var.c(Uri.class, InputStream.class, new sl7(13));
        e06Var.c(URL.class, InputStream.class, new sl7(12));
        e06Var.c(Uri.class, File.class, new bi1(applicationContext, 3));
        e06Var.c(go2.class, InputStream.class, new f41(1));
        e06Var.c(byte[].class, ByteBuffer.class, new sl7(3));
        e06Var.c(byte[].class, InputStream.class, new sl7(4));
        e06Var.c(Uri.class, Uri.class, ef4Var);
        e06Var.c(Drawable.class, Drawable.class, ef4Var);
        e06Var.d("legacy_append", Drawable.class, Drawable.class, new d80(4));
        e06Var.k(Bitmap.class, BitmapDrawable.class, new rr5(4, resources));
        e06Var.k(Bitmap.class, byte[].class, swVar);
        e06Var.k(Drawable.class, byte[].class, new n21(x10Var, swVar, lp1Var));
        e06Var.k(bn2.class, byte[].class, lp1Var);
        t36 st7Var2 = new st7(x10Var, new kl4(10));
        e06Var.d("legacy_append", ByteBuffer.class, Bitmap.class, st7Var2);
        e06Var.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new e10(resources, st7Var2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
            try {
                okHttpGlideModule.getClass();
                e06Var.l(new hw4());
            } catch (AbstractMethodError e2) {
                c82.m("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(okHttpGlideModule.getClass().getName()), e2);
                return null;
            }
        }
        if (appGlideModule != null) {
            appGlideModule.O(applicationContext, aVar, e06Var);
        }
        return e06Var;
    }

    public static so3 t(db0 db0Var, vn3 vn3Var, vi4 vi4Var, cd cdVar, int i2) {
        if (cdVar == null) {
            a(33);
            throw null;
        }
        if (vn3Var == null) {
            return null;
        }
        kt0 kt0Var = new kt0(db0Var, vn3Var, vi4Var);
        wz5 wz5Var = xi4.a;
        return new so3(db0Var, kt0Var, cdVar, vi4.e(xi4.b + '_' + i2));
    }

    public static ud5 u(rd5 rd5Var, cd cdVar) {
        return A(rd5Var, cdVar, true, rd5Var.e());
    }

    public static yd5 v(rd5 rd5Var, cd cdVar) {
        bd bdVar = pr2.y;
        dt6 dt6VarE = rd5Var.e();
        if (dt6VarE != null) {
            return C(rd5Var, cdVar, bdVar, true, rd5Var.getVisibility(), dt6VarE);
        }
        a(6);
        throw null;
    }

    public static td5 w(if4 if4Var) {
        if (if4Var == null) {
            a(26);
            throw null;
        }
        nf4 nf4VarD = ye1.d(if4Var);
        nf4VarD.getClass();
        if4 if4VarS = qx4.s(nf4VarD, ry6.A);
        if (if4VarS == null) {
            return null;
        }
        bd bdVar = pr2.y;
        bf1 bf1Var = cf1.e;
        vi4 vi4Var = vy6.b;
        dt6 dt6VarE = if4Var.e();
        ze4 ze4Var = ze4.y;
        td5 td5VarK1 = td5.k1(if4Var, ze4Var, bf1Var, false, vi4Var, 4, dt6VarE);
        ud5 ud5Var = new ud5(td5VarK1, bdVar, ze4Var, bf1Var, false, false, false, 4, null, if4Var.e());
        td5VarK1.n1(ud5Var, null, null, null);
        zg7.y.getClass();
        zg7 zg7Var = zg7.z;
        eh7 eh7VarO = if4VarS.o();
        List listSingletonList = Collections.singletonList(new xy6(if4Var.Z()));
        zg7Var.getClass();
        eh7VarO.getClass();
        listSingletonList.getClass();
        bq6 bq6VarG = l70.G(zg7Var, eh7VarO, listSingletonList, false);
        List list = Collections.EMPTY_LIST;
        td5VarK1.q1(bq6VarG, list, null, null, list);
        ud5Var.m1(td5VarK1.getReturnType());
        return td5VarK1;
    }

    public static wp6 x(if4 if4Var) {
        if (if4Var == null) {
            a(24);
            throw null;
        }
        bd bdVar = pr2.y;
        wp6 wp6VarU1 = wp6.u1(if4Var, vy6.c, 4, if4Var.e());
        bs7 bs7Var = new bs7(wp6VarU1, null, 0, bdVar, vi4.e("value"), af1.e(if4Var).v(), false, false, false, null, if4Var.e());
        List list = Collections.EMPTY_LIST;
        return wp6VarU1.w1(null, null, list, list, Collections.singletonList(bs7Var), if4Var.Z(), ze4.y, cf1.e);
    }

    public static wp6 y(if4 if4Var) {
        if (if4Var == null) {
            a(22);
            throw null;
        }
        wp6 wp6VarU1 = wp6.u1(if4Var, vy6.a, 4, if4Var.e());
        List list = Collections.EMPTY_LIST;
        return wp6VarU1.w1(null, null, list, list, list, af1.e(if4Var).h(if4Var.Z()), ze4.y, cf1.e);
    }

    public static so3 z(db0 db0Var, vn3 vn3Var, cd cdVar) {
        if (vn3Var == null) {
            return null;
        }
        return new so3(db0Var, new n02(db0Var, vn3Var), cdVar);
    }
}
