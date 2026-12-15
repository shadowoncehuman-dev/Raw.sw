package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class du5 implements TextWatcher {
    public String A;
    public final fo5 x;
    public final EventDispatcher y;
    public final int z;

    public du5(z97 z97Var, fo5 fo5Var) {
        z97Var.getClass();
        this.x = fo5Var;
        this.y = t73.n(z97Var);
        this.z = t73.r(z97Var);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        editable.getClass();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        charSequence.getClass();
        this.A = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        charSequence.getClass();
        fo5 fo5Var = this.x;
        if (fo5Var.getDisableTextDiffing$ReactAndroid()) {
            return;
        }
        if (i3 == 0 && i2 == 0) {
            return;
        }
        String strSubstring = charSequence.toString().substring(i, i + i3);
        String str = this.A;
        if (str == null) {
            a66.m("Required value was null.");
            return;
        }
        String strSubstring2 = str.substring(i, i + i2);
        if (i3 == i2 && strSubstring.equals(strSubstring2)) {
            return;
        }
        zz6 stateWrapper = fo5Var.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            int i4 = fo5Var.I + 1;
            fo5Var.I = i4;
            writableNativeMap.putInt("mostRecentEventCount", i4);
            writableNativeMap.putInt("opaqueCacheId", fo5Var.getId());
            stateWrapper.updateState(writableNativeMap);
        }
        EventDispatcher eventDispatcher = this.y;
        if (eventDispatcher != null) {
            int id = fo5Var.getId();
            String string = charSequence.toString();
            int i5 = fo5Var.I + 1;
            fo5Var.I = i5;
            eventDispatcher.e(new xt5(this.z, id, string, i5, fo5Var.getSelectionStart(), fo5Var.getSelectionEnd()));
        }
    }
}
