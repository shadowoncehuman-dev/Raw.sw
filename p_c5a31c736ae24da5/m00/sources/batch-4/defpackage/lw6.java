package defpackage;

import android.content.Context;
import com.google.android.material.appbar.MaterialToolbar;
import com.swmansion.rnscreens.gamma.stack.header.StackHeaderAppBarLayoutBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class lw6 extends oe {
    public static final /* synthetic */ int b0 = 0;

    public lw6(Context context) {
        super(context);
        iu0 iu0Var = new iu0(-1, -2);
        iu0Var.b(new StackHeaderAppBarLayoutBehavior());
        setLayoutParams(iu0Var);
        setLiftOnScroll(true);
        setFitsSystemWindows(true);
    }

    public abstract MaterialToolbar getToolbar();
}
