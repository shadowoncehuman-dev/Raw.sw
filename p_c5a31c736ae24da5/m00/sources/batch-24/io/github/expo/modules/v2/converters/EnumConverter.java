package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.Enumerable;
import io.github.expo.modules.v2.logging.Logger;
import io.github.expo.modules.v2.logging.PlatformLoggerKt;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001:\u0001'B#\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J\u0014\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u0010H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006("},
    d2 = {"Lio/github/expo/modules/v2/converters/EnumConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "enumClass", "Ljava/lang/Class;", "isNullable", "", "<init>", "(Ljava/lang/Class;Z)V", "constants", "", "[Ljava/lang/Enum;", "property", "Ljava/lang/reflect/Field;", "isIntBacked", "jsValues", "", "[Ljava/lang/Object;", "constantsByValue", "", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "isPassthrough", "()Z", "fromJni", "value", "toJni", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/lang/Enum;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/lang/Enum;", "entryOf", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class EnumConverter extends TypeConverter<Enum<?>> {
    private static final Companion Companion = new Companion(null);
    private static final Set<Class<?>> warnedEnums;
    private final Enum<?>[] constants;
    private final Map<Object, Enum<?>> constantsByValue;
    private final Class<? extends Enum<?>> enumClass;
    private final boolean isIntBacked;
    private final Object[] jsValues;
    private final Field property;

    static {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        warnedEnums = keySetViewNewKeySet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumConverter(Class<? extends Enum<?>> cls, boolean z) {
        Object objName;
        super(z);
        cls.getClass();
        this.enumClass = cls;
        if (!Enumerable.class.isAssignableFrom(cls) && warnedEnums.add(cls)) {
            Logger.warn$default(PlatformLoggerKt.getPlatformLogger(), cls.getName().concat(" does not implement io.github.expo.modules.v2.Enumerable. It crosses to JavaScript here, but R8 keeps an enum's entries and its property only when it does, so a release build may fail on it or send its entry names instead"), null, 2, null);
        }
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            p70.q(cls.getName().concat(" lost its entries to R8: an enum that crosses to JavaScript must implement io.github.expo.modules.v2.Enumerable"));
            throw null;
        }
        Enum<?>[] enumArr = (Enum[]) enumConstants;
        this.constants = enumArr;
        Field fieldPropertyOf = Companion.propertyOf(cls);
        this.property = fieldPropertyOf;
        this.isIntBacked = t73.d(fieldPropertyOf != null ? fieldPropertyOf.getType() : null, Integer.TYPE);
        int length = enumArr.length;
        Object[] objArr = new Object[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Field field = this.property;
            if (field == null || (objName = field.get(this.constants[i2])) == null) {
                objName = this.constants[i2].name();
            }
            objArr[i2] = objName;
        }
        this.jsValues = objArr;
        ArrayList arrayList = new ArrayList(length);
        int i3 = 0;
        while (i < length) {
            arrayList.add(new Pair(objArr[i], this.constants[i3]));
            i++;
            i3++;
        }
        this.constantsByValue = x14.a0(arrayList);
    }

    private final Enum<?> entryOf(Object value) {
        Enum<?> r0 = this.constantsByValue.get(value);
        if (r0 != null) {
            return r0;
        }
        throw new IllegalArgumentException("'" + value + "' is not a valid " + this.enumClass.getSimpleName() + ". Pass one of: " + zk.k0(this.jsValues, null, null, null, new i1(6, this), 31));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence entryOf$lambda$6(EnumConverter enumConverter, Object obj) {
        obj.getClass();
        if (enumConverter.isIntBacked) {
            return String.valueOf(obj);
        }
        return "'" + obj + "'";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Enum<?> fromJni(Object value) {
        if (value != null) {
            return entryOf(value);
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
        int iM199nullableIpqU398;
        if (this.isIntBacked) {
            iM199nullableIpqU398 = getIsNullable() ? CppType.m199nullableIpqU398(CppType.INSTANCE.m213getBOX_INTz4oZPQ(), true) : CppType.INSTANCE.m220getINTz4oZPQ();
        } else {
            iM199nullableIpqU398 = CppType.m199nullableIpqU398(CppType.INSTANCE.m230getSTRINGz4oZPQ(), getIsNullable());
        }
        return CppType.m205toTypeCodespj4Pta4(iM199nullableIpqU398);
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc */
    public Enum<?> mo119readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (!getIsNullable() || BinaryBuffer.m15getBooleanimpl(buf)) {
            return entryOf(this.isIntBacked ? Integer.valueOf(BinaryBuffer.m26getIntimpl(buf)) : BinaryBuffer.m37getStringimpl(buf));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(Enum<?> value) {
        if (value != null) {
            return this.jsValues[value.ordinal()];
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM, reason: avoid collision after fix types in other method and not valid java name and from bridge method before code generation */
    public void mo120writeToBufferuOnPpUM(ByteBuffer buf, Enum<?> value) {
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
        boolean z = this.isIntBacked;
        Object[] objArr = this.jsValues;
        if (z) {
            Object obj = objArr[value.ordinal()];
            obj.getClass();
            BinaryBuffer.m53putIntWPjWIpM(buf, ((Integer) obj).intValue());
        } else {
            Object obj2 = objArr[value.ordinal()];
            obj2.getClass();
            BinaryBuffer.m61putStringWPjWIpM(buf, (String) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\u0006R\u0018\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/github/expo/modules/v2/converters/EnumConverter$Companion;", "", "<init>", "()V", "warnedEnums", "", "Ljava/lang/Class;", "propertyOf", "Ljava/lang/reflect/Field;", "enumClass", "", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence propertyOf$lambda$2(Field field) {
            return bv0.i(field.getName(), ": ", field.getType().getSimpleName());
        }

        public final Field propertyOf(Class<? extends Enum<?>> enumClass) {
            enumClass.getClass();
            Field[] declaredFields = enumClass.getDeclaredFields();
            declaredFields.getClass();
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                    arrayList.add(field);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            Field field2 = (Field) gl0.T0(arrayList);
            if (field2 != null) {
                if (!t73.d(field2.getType(), String.class) && !t73.d(field2.getType(), Integer.TYPE)) {
                    field2 = null;
                }
                if (field2 != null) {
                    field2.setAccessible(true);
                    return field2;
                }
            }
            of7.i(enumClass.getName(), " cannot cross to JavaScript: an enum crosses by its entry names, or by the value of its only property when that property is a String or an Int, but it declares ", gl0.H0(arrayList, null, null, null, new a(), 31), ". Give it a single String or Int property, or remove its properties");
            return null;
        }

        private Companion() {
        }
    }
}
