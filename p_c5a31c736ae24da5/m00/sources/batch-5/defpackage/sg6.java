package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sg6 {
    public static WeakReference a;
    public static final Pattern b = Pattern.compile("^[0-9]+$");

    public static final void a(Activity activity) {
        WeakReference weakReference;
        ViewGroup viewGroup;
        activity.getClass();
        View viewFindViewById = activity.findViewById(R.id.textDisclaimerContainer);
        if (viewFindViewById == null || (weakReference = a) == null || (viewGroup = (ViewGroup) weakReference.get()) == null) {
            return;
        }
        viewGroup.removeView(viewFindViewById);
    }

    public static final String b(xf2 xf2Var) {
        xf2Var.getClass();
        SharedPreferences sharedPreferences = xf2Var.getSharedPreferences("com.truecaller.sdk.sharedPreference.VerificationClient", 0);
        String string = sharedPreferences.getString("verification_guid", null);
        if (string != null && string.length() != 0) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        sharedPreferences.edit().putString("verification_guid", string2).apply();
        return string2;
    }

    public static final void c(final Activity activity) {
        Window window;
        ViewGroup viewGroup;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        WeakReference weakReference = new WeakReference(window.getDecorView().findViewById(android.R.id.content));
        a = weakReference;
        ViewGroup viewGroup2 = (ViewGroup) weakReference.get();
        if ((viewGroup2 != null ? viewGroup2.findViewById(R.id.textDisclaimerContainer) : null) == null) {
            LayoutInflater layoutInflater = activity.getLayoutInflater();
            layoutInflater.getClass();
            View viewInflate = layoutInflater.inflate(R.layout.truesdk_privacy_policy_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.textDisclaimer);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.buttonDismiss);
            String string = activity.getString(R.string.sdk_disclaimer_text);
            string.getClass();
            final int i = 0;
            int iQ0 = m17.q0(string, "*", 0, false, 6);
            int iV0 = m17.v0(string, 0, 6, "*");
            SpannableString spannableString = new SpannableString(u17.f0(string, "*", ""));
            final int i2 = 1;
            spannableString.setSpan(new StyleSpan(1), iQ0, iV0 - 1, 0);
            textView.setText(spannableString);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: rg6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i;
                    Activity activity2 = activity;
                    switch (i3) {
                        case 0:
                            sg6.a(activity2);
                            break;
                        default:
                            activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(activity2.getString(R.string.sdk_disclaimer_url))));
                            break;
                    }
                }
            });
            textView.setOnClickListener(new View.OnClickListener() { // from class: rg6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    Activity activity2 = activity;
                    switch (i3) {
                        case 0:
                            sg6.a(activity2);
                            break;
                        default:
                            activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(activity2.getString(R.string.sdk_disclaimer_url))));
                            break;
                    }
                }
            });
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            viewInflate.setLayoutParams(layoutParams);
            WeakReference weakReference2 = a;
            if (weakReference2 == null || (viewGroup = (ViewGroup) weakReference2.get()) == null) {
                return;
            }
            viewGroup.addView(viewInflate);
        }
    }
}
