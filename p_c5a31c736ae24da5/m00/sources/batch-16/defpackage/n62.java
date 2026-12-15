package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.filesystem.legacy.DeletingOptions;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.InfoOptionsLegacy;
import expo.modules.filesystem.legacy.MakeDirectoryOptions;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.filesystem.legacy.RelocatingOptions;
import expo.modules.filesystem.legacy.WritingOptions;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Ln62;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "d62", "g62", "e62", "f62", "qp1", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class n62 extends hf4 {
    public yv4 a;
    public cd5 b;
    public final HashMap c = new HashMap();
    public final nt0 d = zj4.c(xj1.a);

    public static final void a(Uri uri) {
        File fileQ = q(uri);
        File parentFile = fileQ.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            c82.l(dr0.k("Directory for '", fileQ.getPath(), "' doesn't exist. Please make sure directory '", fileQ.getParent(), "' exists before calling downloadAsync."));
        }
    }

    public static final Uri b(n62 n62Var, File file) {
        Uri uriD = b52.d(n62Var.getAppContext().i().getApplication(), file, n62Var.getAppContext().i().getApplication().getPackageName() + ".FileSystemFileProvider");
        uriD.getClass();
        return uriD;
    }

    public static final sa6 c(n62 n62Var, String str, String str2, FileSystemUploadOptions fileSystemUploadOptions, l26 l26Var) throws qv1 {
        k26 k26VarS;
        t94 t94VarM;
        Uri uri = Uri.parse(o62.a(str2));
        uri.getClass();
        n62Var.h(uri, s42.x);
        File fileQ = q(uri);
        if (!fileQ.exists()) {
            c82.l(dr0.j("Directory for '", fileQ.getPath(), "' doesn't exist."));
            return null;
        }
        nc1 nc1Var = new nc1(5);
        nc1Var.r(str);
        Map headers = fileSystemUploadOptions.getHeaders();
        if (headers != null) {
            for (Map.Entry entry : headers.entrySet()) {
                nc1Var.a((String) entry.getKey(), (String) entry.getValue());
            }
        }
        File fileQ2 = q(uri);
        int i = h62.a[fileSystemUploadOptions.getUploadType().ordinal()];
        if (i == 1) {
            k26.Companion.getClass();
            k26VarS = l26Var.s(new wv0(null, 1, fileQ2));
        } else {
            if (i != 2) {
                c82.b();
                return null;
            }
            String strE = dr0.e();
            x80 x80Var = x80.A;
            x80 x80VarJ = pr2.j(strE);
            t94 t94Var = zh4.e;
            ArrayList arrayList = new ArrayList();
            t94 t94Var2 = zh4.f;
            t94Var2.getClass();
            if (!t94Var2.b.equals("multipart")) {
                jf4.o(t94Var2, "multipart != ");
                return null;
            }
            Map parameters = fileSystemUploadOptions.getParameters();
            if (parameters != null) {
                for (Map.Entry entry2 : parameters.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    String string = entry2.getValue().toString();
                    str3.getClass();
                    string.getClass();
                    k26.Companion.getClass();
                    arrayList.add(g07.g(str3, null, j26.b(string, null)));
                }
            }
            String mimeType = fileSystemUploadOptions.getMimeType();
            if (mimeType == null) {
                mimeType = URLConnection.guessContentTypeFromName(fileQ2.getName());
                mimeType.getClass();
            }
            String fieldName = fileSystemUploadOptions.getFieldName();
            if (fieldName == null) {
                fieldName = fileQ2.getName();
            }
            fieldName.getClass();
            String name = fileQ2.getName();
            j26 j26Var = k26.Companion;
            Pattern pattern = t94.d;
            try {
                t94VarM = ej2.m(mimeType);
            } catch (IllegalArgumentException unused) {
                t94VarM = null;
            }
            j26Var.getClass();
            arrayList.add(g07.g(fieldName, name, l26Var.s(new wv0(t94VarM, 1, fileQ2))));
            if (arrayList.isEmpty()) {
                a66.m("Multipart body must have at least one part.");
                return null;
            }
            k26VarS = new zh4(x80VarJ, t94Var2, rq7.w(arrayList));
        }
        nc1Var.m(fileSystemUploadOptions.getHttpMethod().getValue(), k26VarS);
        return nc1Var.c();
    }

    public static final void d(n62 n62Var, File file) {
        if (file.isDirectory() || file.mkdirs()) {
            return;
        }
        a66.j(file, "'", "Couldn't create directory '");
    }

    public static final yv4 e(n62 n62Var) {
        yv4 yv4Var;
        synchronized (n62Var) {
            try {
                if (n62Var.a == null) {
                    xv4 xv4Var = new xv4();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    xv4Var.a(60L, timeUnit);
                    xv4Var.z = rq7.b(60L, timeUnit);
                    xv4Var.A = rq7.b(60L, timeUnit);
                    n62Var.a = new yv4(xv4Var);
                }
                yv4Var = n62Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yv4Var;
    }

    public static final String f(n62 n62Var, File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String str = new String(cs2.a(ua1.t(fileInputStream)));
            fileInputStream.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final Bundle g(n62 n62Var, fr2 fr2Var) {
        Bundle bundle = new Bundle();
        int size = fr2Var.size();
        for (int i = 0; i < size; i++) {
            String strB = fr2Var.b(i);
            if (bundle.containsKey(strB)) {
                bundle.putString(strB, bundle.getString(strB) + ", " + fr2Var.f(i));
            } else {
                bundle.putString(strB, fr2Var.f(i));
            }
        }
        return bundle;
    }

    public static void j(File file) throws IOException {
        if (!file.isDirectory()) {
            if (file.delete()) {
                return;
            }
            c82.l(dr0.h(file, "Unable to delete file: "));
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            c82.l(dr0.h(file, "Failed to list contents of "));
            return;
        }
        IOException e = null;
        for (File file2 : fileArrListFiles) {
            try {
                file2.getClass();
                j(file2);
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e != null) {
            throw e;
        }
        if (file.delete()) {
            return;
        }
        a66.j(file, ".", "Unable to delete directory ");
    }

    public static long l(File file) {
        Object obj;
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            file2.getClass();
            arrayList.add(Long.valueOf(l(file2)));
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = Long.valueOf(((Number) next).longValue() + ((Number) it.next()).longValue());
            }
            obj = next;
        } else {
            obj = null;
        }
        Long l = (Long) obj;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static boolean n(Uri uri) {
        if (t73.d(uri.getScheme(), "content")) {
            String host = uri.getHost();
            if (host != null ? u17.h0(host, "com.android.externalstorage", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static File q(Uri uri) {
        if (uri.getPath() == null) {
            c82.l(d37.j(uri, "Invalid Uri: "));
            return null;
        }
        String path = uri.getPath();
        path.getClass();
        return new File(path);
    }

    public final mf4 definition() {
        Object objF;
        Object objF2;
        Class cls;
        tw j30Var;
        Object objF3;
        Object objF4;
        tw j30Var2;
        Object objF5;
        Object objF6;
        Object objF7;
        tw j30Var3;
        Object objF8;
        Object objF9;
        tw j30Var4;
        Object objF10;
        im j30Var5;
        im imVar;
        Object objF11;
        im j30Var6;
        im imVar2;
        Object objF12;
        Throwable th;
        Class cls2;
        Object objF13;
        tw j30Var7;
        Object objF14;
        im j30Var8;
        im imVar3;
        tw j30Var9;
        tw j30Var10;
        Object objF15;
        im j30Var11;
        im imVar4;
        Object objF16;
        im j30Var12;
        im imVar5;
        Object objF17;
        Object objF18;
        tw j30Var13;
        Object objF19;
        Object objF20;
        Object objF21;
        tw j30Var14;
        Object objF22;
        Object objF23;
        Object objF24;
        Throwable th2;
        Class cls3;
        Object objF25;
        Object objF26;
        Object objF27;
        Object objF28;
        Object objF29;
        Object objF30;
        Object objF31;
        Throwable th3;
        Class cls4;
        Object objF32;
        Object objF33;
        im imVar6;
        Object objF34;
        Object objF35;
        Object objF36;
        Object objF37;
        Object objF38;
        Object objF39;
        im j30Var15;
        im imVar7;
        Class cls5 = Integer.TYPE;
        xq7.f("[ExpoModulesCore] ".concat(getClass() + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExponentFileSystem");
            oq0 oq0Var = new oq0("documentDirectory");
            oq0Var.a(new m62(this, 0));
            lf4Var.g().put("documentDirectory", oq0Var);
            oq0 oq0Var2 = new oq0("cacheDirectory");
            oq0Var2.a(new m62(this, 1));
            lf4Var.g().put("cacheDirectory", oq0Var2);
            oq0 oq0Var3 = new oq0("bundleDirectory");
            oq0Var3.a(new tu7(25));
            lf4Var.g().put("bundleDirectory", oq0Var3);
            lf4Var.b(new String[]{"expo-file-system.downloadProgress", "expo-file-system.uploadProgress"});
            LinkedHashMap linkedHashMapO = lf4Var.o();
            fv1 fv1Var = fv1.x;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new m62(this, 2)));
            ih7 ih7VarH = lf4Var.h();
            Map map = od.a;
            kd kdVar = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar == null) {
                try {
                    objF = new lh7(q40.H(kz4.i), iz1.U);
                } catch (Throwable th4) {
                    objF = tn2.f(th4);
                }
                if (a56.b(objF)) {
                    objF = null;
                }
                lh7 lh7VarG = (lh7) objF;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(String.class));
                }
                kdVar = new kd(lh7VarG, ih7VarH);
            }
            kd kdVar2 = kdVar;
            Map map2 = od.a;
            kd kdVar3 = (kd) od.a().get(new Pair(iz5.a(InfoOptionsLegacy.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    objF2 = new lh7(q40.H(kz4.a(InfoOptionsLegacy.class, false, t43.a)), iz1.Z);
                } catch (Throwable th5) {
                    objF2 = tn2.f(th5);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG2 = (lh7) objF2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(InfoOptionsLegacy.class));
                }
                kdVar3 = new kd(lh7VarG2, ih7VarH);
            }
            kd[] kdVarArr = {kdVar2, kdVar3};
            j62 j62Var = new j62(this, 9);
            boolean zD = t73.d(Bundle.class, cls5);
            Class cls6 = Float.TYPE;
            Class cls7 = Double.TYPE;
            Class cls8 = Boolean.TYPE;
            if (zD) {
                cls = RelocatingOptions.class;
                j30Var = new j30("getInfoAsync", kdVarArr, j62Var, 3);
            } else {
                cls = RelocatingOptions.class;
                if (t73.d(Bundle.class, cls8)) {
                    j30Var = new j30("getInfoAsync", kdVarArr, j62Var, 0);
                } else if (t73.d(Bundle.class, cls7)) {
                    j30Var = new j30("getInfoAsync", kdVarArr, j62Var, 1);
                } else if (t73.d(Bundle.class, cls6)) {
                    j30Var = new j30("getInfoAsync", kdVarArr, j62Var, 2);
                } else {
                    j30Var = t73.d(Bundle.class, String.class) ? new j30("getInfoAsync", kdVarArr, j62Var, 4) : new im("getInfoAsync", kdVarArr, j62Var, 1);
                }
            }
            lf4Var.f().put("getInfoAsync", j30Var);
            ih7 ih7VarH2 = lf4Var.h();
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    objF3 = new lh7(q40.H(kz4.i), l62.E);
                } catch (Throwable th6) {
                    objF3 = tn2.f(th6);
                }
                if (a56.b(objF3)) {
                    objF3 = null;
                }
                lh7 lh7VarG3 = (lh7) objF3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(String.class));
                }
                kdVar4 = new kd(lh7VarG3, ih7VarH2);
            }
            kd kdVar5 = kdVar4;
            Map map4 = od.a;
            kd kdVar6 = (kd) od.a().get(new Pair(iz5.a(ReadingOptions.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    objF4 = new lh7(q40.H(kz4.a(ReadingOptions.class, false, jv5.a)), l62.F);
                } catch (Throwable th7) {
                    objF4 = tn2.f(th7);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG4 = (lh7) objF4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(ReadingOptions.class));
                }
                kdVar6 = new kd(lh7VarG4, ih7VarH2);
            }
            kd[] kdVarArr2 = {kdVar5, kdVar6};
            j62 j62Var2 = new j62(this, 13);
            if (t73.d(String.class, cls5)) {
                j30Var2 = new j30("readAsStringAsync", kdVarArr2, j62Var2, 3);
            } else if (t73.d(String.class, cls8)) {
                j30Var2 = new j30("readAsStringAsync", kdVarArr2, j62Var2, 0);
            } else if (t73.d(String.class, cls7)) {
                j30Var2 = new j30("readAsStringAsync", kdVarArr2, j62Var2, 1);
            } else if (t73.d(String.class, cls6)) {
                j30Var2 = new j30("readAsStringAsync", kdVarArr2, j62Var2, 2);
            } else {
                j30Var2 = t73.d(String.class, String.class) ? new j30("readAsStringAsync", kdVarArr2, j62Var2, 4) : new im("readAsStringAsync", kdVarArr2, j62Var2, 1);
            }
            lf4Var.f().put("readAsStringAsync", j30Var2);
            ih7 ih7VarH3 = lf4Var.h();
            Map map5 = od.a;
            kd kdVar7 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar7 == null) {
                try {
                    objF5 = new lh7(q40.H(kz4.i), l62.G);
                } catch (Throwable th8) {
                    objF5 = tn2.f(th8);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG5 = (lh7) objF5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(String.class));
                }
                kdVar7 = new kd(lh7VarG5, ih7VarH3);
            }
            kd kdVar8 = kdVar7;
            Map map6 = od.a;
            kd kdVar9 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar9 == null) {
                try {
                    objF6 = new lh7(q40.H(kz4.i), l62.H);
                } catch (Throwable th9) {
                    objF6 = tn2.f(th9);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG6 = (lh7) objF6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(String.class));
                }
                kdVar9 = new kd(lh7VarG6, ih7VarH3);
            }
            kd kdVar10 = kdVar9;
            Map map7 = od.a;
            kd kdVar11 = (kd) od.a().get(new Pair(iz5.a(WritingOptions.class), Boolean.FALSE));
            if (kdVar11 == null) {
                try {
                    objF7 = new lh7(q40.H(kz4.a(WritingOptions.class, false, x68.a)), l62.I);
                } catch (Throwable th10) {
                    objF7 = tn2.f(th10);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG7 = (lh7) objF7;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(WritingOptions.class));
                }
                kdVar11 = new kd(lh7VarG7, ih7VarH3);
            }
            kd[] kdVarArr3 = {kdVar8, kdVar10, kdVar11};
            j62 j62Var3 = new j62(this, 0);
            if (t73.d(Unit.class, cls5)) {
                j30Var3 = new j30("writeAsStringAsync", kdVarArr3, j62Var3, 3);
            } else if (t73.d(Unit.class, cls8)) {
                j30Var3 = new j30("writeAsStringAsync", kdVarArr3, j62Var3, 0);
            } else if (t73.d(Unit.class, cls7)) {
                j30Var3 = new j30("writeAsStringAsync", kdVarArr3, j62Var3, 1);
            } else if (t73.d(Unit.class, cls6)) {
                j30Var3 = new j30("writeAsStringAsync", kdVarArr3, j62Var3, 2);
            } else {
                j30Var3 = t73.d(Unit.class, String.class) ? new j30("writeAsStringAsync", kdVarArr3, j62Var3, 4) : new im("writeAsStringAsync", kdVarArr3, j62Var3, 1);
            }
            lf4Var.f().put("writeAsStringAsync", j30Var3);
            ih7 ih7VarH4 = lf4Var.h();
            Map map8 = od.a;
            kd kdVar12 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar12 == null) {
                try {
                    objF8 = new lh7(q40.H(kz4.i), iz1.Q);
                } catch (Throwable th11) {
                    objF8 = tn2.f(th11);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG8 = (lh7) objF8;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.d(String.class));
                }
                kdVar12 = new kd(lh7VarG8, ih7VarH4);
            }
            kd kdVar13 = kdVar12;
            Map map9 = od.a;
            kd kdVar14 = (kd) od.a().get(new Pair(iz5.a(DeletingOptions.class), Boolean.FALSE));
            if (kdVar14 == null) {
                try {
                    objF9 = new lh7(q40.H(kz4.a(DeletingOptions.class, false, qd1.a)), iz1.R);
                } catch (Throwable th12) {
                    objF9 = tn2.f(th12);
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG9 = (lh7) objF9;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.d(DeletingOptions.class));
                }
                kdVar14 = new kd(lh7VarG9, ih7VarH4);
            }
            kd[] kdVarArr4 = {kdVar13, kdVar14};
            j62 j62Var4 = new j62(this, 1);
            if (t73.d(Unit.class, cls5)) {
                j30Var4 = new j30("deleteAsync", kdVarArr4, j62Var4, 3);
            } else if (t73.d(Unit.class, cls8)) {
                j30Var4 = new j30("deleteAsync", kdVarArr4, j62Var4, 0);
            } else if (t73.d(Unit.class, cls7)) {
                j30Var4 = new j30("deleteAsync", kdVarArr4, j62Var4, 1);
            } else if (t73.d(Unit.class, cls6)) {
                j30Var4 = new j30("deleteAsync", kdVarArr4, j62Var4, 2);
            } else {
                j30Var4 = t73.d(Unit.class, String.class) ? new j30("deleteAsync", kdVarArr4, j62Var4, 4) : new im("deleteAsync", kdVarArr4, j62Var4, 1);
            }
            lf4Var.f().put("deleteAsync", j30Var4);
            Class cls9 = cls;
            if (t73.d(cls9, cd5.class)) {
                imVar = new im("moveAsync", new kd[0], new k62(this, 0), 0);
            } else {
                ih7 ih7VarH5 = lf4Var.h();
                Map map10 = od.a;
                kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                if (kdVar15 == null) {
                    try {
                        objF10 = new lh7(q40.H(kz4.a(cls9, false, a16.a)), iz1.S);
                    } catch (Throwable th13) {
                        objF10 = tn2.f(th13);
                    }
                    if (a56.b(objF10)) {
                        objF10 = null;
                    }
                    lh7 lh7VarG10 = (lh7) objF10;
                    if (lh7VarG10 == null) {
                        lh7VarG10 = x78.G(iz5.d(cls9));
                    }
                    kdVar15 = new kd(lh7VarG10, ih7VarH5);
                }
                kd[] kdVarArr5 = {kdVar15};
                j62 j62Var5 = new j62(this, 2);
                if (t73.d(Unit.class, cls5)) {
                    j30Var5 = new j30("moveAsync", kdVarArr5, j62Var5, 3);
                } else if (t73.d(Unit.class, cls8)) {
                    j30Var5 = new j30("moveAsync", kdVarArr5, j62Var5, 0);
                } else if (t73.d(Unit.class, cls7)) {
                    j30Var5 = new j30("moveAsync", kdVarArr5, j62Var5, 1);
                } else if (t73.d(Unit.class, cls6)) {
                    j30Var5 = new j30("moveAsync", kdVarArr5, j62Var5, 2);
                } else {
                    j30Var5 = t73.d(Unit.class, String.class) ? new j30("moveAsync", kdVarArr5, j62Var5, 4) : new im("moveAsync", kdVarArr5, j62Var5, 1);
                }
                imVar = j30Var5;
            }
            lf4Var.f().put("moveAsync", imVar);
            if (t73.d(cls9, cd5.class)) {
                imVar2 = new im("copyAsync", new kd[0], new k62(this, 1), 0);
            } else {
                ih7 ih7VarH6 = lf4Var.h();
                Map map11 = od.a;
                kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                if (kdVar16 == null) {
                    try {
                        objF11 = new lh7(q40.H(kz4.a(cls9, false, a16.a)), iz1.T);
                    } catch (Throwable th14) {
                        objF11 = tn2.f(th14);
                    }
                    if (a56.b(objF11)) {
                        objF11 = null;
                    }
                    lh7 lh7VarG11 = (lh7) objF11;
                    if (lh7VarG11 == null) {
                        lh7VarG11 = x78.G(iz5.d(cls9));
                    }
                    kdVar16 = new kd(lh7VarG11, ih7VarH6);
                }
                kd[] kdVarArr6 = {kdVar16};
                j62 j62Var6 = new j62(this, 3);
                if (t73.d(Object.class, cls5)) {
                    j30Var6 = new j30("copyAsync", kdVarArr6, j62Var6, 3);
                } else if (t73.d(Object.class, cls8)) {
                    j30Var6 = new j30("copyAsync", kdVarArr6, j62Var6, 0);
                } else if (t73.d(Object.class, cls7)) {
                    j30Var6 = new j30("copyAsync", kdVarArr6, j62Var6, 1);
                } else if (t73.d(Object.class, cls6)) {
                    j30Var6 = new j30("copyAsync", kdVarArr6, j62Var6, 2);
                } else {
                    j30Var6 = t73.d(Object.class, String.class) ? new j30("copyAsync", kdVarArr6, j62Var6, 4) : new im("copyAsync", kdVarArr6, j62Var6, 1);
                }
                imVar2 = j30Var6;
            }
            lf4Var.f().put("copyAsync", imVar2);
            ih7 ih7VarH7 = lf4Var.h();
            Map map12 = od.a;
            kd kdVar17 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar17 == null) {
                try {
                    objF12 = new lh7(q40.H(kz4.i), iz1.V);
                } catch (Throwable th15) {
                    objF12 = tn2.f(th15);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7 lh7VarG12 = (lh7) objF12;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(String.class));
                }
                kdVar17 = new kd(lh7VarG12, ih7VarH7);
            }
            kd kdVar18 = kdVar17;
            Map map13 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(MakeDirectoryOptions.class), Boolean.FALSE));
            if (kdVar19 == null) {
                try {
                    cls2 = MakeDirectoryOptions.class;
                    try {
                        objF13 = new lh7(q40.H(kz4.a(cls2, false, u04.a)), iz1.W);
                    } catch (Throwable th16) {
                        th = th16;
                        objF13 = tn2.f(th);
                    }
                } catch (Throwable th17) {
                    th = th17;
                    cls2 = MakeDirectoryOptions.class;
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG13 = (lh7) objF13;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.d(cls2));
                }
                kdVar19 = new kd(lh7VarG13, ih7VarH7);
            }
            kd[] kdVarArr7 = {kdVar18, kdVar19};
            j62 j62Var7 = new j62(this, 4);
            if (t73.d(Unit.class, cls5)) {
                j30Var7 = new j30("makeDirectoryAsync", kdVarArr7, j62Var7, 3);
            } else if (t73.d(Unit.class, cls8)) {
                j30Var7 = new j30("makeDirectoryAsync", kdVarArr7, j62Var7, 0);
            } else if (t73.d(Unit.class, cls7)) {
                j30Var7 = new j30("makeDirectoryAsync", kdVarArr7, j62Var7, 1);
            } else if (t73.d(Unit.class, cls6)) {
                j30Var7 = new j30("makeDirectoryAsync", kdVarArr7, j62Var7, 2);
            } else {
                j30Var7 = t73.d(Unit.class, String.class) ? new j30("makeDirectoryAsync", kdVarArr7, j62Var7, 4) : new im("makeDirectoryAsync", kdVarArr7, j62Var7, 1);
            }
            lf4Var.f().put("makeDirectoryAsync", j30Var7);
            if (t73.d(String.class, cd5.class)) {
                imVar3 = new im("readDirectoryAsync", new kd[0], new k62(this, 2), 0);
            } else {
                ih7 ih7VarH8 = lf4Var.h();
                Map map14 = od.a;
                kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.TRUE));
                if (kdVar20 == null) {
                    try {
                        objF14 = new lh7(q40.H(kz4.j), iz1.X);
                    } catch (Throwable th18) {
                        objF14 = tn2.f(th18);
                    }
                    if (a56.b(objF14)) {
                        objF14 = null;
                    }
                    lh7 lh7VarG14 = (lh7) objF14;
                    if (lh7VarG14 == null) {
                        lh7VarG14 = x78.G(iz5.b(String.class));
                    }
                    kdVar20 = new kd(lh7VarG14, ih7VarH8);
                }
                kd[] kdVarArr8 = {kdVar20};
                j62 j62Var8 = new j62(this, 5);
                if (t73.d(List.class, cls5)) {
                    j30Var8 = new j30("readDirectoryAsync", kdVarArr8, j62Var8, 3);
                } else if (t73.d(List.class, cls8)) {
                    j30Var8 = new j30("readDirectoryAsync", kdVarArr8, j62Var8, 0);
                } else if (t73.d(List.class, cls7)) {
                    j30Var8 = new j30("readDirectoryAsync", kdVarArr8, j62Var8, 1);
                } else if (t73.d(List.class, cls6)) {
                    j30Var8 = new j30("readDirectoryAsync", kdVarArr8, j62Var8, 2);
                } else {
                    j30Var8 = t73.d(List.class, String.class) ? new j30("readDirectoryAsync", kdVarArr8, j62Var8, 4) : new im("readDirectoryAsync", kdVarArr8, j62Var8, 1);
                }
                imVar3 = j30Var8;
            }
            lf4Var.f().put("readDirectoryAsync", imVar3);
            kd[] kdVarArr9 = new kd[0];
            hz1 hz1Var = new hz1(13);
            if (t73.d(Double.class, cls5)) {
                j30Var9 = new j30("getTotalDiskCapacityAsync", kdVarArr9, hz1Var, 3);
            } else if (t73.d(Double.class, cls8)) {
                j30Var9 = new j30("getTotalDiskCapacityAsync", kdVarArr9, hz1Var, 0);
            } else if (t73.d(Double.class, cls7)) {
                j30Var9 = new j30("getTotalDiskCapacityAsync", kdVarArr9, hz1Var, 1);
            } else if (t73.d(Double.class, cls6)) {
                j30Var9 = new j30("getTotalDiskCapacityAsync", kdVarArr9, hz1Var, 2);
            } else {
                j30Var9 = t73.d(Double.class, String.class) ? new j30("getTotalDiskCapacityAsync", kdVarArr9, hz1Var, 4) : new im("getTotalDiskCapacityAsync", kdVarArr9, hz1Var, 1);
            }
            lf4Var.f().put("getTotalDiskCapacityAsync", j30Var9);
            kd[] kdVarArr10 = new kd[0];
            hz1 hz1Var2 = new hz1(14);
            if (t73.d(Double.class, cls5)) {
                j30Var10 = new j30("getFreeDiskStorageAsync", kdVarArr10, hz1Var2, 3);
            } else if (t73.d(Double.class, cls8)) {
                j30Var10 = new j30("getFreeDiskStorageAsync", kdVarArr10, hz1Var2, 0);
            } else if (t73.d(Double.class, cls7)) {
                j30Var10 = new j30("getFreeDiskStorageAsync", kdVarArr10, hz1Var2, 1);
            } else if (t73.d(Double.class, cls6)) {
                j30Var10 = new j30("getFreeDiskStorageAsync", kdVarArr10, hz1Var2, 2);
            } else {
                j30Var10 = t73.d(Double.class, String.class) ? new j30("getFreeDiskStorageAsync", kdVarArr10, hz1Var2, 4) : new im("getFreeDiskStorageAsync", kdVarArr10, hz1Var2, 1);
            }
            lf4Var.f().put("getFreeDiskStorageAsync", j30Var10);
            if (t73.d(String.class, cd5.class)) {
                imVar4 = new im("getContentUriAsync", new kd[0], new k62(this, 3), 0);
            } else {
                ih7 ih7VarH9 = lf4Var.h();
                Map map15 = od.a;
                kd kdVar21 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                if (kdVar21 == null) {
                    try {
                        objF15 = new lh7(q40.H(kz4.i), iz1.Y);
                    } catch (Throwable th19) {
                        objF15 = tn2.f(th19);
                    }
                    if (a56.b(objF15)) {
                        objF15 = null;
                    }
                    lh7 lh7VarG15 = (lh7) objF15;
                    if (lh7VarG15 == null) {
                        lh7VarG15 = x78.G(iz5.d(String.class));
                    }
                    kdVar21 = new kd(lh7VarG15, ih7VarH9);
                }
                kd[] kdVarArr11 = {kdVar21};
                j62 j62Var9 = new j62(this, 6);
                if (t73.d(String.class, cls5)) {
                    j30Var11 = new j30("getContentUriAsync", kdVarArr11, j62Var9, 3);
                } else if (t73.d(String.class, cls8)) {
                    j30Var11 = new j30("getContentUriAsync", kdVarArr11, j62Var9, 0);
                } else if (t73.d(String.class, cls7)) {
                    j30Var11 = new j30("getContentUriAsync", kdVarArr11, j62Var9, 1);
                } else if (t73.d(String.class, cls6)) {
                    j30Var11 = new j30("getContentUriAsync", kdVarArr11, j62Var9, 2);
                } else {
                    j30Var11 = t73.d(String.class, String.class) ? new j30("getContentUriAsync", kdVarArr11, j62Var9, 4) : new im("getContentUriAsync", kdVarArr11, j62Var9, 1);
                }
                imVar4 = j30Var11;
            }
            lf4Var.f().put("getContentUriAsync", imVar4);
            if (t73.d(String.class, cd5.class)) {
                imVar5 = new im("readSAFDirectoryAsync", new kd[0], new k62(this, 4), 0);
            } else {
                ih7 ih7VarH10 = lf4Var.h();
                Map map16 = od.a;
                kd kdVar22 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                if (kdVar22 == null) {
                    try {
                        objF16 = new lh7(q40.H(kz4.i), iz1.a0);
                    } catch (Throwable th20) {
                        objF16 = tn2.f(th20);
                    }
                    if (a56.b(objF16)) {
                        objF16 = null;
                    }
                    lh7 lh7VarG16 = (lh7) objF16;
                    if (lh7VarG16 == null) {
                        lh7VarG16 = x78.G(iz5.d(String.class));
                    }
                    kdVar22 = new kd(lh7VarG16, ih7VarH10);
                }
                kd[] kdVarArr12 = {kdVar22};
                j62 j62Var10 = new j62(this, 7);
                if (t73.d(List.class, cls5)) {
                    j30Var12 = new j30("readSAFDirectoryAsync", kdVarArr12, j62Var10, 3);
                } else if (t73.d(List.class, cls8)) {
                    j30Var12 = new j30("readSAFDirectoryAsync", kdVarArr12, j62Var10, 0);
                } else if (t73.d(List.class, cls7)) {
                    j30Var12 = new j30("readSAFDirectoryAsync", kdVarArr12, j62Var10, 1);
                } else if (t73.d(List.class, cls6)) {
                    j30Var12 = new j30("readSAFDirectoryAsync", kdVarArr12, j62Var10, 2);
                } else {
                    j30Var12 = t73.d(List.class, String.class) ? new j30("readSAFDirectoryAsync", kdVarArr12, j62Var10, 4) : new im("readSAFDirectoryAsync", kdVarArr12, j62Var10, 1);
                }
                imVar5 = j30Var12;
            }
            lf4Var.f().put("readSAFDirectoryAsync", imVar5);
            ih7 ih7VarH11 = lf4Var.h();
            Map map17 = od.a;
            kd kdVar23 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar23 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.i), iz1.b0);
                } catch (Throwable th21) {
                    objF17 = tn2.f(th21);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7 lh7VarG17 = (lh7) objF17;
                if (lh7VarG17 == null) {
                    lh7VarG17 = x78.G(iz5.d(String.class));
                }
                kdVar23 = new kd(lh7VarG17, ih7VarH11);
            }
            kd kdVar24 = kdVar23;
            Map map18 = od.a;
            kd kdVar25 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar25 == null) {
                try {
                    objF18 = new lh7(q40.H(kz4.i), l62.y);
                } catch (Throwable th22) {
                    objF18 = tn2.f(th22);
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7 lh7VarG18 = (lh7) objF18;
                if (lh7VarG18 == null) {
                    lh7VarG18 = x78.G(iz5.d(String.class));
                }
                kdVar25 = new kd(lh7VarG18, ih7VarH11);
            }
            kd[] kdVarArr13 = {kdVar24, kdVar25};
            j62 j62Var11 = new j62(this, 8);
            if (t73.d(String.class, cls5)) {
                j30Var13 = new j30("makeSAFDirectoryAsync", kdVarArr13, j62Var11, 3);
            } else if (t73.d(String.class, cls8)) {
                j30Var13 = new j30("makeSAFDirectoryAsync", kdVarArr13, j62Var11, 0);
            } else if (t73.d(String.class, cls7)) {
                j30Var13 = new j30("makeSAFDirectoryAsync", kdVarArr13, j62Var11, 1);
            } else if (t73.d(String.class, cls6)) {
                j30Var13 = new j30("makeSAFDirectoryAsync", kdVarArr13, j62Var11, 2);
            } else {
                j30Var13 = t73.d(String.class, String.class) ? new j30("makeSAFDirectoryAsync", kdVarArr13, j62Var11, 4) : new im("makeSAFDirectoryAsync", kdVarArr13, j62Var11, 1);
            }
            lf4Var.f().put("makeSAFDirectoryAsync", j30Var13);
            ih7 ih7VarH12 = lf4Var.h();
            Map map19 = od.a;
            kd kdVar26 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar26 == null) {
                try {
                    objF19 = new lh7(q40.H(kz4.i), l62.z);
                } catch (Throwable th23) {
                    objF19 = tn2.f(th23);
                }
                if (a56.b(objF19)) {
                    objF19 = null;
                }
                lh7 lh7VarG19 = (lh7) objF19;
                if (lh7VarG19 == null) {
                    lh7VarG19 = x78.G(iz5.d(String.class));
                }
                kdVar26 = new kd(lh7VarG19, ih7VarH12);
            }
            kd kdVar27 = kdVar26;
            Map map20 = od.a;
            kd kdVar28 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar28 == null) {
                try {
                    objF20 = new lh7(q40.H(kz4.i), l62.A);
                } catch (Throwable th24) {
                    objF20 = tn2.f(th24);
                }
                if (a56.b(objF20)) {
                    objF20 = null;
                }
                lh7 lh7VarG20 = (lh7) objF20;
                if (lh7VarG20 == null) {
                    lh7VarG20 = x78.G(iz5.d(String.class));
                }
                kdVar28 = new kd(lh7VarG20, ih7VarH12);
            }
            kd kdVar29 = kdVar28;
            Map map21 = od.a;
            kd kdVar30 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar30 == null) {
                try {
                    objF21 = new lh7(q40.H(kz4.i), l62.B);
                } catch (Throwable th25) {
                    objF21 = tn2.f(th25);
                }
                if (a56.b(objF21)) {
                    objF21 = null;
                }
                lh7 lh7VarG21 = (lh7) objF21;
                if (lh7VarG21 == null) {
                    lh7VarG21 = x78.G(iz5.d(String.class));
                }
                kdVar30 = new kd(lh7VarG21, ih7VarH12);
            }
            kd[] kdVarArr14 = {kdVar27, kdVar29, kdVar30};
            j62 j62Var12 = new j62(this, 10);
            if (t73.d(String.class, cls5)) {
                j30Var14 = new j30("createSAFFileAsync", kdVarArr14, j62Var12, 3);
            } else if (t73.d(String.class, cls8)) {
                j30Var14 = new j30("createSAFFileAsync", kdVarArr14, j62Var12, 0);
            } else if (t73.d(String.class, cls7)) {
                j30Var14 = new j30("createSAFFileAsync", kdVarArr14, j62Var12, 1);
            } else if (t73.d(String.class, cls6)) {
                j30Var14 = new j30("createSAFFileAsync", kdVarArr14, j62Var12, 2);
            } else {
                j30Var14 = t73.d(String.class, String.class) ? new j30("createSAFFileAsync", kdVarArr14, j62Var12, 4) : new im("createSAFFileAsync", kdVarArr14, j62Var12, 1);
            }
            lf4Var.f().put("createSAFFileAsync", j30Var14);
            ih7 ih7VarH13 = lf4Var.h();
            Map map22 = od.a;
            kd kdVar31 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.TRUE));
            if (kdVar31 == null) {
                try {
                    objF22 = new lh7(q40.H(kz4.j), l62.R);
                } catch (Throwable th26) {
                    objF22 = tn2.f(th26);
                }
                if (a56.b(objF22)) {
                    objF22 = null;
                }
                lh7 lh7VarG22 = (lh7) objF22;
                if (lh7VarG22 == null) {
                    lh7VarG22 = x78.G(iz5.b(String.class));
                }
                kdVar31 = new kd(lh7VarG22, ih7VarH13);
            }
            lf4Var.f().put("requestDirectoryPermissionsAsync", new im("requestDirectoryPermissionsAsync", new kd[]{kdVar31}, new k62(this, 10), 0));
            ih7 ih7VarH14 = lf4Var.h();
            Map map23 = od.a;
            kd kdVar32 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar32 == null) {
                try {
                    objF23 = new lh7(q40.H(kz4.i), l62.T);
                } catch (Throwable th27) {
                    objF23 = tn2.f(th27);
                }
                if (a56.b(objF23)) {
                    objF23 = null;
                }
                lh7 lh7VarG23 = (lh7) objF23;
                if (lh7VarG23 == null) {
                    lh7VarG23 = x78.G(iz5.d(String.class));
                }
                kdVar32 = new kd(lh7VarG23, ih7VarH14);
            }
            kd kdVar33 = kdVar32;
            Map map24 = od.a;
            kd kdVar34 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar34 == null) {
                try {
                    objF24 = new lh7(q40.H(kz4.i), l62.U);
                } catch (Throwable th28) {
                    objF24 = tn2.f(th28);
                }
                if (a56.b(objF24)) {
                    objF24 = null;
                }
                lh7 lh7VarG24 = (lh7) objF24;
                if (lh7VarG24 == null) {
                    lh7VarG24 = x78.G(iz5.d(String.class));
                }
                kdVar34 = new kd(lh7VarG24, ih7VarH14);
            }
            kd kdVar35 = kdVar34;
            Map map25 = od.a;
            kd kdVar36 = (kd) od.a().get(new Pair(iz5.a(FileSystemUploadOptions.class), Boolean.FALSE));
            if (kdVar36 != null) {
                cls3 = FileSystemUploadOptions.class;
            } else {
                try {
                    cls3 = FileSystemUploadOptions.class;
                    try {
                        objF25 = new lh7(q40.H(kz4.a(cls3, false, k72.a)), l62.V);
                    } catch (Throwable th29) {
                        th2 = th29;
                        objF25 = tn2.f(th2);
                    }
                } catch (Throwable th30) {
                    th2 = th30;
                    cls3 = FileSystemUploadOptions.class;
                }
                if (a56.b(objF25)) {
                    objF25 = null;
                }
                lh7 lh7VarG25 = (lh7) objF25;
                if (lh7VarG25 == null) {
                    lh7VarG25 = x78.G(iz5.d(cls3));
                }
                kdVar36 = new kd(lh7VarG25, ih7VarH14);
            }
            lf4Var.f().put("uploadAsync", new im("uploadAsync", new kd[]{kdVar33, kdVar35, kdVar36}, new k62(this, lf4Var), 0));
            ih7 ih7VarH15 = lf4Var.h();
            Map map26 = od.a;
            kd kdVar37 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar37 == null) {
                try {
                    objF26 = new lh7(q40.H(kz4.i), l62.W);
                } catch (Throwable th31) {
                    objF26 = tn2.f(th31);
                }
                if (a56.b(objF26)) {
                    objF26 = null;
                }
                lh7 lh7VarG26 = (lh7) objF26;
                if (lh7VarG26 == null) {
                    lh7VarG26 = x78.G(iz5.d(String.class));
                }
                kdVar37 = new kd(lh7VarG26, ih7VarH15);
            }
            kd kdVar38 = kdVar37;
            Map map27 = od.a;
            kd kdVar39 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar39 == null) {
                try {
                    objF27 = new lh7(q40.H(kz4.i), l62.X);
                } catch (Throwable th32) {
                    objF27 = tn2.f(th32);
                }
                if (a56.b(objF27)) {
                    objF27 = null;
                }
                lh7 lh7VarG27 = (lh7) objF27;
                if (lh7VarG27 == null) {
                    lh7VarG27 = x78.G(iz5.d(String.class));
                }
                kdVar39 = new kd(lh7VarG27, ih7VarH15);
            }
            kd kdVar40 = kdVar39;
            Map map28 = od.a;
            kd kdVar41 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar41 == null) {
                try {
                    objF28 = new lh7(q40.H(kz4.i), l62.Y);
                } catch (Throwable th33) {
                    objF28 = tn2.f(th33);
                }
                if (a56.b(objF28)) {
                    objF28 = null;
                }
                lh7 lh7VarG28 = (lh7) objF28;
                if (lh7VarG28 == null) {
                    lh7VarG28 = x78.G(iz5.d(String.class));
                }
                kdVar41 = new kd(lh7VarG28, ih7VarH15);
            }
            kd kdVar42 = kdVar41;
            Map map29 = od.a;
            kd kdVar43 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar43 == null) {
                try {
                    objF29 = new lh7(q40.H(kz4.a(cls3, false, k72.a)), l62.J);
                } catch (Throwable th34) {
                    objF29 = tn2.f(th34);
                }
                if (a56.b(objF29)) {
                    objF29 = null;
                }
                lh7 lh7VarG29 = (lh7) objF29;
                if (lh7VarG29 == null) {
                    lh7VarG29 = x78.G(iz5.d(cls3));
                }
                kdVar43 = new kd(lh7VarG29, ih7VarH15);
            }
            lf4Var.f().put("uploadTaskStartAsync", new im("uploadTaskStartAsync", new kd[]{kdVar38, kdVar40, kdVar42, kdVar43}, new k62(this, 7), 0));
            ih7 ih7VarH16 = lf4Var.h();
            Map map30 = od.a;
            kd kdVar44 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar44 == null) {
                try {
                    objF30 = new lh7(q40.H(kz4.i), l62.K);
                } catch (Throwable th35) {
                    objF30 = tn2.f(th35);
                }
                if (a56.b(objF30)) {
                    objF30 = null;
                }
                lh7 lh7VarG30 = (lh7) objF30;
                if (lh7VarG30 == null) {
                    lh7VarG30 = x78.G(iz5.d(String.class));
                }
                kdVar44 = new kd(lh7VarG30, ih7VarH16);
            }
            kd kdVar45 = kdVar44;
            Map map31 = od.a;
            kd kdVar46 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.TRUE));
            if (kdVar46 == null) {
                try {
                    objF31 = new lh7(q40.H(kz4.j), l62.L);
                } catch (Throwable th36) {
                    objF31 = tn2.f(th36);
                }
                if (a56.b(objF31)) {
                    objF31 = null;
                }
                lh7 lh7VarG31 = (lh7) objF31;
                if (lh7VarG31 == null) {
                    lh7VarG31 = x78.G(iz5.b(String.class));
                }
                kdVar46 = new kd(lh7VarG31, ih7VarH16);
            }
            kd kdVar47 = kdVar46;
            Map map32 = od.a;
            kd kdVar48 = (kd) od.a().get(new Pair(iz5.a(DownloadOptionsLegacy.class), Boolean.FALSE));
            if (kdVar48 != null) {
                cls4 = DownloadOptionsLegacy.class;
            } else {
                try {
                    cls4 = DownloadOptionsLegacy.class;
                    try {
                        objF32 = new lh7(q40.H(kz4.a(cls4, false, gl1.a)), l62.M);
                    } catch (Throwable th37) {
                        th3 = th37;
                        objF32 = tn2.f(th3);
                    }
                } catch (Throwable th38) {
                    th3 = th38;
                    cls4 = DownloadOptionsLegacy.class;
                }
                if (a56.b(objF32)) {
                    objF32 = null;
                }
                lh7 lh7VarG32 = (lh7) objF32;
                if (lh7VarG32 == null) {
                    lh7VarG32 = x78.G(iz5.d(cls4));
                }
                kdVar48 = new kd(lh7VarG32, ih7VarH16);
            }
            lf4Var.f().put("downloadAsync", new im("downloadAsync", new kd[]{kdVar45, kdVar47, kdVar48}, new k62(this, 8), 0));
            if (t73.d(String.class, cd5.class)) {
                imVar6 = new im("networkTaskCancelAsync", new kd[0], new k62(this, 5), 0);
            } else {
                ih7 ih7VarH17 = lf4Var.h();
                Map map33 = od.a;
                kd kdVar49 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                if (kdVar49 == null) {
                    try {
                        objF33 = new lh7(q40.H(kz4.i), l62.C);
                    } catch (Throwable th39) {
                        objF33 = tn2.f(th39);
                    }
                    if (a56.b(objF33)) {
                        objF33 = null;
                    }
                    lh7 lh7VarG33 = (lh7) objF33;
                    if (lh7VarG33 == null) {
                        lh7VarG33 = x78.G(iz5.d(String.class));
                    }
                    kdVar49 = new kd(lh7VarG33, ih7VarH17);
                }
                imVar6 = new im("networkTaskCancelAsync", new kd[]{kdVar49}, new j62(this, 11), 1);
            }
            lf4Var.f().put("networkTaskCancelAsync", imVar6);
            ih7 ih7VarH18 = lf4Var.h();
            Map map34 = od.a;
            kd kdVar50 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar50 == null) {
                try {
                    objF34 = new lh7(q40.H(kz4.i), l62.N);
                } catch (Throwable th40) {
                    objF34 = tn2.f(th40);
                }
                if (a56.b(objF34)) {
                    objF34 = null;
                }
                lh7 lh7VarG34 = (lh7) objF34;
                if (lh7VarG34 == null) {
                    lh7VarG34 = x78.G(iz5.d(String.class));
                }
                kdVar50 = new kd(lh7VarG34, ih7VarH18);
            }
            kd kdVar51 = kdVar50;
            Map map35 = od.a;
            kd kdVar52 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar52 == null) {
                try {
                    objF35 = new lh7(q40.H(kz4.i), l62.O);
                } catch (Throwable th41) {
                    objF35 = tn2.f(th41);
                }
                if (a56.b(objF35)) {
                    objF35 = null;
                }
                lh7 lh7VarG35 = (lh7) objF35;
                if (lh7VarG35 == null) {
                    lh7VarG35 = x78.G(iz5.d(String.class));
                }
                kdVar52 = new kd(lh7VarG35, ih7VarH18);
            }
            kd kdVar53 = kdVar52;
            Map map36 = od.a;
            kd kdVar54 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar54 == null) {
                try {
                    objF36 = new lh7(q40.H(kz4.i), l62.P);
                } catch (Throwable th42) {
                    objF36 = tn2.f(th42);
                }
                if (a56.b(objF36)) {
                    objF36 = null;
                }
                lh7 lh7VarG36 = (lh7) objF36;
                if (lh7VarG36 == null) {
                    lh7VarG36 = x78.G(iz5.d(String.class));
                }
                kdVar54 = new kd(lh7VarG36, ih7VarH18);
            }
            kd kdVar55 = kdVar54;
            Map map37 = od.a;
            kd kdVar56 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar56 == null) {
                try {
                    objF37 = new lh7(q40.H(kz4.a(cls4, false, gl1.a)), l62.Q);
                } catch (Throwable th43) {
                    objF37 = tn2.f(th43);
                }
                if (a56.b(objF37)) {
                    objF37 = null;
                }
                lh7 lh7VarG37 = (lh7) objF37;
                if (lh7VarG37 == null) {
                    lh7VarG37 = x78.G(iz5.d(cls4));
                }
                kdVar56 = new kd(lh7VarG37, ih7VarH18);
            }
            kd kdVar57 = kdVar56;
            Map map38 = od.a;
            kd kdVar58 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.TRUE));
            if (kdVar58 == null) {
                try {
                    objF38 = new lh7(q40.H(kz4.j), l62.S);
                } catch (Throwable th44) {
                    objF38 = tn2.f(th44);
                }
                if (a56.b(objF38)) {
                    objF38 = null;
                }
                lh7 lh7VarG38 = (lh7) objF38;
                if (lh7VarG38 == null) {
                    lh7VarG38 = x78.G(iz5.b(String.class));
                }
                kdVar58 = new kd(lh7VarG38, ih7VarH18);
            }
            lf4Var.f().put("downloadResumableStartAsync", new im("downloadResumableStartAsync", new kd[]{kdVar51, kdVar53, kdVar55, kdVar57, kdVar58}, new k62(this, 9), 0));
            if (t73.d(String.class, cd5.class)) {
                imVar7 = new im("downloadResumablePauseAsync", new kd[0], new k62(this, 6), 0);
            } else {
                ih7 ih7VarH19 = lf4Var.h();
                Map map39 = od.a;
                kd kdVar59 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                if (kdVar59 == null) {
                    try {
                        objF39 = new lh7(q40.H(kz4.i), l62.D);
                    } catch (Throwable th45) {
                        objF39 = tn2.f(th45);
                    }
                    lh7 lh7VarG39 = (lh7) (a56.b(objF39) ? null : objF39);
                    if (lh7VarG39 == null) {
                        lh7VarG39 = x78.G(iz5.d(String.class));
                    }
                    kdVar59 = new kd(lh7VarG39, ih7VarH19);
                }
                kd[] kdVarArr15 = {kdVar59};
                j62 j62Var13 = new j62(this, 12);
                if (t73.d(Bundle.class, cls5)) {
                    j30Var15 = new j30("downloadResumablePauseAsync", kdVarArr15, j62Var13, 3);
                } else if (t73.d(Bundle.class, cls8)) {
                    j30Var15 = new j30("downloadResumablePauseAsync", kdVarArr15, j62Var13, 0);
                } else if (t73.d(Bundle.class, cls7)) {
                    j30Var15 = new j30("downloadResumablePauseAsync", kdVarArr15, j62Var13, 1);
                } else if (t73.d(Bundle.class, cls6)) {
                    j30Var15 = new j30("downloadResumablePauseAsync", kdVarArr15, j62Var13, 2);
                } else {
                    j30Var15 = t73.d(Bundle.class, String.class) ? new j30("downloadResumablePauseAsync", kdVarArr15, j62Var13, 4) : new im("downloadResumablePauseAsync", kdVarArr15, j62Var13, 1);
                }
                imVar7 = j30Var15;
            }
            lf4Var.f().put("downloadResumablePauseAsync", imVar7);
            lf4Var.o().put(fv1.D, new xu1(new k62(this, 12)));
            LinkedHashMap linkedHashMapO2 = lf4Var.o();
            fv1 fv1Var2 = fv1.y;
            linkedHashMapO2.put(fv1Var2, new fz(fv1Var2, new m62(this, 3)));
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th46) {
            xq7.w();
            throw th46;
        }
    }

    public final void h(Uri uri, s42 s42Var) throws qv1 {
        if (s42Var == s42.x) {
            i(uri, s42Var, pa3.j("Location '", "' isn't readable.", uri));
        }
        if (s42Var == s42.y) {
            i(uri, s42Var, pa3.j("Location '", "' isn't writable.", uri));
        }
        i(uri, s42Var, "Location '" + uri + "' doesn't have permission '" + s42Var.name() + "'.");
    }

    public final void i(Uri uri, s42 s42Var, String str) throws qv1 {
        EnumSet enumSetOf;
        boolean zN = n(uri);
        s42 s42Var2 = s42.x;
        if (zN) {
            ko8 ko8VarM = m(uri);
            enumSetOf = EnumSet.noneOf(s42.class);
            if (ko8VarM.x0()) {
                enumSetOf.add(s42Var2);
            }
            if (ko8VarM.y0()) {
                enumSetOf.add(s42.y);
            }
            enumSetOf.getClass();
        } else if (t73.d(uri.getScheme(), "content") || t73.d(uri.getScheme(), "asset")) {
            enumSetOf = EnumSet.of(s42Var2);
        } else if (t73.d(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path == null) {
                enumSetOf = null;
            } else {
                getAppContext().e();
                enumSetOf = FilePermissionService.d(k(), path);
            }
        } else {
            enumSetOf = uri.getScheme() == null ? EnumSet.of(s42Var2) : EnumSet.noneOf(s42.class);
        }
        if (enumSetOf == null || !enumSetOf.contains(s42Var)) {
            c82.l(str);
        }
    }

    public final ReactApplicationContext k() throws qv1 {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        throw new qv1();
    }

    public final ko8 m(Uri uri) throws qv1 {
        ReactApplicationContext reactApplicationContextK = k();
        gq6 gq6Var = new gq6(null);
        gq6Var.A = reactApplicationContextK;
        gq6Var.B = uri;
        return gq6Var.Q0() ? gq6Var : ko8.I0(k(), uri);
    }

    public final InputStream o(Uri uri) throws IOException {
        String path = uri.getPath();
        if (path == null) {
            p70.s("Required value was null.");
            return null;
        }
        InputStream inputStreamOpen = k().getAssets().open(path.substring(1));
        inputStreamOpen.getClass();
        return inputStreamOpen;
    }

    public final InputStream p(String str) throws FileNotFoundException {
        int identifier = k().getResources().getIdentifier(str, "raw", k().getPackageName());
        if (identifier == 0 && (identifier = k().getResources().getIdentifier(str, "drawable", k().getPackageName())) == 0) {
            throw new FileNotFoundException(dr0.j("No resource found with the name '", str, "'"));
        }
        InputStream inputStreamOpenRawResource = k().getResources().openRawResource(identifier);
        inputStreamOpenRawResource.getClass();
        return inputStreamOpenRawResource;
    }

    public final void r(ko8 ko8Var, File file, boolean z) throws IOException {
        if (ko8Var.F0()) {
            if (!file.isDirectory()) {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    c82.l("Couldn't create folder in output dir.");
                    return;
                }
            } else if (!file.exists() && !file.mkdirs()) {
                c82.l("Couldn't create folder in output dir.");
                return;
            }
            if (ko8Var.P0()) {
                for (ko8 ko8Var2 : ko8Var.U0()) {
                    ko8Var2.getClass();
                    r(ko8Var2, file, z);
                }
                if (z) {
                    return;
                }
                ko8Var.E0();
                return;
            }
            String strL0 = ko8Var.L0();
            if (strL0 != null) {
                File file2 = file.isDirectory() ? new File(file.getPath(), strL0) : new File(file.getPath());
                InputStream inputStreamOpenInputStream = k().getContentResolver().openInputStream(ko8Var.O0());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        rw2.a(inputStreamOpenInputStream, fileOutputStream);
                        fileOutputStream.close();
                        inputStreamOpenInputStream.close();
                        if (z) {
                            return;
                        }
                        ko8Var.E0();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        qj8.f(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            }
        }
    }
}
