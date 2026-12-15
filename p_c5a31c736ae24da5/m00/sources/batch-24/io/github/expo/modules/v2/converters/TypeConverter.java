package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u0004\u0018\u00018\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\n\u0010\tJ!\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0018\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u0001*\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\u0014H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JE\u0010\u001d\u001a\u00020\r\"\b\b\u0001\u0010\u0001*\u00020\u0002*\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\r0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ;\u0010\u001f\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0014H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\u0004\u0010\"R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("},
    d2 = {"Lio/github/expo/modules/v2/converters/TypeConverter;", "T", "", "", "isNullable", "<init>", "(Z)V", "value", "fromJni", "(Ljava/lang/Object;)Ljava/lang/Object;", "toJni", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "buf", "", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)V", "writeToBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/lang/Object;", "readFromBuffer", "Lkotlin/Function1;", "readPayload", "readPresent-uOnPpUM", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "readPresent", "Lkotlin/Function2;", "writePayload", "writePresent-i6ZDxrg", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "writePresent", "convert", "handleNullable", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Z", "()Z", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "codes", "isPassthrough", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public abstract class TypeConverter<T> {
    private final boolean isNullable;

    public TypeConverter(boolean z) {
        this.isNullable = z;
    }

    public abstract T fromJni(Object value);

    /* JADX INFO: renamed from: getCodes-pj4Pta4 */
    public abstract int[] mo118getCodespj4Pta4();

    public final <T> T handleNullable(Object value, Function1 convert) {
        convert.getClass();
        if (value != null) {
            return (T) convert.invoke(value);
        }
        if (getIsNullable()) {
            return null;
        }
        p70.s(dr0.j("A non-nullable ", CppType.m204toStringimpl(TypeCodes.m239getHeadz4oZPQ(mo118getCodespj4Pta4())), " bridge value arrived as null"));
        return null;
    }

    /* JADX INFO: renamed from: isNullable, reason: from getter */
    public final boolean getIsNullable() {
        return this.isNullable;
    }

    public abstract boolean isPassthrough();

    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc */
    public abstract T mo119readFromBufferR_h_rCc(ByteBuffer buf);

    /* JADX INFO: renamed from: readPresent-uOnPpUM, reason: not valid java name */
    public final <T> T m156readPresentuOnPpUM(ByteBuffer byteBuffer, Function1 function1) {
        byteBuffer.getClass();
        function1.getClass();
        if (!getIsNullable() || BinaryBuffer.m15getBooleanimpl(byteBuffer)) {
            return (T) function1.invoke(BinaryBuffer.m9boximpl(byteBuffer));
        }
        return null;
    }

    public abstract Object toJni(T value);

    /* JADX INFO: renamed from: writePresent-i6ZDxrg, reason: not valid java name */
    public final <T> void m157writePresenti6ZDxrg(ByteBuffer byteBuffer, T t, Function2 function2) {
        byteBuffer.getClass();
        function2.getClass();
        if (getIsNullable()) {
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, t != null);
            if (t == null) {
                return;
            }
        } else if (t == null) {
            p70.s("Cannot encode null into a non-nullable slot");
            return;
        }
        function2.invoke(BinaryBuffer.m9boximpl(byteBuffer), t);
    }

    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM */
    public abstract void mo120writeToBufferuOnPpUM(ByteBuffer buf, T value);
}
