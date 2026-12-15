package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lio/github/expo/modules/v2/converters/DurationConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "Lyn1;", "", "isNullable", "<init>", "(Z)V", "", "value", "fromJni-LV8wdWc", "(Ljava/lang/Object;)Lyn1;", "fromJni", "toJni-BwNAW2A", "(Lyn1;)Ljava/lang/Object;", "toJni", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "buf", "", "writeToBuffer-W7fVSFM", "(Ljava/nio/ByteBuffer;Lyn1;)V", "writeToBuffer", "readFromBuffer-inQVWxQ", "(Ljava/nio/ByteBuffer;)Lyn1;", "readFromBuffer", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "codes", "isPassthrough", "()Z", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class DurationConverter extends TypeConverter<yn1> {
    public DurationConverter(boolean z) {
        super(z);
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: fromJni-LV8wdWc, reason: not valid java name and from bridge method before code generation */
    public yn1 fromJni(Object value) {
        if (value != null) {
            return new yn1(ak4.B(((Double) value).doubleValue(), bo1.B));
        }
        if (getIsNullable()) {
            return null;
        }
        p70.s(dr0.j("A non-nullable ", CppType.m204toStringimpl(TypeCodes.m239getHeadz4oZPQ(mo118getCodespj4Pta4())), " bridge value arrived as null"));
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: getCodes-pj4Pta4 */
    public int[] mo118getCodespj4Pta4() {
        return getIsNullable() ? CppType.m205toTypeCodespj4Pta4(CppType.m199nullableIpqU398(CppType.INSTANCE.m211getBOX_DOUBLEz4oZPQ(), true)) : CppType.m205toTypeCodespj4Pta4(CppType.INSTANCE.m216getDOUBLEz4oZPQ());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-inQVWxQ, reason: not valid java name and from bridge method before code generation */
    public yn1 mo119readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (!getIsNullable() || BinaryBuffer.m15getBooleanimpl(buf)) {
            return new yn1(ak4.B(BinaryBuffer.m19getDoubleimpl(buf), bo1.B));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: toJni-BwNAW2A, reason: not valid java name and from bridge method before code generation */
    public Object toJni(yn1 value) {
        if (value != null) {
            return Double.valueOf(yn1.h(value.x));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-W7fVSFM, reason: not valid java name and from bridge method before code generation */
    public void mo120writeToBufferuOnPpUM(ByteBuffer buf, yn1 value) {
        buf.getClass();
        if (getIsNullable()) {
            BinaryBuffer.m42putBooleanWPjWIpM(buf, value != null);
            if (value == null) {
                return;
            }
        } else if (value == null) {
            p70.s("Cannot encode null into a non-nullable slot");
            return;
        }
        BinaryBuffer.m46putDoubleWPjWIpM(buf, yn1.h(value.x));
    }
}
