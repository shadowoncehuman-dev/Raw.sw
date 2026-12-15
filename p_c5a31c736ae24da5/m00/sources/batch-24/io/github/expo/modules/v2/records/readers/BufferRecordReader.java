package io.github.expo.modules.v2.records.readers;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\n\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\bH\u0082\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*¨\u0006+"}, d2 = {"Lio/github/expo/modules/v2/records/readers/BufferRecordReader;", "Lio/github/expo/modules/v2/records/readers/RecordReader;", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "buffer", "<init>", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
    "", "T", "Lkotlin/Function1;", "get", "readNullable", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "readIsPresent", "()Z", "readBoolean", "readBooleanOrNull", "()Ljava/lang/Boolean;", "", "readInt", "()I", "readIntOrNull", "()Ljava/lang/Integer;", "", "readLong", "()J", "readLongOrNull", "()Ljava/lang/Long;", "", "readFloat", "()F", "readFloatOrNull", "()Ljava/lang/Float;", "", "readDouble", "()D", "readDoubleOrNull", "()Ljava/lang/Double;", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "schema", "read", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)Ljava/lang/Object;", "Ljava/nio/ByteBuffer;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class BufferRecordReader implements RecordReader {
    private final ByteBuffer buffer;

    private BufferRecordReader(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        this.buffer = byteBuffer;
    }

    private final <T> T readNullable(Function1 get) {
        if (BinaryBuffer.m15getBooleanimpl(this.buffer)) {
            return (T) get.invoke(BinaryBuffer.m9boximpl(this.buffer));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public <T> T read(TypeDescriptor schema) {
        schema.getClass();
        TypeConverter<?> converter = schema.getConverter();
        converter.getClass();
        return (T) converter.mo119readFromBufferR_h_rCc(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public boolean readBoolean() {
        return BinaryBuffer.m15getBooleanimpl(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public Boolean readBooleanOrNull() {
        if (BinaryBuffer.m15getBooleanimpl(this.buffer)) {
            return Boolean.valueOf(BinaryBuffer.m15getBooleanimpl(this.buffer));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public double readDouble() {
        return BinaryBuffer.m19getDoubleimpl(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public Double readDoubleOrNull() {
        if (BinaryBuffer.m15getBooleanimpl(this.buffer)) {
            return Double.valueOf(BinaryBuffer.m19getDoubleimpl(this.buffer));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public float readFloat() {
        return BinaryBuffer.m23getFloatimpl(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public Float readFloatOrNull() {
        if (BinaryBuffer.m15getBooleanimpl(this.buffer)) {
            return Float.valueOf(BinaryBuffer.m23getFloatimpl(this.buffer));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public int readInt() {
        return BinaryBuffer.m26getIntimpl(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public Integer readIntOrNull() {
        if (BinaryBuffer.m15getBooleanimpl(this.buffer)) {
            return Integer.valueOf(BinaryBuffer.m26getIntimpl(this.buffer));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public boolean readIsPresent() {
        return BinaryBuffer.m15getBooleanimpl(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public long readLong() {
        return BinaryBuffer.m31getLongimpl(this.buffer);
    }

    @Override // io.github.expo.modules.v2.records.readers.RecordReader
    public Long readLongOrNull() {
        if (BinaryBuffer.m15getBooleanimpl(this.buffer)) {
            return Long.valueOf(BinaryBuffer.m31getLongimpl(this.buffer));
        }
        return null;
    }

    public /* synthetic */ BufferRecordReader(ByteBuffer byteBuffer, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer);
    }
}
