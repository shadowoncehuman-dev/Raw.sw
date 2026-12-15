package io.github.expo.modules.v2.converters;

import defpackage.il0;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016J'\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u001d"}, d2 = {"Lio/github/expo/modules/v2/converters/SetConverter;", "T", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "<init>", "(Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;)V", "elementConverter", "", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "isPassthrough", "", "()Z", "fromJni", "value", "toJni", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/Set;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/Set;",
    "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class SetConverter<T> extends TypeConverter<Set<? extends T>> {
    private final TypeConverter<Object> elementConverter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetConverter(TypeDescriptor.Parametrized parametrized) {
        super(parametrized.isNullable());
        parametrized.getClass();
        TypeConverter<?> converter = parametrized.getParams()[0].getConverter();
        converter.getClass();
        this.elementConverter = converter;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Set<T> fromJni(Object value) {
        if (value == null) {
            if (getIsNullable()) {
                return null;
            }
            p70.s(dr0.j("A non-nullable ", CppType.m204toStringimpl(TypeCodes.m239getHeadz4oZPQ(mo118getCodespj4Pta4())), " bridge value arrived as null"));
            return null;
        }
        if (this.elementConverter.isPassthrough()) {
            HashSet hashSet = new HashSet();
            gl0.Z0((List) value, hashSet);
            return hashSet;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((List) value).iterator();
        while (it.hasNext()) {
            linkedHashSet.add(this.elementConverter.fromJni(it.next()));
        }
        return linkedHashSet;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: getCodes-pj4Pta4 */
    public int[] mo118getCodespj4Pta4() {
        return CppType.m202pluswHJnekk(CppType.m199nullableIpqU398(CppType.INSTANCE.m224getLISTz4oZPQ(), getIsNullable()), this.elementConverter.mo118getCodespj4Pta4());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc */
    public Set<T> mo119readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (getIsNullable() && !BinaryBuffer.m15getBooleanimpl(buf)) {
            return null;
        }
        int iM26getIntimpl = BinaryBuffer.m26getIntimpl(buf);
        HashSet hashSet = new HashSet(iM26getIntimpl);
        for (int i = 0; i < iM26getIntimpl; i++) {
            hashSet.add(this.elementConverter.mo119readFromBufferR_h_rCc(buf));
        }
        return hashSet;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(Set<? extends T> value) {
        if (this.elementConverter.isPassthrough()) {
            if (value != null) {
                return gl0.b1(value);
            }
            return null;
        }
        if (value == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(il0.j0(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(this.elementConverter.toJni(it.next()));
        }
        return arrayList;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM, reason: not valid java name and from bridge method before code generation */
    public void mo120writeToBufferuOnPpUM(ByteBuffer buf, Set<? extends T> value) {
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
        BinaryBuffer.m53putIntWPjWIpM(buf, value.size());
        Iterator<? extends T> it = value.iterator();
        while (it.hasNext()) {
            this.elementConverter.mo120writeToBufferuOnPpUM(buf, it.next());
        }
    }
}
