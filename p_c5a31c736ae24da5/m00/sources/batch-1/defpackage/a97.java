package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a97 extends ty2 {
    public final String b;
    public final e33 c;

    public a97(String str, String str2, g06 g06Var) {
        super(str);
        t78.g(!g06Var.isEmpty());
        this.b = str2;
        e33 e33VarK = e33.k(g06Var);
        this.c = e33VarK;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    @Override // defpackage.fd4
    public final void b(c64 c64Var) {
        byte b;
        switch (this.a) {
            case "TAL":
                b = 0;
                break;
            case "TCM":
                b = 1;
                break;
            case "TDA":
                b = 2;
                break;
            case "TP1":
                b = 3;
                break;
            case "TP2":
                b = 4;
                break;
            case "TP3":
                b = 5;
                break;
            case "TRK":
                b = 6;
                break;
            case "TT2":
                b = 7;
                break;
            case "TXT":
                b = 8;
                break;
            case "TYE":
                b = 9;
                break;
            case "TALB":
                b = 10;
                break;
            case "TCOM":
                b = 11;
                break;
            case "TCON":
                b = 12;
                break;
            case "TDAT":
                b = 13;
                break;
            case "TDRC":
                b = 14;
                break;
            case "TDRL":
                b = 15;
                break;
            case "TEXT":
                b = 16;
                break;
            case "TIT2":
                b = 17;
                break;
            case "TPE1":
                b = 18;
                break;
            case "TPE2":
                b = 19;
                break;
            case "TPE3":
                b = 20;
                break;
            case "TRCK":
                b = 21;
                break;
            case "TYER":
                b = 22;
                break;
            default:
                b = -1;
                break;
        }
        e33 e33Var = this.c;
        try {
            switch (b) {
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                case 10:
                    c64Var.c = (CharSequence) e33Var.get(0);
                    break;
                case 1:
                case 11:
                    c64Var.z = (CharSequence) e33Var.get(0);
                    break;
                case 2:
                case 13:
                    String str = (String) e33Var.get(0);
                    int i = Integer.parseInt(str.substring(2, 4));
                    int i2 = Integer.parseInt(str.substring(0, 2));
                    c64Var.t = Integer.valueOf(i);
                    c64Var.u = Integer.valueOf(i2);
                    break;
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                case 18:
                    c64Var.b = (CharSequence) e33Var.get(0);
                    break;
                case 4:
                case 19:
                    c64Var.d = (CharSequence) e33Var.get(0);
                    break;
                case 5:
                case 20:
                    c64Var.A = (CharSequence) e33Var.get(0);
                    break;
                case 6:
                case 21:
                    String str2 = (String) e33Var.get(0);
                    String str3 = sq7.a;
                    String[] strArrSplit = str2.split("/", -1);
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    c64Var.n = Integer.valueOf(i3);
                    c64Var.o = numValueOf;
                    break;
                case 7:
                case 17:
                    c64Var.a = (CharSequence) e33Var.get(0);
                    break;
                case 8:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    c64Var.y = (CharSequence) e33Var.get(0);
                    break;
                case 9:
                case 22:
                    c64Var.s = Integer.valueOf(Integer.parseInt((String) e33Var.get(0)));
                    break;
                case 12:
                    Integer numS = ml6.S((String) e33Var.get(0));
                    if (numS != null) {
                        String strA = uy2.a(numS.intValue());
                        if (strA != null) {
                            c64Var.D = strA;
                        }
                    } else {
                        c64Var.D = (CharSequence) e33Var.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListD = d((String) e33Var.get(0));
                    int size = arrayListD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c64Var.u = (Integer) arrayListD.get(2);
                            }
                        }
                        c64Var.t = (Integer) arrayListD.get(1);
                    }
                    c64Var.s = (Integer) arrayListD.get(0);
                    break;
                case 15:
                    ArrayList arrayListD2 = d((String) e33Var.get(0));
                    int size2 = arrayListD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c64Var.x = (Integer) arrayListD2.get(2);
                            }
                        }
                        c64Var.w = (Integer) arrayListD2.get(1);
                    }
                    c64Var.v = (Integer) arrayListD2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a97.class != obj.getClass()) {
            return false;
        }
        a97 a97Var = (a97) obj;
        return this.a.equals(a97Var.a) && Objects.equals(this.b, a97Var.b) && this.c.equals(a97Var.c);
    }

    public final int hashCode() {
        int iC = dr0.c(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.ty2
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
