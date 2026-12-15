package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.webkit.WebView;
import android.widget.EditText;
import com.facebook.react.views.view.WindowUtilKt;
import com.testranker.android.R;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e74 implements jr6 {
    public static final ov0 a = ov0.x;
    public static final byte[] b = {48, 49, 53, 0};
    public static final byte[] c = {48, 49, 48, 0};
    public static final byte[] d = {48, 48, 57, 0};
    public static final byte[] e = {48, 48, 53, 0};
    public static final byte[] f = {48, 48, 49, 0};
    public static final byte[] g = {48, 48, 49, 0};
    public static final byte[] h = {48, 48, 50, 0};

    public static void A(v5 v5Var, lm5 lm5Var, Context context) {
        lm5.x.getClass();
        v5Var.j(de4.q(lm5Var));
        int iOrdinal = lm5Var.ordinal();
        if (iOrdinal == 1) {
            v5Var.k(true);
            return;
        }
        if (iOrdinal == 25) {
            v5Var.o(context.getString(R.string.rn_tab_description));
            return;
        }
        if (iOrdinal == 39) {
            v5Var.o(context.getString(R.string.toolbar_description));
            return;
        }
        if (iOrdinal == 3) {
            v5Var.k(true);
            v5Var.a.setCheckable(true);
            return;
        }
        if (iOrdinal == 4) {
            v5Var.o(context.getString(R.string.link_description));
            return;
        }
        if (iOrdinal == 6) {
            v5Var.o(context.getString(R.string.image_description));
            return;
        }
        if (iOrdinal == 7) {
            v5Var.o(context.getString(R.string.imagebutton_description));
            v5Var.k(true);
            return;
        }
        if (iOrdinal == 27) {
            v5Var.o(context.getString(R.string.tablist_description));
            return;
        }
        if (iOrdinal == 28) {
            v5Var.o(context.getString(R.string.timer_description));
            return;
        }
        switch (iOrdinal) {
            case 11:
                v5Var.o(context.getString(R.string.summary_description));
                break;
            case 12:
                v5Var.m(true);
                break;
            case 13:
                v5Var.o(context.getString(R.string.alert_description));
                break;
            default:
                switch (iOrdinal) {
                    case 15:
                        v5Var.o(context.getString(R.string.combobox_description));
                        break;
                    case 16:
                        v5Var.o(context.getString(R.string.menu_description));
                        break;
                    case 17:
                        v5Var.o(context.getString(R.string.menubar_description));
                        break;
                    case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                        v5Var.o(context.getString(R.string.menuitem_description));
                        break;
                    case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                        v5Var.o(context.getString(R.string.progressbar_description));
                        break;
                    default:
                        switch (iOrdinal) {
                            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                                v5Var.o(context.getString(R.string.radiogroup_description));
                                break;
                            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                                v5Var.o(context.getString(R.string.scrollbar_description));
                                break;
                            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                                v5Var.o(context.getString(R.string.spinbutton_description));
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public static final uh0 B(String str) {
        boolean zH0 = u17.h0(str, ".", false);
        if (zH0) {
            str = str.substring(1);
        }
        String strReplace = m17.L0('/', str, "").replace('/', '.');
        strReplace.getClass();
        return new uh0(new nf2(strReplace), new nf2(m17.H0(str, '/')), zH0);
    }

    public static final vj7 C(String str) {
        int i;
        f66.i(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (t73.g(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i3 = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            int i4 = i2 ^ Integer.MIN_VALUE;
            if (Integer.compare(i4, i3 ^ Integer.MIN_VALUE) > 0) {
                if (i3 != 119304647 || Integer.compare(i4, -1717986919) > 0) {
                    return null;
                }
                i3 = 429496729;
            }
            int i5 = i2 * 10;
            int i6 = iDigit + i5;
            if (Integer.compare(i6 ^ Integer.MIN_VALUE, i5 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i++;
            i2 = i6;
        }
        return new vj7(i2);
    }

    public static final ak7 D(String str) {
        str.getClass();
        int i = 10;
        f66.i(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (t73.g(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long j2 = 512409557603043100L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            long j3 = j ^ Long.MIN_VALUE;
            int i3 = length;
            if (Long.compare(j3, j2 ^ Long.MIN_VALUE) > 0) {
                if (j2 != 512409557603043100L || Long.compare(j3, -7378697629483820647L) > 0) {
                    return null;
                }
                j2 = 1844674407370955161L;
            }
            long j4 = j * 10;
            long j5 = (((long) iDigit) & 4294967295L) + j4;
            if (Long.compare(j5 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = j5;
            length = i3;
            i = 10;
        }
        return new ak7(j);
    }

    public static AbstractList E(List list, kk2 kk2Var) {
        return list instanceof RandomAccess ? new rt3(list, kk2Var) : new st3(list, kk2Var);
    }

    public static Bundle F(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(e74.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void c(lv lvVar) {
        String str;
        int i = lvVar.y;
        if (i == 128) {
            return;
        }
        if (i == 64) {
            str = "APPLICATION";
        } else if (i != 128) {
            str = i != 192 ? "UNIVERSAL" : "PRIVATE";
        } else {
            str = "CONTEXT";
        }
        a66.m(pa3.l("Expected ", "CONTEXT", " tag but found ", str));
    }

    public static int d(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, yi.h(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static void e(long j, y05 y05Var, pd7[] pd7VarArr) {
        int i;
        int iA;
        while (true) {
            if (y05Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (y05Var.a() == 0) {
                    i = -1;
                    break;
                }
                int iA2 = y05Var.A();
                i2 += iA2;
                if (iA2 != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            do {
                if (y05Var.a() == 0) {
                    i3 = -1;
                    break;
                } else {
                    iA = y05Var.A();
                    i3 += iA;
                }
            } while (iA == 255);
            int i4 = y05Var.b + i3;
            if (i3 == -1 || i3 > y05Var.a()) {
                q40.I("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = y05Var.c;
            } else if (i == 4 && i3 >= 8) {
                int iA3 = y05Var.A();
                int iH = y05Var.H();
                int iM = iH == 49 ? y05Var.m() : 0;
                int iA4 = y05Var.A();
                if (iH == 47) {
                    y05Var.O(1);
                }
                boolean z = iA3 == 181 && (iH == 49 || iH == 47) && iA4 == 3;
                if (iH == 49) {
                    z &= iM == 1195456820;
                }
                if (z) {
                    f(j, y05Var, pd7VarArr);
                }
            }
            y05Var.N(i4);
        }
    }

    public static void f(long j, y05 y05Var, pd7[] pd7VarArr) {
        int iA = y05Var.A();
        if ((iA & 64) != 0) {
            y05Var.O(1);
            int i = (iA & 31) * 3;
            int i2 = y05Var.b;
            for (pd7 pd7Var : pd7VarArr) {
                y05Var.N(i2);
                pd7Var.e(i, y05Var);
                t78.s(j != -9223372036854775807L);
                pd7Var.a(j, 1, i, 0, null);
            }
        }
    }

    public static void g(File file, File file2) throws FileNotFoundException {
        ArrayList arrayList;
        File[] fileArrListFiles;
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer("Source '");
            stringBuffer.append(file);
            stringBuffer.append("' does not exist");
            throw new FileNotFoundException(stringBuffer.toString());
        }
        if (!file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer("Source '");
            stringBuffer2.append(file);
            stringBuffer2.append("' exists but is not a directory");
            c82.n(stringBuffer2);
            return;
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuffer stringBuffer3 = new StringBuffer("Source '");
            stringBuffer3.append(file);
            stringBuffer3.append("' and destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' are the same");
            c82.n(stringBuffer3);
            return;
        }
        if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath()) || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(fileArrListFiles.length);
            for (File file3 : fileArrListFiles) {
                arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
            }
        }
        i(file, file2, arrayList);
    }

    public static void h(File file, File file2) throws FileNotFoundException {
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer("Source '");
            stringBuffer.append(file);
            stringBuffer.append("' does not exist");
            throw new FileNotFoundException(stringBuffer.toString());
        }
        if (file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer("Source '");
            stringBuffer2.append(file);
            stringBuffer2.append("' exists but is a directory");
            c82.n(stringBuffer2);
            return;
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuffer stringBuffer3 = new StringBuffer("Source '");
            stringBuffer3.append(file);
            stringBuffer3.append("' and destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' are the same");
            c82.n(stringBuffer3);
            return;
        }
        if (file2.getParentFile() != null && !file2.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
            StringBuffer stringBuffer4 = new StringBuffer("Destination '");
            stringBuffer4.append(file2);
            stringBuffer4.append("' directory cannot be created");
            c82.n(stringBuffer4);
            return;
        }
        if (!file2.exists() || file2.canWrite()) {
            j(file, file2);
            return;
        }
        StringBuffer stringBuffer5 = new StringBuffer("Destination '");
        stringBuffer5.append(file2);
        stringBuffer5.append("' exists but is read-only");
        c82.n(stringBuffer5);
    }

    public static void i(File file, File file2, List list) {
        if (!file2.exists()) {
            if (!file2.mkdirs()) {
                StringBuffer stringBuffer = new StringBuffer("Destination '");
                stringBuffer.append(file2);
                stringBuffer.append("' directory cannot be created");
                c82.n(stringBuffer);
                return;
            }
            file2.setLastModified(file.lastModified());
        } else if (!file2.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer("Destination '");
            stringBuffer2.append(file2);
            stringBuffer2.append("' exists but is not a directory");
            c82.n(stringBuffer2);
            return;
        }
        if (!file2.canWrite()) {
            StringBuffer stringBuffer3 = new StringBuffer("Destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' cannot be written to");
            c82.n(stringBuffer3);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            StringBuffer stringBuffer4 = new StringBuffer("Failed to list contents of ");
            stringBuffer4.append(file);
            c82.n(stringBuffer4);
            return;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            File file3 = new File(file2, fileArrListFiles[i].getName());
            if (list == null || !list.contains(fileArrListFiles[i].getCanonicalPath())) {
                if (fileArrListFiles[i].isDirectory()) {
                    i(fileArrListFiles[i], file3, list);
                } else {
                    j(fileArrListFiles[i], file3);
                }
            }
        }
    }

    public static void j(File file, File file2) {
        if (file2.exists() && file2.isDirectory()) {
            StringBuffer stringBuffer = new StringBuffer("Destination '");
            stringBuffer.append(file2);
            stringBuffer.append("' exists but is a directory");
            c82.n(stringBuffer);
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                rw2.a(fileInputStream, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
                if (file.length() == file2.length()) {
                    file2.setLastModified(file.lastModified());
                    return;
                }
                StringBuffer stringBuffer2 = new StringBuffer("Failed to copy full contents from '");
                stringBuffer2.append(file);
                stringBuffer2.append("' to '");
                stringBuffer2.append(file2);
                stringBuffer2.append("'");
                c82.n(stringBuffer2);
            } catch (Throwable th) {
                int i = rw2.a;
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            int i2 = rw2.a;
            try {
                fileInputStream.close();
            } catch (IOException unused4) {
            }
            throw th2;
        }
    }

    public static boolean k(db0 db0Var, db0 db0Var2) {
        db0Var.getClass();
        db0Var2.getClass();
        if (!(db0Var2 instanceof qa3) || !(db0Var instanceof tk2)) {
            return false;
        }
        qa3 qa3Var = (qa3) db0Var2;
        qa3Var.K().size();
        tk2 tk2Var = (tk2) db0Var;
        tk2Var.K().size();
        List listK = qa3Var.v1().K();
        listK.getClass();
        List listK2 = tk2Var.a().K();
        listK2.getClass();
        for (Pair pair : gl0.h1(listK, listK2)) {
            bs7 bs7Var = (bs7) pair.x;
            bs7 bs7Var2 = (bs7) pair.y;
            bs7Var.getClass();
            boolean z = x((tk2) db0Var2, bs7Var) instanceof eh3;
            bs7Var2.getClass();
            if (z != (x(tk2Var, bs7Var2) instanceof eh3)) {
                return true;
            }
        }
        return false;
    }

    public static InvocationHandler l() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = l5.i();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                c82.o(e2);
                return null;
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static void m(File file) throws IOException {
        if (!file.isDirectory()) {
            boolean zExists = file.exists();
            if (file.delete()) {
                return;
            }
            if (!zExists) {
                StringBuffer stringBuffer = new StringBuffer("File does not exist: ");
                stringBuffer.append(file);
                throw new FileNotFoundException(stringBuffer.toString());
            }
            StringBuffer stringBuffer2 = new StringBuffer("Unable to delete file: ");
            stringBuffer2.append(file);
            c82.n(stringBuffer2);
            return;
        }
        if (file.exists()) {
            if (!file.exists()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(file);
                stringBuffer3.append(" does not exist");
                throw new IllegalArgumentException(stringBuffer3.toString());
            }
            if (!file.isDirectory()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(file);
                stringBuffer4.append(" is not a directory");
                throw new IllegalArgumentException(stringBuffer4.toString());
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                StringBuffer stringBuffer5 = new StringBuffer("Failed to list contents of ");
                stringBuffer5.append(file);
                c82.n(stringBuffer5);
                return;
            }
            IOException e2 = null;
            for (File file2 : fileArrListFiles) {
                try {
                    m(file2);
                } catch (IOException e3) {
                    e2 = e3;
                }
            }
            if (e2 != null) {
                throw e2;
            }
            if (file.delete()) {
                return;
            }
            StringBuffer stringBuffer6 = new StringBuffer("Unable to delete directory ");
            stringBuffer6.append(file);
            stringBuffer6.append(".");
            c82.n(stringBuffer6);
        }
    }

    public static ColorStateList n(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !e20.p(drawable)) {
            return null;
        }
        return e20.i(drawable).getColorStateList();
    }

    public static String p(int i, int i2) {
        String str;
        if (i == 64) {
            str = "[APPLICATION ";
        } else if (i != 128) {
            str = i != 192 ? "[UNIVERSAL " : "[PRIVATE ";
        } else {
            str = "[CONTEXT ";
        }
        return bv0.g(str, i2, "]");
    }

    public static CharSequence q(v5 v5Var, View view) {
        v5 v5Var2;
        CharSequence charSequenceQ;
        view.getClass();
        if (v5Var == null) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            v5Var2 = new v5(accessibilityNodeInfoObtain);
            try {
                WeakHashMap weakHashMap = nw7.a;
                view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            } catch (NullPointerException unused) {
                v5Var2 = null;
            }
        } else {
            v5Var2 = new v5(AccessibilityNodeInfo.obtain(v5Var.a));
        }
        if (v5Var2 != null) {
            CharSequence contentDescription = v5Var2.a.getContentDescription();
            CharSequence charSequenceG = v5Var2.g();
            boolean z = charSequenceG == null || charSequenceG.length() == 0;
            boolean z2 = view instanceof EditText;
            StringBuilder sb = new StringBuilder();
            if (contentDescription != null && contentDescription.length() != 0 && (!z2 || z)) {
                sb.append(contentDescription);
                return sb;
            }
            if (!z) {
                sb.append(charSequenceG);
                return sb;
            }
            if (view instanceof ViewGroup) {
                StringBuilder sb2 = new StringBuilder();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain();
                    v5 v5Var3 = new v5(accessibilityNodeInfoObtain2);
                    WeakHashMap weakHashMap2 = nw7.a;
                    childAt.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain2);
                    if (w(v5Var3, childAt) && !v(v5Var3, childAt) && (charSequenceQ = q(null, childAt)) != null && charSequenceQ.length() != 0) {
                        sb2.append(((Object) charSequenceQ) + ", ");
                    }
                }
                int length = sb2.length();
                if (length > 0) {
                    sb2.delete(length - 2, length);
                }
                return sb2.toString();
            }
        }
        return null;
    }

    public static final Point t(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
            WeakHashMap weakHashMap = nw7.a;
            h48 h48VarA = gw7.a(view);
            if (h48VarA != null) {
                n53 n53VarH = h48VarA.a.h(129);
                n53VarH.getClass();
                iArr[0] = iArr[0] - n53VarH.a;
                iArr[1] = iArr[1] - n53VarH.b;
            }
        }
        return new Point(iArr[0], iArr[1]);
    }

    public static final void u(fv0 fv0Var, Throwable th) {
        if (th instanceof kj1) {
            th = ((kj1) th).x;
        }
        try {
            ia iaVar = (ia) fv0Var.get(vo4.A);
            if (iaVar != null) {
                iaVar.o0(th);
            } else {
                j93.t(fv0Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                hl0.d(runtimeException, th);
                th = runtimeException;
            }
            j93.t(fv0Var, th);
        }
    }

    public static boolean v(v5 v5Var, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        if (!accessibilityNodeInfo.isVisibleToUser()) {
            return false;
        }
        if (!(Build.VERSION.SDK_INT >= 28 ? l5.v(accessibilityNodeInfo) : v5Var.f(1)) && !accessibilityNodeInfo.isClickable() && !accessibilityNodeInfo.isLongClickable() && !accessibilityNodeInfo.isFocusable()) {
            ArrayList<p5> arrayListD = v5Var.d();
            if (arrayListD.isEmpty()) {
                return false;
            }
            for (p5 p5Var : arrayListD) {
                if (t73.d(p5Var, p5.g) || t73.d(p5Var, p5.h) || t73.d(p5Var, p5.e)) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean w(v5 v5Var, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        WeakHashMap weakHashMap = nw7.a;
        int importantForAccessibility = view.getImportantForAccessibility();
        if (importantForAccessibility != 4 && (importantForAccessibility != 2 || accessibilityNodeInfo.getChildCount() > 0)) {
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if ((collectionInfo != null ? new jm4(2, collectionInfo) : null) == null) {
                CharSequence charSequenceG = v5Var.g();
                if (charSequenceG != null && charSequenceG.length() != 0) {
                    return true;
                }
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (contentDescription != null && contentDescription.length() != 0) {
                    return true;
                }
                CharSequence charSequenceH = Build.VERSION.SDK_INT >= 26 ? a.h(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY");
                if (charSequenceH != null && charSequenceH.length() != 0) {
                    return true;
                }
            }
            CharSequence charSequenceC = Build.VERSION.SDK_INT >= 30 ? q5.c(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
            if ((charSequenceC != null && charSequenceC.length() != 0) || accessibilityNodeInfo.isCheckable()) {
                return true;
            }
            AccessibilityNodeInfo.RangeInfo rangeInfo = accessibilityNodeInfo.getRangeInfo();
            pm4 pm4Var = rangeInfo != null ? new pm4(2, rangeInfo) : null;
            if (pm4Var != null) {
                AccessibilityNodeInfo.RangeInfo rangeInfo2 = (AccessibilityNodeInfo.RangeInfo) pm4Var.y;
                float max = rangeInfo2.getMax();
                float min = rangeInfo2.getMin();
                float current = rangeInfo2.getCurrent();
                if (max - min > 0.0f && current >= min && current <= max) {
                    return true;
                }
            }
            if (accessibilityNodeInfo.isCheckable()) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null) {
                        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                        v5 v5Var2 = new v5(accessibilityNodeInfoObtain);
                        WeakHashMap weakHashMap2 = nw7.a;
                        childAt.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                        if (accessibilityNodeInfoObtain.isVisibleToUser() && !v(v5Var2, childAt) && w(v5Var2, childAt)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0108, code lost:
    
        if (af1.g(r0).equals(af1.g(r2)) != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static fh3 x(tk2 r6, bs7 r7) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e74.x(tk2, bs7):fh3");
    }

    public static ArrayList y(Object... objArr) {
        int length = objArr.length;
        ek8.f(length, "arraySize");
        ArrayList arrayList = new ArrayList(ml6.K(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static final String z(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public abstract void G(ArrayList arrayList);

    @Override // defpackage.jr6
    public float a(ViewGroup viewGroup, View view) {
        return view.getTranslationY();
    }

    public abstract int o(View view, ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int r();

    public abstract ViewPropertyAnimator s(View view, int i);
}
