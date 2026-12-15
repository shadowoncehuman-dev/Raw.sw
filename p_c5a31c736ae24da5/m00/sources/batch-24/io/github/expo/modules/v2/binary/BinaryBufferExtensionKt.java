package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"newSharedView", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;", "limit", "", "(Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;I)Ljava/nio/ByteBuffer;", "rewind", "rewind-uOnPpUM", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "react_release"}, k = BinaryTag.INT, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class BinaryBufferExtensionKt {
    public static final ByteBuffer newSharedView(BinaryBuffer.Companion companion, int i) {
        companion.getClass();
        ByteBuffer byteBufferM11duplicateViewBdoBPnE = BinaryBuffer.m11duplicateViewBdoBPnE(BinaryBuffer.INSTANCE.m80sharedBdoBPnE());
        if (i > 0) {
            BinaryBuffer.m74setLimitimpl(byteBufferM11duplicateViewBdoBPnE, i);
        }
        return byteBufferM11duplicateViewBdoBPnE;
    }

    public static /* synthetic */ ByteBuffer newSharedView$default(BinaryBuffer.Companion companion, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return newSharedView(companion, i);
    }

    /* JADX INFO: renamed from: rewind-uOnPpUM, reason: not valid java name */
    public static final ByteBuffer m101rewinduOnPpUM(ByteBuffer byteBuffer, int i) {
        byteBuffer.getClass();
        BinaryBuffer.m75setPositionimpl(byteBuffer, 0);
        if (i > 0) {
            BinaryBuffer.m74setLimitimpl(byteBuffer, i);
        }
        return byteBuffer;
    }

    /* JADX INFO: renamed from: rewind-uOnPpUM$default, reason: not valid java name */
    public static /* synthetic */ ByteBuffer m102rewinduOnPpUM$default(ByteBuffer byteBuffer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return m101rewinduOnPpUM(byteBuffer, i);
    }
}
