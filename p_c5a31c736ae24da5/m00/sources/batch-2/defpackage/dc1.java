package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dc1 {
    public final int a;
    public final List b;

    public dc1() {
        this.a = 1;
        this.b = Collections.singletonList(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0061 */
    public jg7 a(int i, mr8 mr8Var) {
        String str = (String) mr8Var.b;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new j35(new ch4(str, mr8Var.c(), "video/mp2t"));
            }
            if (i == 21) {
                return new j35(new jo1());
            }
            if (i == 27) {
                if (c(4)) {
                    return null;
                }
                return new j35(new jq2(new ri6(0, b(mr8Var)), c(1), c(8)));
            }
            if (i == 36) {
                return new j35(new lq2(new ri6(0, b(mr8Var))));
            }
            if (i == 45) {
                return new j35(new eh4());
            }
            if (i == 89) {
                return new j35(new jo1((List) mr8Var.c));
            }
            if (i == 172) {
                return new j35(new x4(str, mr8Var.c(), 1, "video/mp2t"));
            }
            if (i == 257) {
                return new qh6(new aw4("application/vnd.dvb.ait"));
            }
            if (i != 138) {
                if (i == 139) {
                    return new j35(new un1(str, mr8Var.c(), 5408));
                }
                switch (i) {
                    case 15:
                        if (c(2)) {
                            return null;
                        }
                        return new j35(new x8(mr8Var.c(), str, "video/mp2t", false));
                    case 16:
                        return new j35(new gq2(new ri6(1, b(mr8Var))));
                    case 17:
                        if (c(2)) {
                            return null;
                        }
                        return new j35(new jo3(str, mr8Var.c()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case 129:
                                return new j35(new x4(str, mr8Var.c(), 0, "video/mp2t"));
                            case 130:
                                if (!c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (c(16)) {
                                            return null;
                                        }
                                        return new qh6(new aw4("application/x-scte35"));
                                    case 135:
                                        return new j35(new x4(str, mr8Var.c(), 0, "video/mp2t"));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new j35(new un1(str, mr8Var.c(), 4096));
        }
        return new j35(new dq2(new ri6(1, b(mr8Var)), "video/mp2t"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public List b(mr8 mr8Var) {
        String str;
        int i;
        List listSingletonList;
        boolean zC = c(32);
        List list = this.b;
        if (zC) {
            return list;
        }
        y05 y05Var = new y05((byte[]) mr8Var.d);
        ArrayList arrayList = list;
        while (y05Var.a() > 0) {
            int iA = y05Var.A();
            int iA2 = y05Var.b + y05Var.A();
            if (iA == 134) {
                arrayList = new ArrayList();
                int iA3 = y05Var.A() & 31;
                for (int i2 = 0; i2 < iA3; i2++) {
                    String strY = y05Var.y(3, StandardCharsets.UTF_8);
                    int iA4 = y05Var.A();
                    boolean z = (iA4 & 128) != 0;
                    if (z) {
                        i = iA4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bA = (byte) y05Var.A();
                    y05Var.O(1);
                    if (z) {
                        boolean z2 = (bA & 64) != 0;
                        byte[] bArr = mk0.a;
                        listSingletonList = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    te2 te2Var = new te2();
                    te2Var.m = je4.p(str);
                    te2Var.d = strY;
                    te2Var.J = i;
                    te2Var.p = listSingletonList;
                    arrayList.add(new ue2(te2Var));
                }
            }
            y05Var.N(iA2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public boolean c(int i) {
        return (this.a & i) != 0;
    }

    public dc1(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public dc1(ArrayList arrayList) {
        this.a = 0;
        this.b = arrayList;
    }
}
