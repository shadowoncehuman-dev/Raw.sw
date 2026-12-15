package com.margelo.nitro.mmkv;

import com.facebook.jni.HybridData;
import com.margelo.nitro.core.HybridObject;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \f2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec;", "Lcom/margelo/nitro/core/HybridObject;", "<init>", "()V", "", "getBaseDirectory", "()Ljava/lang/String;", "getAppGroupDirectory", "toString", "Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec$CxxPart;", "createCxxPart", "()Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec$CxxPart;", "Companion", "CxxPart", "rv2", "react-native-mmkv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HybridMMKVPlatformContextSpec extends HybridObject {
    public static final rv2 Companion = new rv2();
    protected static final String TAG = "HybridMMKVPlatformContextSpec";

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0094 ¨\u0006\b"}, d2 = {"Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec$CxxPart;", "Lcom/margelo/nitro/core/HybridObject$CxxPart;", "javaPart", "Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec;", "<init>", "(Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec;)V", "initHybrid", "Lcom/facebook/jni/HybridData;", "react-native-mmkv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class CxxPart extends HybridObject.CxxPart {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CxxPart(HybridMMKVPlatformContextSpec hybridMMKVPlatformContextSpec) {
            super(hybridMMKVPlatformContextSpec);
            hybridMMKVPlatformContextSpec.getClass();
        }

        @Override // com.margelo.nitro.core.HybridObject.CxxPart
        public native HybridData initHybrid();
    }

    @Override // com.margelo.nitro.core.HybridObject
    public CxxPart createCxxPart() {
        return new CxxPart(this);
    }

    public abstract String getAppGroupDirectory();

    public abstract String getBaseDirectory();

    @Override // com.margelo.nitro.core.HybridObject
    public String toString() {
        return "[HybridObject MMKVPlatformContext]";
    }
}
