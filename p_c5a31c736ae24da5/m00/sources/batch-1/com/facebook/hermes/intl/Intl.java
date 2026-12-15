package com.facebook.hermes.intl;

import android.icu.lang.UCharacter;
import defpackage.ak4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Intl {
    public static List<String> getCanonicalLocales(List<String> list) throws t93 {
        if (list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str == null) {
                throw new t93("Incorrect locale information provided");
            }
            if (str.isEmpty()) {
                throw new t93("Incorrect locale information provided");
            }
            uv3 uv3VarH = qx4.h(str);
            uv3VarH.a();
            String languageTag = uv3VarH.a.toLanguageTag();
            if (!languageTag.isEmpty() && !arrayList.contains(languageTag)) {
                arrayList.add(languageTag);
            }
        }
        return arrayList;
    }

    public static String toLocaleLowerCase(List<String> list, String str) {
        uv3 uv3Var = (uv3) ak4.e((String[]) list.toArray(new String[list.size()])).x;
        uv3Var.a();
        return UCharacter.toLowerCase(uv3Var.a, str);
    }

    public static String toLocaleUpperCase(List<String> list, String str) {
        uv3 uv3Var = (uv3) ak4.e((String[]) list.toArray(new String[list.size()])).x;
        uv3Var.a();
        return UCharacter.toUpperCase(uv3Var.a, str);
    }
}
