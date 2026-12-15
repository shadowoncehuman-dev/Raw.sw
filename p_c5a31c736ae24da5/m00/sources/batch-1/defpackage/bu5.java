package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import com.facebook.react.views.textinput.ReactTextInputManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bu5 implements TextView.OnEditorActionListener {
    public final /* synthetic */ fo5 a;
    public final /* synthetic */ z97 b;

    public /* synthetic */ bu5(z97 z97Var, fo5 fo5Var) {
        this.a = fo5Var;
        this.b = z97Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        return ReactTextInputManager.b(this.a, this.b, textView, i, keyEvent);
    }
}
