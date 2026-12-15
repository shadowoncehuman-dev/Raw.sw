package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wz5 implements Serializable {
    public final Pattern x;

    public wz5(String str, int i) {
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.x = patternCompile;
    }

    public final n21 a(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.x.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new n21(matcher, charSequence);
        }
        return null;
    }

    public final boolean b(CharSequence charSequence) {
        charSequence.getClass();
        return this.x.matcher(charSequence).matches();
    }

    public final String toString() {
        String string = this.x.toString();
        string.getClass();
        return string;
    }

    public wz5(String str) {
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.x = patternCompile;
    }
}
