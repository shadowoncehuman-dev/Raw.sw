package expo.modules.constants;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import defpackage.dk6;
import defpackage.dr0;
import defpackage.e74;
import expo.modules.interfaces.constants.ConstantsInterface;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@dk6(clazz = ConstantsInterface.class)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/constants/ConstantsService;", "Lexpo/modules/interfaces/constants/ConstantsInterface;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "expo-constants_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ConstantsService implements ConstantsInterface {
    public final Context a;
    public final int b;
    public final String c;

    public ConstantsService(Context context) {
        context.getClass();
        this.a = context;
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        numValueOf = numValueOf.intValue() <= 0 ? null : numValueOf;
        this.b = numValueOf != null ? (int) (context.getResources().getDimensionPixelSize(numValueOf.intValue()) / (context.getResources().getDisplayMetrics().densityDpi / 160.0f)) : 0;
        this.c = dr0.e();
    }

    @Override // expo.modules.interfaces.constants.ConstantsInterface
    public final Map getConstants() {
        String strZ;
        Pair pair = new Pair("sessionId", this.c);
        Pair pair2 = new Pair("executionEnvironment", "bare");
        Pair pair3 = new Pair("statusBarHeight", Integer.valueOf(this.b));
        String str = Build.MODEL;
        str.getClass();
        Pair pair4 = new Pair("deviceName", str);
        Pair pair5 = new Pair("systemFonts", hl0.T(new String[]{"normal", "notoserif", "sans-serif", "sans-serif-light", "sans-serif-thin", "sans-serif-condensed", "sans-serif-medium", "serif", "Roboto", "monospace"}));
        String str2 = Build.VERSION.RELEASE;
        str2.getClass();
        Pair pair6 = new Pair("systemVersion", str2);
        try {
            InputStream inputStreamOpen = this.a.getAssets().open("app.config");
            try {
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, qf0.a), 8192);
                try {
                    strZ = e74.z(bufferedReader);
                    bufferedReader.close();
                    inputStreamOpen.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(inputStreamOpen, th3);
                    throw th4;
                }
            }
        } catch (FileNotFoundException unused) {
            strZ = null;
        } catch (Exception e) {
            Log.e("ConstantsService", "Error reading embedded app config", e);
            strZ = null;
        }
        return x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, new Pair("manifest", strZ), new Pair("platform", y14.R(new Pair("android", er1.x)))});
    }
}
