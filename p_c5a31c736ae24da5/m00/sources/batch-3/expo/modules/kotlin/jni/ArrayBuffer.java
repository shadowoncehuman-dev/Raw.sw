package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0013\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u0086 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0086 ¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0082 ¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020$H\u0082 ¢\u0006\u0004\b'\u0010(J(\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020$2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0082 ¢\u0006\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lexpo/modules/kotlin/jni/ArrayBuffer;", "Lexpo/modules/kotlin/jni/Destructible;",
    "Lcom/facebook/jni/HybridData;", "hybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "size", "()I", "position", "", "readByte", "(I)B", "", "read2Byte", "(I)S", "read4Byte", "(I)I", "", "read8Byte", "(I)J", "", "readFloat", "(I)F", "", "readDouble", "(I)D", "Ljava/nio/ByteBuffer;", "toDirectBuffer", "()Ljava/nio/ByteBuffer;", "", "isNativeBacked", "()Z", "buffer", "initHybrid", "(Ljava/nio/ByteBuffer;)Lcom/facebook/jni/HybridData;", "Lexpo/modules/kotlin/jni/JNIFunctionBody;", ExpoNotificationBuilder.EXTRAS_BODY_KEY, "", "withJSBytes", "(Lexpo/modules/kotlin/jni/JNIFunctionBody;)Ljava/lang/Object;", "Lexpo/modules/kotlin/jni/ArrayBufferScopedAccessAsyncCallback;", "callback", "Lexpo/modules/kotlin/jni/ArrayBufferScopedAccessAsyncQueueFailureCallback;", "queueFailureCallback", "", "withJSBytesAsync", "(Lexpo/modules/kotlin/jni/JNIFunctionBody;Lexpo/modules/kotlin/jni/ArrayBufferScopedAccessAsyncCallback;Lexpo/modules/kotlin/jni/ArrayBufferScopedAccessAsyncQueueFailureCallback;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ArrayBuffer implements Destructible {
    private final HybridData mHybridData;

    private ArrayBuffer(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private final native HybridData initHybrid(ByteBuffer buffer);

    private final native Object withJSBytes(JNIFunctionBody body);

    private final native void withJSBytesAsync(JNIFunctionBody body, ArrayBufferScopedAccessAsyncCallback callback, ArrayBufferScopedAccessAsyncQueueFailureCallback queueFailureCallback);

    @Override // expo.modules.kotlin.jni.Destructible
    public final HybridData e() {
        return this.mHybridData;
    }

    public final void finalize() {
        this.mHybridData.resetNative();
    }

    public final native boolean isNativeBacked();

    public final native short read2Byte(int position);

    public final native int read4Byte(int position);

    public final native long read8Byte(int position);

    public final native byte readByte(int position);

    public final native double readDouble(int position);

    public final native float readFloat(int position);

    public final native int size();

    public final native ByteBuffer toDirectBuffer();
}
