package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eh extends dh {
    @Override // defpackage.dh, defpackage.fh
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(g5.c(textView));
    }

    @Override // defpackage.fh
    public boolean b(TextView textView) {
        return g5.s(textView);
    }
}
