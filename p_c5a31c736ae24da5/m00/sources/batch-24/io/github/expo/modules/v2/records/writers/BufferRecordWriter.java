package io.github.expo.modules.v2.records.writers;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\f\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00018\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0082\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0014J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u000f\u0010\u0017J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u000f\u0010\u0019J\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u000f\u0010\u001aJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u000f\u0010\u001cJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u000f\u0010\u001dJ!\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u000f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006\""},
    d2 = {"Lio/github/expo/modules/v2/records/writers/BufferRecordWriter;", "Lio/github/expo/modules/v2/records/writers/RecordWriter;", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "buffer", "<init>", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "T", "value", "Lkotlin/Function2;", "", "put", "writeNullable", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "write", "(Z)V", "(Ljava/lang/Boolean;)V", "", "(I)V", "(Ljava/lang/Integer;)V", "", "(J)V", "(Ljava/lang/Long;)V", "", "(F)V", "(Ljava/lang/Float;)V", "", "(D)V", "(Ljava/lang/Double;)V", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "schema", "(Ljava/lang/Object;Lio/github/expo/modules/v2/types/TypeDescriptor;)V", "Ljava/nio/ByteBuffer;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class BufferRecordWriter implements RecordWriter {
    private final ByteBuffer buffer;

    private BufferRecordWriter(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        this.buffer = byteBuffer;
    }

    private final <T> void writeNullable(T value, Function2 put) {
        ByteBuffer byteBuffer = this.buffer;
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, false));
        } else {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, true);
            put.invoke(BinaryBuffer.m9boximpl(this.buffer), value);
        }
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(Boolean value) {
        ByteBuffer byteBuffer = this.buffer;
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, false));
        } else {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, true);
            BinaryBuffer.m42putBooleanWPjWIpM(this.buffer, value.booleanValue());
        }
    }

    public /* synthetic */ BufferRecordWriter(ByteBuffer byteBuffer, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer);
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(int value) {
        BinaryBuffer.m53putIntWPjWIpM(this.buffer, value);
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(long value) {
        BinaryBuffer.m57putLongWPjWIpM(this.buffer, value);
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(float value) {
        BinaryBuffer.m50putFloatWPjWIpM(this.buffer, value);
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(double value) {
        BinaryBuffer.m46putDoubleWPjWIpM(this.buffer, value);
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(boolean value) {
        BinaryBuffer.m42putBooleanWPjWIpM(this.buffer, value);
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(Integer value) {
        ByteBuffer byteBuffer = this.buffer;
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, false));
        } else {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, true);
            BinaryBuffer.m53putIntWPjWIpM(this.buffer, value.intValue());
        }
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(Long value) {
        ByteBuffer byteBuffer = this.buffer;
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, false));
        } else {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, true);
            BinaryBuffer.m57putLongWPjWIpM(this.buffer, value.longValue());
        }
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(Float value) {
        ByteBuffer byteBuffer = this.buffer;
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, false));
        } else {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, true);
            BinaryBuffer.m50putFloatWPjWIpM(this.buffer, value.floatValue());
        }
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(Double value) {
        ByteBuffer byteBuffer = this.buffer;
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, false));
        } else {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, true);
            BinaryBuffer.m46putDoubleWPjWIpM(this.buffer, value.doubleValue());
        }
    }

    @Override // io.github.expo.modules.v2.records.writers.RecordWriter
    public void write(Object value, TypeDescriptor schema) {
        schema.getClass();
        TypeConverter<?> converter = schema.getConverter();
        converter.getClass();
        converter.mo120writeToBufferuOnPpUM(this.buffer, value);
    }
}
