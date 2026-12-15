package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J!\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lio/github/expo/modules/v2/converters/PathConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "Ljava/nio/file/Path;", "isNullable", "", "<init>", "(Z)V", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "isPassthrough", "()Z", "fromJni", "value", "", "toJni", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/nio/file/Path;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/nio/file/Path;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class PathConverter extends TypeConverter<Path> {
    public PathConverter(boolean z) {
        super(z);
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Path fromJni(Object value) {
        if (value != null) {
            return lo4.k((String) value, new String[0]);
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
        return CppType.m205toTypeCodespj4Pta4(CppType.m199nullableIpqU398(CppType.INSTANCE.m230getSTRINGz4oZPQ(), getIsNullable()));
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc, reason: avoid collision after fix types in other method */
    public Path mo119readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (!getIsNullable() || BinaryBuffer.m15getBooleanimpl(buf)) {
            return lo4.k(BinaryBuffer.m37getStringimpl(buf), new String[0]);
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public /* bridge */ /* synthetic */ Object toJni(Path path) {
        return toJni2(lo4.j(path));
    }

    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM, reason: avoid collision after fix types in other method and not valid java name */
    public void m150writeToBufferuOnPpUM(ByteBuffer buf, Path value) {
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
        BinaryBuffer.m61putStringWPjWIpM(buf, value.toString());
    }

    /* JADX INFO: renamed from: toJni, reason: avoid collision after fix types in other method */
    public Object toJni2(Path value) {
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM */
    public /* bridge */ /* synthetic */ void mo120writeToBufferuOnPpUM(ByteBuffer byteBuffer, Path path) {
        m150writeToBufferuOnPpUM(byteBuffer, lo4.j(path));
    }
}
