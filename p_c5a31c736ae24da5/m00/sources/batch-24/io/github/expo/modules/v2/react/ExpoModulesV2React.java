package io.github.expo.modules.v2.react;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.core.ExpoModulesV2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lio/github/expo/modules/v2/react/ExpoModulesV2React;", "", "<init>", "()V", "ensureLoaded", "", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ExpoModulesV2React {
    public static final ExpoModulesV2React INSTANCE = new ExpoModulesV2React();

    private ExpoModulesV2React() {
    }

    public final void ensureLoaded() {
        ExpoModulesV2.INSTANCE.load();
    }
}
