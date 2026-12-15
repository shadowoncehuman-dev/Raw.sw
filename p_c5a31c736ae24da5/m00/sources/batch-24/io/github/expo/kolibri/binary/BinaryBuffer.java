package io.github.expo.kolibri.binary;

import io.github.expo.kolibri.Kolibri;
import io.github.expo.kolibri.StringExtensionsKt;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087@\u0018\u0000 Ã\u00012\u00020\u0001:\u0002Ã\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0017J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b1\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b3\u0010/J\u001f\u00104\u001a\u0002052\u0006\u0010\u0006\u001a\u00020-2\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020-2\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020" +
    "\u001b¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\nJ\r\u0010A\u001a\u00020!¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020%¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020)¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020-¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020-¢\u0006\u0004\bN\u0010LJ\r\u0010O\u001a\u00020-¢\u0006\u0004\bP\u0010LJ\u0015\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020S¢\u0006\u0004\bT\u0010UJ\u0015\u0010V\u001a\u00020\u00002\u0006\u0010R\u001a\u00020W¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\u00020\u00002\u0006\u0010R\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u00002\u0006\u0010R\u001a\u00020_¢\u0006\u0004\b`\u0010aJ\u0015\u0010b\u001a\u00020\u00002\u0006\u0010R\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\u001b\u0010j\u001a\u00020\u00002\f\u0010R\u001a\b\u0012\u0004\u0012\u00020-0k¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020S¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020W¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020[¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020_¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020c¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020g¢\u0006\u0004\b~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020S¢\u0006\u0005\b\u0081\u0001\u0010UJ\u0017\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020W¢\u0006\u0005\b\u0083\u0001\u0010YJ\u0017\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020[¢\u0006\u0005\b\u0085\u0001\u0010]J\u0017\u0010\u0086\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020_¢\u0006\u0005\b\u0087\u0001\u0010aJ\u0017\u0010\u0088\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0005\b\u0089\u0001\u0010iJ\u0019\u0010\u008a\u0001\u001a\u00020S2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\u00020W2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J" +
    "\u0019\u0010\u0091\u0001\u001a\u00020[2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0094\u0001\u001a\u00020_2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u00020g2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u0000¢\u0006\u0005\b\u009b\u0001\u0010\u0005J\u0017\u0010\u009c\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0005\b\u009d\u0001\u0010\u001dJ\u0017\u0010\u009e\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0005\b\u009f\u0001\u0010\u0017J\u0017\u0010 \u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0005\b¡\u0001\u0010#J\u0017\u0010¢\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020%¢\u0006\u0005\b£\u0001\u0010'J\u0017\u0010¤\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)¢\u0006\u0005\b¥\u0001\u0010+J\u0017\u0010¦\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0005\b§\u0001\u0010/J\u0017\u0010¨\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0005\b©\u0001\u0010iJ\"\u0010ª\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u00072\u0007\u0010«\u0001\u001a\u00020\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0011\u0010®\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0018\u0010²\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0005\b³\u0001\u0010\u0017J\u000f\u0010´\u0001\u001a\u00020\u0007¢\u0006\u0005\bµ\u0001\u0010\nJ\u0018\u0010¶\u0001\u001a\u00020\u00002\u0007\u0010·\u0001\u001a\u00020\u0007¢\u0006\u0005\b¸\u0001\u0010\u0017J\u000f\u0010¹\u0001\u001a\u00020\u0007¢\u0006\u0005\bº\u0001\u0010\nJ\u001e\u0010»\u0001\u001a\u00020\u001b2\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0012\u0010¿\u0001\u001a\u00020\u0007HÖ\u0001¢\u0006\u0005\bÀ\u0001\u0010\nJ\u0012\u0010Á\u0001\u001a\u00020-" +
    "HÖ\u0001¢\u0006\u0005\bÂ\u0001\u0010LR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006Ä\u0001"}, d2 = {"Lio/github/expo/kolibri/binary/BinaryBuffer;", "", "buffer", "Ljava/nio/ByteBuffer;", "constructor-impl", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "value", "", "position", "getPosition-impl", "(Ljava/nio/ByteBuffer;)I", "setPosition-impl", "(Ljava/nio/ByteBuffer;I)V", "limit", "getLimit-impl", "setLimit-impl", "remaining", "getRemaining-impl", "duplicateView", "duplicateView-BdoBPnE", "putTag", "tag", "putTag-WPjWIpM", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "getTag", "getTag-impl", "putBoolean", "", "putBoolean-WPjWIpM", "(Ljava/nio/ByteBuffer;Z)Ljava/nio/ByteBuffer;", "putInt", "putInt-WPjWIpM", "putLong", "", "putLong-WPjWIpM", "(Ljava/nio/ByteBuffer;J)Ljava/nio/ByteBuffer;", "putFloat", "", "putFloat-WPjWIpM", "(Ljava/nio/ByteBuffer;F)Ljava/nio/ByteBuffer;", "putDouble", "", "putDouble-WPjWIpM", "(Ljava/nio/ByteBuffer;D)Ljava/nio/ByteBuffer;", "putString", "", "putString-WPjWIpM", "(Ljava/nio/ByteBuffer;Ljava/lang/String;)Ljava/nio/ByteBuffer;", "putAsciiString", "putAsciiString-WPjWIpM", "putUtf16String", "putUtf16String-WPjWIpM", "putUtf16", "", "size", "putUtf16-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/String;I)V", "tryPutAscii", "tryPutAscii-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I", "getBoolean", "getBoolean-impl", "(Ljava/nio/ByteBuffer;)Z", "getInt", "getInt-impl", "getLong", "getLong-impl", "(Ljava/nio/ByteBuffer;)J", "getFloat", "getFloat-impl", "(Ljava/nio/ByteBuffer;)F", "getDouble", "getDouble-impl", "(Ljava/nio/ByteBuffer;)D", "getString",
    "getString-impl", "(Ljava/nio/ByteBuffer;)Ljava/lang/String;", "getAsciiString", "getAsciiString-impl", "getUtf16String", "getUtf16String-impl", "putDoubleArray", "values", "", "putDoubleArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[D)Ljava/nio/ByteBuffer;", "putIntArray", "", "putIntArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[I)Ljava/nio/ByteBuffer;", "putLongArray", "", "putLongArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[J)Ljava/nio/ByteBuffer;", "putFloatArray", "", "putFloatArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[F)Ljava/nio/ByteBuffer;", "putBooleanArray", "", "putBooleanArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[Z)Ljava/nio/ByteBuffer;", "putByteArray", "", "putByteArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[B)Ljava/nio/ByteBuffer;", "putStringCollection", "", "putStringCollection-WPjWIpM", "(Ljava/nio/ByteBuffer;Ljava/util/Collection;)Ljava/nio/ByteBuffer;", "getDoubleArray", "getDoubleArray-impl", "(Ljava/nio/ByteBuffer;)[D", "getIntArray", "getIntArray-impl", "(Ljava/nio/ByteBuffer;)[I", "getLongArray", "getLongArray-impl", "(Ljava/nio/ByteBuffer;)[J", "getFloatArray", "getFloatArray-impl", "(Ljava/nio/ByteBuffer;)[F", "getBooleanArray", "getBooleanArray-impl", "(Ljava/nio/ByteBuffer;)[Z", "getByteArray", "getByteArray-impl", "(Ljava/nio/ByteBuffer;)[B", "putDoubles", "putDoubles-WPjWIpM", "putInts", "putInts-WPjWIpM", "putLongs", "putLongs-WPjWIpM", "putFloats", "putFloats-WPjWIpM", "putBytes", "putBytes-WPjWIpM", "getDoubles", "count", "getDoubles-impl", "(Ljava/nio/ByteBuffer;I)[D", "getInts", "getInts-impl", "(Ljava/nio/ByteBuffer;I)[I", "getLongs", "getLongs-impl", "(Ljava/nio/ByteBuffer;I)[J", "getFloats", "getFloats-impl", "(Ljava/nio/ByteBuffer;I)[F", "getBytes", "getBytes-impl", "(Ljava/nio/ByteBuffer;I)[B", "putTaggedNull", "putTaggedNull-BdoBPnE", "putTaggedBoolean", "putTaggedBoolean-WPjWIpM", "putTaggedInt", "putTaggedInt-WPjWIpM", "putTaggedLong", "putTaggedLong-WPjWIpM", "putTaggedFloat", "putTaggedFloat-WPjWIpM", "putTaggedDouble", "putTaggedDouble-WPjWIpM", "putTaggedString", "putTaggedString-WPjWIpM", "putTaggedByteArray",
    "putTaggedByteArray-WPjWIpM", "putListHeader", "elementTag", "putListHeader-cwiCPus", "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "getListHeader", "Lio/github/expo/kolibri/binary/ListHeader;", "getListHeader-impl", "(Ljava/nio/ByteBuffer;)Lio/github/expo/kolibri/binary/ListHeader;", "putMapHeader", "putMapHeader-WPjWIpM", "getMapSize", "getMapSize-impl", "putExternalSchemaHeader", "schemaId", "putExternalSchemaHeader-WPjWIpM", "getExternalSchemaId", "getExternalSchemaId-impl", "equals", "other", "equals-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "Companion", "runtime"}, k = 1, mv = {2, 2, BinaryTag.BOOLEAN}, xi = 48)
public final class BinaryBuffer {
    private static final int FOUND_NON_ASCII = 1;
    private static final int NO_ROOM = 2;
    private static final int WROTE_ASCII = 0;
    private final ByteBuffer buffer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean LITTLE_ENDIAN = t73.d(ByteOrder.nativeOrder(), ByteOrder.LITTLE_ENDIAN);
    private static final ThreadLocal<BinaryBuffer> threadBuffer = new zz(new Supplier() { // from class: io.github.expo.kolibri.binary.BinaryBuffer$Companion$threadBuffer$1
        @Override // java.util.function.Supplier
        public /* bridge */ /* synthetic */ Object get() {
            ByteBuffer byteBufferM81getOo0jTjA = m81getOo0jTjA();
            if (byteBufferM81getOo0jTjA != null) {
                return BinaryBuffer.m9boximpl(byteBufferM81getOo0jTjA);
            }
            return null;
        }

        /* JADX INFO: renamed from: get-Oo0jTjA, reason: not valid java name */
        public final ByteBuffer m81getOo0jTjA() {
            Kolibri.INSTANCE.load();
            ByteBuffer byteBufferOrder = BinaryBuffer.INSTANCE.nativeGetBuffer().order(ByteOrder.nativeOrder());
            byteBufferOrder.getClass();
            return BinaryBuffer.m10constructorimpl(byteBufferOrder);
        }
    }, 0);

    private /* synthetic */ BinaryBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BinaryBuffer m9boximpl(ByteBuffer byteBuffer) {
        return new BinaryBuffer(byteBuffer);
    }

    /* JADX INFO: renamed from: duplicateView-BdoBPnE, reason: not valid java name */
    public static final ByteBuffer m11duplicateViewBdoBPnE(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.nativeOrder());
        return m10constructorimpl(byteBufferOrder);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m12equalsimpl(ByteBuffer byteBuffer, Object obj) {
        return (obj instanceof BinaryBuffer) && t73.d(byteBuffer, ((BinaryBuffer) obj).getBuffer());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m13equalsimpl0(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        return t73.d(byteBuffer, byteBuffer2);
    }

    /* JADX INFO: renamed from: getAsciiString-impl, reason: not valid java name */
    public static final String m14getAsciiStringimpl(ByteBuffer byteBuffer) {
        if (byteBuffer.getInt(byteBuffer.position()) >= 0) {
            return m37getStringimpl(byteBuffer);
        }
        a66.m("Expected an ASCII string, found a UTF-16 one");
        return null;
    }

    /* JADX INFO: renamed from: getBoolean-impl, reason: not valid java name */
    public static final boolean m15getBooleanimpl(ByteBuffer byteBuffer) {
        return byteBuffer.get() != 0;
    }

    /* JADX INFO: renamed from: getBooleanArray-impl, reason: not valid java name */
    public static final boolean[] m16getBooleanArrayimpl(ByteBuffer byteBuffer) {
        int iM26getIntimpl = m26getIntimpl(byteBuffer);
        boolean[] zArr = new boolean[iM26getIntimpl];
        for (int i = 0; i < iM26getIntimpl; i++) {
            zArr[i] = m15getBooleanimpl(byteBuffer);
        }
        return zArr;
    }

    /* JADX INFO: renamed from: getByteArray-impl, reason: not valid java name */
    public static final byte[] m17getByteArrayimpl(ByteBuffer byteBuffer) {
        return m18getBytesimpl(byteBuffer, m26getIntimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: getBytes-impl, reason: not valid java name */
    public static final byte[] m18getBytesimpl(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: getDouble-impl, reason: not valid java name */
    public static final double m19getDoubleimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getDouble();
    }

    /* JADX INFO: renamed from: getDoubleArray-impl, reason: not valid java name */
    public static final double[] m20getDoubleArrayimpl(ByteBuffer byteBuffer) {
        return m21getDoublesimpl(byteBuffer, m26getIntimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: getDoubles-impl, reason: not valid java name */
    public static final double[] m21getDoublesimpl(ByteBuffer byteBuffer, int i) {
        double[] dArr = new double[i];
        byteBuffer.asDoubleBuffer().get(dArr);
        m75setPositionimpl(byteBuffer, (i * 8) + m35getPositionimpl(byteBuffer));
        return dArr;
    }

    /* JADX INFO: renamed from: getExternalSchemaId-impl, reason: not valid java name */
    public static final int m22getExternalSchemaIdimpl(ByteBuffer byteBuffer) {
        return m26getIntimpl(byteBuffer);
    }

    /* JADX INFO: renamed from: getFloat-impl, reason: not valid java name */
    public static final float m23getFloatimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getFloat();
    }

    /* JADX INFO: renamed from: getFloatArray-impl, reason: not valid java name */
    public static final float[] m24getFloatArrayimpl(ByteBuffer byteBuffer) {
        return m25getFloatsimpl(byteBuffer, m26getIntimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: getFloats-impl, reason: not valid java name */
    public static final float[] m25getFloatsimpl(ByteBuffer byteBuffer, int i) {
        float[] fArr = new float[i];
        byteBuffer.asFloatBuffer().get(fArr);
        m75setPositionimpl(byteBuffer, (i * 4) + m35getPositionimpl(byteBuffer));
        return fArr;
    }

    /* JADX INFO: renamed from: getInt-impl, reason: not valid java name */
    public static final int m26getIntimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getInt();
    }

    /* JADX INFO: renamed from: getIntArray-impl, reason: not valid java name */
    public static final int[] m27getIntArrayimpl(ByteBuffer byteBuffer) {
        return m28getIntsimpl(byteBuffer, m26getIntimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: getInts-impl, reason: not valid java name */
    public static final int[] m28getIntsimpl(ByteBuffer byteBuffer, int i) {
        int[] iArr = new int[i];
        byteBuffer.asIntBuffer().get(iArr);
        m75setPositionimpl(byteBuffer, (i * 4) + m35getPositionimpl(byteBuffer));
        return iArr;
    }

    /* JADX INFO: renamed from: getLimit-impl, reason: not valid java name */
    public static final int m29getLimitimpl(ByteBuffer byteBuffer) {
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: getListHeader-impl, reason: not valid java name */
    public static final ListHeader m30getListHeaderimpl(ByteBuffer byteBuffer) {
        return new ListHeader(m26getIntimpl(byteBuffer), m38getTagimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: getLong-impl, reason: not valid java name */
    public static final long m31getLongimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getLong();
    }

    /* JADX INFO: renamed from: getLongArray-impl, reason: not valid java name */
    public static final long[] m32getLongArrayimpl(ByteBuffer byteBuffer) {
        return m33getLongsimpl(byteBuffer, m26getIntimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: getLongs-impl, reason: not valid java name */
    public static final long[] m33getLongsimpl(ByteBuffer byteBuffer, int i) {
        long[] jArr = new long[i];
        byteBuffer.asLongBuffer().get(jArr);
        m75setPositionimpl(byteBuffer, (i * 8) + m35getPositionimpl(byteBuffer));
        return jArr;
    }

    /* JADX INFO: renamed from: getMapSize-impl, reason: not valid java name */
    public static final int m34getMapSizeimpl(ByteBuffer byteBuffer) {
        return m26getIntimpl(byteBuffer);
    }

    /* JADX INFO: renamed from: getPosition-impl, reason: not valid java name */
    public static final int m35getPositionimpl(ByteBuffer byteBuffer) {
        return byteBuffer.position();
    }

    /* JADX INFO: renamed from: getRemaining-impl, reason: not valid java name */
    public static final int m36getRemainingimpl(ByteBuffer byteBuffer) {
        return byteBuffer.remaining();
    }

    /* JADX INFO: renamed from: getString-impl, reason: not valid java name */
    public static final String m37getStringimpl(ByteBuffer byteBuffer) {
        String str;
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= 4096) {
                byte[] bArrBytes = StringScratchKt.getStringScratch().get().bytes(i);
                byteBuffer.get(bArrBytes, 0, i);
                return new String(bArrBytes, 0, i, qf0.b);
            }
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return new String(bArr, qf0.b);
        }
        int i2 = -i;
        if (i2 <= 4096) {
            char[] cArrChars = StringScratchKt.getStringScratch().get().chars(i2);
            byteBuffer.asCharBuffer().get(cArrChars, 0, i2);
            str = new String(cArrChars, 0, i2);
        } else {
            char[] cArr = new char[i2];
            byteBuffer.asCharBuffer().get(cArr);
            str = new String(cArr);
        }
        m75setPositionimpl(byteBuffer, (i2 * 2) + m35getPositionimpl(byteBuffer));
        return str;
    }

    /* JADX INFO: renamed from: getTag-impl, reason: not valid java name */
    public static final int m38getTagimpl(ByteBuffer byteBuffer) {
        return byteBuffer.get() & 255;
    }

    /* JADX INFO: renamed from: getUtf16String-impl, reason: not valid java name */
    public static final String m39getUtf16Stringimpl(ByteBuffer byteBuffer) {
        if (byteBuffer.getInt(byteBuffer.position()) <= 0) {
            return m37getStringimpl(byteBuffer);
        }
        a66.m("Expected a UTF-16 string, found an ASCII one");
        return null;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m40hashCodeimpl(ByteBuffer byteBuffer) {
        return byteBuffer.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native ByteBuffer nativeGetBuffer();

    /* JADX INFO: renamed from: putAsciiString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m41putAsciiStringWPjWIpM(ByteBuffer byteBuffer, String str) {
        str.getClass();
        int iM77tryPutAsciiimpl = m77tryPutAsciiimpl(byteBuffer, str, str.length());
        if (iM77tryPutAsciiimpl == 0) {
            return byteBuffer;
        }
        if (iM77tryPutAsciiimpl != 1) {
            throw new BufferOverflowException();
        }
        p70.s("Not an ASCII string");
        return null;
    }

    /* JADX INFO: renamed from: putBoolean-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m42putBooleanWPjWIpM(ByteBuffer byteBuffer, boolean z) {
        byteBuffer.put(z ? (byte) 1 : (byte) 0);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putBooleanArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m43putBooleanArrayWPjWIpM(ByteBuffer byteBuffer, boolean[] zArr) {
        zArr.getClass();
        byteBuffer.putInt(zArr.length);
        for (boolean z : zArr) {
            m42putBooleanWPjWIpM(byteBuffer, z);
        }
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putByteArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m44putByteArrayWPjWIpM(ByteBuffer byteBuffer, byte[] bArr) {
        bArr.getClass();
        byteBuffer.putInt(bArr.length);
        byteBuffer.put(bArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putBytes-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m45putBytesWPjWIpM(ByteBuffer byteBuffer, byte[] bArr) {
        bArr.getClass();
        byteBuffer.put(bArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putDouble-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m46putDoubleWPjWIpM(ByteBuffer byteBuffer, double d) {
        byteBuffer.putDouble(d);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putDoubleArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m47putDoubleArrayWPjWIpM(ByteBuffer byteBuffer, double[] dArr) {
        dArr.getClass();
        byteBuffer.putInt(dArr.length);
        m48putDoublesWPjWIpM(byteBuffer, dArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putDoubles-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m48putDoublesWPjWIpM(ByteBuffer byteBuffer, double[] dArr) {
        dArr.getClass();
        byteBuffer.asDoubleBuffer().put(dArr);
        m75setPositionimpl(byteBuffer, (dArr.length * 8) + m35getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putExternalSchemaHeader-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m49putExternalSchemaHeaderWPjWIpM(ByteBuffer byteBuffer, int i) {
        m63putTagWPjWIpM(byteBuffer, 10);
        m53putIntWPjWIpM(byteBuffer, i);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putFloat-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m50putFloatWPjWIpM(ByteBuffer byteBuffer, float f) {
        byteBuffer.putFloat(f);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putFloatArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m51putFloatArrayWPjWIpM(ByteBuffer byteBuffer, float[] fArr) {
        fArr.getClass();
        byteBuffer.putInt(fArr.length);
        m52putFloatsWPjWIpM(byteBuffer, fArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putFloats-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m52putFloatsWPjWIpM(ByteBuffer byteBuffer, float[] fArr) {
        fArr.getClass();
        byteBuffer.asFloatBuffer().put(fArr);
        m75setPositionimpl(byteBuffer, (fArr.length * 4) + m35getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putInt-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m53putIntWPjWIpM(ByteBuffer byteBuffer, int i) {
        byteBuffer.putInt(i);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putIntArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m54putIntArrayWPjWIpM(ByteBuffer byteBuffer, int[] iArr) {
        iArr.getClass();
        byteBuffer.putInt(iArr.length);
        m55putIntsWPjWIpM(byteBuffer, iArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putInts-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m55putIntsWPjWIpM(ByteBuffer byteBuffer, int[] iArr) {
        iArr.getClass();
        byteBuffer.asIntBuffer().put(iArr);
        m75setPositionimpl(byteBuffer, (iArr.length * 4) + m35getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putListHeader-cwiCPus, reason: not valid java name */
    public static final ByteBuffer m56putListHeadercwiCPus(ByteBuffer byteBuffer, int i, int i2) {
        m63putTagWPjWIpM(byteBuffer, 6);
        m53putIntWPjWIpM(byteBuffer, i);
        m63putTagWPjWIpM(byteBuffer, i2);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putLong-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m57putLongWPjWIpM(ByteBuffer byteBuffer, long j) {
        byteBuffer.putLong(j);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putLongArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m58putLongArrayWPjWIpM(ByteBuffer byteBuffer, long[] jArr) {
        jArr.getClass();
        byteBuffer.putInt(jArr.length);
        m59putLongsWPjWIpM(byteBuffer, jArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putLongs-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m59putLongsWPjWIpM(ByteBuffer byteBuffer, long[] jArr) {
        jArr.getClass();
        byteBuffer.asLongBuffer().put(jArr);
        m75setPositionimpl(byteBuffer, (jArr.length * 8) + m35getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putMapHeader-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m60putMapHeaderWPjWIpM(ByteBuffer byteBuffer, int i) {
        m63putTagWPjWIpM(byteBuffer, 7);
        m53putIntWPjWIpM(byteBuffer, i);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m61putStringWPjWIpM(ByteBuffer byteBuffer, String str) {
        boolean zIsAscii;
        str.getClass();
        int length = str.length();
        boolean z = length <= 4096;
        if (z) {
            int iM77tryPutAsciiimpl = m77tryPutAsciiimpl(byteBuffer, str, length);
            if (iM77tryPutAsciiimpl == 0) {
                return byteBuffer;
            }
            zIsAscii = iM77tryPutAsciiimpl != 1 ? StringExtensionsKt.isAscii(str) : false;
        } else {
            zIsAscii = StringExtensionsKt.isAscii(str);
        }
        if (!zIsAscii) {
            m72putUtf16impl(byteBuffer, str, length);
            return byteBuffer;
        }
        byteBuffer.putInt(length);
        if (z) {
            byte[] bArrBytes = StringScratchKt.getStringScratch().get().bytes(length);
            str.getBytes(0, str.length(), bArrBytes, 0);
            byteBuffer.put(bArrBytes, 0, length);
            return byteBuffer;
        }
        byte[] bytes = str.getBytes(qf0.b);
        bytes.getClass();
        byteBuffer.put(bytes);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putStringCollection-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m62putStringCollectionWPjWIpM(ByteBuffer byteBuffer, Collection<String> collection) {
        collection.getClass();
        byteBuffer.putInt(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            m61putStringWPjWIpM(byteBuffer, it.next());
        }
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTag-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m63putTagWPjWIpM(ByteBuffer byteBuffer, int i) {
        byteBuffer.put((byte) i);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedBoolean-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m64putTaggedBooleanWPjWIpM(ByteBuffer byteBuffer, boolean z) {
        m63putTagWPjWIpM(byteBuffer, 0);
        m42putBooleanWPjWIpM(byteBuffer, z);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedByteArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m65putTaggedByteArrayWPjWIpM(ByteBuffer byteBuffer, byte[] bArr) {
        bArr.getClass();
        m63putTagWPjWIpM(byteBuffer, 9);
        m44putByteArrayWPjWIpM(byteBuffer, bArr);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedDouble-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m66putTaggedDoubleWPjWIpM(ByteBuffer byteBuffer, double d) {
        m63putTagWPjWIpM(byteBuffer, 5);
        m46putDoubleWPjWIpM(byteBuffer, d);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedFloat-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m67putTaggedFloatWPjWIpM(ByteBuffer byteBuffer, float f) {
        m63putTagWPjWIpM(byteBuffer, 4);
        m50putFloatWPjWIpM(byteBuffer, f);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedInt-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m68putTaggedIntWPjWIpM(ByteBuffer byteBuffer, int i) {
        m63putTagWPjWIpM(byteBuffer, 2);
        m53putIntWPjWIpM(byteBuffer, i);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedLong-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m69putTaggedLongWPjWIpM(ByteBuffer byteBuffer, long j) {
        m63putTagWPjWIpM(byteBuffer, 3);
        m57putLongWPjWIpM(byteBuffer, j);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedNull-BdoBPnE, reason: not valid java name */
    public static final ByteBuffer m70putTaggedNullBdoBPnE(ByteBuffer byteBuffer) {
        m63putTagWPjWIpM(byteBuffer, 8);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putTaggedString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m71putTaggedStringWPjWIpM(ByteBuffer byteBuffer, String str) {
        str.getClass();
        m63putTagWPjWIpM(byteBuffer, 1);
        m61putStringWPjWIpM(byteBuffer, str);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putUtf16-impl, reason: not valid java name */
    private static final void m72putUtf16impl(ByteBuffer byteBuffer, String str, int i) {
        byteBuffer.putInt(-i);
        if (i <= 4096) {
            char[] cArrChars = StringScratchKt.getStringScratch().get().chars(i);
            str.getChars(0, i, cArrChars, 0);
            byteBuffer.asCharBuffer().put(cArrChars, 0, i);
        } else {
            byteBuffer.asCharBuffer().put(str);
        }
        m75setPositionimpl(byteBuffer, (i * 2) + m35getPositionimpl(byteBuffer));
    }

    /* JADX INFO: renamed from: putUtf16String-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m73putUtf16StringWPjWIpM(ByteBuffer byteBuffer, String str) {
        str.getClass();
        m72putUtf16impl(byteBuffer, str, str.length());
        return byteBuffer;
    }

    /* JADX INFO: renamed from: setLimit-impl, reason: not valid java name */
    public static final void m74setLimitimpl(ByteBuffer byteBuffer, int i) {
    }

    /* JADX INFO: renamed from: setPosition-impl, reason: not valid java name */
    public static final void m75setPositionimpl(ByteBuffer byteBuffer, int i) {
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m76toStringimpl(ByteBuffer byteBuffer) {
        return "BinaryBuffer(buffer=" + byteBuffer + ")";
    }

    /* JADX INFO: renamed from: tryPutAscii-impl, reason: not valid java name */
    private static final int m77tryPutAsciiimpl(ByteBuffer byteBuffer, String str, int i) {
        int i2;
        int i3;
        int i4;
        int iPosition = byteBuffer.position();
        if (i > (byteBuffer.limit() - iPosition) - 4) {
            return 2;
        }
        int i5 = iPosition + 4;
        char c = 128;
        if (LITTLE_ENDIAN) {
            i4 = 0;
            while (true) {
                int i6 = i4 + 8;
                if (i6 > i) {
                    i2 = 0;
                    i3 = 1;
                    break;
                }
                char cCharAt = str.charAt(i4);
                char cCharAt2 = str.charAt(i4 + 1);
                char cCharAt3 = str.charAt(i4 + 2);
                char cCharAt4 = str.charAt(i4 + 3);
                char cCharAt5 = str.charAt(i4 + 4);
                char cCharAt6 = str.charAt(i4 + 5);
                char cCharAt7 = str.charAt(i4 + 6);
                char cCharAt8 = str.charAt(i4 + 7);
                if ((cCharAt | cCharAt2 | cCharAt3 | cCharAt4 | cCharAt5 | cCharAt6 | cCharAt7 | cCharAt8) >= c) {
                    return 1;
                }
                byteBuffer.putLong(i5, ((long) cCharAt) | (((long) cCharAt2) << 8) | (((long) cCharAt3) << 16) | (((long) cCharAt4) << 24) | (((long) cCharAt5) << 32) | (((long) cCharAt6) << 40) | (((long) cCharAt7) << 48) | (((long) cCharAt8) << 56));
                i5 += 8;
                i4 = i6;
                c = 128;
            }
        } else {
            i2 = 0;
            i3 = 1;
            i4 = 0;
        }
        while (i4 < i) {
            char cCharAt9 = str.charAt(i4);
            if (cCharAt9 >= 128) {
                return i3;
            }
            byteBuffer.put(i5, (byte) cCharAt9);
            i4++;
            i5++;
        }
        byteBuffer.putInt(iPosition, i);
        return i2;
    }

    public boolean equals(Object obj) {
        return m12equalsimpl(this.buffer, obj);
    }

    public int hashCode() {
        return m40hashCodeimpl(this.buffer);
    }

    public String toString() {
        return m76toStringimpl(this.buffer);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ ByteBuffer getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0015\u001a\u00020\u0016H\u0083 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R2\u0010\u0012\u001a&\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000b0\u000b \u0014*\u0012\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;", "", "<init>", "()V", "LITTLE_ENDIAN", "", "WROTE_ASCII", "", "FOUND_NON_ASCII", "NO_ROOM", "shared", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "shared-BdoBPnE", "()Ljava/nio/ByteBuffer;", "allocate", "capacity", "allocate-WPjWIpM", "(I)Ljava/nio/ByteBuffer;", "threadBuffer", "Ljava/lang/ThreadLocal;", "kotlin.jvm.PlatformType", "nativeGetBuffer", "Ljava/nio/ByteBuffer;", "runtime"}, k = 1, mv = {2, 2, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ByteBuffer nativeGetBuffer() {
            return BinaryBuffer.nativeGetBuffer();
        }

        /* JADX INFO: renamed from: allocate-WPjWIpM, reason: not valid java name */
        public final ByteBuffer m79allocateWPjWIpM(int capacity) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(capacity).order(ByteOrder.nativeOrder());
            byteBufferOrder.getClass();
            return BinaryBuffer.m10constructorimpl(byteBufferOrder);
        }

        /* JADX INFO: renamed from: shared-BdoBPnE, reason: not valid java name */
        public final ByteBuffer m80sharedBdoBPnE() {
            Object obj = BinaryBuffer.threadBuffer.get();
            obj.getClass();
            return ((BinaryBuffer) obj).getBuffer();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static ByteBuffer m10constructorimpl(ByteBuffer byteBuffer) {
        return byteBuffer;
    }
}
