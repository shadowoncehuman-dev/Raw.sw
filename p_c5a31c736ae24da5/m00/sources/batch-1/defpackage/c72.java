package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.FileObserver;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.imagemanipulator.CropRect;
import expo.modules.imagemanipulator.FlipType;
import expo.modules.imagemanipulator.ImageManipulatorContext;
import expo.modules.imagemanipulator.ImageRef;
import expo.modules.imagemanipulator.ResizeOptions;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.screenorientation.enums.OrientationLock;
import expo.modules.updates.UpdatesModule;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c72 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ c72(int i) {
        this.x = i;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0429 */
    /* JADX WARN: Code duplicated, block: B:82:0x02d7 */
    public final Object invoke(Object obj) {
        long jLongValue;
        boolean z;
        Locale locale;
        String str;
        long length = 0;
        String str2 = null;
        int i = 1;
        int i2 = 0;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                FileSystemDownloadTask fileSystemDownloadTask = (FileSystemDownloadTask) objArr[0];
                fileSystemDownloadTask.A = true;
                qv5 qv5Var = fileSystemDownloadTask.z;
                if (qv5Var != null) {
                    qv5Var.cancel();
                }
                ol7 ol7Var = fileSystemDownloadTask.C;
                if (ol7Var != null) {
                    long length2 = ol7Var.length();
                    Long lValueOf = length2 > 0 ? Long.valueOf(length2) : null;
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = fileSystemDownloadTask.D;
                    }
                } else {
                    jLongValue = fileSystemDownloadTask.D;
                }
                return bv0.p("resumeData", String.valueOf(jLongValue));
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                FileSystemDownloadTask fileSystemDownloadTask2 = (FileSystemDownloadTask) objArr2[0];
                fileSystemDownloadTask2.A = false;
                fileSystemDownloadTask2.B = true;
                qv5 qv5Var2 = fileSystemDownloadTask2.z;
                if (qv5Var2 != null) {
                    qv5Var2.cancel();
                }
                return Unit.INSTANCE;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                FileSystemWatcher fileSystemWatcher = (FileSystemWatcher) objArr3[0];
                if (fileSystemWatcher.F == null) {
                    File file = fileSystemWatcher.A;
                    FileObserver r72Var = Build.VERSION.SDK_INT >= 29 ? new r72(file, fileSystemWatcher) : new s72(fileSystemWatcher, file.getPath());
                    r72Var.startWatching();
                    fileSystemWatcher.F = r72Var;
                }
                return Unit.INSTANCE;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                ((FileSystemWatcher) objArr4[0]).G0();
                return Unit.INSTANCE;
            case 4:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                return Integer.valueOf(((Bitmap) ((SharedRef) ((ImageRef) objArr5[0])).z).getWidth());
            case 5:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                return Integer.valueOf(((Bitmap) ((SharedRef) ((ImageRef) objArr6[0])).z).getHeight());
            case 6:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                ImageManipulatorContext imageManipulatorContext = (ImageManipulatorContext) objArr7[0];
                imageManipulatorContext.D0(new rr5((CropRect) objArr7[1]));
                return imageManipulatorContext;
            case 7:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                ImageManipulatorContext imageManipulatorContext2 = (ImageManipulatorContext) objArr8[0];
                t58 t58Var = imageManipulatorContext2.z;
                ((mc1) t58Var.A).i(null);
                t58Var.A = qj8.b((nv0) t58Var.y, new z7(11, null, t58Var));
                return imageManipulatorContext2;
            case 8:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                ImageManipulatorContext imageManipulatorContext3 = (ImageManipulatorContext) objArr9[0];
                imageManipulatorContext3.D0(new ax5((ResizeOptions) objArr9[1]));
                return imageManipulatorContext3;
            case 9:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                Object obj2 = objArr10[0];
                float fFloatValue = ((Number) objArr10[1]).floatValue();
                ImageManipulatorContext imageManipulatorContext4 = (ImageManipulatorContext) obj2;
                qb2 qb2Var = new qb2();
                qb2Var.x = fFloatValue;
                imageManipulatorContext4.D0(qb2Var);
                return imageManipulatorContext4;
            case 10:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                ImageManipulatorContext imageManipulatorContext5 = (ImageManipulatorContext) objArr11[0];
                imageManipulatorContext5.D0(new z98((FlipType) objArr11[1]));
                return imageManipulatorContext5;
            case 11:
                fb0 fb0Var = (fb0) obj;
                if (fb0Var.k() == 1) {
                    f51 f51VarH = fb0Var.h();
                    f51VarH.getClass();
                    String str3 = gb3.a;
                    if (gb3.j.containsKey(ye1.g((if4) f51VarH))) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                ((Object[]) obj).getClass();
                ArrayList arrayList = new ArrayList();
                sv3 sv3Var = sv3.b;
                LocaleList localeList = LocaleList.getDefault();
                sv3 sv3Var2 = new sv3(new tv3(localeList));
                int size = localeList.size();
                while (i2 < size) {
                    try {
                        Locale locale2 = sv3Var2.a.a.get(i2);
                        if (locale2 != null) {
                            DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale2);
                            Pair pair = new Pair("languageTag", locale2.toLanguageTag());
                            Pair pair2 = new Pair("regionCode", zv3.b(locale2));
                            Pair pair3 = new Pair("languageRegionCode", zv3.a(locale2));
                            Pair pair4 = new Pair("textDirection", TextUtils.getLayoutDirectionFromLocale(locale2) == i ? "rtl" : "ltr");
                            Pair pair5 = new Pair("languageCode", locale2.getLanguage());
                            String script = locale2.getScript();
                            if (script.length() == 0) {
                                script = str2;
                            }
                            Pair pair6 = new Pair("languageScriptCode", script);
                            Pair pair7 = new Pair("decimalSeparator", String.valueOf(decimalFormatSymbols.getDecimalSeparator()));
                            Pair pair8 = new Pair("digitGroupingSeparator", String.valueOf(decimalFormatSymbols.getGroupingSeparator()));
                            Pair pair9 = new Pair("measurementSystem", xv3.b(locale2));
                            String strB = zv3.b(locale2);
                            if (strB == null) {
                                locale = locale2;
                                str = null;
                            } else {
                                locale = locale2;
                                str = zv3.b.contains(strB) ? "fahrenheit" : "celsius";
                            }
                            arrayList.add(x14.W(x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("temperatureUnit", str)}), xv3.a(locale)));
                        }
                    } catch (Exception e) {
                        Log.w("expo-localization", "Failed to get locale for index " + i2, e);
                    }
                    i2++;
                    str2 = null;
                    i = 1;
                }
                return arrayList;
            case 13:
                return ((ew3) obj).b.invoke();
            case 14:
                return (fb0) obj;
            case 15:
                return (fb0) obj;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                hp6 hp6Var = (hp6) obj;
                hp6Var.getClass();
                String strConcat = "java/util/".concat("Spliterator");
                lb3 lb3Var = q95.b;
                hp6Var.c(strConcat, new lb3[]{lb3Var, lb3Var});
                return Unit.INSTANCE;
            case 17:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                int iIntValue = ((Number) objArr12[0]).intValue();
                OrientationLock.Companion.getClass();
                return Boolean.valueOf(py4.b(iIntValue));
            case 18:
                ((Object[]) obj).getClass();
                tn2.g = null;
                return Unit.INSTANCE;
            case 19:
                ((Object[]) obj).getClass();
                wu6.b = true;
                return Unit.INSTANCE;
            case 20:
                ((Object[]) obj).getClass();
                wu6.a = false;
                return Unit.INSTANCE;
            case 21:
                ((Object[]) obj).getClass();
                wu6.a = false;
                return Unit.INSTANCE;
            case 22:
                nf2 nf2Var = (nf2) obj;
                if (nf2Var != null) {
                    return Boolean.valueOf(!nf2Var.equals(uy6.y));
                }
                p70.s("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
                return null;
            case 23:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                return Unit.INSTANCE;
            case 24:
                ((Object[]) obj).getClass();
                return Unit.INSTANCE;
            case 25:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                UpdatesModule.UpdatesConfigurationOverrideParam updatesConfigurationOverrideParam = (UpdatesModule.UpdatesConfigurationOverrideParam) objArr14[0];
                eo7.k().h(updatesConfigurationOverrideParam != null ? updatesConfigurationOverrideParam.toUpdatesConfigurationOverride() : null);
                return Unit.INSTANCE;
            case 26:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                eo7.k().g((Map) objArr15[0]);
                return Unit.INSTANCE;
            case 27:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                long jLongValue2 = ((Number) objArr16[0]).longValue();
                gu7 gu7Var = gu7.a;
                gu7.c().p(jLongValue2);
                return Unit.INSTANCE;
            case 28:
                ((Object[]) obj).getClass();
                gu7 gu7Var2 = gu7.a;
                nc1 nc1VarC = gu7.c();
                nc1.b();
                File fileK = nc1VarC.k();
                pp6 pp6Var = (pp6) nc1VarC.C;
                ((SharedPreferences) nc1VarC.A).edit().putString("cacheDir", dr0.e()).apply();
                nc1VarC.C = new pp6(nc1VarC.k(), (hq3) nc1VarC.B, (oy6) nc1VarC.z);
                pp6Var.k();
                k82.K(fileK);
                oa0 oa0Var = oa0.a;
                Context context = (Context) ((WeakReference) nc1VarC.y).get();
                if (context != null) {
                    k82.K(new File(context.getCacheDir(), "ExpoVideoCacheVariants"));
                    return Unit.INSTANCE;
                }
                of7.o();
                return null;
            default:
                ((Object[]) obj).getClass();
                gu7 gu7Var3 = gu7.a;
                for (File file2 : new a92(new b82(gu7.c().k(), h82.x, null), true, new kj6(23))) {
                    file2.getClass();
                    length += file2.length();
                }
                return Long.valueOf(length);
        }
    }

    public /* synthetic */ c72(int i, Object obj) {
        this.x = i;
    }
}
