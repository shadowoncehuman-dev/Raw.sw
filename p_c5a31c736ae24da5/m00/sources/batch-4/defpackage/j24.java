package defpackage;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j24 {
    public final PathInterpolator a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public nv f;

    public j24(View view) {
        this.b = view;
        Context context = view.getContext();
        this.c = hm5.c0(context, R.attr.motionDurationMedium2, 300);
        this.d = hm5.c0(context, R.attr.motionDurationShort3, 150);
        this.e = hm5.c0(context, R.attr.motionDurationShort2, 100);
    }
}
