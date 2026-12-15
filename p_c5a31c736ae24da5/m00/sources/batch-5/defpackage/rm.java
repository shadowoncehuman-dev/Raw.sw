package defpackage;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.reactnativecommunity.asyncstorage.AsyncStorageModule;
import com.reactnativecommunity.netinfo.NetInfoModule;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.reactnativecommunity.webview.RNCWebViewModule;
import fr.greweb.reactnativeviewshot.RNViewShotModule;
import io.sentry.react.RNSentryModule;
import io.sentry.react.RNSentryOnDrawReporterManager;
import io.sentry.react.j;
import io.sentry.react.replay.RNSentryReplayMaskManager;
import io.sentry.react.replay.RNSentryReplayUnmaskManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rm extends oy {
    public final /* synthetic */ int a;

    public /* synthetic */ rm(int i) {
        this.a = i;
    }

    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 3:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new RNViewShotModule(reactApplicationContext));
                return arrayList;
            default:
                return super.createNativeModules(reactApplicationContext);
        }
    }

    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_LIST;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
            case 3:
            default:
                return super.createViewManagers(reactApplicationContext);
            case 2:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new RNCWebViewManager());
                return arrayList;
            case 4:
                Object[] objArr = {new RNSentryOnDrawReporterManager(reactApplicationContext), new RNSentryReplayMaskManager(), new RNSentryReplayUnmaskManager()};
                ArrayList arrayList2 = new ArrayList(3);
                for (int i = 0; i < 3; i++) {
                    Object obj = objArr[i];
                    Objects.requireNonNull(obj);
                    arrayList2.add(obj);
                }
                return Collections.unmodifiableList(arrayList2);
        }
    }

    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 0:
                str.getClass();
                if (str.equals("RNCAsyncStorage")) {
                    return new AsyncStorageModule(reactApplicationContext);
                }
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (str.equals("RNCNetInfo")) {
                    return new NetInfoModule(reactApplicationContext);
                }
                return null;
            case 2:
                if (str.equals("RNCWebViewModule")) {
                    return new RNCWebViewModule(reactApplicationContext);
                }
                return null;
            case 3:
                if (str.equals("RNViewShot")) {
                    return new RNViewShotModule(reactApplicationContext);
                }
                return null;
            default:
                if ("RNSentry".equals(str)) {
                    return new RNSentryModule(reactApplicationContext);
                }
                if ("RNSentryReplayMask".equals(str)) {
                    return new RNSentryReplayMaskManager();
                }
                if ("RNSentryReplayUnmask".equals(str)) {
                    return new RNSentryReplayUnmaskManager();
                }
                return null;
        }
    }

    public final jq5 getReactModuleInfoProvider() {
        switch (this.a) {
            case 0:
                try {
                    return (jq5) Class.forName("com.reactnativecommunity.asyncstorage.AsyncStoragePackage$$ReactModuleInfoProvider").newInstance();
                } catch (ClassNotFoundException unused) {
                    return new qm();
                } catch (IllegalAccessException | InstantiationException e) {
                    a66.h("No ReactModuleInfoProvider for com.reactnativecommunity.asyncstorage.AsyncStoragePackage$$ReactModuleInfoProvider", e);
                    return null;
                }
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new v41(2);
            case 2:
                return new v41(5);
            case 3:
                return new v41(8);
            default:
                return new j();
        }
    }
}
