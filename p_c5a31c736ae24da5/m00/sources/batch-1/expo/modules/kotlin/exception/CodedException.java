package expo.modules.kotlin.exception;

import com.facebook.imageutils.JfifUtil;
import io.github.expo.modules.v2.JavaScriptThrowable;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u0000 \b2\u00020\u0001:\u0001\tR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0011\u0010\u0007\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lexpo/modules/kotlin/exception/CodedException;", "Lio/github/expo/modules/v2/JavaScriptThrowable;", "", "providedCode", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "code", "Companion", "nk0", "expo-modules-core_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public class CodedException extends JavaScriptThrowable {
    public static final nk0 Companion = new nk0();
    private String providedCode;

    public CodedException(String str, String str2, Throwable th) {
        super(str2, th);
        this.providedCode = str;
    }

    public final String getCode() {
        String str = this.providedCode;
        if (str != null) {
            return str;
        }
        nk0 nk0Var = Companion;
        Class<?> cls = getClass();
        nk0Var.getClass();
        String simpleName = cls.getSimpleName();
        Pattern patternCompile = Pattern.compile("(Exception)$");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(simpleName).replaceAll("");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("(.)([A-Z])");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("$1_$2");
        strReplaceAll2.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String upperCase = strReplaceAll2.toUpperCase(locale);
        upperCase.getClass();
        return "ERR_".concat(upperCase);
    }
}
