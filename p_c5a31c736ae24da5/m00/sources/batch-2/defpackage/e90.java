package defpackage;

import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e90 extends z40 {
    public e90(String str) {
        super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
    }

    public static int f0(int i) {
        if (i >= 48 && i <= 57) {
            return i - 48;
        }
        if (i >= 65 && i <= 70) {
            return i - 55;
        }
        if (i < 97 || i > 102) {
            return -1;
        }
        return i - 87;
    }

    public final String g0() {
        int iF0;
        if (x()) {
            return null;
        }
        char cCharAt = ((String) this.c).charAt(this.a);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        this.a++;
        int iIntValue = C().intValue();
        while (iIntValue != -1 && iIntValue != cCharAt) {
            if (iIntValue == 92) {
                iIntValue = C().intValue();
                if (iIntValue != -1) {
                    if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                        iIntValue = C().intValue();
                    } else {
                        int iF1 = f0(iIntValue);
                        if (iF1 != -1) {
                            for (int i = 1; i <= 5 && (iF0 = f0((iIntValue = C().intValue()))) != -1; i++) {
                                iF1 = (iF1 * 16) + iF0;
                            }
                            sb.append((char) iF1);
                        }
                    }
                }
            }
            sb.append((char) iIntValue);
            iIntValue = C().intValue();
        }
        return sb.toString();
    }

    public final String h0() {
        int i;
        String str = (String) this.c;
        boolean zX = x();
        int i2 = this.a;
        if (!zX) {
            int iCharAt = str.charAt(i2);
            if (iCharAt == 45) {
                iCharAt = h();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i = i2;
            } else {
                int iH = h();
                while (true) {
                    if ((iH < 65 || iH > 90) && ((iH < 97 || iH > 122) && !((iH >= 48 && iH <= 57) || iH == 45 || iH == 95))) {
                        break;
                    }
                    iH = h();
                }
                i = this.a;
            }
            this.a = i2;
            i2 = i;
        }
        int i3 = this.a;
        if (i2 == i3) {
            return null;
        }
        String strSubstring = str.substring(i3, i2);
        this.a = i2;
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:190:0x030f */
    /* JADX WARN: Code duplicated, block: B:22:0x004c */
    /* JADX WARN: Code duplicated, block: B:252:0x0419 */
    /* JADX WARN: Code duplicated, block: B:258:0x0438 */
    /* JADX WARN: Code duplicated, block: B:260:0x043c */
    /* JADX WARN: Code duplicated, block: B:264:0x0452 */
    /* JADX WARN: Code duplicated, block: B:268:0x0461 */
    /* JADX WARN: Code duplicated, block: B:284:0x045b */
    /* JADX WARN: Code duplicated, block: B:285:0x044e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r11v10, types: [q90] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [q90] */
    /* JADX WARN: Type inference failed for: r11v13, types: [q90] */
    /* JADX WARN: Type inference failed for: r11v14, types: [q90] */
    /* JADX WARN: Type inference failed for: r11v15, types: [q90] */
    /* JADX WARN: Type inference failed for: r11v16, types: [q90] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9, types: [q90] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r8v12, types: [jl] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final ArrayList i0() throws c90 {
        ArrayList arrayList;
        int i;
        ?? q90Var;
        boolean z;
        int i2;
        String strF;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        x53 x53VarB;
        ?? r8;
        jl jlVar;
        Object obj;
        Object obj2;
        ArrayList arrayListI0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj3;
        l90 l90Var;
        String str = null;
        if (x()) {
            return null;
        }
        ?? r3 = 1;
        ArrayList arrayList4 = new ArrayList(1);
        p90 p90Var = new p90();
        while (!x() && !x()) {
            int i5 = this.a;
            ArrayList arrayList5 = p90Var.a;
            int i6 = 2;
            boolean z4 = false;
            if (arrayList5 == null || arrayList5.isEmpty()) {
                i = 0;
            } else if (t('>')) {
                R();
                i = 2;
            } else if (t('+')) {
                R();
                i = 3;
            } else {
                i = 0;
            }
            if (t('*')) {
                q90Var = new q90(i, str);
            } else {
                String strH0 = h0();
                if (strH0 != null) {
                    q90 q90Var2 = new q90(i, strH0);
                    p90Var.b += r3;
                    q90Var = q90Var2;
                } else {
                    q90Var = str;
                }
            }
            while (!x()) {
                if (t('.')) {
                    if (q90Var == 0) {
                        q90Var = new q90(i, str);
                    }
                    String strH1 = h0();
                    if (strH1 == null) {
                        throw new c90("Invalid \".class\" simpleSelectors");
                    }
                    q90Var.a("class", i6, strH1);
                    p90Var.a();
                } else if (t('#')) {
                    if (q90Var == 0) {
                        q90Var = new q90(i, str);
                    }
                    String strH2 = h0();
                    if (strH2 == null) {
                        throw new c90("Invalid \"#id\" simpleSelectors");
                    }
                    q90Var.a("id", i6, strH2);
                    p90Var.b += 1000000;
                } else if (t('[')) {
                    if (q90Var == 0) {
                        q90Var = new q90(i, str);
                    }
                    R();
                    String strH3 = h0();
                    if (strH3 == null) {
                        throw new c90("Invalid attribute simpleSelectors");
                    }
                    R();
                    if (t('=')) {
                        i2 = i6;
                    } else if (u("~=")) {
                        i2 = 3;
                    } else {
                        i2 = u("|=") ? 4 : z4 ? 1 : 0;
                    }
                    if (i2 != 0) {
                        R();
                        if (x()) {
                            strF = str;
                        } else {
                            strF = F();
                            if (strF == null) {
                                strF = h0();
                            }
                        }
                        if (strF == null) {
                            throw new c90("Invalid attribute simpleSelectors");
                        }
                        R();
                    } else {
                        strF = str;
                    }
                    if (!t(']')) {
                        throw new c90("Invalid attribute simpleSelectors");
                    }
                    if (i2 == 0) {
                        i2 = r3 == true ? 1 : 0;
                    }
                    q90Var.a(strH3, i2, strF);
                    p90Var.a();
                } else {
                    q90Var = q90Var;
                    if (t(':')) {
                        if (q90Var == 0) {
                            q90Var = new q90(i, str);
                        }
                        String strH4 = h0();
                        if (strH4 == null) {
                            throw new c90("Invalid pseudo class");
                        }
                        j90 j90Var = (j90) j90.B.get(strH4);
                        if (j90Var == null) {
                            j90Var = j90.A;
                        }
                        switch (j90Var.ordinal()) {
                            case 0:
                                z2 = r3 == true ? 1 : 0;
                                i3 = 2;
                                i90 i90Var = new i90(2);
                                p90Var.a();
                                obj3 = i90Var;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 1:
                                z3 = true;
                                i90 i90Var2 = new i90(1);
                                p90Var.a();
                                obj = i90Var2;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                boolean z5 = (j90Var == j90.x || j90Var == j90.y) ? r3 == true ? 1 : 0 : z4 ? 1 : 0;
                                boolean z6 = (j90Var == j90.y || j90Var == j90.z) ? r3 == true ? 1 : 0 : z4 ? 1 : 0;
                                int i7 = this.b;
                                String str2 = (String) this.c;
                                if (x()) {
                                    r8 = str;
                                } else {
                                    int i8 = this.a;
                                    if (t('(')) {
                                        R();
                                        if (u("odd")) {
                                            jlVar = new jl(2, r3 == true ? 1 : 0);
                                        } else if (u("even")) {
                                            jlVar = new jl(2, z4 ? 1 : 0);
                                        } else {
                                            int i9 = (!t('+') && t('-')) ? -1 : r3 == true ? 1 : 0;
                                            x53 x53VarB2 = x53.b(this.a, i7, str2);
                                            if (x53VarB2 != null) {
                                                this.a = x53VarB2.x;
                                            }
                                            if (t('n') || t('N')) {
                                                if (x53VarB2 == null) {
                                                    x53VarB2 = new x53(1L, this.a);
                                                }
                                                R();
                                                boolean zT = t('+');
                                                i4 = (zT || !(zT = t('-'))) ? 1 : -1;
                                                if (zT) {
                                                    R();
                                                    x53VarB = x53.b(this.a, i7, str2);
                                                    if (x53VarB != null) {
                                                        this.a = x53VarB.x;
                                                    } else {
                                                        this.a = i8;
                                                    }
                                                    r8 = 0;
                                                } else {
                                                    x53VarB = null;
                                                }
                                            } else {
                                                x53VarB = x53VarB2;
                                                i4 = i9 == (true ? 1 : 0) ? 1 : 0;
                                                x53VarB2 = null;
                                                i9 = 1;
                                            }
                                            jlVar = new jl(x53VarB2 == null ? 0 : i9 * ((int) x53VarB2.y), x53VarB == null ? 0 : i4 * ((int) x53VarB.y));
                                        }
                                        R();
                                        r8 = jlVar;
                                        if (!t(')')) {
                                            this.a = i8;
                                            r8 = 0;
                                        }
                                    } else {
                                        r8 = str;
                                    }
                                }
                                if (r8 == 0) {
                                    throw new c90("Invalid or missing parameter section for pseudo class: ".concat(strH4));
                                }
                                h90 h90Var = new h90(((jl) r8).a, ((jl) r8).b, z5, z6, ((q90) q90Var).b);
                                p90Var.a();
                                obj = h90Var;
                                z3 = true;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                                break;
                            case 6:
                                h90 h90Var2 = new h90(0, 1, true, false, null);
                                p90Var.a();
                                z3 = r3 == true ? 1 : 0;
                                obj = h90Var2;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 7:
                                h90 h90Var3 = new h90(0, 1, false, false, null);
                                p90Var.a();
                                z3 = r3 == true ? 1 : 0;
                                obj = h90Var3;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 8:
                                h90 h90Var4 = new h90(0, 1, true, true, ((q90) q90Var).b);
                                p90Var.a();
                                z3 = r3 == true ? 1 : 0;
                                obj = h90Var4;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 9:
                                h90 h90Var5 = new h90(0, 1, false, true, ((q90) q90Var).b);
                                p90Var.a();
                                z3 = r3 == true ? 1 : 0;
                                obj = h90Var5;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 10:
                                m90 m90Var = new m90(z4, str);
                                p90Var.a();
                                obj2 = m90Var;
                                z3 = r3 == true ? 1 : 0;
                                obj = obj2;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 11:
                                m90 m90Var2 = new m90(r3, ((q90) q90Var).b);
                                p90Var.a();
                                obj2 = m90Var2;
                                z3 = r3 == true ? 1 : 0;
                                obj = obj2;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 12:
                                i90 i90Var3 = new i90(z4 ? 1 : 0);
                                p90Var.a();
                                obj2 = i90Var3;
                                z3 = r3 == true ? 1 : 0;
                                obj = obj2;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 13:
                                if (x()) {
                                    arrayListI0 = str;
                                } else {
                                    int i10 = this.a;
                                    if (t('(')) {
                                        R();
                                        arrayListI0 = i0();
                                        if (arrayListI0 != null && t(')')) {
                                            Iterator it = arrayListI0.iterator();
                                            while (it.hasNext() && (arrayList2 = ((p90) it.next()).a) != null) {
                                                Iterator it2 = arrayList2.iterator();
                                                while (true) {
                                                    if (it2.hasNext() && (arrayList3 = ((q90) it2.next()).d) != null) {
                                                        Iterator it3 = arrayList3.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (((g90) it3.next()) instanceof k90) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.a = i10;
                                        }
                                        arrayListI0 = str;
                                    } else {
                                        arrayListI0 = str;
                                    }
                                }
                                if (arrayListI0 == null) {
                                    throw new c90("Invalid or missing parameter section for pseudo class: ".concat(strH4));
                                }
                                k90 k90Var = new k90();
                                k90Var.a = arrayListI0;
                                Iterator it4 = arrayListI0.iterator();
                                int i11 = Integer.MIN_VALUE;
                                while (it4.hasNext()) {
                                    int i12 = ((p90) it4.next()).b;
                                    if (i12 > i11) {
                                        i11 = i12;
                                    }
                                }
                                p90Var.b = i11;
                                z3 = r3 == true ? 1 : 0;
                                obj = k90Var;
                                i3 = 2;
                                z2 = z3;
                                obj3 = obj;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                                break;
                            case 14:
                                if (!x()) {
                                    int i13 = this.a;
                                    if (t('(')) {
                                        R();
                                        ?? arrayList6 = str;
                                        while (true) {
                                            String strH5 = h0();
                                            arrayList6 = arrayList6;
                                            if (strH5 == null) {
                                                this.a = i13;
                                            } else {
                                                if (arrayList6 == 0) {
                                                    arrayList6 = new ArrayList();
                                                }
                                                arrayList6.add(strH5);
                                                R();
                                                if (!Q()) {
                                                    if (!t(')')) {
                                                        this.a = i13;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                l90 l90Var2 = new l90(strH4);
                                p90Var.a();
                                l90Var = l90Var2;
                                z2 = r3 == true ? 1 : 0;
                                i3 = i6;
                                obj3 = l90Var;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            case 15:
                            case 16:
                            case 17:
                            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                                l90 l90Var3 = new l90(strH4);
                                p90Var.a();
                                l90Var = l90Var3;
                                z2 = r3 == true ? 1 : 0;
                                i3 = i6;
                                obj3 = l90Var;
                                if (((q90) q90Var).d == null) {
                                    ((q90) q90Var).d = new ArrayList();
                                }
                                ((q90) q90Var).d.add(obj3);
                                i6 = i3;
                                z4 = false;
                                r3 = z2;
                                str = null;
                                break;
                            default:
                                throw new c90("Unsupported pseudo class: ".concat(strH4));
                        }
                    } else {
                        z = r3 == true ? 1 : 0;
                        if (q90Var != 0) {
                            this.a = i5;
                            arrayList = p90Var.a;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                arrayList4.add(p90Var);
                            }
                            return arrayList4;
                        }
                        if (p90Var.a == null) {
                            p90Var.a = new ArrayList();
                        }
                        p90Var.a.add(q90Var);
                        if (!Q()) {
                            arrayList4.add(p90Var);
                            p90Var = new p90();
                        }
                        r3 = z ? 1 : 0;
                        str = null;
                    }
                }
            }
            z = r3 == true ? 1 : 0;
            if (q90Var != 0) {
                this.a = i5;
                arrayList = p90Var.a;
                if (arrayList != null) {
                    arrayList4.add(p90Var);
                }
                return arrayList4;
            }
            if (p90Var.a == null) {
                p90Var.a = new ArrayList();
            }
            p90Var.a.add(q90Var);
            if (!Q()) {
                arrayList4.add(p90Var);
                p90Var = new p90();
            }
            r3 = z ? 1 : 0;
            str = null;
        }
        arrayList = p90Var.a;
        if (arrayList != null) {
            arrayList4.add(p90Var);
        }
        return arrayList4;
    }
}
