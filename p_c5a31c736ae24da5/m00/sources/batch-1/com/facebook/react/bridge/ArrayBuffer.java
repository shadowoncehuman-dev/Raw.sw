package com.facebook.react.bridge;

import com.facebook.imageutils.JfifUtil;
import com.facebook.jni.HybridClassBase;
import defpackage.a66;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0019\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0014\u001a\u00020\u0005H\u0082 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/bridge/ArrayBuffer;", "Lcom/facebook/jni/HybridClassBase;", "buffer", "Ljava/nio/ByteBuffer;", "isOwningBytes", "", "<init>", "(Ljava/nio/ByteBuffer;Z)V", "size", "", "(I)V", "()Z", "bytes", "getBytes", "()Ljava/nio/ByteBuffer;", "getSize", "()I", "checkBytesValid", "", "initHybrid", "isBytesValid", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ArrayBuffer extends HybridClassBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ByteBuffer buffer;
    private final boolean isOwningBytes;

    static {
        ReactNativeJniCommonSoLoader.staticInit();
    }

    public ArrayBuffer(int i) {
        this(INSTANCE.allocateDirect(i), true);
        initHybrid(this.buffer, this.isOwningBytes);
    }

    public static final ArrayBuffer arrayBufferWithCopiedBytes(ArrayBuffer arrayBuffer) {
        return INSTANCE.arrayBufferWithCopiedBytes(arrayBuffer);
    }

    public static final ArrayBuffer arrayBufferWithLength(int i) {
        return INSTANCE.arrayBufferWithLength(i);
    }

    public static final ArrayBuffer arrayBufferWithOwnedBytes(ByteBuffer byteBuffer) {
        return INSTANCE.arrayBufferWithOwnedBytes(byteBuffer);
    }

    private final void checkBytesValid() {
        if (isBytesValid()) {
            return;
        }
        a66.m("ArrayBuffer: the bytes of a non-owning ArrayBuffer were accessed after the method that received it returned. Copy them with ArrayBuffer.arrayBufferWithCopiedBytes() to use them later.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void initHybrid(ByteBuffer buffer, boolean isOwningBytes);

    private final native boolean isBytesValid();

    public final ByteBuffer getBytes() {
        checkBytesValid();
        return this.buffer;
    }

    public final int getSize() {
        checkBytesValid();
        return this.buffer.capacity();
    }

    /* JADX INFO: renamed from: isOwningBytes, reason: from getter */
    public final boolean getIsOwningBytes() {
        return this.isOwningBytes;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\fH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/bridge/ArrayBuffer$Companion;", "", "<init>", "()V", "arrayBufferWithLength", "Lcom/facebook/react/bridge/ArrayBuffer;", "size", "", "arrayBufferWithCopiedBytes", "bytes", "", "source", "Ljava/nio/ByteBuffer;", "arrayBufferWithOwnedBytes", "buffer", "allocateDirect", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ByteBuffer allocateDirect(int size) {
            if (size < 0) {
                p70.q(pa3.g(size, "ArrayBuffer size must not be negative, got "));
                return null;
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size);
            byteBufferAllocateDirect.getClass();
            return byteBufferAllocateDirect;
        }

        public final ArrayBuffer arrayBufferWithCopiedBytes(ArrayBuffer source) {
            source.getClass();
            int size = source.getSize();
            ArrayBuffer arrayBuffer = new ArrayBuffer(size);
            if (size > 0) {
                ByteBuffer byteBufferDuplicate = source.getBytes().duplicate();
                byteBufferDuplicate.position(0);
                byteBufferDuplicate.limit(size);
                arrayBuffer.getBytes().put(byteBufferDuplicate);
                arrayBuffer.getBytes().rewind();
            }
            return arrayBuffer;
        }

        public final ArrayBuffer arrayBufferWithLength(int size) {
            return new ArrayBuffer(size);
        }

        public final ArrayBuffer arrayBufferWithOwnedBytes(ByteBuffer buffer) {
            buffer.getClass();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!buffer.isDirect()) {
                p70.s("arrayBufferWithOwnedBytes requires a direct ByteBuffer");
                return null;
            }
            ArrayBuffer arrayBuffer = new ArrayBuffer(buffer, true, defaultConstructorMarker);
            arrayBuffer.initHybrid(buffer, arrayBuffer.getIsOwningBytes());
            return arrayBuffer;
        }

        private Companion() {
        }

        public final ArrayBuffer arrayBufferWithCopiedBytes(ByteBuffer source) {
            source.getClass();
            int iRemaining = source.remaining();
            ArrayBuffer arrayBuffer = new ArrayBuffer(iRemaining);
            if (iRemaining > 0) {
                arrayBuffer.getBytes().put(source.duplicate());
                arrayBuffer.getBytes().rewind();
            }
            return arrayBuffer;
        }

        public final ArrayBuffer arrayBufferWithCopiedBytes(byte[] bytes) {
            bytes.getClass();
            ArrayBuffer arrayBuffer = new ArrayBuffer(bytes.length);
            if (!(bytes.length == 0)) {
                arrayBuffer.getBytes().put(bytes);
                arrayBuffer.getBytes().rewind();
            }
            return arrayBuffer;
        }
    }

    public static final ArrayBuffer arrayBufferWithCopiedBytes(ByteBuffer byteBuffer) {
        return INSTANCE.arrayBufferWithCopiedBytes(byteBuffer);
    }

    public static final ArrayBuffer arrayBufferWithCopiedBytes(byte[] bArr) {
        return INSTANCE.arrayBufferWithCopiedBytes(bArr);
    }

    private ArrayBuffer(ByteBuffer byteBuffer, boolean z) {
        this.buffer = byteBuffer;
        this.isOwningBytes = z;
    }

    public /* synthetic */ ArrayBuffer(ByteBuffer byteBuffer, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer, z);
    }
}
