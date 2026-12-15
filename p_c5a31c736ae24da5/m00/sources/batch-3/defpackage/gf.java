package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gf {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static sv3 b(Configuration configuration) {
        return sv3.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(sv3 sv3Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(sv3Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, sv3 sv3Var) {
        configuration.setLocales(LocaleList.forLanguageTags(sv3Var.a.a.toLanguageTags()));
    }
}
