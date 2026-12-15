package defpackage;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nl7 {
    public static final ml7 a;
    public static final ml7 b;
    public static final ml7 c;
    public static final ml7 d;
    public static final ml7 e;

    static {
        ml7 ml7Var = new ml7();
        ml7Var.put("ca", "calendar");
        ml7Var.put("nu", "numbers");
        ml7Var.put("hc", "hours");
        ml7Var.put("co", "collation");
        ml7Var.put("kn", "colnumeric");
        ml7Var.put("kf", "colcasefirst");
        a = ml7Var;
        ml7 ml7Var2 = new ml7();
        ml7Var2.put("calendar", "ca");
        ml7Var2.put("numbers", "nu");
        ml7Var2.put("hours", "hc");
        ml7Var2.put("collation", "co");
        ml7Var2.put("colnumeric", "kn");
        ml7Var2.put("colcasefirst", "kf");
        b = ml7Var2;
        ml7 ml7Var3 = new ml7();
        ml7Var3.put("dictionary", "dict");
        ml7Var3.put("phonebook", "phonebk");
        ml7Var3.put("traditional", "trad");
        ml7Var3.put("gb2312han", "gb2312");
        c = ml7Var3;
        ml7 ml7Var4 = new ml7();
        ml7Var4.put("gregorian", "gregory");
        d = ml7Var4;
        ml7 ml7Var5 = new ml7();
        ml7Var5.put("traditional", "traditio");
        e = ml7Var5;
        ml7 ml7Var6 = new ml7();
        ml7Var6.put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
        ml7Var6.put("co", new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
        ml7Var6.put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
    }

    public static boolean a(String str, String str2, uv3 uv3Var) {
        uv3Var.a();
        ULocale uLocale = uv3Var.a;
        String[] availableNames = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            availableNames = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            availableNames = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            availableNames = NumberingSystem.getAvailableNames();
        }
        if (availableNames.length == 0) {
            return true;
        }
        return Arrays.asList(availableNames).contains(str2);
    }

    public static String b(String str) {
        ml7 ml7Var = c;
        return !ml7Var.containsKey(str) ? str : (String) ml7Var.get(str);
    }

    public static Object c(Object obj, String str) {
        if (str.equals("ca") && (obj instanceof String)) {
            String str2 = (String) obj;
            ml7 ml7Var = d;
            return !ml7Var.containsKey(str2) ? str2 : (String) ml7Var.get(str2);
        }
        if (str.equals("nu") && (obj instanceof String)) {
            String str3 = (String) obj;
            ml7 ml7Var2 = e;
            return !ml7Var2.containsKey(str3) ? str3 : (String) ml7Var2.get(str3);
        }
        if (str.equals("co") && (obj instanceof String)) {
            return b((String) obj);
        }
        if (str.equals("kn") && (obj instanceof String) && obj.equals("yes")) {
            return "true";
        }
        return ((str.equals("kn") || str.equals("kf")) && (obj instanceof String) && obj.equals("no")) ? "false" : obj;
    }
}
