package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kr0 {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(ow owVar, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = owVar.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = sh5.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && owVar.isInEditMode() && (owVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) owVar.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.J;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.J.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public static fr0 d(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        fr0 fr0Var = new fr0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? wh5.c : wh5.a);
        String[] strArr = g07.b;
        ir0 ir0Var = fr0Var.b;
        jr0 jr0Var = fr0Var.e;
        hr0 hr0Var = fr0Var.c;
        gr0 gr0Var = fr0Var.d;
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            er0 er0Var = new er0();
            er0Var.a = new int[10];
            er0Var.b = new int[10];
            er0Var.c = 0;
            er0Var.d = new int[10];
            er0Var.e = new float[10];
            er0Var.f = 0;
            er0Var.g = new int[5];
            er0Var.h = new String[5];
            er0Var.i = 0;
            er0Var.j = new int[4];
            er0Var.k = new boolean[4];
            er0Var.l = 0;
            hr0Var.getClass();
            gr0Var.getClass();
            jr0Var.getClass();
            int i3 = 0;
            while (i3 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = indexCount;
                switch (f.get(index)) {
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        i2 = i3;
                        er0Var.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.I));
                        continue;
                        i3 = i2 + 1;
                        indexCount = i4;
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = i3;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        i2 = i3;
                        er0Var.c(5, typedArrayObtainStyledAttributes.getString(index));
                        continue;
                        i3 = i2 + 1;
                        indexCount = i4;
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        i2 = i3;
                        er0Var.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, gr0Var.C));
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        i2 = i3;
                        er0Var.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, gr0Var.D));
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        i2 = i3;
                        er0Var.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.J));
                        break;
                    case 11:
                        i2 = i3;
                        er0Var.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.P));
                        break;
                    case 12:
                        i2 = i3;
                        er0Var.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.Q));
                        break;
                    case 13:
                        i2 = i3;
                        er0Var.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.M));
                        break;
                    case 14:
                        i2 = i3;
                        er0Var.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.O));
                        break;
                    case 15:
                        i2 = i3;
                        er0Var.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.R));
                        break;
                    case 16:
                        i2 = i3;
                        er0Var.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.N));
                        break;
                    case 17:
                        i2 = i3;
                        er0Var.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, gr0Var.d));
                        break;
                    case 18:
                        i2 = i3;
                        er0Var.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, gr0Var.e));
                        break;
                    case 19:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, gr0Var.f), 19);
                        break;
                    case 20:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, gr0Var.w), 20);
                        break;
                    case 21:
                        i2 = i3;
                        er0Var.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, gr0Var.c));
                        break;
                    case 22:
                        i2 = i3;
                        er0Var.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, ir0Var.a)]);
                        break;
                    case 23:
                        i2 = i3;
                        er0Var.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, gr0Var.b));
                        break;
                    case 24:
                        i2 = i3;
                        er0Var.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.F));
                        break;
                    case 27:
                        i2 = i3;
                        er0Var.b(27, typedArrayObtainStyledAttributes.getInt(index, gr0Var.E));
                        break;
                    case 28:
                        i2 = i3;
                        er0Var.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.G));
                        break;
                    case 31:
                        i2 = i3;
                        er0Var.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.K));
                        break;
                    case 34:
                        i2 = i3;
                        er0Var.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.H));
                        break;
                    case 37:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, gr0Var.x), 37);
                        break;
                    case 38:
                        i2 = i3;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, fr0Var.a);
                        fr0Var.a = resourceId;
                        er0Var.b(38, resourceId);
                        break;
                    case 39:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, gr0Var.U), 39);
                        break;
                    case 40:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, gr0Var.T), 40);
                        break;
                    case 41:
                        i2 = i3;
                        er0Var.b(41, typedArrayObtainStyledAttributes.getInt(index, gr0Var.V));
                        break;
                    case 42:
                        i2 = i3;
                        er0Var.b(42, typedArrayObtainStyledAttributes.getInt(index, gr0Var.W));
                        break;
                    case 43:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ir0Var.c), 43);
                        break;
                    case 44:
                        i2 = i3;
                        er0Var.d(44, true);
                        er0Var.a(typedArrayObtainStyledAttributes.getDimension(index, jr0Var.m), 44);
                        break;
                    case 45:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, jr0Var.b), 45);
                        break;
                    case 46:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, jr0Var.c), 46);
                        break;
                    case 47:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, jr0Var.d), 47);
                        break;
                    case 48:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, jr0Var.e), 48);
                        break;
                    case 49:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getDimension(index, jr0Var.f), 49);
                        break;
                    case 50:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getDimension(index, jr0Var.g), 50);
                        break;
                    case 51:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getDimension(index, jr0Var.i), 51);
                        break;
                    case 52:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getDimension(index, jr0Var.j), 52);
                        break;
                    case 53:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getDimension(index, jr0Var.k), 53);
                        break;
                    case 54:
                        i2 = i3;
                        er0Var.b(54, typedArrayObtainStyledAttributes.getInt(index, gr0Var.X));
                        break;
                    case 55:
                        i2 = i3;
                        er0Var.b(55, typedArrayObtainStyledAttributes.getInt(index, gr0Var.Y));
                        break;
                    case 56:
                        i2 = i3;
                        er0Var.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.Z));
                        break;
                    case 57:
                        i2 = i3;
                        er0Var.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.a0));
                        break;
                    case 58:
                        i2 = i3;
                        er0Var.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.b0));
                        break;
                    case 59:
                        i2 = i3;
                        er0Var.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.c0));
                        break;
                    case 60:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, jr0Var.a), 60);
                        break;
                    case 62:
                        i2 = i3;
                        er0Var.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.A));
                        break;
                    case 63:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, gr0Var.B), 63);
                        break;
                    case 64:
                        i2 = i3;
                        er0Var.b(64, f(typedArrayObtainStyledAttributes, index, hr0Var.a));
                        break;
                    case 65:
                        i2 = i3;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            er0Var.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            er0Var.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        break;
                    case 66:
                        i2 = i3;
                        er0Var.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, hr0Var.e), 67);
                        break;
                    case 68:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, ir0Var.d), 68);
                        break;
                    case 69:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 69);
                        break;
                    case 70:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 70);
                        break;
                    case 71:
                        i2 = i3;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i2 = i3;
                        er0Var.b(72, typedArrayObtainStyledAttributes.getInt(index, gr0Var.f0));
                        break;
                    case 73:
                        i2 = i3;
                        er0Var.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.g0));
                        break;
                    case 74:
                        i2 = i3;
                        er0Var.c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i2 = i3;
                        er0Var.d(75, typedArrayObtainStyledAttributes.getBoolean(index, gr0Var.n0));
                        break;
                    case 76:
                        i2 = i3;
                        er0Var.b(76, typedArrayObtainStyledAttributes.getInt(index, hr0Var.c));
                        break;
                    case 77:
                        i2 = i3;
                        er0Var.c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i2 = i3;
                        er0Var.b(78, typedArrayObtainStyledAttributes.getInt(index, ir0Var.b));
                        break;
                    case 79:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, hr0Var.d), 79);
                        break;
                    case 80:
                        i2 = i3;
                        er0Var.d(80, typedArrayObtainStyledAttributes.getBoolean(index, gr0Var.l0));
                        break;
                    case 81:
                        i2 = i3;
                        er0Var.d(81, typedArrayObtainStyledAttributes.getBoolean(index, gr0Var.m0));
                        break;
                    case 82:
                        i2 = i3;
                        er0Var.b(82, typedArrayObtainStyledAttributes.getInteger(index, hr0Var.b));
                        break;
                    case 83:
                        i2 = i3;
                        er0Var.b(83, f(typedArrayObtainStyledAttributes, index, jr0Var.h));
                        break;
                    case 84:
                        i2 = i3;
                        er0Var.b(84, typedArrayObtainStyledAttributes.getInteger(index, hr0Var.g));
                        break;
                    case 85:
                        i2 = i3;
                        er0Var.a(typedArrayObtainStyledAttributes.getFloat(index, hr0Var.f), 85);
                        break;
                    case 86:
                        i2 = i3;
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            hr0Var.i = resourceId2;
                            er0Var.b(89, resourceId2);
                            if (hr0Var.i != -1) {
                                er0Var.b(88, -2);
                            }
                        } else if (i5 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            hr0Var.h = string;
                            er0Var.c(90, string);
                            if (hr0Var.h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                hr0Var.i = resourceId3;
                                er0Var.b(89, resourceId3);
                                er0Var.b(88, -2);
                            } else {
                                er0Var.b(88, -1);
                            }
                        } else {
                            er0Var.b(88, typedArrayObtainStyledAttributes.getInteger(index, hr0Var.i));
                        }
                        break;
                    case 87:
                        i2 = i3;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = i3;
                        er0Var.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.L));
                        break;
                    case 94:
                        i2 = i3;
                        er0Var.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gr0Var.S));
                        break;
                    case 95:
                        i2 = i3;
                        g(er0Var, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = i3;
                        g(er0Var, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = i3;
                        er0Var.b(97, typedArrayObtainStyledAttributes.getInt(index, gr0Var.o0));
                        break;
                    case 98:
                        i2 = i3;
                        int i6 = lg4.N;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            fr0Var.a = typedArrayObtainStyledAttributes.getResourceId(index, fr0Var.a);
                        }
                        break;
                    case 99:
                        i2 = i3;
                        er0Var.d(99, typedArrayObtainStyledAttributes.getBoolean(index, gr0Var.g));
                        break;
                }
                i3 = i2 + 1;
                indexCount = i4;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        hr0Var.getClass();
                        gr0Var.getClass();
                        jr0Var.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        gr0Var.p = f(typedArrayObtainStyledAttributes, index2, gr0Var.p);
                        continue;
                        i7++;
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        i = indexCount2;
                        gr0Var.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.I);
                        continue;
                        i7++;
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        i = indexCount2;
                        gr0Var.o = f(typedArrayObtainStyledAttributes, index2, gr0Var.o);
                        continue;
                        i7++;
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        i = indexCount2;
                        gr0Var.n = f(typedArrayObtainStyledAttributes, index2, gr0Var.n);
                        continue;
                        i7++;
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        i = indexCount2;
                        gr0Var.y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                        i7++;
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        i = indexCount2;
                        gr0Var.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, gr0Var.C);
                        continue;
                        i7++;
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        i = indexCount2;
                        gr0Var.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, gr0Var.D);
                        continue;
                        i7++;
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        i = indexCount2;
                        gr0Var.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.J);
                        continue;
                        i7++;
                        break;
                    case 9:
                        i = indexCount2;
                        gr0Var.v = f(typedArrayObtainStyledAttributes, index2, gr0Var.v);
                        continue;
                        i7++;
                        break;
                    case 10:
                        i = indexCount2;
                        gr0Var.u = f(typedArrayObtainStyledAttributes, index2, gr0Var.u);
                        continue;
                        i7++;
                        break;
                    case 11:
                        i = indexCount2;
                        gr0Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.P);
                        continue;
                        i7++;
                        break;
                    case 12:
                        i = indexCount2;
                        gr0Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.Q);
                        continue;
                        i7++;
                        break;
                    case 13:
                        i = indexCount2;
                        gr0Var.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.M);
                        continue;
                        i7++;
                        break;
                    case 14:
                        i = indexCount2;
                        gr0Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.O);
                        continue;
                        i7++;
                        break;
                    case 15:
                        i = indexCount2;
                        gr0Var.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.R);
                        continue;
                        i7++;
                        break;
                    case 16:
                        i = indexCount2;
                        gr0Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.N);
                        continue;
                        i7++;
                        break;
                    case 17:
                        i = indexCount2;
                        gr0Var.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, gr0Var.d);
                        continue;
                        i7++;
                        break;
                    case 18:
                        i = indexCount2;
                        gr0Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, gr0Var.e);
                        continue;
                        i7++;
                        break;
                    case 19:
                        i = indexCount2;
                        gr0Var.f = typedArrayObtainStyledAttributes.getFloat(index2, gr0Var.f);
                        continue;
                        i7++;
                        break;
                    case 20:
                        i = indexCount2;
                        gr0Var.w = typedArrayObtainStyledAttributes.getFloat(index2, gr0Var.w);
                        continue;
                        i7++;
                        break;
                    case 21:
                        i = indexCount2;
                        gr0Var.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, gr0Var.c);
                        continue;
                        i7++;
                        break;
                    case 22:
                        i = indexCount2;
                        int i8 = typedArrayObtainStyledAttributes.getInt(index2, ir0Var.a);
                        ir0Var.a = i8;
                        ir0Var.a = iArr[i8];
                        continue;
                        i7++;
                        break;
                    case 23:
                        i = indexCount2;
                        gr0Var.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, gr0Var.b);
                        continue;
                        i7++;
                        break;
                    case 24:
                        i = indexCount2;
                        gr0Var.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.F);
                        continue;
                        i7++;
                        break;
                    case 25:
                        i = indexCount2;
                        gr0Var.h = f(typedArrayObtainStyledAttributes, index2, gr0Var.h);
                        continue;
                        i7++;
                        break;
                    case 26:
                        i = indexCount2;
                        gr0Var.i = f(typedArrayObtainStyledAttributes, index2, gr0Var.i);
                        continue;
                        i7++;
                        break;
                    case 27:
                        i = indexCount2;
                        gr0Var.E = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.E);
                        continue;
                        i7++;
                        break;
                    case 28:
                        i = indexCount2;
                        gr0Var.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.G);
                        continue;
                        i7++;
                        break;
                    case 29:
                        i = indexCount2;
                        gr0Var.j = f(typedArrayObtainStyledAttributes, index2, gr0Var.j);
                        continue;
                        i7++;
                        break;
                    case 30:
                        i = indexCount2;
                        gr0Var.k = f(typedArrayObtainStyledAttributes, index2, gr0Var.k);
                        continue;
                        i7++;
                        break;
                    case 31:
                        i = indexCount2;
                        gr0Var.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.K);
                        continue;
                        i7++;
                        break;
                    case 32:
                        i = indexCount2;
                        gr0Var.s = f(typedArrayObtainStyledAttributes, index2, gr0Var.s);
                        continue;
                        i7++;
                        break;
                    case 33:
                        i = indexCount2;
                        gr0Var.t = f(typedArrayObtainStyledAttributes, index2, gr0Var.t);
                        continue;
                        i7++;
                        break;
                    case 34:
                        i = indexCount2;
                        gr0Var.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.H);
                        continue;
                        i7++;
                        break;
                    case 35:
                        i = indexCount2;
                        gr0Var.m = f(typedArrayObtainStyledAttributes, index2, gr0Var.m);
                        continue;
                        i7++;
                        break;
                    case 36:
                        i = indexCount2;
                        gr0Var.l = f(typedArrayObtainStyledAttributes, index2, gr0Var.l);
                        continue;
                        i7++;
                        break;
                    case 37:
                        i = indexCount2;
                        gr0Var.x = typedArrayObtainStyledAttributes.getFloat(index2, gr0Var.x);
                        continue;
                        i7++;
                        break;
                    case 38:
                        i = indexCount2;
                        fr0Var.a = typedArrayObtainStyledAttributes.getResourceId(index2, fr0Var.a);
                        continue;
                        i7++;
                        break;
                    case 39:
                        i = indexCount2;
                        gr0Var.U = typedArrayObtainStyledAttributes.getFloat(index2, gr0Var.U);
                        continue;
                        i7++;
                        break;
                    case 40:
                        i = indexCount2;
                        gr0Var.T = typedArrayObtainStyledAttributes.getFloat(index2, gr0Var.T);
                        continue;
                        i7++;
                        break;
                    case 41:
                        i = indexCount2;
                        gr0Var.V = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.V);
                        continue;
                        i7++;
                        break;
                    case 42:
                        i = indexCount2;
                        gr0Var.W = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.W);
                        continue;
                        i7++;
                        break;
                    case 43:
                        i = indexCount2;
                        ir0Var.c = typedArrayObtainStyledAttributes.getFloat(index2, ir0Var.c);
                        continue;
                        i7++;
                        break;
                    case 44:
                        i = indexCount2;
                        jr0Var.l = true;
                        jr0Var.m = typedArrayObtainStyledAttributes.getDimension(index2, jr0Var.m);
                        continue;
                        i7++;
                        break;
                    case 45:
                        i = indexCount2;
                        jr0Var.b = typedArrayObtainStyledAttributes.getFloat(index2, jr0Var.b);
                        continue;
                        i7++;
                        break;
                    case 46:
                        i = indexCount2;
                        jr0Var.c = typedArrayObtainStyledAttributes.getFloat(index2, jr0Var.c);
                        continue;
                        i7++;
                        break;
                    case 47:
                        i = indexCount2;
                        jr0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, jr0Var.d);
                        continue;
                        i7++;
                        break;
                    case 48:
                        i = indexCount2;
                        jr0Var.e = typedArrayObtainStyledAttributes.getFloat(index2, jr0Var.e);
                        continue;
                        i7++;
                        break;
                    case 49:
                        i = indexCount2;
                        jr0Var.f = typedArrayObtainStyledAttributes.getDimension(index2, jr0Var.f);
                        continue;
                        i7++;
                        break;
                    case 50:
                        i = indexCount2;
                        jr0Var.g = typedArrayObtainStyledAttributes.getDimension(index2, jr0Var.g);
                        continue;
                        i7++;
                        break;
                    case 51:
                        i = indexCount2;
                        jr0Var.i = typedArrayObtainStyledAttributes.getDimension(index2, jr0Var.i);
                        continue;
                        i7++;
                        break;
                    case 52:
                        i = indexCount2;
                        jr0Var.j = typedArrayObtainStyledAttributes.getDimension(index2, jr0Var.j);
                        continue;
                        i7++;
                        break;
                    case 53:
                        i = indexCount2;
                        jr0Var.k = typedArrayObtainStyledAttributes.getDimension(index2, jr0Var.k);
                        continue;
                        i7++;
                        break;
                    case 54:
                        i = indexCount2;
                        gr0Var.X = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.X);
                        continue;
                        i7++;
                        break;
                    case 55:
                        i = indexCount2;
                        gr0Var.Y = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.Y);
                        continue;
                        i7++;
                        break;
                    case 56:
                        i = indexCount2;
                        gr0Var.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.Z);
                        continue;
                        i7++;
                        break;
                    case 57:
                        i = indexCount2;
                        gr0Var.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.a0);
                        continue;
                        i7++;
                        break;
                    case 58:
                        i = indexCount2;
                        gr0Var.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.b0);
                        continue;
                        i7++;
                        break;
                    case 59:
                        i = indexCount2;
                        gr0Var.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.c0);
                        continue;
                        i7++;
                        break;
                    case 60:
                        i = indexCount2;
                        jr0Var.a = typedArrayObtainStyledAttributes.getFloat(index2, jr0Var.a);
                        continue;
                        i7++;
                        break;
                    case 61:
                        i = indexCount2;
                        gr0Var.z = f(typedArrayObtainStyledAttributes, index2, gr0Var.z);
                        continue;
                        i7++;
                        break;
                    case 62:
                        i = indexCount2;
                        gr0Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.A);
                        continue;
                        i7++;
                        break;
                    case 63:
                        i = indexCount2;
                        gr0Var.B = typedArrayObtainStyledAttributes.getFloat(index2, gr0Var.B);
                        continue;
                        i7++;
                        break;
                    case 64:
                        i = indexCount2;
                        hr0Var.a = f(typedArrayObtainStyledAttributes, index2, hr0Var.a);
                        continue;
                        i7++;
                        break;
                    case 65:
                        i = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            hr0Var.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            hr0Var.getClass();
                        }
                        i7++;
                        break;
                    case 66:
                        i = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        hr0Var.getClass();
                        continue;
                        i7++;
                        break;
                    case 67:
                        i = indexCount2;
                        hr0Var.e = typedArrayObtainStyledAttributes.getFloat(index2, hr0Var.e);
                        break;
                    case 68:
                        i = indexCount2;
                        ir0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, ir0Var.d);
                        break;
                    case 69:
                        i = indexCount2;
                        gr0Var.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i = indexCount2;
                        gr0Var.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = indexCount2;
                        gr0Var.f0 = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.f0);
                        break;
                    case 73:
                        i = indexCount2;
                        gr0Var.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.g0);
                        break;
                    case 74:
                        i = indexCount2;
                        gr0Var.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        gr0Var.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, gr0Var.n0);
                        break;
                    case 76:
                        i = indexCount2;
                        hr0Var.c = typedArrayObtainStyledAttributes.getInt(index2, hr0Var.c);
                        break;
                    case 77:
                        i = indexCount2;
                        gr0Var.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        ir0Var.b = typedArrayObtainStyledAttributes.getInt(index2, ir0Var.b);
                        break;
                    case 79:
                        i = indexCount2;
                        hr0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, hr0Var.d);
                        break;
                    case 80:
                        i = indexCount2;
                        gr0Var.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, gr0Var.l0);
                        break;
                    case 81:
                        i = indexCount2;
                        gr0Var.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, gr0Var.m0);
                        break;
                    case 82:
                        i = indexCount2;
                        hr0Var.b = typedArrayObtainStyledAttributes.getInteger(index2, hr0Var.b);
                        break;
                    case 83:
                        i = indexCount2;
                        jr0Var.h = f(typedArrayObtainStyledAttributes, index2, jr0Var.h);
                        break;
                    case 84:
                        i = indexCount2;
                        hr0Var.g = typedArrayObtainStyledAttributes.getInteger(index2, hr0Var.g);
                        break;
                    case 85:
                        i = indexCount2;
                        hr0Var.f = typedArrayObtainStyledAttributes.getFloat(index2, hr0Var.f);
                        break;
                    case 86:
                        i = indexCount2;
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            hr0Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i9 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            hr0Var.h = string2;
                            if (string2.indexOf("/") > 0) {
                                hr0Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, hr0Var.i);
                        }
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 91:
                        i = indexCount2;
                        gr0Var.q = f(typedArrayObtainStyledAttributes, index2, gr0Var.q);
                        break;
                    case 92:
                        i = indexCount2;
                        gr0Var.r = f(typedArrayObtainStyledAttributes, index2, gr0Var.r);
                        break;
                    case 93:
                        i = indexCount2;
                        gr0Var.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.L);
                        break;
                    case 94:
                        i = indexCount2;
                        gr0Var.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, gr0Var.S);
                        break;
                    case 95:
                        i = indexCount2;
                        g(gr0Var, typedArrayObtainStyledAttributes, index2, 0);
                        continue;
                        i7++;
                        break;
                    case 96:
                        i = indexCount2;
                        g(gr0Var, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        gr0Var.o0 = typedArrayObtainStyledAttributes.getInt(index2, gr0Var.o0);
                        break;
                }
                i7++;
            }
            if (gr0Var.j0 != null) {
                gr0Var.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return fr0Var;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public static void g(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        if (obj == null) {
            return;
        }
        int i3 = typedArray.peekValue(i).type;
        boolean z = true;
        int i4 = 0;
        if (i3 != 3) {
            if (i3 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize == -4) {
                    i4 = -2;
                } else if (dimensionPixelSize == -3 || !(dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                    z = false;
                } else {
                    z = false;
                    i4 = dimensionPixelSize;
                }
            } else {
                dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
                z = false;
                i4 = dimensionPixelSize;
            }
            if (obj instanceof zq0) {
                zq0 zq0Var = (zq0) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) zq0Var).width = i4;
                    zq0Var.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) zq0Var).height = i4;
                    zq0Var.X = z;
                    return;
                }
            }
            if (obj instanceof gr0) {
                gr0 gr0Var = (gr0) obj;
                if (i2 == 0) {
                    gr0Var.b = i4;
                    gr0Var.l0 = z;
                    return;
                } else {
                    gr0Var.c = i4;
                    gr0Var.m0 = z;
                    return;
                }
            }
            if (obj instanceof er0) {
                er0 er0Var = (er0) obj;
                if (i2 == 0) {
                    er0Var.b(23, i4);
                    er0Var.d(80, z);
                    return;
                } else {
                    er0Var.b(21, i4);
                    er0Var.d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof zq0) {
                    zq0 zq0Var2 = (zq0) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) zq0Var2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) zq0Var2).height = 0;
                    }
                    h(zq0Var2, strTrim2);
                    return;
                }
                if (obj instanceof gr0) {
                    ((gr0) obj).y = strTrim2;
                    return;
                } else {
                    if (obj instanceof er0) {
                        ((er0) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof zq0) {
                        zq0 zq0Var3 = (zq0) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) zq0Var3).width = 0;
                            zq0Var3.H = f2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) zq0Var3).height = 0;
                            zq0Var3.I = f2;
                            return;
                        }
                    }
                    if (obj instanceof gr0) {
                        gr0 gr0Var2 = (gr0) obj;
                        if (i2 == 0) {
                            gr0Var2.b = 0;
                            gr0Var2.U = f2;
                            return;
                        } else {
                            gr0Var2.c = 0;
                            gr0Var2.T = f2;
                            return;
                        }
                    }
                    if (obj instanceof er0) {
                        er0 er0Var2 = (er0) obj;
                        if (i2 == 0) {
                            er0Var2.b(23, 0);
                            er0Var2.a(f2, 39);
                            return;
                        } else {
                            er0Var2.b(21, 0);
                            er0Var2.a(f2, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof zq0) {
                        zq0 zq0Var4 = (zq0) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) zq0Var4).width = 0;
                            zq0Var4.R = fMax;
                            zq0Var4.L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) zq0Var4).height = 0;
                            zq0Var4.S = fMax;
                            zq0Var4.M = 2;
                            return;
                        }
                    }
                    if (obj instanceof gr0) {
                        gr0 gr0Var3 = (gr0) obj;
                        if (i2 == 0) {
                            gr0Var3.b = 0;
                            gr0Var3.d0 = fMax;
                            gr0Var3.X = 2;
                            return;
                        } else {
                            gr0Var3.c = 0;
                            gr0Var3.e0 = fMax;
                            gr0Var3.Y = 2;
                            return;
                        }
                    }
                    if (obj instanceof er0) {
                        er0 er0Var3 = (er0) obj;
                        if (i2 == 0) {
                            er0Var3.b(23, 0);
                            er0Var3.b(54, 2);
                        } else {
                            er0Var3.b(21, 0);
                            er0Var3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void h(zq0 zq0Var, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = 0;
            int i2 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i2 = i;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (i2 == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        zq0Var.G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashMap map;
        InvocationTargetException e2;
        NoSuchMethodException e3;
        IllegalAccessException e4;
        String resourceEntryName;
        kr0 kr0Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = kr0Var.c;
        HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb.append(resourceEntryName);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (kr0Var.b && id == -1) {
                    of7.n("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (map2.containsKey(Integer.valueOf(id))) {
                        hashSet2.remove(Integer.valueOf(id));
                        fr0 fr0Var = (fr0) map2.get(Integer.valueOf(id));
                        if (fr0Var != null) {
                            ir0 ir0Var = fr0Var.b;
                            gr0 gr0Var = fr0Var.d;
                            jr0 jr0Var = fr0Var.e;
                            if (childAt instanceof ow) {
                                gr0Var.h0 = 1;
                                ow owVar = (ow) childAt;
                                owVar.setId(id);
                                owVar.setType(gr0Var.f0);
                                owVar.setMargin(gr0Var.g0);
                                owVar.setAllowsGoneWidget(gr0Var.n0);
                                int[] iArr = gr0Var.i0;
                                if (iArr != null) {
                                    owVar.setReferencedIds(iArr);
                                } else {
                                    String str = gr0Var.j0;
                                    if (str != null) {
                                        int[] iArrC = c(owVar, str);
                                        gr0Var.i0 = iArrC;
                                        owVar.setReferencedIds(iArrC);
                                    }
                                }
                            }
                            zq0 zq0Var = (zq0) childAt.getLayoutParams();
                            zq0Var.a();
                            fr0Var.a(zq0Var);
                            HashMap map3 = fr0Var.f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map3.keySet()) {
                                tq0 tq0Var = (tq0) map3.get(str2);
                                HashSet hashSet3 = hashSet2;
                                String strI = !tq0Var.a ? dr0.i("set", str2) : str2;
                                int i3 = i2;
                                try {
                                    int iY = bv0.y(tq0Var.b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    try {
                                        switch (iY) {
                                            case 0:
                                                map = map3;
                                                cls.getMethod(strI, cls3).invoke(childAt, Integer.valueOf(tq0Var.c));
                                                break;
                                            case 1:
                                                map = map3;
                                                cls.getMethod(strI, cls2).invoke(childAt, Float.valueOf(tq0Var.d));
                                                break;
                                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                                map = map3;
                                                cls.getMethod(strI, cls3).invoke(childAt, Integer.valueOf(tq0Var.g));
                                                break;
                                            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                                Method method = cls.getMethod(strI, Drawable.class);
                                                map = map3;
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(tq0Var.g);
                                                method.invoke(childAt, colorDrawable);
                                                break;
                                            case ma5.LONG_FIELD_NUMBER /* 4 */:
                                                cls.getMethod(strI, CharSequence.class).invoke(childAt, tq0Var.e);
                                                map = map3;
                                                break;
                                            case ma5.STRING_FIELD_NUMBER /* 5 */:
                                                cls.getMethod(strI, Boolean.TYPE).invoke(childAt, Boolean.valueOf(tq0Var.f));
                                                map = map3;
                                                break;
                                            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                                cls.getMethod(strI, cls2).invoke(childAt, Float.valueOf(tq0Var.d));
                                                map = map3;
                                                break;
                                            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                                cls.getMethod(strI, cls3).invoke(childAt, Integer.valueOf(tq0Var.c));
                                                map = map3;
                                                break;
                                            default:
                                                map = map3;
                                                break;
                                        }
                                    } catch (IllegalAccessException e5) {
                                        e4 = e5;
                                        StringBuilder sbN = bv0.n(" Custom Attribute \"", str2, "\" not found on ");
                                        sbN.append(cls.getName());
                                        Log.e("TransitionLayout", sbN.toString(), e4);
                                    } catch (NoSuchMethodException e6) {
                                        e3 = e6;
                                        Log.e("TransitionLayout", cls.getName() + " must have a method " + strI, e3);
                                    } catch (InvocationTargetException e7) {
                                        e2 = e7;
                                        StringBuilder sbN2 = bv0.n(" Custom Attribute \"", str2, "\" not found on ");
                                        sbN2.append(cls.getName());
                                        Log.e("TransitionLayout", sbN2.toString(), e2);
                                    }
                                } catch (IllegalAccessException e8) {
                                    e4 = e8;
                                    map = map3;
                                } catch (NoSuchMethodException e9) {
                                    e3 = e9;
                                    map = map3;
                                } catch (InvocationTargetException e10) {
                                    e2 = e10;
                                    map = map3;
                                }
                                hashSet2 = hashSet3;
                                i2 = i3;
                                map3 = map;
                            }
                            hashSet = hashSet2;
                            i = i2;
                            childAt.setLayoutParams(zq0Var);
                            if (ir0Var.b == 0) {
                                childAt.setVisibility(ir0Var.a);
                            }
                            childAt.setAlpha(ir0Var.c);
                            childAt.setRotation(jr0Var.a);
                            childAt.setRotationX(jr0Var.b);
                            childAt.setRotationY(jr0Var.c);
                            childAt.setScaleX(jr0Var.d);
                            childAt.setScaleY(jr0Var.e);
                            if (jr0Var.h != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(jr0Var.h);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(jr0Var.f)) {
                                    childAt.setPivotX(jr0Var.f);
                                }
                                if (!Float.isNaN(jr0Var.g)) {
                                    childAt.setPivotY(jr0Var.g);
                                }
                            }
                            childAt.setTranslationX(jr0Var.i);
                            childAt.setTranslationY(jr0Var.j);
                            childAt.setTranslationZ(jr0Var.k);
                            if (jr0Var.l) {
                                childAt.setElevation(jr0Var.m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i2;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i2 = i + 1;
                kr0Var = this;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            i = i2;
            i2 = i + 1;
            kr0Var = this;
            hashSet2 = hashSet;
        }
        for (Integer num : hashSet2) {
            fr0 fr0Var2 = (fr0) map2.get(num);
            if (fr0Var2 != null) {
                gr0 gr0Var2 = fr0Var2.d;
                if (gr0Var2.h0 == 1) {
                    ow owVar2 = new ow(constraintLayout.getContext());
                    owVar2.setVisibility(8);
                    owVar2.setId(num.intValue());
                    int[] iArr2 = gr0Var2.i0;
                    if (iArr2 != null) {
                        owVar2.setReferencedIds(iArr2);
                    } else {
                        String str3 = gr0Var2.j0;
                        if (str3 != null) {
                            int[] iArrC2 = c(owVar2, str3);
                            gr0Var2.i0 = iArrC2;
                            owVar2.setReferencedIds(iArrC2);
                        }
                    }
                    owVar2.setType(gr0Var2.f0);
                    owVar2.setMargin(gr0Var2.g0);
                    zq0 zq0VarA = ConstraintLayout.a();
                    owVar2.i();
                    fr0Var2.a(zq0VarA);
                    constraintLayout.addView(owVar2, zq0VarA);
                }
                if (gr0Var2.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    zq0 zq0VarA2 = ConstraintLayout.a();
                    fr0Var2.a(zq0VarA2);
                    constraintLayout.addView(guideline, zq0VarA2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof xq0) {
                ((xq0) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        HashMap map;
        int i2;
        kr0 kr0Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = kr0Var.c;
        map2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            zq0 zq0Var = (zq0) childAt.getLayoutParams();
            int id = childAt.getId();
            if (kr0Var.b && id == -1) {
                of7.n("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new fr0());
            }
            fr0 fr0Var = (fr0) map2.get(Integer.valueOf(id));
            if (fr0Var == null) {
                i = childCount;
                map = map2;
                i2 = i3;
            } else {
                ir0 ir0Var = fr0Var.b;
                gr0 gr0Var = fr0Var.d;
                jr0 jr0Var = fr0Var.e;
                i = childCount;
                HashMap map3 = new HashMap();
                map = map2;
                Class<?> cls = childAt.getClass();
                i2 = i3;
                HashMap map4 = kr0Var.a;
                for (String str : map4.keySet()) {
                    tq0 tq0Var = (tq0) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new tq0(tq0Var, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new tq0(tq0Var, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sbN = bv0.n(" Custom Attribute \"", str, "\" not found on ");
                        sbN.append(cls.getName());
                        Log.e("TransitionLayout", sbN.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sbN2 = bv0.n(" Custom Attribute \"", str, "\" not found on ");
                        sbN2.append(cls.getName());
                        Log.e("TransitionLayout", sbN2.toString(), e4);
                    }
                    map4 = map5;
                }
                fr0Var.f = map3;
                fr0Var.a = id;
                gr0Var.h = zq0Var.e;
                gr0Var.i = zq0Var.f;
                gr0Var.j = zq0Var.g;
                gr0Var.k = zq0Var.h;
                gr0Var.l = zq0Var.i;
                gr0Var.m = zq0Var.j;
                gr0Var.n = zq0Var.k;
                gr0Var.o = zq0Var.l;
                gr0Var.p = zq0Var.m;
                gr0Var.q = zq0Var.n;
                gr0Var.r = zq0Var.o;
                gr0Var.s = zq0Var.s;
                gr0Var.t = zq0Var.t;
                gr0Var.u = zq0Var.u;
                gr0Var.v = zq0Var.v;
                gr0Var.w = zq0Var.E;
                gr0Var.x = zq0Var.F;
                gr0Var.y = zq0Var.G;
                gr0Var.z = zq0Var.p;
                gr0Var.A = zq0Var.q;
                gr0Var.B = zq0Var.r;
                gr0Var.C = zq0Var.T;
                gr0Var.D = zq0Var.U;
                gr0Var.E = zq0Var.V;
                gr0Var.f = zq0Var.c;
                gr0Var.d = zq0Var.a;
                gr0Var.e = zq0Var.b;
                gr0Var.b = ((ViewGroup.MarginLayoutParams) zq0Var).width;
                gr0Var.c = ((ViewGroup.MarginLayoutParams) zq0Var).height;
                gr0Var.F = ((ViewGroup.MarginLayoutParams) zq0Var).leftMargin;
                gr0Var.G = ((ViewGroup.MarginLayoutParams) zq0Var).rightMargin;
                gr0Var.H = ((ViewGroup.MarginLayoutParams) zq0Var).topMargin;
                gr0Var.I = ((ViewGroup.MarginLayoutParams) zq0Var).bottomMargin;
                gr0Var.L = zq0Var.D;
                gr0Var.T = zq0Var.I;
                gr0Var.U = zq0Var.H;
                gr0Var.W = zq0Var.K;
                gr0Var.V = zq0Var.J;
                gr0Var.l0 = zq0Var.W;
                gr0Var.m0 = zq0Var.X;
                gr0Var.X = zq0Var.L;
                gr0Var.Y = zq0Var.M;
                gr0Var.Z = zq0Var.P;
                gr0Var.a0 = zq0Var.Q;
                gr0Var.b0 = zq0Var.N;
                gr0Var.c0 = zq0Var.O;
                gr0Var.d0 = zq0Var.R;
                gr0Var.e0 = zq0Var.S;
                gr0Var.k0 = zq0Var.Y;
                gr0Var.N = zq0Var.x;
                gr0Var.P = zq0Var.z;
                gr0Var.M = zq0Var.w;
                gr0Var.O = zq0Var.y;
                gr0Var.R = zq0Var.A;
                gr0Var.Q = zq0Var.B;
                gr0Var.S = zq0Var.C;
                gr0Var.o0 = zq0Var.Z;
                gr0Var.J = zq0Var.getMarginEnd();
                gr0Var.K = zq0Var.getMarginStart();
                ir0Var.a = childAt.getVisibility();
                ir0Var.c = childAt.getAlpha();
                jr0Var.a = childAt.getRotation();
                jr0Var.b = childAt.getRotationX();
                jr0Var.c = childAt.getRotationY();
                jr0Var.d = childAt.getScaleX();
                jr0Var.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    jr0Var.f = pivotX;
                    jr0Var.g = pivotY;
                }
                jr0Var.i = childAt.getTranslationX();
                jr0Var.j = childAt.getTranslationY();
                jr0Var.k = childAt.getTranslationZ();
                if (jr0Var.l) {
                    jr0Var.m = childAt.getElevation();
                }
                if (childAt instanceof ow) {
                    ow owVar = (ow) childAt;
                    gr0Var.n0 = owVar.getAllowsGoneWidget();
                    gr0Var.i0 = owVar.getReferencedIds();
                    gr0Var.f0 = owVar.getType();
                    gr0Var.g0 = owVar.getMargin();
                }
            }
            i3 = i2 + 1;
            kr0Var = this;
            childCount = i;
            map2 = map;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    fr0 fr0VarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        fr0VarD.d.a = true;
                    }
                    this.c.put(Integer.valueOf(fr0VarD.a), fr0VarD);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e3);
        }
    }
}
