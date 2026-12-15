package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.PersistableBundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.SetStringOptions;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ij0 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ lj0 y;

    public /* synthetic */ ij0(lj0 lj0Var, int i) {
        this.x = i;
        this.y = lj0Var;
    }

    public final Object invoke(Object obj) {
        String string;
        ClipData clipDataNewPlainText;
        int i = this.x;
        String strCoerceToHtmlText = null;
        lj0 lj0Var = this.y;
        boolean z = true;
        boolean z2 = false;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                GetStringOptions getStringOptions = (GetStringOptions) objArr[0];
                ClipData.Item itemA = lj0.a(lj0Var, lj0Var.b());
                int i2 = hj0.a[getStringOptions.getPreferredFormat().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        c82.b();
                        return null;
                    }
                    if (itemA != null) {
                        strCoerceToHtmlText = itemA.coerceToHtmlText(lj0Var.c());
                    }
                } else if (itemA != null) {
                    ReactApplicationContext reactApplicationContextC = lj0Var.c();
                    String str = mj0.a;
                    if (itemA.getText() != null || itemA.getHtmlText() == null) {
                        string = itemA.coerceToText(reactApplicationContextC).toString();
                    } else {
                        String htmlText = itemA.getHtmlText();
                        htmlText.getClass();
                        Spanned spannedFromHtml = Html.fromHtml(htmlText, 0);
                        spannedFromHtml.getClass();
                        char[] cArr = new char[spannedFromHtml.length()];
                        TextUtils.getChars(spannedFromHtml, 0, spannedFromHtml.length(), cArr, 0);
                        string = new String(cArr);
                    }
                    strCoerceToHtmlText = string;
                }
                return strCoerceToHtmlText == null ? "" : strCoerceToHtmlText;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj2 = objArr2[0];
                SetStringOptions setStringOptions = (SetStringOptions) objArr2[1];
                String str2 = (String) obj2;
                int i3 = hj0.a[setStringOptions.getInputFormat().ordinal()];
                if (i3 == 1) {
                    clipDataNewPlainText = ClipData.newPlainText(null, str2);
                } else {
                    if (i3 != 2) {
                        c82.b();
                        return null;
                    }
                    String str3 = mj0.a;
                    Spanned spannedFromHtml2 = Html.fromHtml(str2, 0);
                    spannedFromHtml2.getClass();
                    char[] cArr2 = new char[spannedFromHtml2.length()];
                    TextUtils.getChars(spannedFromHtml2, 0, spannedFromHtml2.length(), cArr2, 0);
                    clipDataNewPlainText = ClipData.newHtmlText(null, new String(cArr2), str2);
                }
                clipDataNewPlainText.getClass();
                boolean zIsSensitive = setStringOptions.isSensitive();
                String str4 = mj0.a;
                if (zIsSensitive) {
                    ClipDescription description = clipDataNewPlainText.getDescription();
                    PersistableBundle persistableBundle = new PersistableBundle();
                    persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                    description.setExtras(persistableBundle);
                }
                lj0Var.b().setPrimaryClip(clipDataNewPlainText);
                return Boolean.TRUE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((Object[]) obj).getClass();
                ClipDescription primaryClipDescription = lj0Var.b().getPrimaryClipDescription();
                if (primaryClipDescription != null) {
                    String str5 = mj0.a;
                    if (!primaryClipDescription.hasMimeType("text/plain") && !primaryClipDescription.hasMimeType("text/html")) {
                        z = false;
                    }
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            default:
                ((Object[]) obj).getClass();
                ClipDescription primaryClipDescription2 = lj0Var.b().getPrimaryClipDescription();
                return Boolean.valueOf(primaryClipDescription2 != null && primaryClipDescription2.hasMimeType("image/*"));
        }
    }
}
