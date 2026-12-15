package com.swmansion.reanimated.css;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swmansion/reanimated/css/AlphaProperty;", "Lcom/swmansion/reanimated/css/CSSPropertyWriter;", "<init>", "()V", "setValue", "", "view", "Landroid/view/View;", "value", "", "get", "(Landroid/view/View;)Ljava/lang/Float;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class AlphaProperty extends CSSPropertyWriter {
    public static final AlphaProperty INSTANCE = new AlphaProperty();

    private AlphaProperty() {
        super("alpha");
    }

    @Override // android.util.Property
    public Float get(View view) {
        view.getClass();
        return Float.valueOf(view.getAlpha());
    }

    @Override // android.util.FloatProperty
    public void setValue(View view, float value) {
        view.getClass();
        if (view instanceof uu5) {
            ((uu5) view).setOpacityIfPossible(value);
        } else {
            view.setAlpha(value);
        }
    }
}
