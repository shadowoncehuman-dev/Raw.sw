package expo.modules.image.records;

import defpackage.d37;
import defpackage.dr0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\rR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u0012\u0004\b!\u0010\u001f\u001a\u0004\b \u0010\rR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u0012\u0004\b$\u0010\u001f\u001a\u0004\b#\u0010\u0010¨\u0006&"}, d2 = {"Lexpo/modules/image/records/ImageLoadOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "maxWidth", "maxHeight", "tintColor", "<init>", "(IILjava/lang/Integer;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()I", "component2", "component3", "()Ljava/lang/Integer;",
    "copy", "(IILjava/lang/Integer;)Lexpo/modules/image/records/ImageLoadOptions;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMaxWidth", "getMaxWidth$annotations", "()V", "getMaxHeight", "getMaxHeight$annotations", "Ljava/lang/Integer;", "getTintColor", "getTintColor$annotations", "g03", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageLoadOptions implements Record, az4 {
    public int maxHeight;
    public int maxWidth;
    public Integer tintColor;

    public /* synthetic */ ImageLoadOptions(int i, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Integer.MIN_VALUE : i, (i3 & 2) != 0 ? Integer.MIN_VALUE : i2, (i3 & 4) != 0 ? null : num);
    }

    public static /* synthetic */ ImageLoadOptions copy$default(ImageLoadOptions imageLoadOptions, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = imageLoadOptions.maxWidth;
        }
        if ((i3 & 2) != 0) {
            i2 = imageLoadOptions.maxHeight;
        }
        if ((i3 & 4) != 0) {
            num = imageLoadOptions.tintColor;
        }
        return imageLoadOptions.copy(i, i2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTintColor() {
        return this.tintColor;
    }

    public final ImageLoadOptions copy(int maxWidth, int maxHeight, Integer tintColor) {
        return new ImageLoadOptions(maxWidth, maxHeight, tintColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageLoadOptions)) {
            return false;
        }
        ImageLoadOptions imageLoadOptions = (ImageLoadOptions) other;
        return this.maxWidth == imageLoadOptions.maxWidth && this.maxHeight == imageLoadOptions.maxHeight && t73.d(this.tintColor, imageLoadOptions.tintColor);
    }

    public zy4 getIntrospectionData() {
        return g03.a;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final Integer getTintColor() {
        return this.tintColor;
    }

    public int hashCode() {
        int iD = d37.d(this.maxHeight, Integer.hashCode(this.maxWidth) * 31, 31);
        Integer num = this.tintColor;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        int i = this.maxWidth;
        int i2 = this.maxHeight;
        Integer num = this.tintColor;
        StringBuilder sbN = dr0.n(i, "ImageLoadOptions(maxWidth=", i2, ", maxHeight=", ", tintColor=");
        sbN.append(num);
        sbN.append(")");
        return sbN.toString();
    }

    @Field
    public static /* synthetic */ void getMaxHeight$annotations() {
    }

    @Field
    public static /* synthetic */ void getMaxWidth$annotations() {
    }

    @Field
    public static /* synthetic */ void getTintColor$annotations() {
    }

    public ImageLoadOptions(int i, int i2, Integer num) {
        this.maxWidth = i;
        this.maxHeight = i2;
        this.tintColor = num;
    }

    public ImageLoadOptions() {
        this(0, 0, null, 7, null);
    }
}
