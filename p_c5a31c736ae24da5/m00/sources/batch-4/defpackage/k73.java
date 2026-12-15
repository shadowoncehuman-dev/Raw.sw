package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k73 extends mr7 {
    public static final Pattern p;
    public final double[] h;
    public final Object i;
    public final i73 j;
    public final String k;
    public final String l;
    public final String m;
    public mr7 n;
    public Object o;

    static {
        Pattern patternCompile = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
        patternCompile.getClass();
        p = patternCompile;
    }

    public k73(ReadableMap readableMap) {
        double[] dArr;
        double[] dArr2;
        int[] iArr;
        super(null);
        ReadableArray array = readableMap.getArray("inputRange");
        int i = 0;
        if (array != null) {
            int size = array.size();
            dArr = new double[size];
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = array.getDouble(i2);
            }
        } else {
            dArr = new double[0];
        }
        this.h = dArr;
        this.l = readableMap.getString("extrapolateLeft");
        this.m = readableMap.getString("extrapolateRight");
        ReadableArray array2 = readableMap.getArray("outputRange");
        if ("color".equals(readableMap.getString("outputType"))) {
            this.j = i73.y;
            if (array2 != null) {
                int size2 = array2.size();
                iArr = new int[size2];
                while (i < size2) {
                    iArr[i] = array2.getInt(i);
                    i++;
                }
            } else {
                iArr = new int[0];
            }
            this.i = iArr;
            return;
        }
        if ((array2 != null ? array2.getType(0) : null) != ReadableType.String) {
            i73 i73Var = i73.x;
            if (array2 != null && array2.size() > 0 && array2.getType(0) != ReadableType.Number) {
                g12.g("InterpolationAnimatedNode", "Unsupported value type in interpolation outputRange: expected Number but got " + array2.getType(0) + ". This may indicate PlatformColor or other unsupported values are being used. Interpolation will not work correctly.");
                this.j = i73Var;
                this.i = new double[array2.size()];
                return;
            }
            this.j = i73Var;
            if (array2 != null) {
                int size3 = array2.size();
                dArr2 = new double[size3];
                while (i < size3) {
                    dArr2[i] = array2.getDouble(i);
                    i++;
                }
            } else {
                dArr2 = new double[0];
            }
            this.i = dArr2;
            return;
        }
        this.j = i73.z;
        int size4 = array2.size();
        double[][] dArr3 = new double[size4][];
        String string = array2.getString(0);
        string = string == null ? "" : string;
        Pattern pattern = p;
        Matcher matcher = pattern.matcher(string);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String strGroup = matcher.group();
            strGroup.getClass();
            arrayList.add(Double.valueOf(Double.parseDouble(strGroup)));
        }
        int size5 = arrayList.size();
        double[] dArr4 = new double[size5];
        int size6 = arrayList.size();
        for (int i3 = 0; i3 < size6; i3++) {
            dArr4[i3] = ((Number) arrayList.get(i3)).doubleValue();
        }
        dArr3[0] = dArr4;
        for (int i4 = 1; i4 < size4; i4++) {
            double[] dArr5 = new double[size5];
            String string2 = array2.getString(i4);
            Matcher matcher2 = pattern.matcher(string2 == null ? "" : string2);
            for (int i5 = 0; matcher2.find() && i5 < size5; i5++) {
                String strGroup2 = matcher2.group();
                strGroup2.getClass();
                dArr5[i5] = Double.parseDouble(strGroup2);
            }
            dArr3[i4] = dArr5;
        }
        this.i = dArr3;
        this.k = array2.getString(0);
    }

    public final void a(rb rbVar) {
        if (this.n != null) {
            a66.m("Parent already attached");
        } else if (rbVar instanceof mr7) {
            this.n = (mr7) rbVar;
        } else {
            p70.s("Parent is of an invalid type");
        }
    }

    public final void b(rb rbVar) {
        if (rbVar == this.n) {
            this.n = null;
        } else {
            p70.s("Invalid parent node provided");
        }
    }

    @Override // defpackage.mr7
    public final String c() {
        return "InterpolationAnimatedNode[" + ((rb) this).d + "] super: " + super.c();
    }

    public final void d() {
        String str;
        mr7 mr7Var = this.n;
        if (mr7Var != null) {
            double dF = mr7Var.f();
            i73 i73Var = this.j;
            int i = i73Var == null ? -1 : j73.a[i73Var.ordinal()];
            Object obj = this.i;
            double[] dArr = this.h;
            if (i == 1) {
                obj.getClass();
                double[] dArr2 = (double[]) obj;
                dArr.getClass();
                int iE0 = so4.E0(dF, dArr);
                int i2 = iE0 + 1;
                this.e = so4.G0(dF, dArr[iE0], dArr[i2], dArr2[iE0], dArr2[i2], this.l, this.m);
                return;
            }
            if (i == 2) {
                obj.getClass();
                int[] iArr = (int[]) obj;
                dArr.getClass();
                int iE1 = so4.E0(dF, dArr);
                int iB = iArr[iE1];
                int i3 = iE1 + 1;
                int i4 = iArr[i3];
                if (iB != i4) {
                    double d = dArr[iE1];
                    double d2 = dArr[i3];
                    if (d != d2) {
                        iB = dm0.b((float) ((dF - d) / (d2 - d)), iB, i4);
                    } else if (dF > d) {
                        iB = i4;
                    }
                }
                this.o = Integer.valueOf(iB);
                return;
            }
            if (i == 3 && (str = this.k) != null) {
                obj.getClass();
                double[][] dArr3 = (double[][]) obj;
                dArr.getClass();
                int iE2 = so4.E0(dF, dArr);
                StringBuffer stringBuffer = new StringBuffer(str.length());
                Matcher matcher = p.matcher(str);
                int i5 = 0;
                while (matcher.find()) {
                    double[] dArr4 = dArr3[iE2];
                    if (i5 >= dArr4.length) {
                        break;
                    }
                    int i6 = iE2 + 1;
                    StringBuffer stringBuffer2 = stringBuffer;
                    int i7 = i5;
                    double[][] dArr5 = dArr3;
                    double dG0 = so4.G0(dF, dArr[iE2], dArr[i6], dArr4[i5], dArr3[i6][i5], this.l, this.m);
                    int i8 = (int) dG0;
                    matcher.appendReplacement(stringBuffer2, ((double) i8) == dG0 ? String.valueOf(i8) : String.valueOf(dG0));
                    i5 = i7 + 1;
                    stringBuffer = stringBuffer2;
                    dArr3 = dArr5;
                }
                StringBuffer stringBuffer3 = stringBuffer;
                matcher.appendTail(stringBuffer3);
                String string = stringBuffer3.toString();
                string.getClass();
                this.o = string;
            }
        }
    }

    @Override // defpackage.mr7
    public final Object e() {
        return this.o;
    }
}
