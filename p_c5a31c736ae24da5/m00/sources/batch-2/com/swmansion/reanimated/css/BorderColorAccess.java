package com.swmansion.reanimated.css;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/swmansion/reanimated/css/BorderColorAccess;", "Lcom/swmansion/reanimated/css/ColorAccess;", "<init>", "()V", "read", "", "view", "Landroid/view/View;", "(Landroid/view/View;)Ljava/lang/Integer;", "write", "", "color", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class BorderColorAccess implements ColorAccess {
    public static final BorderColorAccess INSTANCE = new BorderColorAccess();

    private BorderColorAccess() {
    }

    @Override // com.swmansion.reanimated.css.ColorAccess
    public Integer read(View view) {
        Integer num;
        view.getClass();
        Drawable background = view.getBackground();
        go0 go0Var = background instanceof go0 ? (go0) background : null;
        q30 q30Var = go0Var != null ? go0Var.C : null;
        if (q30Var == null) {
            return null;
        }
        Integer[] numArr = q30Var.f;
        return Integer.valueOf((numArr == null || (num = numArr[0]) == null) ? -16777216 : num.intValue());
    }

    @Override // com.swmansion.reanimated.css.ColorAccess
    public void write(View view, int color) {
        view.getClass();
        qx4.M(view, zx3.y, Integer.valueOf(color));
    }
}
