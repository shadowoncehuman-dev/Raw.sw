package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class o0 extends l0 implements Iterable {
    public final y[] x;
    public y[] y;

    static {
        new u(6, o0.class);
    }

    public o0(z zVar) {
        if (zVar == null) {
            of7.p("'elementVector' cannot be null");
            throw null;
        }
        y[] yVarArrF = zVar.f();
        this.x = yVarArrF;
        this.y = yVarArrF.length < 2 ? yVarArrF : null;
    }

    public static byte[] o(y yVar) {
        try {
            l0 l0VarB = yVar.b();
            l0VarB.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new u01(byteArrayOutputStream).n0(l0VarB.b());
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            p70.s("cannot encode object added to SET");
            return null;
        }
    }

    public static boolean r(byte[] bArr, byte[] bArr2) {
        int i = bArr[0] & 223;
        int i2 = bArr2[0] & 223;
        if (i != i2) {
            return i < i2;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i3 = 1; i3 < iMin; i3++) {
            byte b = bArr[i3];
            byte b2 = bArr2[i3];
            if (b != b2) {
                return (b & 255) < (b2 & 255);
            }
        }
        return (bArr[iMin] & 255) <= (bArr2[iMin] & 255);
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof o0) {
            o0 o0Var = (o0) l0Var;
            int length = this.x.length;
            if (o0Var.x.length == length) {
                x01 x01Var = (x01) m();
                x01 x01Var2 = (x01) o0Var.m();
                for (int i = 0; i < length; i++) {
                    l0 l0VarB = x01Var.x[i].b();
                    l0 l0VarB2 = x01Var2.x[i].b();
                    if (l0VarB == l0VarB2 || l0VarB.g(l0VarB2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        y[] yVarArr = this.x;
        int length = yVarArr.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += yVarArr[length].b().hashCode();
        }
    }

    public final boolean i() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        y[] yVarArr = this.x;
        return new yk(yVarArr.length < 1 ? z.d : (y[]) yVarArr.clone());
    }

    public l0 m() {
        int i;
        if (this.y == null) {
            y[] yVarArr = (y[]) this.x.clone();
            this.y = yVarArr;
            int length = yVarArr.length;
            if (length >= 2) {
                y yVar = yVarArr[0];
                y yVar2 = yVarArr[1];
                byte[] bArrO = o(yVar);
                byte[] bArrO2 = o(yVar2);
                if (r(bArrO2, bArrO)) {
                    yVar2 = yVar;
                    yVar = yVar2;
                    bArrO2 = bArrO;
                    bArrO = bArrO2;
                }
                for (int i2 = 2; i2 < length; i2++) {
                    y yVar3 = yVarArr[i2];
                    byte[] bArrO3 = o(yVar3);
                    if (r(bArrO2, bArrO3)) {
                        yVarArr[i2 - 2] = yVar;
                        yVar = yVar2;
                        bArrO = bArrO2;
                        yVar2 = yVar3;
                        bArrO2 = bArrO3;
                    } else if (r(bArrO, bArrO3)) {
                        yVarArr[i2 - 2] = yVar;
                        yVar = yVar3;
                        bArrO = bArrO3;
                    } else {
                        int i3 = i2 - 1;
                        while (true) {
                            i = i3 - 1;
                            if (i <= 0) {
                                break;
                            }
                            y yVar4 = yVarArr[i3 - 2];
                            if (r(o(yVar4), bArrO3)) {
                                break;
                            }
                            yVarArr[i] = yVar4;
                            i3 = i;
                        }
                        yVarArr[i] = yVar3;
                    }
                }
                yVarArr[length - 2] = yVar;
                yVarArr[length - 1] = yVar2;
            }
        }
        x01 x01Var = new x01(true, this.y);
        x01Var.A = -1;
        return x01Var;
    }

    public l0 n() {
        x01 x01Var = new x01(this.x, this.y);
        x01Var.A = -1;
        return x01Var;
    }

    public final String toString() {
        y[] yVarArr = this.x;
        int length = yVarArr.length;
        if (length == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(yVarArr[i]);
            i++;
            if (i >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public o0() {
        y[] yVarArr = z.d;
        this.x = yVarArr;
        this.y = yVarArr;
    }

    public o0(boolean z, y[] yVarArr) {
        this.x = yVarArr;
        if (!z && yVarArr.length >= 2) {
            yVarArr = null;
        }
        this.y = yVarArr;
    }

    public o0(y[] yVarArr, y[] yVarArr2) {
        this.x = yVarArr;
        this.y = yVarArr2;
    }
}
