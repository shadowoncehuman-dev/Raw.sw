package io.github.expo.modules.v2.types;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.SharedRef;
import io.github.expo.modules.v2.TypedArray;
import io.github.expo.modules.v2.cache.ClassCache;
import io.github.expo.modules.v2.converters.ArrayConverter;
import io.github.expo.modules.v2.converters.EnumConverter;
import io.github.expo.modules.v2.converters.JsHandleConverter;
import io.github.expo.modules.v2.converters.ListConverter;
import io.github.expo.modules.v2.converters.MapConverter;
import io.github.expo.modules.v2.converters.RecordConverter;
import io.github.expo.modules.v2.converters.SetConverter;
import io.github.expo.modules.v2.converters.SharedObjectConverter;
import io.github.expo.modules.v2.converters.SharedRefConverter;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.jsi.JavaScriptValue;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordType;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/github/expo/modules/v2/types/TypeConverterRegistry;", "", "<init>", "()V", "simpleConvertersCache", "Lio/github/expo/modules/v2/cache/ClassCache;", "converter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Simple;", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class TypeConverterRegistry {
    public static final TypeConverterRegistry INSTANCE = new TypeConverterRegistry();
    private static final ClassCache simpleConvertersCache;

    static {
        ClassCache.ClassCacheBuilder classCacheBuilder = new ClassCache.ClassCacheBuilder();
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Boolean.class, TypeConverterRegistry$simpleConvertersCache$1$1.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Integer.class, TypeConverterRegistry$simpleConvertersCache$1$2.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Long.class, TypeConverterRegistry$simpleConvertersCache$1$3.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Float.class, TypeConverterRegistry$simpleConvertersCache$1$4.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Double.class, TypeConverterRegistry$simpleConvertersCache$1$5.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(String.class, TypeConverterRegistry$simpleConvertersCache$1$6.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Unit.class, TypeConverterRegistry$simpleConvertersCache$1$7.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Object.class, TypeConverterRegistry$simpleConvertersCache$1$8.INSTANCE));
        CppType.Companion companion = CppType.INSTANCE;
        final int iM223getJS_VALUEz4oZPQ = companion.m223getJS_VALUEz4oZPQ();
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(JavaScriptValue.class, new Function1() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$simpleConvertersCache$lambda$1$$inlined$selectJsHandleConverter-mxgigVc$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }

            public final TypeConverter<Object> invoke(boolean z) {
                return new JsHandleConverter(iM223getJS_VALUEz4oZPQ, z, null);
            }
        }));
        final int iM222getJS_OBJECTz4oZPQ = companion.m222getJS_OBJECTz4oZPQ();
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(JavaScriptObject.class, new Function1() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$simpleConvertersCache$lambda$1$$inlined$selectJsHandleConverter-mxgigVc$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }

            public final TypeConverter<Object> invoke(boolean z) {
                return new JsHandleConverter(iM222getJS_OBJECTz4oZPQ, z, null);
            }
        }));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(TypedArray.class, TypeConverterRegistry$simpleConvertersCache$1$11.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(yn1.class, TypeConverterRegistry$simpleConvertersCache$1$12.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(File.class, TypeConverterRegistry$simpleConvertersCache$1$13.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(URL.class, TypeConverterRegistry$simpleConvertersCache$1$14.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(URI.class, TypeConverterRegistry$simpleConvertersCache$1$15.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(gu5.f(), TypeConverterRegistry$simpleConvertersCache$1$16.INSTANCE));
        simpleConvertersCache = classCacheBuilder.build();
    }

    private TypeConverterRegistry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypeConverter converter$lambda$2(Class cls, boolean z) {
        if (SharedObject.class.isAssignableFrom(cls)) {
            cls.getClass();
            return new SharedObjectConverter(SharedObjectRegistry.INSTANCE.m188classIdFortOptiM$react_release(cls), cls, z, null);
        }
        if (cls.isEnum()) {
            return new EnumConverter(cls, z);
        }
        RecordType<?> recordTypeTypeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release((Class<?>) cls);
        if (recordTypeTypeFor$react_release != null) {
            return new RecordConverter(recordTypeTypeFor$react_release, z);
        }
        p70.s(cls.getName().concat(" has no bridge type - describe it with a leaf class, a List/Map, a registered RecordCodec, or register a TypeConverter for it with TypeConverterRegistry.register"));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TypeConverter<?> converter(TypeDescriptor.Parametrized typeDescriptor) {
        Class<?> javaClass;
        typeDescriptor.getClass();
        Class<?> clsComponent1 = typeDescriptor.component1();
        if (SharedRef.class.isAssignableFrom(clsComponent1)) {
            clsComponent1.getClass();
            TypeDescriptor.ObjectLike[] params = typeDescriptor.getParams();
            params.getClass();
            TypeDescriptor.ObjectLike objectLike = params.length == 1 ? params[0] : null;
            TypeDescriptor.Simple simple = objectLike instanceof TypeDescriptor.Simple ? (TypeDescriptor.Simple) objectLike : null;
            if (simple != null && (javaClass = simple.getJavaClass()) != null) {
                return new SharedRefConverter(SharedObjectRegistry.INSTANCE.m188classIdFortOptiM$react_release(clsComponent1), javaClass, typeDescriptor.isNullable(), null);
            }
            p70.s("A SharedRef parameter must name the type it carries, as SharedRef<Something>");
            return null;
        }
        if (List.class.isAssignableFrom(clsComponent1)) {
            return new ListConverter(typeDescriptor);
        }
        if (Map.class.isAssignableFrom(clsComponent1)) {
            return new MapConverter(typeDescriptor);
        }
        if (Set.class.isAssignableFrom(clsComponent1)) {
            return new SetConverter(typeDescriptor);
        }
        if (Object[].class.isAssignableFrom(clsComponent1)) {
            return new ArrayConverter(typeDescriptor);
        }
        p70.s(clsComponent1.getName().concat(" has no bridge type — describe it with a leaf class, a List/Map, a registered RecordCodec, or register a TypeConverter for it with TypeConverterRegistry.register"));
        return null;
    }

    public final TypeConverter<?> converter(TypeDescriptor.Simple typeDescriptor) {
        typeDescriptor.getClass();
        Class<?> clsComponent1 = typeDescriptor.component1();
        boolean isNullable = typeDescriptor.getIsNullable();
        return simpleConvertersCache.getOrPut(clsComponent1, isNullable, new tp0(clsComponent1, isNullable, 1));
    }
}
