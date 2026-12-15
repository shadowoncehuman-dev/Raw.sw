package defpackage;

import android.content.Context;
import android.view.View;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.views.textinput.ReactTextInputManager;
import expo.modules.video.VideoView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class au5 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ au5(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ReactTextInputManager.a((z97) obj2, (fo5) obj, view, z);
                break;
            default:
                VideoView.e((VideoView) obj2, (Context) obj, view, z);
                break;
        }
    }
}
