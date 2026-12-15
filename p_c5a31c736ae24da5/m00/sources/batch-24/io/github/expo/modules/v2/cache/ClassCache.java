package io.github.expo.modules.v2.cache;

import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.converters.TypeConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\t\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lio/github/expo/modules/v2/cache/ClassCache;", "", "<init>", "()V", "", "isNullable", "Lio/github/expo/modules/v2/cache/Cache;", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "cache", "(Z)Lio/github/expo/modules/v2/cache/Cache;", "clazz", "value", "", "put", "(Ljava/lang/Class;ZLio/github/expo/modules/v2/converters/TypeConverter;)V", "get", "(Ljava/lang/Class;Z)Lio/github/expo/modules/v2/converters/TypeConverter;", "Lkotlin/Function0;", "defaultValue", "getOrPut", "(Ljava/lang/Class;ZLpj2;)Lio/github/expo/modules/v2/converters/TypeConverter;",
    "nullableCache", "Lio/github/expo/modules/v2/cache/Cache;", "ClassCacheBuilder", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ClassCache {
    private final Cache<Class<?>, TypeConverter<?>> nullableCache = new Cache<>();
    private final Cache<Class<?>, TypeConverter<?>> cache = new Cache<>();

    private final Cache<Class<?>, TypeConverter<?>> cache(boolean isNullable) {
        return isNullable ? this.nullableCache : this.cache;
    }

    public final TypeConverter<?> get(Class<?> clazz, boolean isNullable) {
        clazz.getClass();
        return cache(isNullable).get(clazz);
    }

    public final TypeConverter<?> getOrPut(Class<?> clazz, boolean isNullable, pj2 defaultValue) {
        clazz.getClass();
        defaultValue.getClass();
        return cache(isNullable).getOrPut(clazz, defaultValue);
    }

    public final void put(Class<?> clazz, boolean isNullable, TypeConverter<?> value) {
        clazz.getClass();
        value.getClass();
        cache(isNullable).put(clazz, value);
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ*\u0010\t\u001a\u00020\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rJ*\u0010\t\u001a\u00020\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u0010J\r\u0010\u0012\u001a\u00020\u0013*\u00020\u0006H\u0086\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lio/github/expo/modules/v2/cache/ClassCache$ClassCacheBuilder;", "", "<init>", "()V", "entries", "", "Lio/github/expo/modules/v2/cache/ClassCache$ClassCacheBuilder$Entry;", "build", "Lio/github/expo/modules/v2/cache/ClassCache;", "entry", "type", "Ljava/lang/Class;", "converter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "nullableConverter", "converterFactory", "Lkotlin/Function1;", "", "unaryPlus", "", "Entry", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class ClassCacheBuilder {
        private final List<Entry> entries = new ArrayList();

        /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B-\b\u0000\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lio/github/expo/modules/v2/cache/ClassCache$ClassCacheBuilder$Entry;", "", "type", "Ljava/lang/Class;", "converter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "nullableConverter", "<init>", "(Ljava/lang/Class;Lio/github/expo/modules/v2/converters/TypeConverter;Lio/github/expo/modules/v2/converters/TypeConverter;)V", "getType$react_release", "()Ljava/lang/Class;", "getConverter$react_release", "()Lio/github/expo/modules/v2/converters/TypeConverter;", "getNullableConverter$react_release", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
        public static final class Entry {
            private final TypeConverter<?> converter;
            private final TypeConverter<?> nullableConverter;
            private final Class<?> type;

            public Entry(Class<?> cls, TypeConverter<?> typeConverter, TypeConverter<?> typeConverter2) {
                cls.getClass();
                typeConverter.getClass();
                typeConverter2.getClass();
                this.type = cls;
                this.converter = typeConverter;
                this.nullableConverter = typeConverter2;
            }

            public final TypeConverter<?> getConverter$react_release() {
                return this.converter;
            }

            public final TypeConverter<?> getNullableConverter$react_release() {
                return this.nullableConverter;
            }

            public final Class<?> getType$react_release() {
                return this.type;
            }
        }

        public final ClassCache build() {
            ClassCache classCache = new ClassCache();
            for (Entry entry : this.entries) {
                classCache.put(entry.getType$react_release(), false, entry.getConverter$react_release());
                classCache.put(entry.getType$react_release(), true, entry.getNullableConverter$react_release());
            }
            return classCache;
        }

        public final Entry entry(Class<?> type, Function1 converterFactory) {
            type.getClass();
            converterFactory.getClass();
            return new Entry(type, (TypeConverter) converterFactory.invoke(Boolean.FALSE), (TypeConverter) converterFactory.invoke(Boolean.TRUE));
        }

        public final void unaryPlus(Entry entry) {
            entry.getClass();
            this.entries.add(entry);
        }

        public final Entry entry(Class<?> type, TypeConverter<?> converter, TypeConverter<?> nullableConverter) {
            type.getClass();
            converter.getClass();
            nullableConverter.getClass();
            return new Entry(type, converter, nullableConverter);
        }
    }
}
