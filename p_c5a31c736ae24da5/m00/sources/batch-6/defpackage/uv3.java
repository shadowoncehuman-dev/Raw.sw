package defpackage;

import android.icu.util.ULocale;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uv3 {
    public ULocale a;
    public ULocale.Builder b = null;
    public boolean c = false;

    public uv3(ULocale uLocale) {
        this.a = uLocale;
    }

    public final void a() throws t93 {
        if (this.c) {
            try {
                this.a = this.b.build();
                this.c = false;
            } catch (RuntimeException e) {
                throw new t93(e.getMessage());
            }
        }
    }

    public final HashMap b() throws t93 {
        a();
        HashMap map = new HashMap();
        Iterator<String> keywords = this.a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                ml7 ml7Var = nl7.b;
                map.put(ml7Var.containsKey(next) ? (String) ml7Var.get(next) : next, this.a.getKeywordValue(next));
            }
        }
        return map;
    }

    public final void c(String str, ArrayList arrayList) throws t93 {
        a();
        if (this.b == null) {
            this.b = new ULocale.Builder().setLocale(this.a);
        }
        try {
            this.b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.c = true;
        } catch (RuntimeException e) {
            throw new t93(e.getMessage());
        }
    }
}
