package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0017J'\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\"\u001a\u00020#H\u0002¢\u0006\u0002\u0010$R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006%"}, d2 = {"Lio/github/expo/modules/v2/converters/ArrayConverter;", "T", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "<init>", "(Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;)V", "elementConverter", "", "elementClass", "Ljava/lang/Class;", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;",
    "getCodes-pj4Pta4", "()[I", "isPassthrough", "", "()Z", "fromJni", "value", "(Ljava/lang/Object;)[Ljava/lang/Object;", "toJni", "([Ljava/lang/Object;)Ljava/lang/Object;", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;[Ljava/lang/Object;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)[Ljava/lang/Object;", "newArray", "size", "", "(I)[Ljava/lang/Object;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ArrayConverter<T> extends TypeConverter<T[]> {
    private final Class<?> elementClass;
    private final TypeConverter<Object> elementConverter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayConverter(TypeDescriptor.Parametrized parametrized) {
        super(parametrized.isNullable());
        parametrized.getClass();
        TypeConverter<?> converter = parametrized.getParams()[0].getConverter();
        converter.getClass();
        this.elementConverter = converter;
        Class<?> componentType = parametrized.getJavaClass().getComponentType();
        componentType = (componentType == null || componentType.isPrimitive()) ? null : componentType;
        if (componentType != null) {
            this.elementClass = componentType;
        } else {
            p70.q(parametrized.getJavaClass().getName().concat(" is not an object-array class, so it declares no element type"));
            throw null;
        }
    }

    private final T[] newArray(int size) {
        Object objNewInstance = Array.newInstance(this.elementClass, size);
        objNewInstance.getClass();
        return (T[]) ((Object[]) objNewInstance);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public T[] fromJni(Object value) {
        if (value == null) {
            if (getIsNullable()) {
                return null;
            }
            p70.s(dr0.j("A non-nullable ", CppType.m204toStringimpl(TypeCodes.m239getHeadz4oZPQ(mo118getCodespj4Pta4())), " bridge value arrived as null"));
            return null;
        }
        T[] tArrNewArray = newArray(((List) value).size());
        int i = 0;
        if (this.elementConverter.isPassthrough()) {
            Iterator<T> it = ((Iterable) value).iterator();
            while (it.hasNext()) {
                tArrNewArray[i] = it.next();
                i++;
            }
        } else {
            Iterator<T> it2 = ((Iterable) value).iterator();
            while (it2.hasNext()) {
                tArrNewArray[i] = this.elementConverter.fromJni(it2.next());
                i++;
            }
        }
        return tArrNewArray;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: getCodes-pj4Pta4, reason: not valid java name */
    public int[] mo118getCodespj4Pta4() {
        return CppType.m202pluswHJnekk(CppType.m199nullableIpqU398(CppType.INSTANCE.m224getLISTz4oZPQ(), getIsNullable()), this.elementConverter.mo118getCodespj4Pta4());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc */
    public T[] mo119readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (getIsNullable() && !BinaryBuffer.m15getBooleanimpl(buf)) {
            return null;
        }
        int iM26getIntimpl = BinaryBuffer.m26getIntimpl(buf);
        T[] tArrNewArray = newArray(iM26getIntimpl);
        for (int i = 0; i < iM26getIntimpl; i++) {
            tArrNewArray[i] = this.elementConverter.mo119readFromBufferR_h_rCc(buf);
        }
        return tArrNewArray;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(T[] value) {
        if (this.elementConverter.isPassthrough()) {
            if (value != null) {
                return zk.x0(value);
            }
            return null;
        }
        if (value == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(value.length);
        for (T t : value) {
            arrayList.add(this.elementConverter.toJni(t));
        }
        return arrayList;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM, reason: not valid java name and from bridge method before code generation */
    public void mo120writeToBufferuOnPpUM(ByteBuffer buf, T[] value) {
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
        BinaryBuffer.m53putIntWPjWIpM(buf, value.length);
        for (T t : value) {
            this.elementConverter.mo120writeToBufferuOnPpUM(buf, t);
        }
    }
}
