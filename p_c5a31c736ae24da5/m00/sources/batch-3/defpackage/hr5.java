package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class hr5 extends hm5 {
    public final /* synthetic */ int e;

    public /* synthetic */ hr5(int i) {
        this.e = i;
    }

    public boolean cxxNativeAnimatedEnabled() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.cxxNativeAnimatedEnabled();
        }
    }

    public boolean enableAccessibilityOrder() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.enableAccessibilityOrder();
        }
    }

    public boolean enableImperativeEvents() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.enableImperativeEvents();
        }
    }

    public boolean enableIntersectionObserverByDefault() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.enableIntersectionObserverByDefault();
        }
    }

    public boolean enableSwiftUIBasedFilters() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.enableSwiftUIBasedFilters();
        }
    }

    public boolean fuseboxFrameRecordingEnabled() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.fuseboxFrameRecordingEnabled();
        }
    }

    public boolean fuseboxWebSocketEventsEnabled() {
        switch (this.e) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return super.fuseboxWebSocketEventsEnabled();
        }
    }

    public final boolean useNativeViewConfigsInBridgelessMode() {
        switch (this.e) {
        }
        return true;
    }

    public final boolean useTurboModuleInterop() {
        switch (this.e) {
        }
        return true;
    }
}
