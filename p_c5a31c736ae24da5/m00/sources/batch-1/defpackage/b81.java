package defpackage;

import android.util.TypedValue;
import android.view.View;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b81 implements View.OnClickListener {
    public final /* synthetic */ int x;

    public /* synthetic */ b81(int i) {
        this.x = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                throw null;
            case 1:
                throw null;
            case 2:
                return;
            default:
                TypedValue typedValue = hj5.B0;
                return;
        }
    }

    public /* synthetic */ b81(nf nfVar, int i) {
        this.x = i;
    }

    private final void a(View view) {
    }
}
