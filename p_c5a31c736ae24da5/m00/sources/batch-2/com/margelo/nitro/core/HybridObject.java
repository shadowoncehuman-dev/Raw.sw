package com.margelo.nitro.core;

import com.facebook.jni.HybridData;
import defpackage.dr0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0017J\b\u0010\n\u001a\u00020\u000bH\u0017J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\rH\u0003R\u0014\u0010\u0004\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/margelo/nitro/core/HybridObject;", "", "<init>", "()V", "memorySize", "", "getMemorySize", "()J", "dispose", "", "toString", "", "createCxxPart", "Lcom/margelo/nitro/core/HybridObject$CxxPart;", "cxxPart", "getCxxPart", "CxxPart", "react-native-nitro-modules_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HybridObject {
    private CxxPart cxxPart;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\t\u0010\f\u001a\u00020\tH\u0095 R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/margelo/nitro/core/HybridObject$CxxPart;", "", "javaPart", "Lcom/margelo/nitro/core/HybridObject;", "<init>", "(Lcom/margelo/nitro/core/HybridObject;)V", "getJavaPart", "()Lcom/margelo/nitro/core/HybridObject;", "mHybridData", "Lcom/facebook/jni/HybridData;", "destroy", "", "initHybrid", "react-native-nitro-modules_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class CxxPart {
        private final HybridObject javaPart;
        private HybridData mHybridData;

        public CxxPart(HybridObject hybridObject) {
            hybridObject.getClass();
            this.javaPart = hybridObject;
            this.mHybridData = initHybrid();
        }

        public final void destroy() {
            this.mHybridData.resetNative();
        }

        public final HybridObject getJavaPart() {
            return this.javaPart;
        }

        @g22
        public native HybridData initHybrid();
    }

    private final CxxPart getCxxPart() {
        synchronized (this) {
            CxxPart cxxPart = this.cxxPart;
            if (cxxPart != null) {
                return cxxPart;
            }
            CxxPart cxxPartCreateCxxPart = createCxxPart();
            this.cxxPart = cxxPartCreateCxxPart;
            return cxxPartCreateCxxPart;
        }
    }

    public CxxPart createCxxPart() {
        return new CxxPart(this);
    }

    public void dispose() {
        synchronized (this) {
            try {
                CxxPart cxxPart = this.cxxPart;
                if (cxxPart != null) {
                    cxxPart.destroy();
                }
                this.cxxPart = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getMemorySize() {
        return 0L;
    }

    public String toString() {
        return dr0.j("[HybridObject ", iz5.a.b(getClass()).j(), "]");
    }
}
