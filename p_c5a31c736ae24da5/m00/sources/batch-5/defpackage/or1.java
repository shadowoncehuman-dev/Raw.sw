package defpackage;

import android.graphics.ColorSpace;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.HeifExifUtil;
import com.facebook.imageutils.ImageMetaData;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.WebpUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class or1 implements Closeable {
    public z80 F;
    public ColorSpace G;
    public String H;
    public final s71 x;
    public sz2 y = sz2.c;
    public int z = -1;
    public int A = 0;
    public int B = -1;
    public int C = -1;
    public int D = 1;
    public int E = -1;
    public final HashMap I = new HashMap();

    public or1(s71 s71Var) {
        if (s71.Z(s71Var)) {
            this.x = s71Var.clone();
        } else {
            a66.i();
            throw null;
        }
    }

    public static boolean G(or1 or1Var) {
        return or1Var.z >= 0 && or1Var.B >= 0 && or1Var.C >= 0;
    }

    public static boolean K(or1 or1Var) {
        return or1Var != null && or1Var.J();
    }

    public static or1 e(or1 or1Var) {
        or1 or1Var2 = null;
        if (or1Var == null) {
            return null;
        }
        s71 s71VarQ = s71.q(or1Var.x);
        if (s71VarQ != null) {
            try {
                or1Var2 = new or1(s71VarQ);
            } catch (Throwable th) {
                s71VarQ.close();
                throw th;
            }
        }
        s71.w(s71VarQ);
        if (or1Var2 != null) {
            or1Var2.p(or1Var);
        }
        return or1Var2;
    }

    public static void i(or1 or1Var) {
        if (or1Var != null) {
            or1Var.close();
        }
    }

    public final int B() {
        s71 s71Var = this.x;
        if (s71Var == null) {
            return this.E;
        }
        s71Var.J();
        return ((wa4) s71Var.J()).q();
    }

    public final synchronized boolean J() {
        return s71.Z(this.x);
    }

    public final void Z() {
        InputStream inputStreamW = w();
        Lazy lazy = tz2.d;
        inputStreamW.getClass();
        Pair size = null;
        InputStream inputStreamW2 = null;
        try {
            sz2 sz2VarK = q58.K(inputStreamW);
            this.y = sz2VarK;
            sz2 sz2Var = i91.a;
            sz2VarK.getClass();
            if (sz2VarK == i91.f || sz2VarK == i91.g || sz2VarK == i91.h || sz2VarK == i91.i || sz2VarK == i91.j) {
                InputStream inputStreamW3 = w();
                if (inputStreamW3 != null && (size = WebpUtil.getSize(inputStreamW3)) != null) {
                    this.B = ((Integer) size.x).intValue();
                    this.C = ((Integer) size.y).intValue();
                }
            } else {
                try {
                    inputStreamW2 = w();
                    ImageMetaData imageMetaDataDecodeDimensionsAndColorSpace = BitmapUtil.decodeDimensionsAndColorSpace(inputStreamW2);
                    this.G = imageMetaDataDecodeDimensionsAndColorSpace.getColorSpace();
                    Pair dimensions = imageMetaDataDecodeDimensionsAndColorSpace.getDimensions();
                    if (dimensions != null) {
                        this.B = ((Integer) dimensions.x).intValue();
                        this.C = ((Integer) dimensions.y).intValue();
                    }
                    if (inputStreamW2 != null) {
                        try {
                            inputStreamW2.close();
                        } catch (IOException unused) {
                        }
                    }
                    size = imageMetaDataDecodeDimensionsAndColorSpace.getDimensions();
                } catch (Throwable th) {
                    if (inputStreamW2 != null) {
                        try {
                            inputStreamW2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            }
            if (sz2VarK == i91.a && this.z == -1) {
                if (size != null) {
                    int orientation = JfifUtil.getOrientation(w());
                    this.A = orientation;
                    this.z = JfifUtil.getAutoRotateAngleFromOrientation(orientation);
                    return;
                }
                return;
            }
            if (sz2VarK == i91.k && this.z == -1) {
                int orientation2 = HeifExifUtil.getOrientation(w());
                this.A = orientation2;
                this.z = JfifUtil.getAutoRotateAngleFromOrientation(orientation2);
            } else if (this.z == -1) {
                this.z = 0;
            }
        } catch (IOException e) {
            v05.X(e);
            throw null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        s71.w(this.x);
    }

    public final void m0() {
        if (this.B < 0 || this.C < 0) {
            Z();
        }
    }

    public final void p(or1 or1Var) {
        or1Var.m0();
        this.y = or1Var.y;
        or1Var.m0();
        this.B = or1Var.B;
        or1Var.m0();
        this.C = or1Var.C;
        or1Var.m0();
        this.z = or1Var.z;
        or1Var.m0();
        this.A = or1Var.A;
        this.D = or1Var.D;
        this.E = or1Var.B();
        this.F = or1Var.F;
        or1Var.m0();
        this.G = or1Var.G;
        HashMap map = or1Var.I;
        if (map == null) {
            return;
        }
        this.I.putAll(map);
    }

    public final String q() {
        s71 s71VarQ = s71.q(this.x);
        if (s71VarQ == null) {
            return "";
        }
        int iMin = Math.min(B(), 10);
        byte[] bArr = new byte[iMin];
        try {
            ((wa4) s71VarQ.J()).p(0, 0, iMin, bArr);
            s71VarQ.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i = 0; i < iMin; i++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i])));
            }
            return sb.toString();
        } catch (Throwable th) {
            s71VarQ.close();
            throw th;
        }
    }

    public final InputStream w() {
        s71 s71VarQ = s71.q(this.x);
        if (s71VarQ == null) {
            return null;
        }
        try {
            return new r85((wa4) s71VarQ.J());
        } finally {
            s71VarQ.close();
        }
    }
}
