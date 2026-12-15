package expo.modules.kotlin.jni.fabric;

import expo.modules.notifications.service.NotificationsService;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0015\u0010\u0012J(\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\u0001H\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;", "", "", "tag", "", "x", "y", "", "setContentOriginImpl", "(IDD)V", "clearContentOriginImpl", "(I)V", "clearAllContentOriginsImpl", "()V", "stateWrapper", "styleWidth", "styleHeight", "updateStyleSizeImmediateImpl", "(Ljava/lang/Object;DD)V", "width", "height", "updateViewSizeImmediateImpl", "", "", "getStateProps", "(Ljava/lang/Object;)Ljava/util/Map;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NativeStatePropsGetter {
    private final native void clearAllContentOriginsImpl();

    private final native void clearContentOriginImpl(int tag);

    private final native void setContentOriginImpl(int tag, double x, double y);

    private final native void updateStyleSizeImmediateImpl(Object stateWrapper, double styleWidth, double styleHeight);

    private final native void updateViewSizeImmediateImpl(Object stateWrapper, double width, double height);

    public final native Map<String, Object> getStateProps(Object stateWrapper);
}
