package io.github.expo.kolibri;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.Reference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"nativePointerOf", "", "obj", "Lio/github/expo/kolibri/NativeObject;", "hasJvmReachabilityFence", "", "reachabilityFenceOf", "", "runtime"}, k = BinaryTag.INT, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class NativeObjectKt {
    private static final boolean hasJvmReachabilityFence;

    static {
        boolean z;
        try {
            Reference.class.getDeclaredMethod("reachabilityFence", Object.class);
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        hasJvmReachabilityFence = z;
    }

    public static final long nativePointerOf(NativeObject nativeObject) {
        if (nativeObject != null) {
            return nativeObject.nativePointer;
        }
        return 0L;
    }

    public static final void reachabilityFenceOf(NativeObject nativeObject) {
        if (hasJvmReachabilityFence) {
            JvmReachabilityFence.INSTANCE.fence(nativeObject);
        } else if (nativeObject != null) {
            synchronized (nativeObject) {
            }
        }
    }
}
