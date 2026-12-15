package io.github.expo.modules.v2.types;

import defpackage.yk2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.converters.BoxedFloatConverter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(k = BinaryTag.LONG, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final /* synthetic */ class TypeConverterRegistry$simpleConvertersCache$1$4 extends yk2 implements Function1 {
    public static final TypeConverterRegistry$simpleConvertersCache$1$4 INSTANCE = new TypeConverterRegistry$simpleConvertersCache$1$4();

    public TypeConverterRegistry$simpleConvertersCache$1$4() {
        super(1, BoxedFloatConverter.class, "<init>", "<init>(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Boolean) obj).booleanValue());
    }

    public final BoxedFloatConverter invoke(boolean z) {
        return new BoxedFloatConverter(z);
    }
}
