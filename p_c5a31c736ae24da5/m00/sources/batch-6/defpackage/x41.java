package defpackage;

import android.os.Bundle;
import expo.modules.notifications.notifications.debug.DebugLogging;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class x41 implements Consumer {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ StringBuilder b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public /* synthetic */ x41(Bundle bundle, StringBuilder sb, int i, String str) {
        this.a = bundle;
        this.b = sb;
        this.c = i;
        this.d = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DebugLogging.a(this.a, this.b, this.c, this.d, (String) obj);
    }
}
