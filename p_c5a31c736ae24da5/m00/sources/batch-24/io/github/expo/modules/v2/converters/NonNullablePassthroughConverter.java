package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lio/github/expo/modules/v2/converters/NonNullablePassthroughConverter;", "T", "", "Lio/github/expo/modules/v2/converters/PassthroughConverter;", "kind", "Lio/github/expo/modules/v2/types/CppType;", "<init>", "(I)V", "Lio/github/expo/modules/v2/converters/BooleanConverter;", "Lio/github/expo/modules/v2/converters/DoubleConverter;", "Lio/github/expo/modules/v2/converters/FloatConverter;", "Lio/github/expo/modules/v2/converters/IntConverter;", "Lio/github/expo/modules/v2/converters/LongConverter;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public abstract class NonNullablePassthroughConverter<T> extends PassthroughConverter<T> {
    private NonNullablePassthroughConverter(int i) {
        super(i, false, null);
    }

    public /* synthetic */ NonNullablePassthroughConverter(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
