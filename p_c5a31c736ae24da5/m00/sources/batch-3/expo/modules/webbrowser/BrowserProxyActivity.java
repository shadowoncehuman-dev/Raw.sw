package expo.modules.webbrowser;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class BrowserProxyActivity extends Activity {
    public static WeakReference z = new WeakReference(null);
    public boolean x;
    public boolean y;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("expo.modules.webbrowser.EXTRA_URL");
        Intent intent = Build.VERSION.SDK_INT >= 33 ? (Intent) o5.B(getIntent()) : (Intent) getIntent().getParcelableExtra("expo.modules.webbrowser.EXTRA_CUSTOM_TABS_INTENT_DATA");
        if (stringExtra == null || intent == null) {
            finish();
            return;
        }
        Intent intent2 = (Intent) new wn4().a().y;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        String str = intent.getPackage();
        if (str != null) {
            intent2.setPackage(str);
        }
        intent2.setData(Uri.parse(stringExtra));
        startActivity(intent2, null);
        z = new WeakReference(this);
        this.x = true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.y = true;
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onRestoreInstanceState(bundle);
        this.x = bundle.getBoolean("hasLaunchedCustomTab", false);
        this.y = bundle.getBoolean("wasPaused", false);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.x && this.y) {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(603979776);
                startActivity(launchIntentForPackage);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("hasLaunchedCustomTab", this.x);
        bundle.putBoolean("wasPaused", this.y);
    }
}
