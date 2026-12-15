package com.razorpay;

import defpackage.d37;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0005\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\b\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/razorpay/LifecycleContext;", "", "contextTemplate", "", "(Ljava/lang/String;ILjava/lang/String;)V", "format", "tokenName", "value", "getTemplate", "REDIRECTING_TO_APP", "REDIRECTING_USING_SCHEME", "Companion", "core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum LifecycleContext {
    REDIRECTING_TO_APP("Redirecting to {package_name} app."),
    REDIRECTING_USING_SCHEME("Redirecting using {scheme} scheme.");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String contextTemplate;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LifecycleContext.values().length];
            iArr[LifecycleContext.REDIRECTING_TO_APP.ordinal()] = 1;
            iArr[LifecycleContext.REDIRECTING_USING_SCHEME.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    LifecycleContext(String str) {
        this.contextTemplate = str;
    }

    public static final String redirectingToApp(String str) {
        return INSTANCE.redirectingToApp(str);
    }

    public static final String redirectingUsingScheme(String str) {
        return INSTANCE.redirectingUsingScheme(str);
    }

    public final String format(String value) {
        if (value == null) {
            value = "null";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return u17.f0(this.contextTemplate, "{package_name}", value);
        }
        if (i == 2) {
            return u17.f0(this.contextTemplate, "{scheme}", value);
        }
        c82.b();
        return null;
    }

    /* JADX INFO: renamed from: getTemplate, reason: from getter */
    public final String getContextTemplate() {
        return this.contextTemplate;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\b"}, d2 = {"Lcom/razorpay/LifecycleContext$Companion;", "", "()V", "redirectingToApp", "", "packageName", "redirectingUsingScheme", "scheme", "core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String redirectingToApp(String packageName) {
            return LifecycleContext.REDIRECTING_TO_APP.format("package_name", packageName);
        }

        public final String redirectingUsingScheme(String scheme) {
            return LifecycleContext.REDIRECTING_USING_SCHEME.format("scheme", scheme);
        }

        private Companion() {
        }
    }

    public final String format(String tokenName, String value) {
        tokenName.getClass();
        if (value == null) {
            value = "null";
        }
        return u17.f0(this.contextTemplate, d37.i('}', "{", tokenName), value);
    }
}
