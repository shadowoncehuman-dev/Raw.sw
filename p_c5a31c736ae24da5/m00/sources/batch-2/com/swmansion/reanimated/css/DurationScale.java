package com.swmansion.reanimated.css;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/reanimated/css/DurationScale;", "", "<init>", "()V", "effectiveScale", "", "context", "Landroid/content/Context;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DurationScale {
    public static final DurationScale INSTANCE = new DurationScale();

    private DurationScale() {
    }

    public final float effectiveScale(Context context) {
        context.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 26 || ja1.t()) {
            return i >= 33 ? o5.a() : Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        return 0.0f;
    }
}
