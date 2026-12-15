package defpackage;

import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ly68;", "Lzy7;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class y68 extends zy7 {
    public final ViewGroup y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y68(uf2 uf2Var, ViewGroup viewGroup) {
        super(uf2Var, "Attempting to add fragment " + uf2Var + " to container " + viewGroup + " which is not a FragmentContainerView");
        uf2Var.getClass();
        this.y = viewGroup;
    }
}
