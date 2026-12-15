package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.horcrux.svg.SVGLength;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ua6 {
    public final double a;
    public final SVGLength.UnitType b;

    public ua6(String str) {
        String strTrim = str.trim();
        int length = strTrim.length();
        int i = length - 1;
        if (length == 0 || strTrim.equals("normal")) {
            this.b = SVGLength.UnitType.UNKNOWN;
            this.a = 0.0d;
            return;
        }
        if (strTrim.codePointAt(i) == 37) {
            this.b = SVGLength.UnitType.PERCENTAGE;
            this.a = Double.valueOf(strTrim.substring(0, i)).doubleValue();
            return;
        }
        int i2 = length - 2;
        if (i2 <= 0) {
            this.b = SVGLength.UnitType.NUMBER;
            this.a = Double.valueOf(strTrim).doubleValue();
            return;
        }
        switch (strTrim.substring(i2)) {
            case "cm":
                this.b = SVGLength.UnitType.CM;
                length = i2;
                break;
            case "em":
                this.b = SVGLength.UnitType.EMS;
                length = i2;
                break;
            case "ex":
                this.b = SVGLength.UnitType.EXS;
                length = i2;
                break;
            case "in":
                this.b = SVGLength.UnitType.IN;
                length = i2;
                break;
            case "mm":
                this.b = SVGLength.UnitType.MM;
                length = i2;
                break;
            case "pc":
                this.b = SVGLength.UnitType.PC;
                length = i2;
                break;
            case "pt":
                this.b = SVGLength.UnitType.PT;
                length = i2;
                break;
            case "px":
                this.b = SVGLength.UnitType.NUMBER;
                length = i2;
                break;
            default:
                this.b = SVGLength.UnitType.NUMBER;
                break;
        }
        this.a = Double.valueOf(strTrim.substring(0, length)).doubleValue();
    }

    public static ArrayList a(Dynamic dynamic) {
        int i = ta6.a[dynamic.getType().ordinal()];
        if (i == 1) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new ua6(dynamic.asDouble()));
            return arrayList;
        }
        int i2 = 0;
        if (i == 2) {
            String[] strArrSplit = dynamic.asString().trim().replaceAll(",", " ").split(" ");
            ArrayList arrayList2 = new ArrayList(strArrSplit.length);
            int length = strArrSplit.length;
            while (i2 < length) {
                arrayList2.add(new ua6(strArrSplit[i2]));
                i2++;
            }
            return arrayList2;
        }
        if (i != 3) {
            return null;
        }
        ReadableArray readableArrayAsArray = dynamic.asArray();
        int size = readableArrayAsArray.size();
        ArrayList arrayList3 = new ArrayList(size);
        while (i2 < size) {
            arrayList3.add(b(readableArrayAsArray.getDynamic(i2)));
            i2++;
        }
        return arrayList3;
    }

    public static ua6 b(Dynamic dynamic) {
        int i = ta6.a[dynamic.getType().ordinal()];
        if (i != 1) {
            return i != 2 ? new ua6() : new ua6(dynamic.asString());
        }
        return new ua6(dynamic.asDouble());
    }

    public static String c(Dynamic dynamic) {
        int i = ta6.a[dynamic.getType().ordinal()];
        if (i == 1) {
            return String.valueOf(dynamic.asDouble());
        }
        if (i != 2) {
            return null;
        }
        return dynamic.asString();
    }

    public ua6(double d) {
        this.a = d;
        this.b = SVGLength.UnitType.NUMBER;
    }

    public ua6() {
        this.a = 0.0d;
        this.b = SVGLength.UnitType.UNKNOWN;
    }
}
