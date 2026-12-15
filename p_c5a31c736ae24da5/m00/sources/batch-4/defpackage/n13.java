package defpackage;

import android.os.Build;
import android.os.Trace;
import expo.modules.imagepicker.ImagePickerOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ln13;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-image-picker_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class n13 extends hf4 {
    public final g13 a = new g13(this);
    public xh b;
    public xh c;
    public xh d;
    public g25 e;
    public boolean f;

    public static final String[] a(n13 n13Var, boolean z) {
        if (Build.VERSION.SDK_INT >= 33) {
            return new String[0];
        }
        return (String[]) zk.c0(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", !z ? "android.permission.READ_EXTERNAL_STORAGE" : null}).toArray(new String[0]);
    }

    public static final void b(n13 n13Var, f13 f13Var, ImagePickerOptions imagePickerOptions) {
        if (f13Var instanceof e13) {
            n13Var.e = new g25(((e13) f13Var).a, imagePickerOptions);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0105 */
    /* JADX WARN: Code duplicated, block: B:8:0x0018 */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0111, code lost:
    
        if (r0 == r15) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.n13 r16, kotlin.jvm.functions.Function1 r17, expo.modules.imagepicker.ImagePickerOptions r18, tt0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.c(n13, kotlin.jvm.functions.Function1, expo.modules.imagepicker.ImagePickerOptions, tt0):java.lang.Object");
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Class cls;
        Class cls2;
        im j30Var;
        im imVar;
        Object z46Var3;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var4;
        Object z46Var5;
        Object z46Var6;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", n13.class);
        try {
            int i = 0;
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = lf4Var.f;
            ih7 ih7Var = lf4Var.a;
            lf4Var.l = "ExponentImagePicker";
            String str3 = "requestMediaLibraryPermissionsAsync";
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(Boolean.class), Boolean.FALSE));
            Class cls3 = Boolean.TYPE;
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.k), w03.N);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(cls3));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            linkedHashMap.put("requestMediaLibraryPermissionsAsync", new im(str3, new kd[]{kdVar}, new h13(this, 2), i));
            String str4 = "getMediaLibraryPermissionsAsync";
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(Boolean.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.k), w03.O);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(cls3));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            linkedHashMap.put("getMediaLibraryPermissionsAsync", new im(str4, new kd[]{kdVar2}, new h13(this, 3), i));
            String str5 = "requestCameraPermissionsAsync";
            boolean zEquals = cd5.class.equals(cd5.class);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Integer.TYPE;
            if (zEquals) {
                imVar = new im(str5, new kd[0], new h13(this, 0), i);
                cls2 = cls6;
                cls = cls5;
            } else {
                Map map3 = od.a;
                kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar3 == null) {
                    try {
                        z46Var3 = new lh7(q40.H(kz4.a(cd5.class, false, null)), w03.L);
                    } catch (Throwable th3) {
                        z46Var3 = new z46(th3);
                    }
                    if (z46Var3 instanceof z46) {
                        z46Var3 = null;
                    }
                    lh7 lh7VarG3 = (lh7) z46Var3;
                    if (lh7VarG3 == null) {
                        lh7VarG3 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar3 = new kd(lh7VarG3, ih7Var);
                }
                kd[] kdVarArr = {kdVar3};
                i13 i13Var = new i13(this, 0);
                if (Unit.class.equals(cls6)) {
                    cls = cls5;
                    cls2 = cls6;
                    j30Var = new j30(str5, kdVarArr, i13Var, false, 3);
                } else {
                    cls = cls5;
                    cls2 = cls6;
                    if (Unit.class.equals(cls3)) {
                        j30Var = new j30(str5, kdVarArr, i13Var, false, 0);
                    } else if (Unit.class.equals(cls)) {
                        j30Var = new j30(str5, kdVarArr, i13Var, false, 1);
                    } else if (Unit.class.equals(cls4)) {
                        j30Var = new j30(str5, kdVarArr, i13Var, false, 2);
                    } else {
                        j30Var = Unit.class.equals(String.class) ? new j30(str5, kdVarArr, i13Var, false, 4) : new im(str5, kdVarArr, i13Var, 1);
                    }
                }
                imVar = j30Var;
            }
            linkedHashMap.put("requestCameraPermissionsAsync", imVar);
            String str6 = "getCameraPermissionsAsync";
            if (cd5.class.equals(cd5.class)) {
                imVar2 = new im(str6, new kd[0], new h13(this, 1), 0);
                str2 = "getCameraPermissionsAsync";
            } else {
                Map map4 = od.a;
                kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar4 == null) {
                    try {
                        z46Var4 = new lh7(q40.H(kz4.a(cd5.class, false, null)), w03.M);
                    } catch (Throwable th4) {
                        z46Var4 = new z46(th4);
                    }
                    if (z46Var4 instanceof z46) {
                        z46Var4 = null;
                    }
                    lh7 lh7VarG4 = (lh7) z46Var4;
                    if (lh7VarG4 == null) {
                        lh7VarG4 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar4 = new kd(lh7VarG4, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar4};
                i13 i13Var2 = new i13(this, 1);
                if (Unit.class.equals(cls2)) {
                    str = "getCameraPermissionsAsync";
                    j30Var2 = new j30(str, kdVarArr2, i13Var2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "getCameraPermissionsAsync";
                    if (Unit.class.equals(cls3)) {
                        j30Var2 = new j30(str, kdVarArr2, i13Var2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, i13Var2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, i13Var2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(String.class)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, i13Var2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, i13Var2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar2);
            em emVarA = lf4Var.a("launchCameraAsync");
            String str7 = emVarA.a;
            ih7 ih7Var2 = emVarA.b;
            Map map5 = od.a;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(ImagePickerOptions.class), Boolean.FALSE));
            if (kdVar5 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.a(ImagePickerOptions.class, false, o13.a)), w03.P);
                } catch (Throwable th5) {
                    z46Var5 = new z46(th5);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(ImagePickerOptions.class));
                }
                kdVar5 = new kd(lh7VarG5, ih7Var2);
            }
            emVarA.c = new f47(str7, new kd[]{kdVar5}, new j13(null, this));
            em emVarA2 = lf4Var.a("launchImageLibraryAsync");
            String str8 = emVarA2.a;
            ih7 ih7Var3 = emVarA2.b;
            Map map6 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(ImagePickerOptions.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(ImagePickerOptions.class, false, o13.a)), w03.Q);
                } catch (Throwable th6) {
                    z46Var6 = new z46(th6);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(ImagePickerOptions.class));
                }
                kdVar6 = new kd(lh7VarG6, ih7Var3);
            }
            emVarA2.c = new f47(str8, new kd[]{kdVar6}, new vl(4, null, this));
            em emVarA3 = lf4Var.a("getPendingResultAsync");
            emVarA3.c = new f47(emVarA3.a, new kd[0], new n31((rt0) null, this));
            lf4Var.o = new xl(9, null, this);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th7) {
            Trace.endSection();
            throw th7;
        }
    }
}
