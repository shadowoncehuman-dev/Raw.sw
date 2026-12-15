package defpackage;

import android.icu.util.LocaleData;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.Trace;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lxv3;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-localization_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class xv3 extends hf4 {
    public pj2 a = new uk3(4);

    public static Map a(Locale locale) {
        try {
            return x14.U(new Pair[]{new Pair("currencyCode", Currency.getInstance(locale).getCurrencyCode()), new Pair("currencySymbol", Currency.getInstance(locale).getSymbol(locale)), new Pair("languageCurrencyCode", Currency.getInstance(locale).getCurrencyCode()), new Pair("languageCurrencySymbol", Currency.getInstance(locale).getSymbol(locale))});
        } catch (Exception unused) {
            return x14.U(new Pair[]{new Pair("currencyCode", null), new Pair("currencySymbol", null), new Pair("languageCurrencyCode", null), new Pair("languageCurrencySymbol", null)});
        }
    }

    public static String b(Locale locale) {
        if (Build.VERSION.SDK_INT >= 28) {
            LocaleData.MeasurementSystem measurementSystemI = l10.i(ULocale.forLocale(locale));
            if (t73.d(measurementSystemI, LocaleData.MeasurementSystem.SI)) {
                return "metric";
            }
            if (!t73.d(measurementSystemI, LocaleData.MeasurementSystem.UK)) {
                return t73.d(measurementSystemI, LocaleData.MeasurementSystem.US) ? "us" : "metric";
            }
        } else if (!u17.b0(zv3.b(locale), "uk", false)) {
            return gl0.w0(zv3.a, zv3.b(locale)) ? "us" : "metric";
        }
        return "uk";
    }

    public final mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", xv3.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            lf4Var.l = "ExpoLocalization";
            kd[] kdVarArr = new kd[0];
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var = (h56) linkedHashMap3.get(Object.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap3.put(Object.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("getLocales", new u47("getLocales", kdVarArr, h56Var, new c72(12, this)));
            kd[] kdVarArr2 = new kd[0];
            h56 h56Var3 = (h56) linkedHashMap3.get(Object.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Object.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Object.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap3.put(Object.class, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap.put("getCalendars", new u47("getCalendars", kdVarArr2, h56Var3, new c1(26, this)));
            lf4Var.b(new String[]{"onLocaleSettingsChanged", "onCalendarSettingsChanged"});
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new wv3(this, 1)));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new wv3(this, 2)));
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
