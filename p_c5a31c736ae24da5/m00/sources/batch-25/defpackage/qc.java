package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Base64;
import expo.modules.audio.BaseAudioPlayer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qc implements Function1 {
    public final /* synthetic */ int x;
    public static final qc y = new qc(0);
    public static final qc z = new qc(1);
    public static final qc A = new qc(2);
    public static final qc B = new qc(3);
    public static final qc C = new qc(4);
    public static final qc D = new qc(5);
    public static final qc E = new qc(6);
    public static final qc F = new qc(7);
    public static final qc G = new qc(8);
    public static final qc H = new qc(9);
    public static final qc I = new qc(10);
    public static final qc J = new qc(11);
    public static final qc K = new qc(12);
    public static final qc L = new qc(13);
    public static final qc M = new qc(14);
    public static final qc N = new qc(15);
    public static final qc O = new qc(16);
    public static final qc P = new qc(17);
    public static final qc Q = new qc(18);
    public static final qc R = new qc(19);
    public static final qc S = new qc(20);
    public static final qc T = new qc(21);
    public static final qc U = new qc(22);
    public static final qc V = new qc(23);
    public static final qc W = new qc(24);
    public static final qc X = new qc(25);
    public static final qc Y = new qc(26);
    public static final qc Z = new qc(27);
    public static final qc a0 = new qc(28);
    public static final qc b0 = new qc(29);

    public /* synthetic */ qc(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) {
        String string;
        int i;
        qa7 qa7Var;
        int length;
        vn3 type;
        int i2 = this.x;
        dr1 dr1Var = dr1.x;
        int i3 = 0;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    string = Arrays.toString((boolean[]) value);
                    string.getClass();
                } else if (value instanceof char[]) {
                    string = Arrays.toString((char[]) value);
                    string.getClass();
                } else if (value instanceof byte[]) {
                    string = Arrays.toString((byte[]) value);
                    string.getClass();
                } else if (value instanceof short[]) {
                    string = Arrays.toString((short[]) value);
                    string.getClass();
                } else if (value instanceof int[]) {
                    string = Arrays.toString((int[]) value);
                    string.getClass();
                } else if (value instanceof float[]) {
                    string = Arrays.toString((float[]) value);
                    string.getClass();
                } else if (value instanceof long[]) {
                    string = Arrays.toString((long[]) value);
                    string.getClass();
                } else if (value instanceof double[]) {
                    string = Arrays.toString((double[]) value);
                    string.getClass();
                } else if (value instanceof Object[]) {
                    string = Arrays.toString((Object[]) value);
                    string.getClass();
                } else {
                    string = value.toString();
                }
                return str + '=' + string;
            case 1:
                r45 r45Var = (r45) obj;
                r45Var.getClass();
                return Boolean.valueOf(((BaseAudioPlayer) r45Var).E);
            case 2:
                fb0 fb0Var = (fb0) obj;
                int i4 = j70.l;
                fb0Var.getClass();
                return Boolean.valueOf(gl0.w0(au6.f, zj4.m(fb0Var)));
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                boolean z2 = false;
                fb0 fb0Var2 = (fb0) obj;
                int i5 = j70.l;
                fb0Var2.getClass();
                if ((fb0Var2 instanceof tk2) && gl0.w0(au6.f, zj4.m(fb0Var2))) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 4:
                Class cls = (Class) obj;
                ba5 ba5Var = ua0.a;
                cls.getClass();
                return new uh3(cls);
            case 5:
                Class cls2 = (Class) obj;
                ba5 ba5Var2 = ua0.a;
                cls2.getClass();
                return new dj3(cls2);
            case 6:
                Class cls3 = (Class) obj;
                ba5 ba5Var3 = ua0.a;
                cls3.getClass();
                return oc8.m(ua0.a(cls3), dr1Var, false, dr1Var);
            case 7:
                Class cls4 = (Class) obj;
                ba5 ba5Var4 = ua0.a;
                cls4.getClass();
                return oc8.m(ua0.a(cls4), dr1Var, true, dr1Var);
            case 8:
                ba5 ba5Var5 = ua0.a;
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 9:
                ln7 ln7Var = (ln7) obj;
                ln7Var.getClass();
                return Boolean.valueOf(ln7Var.L() instanceof hd0);
            case 10:
                ((tk2) obj).getClass();
                return null;
            case 11:
                ((tk2) obj).getClass();
                return null;
            case 12:
                ((tk2) obj).getClass();
                return null;
            case 13:
                fb0 fb0Var3 = (fb0) obj;
                fb0Var3.getClass();
                return Boolean.valueOf(eo7.q(fb0Var3));
            case 14:
                cd cdVar = (cd) obj;
                cdVar.getClass();
                return new cl(1, cdVar);
            case 15:
                vn3 vn3Var = (vn3) obj;
                se1 se1Var = se1.c;
                vn3Var.getClass();
                return vn3Var;
            case 16:
                se1 se1Var2 = se1.c;
                return "";
            case 17:
                vn3 vn3Var2 = (vn3) obj;
                wj3[] wj3VarArr = ve1.Y;
                vn3Var2.getClass();
                return vn3Var2;
            case 18:
                wj3[] wj3VarArr2 = ve1.Y;
                ((bs7) obj).getClass();
                return "...";
            case 19:
                f51 f51Var = (f51) obj;
                int i6 = af1.a;
                f51Var.getClass();
                return f51Var.h();
            case 20:
                return ((bs7) obj).getType();
            case 21:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                float width = bitmap.getWidth() / bitmap.getHeight();
                int i7 = 100;
                if (width > 1.0f) {
                    i = (int) (100.0f / width);
                } else {
                    i7 = (int) (100.0f * width);
                    i = 100;
                }
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i7, i, true);
                bitmapCreateScaledBitmap.getClass();
                int width2 = bitmapCreateScaledBitmap.getWidth();
                int height = bitmapCreateScaledBitmap.getHeight();
                int i8 = width2 * height;
                int[] iArr = new int[i8];
                bitmapCreateScaledBitmap.getPixels(iArr, 0, width2, 0, 0, width2, height);
                float f = 0.0f;
                float fRed = 0.0f;
                float fGreen = 0.0f;
                float fBlue = 0.0f;
                for (int i9 = 0; i9 < i8; i9++) {
                    float fAlpha = Color.alpha(iArr[i9]) / 255.0f;
                    float f2 = fAlpha / 255.0f;
                    fRed += Color.red(iArr[i9]) * f2;
                    fGreen += Color.green(iArr[i9]) * f2;
                    fBlue += f2 * Color.blue(iArr[i9]);
                    f += fAlpha;
                }
                if (f > 0.0f) {
                    fRed /= f;
                    fGreen /= f;
                    fBlue /= f;
                }
                boolean z3 = f < ((float) i8);
                int i10 = z3 ? 5 : 7;
                int iMax = Math.max(1, Math.round((i10 * width2) / Math.max(width2, height)));
                int iMax2 = Math.max(1, Math.round((i10 * height) / Math.max(width2, height)));
                float[] fArr = new float[i8];
                float[] fArr2 = new float[i8];
                float[] fArr3 = new float[i8];
                float[] fArr4 = new float[i8];
                while (i3 < i8) {
                    float fAlpha2 = (Color.alpha(iArr[i3]) & 255) / 255.0f;
                    float f3 = 1.0f - fAlpha2;
                    float f4 = fAlpha2 / 255.0f;
                    int i11 = i8;
                    float fRed2 = (Color.red(iArr[i3]) * f4) + (fRed * f3);
                    float fGreen2 = (Color.green(iArr[i3]) * f4) + (fGreen * f3);
                    float fBlue2 = (f4 * Color.blue(iArr[i3])) + (f3 * fBlue);
                    float f5 = fRed2 + fGreen2;
                    fArr[i3] = (f5 + fBlue2) / 3.0f;
                    fArr2[i3] = (f5 / 2.0f) - fBlue2;
                    fArr3[i3] = fRed2 - fGreen2;
                    fArr4[i3] = fAlpha2;
                    i3++;
                    i8 = i11;
                }
                qa7 qa7Var2 = new qa7(Math.max(3, iMax), Math.max(3, iMax2));
                qa7Var2.a(width2, height, fArr);
                qa7 qa7Var3 = new qa7(3, 3);
                qa7Var3.a(width2, height, fArr2);
                qa7 qa7Var4 = new qa7(3, 3);
                qa7Var4.a(width2, height, fArr3);
                if (z3) {
                    qa7Var = new qa7(5, 5);
                    qa7Var.a(width2, height, fArr4);
                } else {
                    qa7Var = null;
                }
                boolean z4 = width2 > height;
                int iRound = Math.round(qa7Var2.c * 63.0f) | (Math.round((qa7Var3.c * 31.5f) + 31.5f) << 6) | (Math.round((qa7Var4.c * 31.5f) + 31.5f) << 12) | (Math.round(qa7Var2.e * 31.0f) << 18) | (z3 ? 8388608 : 0);
                if (z4) {
                    iMax = iMax2;
                }
                int iRound2 = (z4 ? 32768 : 0) | (Math.round(qa7Var3.e * 63.0f) << 3) | iMax | (Math.round(qa7Var4.e * 63.0f) << 9);
                int i12 = z3 ? 6 : 5;
                int length2 = qa7Var2.d.length + qa7Var3.d.length + qa7Var4.d.length;
                if (z3) {
                    qa7Var.getClass();
                    length = qa7Var.d.length;
                } else {
                    length = 0;
                }
                byte[] bArr = new byte[(((length2 + length) + 1) / 2) + i12];
                bArr[0] = (byte) iRound;
                bArr[1] = (byte) (iRound >> 8);
                bArr[2] = (byte) (iRound >> 16);
                bArr[3] = (byte) iRound2;
                bArr[4] = (byte) (iRound2 >> 8);
                if (z3) {
                    qa7Var.getClass();
                    bArr[5] = (byte) (Math.round(qa7Var.c * 15.0f) | (Math.round(qa7Var.e * 15.0f) << 4));
                }
                int iB = qa7Var4.b(bArr, i12, qa7Var3.b(bArr, i12, qa7Var2.b(bArr, i12, 0)));
                if (z3) {
                    qa7Var.getClass();
                    qa7Var.b(bArr, i12, iB);
                }
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                strEncodeToString.getClass();
                return strEncodeToString;
            case 22:
                ((uh0) obj).getClass();
                return 0;
            case 23:
                return Boolean.TRUE;
            case 24:
                vn3 vn3Var3 = (vn3) obj;
                vn3Var3.getClass();
                return vn3Var3.toString();
            case 25:
                vn3 vn3Var4 = (vn3) obj;
                vn3Var4.getClass();
                return vn3Var4.toString();
            case 26:
                nf4 nf4Var = (nf4) obj;
                Map map = ba3.a;
                nf4Var.getClass();
                bs7 bs7VarK = to.k(z93.b, nf4Var.g().j(uy6.t));
                return (bs7VarK == null || (type = bs7VarK.getType()) == null) ? au1.c(zt1.Z, new String[0]) : type;
            case 27:
                nf4 nf4Var2 = (nf4) obj;
                wo4 wo4Var = if3.d;
                nf4Var2.getClass();
                List list = (List) qj8.n(nf4Var2.e0(if3.f).C, yp3.F[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof f70) {
                        arrayList.add(obj2);
                    }
                }
                return (f70) gl0.B0(arrayList);
            case 28:
                Class<?> returnType = ((Method) obj).getReturnType();
                returnType.getClass();
                return by5.b(returnType);
            default:
                Class cls5 = (Class) obj;
                cls5.getClass();
                return by5.b(cls5);
        }
    }
}
