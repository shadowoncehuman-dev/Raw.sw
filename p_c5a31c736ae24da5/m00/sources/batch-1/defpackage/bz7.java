package defpackage;

import com.horcrux.svg.SVGLength;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class bz7 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[SVGLength.UnitType.values().length];
        a = iArr;
        try {
            iArr[SVGLength.UnitType.EMS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[SVGLength.UnitType.EXS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[SVGLength.UnitType.CM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[SVGLength.UnitType.MM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[SVGLength.UnitType.IN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[SVGLength.UnitType.PT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[SVGLength.UnitType.PC.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
