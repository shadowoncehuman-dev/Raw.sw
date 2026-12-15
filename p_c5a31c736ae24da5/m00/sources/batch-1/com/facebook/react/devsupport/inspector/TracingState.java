package com.facebook.react.devsupport.inspector;

import com.facebook.imageutils.JfifUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/react/devsupport/inspector/TracingState;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "ENABLED_IN_BACKGROUND_MODE", "ENABLED_IN_CDP_MODE", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public enum TracingState {
    DISABLED,
    ENABLED_IN_BACKGROUND_MODE,
    ENABLED_IN_CDP_MODE;

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
