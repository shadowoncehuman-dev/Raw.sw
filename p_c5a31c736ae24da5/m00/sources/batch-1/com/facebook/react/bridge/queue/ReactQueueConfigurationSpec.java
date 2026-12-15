package com.facebook.react.bridge.queue;

import com.facebook.imageutils.JfifUtil;
import defpackage.a66;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0002\n\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec;", "", "nativeModulesQueueThreadSpec", "Lcom/facebook/react/bridge/queue/MessageQueueThreadSpec;", "jSQueueThreadSpec", "<init>", "(Lcom/facebook/react/bridge/queue/MessageQueueThreadSpec;Lcom/facebook/react/bridge/queue/MessageQueueThreadSpec;)V", "getNativeModulesQueueThreadSpec", "()Lcom/facebook/react/bridge/queue/MessageQueueThreadSpec;", "getJSQueueThreadSpec", "Builder", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ReactQueueConfigurationSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MessageQueueThreadSpec jSQueueThreadSpec;
    private final MessageQueueThreadSpec nativeModulesQueueThreadSpec;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec$Builder;", "", "<init>", "()V", "nativeModulesQueueSpec", "Lcom/facebook/react/bridge/queue/MessageQueueThreadSpec;", "jsQueueSpec", "setNativeModulesQueueThreadSpec", "spec", "setJSQueueThreadSpec", "build", "Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec;", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class Builder {
        private MessageQueueThreadSpec jsQueueSpec;
        private MessageQueueThreadSpec nativeModulesQueueSpec;

        public final ReactQueueConfigurationSpec build() {
            MessageQueueThreadSpec messageQueueThreadSpec = this.nativeModulesQueueSpec;
            if (messageQueueThreadSpec == null) {
                a66.m("Required value was null.");
                return null;
            }
            MessageQueueThreadSpec messageQueueThreadSpec2 = this.jsQueueSpec;
            if (messageQueueThreadSpec2 != null) {
                return new ReactQueueConfigurationSpec(messageQueueThreadSpec, messageQueueThreadSpec2);
            }
            a66.m("Required value was null.");
            return null;
        }

        public final Builder setJSQueueThreadSpec(MessageQueueThreadSpec spec) {
            if (this.jsQueueSpec == null) {
                this.jsQueueSpec = spec;
                return this;
            }
            a66.m("Setting JS queue multiple times!");
            return null;
        }

        public final Builder setNativeModulesQueueThreadSpec(MessageQueueThreadSpec spec) {
            if (this.nativeModulesQueueSpec == null) {
                this.nativeModulesQueueSpec = spec;
                return this;
            }
            a66.m("Setting native modules queue spec multiple times!");
            return null;
        }
    }

    public ReactQueueConfigurationSpec(MessageQueueThreadSpec messageQueueThreadSpec, MessageQueueThreadSpec messageQueueThreadSpec2) {
        messageQueueThreadSpec.getClass();
        messageQueueThreadSpec2.getClass();
        this.nativeModulesQueueThreadSpec = messageQueueThreadSpec;
        this.jSQueueThreadSpec = messageQueueThreadSpec2;
    }

    public static final ReactQueueConfigurationSpec createDefault() {
        return INSTANCE.createDefault();
    }

    public final MessageQueueThreadSpec getJSQueueThreadSpec() {
        return this.jSQueueThreadSpec;
    }

    public final MessageQueueThreadSpec getNativeModulesQueueThreadSpec() {
        return this.nativeModulesQueueThreadSpec;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec$Companion;", "", "<init>", "()V", "builder", "Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec$Builder;", "createDefault", "Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec;", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }

        public final ReactQueueConfigurationSpec createDefault() {
            MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.INSTANCE;
            return new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("native_modules"), companion.newBackgroundThreadSpec("js"));
        }

        private Companion() {
        }
    }
}
