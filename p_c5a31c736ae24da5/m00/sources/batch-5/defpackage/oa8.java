package defpackage;

import android.util.Log;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oa8 {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;
    public final /* synthetic */ int g;
    public final /* synthetic */ ua8 h;
    public final bm8 i;

    public oa8(ua8 ua8Var, String str, int i, bm8 bm8Var, int i2) {
        this.g = i2;
        this.h = ua8Var;
        this.a = str;
        this.b = i;
        this.i = bm8Var;
    }

    public static Boolean c(boolean z, Boolean bool) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, tf8 tf8Var, yg8 yg8Var) {
        List listT;
        lq7.l(tf8Var);
        if (str != null && tf8Var.o() && tf8Var.w() != 1 && (tf8Var.w() != 7 ? tf8Var.p() : tf8Var.u() != 0)) {
            int iW = tf8Var.w();
            boolean zS = tf8Var.s();
            String strQ = (zS || iW == 2 || iW == 7) ? tf8Var.q() : tf8Var.q().toUpperCase(Locale.ENGLISH);
            if (tf8Var.u() == 0) {
                listT = null;
            } else {
                listT = tf8Var.t();
                if (!zS) {
                    ArrayList arrayList = new ArrayList(listT.size());
                    Iterator it = listT.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    listT = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = iW == 2 ? strQ : null;
            if (iW != 7 ? strQ != null : listT != null && !listT.isEmpty()) {
                if (!zS && iW != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (iW - 1) {
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != zS ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (yg8Var != null) {
                                    yg8Var.G.c(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(strQ));
                    case 3:
                        return Boolean.valueOf(str.endsWith(strQ));
                    case 4:
                        return Boolean.valueOf(str.contains(strQ));
                    case 5:
                        return Boolean.valueOf(str.equals(strQ));
                    case 6:
                        if (listT != null) {
                            return Boolean.valueOf(listT.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0089 */
    /* JADX WARN: Code duplicated, block: B:40:0x008c */
    /* JADX WARN: Code duplicated, block: B:42:0x008f */
    /* JADX WARN: Code duplicated, block: B:45:0x0094 */
    /* JADX WARN: Code duplicated, block: B:48:0x009c */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa */
    /* JADX WARN: Code duplicated, block: B:77:0x0101 */
    /* JADX WARN: Code duplicated, block: B:80:0x0107 */
    /* JADX WARN: Code duplicated, block: B:82:0x010a */
    /* JADX WARN: Code duplicated, block: B:85:0x0111 */
    public static Boolean e(BigDecimal bigDecimal, qf8 qf8Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i;
        lq7.l(qf8Var);
        if (qf8Var.o()) {
            if (qf8Var.y() != 1 && (qf8Var.y() != 5 ? qf8Var.r() : qf8Var.t() && qf8Var.v())) {
                int iY = qf8Var.y();
                try {
                    if (qf8Var.y() == 5) {
                        if (dh8.M1(qf8Var.u()) && dh8.M1(qf8Var.w())) {
                            BigDecimal bigDecimal5 = new BigDecimal(qf8Var.u());
                            bigDecimal4 = new BigDecimal(qf8Var.w());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (iY == 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                                i = iY - 1;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i == 4 && bigDecimal3 != null) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d != 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                            }
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (dh8.M1(qf8Var.s())) {
                        bigDecimal2 = new BigDecimal(qf8Var.s());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (iY == 5) {
                            i = iY - 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i = iY - 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0279 */
    /* JADX WARN: Code duplicated, block: B:105:0x0299 */
    /* JADX WARN: Code duplicated, block: B:111:0x02b5 */
    /* JADX WARN: Code duplicated, block: B:115:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:120:0x02de */
    /* JADX WARN: Code duplicated, block: B:126:0x02fc */
    /* JADX WARN: Code duplicated, block: B:131:0x030a */
    /* JADX WARN: Code duplicated, block: B:133:0x0310 */
    /* JADX WARN: Code duplicated, block: B:135:0x0324 */
    /* JADX WARN: Code duplicated, block: B:137:0x032a */
    /* JADX WARN: Code duplicated, block: B:139:0x0332 */
    /* JADX WARN: Code duplicated, block: B:141:0x033c */
    /* JADX WARN: Code duplicated, block: B:150:0x035f */
    /* JADX WARN: Code duplicated, block: B:153:0x0368 */
    /* JADX WARN: Code duplicated, block: B:158:0x039f */
    /* JADX WARN: Code duplicated, block: B:159:0x03b2 */
    /* JADX WARN: Code duplicated, block: B:199:0x0343 */
    /* JADX WARN: Code duplicated, block: B:208:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:209:0x019f */
    /* JADX WARN: Code duplicated, block: B:210:0x023e */
    /* JADX WARN: Code duplicated, block: B:211:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:212:0x01f7 */
    /* JADX WARN: Code duplicated, block: B:213:0x01de */
    /* JADX WARN: Code duplicated, block: B:214:0x0216 */
    /* JADX WARN: Code duplicated, block: B:215:0x01fd */
    /* JADX WARN: Code duplicated, block: B:216:0x0228 */
    /* JADX WARN: Code duplicated, block: B:218:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:222:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:223:0x026b */
    /* JADX WARN: Code duplicated, block: B:224:0x0287 */
    /* JADX WARN: Code duplicated, block: B:225:0x016d */
    /* JADX WARN: Code duplicated, block: B:226:0x02bb */
    /* JADX WARN: Code duplicated, block: B:227:0x0306 */
    /* JADX WARN: Code duplicated, block: B:228:0x02cc */
    /* JADX WARN: Code duplicated, block: B:229:0x016d */
    /* JADX WARN: Code duplicated, block: B:230:0x0302 */
    /* JADX WARN: Code duplicated, block: B:231:0x0399 */
    /* JADX WARN: Code duplicated, block: B:232:0x0384 */
    /* JADX WARN: Code duplicated, block: B:233:0x036f */
    /* JADX WARN: Code duplicated, block: B:234:0x03c9 */
    /* JADX WARN: Code duplicated, block: B:235:0x0365 */
    /* JADX WARN: Code duplicated, block: B:236:0x0281 */
    /* JADX WARN: Code duplicated, block: B:237:0x02c6 */
    /* JADX WARN: Code duplicated, block: B:58:0x017c */
    /* JADX WARN: Code duplicated, block: B:61:0x018f */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8 */
    /* JADX WARN: Code duplicated, block: B:74:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:75:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:81:0x0207 */
    /* JADX WARN: Code duplicated, block: B:82:0x0210 */
    /* JADX WARN: Code duplicated, block: B:86:0x021c */
    /* JADX WARN: Code duplicated, block: B:91:0x024c */
    /* JADX WARN: Code duplicated, block: B:96:0x0260 */
    public boolean a(Long l, Long l2, zh8 zh8Var, long j, rc8 rc8Var, boolean z) {
        HashSet hashSet;
        Iterator it;
        ok okVar;
        Iterator it2;
        Iterator it3;
        nf8 nf8Var;
        boolean z2;
        String strV;
        Object obj;
        Boolean boolE;
        double dDoubleValue;
        Boolean boolE2;
        String str;
        qf8 qf8VarR;
        long j2;
        Boolean boolE3;
        ei8 ei8Var;
        Long lValueOf;
        Double dValueOf;
        nf8 nf8Var2;
        Boolean boolE4;
        int i;
        up8.a();
        ua8 ua8Var = this.h;
        ni8 ni8Var = (ni8) ((ko8) ua8Var).y;
        qb8 qb8Var = ni8Var.A;
        yg8 yg8Var = ni8Var.C;
        qg8 qg8Var = ni8Var.G;
        wf8 wf8Var = xf8.F0;
        String str2 = this.a;
        boolean zQ1 = qb8Var.q1(str2, wf8Var);
        lf8 lf8Var = (lf8) this.i;
        long j3 = lf8Var.z() ? rc8Var.e : j;
        ni8.g(yg8Var);
        a20 a20Var = yg8Var.L;
        a20 a20Var2 = yg8Var.G;
        boolean zIsLoggable = Log.isLoggable(yg8Var.q1(), 2);
        int i2 = this.b;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (zIsLoggable) {
            ni8.g(yg8Var);
            a20Var.e(Integer.valueOf(i2), lf8Var.o() ? Integer.valueOf(lf8Var.p()) : null, qg8Var.a(lf8Var.q()), "Evaluating filter. audience, filter, event");
            ni8.g(yg8Var);
            dh8 dh8Var = ((eo8) ua8Var).z.D;
            fp8.R(dh8Var);
            StringBuilder sb = new StringBuilder();
            sb.append("\nevent_filter {\n");
            if (lf8Var.o()) {
                i = 0;
                dh8.y1(sb, 0, "filter_id", Integer.valueOf(lf8Var.p()));
            } else {
                i = 0;
            }
            dh8.y1(sb, i, "event_name", ((ni8) ((ko8) dh8Var).y).G.a(lf8Var.q()));
            String strU1 = dh8.u1(lf8Var.w(), lf8Var.x(), lf8Var.z());
            if (!strU1.isEmpty()) {
                dh8.y1(sb, 0, "filter_type", strU1);
            }
            if (lf8Var.u()) {
                dh8.z1(sb, 1, "event_count_filter", lf8Var.v());
            }
            if (lf8Var.s() > 0) {
                sb.append("  filters {\n");
                Iterator it4 = lf8Var.r().iterator();
                while (it4.hasNext()) {
                    dh8Var.r1(sb, 2, (nf8) it4.next());
                }
            }
            dh8.s1(1, sb);
            sb.append("}\n}\n");
            a20Var.c(sb.toString(), "Filter definition");
        }
        if (!lf8Var.o() || lf8Var.p() > 256) {
            ni8.g(yg8Var);
            a20Var2.d(yg8.o1(str2), String.valueOf(lf8Var.o() ? Integer.valueOf(lf8Var.p()) : null), "Invalid event filter ID. appId, id");
            return false;
        }
        boolean z3 = lf8Var.w() || lf8Var.x() || lf8Var.z();
        if (z && !z3) {
            ni8.g(yg8Var);
            a20Var.d(Integer.valueOf(i2), lf8Var.o() ? Integer.valueOf(lf8Var.p()) : null, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        String strR = zh8Var.r();
        if (!lf8Var.u()) {
            hashSet = new HashSet();
            it = lf8Var.r().iterator();
            while (true) {
                if (it.hasNext()) {
                    okVar = new ok(0);
                    it2 = zh8Var.o().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = lf8Var.r().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    zQ1 = zQ1;
                                    yg8Var = yg8Var;
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                nf8Var = (nf8) it3.next();
                                if (nf8Var.s()) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                strV = nf8Var.v();
                                if (strV.isEmpty()) {
                                    obj = okVar.get(strV);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                zQ1 = zQ1;
                                                yg8Var = yg8Var;
                                                if (obj == null) {
                                                    ni8.g(yg8Var);
                                                    a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "Unknown param type. event, param");
                                                    break;
                                                }
                                                ni8.g(yg8Var);
                                                a20Var.d(qg8Var.a(strR), qg8Var.b(strV), "Missing param for filter. event, param");
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (nf8Var.o()) {
                                                if (nf8Var.q()) {
                                                    zQ1 = zQ1;
                                                    yg8Var = yg8Var;
                                                    ni8.g(yg8Var);
                                                    a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "No filter for String param. event, param");
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (dh8.M1(str)) {
                                                    zQ1 = zQ1;
                                                    yg8Var = yg8Var;
                                                    ni8.g(yg8Var);
                                                    a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "Invalid param value for number filter. event, param");
                                                    break;
                                                }
                                                qf8VarR = nf8Var.r();
                                                if (dh8.M1(str)) {
                                                    try {
                                                        zQ1 = zQ1;
                                                        yg8Var = yg8Var;
                                                        j2 = 0;
                                                        try {
                                                            boolE3 = e(new BigDecimal(str), qf8VarR, 0.0d);
                                                        } catch (NumberFormatException unused) {
                                                            boolE3 = null;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                        zQ1 = zQ1;
                                                        yg8Var = yg8Var;
                                                        j2 = 0;
                                                    }
                                                } else {
                                                    boolE3 = null;
                                                }
                                                if (boolE3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolE3.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                yg8Var = yg8Var;
                                                zQ1 = zQ1;
                                            } else {
                                                tf8 tf8VarP = nf8Var.p();
                                                ni8.g(yg8Var);
                                                boolE3 = d((String) obj, tf8VarP, yg8Var);
                                            }
                                            j2 = 0;
                                            if (boolE3 != null) {
                                                break;
                                                break;
                                            }
                                            if (boolE3.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            yg8Var = yg8Var;
                                            zQ1 = zQ1;
                                        } else if (nf8Var.q()) {
                                            dDoubleValue = ((Double) obj).doubleValue();
                                            try {
                                                boolE2 = e(new BigDecimal(dDoubleValue), nf8Var.r(), Math.ulp(dDoubleValue));
                                            } catch (NumberFormatException unused3) {
                                                boolE2 = null;
                                            }
                                            if (boolE2 != null) {
                                                if (boolE2.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        } else {
                                            ni8.g(yg8Var);
                                            a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "No number filter for double param. event, param");
                                        }
                                    } else if (nf8Var.q()) {
                                        try {
                                            boolE = e(new BigDecimal(((Long) obj).longValue()), nf8Var.r(), 0.0d);
                                        } catch (NumberFormatException unused4) {
                                            boolE = null;
                                        }
                                        if (boolE != null) {
                                            if (boolE.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    } else {
                                        ni8.g(yg8Var);
                                        a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "No number filter for long param. event, param");
                                    }
                                } else {
                                    ni8.g(yg8Var);
                                    a20Var2.c(qg8Var.a(strR), "Event has empty param name. event");
                                }
                            }
                        } else {
                            ei8Var = (ei8) it2.next();
                            if (!hashSet.contains(ei8Var.p())) {
                                if (ei8Var.s()) {
                                    String strP = ei8Var.p();
                                    if (ei8Var.s()) {
                                        lValueOf = Long.valueOf(ei8Var.t());
                                    } else {
                                        lValueOf = null;
                                    }
                                    okVar.put(strP, lValueOf);
                                } else if (ei8Var.w()) {
                                    String strP2 = ei8Var.p();
                                    if (ei8Var.w()) {
                                        dValueOf = Double.valueOf(ei8Var.x());
                                    } else {
                                        dValueOf = null;
                                    }
                                    okVar.put(strP2, dValueOf);
                                } else if (ei8Var.q()) {
                                    okVar.put(ei8Var.p(), ei8Var.r());
                                } else {
                                    ni8.g(yg8Var);
                                    a20Var2.d(qg8Var.a(strR), qg8Var.b(ei8Var.p()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    nf8Var2 = (nf8) it.next();
                    if (nf8Var2.v().isEmpty()) {
                        ni8.g(yg8Var);
                        a20Var2.c(qg8Var.a(strR), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(nf8Var2.v());
                    }
                }
                zQ1 = zQ1;
                yg8Var = yg8Var;
                break;
            }
        }
        try {
            boolE4 = e(new BigDecimal(j3), lf8Var.v(), 0.0d);
        } catch (NumberFormatException unused5) {
            boolE4 = null;
        }
        if (boolE4 != null) {
            if (boolE4.booleanValue()) {
                hashSet = new HashSet();
                it = lf8Var.r().iterator();
                while (true) {
                    if (it.hasNext()) {
                        okVar = new ok(0);
                        it2 = zh8Var.o().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it3 = lf8Var.r().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        zQ1 = zQ1;
                                        yg8Var = yg8Var;
                                        bool = Boolean.TRUE;
                                        break;
                                    }
                                    nf8Var = (nf8) it3.next();
                                    if (nf8Var.s() || !nf8Var.t()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    strV = nf8Var.v();
                                    if (strV.isEmpty()) {
                                        obj = okVar.get(strV);
                                        if (obj instanceof Long) {
                                            if (obj instanceof Double) {
                                                if (obj instanceof String) {
                                                    zQ1 = zQ1;
                                                    yg8Var = yg8Var;
                                                    if (obj == null) {
                                                        ni8.g(yg8Var);
                                                        a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "Unknown param type. event, param");
                                                        break;
                                                    }
                                                    ni8.g(yg8Var);
                                                    a20Var.d(qg8Var.a(strR), qg8Var.b(strV), "Missing param for filter. event, param");
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                if (nf8Var.o()) {
                                                    if (nf8Var.q()) {
                                                        zQ1 = zQ1;
                                                        yg8Var = yg8Var;
                                                        ni8.g(yg8Var);
                                                        a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "No filter for String param. event, param");
                                                        break;
                                                    }
                                                    str = (String) obj;
                                                    if (dh8.M1(str)) {
                                                        zQ1 = zQ1;
                                                        yg8Var = yg8Var;
                                                        ni8.g(yg8Var);
                                                        a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "Invalid param value for number filter. event, param");
                                                        break;
                                                    }
                                                    qf8VarR = nf8Var.r();
                                                    if (dh8.M1(str)) {
                                                        boolE3 = null;
                                                    } else {
                                                        try {
                                                            zQ1 = zQ1;
                                                            yg8Var = yg8Var;
                                                            j2 = 0;
                                                            try {
                                                                boolE3 = e(new BigDecimal(str), qf8VarR, 0.0d);
                                                            } catch (NumberFormatException unused6) {
                                                                boolE3 = null;
                                                            }
                                                        } catch (NumberFormatException unused7) {
                                                            zQ1 = zQ1;
                                                            yg8Var = yg8Var;
                                                            j2 = 0;
                                                        }
                                                    }
                                                    if (boolE3 != null) {
                                                        break;
                                                    }
                                                    if (boolE3.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    yg8Var = yg8Var;
                                                    zQ1 = zQ1;
                                                } else {
                                                    tf8 tf8VarP2 = nf8Var.p();
                                                    ni8.g(yg8Var);
                                                    boolE3 = d((String) obj, tf8VarP2, yg8Var);
                                                }
                                                j2 = 0;
                                                if (boolE3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolE3.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                yg8Var = yg8Var;
                                                zQ1 = zQ1;
                                            } else if (nf8Var.q()) {
                                                ni8.g(yg8Var);
                                                a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "No number filter for double param. event, param");
                                            } else {
                                                dDoubleValue = ((Double) obj).doubleValue();
                                                try {
                                                    boolE2 = e(new BigDecimal(dDoubleValue), nf8Var.r(), Math.ulp(dDoubleValue));
                                                } catch (NumberFormatException unused8) {
                                                    boolE2 = null;
                                                }
                                                if (boolE2 != null) {
                                                    if (boolE2.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (nf8Var.q()) {
                                            ni8.g(yg8Var);
                                            a20Var2.d(qg8Var.a(strR), qg8Var.b(strV), "No number filter for long param. event, param");
                                        } else {
                                            try {
                                                boolE = e(new BigDecimal(((Long) obj).longValue()), nf8Var.r(), 0.0d);
                                            } catch (NumberFormatException unused9) {
                                                boolE = null;
                                            }
                                            if (boolE != null) {
                                                if (boolE.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                    } else {
                                        ni8.g(yg8Var);
                                        a20Var2.c(qg8Var.a(strR), "Event has empty param name. event");
                                    }
                                }
                            } else {
                                ei8Var = (ei8) it2.next();
                                if (!hashSet.contains(ei8Var.p())) {
                                    if (ei8Var.s()) {
                                        String strP3 = ei8Var.p();
                                        if (ei8Var.s()) {
                                            lValueOf = Long.valueOf(ei8Var.t());
                                        } else {
                                            lValueOf = null;
                                        }
                                        okVar.put(strP3, lValueOf);
                                    } else if (ei8Var.w()) {
                                        String strP4 = ei8Var.p();
                                        if (ei8Var.w()) {
                                            dValueOf = Double.valueOf(ei8Var.x());
                                        } else {
                                            dValueOf = null;
                                        }
                                        okVar.put(strP4, dValueOf);
                                    } else if (ei8Var.q()) {
                                        okVar.put(ei8Var.p(), ei8Var.r());
                                    } else {
                                        ni8.g(yg8Var);
                                        a20Var2.d(qg8Var.a(strR), qg8Var.b(ei8Var.p()), "Unknown value for param. event, param");
                                    }
                                }
                            }
                        }
                    } else {
                        nf8Var2 = (nf8) it.next();
                        if (nf8Var2.v().isEmpty()) {
                            ni8.g(yg8Var);
                            a20Var2.c(qg8Var.a(strR), "null or empty param name in filter. event");
                        } else {
                            hashSet.add(nf8Var2.v());
                        }
                    }
                }
            } else {
                bool = Boolean.FALSE;
            }
        }
        zQ1 = zQ1;
        yg8Var = yg8Var;
        break;
        ni8.g(yg8Var);
        a20Var.c(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (!z3 || !zh8Var.s()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(zh8Var.t());
        if (lf8Var.x()) {
            if (zQ1 && lf8Var.u()) {
                lValueOf2 = l;
            }
            this.f = lValueOf2;
            return true;
        }
        if (zQ1 && lf8Var.u()) {
            lValueOf2 = l2;
        }
        this.e = lValueOf2;
        return true;
    }

    public boolean b(Long l, Long l2, bj8 bj8Var, boolean z) {
        boolean z2;
        Boolean boolC;
        Boolean boolE;
        Boolean boolE2;
        Boolean boolE3;
        up8.a();
        ni8 ni8Var = (ni8) ((ko8) this.h).y;
        qb8 qb8Var = ni8Var.A;
        qg8 qg8Var = ni8Var.G;
        yg8 yg8Var = ni8Var.C;
        boolean zQ1 = qb8Var.q1(this.a, xf8.D0);
        sf8 sf8Var = (sf8) this.i;
        boolean zS = sf8Var.s();
        boolean zT = sf8Var.t();
        boolean zV = sf8Var.v();
        boolean z3 = zS || zT || zV;
        if (z && !z3) {
            ni8.g(yg8Var);
            yg8Var.L.d(Integer.valueOf(this.b), sf8Var.o() ? Integer.valueOf(sf8Var.p()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        nf8 nf8VarR = sf8Var.r();
        boolean zT2 = nf8VarR.t();
        if (!bj8Var.t()) {
            z2 = zV;
            if (bj8Var.x()) {
                if (nf8VarR.q()) {
                    double dY = bj8Var.y();
                    try {
                        boolE2 = e(new BigDecimal(dY), nf8VarR.r(), Math.ulp(dY));
                    } catch (NumberFormatException unused) {
                        boolE2 = null;
                    }
                    boolC = c(zT2, boolE2);
                } else {
                    ni8.g(yg8Var);
                    yg8Var.G.c(qg8Var.c(bj8Var.q()), "No number filter for double property. property");
                    boolC = null;
                }
            } else if (!bj8Var.r()) {
                ni8.g(yg8Var);
                yg8Var.G.c(qg8Var.c(bj8Var.q()), "User property has no value, property");
                boolC = null;
            } else if (nf8VarR.o()) {
                String strS = bj8Var.s();
                tf8 tf8VarP = nf8VarR.p();
                ni8.g(yg8Var);
                boolC = c(zT2, d(strS, tf8VarP, yg8Var));
            } else if (!nf8VarR.q()) {
                ni8.g(yg8Var);
                yg8Var.G.c(qg8Var.c(bj8Var.q()), "No string or number filter defined. property");
                boolC = null;
            } else if (dh8.M1(bj8Var.s())) {
                String strS2 = bj8Var.s();
                qf8 qf8VarR = nf8VarR.r();
                if (dh8.M1(strS2)) {
                    try {
                        boolE = e(new BigDecimal(strS2), qf8VarR, 0.0d);
                    } catch (NumberFormatException unused2) {
                        boolE = null;
                    }
                } else {
                    boolE = null;
                }
                boolC = c(zT2, boolE);
            } else {
                ni8.g(yg8Var);
                yg8Var.G.d(qg8Var.c(bj8Var.q()), bj8Var.s(), "Invalid user property value for Numeric number filter. property, value");
                boolC = null;
            }
        } else if (nf8VarR.q()) {
            z2 = zV;
            try {
                boolE3 = e(new BigDecimal(bj8Var.u()), nf8VarR.r(), 0.0d);
            } catch (NumberFormatException unused3) {
                boolE3 = null;
            }
            boolC = c(zT2, boolE3);
        } else {
            ni8.g(yg8Var);
            yg8Var.G.c(qg8Var.c(bj8Var.q()), "No number filter for long property. property");
            z2 = zV;
            boolC = null;
        }
        ni8.g(yg8Var);
        yg8Var.L.c(boolC == null ? "null" : boolC, "Property filter result");
        if (boolC == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (!z2 || boolC.booleanValue()) {
            if (!z || sf8Var.s()) {
                this.d = boolC;
            }
            if (boolC.booleanValue() && z3 && bj8Var.o()) {
                long jP = bj8Var.p();
                if (l != null) {
                    jP = l.longValue();
                }
                if (zQ1 && sf8Var.s() && !sf8Var.t() && l2 != null) {
                    jP = l2.longValue();
                }
                if (sf8Var.t()) {
                    this.f = Long.valueOf(jP);
                } else {
                    this.e = Long.valueOf(jP);
                }
            }
        }
        return true;
    }
}
