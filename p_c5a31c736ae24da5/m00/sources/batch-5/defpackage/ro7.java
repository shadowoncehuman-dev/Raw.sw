package defpackage;

import com.testranker.android.MainApplication;
import expo.modules.updates.UpdatesPackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ro7 implements pj {
    public final /* synthetic */ MainApplication a;

    public ro7(UpdatesPackage updatesPackage, MainApplication mainApplication) {
        this.a = mainApplication;
    }

    public final void a(MainApplication mainApplication) {
        try {
            Class.forName("androidx.test.espresso.Espresso");
            eo7.r(this.a, false);
            eo7.k().b();
        } catch (ClassNotFoundException unused) {
        }
    }
}
