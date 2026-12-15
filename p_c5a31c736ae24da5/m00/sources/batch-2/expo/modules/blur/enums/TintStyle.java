package expo.modules.blur.enums;

import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006#"}, d2 = {"Lexpo/modules/blur/enums/TintStyle;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "EXTRA_LIGHT", "LIGHT", "DARK", "REGULAR", "PROMINENT", "SYSTEM_ULTRA_THIN_MATERIAL", "SYSTEM_THIN_MATERIAL", "SYSTEM_MATERIAL", "SYSTEM_THICK_MATERIAL", "SYSTEM_CHROME_MATERIAL", "SYSTEM_ULTRA_THIN_MATERIAL_LIGHT", "SYSTEM_THICK_MATERIAL_LIGHT", "SYSTEM_THIN_MATERIAL_LIGHT", "SYSTEM_MATERIAL_LIGHT", "SYSTEM_CHROME_MATERIAL_LIGHT", "SYSTEM_ULTRA_THIN_MATERIAL_DARK", "SYSTEM_THIN_MATERIAL_DARK", "SYSTEM_MATERIAL_DARK", "SYSTEM_THICK_MATERIAL_DARK", "SYSTEM_CHROME_MATERIAL_DARK", "toBlurEffect", "", "blurRadius", "", "toColorInt", "expo-blur_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TintStyle implements Enumerable {
    DEFAULT("default"),
    EXTRA_LIGHT("extraLight"),
    LIGHT("light"),
    DARK("dark"),
    REGULAR("regular"),
    PROMINENT("prominent"),
    SYSTEM_ULTRA_THIN_MATERIAL("systemUltraThinMaterial"),
    SYSTEM_THIN_MATERIAL("systemThinMaterial"),
    SYSTEM_MATERIAL("systemMaterial"),
    SYSTEM_THICK_MATERIAL("systemThickMaterial"),
    SYSTEM_CHROME_MATERIAL("systemChromeMaterial"),
    SYSTEM_ULTRA_THIN_MATERIAL_LIGHT("systemUltraThinMaterialLight"),
    SYSTEM_THICK_MATERIAL_LIGHT("systemThickMaterialLight"),
    SYSTEM_THIN_MATERIAL_LIGHT("systemThinMaterialLight"),
    SYSTEM_MATERIAL_LIGHT("systemMaterialLight"),
    SYSTEM_CHROME_MATERIAL_LIGHT("systemChromeMaterialLight"),
    SYSTEM_ULTRA_THIN_MATERIAL_DARK("systemUltraThinMaterialDark"),
    SYSTEM_THIN_MATERIAL_DARK("systemThinMaterialDark"),
    SYSTEM_MATERIAL_DARK("systemMaterialDark"),
    SYSTEM_THICK_MATERIAL_DARK("systemThickMaterialDark"),
    SYSTEM_CHROME_MATERIAL_DARK("systemChromeMaterialDark");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    TintStyle(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private final int toColorInt(float blurRadius) {
        float f = blurRadius / 100.0f;
        int i = ub7.a[ordinal()];
        if (i == 2) {
            return (((int) (((double) (255.0f * f)) * 0.78d)) << 24) + 16382457;
        }
        if (i == 9) {
            return (((int) (((double) (255.0f * f)) * 0.69d)) << 24) + 1644825;
        }
        switch (i) {
            case 11:
                return (((int) (((double) (255.0f * f)) * 0.82d)) << 24) + 11776947;
            case 12:
                return (((int) (((double) (255.0f * f)) * 0.44d)) << 24) + 12566463;
            case 13:
                return (((int) (((double) (255.0f * f)) * 0.97d)) << 24) + 10066329;
            case 14:
                return (((int) (((double) (255.0f * f)) * 0.75d)) << 24) + 16777215;
            case 15:
                return (((int) (((double) (255.0f * f)) * 0.97d)) << 24) + 16777215;
            case 16:
                return (((int) (((double) (255.0f * f)) * 0.9d)) << 24) + 2434341;
            case 17:
                return (((int) (((double) (255.0f * f)) * 0.78d)) << 24) + 13092807;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                return (((int) (((double) (255.0f * f)) * 0.7d)) << 24) + 2434341;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                return (((int) (((double) (255.0f * f)) * 0.55d)) << 24) + 2434341;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                return ((int) (((double) (255.0f * f)) * 0.75d)) << 24;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                return (((int) (((double) (255.0f * f)) * 0.97d)) << 24) + 13092807;
            default:
                return (((int) (((double) (255.0f * f)) * 0.44d)) << 24) + 16777215;
        }
    }

    public final String getValue() {
        return this.value;
    }

    public final int toBlurEffect(float blurRadius) {
        switch (ub7.a[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return LIGHT.toColorInt(blurRadius);
            case 6:
            case 7:
            case 8:
                return DEFAULT.toColorInt(blurRadius);
            case 9:
            case 10:
                return DARK.toColorInt(blurRadius);
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                return toColorInt(blurRadius);
            default:
                c82.b();
                return 0;
        }
    }
}
