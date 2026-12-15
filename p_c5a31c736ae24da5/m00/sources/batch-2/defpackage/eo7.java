package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ImageView;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.razorpay.rn.RazorpayModuleImpl;
import com.testranker.android.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class eo7 {
    public static volatile fy2 b;
    public static final v60 c = new v60(24);
    public static final Object d = new Object();
    public final /* synthetic */ int a = 10;

    public static byte[] A(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static final String B(ReadableMap readableMap) {
        ReadableMap map;
        String string;
        if (!readableMap.hasKey("imageIconResource") || readableMap.getType("imageIconResource") != ReadableType.Map || (map = readableMap.getMap("imageIconResource")) == null || (string = map.getString("uri")) == null) {
            return null;
        }
        return string;
    }

    public static Boolean C(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return readableMap.isNull(str) ? Boolean.FALSE : Boolean.valueOf(readableMap.getBoolean(str));
        }
        return null;
    }

    public static ex6 D(ReadableMap readableMap, Context context, String str) {
        Integer numV;
        if (readableMap.hasKey(str)) {
            return (readableMap.isNull(str) || (numV = v(readableMap, context, str)) == null) ? cx6.a : new dx6(numV);
        }
        return null;
    }

    public static ex6 E(ReadableMap readableMap, String str) {
        String string;
        if (readableMap.hasKey(str)) {
            return (readableMap.isNull(str) || (string = readableMap.getString(str)) == null) ? cx6.a : new dx6(string);
        }
        return null;
    }

    public static final Boolean F(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.Boolean) {
            return Boolean.valueOf(readableMap.getBoolean(str));
        }
        return null;
    }

    public static final Integer G(ReadableMap readableMap, Context context, String str) {
        readableMap.getClass();
        context.getClass();
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return v(readableMap, context, str);
    }

    public static final Float H(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.Number) {
            return Float.valueOf((float) readableMap.getDouble(str));
        }
        return null;
    }

    public static final String I(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.String) {
            return readableMap.getString(str);
        }
        return null;
    }

    public static long J(InputStream inputStream, int i) throws IOException {
        byte[] bArrY = y(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrY[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static void K(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static String L(StringBuilder sb, int i, int i2) {
        int i3;
        int iLastIndexOf;
        if (i >= i2) {
            return sb.toString();
        }
        if (sb.charAt(i) == '/') {
            i++;
        }
        int i4 = i;
        int i5 = i4;
        while (i4 <= i2) {
            if (i4 == i2) {
                i3 = i4;
            } else if (sb.charAt(i4) == '/') {
                i3 = i4 + 1;
            } else {
                i4++;
            }
            int i6 = i5 + 1;
            if (i4 == i6 && sb.charAt(i5) == '.') {
                sb.delete(i5, i3);
                i2 -= i3 - i5;
            } else {
                if (i4 == i5 + 2 && sb.charAt(i5) == '.' && sb.charAt(i6) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i5 - 2) + 1;
                    int i7 = iLastIndexOf > i ? iLastIndexOf : i;
                    sb.delete(i7, i3);
                    i2 -= i3 - i7;
                } else {
                    iLastIndexOf = i4 + 1;
                }
                i5 = iLastIndexOf;
            }
            i4 = i5;
        }
        return sb.toString();
    }

    public static final String M(ReadableMap readableMap, String str) {
        String string = readableMap.getString(str);
        if (string != null) {
            return string;
        }
        p70.q(dr0.j("[RNScreens] ", str, " property must not be null."));
        return null;
    }

    public static String N(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrP = p(str2);
        if (iArrP[0] != -1) {
            sb.append(str2);
            L(sb, iArrP[1], iArrP[2]);
            return sb.toString();
        }
        int[] iArrP2 = p(str);
        if (iArrP[3] == 0) {
            sb.append((CharSequence) str, 0, iArrP2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrP[2] == 0) {
            sb.append((CharSequence) str, 0, iArrP2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i = iArrP[1];
        if (i != 0) {
            int i2 = iArrP2[0] + 1;
            sb.append((CharSequence) str, 0, i2);
            sb.append(str2);
            return L(sb, iArrP[1] + i2, i2 + iArrP[2]);
        }
        if (str2.charAt(i) == '/') {
            sb.append((CharSequence) str, 0, iArrP2[1]);
            sb.append(str2);
            int i3 = iArrP2[1];
            return L(sb, i3, iArrP[2] + i3);
        }
        int i4 = iArrP2[0] + 2;
        int i5 = iArrP2[1];
        if (i4 >= i5 || i5 != iArrP2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrP2[2] - 1);
            int i6 = iLastIndexOf == -1 ? iArrP2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i6);
            sb.append(str2);
            return L(sb, iArrP2[1], i6 + iArrP[2]);
        }
        sb.append((CharSequence) str, 0, i5);
        sb.append('/');
        sb.append(str2);
        int i7 = iArrP2[1];
        return L(sb, i7, iArrP[2] + i7 + 1);
    }

    public static Uri O(String str, String str2) {
        return Uri.parse(N(str, str2));
    }

    public static void P(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        if (Build.VERSION.SDK_INT >= 26 || !z2 || z) {
            checkableImageButton.setLongClickable(z);
        }
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static float Q(int i) {
        float f = i / 255.0f;
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean R(ki0 ki0Var, u56 u56Var, u56 u56Var2) {
        if (ki0Var.c(u56Var) == ki0Var.c(u56Var2) && ki0Var.s0(u56Var) == ki0Var.s0(u56Var2) && ki0Var.B(u56Var) == ki0Var.B(u56Var2) && ki0Var.Y(ki0Var.x(u56Var), ki0Var.x(u56Var2))) {
            if (ki0Var.W(u56Var, u56Var2)) {
                return true;
            }
            int iC = ki0Var.c(u56Var);
            for (int i = 0; i < iC; i++) {
                ei7 ei7VarQ0 = ki0Var.q0(u56Var, i);
                ei7 ei7VarQ1 = ki0Var.q0(u56Var2, i);
                if (ki0Var.c0(ei7VarQ0) == ki0Var.c0(ei7VarQ1)) {
                    if (!ki0Var.c0(ei7VarQ0)) {
                        if (ki0Var.C(ei7VarQ0) == ki0Var.C(ei7VarQ1)) {
                            ln7 ln7VarK = ki0Var.K(ei7VarQ0);
                            ln7VarK.getClass();
                            ln7 ln7VarK2 = ki0Var.K(ei7VarQ1);
                            ln7VarK2.getClass();
                            if (!S(ki0Var, ln7VarK, ln7VarK2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean S(ki0 ki0Var, zn3 zn3Var, zn3 zn3Var2) {
        if (zn3Var == zn3Var2) {
            return true;
        }
        bq6 bq6VarJ0 = ki0Var.j0(zn3Var);
        bq6 bq6VarJ1 = ki0Var.j0(zn3Var2);
        if (bq6VarJ0 != null && bq6VarJ1 != null) {
            return R(ki0Var, bq6VarJ0, bq6VarJ1);
        }
        ab2 ab2VarD0 = ki0Var.d0(zn3Var);
        ab2 ab2VarD1 = ki0Var.d0(zn3Var2);
        return ab2VarD0 != null && ab2VarD1 != null && R(ki0Var, ki0Var.q(ab2VarD0), ki0Var.q(ab2VarD1)) && R(ki0Var, ki0Var.V(ab2VarD0), ki0Var.V(ab2VarD1));
    }

    public static void T(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(pa3.i("Unable to instantiate GlideModule implementation for ", cls), reflectiveOperationException);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static qx6 U(String str) {
        switch (str.hashCode()) {
            case -1962930485:
                if (str.equals("ifRoomWithText")) {
                    return qx6.A;
                }
                break;
            case -1414557169:
                if (str.equals("always")) {
                    return qx6.x;
                }
                break;
            case -1192154216:
                if (str.equals("ifRoom")) {
                    return qx6.z;
                }
                break;
            case 104712844:
                if (str.equals("never")) {
                    return qx6.B;
                }
                break;
            case 264769090:
                if (str.equals("alwaysWithText")) {
                    return qx6.y;
                }
                break;
        }
        jf4.p(dr0.j("[RNScreens] Invalid value for StackHeaderToolbarMenuItemShowAsAction: ", str, "."));
        return null;
    }

    public static void V(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener, CharSequence charSequence) {
        if (!checkableImageButton.isFocusable()) {
            charSequence = null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            b02.y(checkableImageButton, charSequence);
        } else if (onLongClickListener == null) {
            yh7.I(checkableImageButton, charSequence);
        }
    }

    public static void W(ByteArrayOutputStream byteArrayOutputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void X(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        W(byteArrayOutputStream, i, 2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003e */
    /* JADX WARN: Code duplicated, block: B:30:0x0082 */
    /* JADX WARN: Code duplicated, block: B:32:0x008a */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:69:0x008d */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce */
    /* JADX WARN: Code duplicated, block: B:73:? */
    /* JADX WARN: Code duplicated, block: B:74:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static void Y(yg8 yg8Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        SQLiteException e;
        ?? r2;
        Throwable th;
        ?? r3;
        HashSet hashSet;
        Cursor cursorRawQuery;
        int i;
        int i2;
        ?? r4;
        if (yg8Var == null) {
            p70.s("Monitor must not be null");
            return;
        }
        ?? r1 = 0;
        try {
            try {
                try {
                    try {
                        try {
                            r2 = sQLiteDatabase;
                            try {
                                sQLiteDatabase = r2.query("SQLITE_MASTER", new String[]{RazorpayModuleImpl.MAP_KEY_WALLET_NAME}, "name=?", new String[]{str}, null, null, null);
                                try {
                                    boolean zMoveToFirst = sQLiteDatabase.moveToFirst();
                                    sQLiteDatabase.close();
                                    r4 = r2;
                                    r3 = r2;
                                    if (!zMoveToFirst) {
                                        r4.execSQL(str2);
                                        r3 = r4;
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    yg8Var.G.d(str, e, "Error querying for table");
                                    r4 = r2;
                                    if (sQLiteDatabase != 0) {
                                        sQLiteDatabase.close();
                                        r4 = r2;
                                    }
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                sQLiteDatabase = 0;
                                yg8Var.G.d(str, e, "Error querying for table");
                                r4 = r2;
                                if (sQLiteDatabase != 0) {
                                    sQLiteDatabase.close();
                                    r4 = r2;
                                }
                                r4.execSQL(str2);
                                r3 = r4;
                                try {
                                    hashSet = new HashSet();
                                    StringBuilder sb = new StringBuilder(str.length() + 22);
                                    sb.append("SELECT * FROM ");
                                    sb.append(str);
                                    sb.append(" LIMIT 0");
                                    cursorRawQuery = r3.rawQuery(sb.toString(), null);
                                    try {
                                        Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                                        cursorRawQuery.close();
                                        for (String str4 : str3.split(",")) {
                                            if (hashSet.remove(str4)) {
                                                StringBuilder sb2 = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                                                sb2.append("Table ");
                                                sb2.append(str);
                                                sb2.append(" is missing required column: ");
                                                sb2.append(str4);
                                                throw new SQLiteException(sb2.toString());
                                            }
                                        }
                                        if (strArr != null) {
                                            for (i = 0; i < strArr.length; i += 2) {
                                                if (!hashSet.remove(strArr[i])) {
                                                    r3.execSQL(strArr[i + 1]);
                                                }
                                            }
                                        }
                                        if (hashSet.isEmpty()) {
                                            return;
                                        }
                                        yg8Var.G.d(str, TextUtils.join(", ", hashSet), "Table has extra columns. table, columns");
                                        return;
                                    } catch (Throwable th2) {
                                        cursorRawQuery.close();
                                        throw th2;
                                    }
                                } catch (SQLiteException e4) {
                                    yg8Var.D.c(str, "Failed to verify columns on table that was just created");
                                    throw e4;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = sQLiteDatabase;
                            if (r1 != 0) {
                                throw th;
                            }
                            r1.close();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (r1 != 0) {
                            throw th;
                        }
                        r1.close();
                        throw th;
                    }
                } catch (SQLiteException e5) {
                    e = e5;
                    r2 = sQLiteDatabase;
                }
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                while (i2 < r0) {
                    if (hashSet.remove(str4)) {
                        StringBuilder sb3 = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                        sb3.append("Table ");
                        sb3.append(str);
                        sb3.append(" is missing required column: ");
                        sb3.append(str4);
                        throw new SQLiteException(sb3.toString());
                    }
                }
                if (strArr != null) {
                    while (i < strArr.length) {
                        if (!hashSet.remove(strArr[i])) {
                            r3.execSQL(strArr[i + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    yg8Var.G.d(str, TextUtils.join(", ", hashSet), "Table has extra columns. table, columns");
                    return;
                }
                return;
            } catch (Throwable th5) {
                cursorRawQuery.close();
                throw th5;
            }
            hashSet = new HashSet();
            StringBuilder sb4 = new StringBuilder(str.length() + 22);
            sb4.append("SELECT * FROM ");
            sb4.append(str);
            sb4.append(" LIMIT 0");
            cursorRawQuery = r3.rawQuery(sb4.toString(), null);
        } catch (SQLiteException e6) {
            yg8Var.D.c(str, "Failed to verify columns on table that was just created");
            throw e6;
        }
    }

    public static void Z(yg8 yg8Var, SQLiteDatabase sQLiteDatabase) {
        if (yg8Var == null) {
            p70.s("Monitor must not be null");
            return;
        }
        a20 a20Var = yg8Var.G;
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            a20Var.b("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            a20Var.b("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            a20Var.b("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        a20Var.b("Failed to turn on database write permission for owner");
    }

    public static final void a(rt6 rt6Var) {
        int i = rt6Var.A;
        int[] iArr = rt6Var.y;
        Object[] objArr = rt6Var.z;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != d) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        rt6Var.x = false;
        rt6Var.A = i2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object b(ma7 ma7Var, n31 n31Var, Throwable th, tt0 tt0Var) {
        xb2 xb2Var;
        if (tt0Var instanceof xb2) {
            xb2Var = (xb2) tt0Var;
            int i = xb2Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                xb2Var.z = i - Integer.MIN_VALUE;
            } else {
                xb2Var = new xb2(tt0Var);
            }
        } else {
            xb2Var = new xb2(tt0Var);
        }
        Object obj = xb2Var.y;
        int i2 = xb2Var.z;
        try {
            if (i2 == 0) {
                tn2.C(obj);
                xb2Var.x = th;
                xb2Var.z = 1;
                Object objG = n31Var.g(ma7Var, th, xb2Var);
                Object obj2 = ov0.x;
                if (objG == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = xb2Var.x;
                tn2.C(obj);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                hl0.d(th2, th);
            }
            throw th2;
        }
    }

    public static void c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static f31 e(g26 g26Var, String str, rl5 rl5Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri uriO = O(str, rl5Var.c);
        long j = rl5Var.a;
        long j2 = rl5Var.b;
        String strA = g26Var.a();
        if (strA == null) {
            strA = O(((bz) g26Var.y.get(0)).a, rl5Var.c).toString();
        }
        String str2 = strA;
        t78.o(uriO, "The uri must be set.");
        return new f31(uriO, 0L, 1, null, l06.D, j, j2, str2, i);
    }

    public static final void f(View view) {
        view.getClass();
        ej6 ej6VarW = q40.w(new zo(1, null, view));
        while (ej6VarW.hasNext()) {
            View view2 = (View) ej6VarW.next();
            b95 b95Var = (b95) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (b95Var == null) {
                b95Var = new b95();
                view2.setTag(R.id.pooling_container_listener_holder_tag, b95Var);
            }
            ArrayList arrayList = b95Var.a;
            int iK = hl0.K(arrayList);
            if (-1 < iK) {
                throw d37.h(iK, arrayList);
            }
        }
    }

    public static byte[] g(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static ImageView.ScaleType h(int i) {
        if (i == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i != 5) {
            return i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static WritableMap[] i(wc7 wc7Var) {
        MotionEvent motionEvent = wc7Var.a;
        sn2.c(motionEvent);
        WritableMap[] writableMapArr = new WritableMap[motionEvent.getPointerCount()];
        float x = motionEvent.getX() - wc7Var.d;
        float y = motionEvent.getY() - wc7Var.e;
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("pageX", ak4.A(motionEvent.getX(i)));
            writableMapCreateMap.putDouble("pageY", ak4.A(motionEvent.getY(i)));
            float x2 = motionEvent.getX(i) - x;
            float y2 = motionEvent.getY(i) - y;
            writableMapCreateMap.putDouble("locationX", ak4.A(x2));
            writableMapCreateMap.putDouble("locationY", ak4.A(y2));
            writableMapCreateMap.putInt("targetSurface", wc7Var.getSurfaceId());
            writableMapCreateMap.putInt("target", wc7Var.getViewTag());
            writableMapCreateMap.putDouble("timestamp", wc7Var.getTimestampMs());
            writableMapCreateMap.putDouble("identifier", motionEvent.getPointerId(i));
            writableMapArr[i] = writableMapCreateMap;
        }
        return writableMapArr;
    }

    public static final mw5 j(ViewGroup viewGroup, View view) {
        if (view.getParent() == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        try {
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            return new mw5(rect.left, rect.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final fy2 k() {
        fy2 fy2Var = b;
        if (fy2Var != null) {
            return fy2Var;
        }
        a66.m("UpdatesController.instance was called before the module was initialized");
        return null;
    }

    public static Intent l(re reVar) {
        Intent parentActivityIntent = reVar.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strN = n(reVar, reVar.getComponentName());
            if (strN == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(reVar, strN);
            try {
                return n(reVar, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strN + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Intent m(re reVar, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strN = n(reVar, componentName);
        if (strN == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strN);
        return n(reVar, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String n(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053 */
    public static final dp1 o(View view) {
        dp1 dp1Var;
        Insets insetsE;
        view.getClass();
        if (view.getHeight() != 0) {
            View rootView = view.getRootView();
            rootView.getClass();
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsets rootWindowInsets = rootView.getRootWindowInsets();
                if (rootWindowInsets == null || (insetsE = ar5.e(rootWindowInsets, p38.a() | p38.B() | p38.m() | p38.s())) == null) {
                    dp1Var = null;
                } else {
                    dp1Var = new dp1(insetsE.top, insetsE.right, insetsE.bottom, l16.c(insetsE));
                }
            } else {
                WindowInsets rootWindowInsets2 = rootView.getRootWindowInsets();
                if (rootWindowInsets2 == null) {
                    dp1Var = null;
                } else {
                    dp1Var = new dp1(rootWindowInsets2.getSystemWindowInsetTop(), rootWindowInsets2.getSystemWindowInsetRight(), Math.min(rootWindowInsets2.getSystemWindowInsetBottom(), rootWindowInsets2.getStableInsetBottom()), rootWindowInsets2.getSystemWindowInsetLeft());
                }
            }
            if (dp1Var != null) {
                float width = rootView.getWidth();
                float height = rootView.getHeight();
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                return new dp1(Math.max(dp1Var.a - rect.top, 0.0f), Math.max(Math.min((view.getWidth() + rect.left) - width, 0.0f) + dp1Var.b, 0.0f), Math.max(Math.min((view.getHeight() + rect.top) - height, 0.0f) + dp1Var.c, 0.0f), Math.max(dp1Var.d - rect.left, 0.0f));
            }
        }
        return null;
    }

    public static int[] p(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i = iIndexOf5 + 2;
        if (i < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static boolean q(fb0 fb0Var) {
        fb0Var.getClass();
        if (!k70.d.contains(fb0Var.getName())) {
            return false;
        }
        if (gl0.w0(k70.c, af1.c(fb0Var)) && fb0Var.K().isEmpty()) {
            return true;
        }
        if (!gn3.A(fb0Var)) {
            return false;
        }
        Collection<fb0> collectionI = fb0Var.i();
        collectionI.getClass();
        if (collectionI.isEmpty()) {
            return false;
        }
        for (fb0 fb0Var2 : collectionI) {
            fb0Var2.getClass();
            if (q(fb0Var2)) {
                return true;
            }
        }
        return false;
    }

    public static final synchronized void r(Context context, boolean z) {
        context.getClass();
        if (b == null) {
            s(context, z);
            fy2 fy2Var = b;
            if (fy2Var != null) {
                fy2Var.start();
            }
        }
    }

    public static final void s(Context context, boolean z) {
        Boolean boolValueOf;
        do7 do7Var;
        bo7 bo7Var;
        fy2 hi1Var;
        ho7 ho7Var = ho7.E;
        context.getClass();
        if (b != null) {
            return;
        }
        if (z) {
            b = new hi1(context, null);
            return;
        }
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        ax5 ax5Var = new ax5(filesDir);
        try {
            File fileC = tp7.c(context);
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.ENABLED")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(Boolean.class);
                if (nh3VarB.equals(jz5Var.b(String.class))) {
                    boolValueOf = (Boolean) bundle.getString("expo.modules.updates.ENABLED");
                } else if (nh3VarB.equals(jz5Var.b(Boolean.TYPE))) {
                    boolValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.ENABLED"));
                } else {
                    boolValueOf = nh3VarB.equals(jz5Var.b(Integer.TYPE)) ? (Boolean) Integer.valueOf(bundle.getInt("expo.modules.updates.ENABLED")) : (Boolean) bundle.get("expo.modules.updates.ENABLED");
                }
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null ? boolValueOf.booleanValue() : true) {
                boolean zS = pb6.s(context);
                co7 co7VarS = g07.s(context);
                if (((!zS || co7VarS == null) ? pb6.y(context) : co7VarS.a) == null) {
                    do7Var = do7.z;
                } else {
                    String strA = pb6.A(context);
                    do7Var = (strA == null || strA.length() == 0) ? do7.A : do7.x;
                }
            } else {
                do7Var = do7.y;
            }
            int iOrdinal = do7Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    ax5Var.u("The expo-updates system is explicitly disabled. To enable it, set the enabled setting to true.", ho7Var, null, null);
                } else if (iOrdinal == 2) {
                    ax5Var.u("The expo-updates system is disabled due to an invalid configuration. Ensure a valid URL is supplied.", ho7Var, null, null);
                } else {
                    if (iOrdinal != 3) {
                        c82.b();
                        return;
                    }
                    ax5Var.u("The expo-updates system is disabled due to an invalid configuration. Ensure a runtime version is supplied.", ho7Var, null, null);
                }
                bo7Var = null;
            } else {
                bo7Var = new bo7(context, pb6.s(context), g07.s(context));
            }
            if (bo7Var != null) {
                hi1Var = new nr1(context, bo7Var, fileC);
                yh7.d = new WeakReference(hi1Var);
            } else {
                hi1Var = new hi1(context, null);
                yh7.d = new WeakReference(hi1Var);
            }
            b = hi1Var;
        } catch (Exception e) {
            ax5Var.b("The expo-updates system is disabled due to a storage access error", e, ho7Var, null);
            b = new hi1(context, e);
        }
    }

    public static int t(float f) {
        double d2;
        double dMax = Math.max(0.0f, Math.min(1.0f, f));
        if (dMax <= 0.0031308d) {
            d2 = 12.92d;
        } else {
            dMax = ((double) ((float) Math.pow(dMax, 0.4166666567325592d))) - 0.055d;
            d2 = 1.055d;
        }
        return (int) ((dMax * d2 * 255.0d) + 0.5d);
    }

    public static List u(Context context, ReadableMap readableMap, LinkedHashMap linkedHashMap) {
        Iterator it;
        ix6 hx6Var;
        ReadableArray array = readableMap.getArray("children");
        if (array == null) {
            return dr1.x;
        }
        boolean z = false;
        l63 l63VarY = j93.Y(0, array.size());
        ArrayList arrayList = new ArrayList(il0.j0(l63VarY, 10));
        Iterator it2 = l63VarY.iterator();
        while (true) {
            k63 k63Var = (k63) it2;
            if (!k63Var.z) {
                return arrayList;
            }
            ReadableMap map = array.getMap(k63Var.nextInt());
            if (map == null) {
                p70.s("[RNScreens] Menu children array must contain valid menu element specification objects.");
                return null;
            }
            String strM = M(map, "id");
            String strI = I(map, "title");
            if (strI == null) {
                strI = null;
            }
            String strI2 = I(map, "titleCondensed");
            if (strI2 == null) {
                strI2 = null;
            }
            String strI3 = I(map, "tooltipText");
            if (strI3 == null) {
                strI3 = null;
            }
            String strI4 = I(map, "accessibilityLabel");
            if (strI4 == null) {
                strI4 = null;
            }
            Boolean boolF = F(map, "hidden");
            boolean zBooleanValue = boolF != null ? boolF.booleanValue() : z;
            Boolean boolF2 = F(map, "disabled");
            boolean zBooleanValue2 = boolF2 != null ? boolF2.booleanValue() : z;
            qx6 qx6VarU = xq7.c;
            String strI5 = I(map, "showAsAction");
            if (strI5 != null) {
                qx6VarU = U(strI5);
            }
            Integer numZ = z(map, context, "iconTintColorNormal");
            Integer numZ2 = z(map, context, "iconTintColorPressed");
            Integer numZ3 = z(map, context, "iconTintColorFocused");
            Integer numZ4 = z(map, context, "iconTintColorDisabled");
            String strI6 = I(map, "groupId");
            rx6 rx6Var = xq7.d;
            String strI7 = I(map, "itemType");
            ReadableArray readableArray = array;
            if (strI7 == null) {
                it = it2;
            } else {
                int iHashCode = strI7.hashCode();
                it = it2;
                if (iHashCode != -1422950858) {
                    if (iHashCode != -868304044) {
                        if (iHashCode != 1673671211 || !strI7.equals("automatic")) {
                            jf4.p(dr0.j("[RNScreens] Invalid value for StackHeaderToolbarMenuItemType: ", strI7, "."));
                            return null;
                        }
                        rx6Var = rx6.z;
                    } else {
                        if (!strI7.equals("toggle")) {
                            jf4.p(dr0.j("[RNScreens] Invalid value for StackHeaderToolbarMenuItemType: ", strI7, "."));
                            return null;
                        }
                        rx6Var = rx6.y;
                    }
                } else {
                    if (!strI7.equals("action")) {
                        jf4.p(dr0.j("[RNScreens] Invalid value for StackHeaderToolbarMenuItemType: ", strI7, "."));
                        return null;
                    }
                    rx6Var = rx6.x;
                }
            }
            rx6 rx6Var2 = rx6Var;
            Boolean boolF3 = F(map, "initialToggleState");
            ox6 ox6Var = new ox6(strM, strI, strI2, strI3, strI4, zBooleanValue, zBooleanValue2, qx6VarU, null, numZ, numZ2, numZ3, numZ4, strI6, rx6Var2, boolF3 != null ? boolF3.booleanValue() : false);
            String string = map.getString("drawableIconResourceName");
            if (string == null) {
                string = null;
            }
            linkedHashMap.put(strM, new px6(string, B(map)));
            String strI8 = I(map, "type");
            if (t73.d(strI8, "menuItem")) {
                hx6Var = new gx6(ox6Var);
            } else {
                if (!t73.d(strI8, "menu")) {
                    jf4.p(dr0.j("[RNScreens] Unknown toolbar menu element type: ", strI8, "."));
                    return null;
                }
                hx6Var = new hx6(ox6Var, new fx6(w(map), u(context, map, linkedHashMap)), I(map, "menuTitle"));
            }
            arrayList.add(hx6Var);
            array = readableArray;
            it2 = it;
            z = false;
        }
    }

    public static final Integer v(ReadableMap readableMap, Context context, String str) {
        readableMap.getClass();
        context.getClass();
        try {
            int i = gv5.a[readableMap.getType(str).ordinal()];
            if (i == 1) {
                return ColorPropConverter.getColor(readableMap.getMap(str), context);
            }
            if (i != 2) {
                return null;
            }
            return Integer.valueOf(readableMap.getInt(str));
        } catch (Exception e) {
            Log.w("ReadableMapExt", "[RNScreens] Could not parse color for key '" + str + "': " + e.getMessage());
            return null;
        }
    }

    public static List w(ReadableMap readableMap) {
        ReadableArray array = readableMap.getArray("groups");
        if (array == null) {
            return dr1.x;
        }
        l63 l63VarY = j93.Y(0, array.size());
        ArrayList arrayList = new ArrayList(il0.j0(l63VarY, 10));
        Iterator it = l63VarY.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                return arrayList;
            }
            ReadableMap map = array.getMap(k63Var.nextInt());
            if (map == null) {
                p70.s("[RNScreens] Menu groups array must contain valid group specification objects.");
                return null;
            }
            String strM = M(map, "groupId");
            Boolean boolF = F(map, "singleSelection");
            arrayList.add(new mx6(strM, boolF != null ? boolF.booleanValue() : false));
        }
    }

    public static OkHttpGlideModule x(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                if (objNewInstance instanceof OkHttpGlideModule) {
                    return (OkHttpGlideModule) objNewInstance;
                }
                of7.n(pa3.h(objNewInstance, "Expected instanceof GlideModule, but found: "));
                return null;
            } catch (IllegalAccessException e) {
                T(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                T(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                T(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                T(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    public static byte[] y(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                a66.m(pa3.g(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public static final Integer z(ReadableMap readableMap, Context context, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return v(readableMap, context, str);
    }

    public abstract String d();

    public String toString() {
        switch (this.a) {
            case 10:
                return d();
            default:
                return super.toString();
        }
    }
}
