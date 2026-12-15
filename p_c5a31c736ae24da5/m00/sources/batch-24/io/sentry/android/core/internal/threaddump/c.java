package io.sentry.android.core.internal.threaddump;

import io.sentry.d;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.a0;
import io.sentry.protocol.c0;
import io.sentry.protocol.e0;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    public static final Pattern h = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");
    public static final Pattern i = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");
    public static final Pattern j = Pattern.compile("----- pid (\\d+) at .*");
    public static final Pattern k = Pattern.compile("\\s*\\|\\s*sysTid=(\\d+).*");
    public static final Pattern l = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");
    public static final Pattern m = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");
    public static final Pattern n = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");
    public static final Pattern o = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    public static final Pattern p = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    public static final Pattern q = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    public static final Pattern r = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    public static final Pattern s = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");
    public static final Pattern t = Pattern.compile(" *- waiting to lock an unknown object");
    public static final Pattern u = Pattern.compile("\\s+");
    public final r6 a;
    public final boolean b;
    public Long c;
    public final d d;
    public final d g = new d();
    public final HashMap e = new HashMap();
    public final ArrayList f = new ArrayList();

    public c(r6 r6Var, boolean z) {
        this.a = r6Var;
        this.b = z;
        this.d = new d(r6Var);
    }

    public static void a(e0 e0Var, s5 s5Var) {
        Map map = e0Var.G;
        if (map == null) {
            map = new HashMap();
        }
        s5 s5Var2 = (s5) map.get(s5Var.y);
        if (s5Var2 != null) {
            s5Var2.x = Math.max(s5Var2.x, s5Var.x);
        } else {
            String str = s5Var.y;
            s5 s5Var3 = new s5();
            s5Var3.x = s5Var.x;
            s5Var3.y = str;
            s5Var3.z = s5Var.z;
            s5Var3.A = s5Var.A;
            s5Var3.B = s5Var.B;
            s5Var3.C = io.sentry.util.c.p(s5Var.C);
            map.put(str, s5Var3);
        }
        e0Var.G = map;
    }

    public static Long b(Matcher matcher, int i2) {
        String strGroup = matcher.group(i2);
        if (strGroup == null || strGroup.length() == 0) {
            return null;
        }
        return Long.valueOf(Long.parseLong(strGroup));
    }

    public static boolean c(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0301 */
    /* JADX WARN: Code duplicated, block: B:105:0x030e */
    /* JADX WARN: Code duplicated, block: B:119:0x0354 */
    /* JADX WARN: Code duplicated, block: B:123:0x0377 */
    /* JADX WARN: Code duplicated, block: B:125:0x0382 */
    /* JADX WARN: Code duplicated, block: B:131:0x03ac */
    /* JADX WARN: Code duplicated, block: B:134:0x03ce */
    /* JADX WARN: Code duplicated, block: B:135:0x03d1 */
    /* JADX WARN: Code duplicated, block: B:137:0x03d7 */
    /* JADX WARN: Code duplicated, block: B:139:0x03df */
    /* JADX WARN: Code duplicated, block: B:140:0x03ff */
    /* JADX WARN: Code duplicated, block: B:142:0x040c */
    /* JADX WARN: Code duplicated, block: B:144:0x0417 */
    /* JADX WARN: Code duplicated, block: B:146:0x0421 */
    /* JADX WARN: Code duplicated, block: B:153:0x045c */
    /* JADX WARN: Code duplicated, block: B:155:0x0462 */
    /* JADX WARN: Code duplicated, block: B:156:0x0464 */
    /* JADX WARN: Code duplicated, block: B:157:0x0486 */
    /* JADX WARN: Code duplicated, block: B:159:0x048c */
    /* JADX WARN: Code duplicated, block: B:160:0x048e */
    /* JADX WARN: Code duplicated, block: B:161:0x04b0 */
    /* JADX WARN: Code duplicated, block: B:163:0x04b6 */
    /* JADX WARN: Code duplicated, block: B:164:0x04b8 */
    /* JADX WARN: Code duplicated, block: B:165:0x04db */
    /* JADX WARN: Code duplicated, block: B:167:0x04e1 */
    /* JADX WARN: Code duplicated, block: B:168:0x04e3 */
    /* JADX WARN: Code duplicated, block: B:170:0x0512 */
    /* JADX WARN: Code duplicated, block: B:171:0x0514 */
    /* JADX WARN: Code duplicated, block: B:173:0x051d */
    /* JADX WARN: Code duplicated, block: B:174:0x051f */
    /* JADX WARN: Code duplicated, block: B:177:0x0544 */
    /* JADX WARN: Code duplicated, block: B:178:0x0546 */
    /* JADX WARN: Code duplicated, block: B:180:0x054f */
    /* JADX WARN: Code duplicated, block: B:181:0x0551 */
    /* JADX WARN: Code duplicated, block: B:182:0x055e */
    /* JADX WARN: Code duplicated, block: B:184:0x0564 */
    /* JADX WARN: Code duplicated, block: B:191:0x0593 */
    /* JADX WARN: Code duplicated, block: B:217:0x057f */
    /* JADX WARN: Code duplicated, block: B:218:0x057f */
    /* JADX WARN: Code duplicated, block: B:219:0x02db */
    /* JADX WARN: Code duplicated, block: B:220:0x02cf */
    /* JADX WARN: Code duplicated, block: B:224:0x056d */
    /* JADX WARN: Code duplicated, block: B:64:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:91:0x02c9 */
    /* JADX WARN: Code duplicated, block: B:95:0x02df */
    /* JADX WARN: Code duplicated, block: B:97:0x02e9 */
    public final void d(b bVar) {
        Pattern pattern;
        Matcher matcher;
        Pattern pattern2;
        ArrayList arrayList;
        Matcher matcher2;
        Matcher matcher3;
        r6 r6Var;
        ArrayList arrayList2;
        Matcher matcher4;
        Matcher matcher5;
        Matcher matcher6;
        Matcher matcher7;
        Matcher matcher8;
        Matcher matcher9;
        Matcher matcher10;
        Matcher matcher11;
        Matcher matcher12;
        Matcher matcher13;
        Matcher matcher14;
        a0 a0Var;
        c0 c0Var;
        a aVarA;
        String str;
        Matcher matcher15;
        Matcher matcher16;
        Matcher matcher17;
        String strGroup;
        String strGroup2;
        a0 a0Var2;
        String strGroup3;
        Integer numValueOf;
        String strGroup4;
        String strA;
        HashMap map;
        String strGroup5;
        String strGroup6;
        String strGroup7;
        Integer numValueOf2;
        Long lB;
        b bVar2 = bVar;
        int i2 = bVar2.a;
        Pattern pattern3 = h;
        String str2 = "";
        Matcher matcher18 = pattern3.matcher("");
        Pattern pattern4 = i;
        Matcher matcher19 = pattern4.matcher("");
        Matcher matcher20 = j.matcher("");
        while (true) {
            int i3 = bVar2.b;
            ArrayList<e0> arrayList3 = this.f;
            if (i3 >= i2) {
                for (e0 e0Var : arrayList3) {
                    Boolean bool = Boolean.TRUE;
                    if (bool.equals(e0Var.E)) {
                        e0Var.z = "main";
                        e0Var.B = bool;
                        e0Var.C = Boolean.valueOf(!this.b);
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        e0Var.B = bool2;
                        e0Var.C = bool2;
                        e0Var.E = bool2;
                    }
                }
                return;
            }
            a aVarA2 = bVar2.a();
            String str3 = "Internal error while parsing thread dump.";
            r6 r6Var2 = this.a;
            if (aVarA2 == null) {
                r6Var2.getLogger().t(r5.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                return;
            }
            String str4 = aVarA2.a;
            Long lValueOf = null;
            if (c(matcher18, str4) || c(matcher19, str4)) {
                bVar2.b--;
                e0 e0Var2 = new e0();
                Matcher matcher21 = pattern3.matcher(str2);
                Matcher matcher22 = pattern4.matcher(str2);
                pattern = pattern3;
                if (bVar2.b >= i2) {
                    matcher = matcher18;
                    pattern2 = pattern4;
                    matcher3 = matcher19;
                    matcher2 = matcher20;
                    arrayList = arrayList3;
                    e0Var2 = null;
                } else {
                    a aVarA3 = bVar2.a();
                    if (aVarA3 == null) {
                        r6Var2.getLogger().t(r5.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                        matcher = matcher18;
                        pattern2 = pattern4;
                        matcher3 = matcher19;
                        matcher2 = matcher20;
                        arrayList = arrayList3;
                        e0Var2 = null;
                    } else {
                        String str5 = aVarA3.a;
                        matcher = matcher18;
                        pattern2 = pattern4;
                        if (c(matcher21, str5)) {
                            Long lB2 = b(matcher21, 4);
                            if (lB2 == null) {
                                r6Var2.getLogger().t(r5.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                                matcher3 = matcher19;
                                matcher2 = matcher20;
                                arrayList = arrayList3;
                                e0Var2 = null;
                            } else {
                                e0Var2.x = lB2;
                                String strGroup8 = matcher21.group(1);
                                e0Var2.z = strGroup8;
                                if ("main".equals(strGroup8)) {
                                    e0Var2.E = Boolean.TRUE;
                                }
                                String strGroup9 = matcher21.group(5);
                                if (strGroup9 != null) {
                                    if (strGroup9.contains(" ")) {
                                        e0Var2.A = strGroup9.substring(0, strGroup9.indexOf(32));
                                    } else {
                                        e0Var2.A = strGroup9;
                                    }
                                }
                                r6Var = (r6) this.d.x;
                                arrayList2 = new ArrayList();
                                matcher4 = l.matcher(str2);
                                matcher5 = m.matcher(str2);
                                matcher6 = n.matcher(str2);
                                matcher7 = o.matcher(str2);
                                matcher8 = q.matcher(str2);
                                matcher3 = matcher19;
                                matcher9 = p.matcher(str2);
                                matcher2 = matcher20;
                                matcher10 = s.matcher(str2);
                                Matcher matcher23 = r.matcher(str2);
                                arrayList = arrayList3;
                                matcher11 = t.matcher(str2);
                                matcher12 = u.matcher(str2);
                                matcher13 = k.matcher(str2);
                                str2 = str2;
                                matcher14 = matcher23;
                                a0Var = null;
                                while (true) {
                                    if (bVar2.b >= i2) {
                                        aVarA = bVar2.a();
                                        if (aVarA == null) {
                                            r6Var2.getLogger().t(r5.WARNING, str3, new Object[0]);
                                        } else {
                                            str = aVarA.a;
                                            if (c(matcher13, str)) {
                                                lB = b(matcher13, 1);
                                                if (lB != null && lB.equals(this.c)) {
                                                    e0Var2.E = Boolean.TRUE;
                                                }
                                                i2 = i2;
                                            } else {
                                                i2 = i2;
                                                if (c(matcher5, str)) {
                                                    a0Var = new a0();
                                                    strGroup5 = matcher5.group(1);
                                                    strGroup6 = matcher5.group(2);
                                                    if (strGroup5 != null && !strGroup5.isEmpty()) {
                                                        strGroup6 = bv0.i(strGroup5, ".", strGroup6);
                                                    }
                                                    a0Var.C = strGroup6;
                                                    a0Var.B = matcher5.group(3);
                                                    a0Var.A = matcher5.group(4);
                                                    strGroup7 = matcher5.group(5);
                                                    if (strGroup7 != null || strGroup7.length() == 0) {
                                                        numValueOf2 = null;
                                                    } else {
                                                        int i4 = Integer.parseInt(strGroup7);
                                                        numValueOf2 = Integer.valueOf(i4);
                                                        if (i4 < 0) {
                                                            numValueOf2 = null;
                                                        }
                                                    }
                                                    a0Var.D = numValueOf2;
                                                    a0Var.H = d.B(strGroup6, r6Var.getInAppIncludes(), r6Var.getInAppExcludes());
                                                    arrayList2.add(a0Var);
                                                } else {
                                                    matcher13 = matcher13;
                                                    if (c(matcher4, str)) {
                                                        a0Var2 = new a0();
                                                        a0Var2.I = matcher4.group(3);
                                                        a0Var2.B = matcher4.group(6);
                                                        strGroup3 = matcher4.group(7);
                                                        if (strGroup3 != null || strGroup3.length() == 0) {
                                                            numValueOf = null;
                                                        } else {
                                                            numValueOf = Integer.valueOf(Integer.parseInt(strGroup3));
                                                        }
                                                        a0Var2.D = numValueOf;
                                                        a0Var2.N = "0x" + matcher4.group(2);
                                                        a0Var2.K = "native";
                                                        strGroup4 = matcher4.group(8);
                                                        if (strGroup4 == null) {
                                                            strA = null;
                                                        } else {
                                                            strA = io.sentry.config.a.a(strGroup4);
                                                        }
                                                        if (strA != null) {
                                                            map = this.e;
                                                            if (!map.containsKey(strA)) {
                                                                DebugImage debugImage = new DebugImage();
                                                                debugImage.setDebugId(strA);
                                                                debugImage.setType("elf");
                                                                debugImage.setCodeFile(matcher4.group(4));
                                                                debugImage.setCodeId(strGroup4);
                                                                map.put(strA, debugImage);
                                                            }
                                                            a0Var2.O = "rel:".concat(strA);
                                                        } else {
                                                            matcher5 = matcher5;
                                                            str3 = str3;
                                                        }
                                                        arrayList2.add(a0Var2);
                                                        a0Var = null;
                                                    } else {
                                                        matcher5 = matcher5;
                                                        str3 = str3;
                                                        if (c(matcher6, str)) {
                                                            a0Var = new a0();
                                                            strGroup = matcher6.group(1);
                                                            strGroup2 = matcher6.group(2);
                                                            if (strGroup != null && !strGroup.isEmpty()) {
                                                                strGroup2 = bv0.i(strGroup, ".", strGroup2);
                                                            }
                                                            a0Var.C = strGroup2;
                                                            a0Var.B = matcher6.group(3);
                                                            a0Var.H = d.B(strGroup2, r6Var.getInAppIncludes(), r6Var.getInAppExcludes());
                                                            a0Var.J = Boolean.TRUE;
                                                            arrayList2.add(a0Var);
                                                        } else if (c(matcher7, str)) {
                                                            if (a0Var != null) {
                                                                s5 s5Var = new s5();
                                                                s5Var.x = 1;
                                                                s5Var.y = matcher7.group(1);
                                                                s5Var.z = matcher7.group(2);
                                                                s5Var.A = matcher7.group(3);
                                                                a0Var.S = s5Var;
                                                                a(e0Var2, s5Var);
                                                            }
                                                        } else if (c(matcher8, str)) {
                                                            if (a0Var != null) {
                                                                s5 s5Var2 = new s5();
                                                                s5Var2.x = 2;
                                                                s5Var2.y = matcher8.group(1);
                                                                s5Var2.z = matcher8.group(2);
                                                                s5Var2.A = matcher8.group(3);
                                                                a0Var.S = s5Var2;
                                                                a(e0Var2, s5Var2);
                                                            }
                                                        } else if (c(matcher9, str)) {
                                                            if (a0Var != null) {
                                                                s5 s5Var3 = new s5();
                                                                s5Var3.x = 4;
                                                                s5Var3.y = matcher9.group(1);
                                                                s5Var3.z = matcher9.group(2);
                                                                s5Var3.A = matcher9.group(3);
                                                                a0Var.S = s5Var3;
                                                                a(e0Var2, s5Var3);
                                                            }
                                                        } else if (c(matcher10, str)) {
                                                            if (a0Var != null) {
                                                                s5 s5Var4 = new s5();
                                                                s5Var4.x = 8;
                                                                s5Var4.y = matcher10.group(1);
                                                                s5Var4.z = matcher10.group(2);
                                                                s5Var4.A = matcher10.group(3);
                                                                s5Var4.B = b(matcher10, 4);
                                                                a0Var.S = s5Var4;
                                                                a(e0Var2, s5Var4);
                                                            }
                                                            matcher16 = matcher11;
                                                            matcher17 = matcher12;
                                                            matcher15 = matcher14;
                                                        } else {
                                                            matcher15 = matcher14;
                                                            if (c(matcher15, str)) {
                                                                matcher16 = matcher11;
                                                                if (c(matcher16, str)) {
                                                                    if (str.length() != 0) {
                                                                        break;
                                                                    }
                                                                    matcher17 = matcher12;
                                                                    if (c(matcher17, str)) {
                                                                        break;
                                                                    }
                                                                } else if (a0Var != null) {
                                                                    s5 s5Var5 = new s5();
                                                                    s5Var5.x = 8;
                                                                    a0Var.S = s5Var5;
                                                                    a(e0Var2, s5Var5);
                                                                }
                                                            } else {
                                                                if (a0Var != null) {
                                                                    s5 s5Var6 = new s5();
                                                                    s5Var6.x = 8;
                                                                    s5Var6.y = matcher15.group(1);
                                                                    s5Var6.z = matcher15.group(2);
                                                                    s5Var6.A = matcher15.group(3);
                                                                    a0Var.S = s5Var6;
                                                                    a(e0Var2, s5Var6);
                                                                }
                                                                matcher16 = matcher11;
                                                            }
                                                            matcher17 = matcher12;
                                                        }
                                                    }
                                                    matcher16 = matcher11;
                                                    matcher17 = matcher12;
                                                    matcher15 = matcher14;
                                                }
                                                matcher14 = matcher15;
                                                matcher12 = matcher17;
                                                matcher11 = matcher16;
                                                matcher5 = matcher5;
                                                matcher13 = matcher13;
                                                i2 = i2;
                                                str3 = str3;
                                                bVar2 = bVar;
                                            }
                                            matcher5 = matcher5;
                                            str3 = str3;
                                            matcher16 = matcher11;
                                            matcher17 = matcher12;
                                            matcher15 = matcher14;
                                            matcher14 = matcher15;
                                            matcher12 = matcher17;
                                            matcher11 = matcher16;
                                            matcher5 = matcher5;
                                            matcher13 = matcher13;
                                            i2 = i2;
                                            str3 = str3;
                                            bVar2 = bVar;
                                        }
                                    }
                                    i2 = i2;
                                    break;
                                }
                                Collections.reverse(arrayList2);
                                c0Var = new c0(arrayList2);
                                c0Var.z = Boolean.TRUE;
                                if (arrayList2.isEmpty()) {
                                    e0Var2 = null;
                                } else {
                                    e0Var2.F = c0Var;
                                }
                            }
                        } else {
                            if (c(matcher22, str5)) {
                                Long lB3 = b(matcher22, 3);
                                if (lB3 == null) {
                                    r6Var2.getLogger().t(r5.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                                    matcher3 = matcher19;
                                    matcher2 = matcher20;
                                    arrayList = arrayList3;
                                    e0Var2 = null;
                                } else {
                                    e0Var2.x = lB3;
                                    e0Var2.z = matcher22.group(1);
                                    if (lB3.equals(this.c)) {
                                        e0Var2.E = Boolean.TRUE;
                                    }
                                }
                            }
                            r6Var = (r6) this.d.x;
                            arrayList2 = new ArrayList();
                            matcher4 = l.matcher(str2);
                            matcher5 = m.matcher(str2);
                            matcher6 = n.matcher(str2);
                            matcher7 = o.matcher(str2);
                            matcher8 = q.matcher(str2);
                            matcher3 = matcher19;
                            matcher9 = p.matcher(str2);
                            matcher2 = matcher20;
                            matcher10 = s.matcher(str2);
                            Matcher matcher24 = r.matcher(str2);
                            arrayList = arrayList3;
                            matcher11 = t.matcher(str2);
                            matcher12 = u.matcher(str2);
                            matcher13 = k.matcher(str2);
                            str2 = str2;
                            matcher14 = matcher24;
                            a0Var = null;
                            while (true) {
                                if (bVar2.b >= i2) {
                                    aVarA = bVar2.a();
                                    if (aVarA == null) {
                                        r6Var2.getLogger().t(r5.WARNING, str3, new Object[0]);
                                    } else {
                                        str = aVarA.a;
                                        if (c(matcher13, str)) {
                                            lB = b(matcher13, 1);
                                            if (lB != null) {
                                                e0Var2.E = Boolean.TRUE;
                                            }
                                            i2 = i2;
                                        } else {
                                            i2 = i2;
                                            if (c(matcher5, str)) {
                                                a0Var = new a0();
                                                strGroup5 = matcher5.group(1);
                                                strGroup6 = matcher5.group(2);
                                                if (strGroup5 != null) {
                                                    strGroup6 = bv0.i(strGroup5, ".", strGroup6);
                                                }
                                                a0Var.C = strGroup6;
                                                a0Var.B = matcher5.group(3);
                                                a0Var.A = matcher5.group(4);
                                                strGroup7 = matcher5.group(5);
                                                if (strGroup7 != null) {
                                                    numValueOf2 = null;
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                a0Var.D = numValueOf2;
                                                a0Var.H = d.B(strGroup6, r6Var.getInAppIncludes(), r6Var.getInAppExcludes());
                                                arrayList2.add(a0Var);
                                            } else {
                                                matcher13 = matcher13;
                                                if (c(matcher4, str)) {
                                                    a0Var2 = new a0();
                                                    a0Var2.I = matcher4.group(3);
                                                    a0Var2.B = matcher4.group(6);
                                                    strGroup3 = matcher4.group(7);
                                                    if (strGroup3 != null) {
                                                        numValueOf = null;
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    a0Var2.D = numValueOf;
                                                    a0Var2.N = "0x" + matcher4.group(2);
                                                    a0Var2.K = "native";
                                                    strGroup4 = matcher4.group(8);
                                                    if (strGroup4 == null) {
                                                        strA = null;
                                                    } else {
                                                        strA = io.sentry.config.a.a(strGroup4);
                                                    }
                                                    if (strA != null) {
                                                        map = this.e;
                                                        if (!map.containsKey(strA)) {
                                                            DebugImage debugImage2 = new DebugImage();
                                                            debugImage2.setDebugId(strA);
                                                            debugImage2.setType("elf");
                                                            debugImage2.setCodeFile(matcher4.group(4));
                                                            debugImage2.setCodeId(strGroup4);
                                                            map.put(strA, debugImage2);
                                                        }
                                                        a0Var2.O = "rel:".concat(strA);
                                                    } else {
                                                        matcher5 = matcher5;
                                                        str3 = str3;
                                                    }
                                                    arrayList2.add(a0Var2);
                                                    a0Var = null;
                                                } else {
                                                    matcher5 = matcher5;
                                                    str3 = str3;
                                                    if (c(matcher6, str)) {
                                                        a0Var = new a0();
                                                        strGroup = matcher6.group(1);
                                                        strGroup2 = matcher6.group(2);
                                                        if (strGroup != null) {
                                                            strGroup2 = bv0.i(strGroup, ".", strGroup2);
                                                        }
                                                        a0Var.C = strGroup2;
                                                        a0Var.B = matcher6.group(3);
                                                        a0Var.H = d.B(strGroup2, r6Var.getInAppIncludes(), r6Var.getInAppExcludes());
                                                        a0Var.J = Boolean.TRUE;
                                                        arrayList2.add(a0Var);
                                                    } else if (c(matcher7, str)) {
                                                        if (a0Var != null) {
                                                            s5 s5Var7 = new s5();
                                                            s5Var7.x = 1;
                                                            s5Var7.y = matcher7.group(1);
                                                            s5Var7.z = matcher7.group(2);
                                                            s5Var7.A = matcher7.group(3);
                                                            a0Var.S = s5Var7;
                                                            a(e0Var2, s5Var7);
                                                        }
                                                    } else if (c(matcher8, str)) {
                                                        if (a0Var != null) {
                                                            s5 s5Var8 = new s5();
                                                            s5Var8.x = 2;
                                                            s5Var8.y = matcher8.group(1);
                                                            s5Var8.z = matcher8.group(2);
                                                            s5Var8.A = matcher8.group(3);
                                                            a0Var.S = s5Var8;
                                                            a(e0Var2, s5Var8);
                                                        }
                                                    } else if (c(matcher9, str)) {
                                                        if (a0Var != null) {
                                                            s5 s5Var9 = new s5();
                                                            s5Var9.x = 4;
                                                            s5Var9.y = matcher9.group(1);
                                                            s5Var9.z = matcher9.group(2);
                                                            s5Var9.A = matcher9.group(3);
                                                            a0Var.S = s5Var9;
                                                            a(e0Var2, s5Var9);
                                                        }
                                                    } else if (c(matcher10, str)) {
                                                        if (a0Var != null) {
                                                            s5 s5Var10 = new s5();
                                                            s5Var10.x = 8;
                                                            s5Var10.y = matcher10.group(1);
                                                            s5Var10.z = matcher10.group(2);
                                                            s5Var10.A = matcher10.group(3);
                                                            s5Var10.B = b(matcher10, 4);
                                                            a0Var.S = s5Var10;
                                                            a(e0Var2, s5Var10);
                                                        }
                                                        matcher16 = matcher11;
                                                        matcher17 = matcher12;
                                                        matcher15 = matcher14;
                                                    } else {
                                                        matcher15 = matcher14;
                                                        if (c(matcher15, str)) {
                                                            matcher16 = matcher11;
                                                            if (c(matcher16, str)) {
                                                                if (str.length() != 0) {
                                                                    break;
                                                                    break;
                                                                }
                                                                matcher17 = matcher12;
                                                                if (c(matcher17, str)) {
                                                                    break;
                                                                    break;
                                                                }
                                                            } else if (a0Var != null) {
                                                                s5 s5Var11 = new s5();
                                                                s5Var11.x = 8;
                                                                a0Var.S = s5Var11;
                                                                a(e0Var2, s5Var11);
                                                            }
                                                        } else {
                                                            if (a0Var != null) {
                                                                s5 s5Var12 = new s5();
                                                                s5Var12.x = 8;
                                                                s5Var12.y = matcher15.group(1);
                                                                s5Var12.z = matcher15.group(2);
                                                                s5Var12.A = matcher15.group(3);
                                                                a0Var.S = s5Var12;
                                                                a(e0Var2, s5Var12);
                                                            }
                                                            matcher16 = matcher11;
                                                        }
                                                        matcher17 = matcher12;
                                                    }
                                                }
                                                matcher16 = matcher11;
                                                matcher17 = matcher12;
                                                matcher15 = matcher14;
                                            }
                                            matcher14 = matcher15;
                                            matcher12 = matcher17;
                                            matcher11 = matcher16;
                                            matcher5 = matcher5;
                                            matcher13 = matcher13;
                                            i2 = i2;
                                            str3 = str3;
                                            bVar2 = bVar;
                                        }
                                        matcher5 = matcher5;
                                        str3 = str3;
                                        matcher16 = matcher11;
                                        matcher17 = matcher12;
                                        matcher15 = matcher14;
                                        matcher14 = matcher15;
                                        matcher12 = matcher17;
                                        matcher11 = matcher16;
                                        matcher5 = matcher5;
                                        matcher13 = matcher13;
                                        i2 = i2;
                                        str3 = str3;
                                        bVar2 = bVar;
                                    }
                                }
                                i2 = i2;
                                break;
                            }
                            Collections.reverse(arrayList2);
                            c0Var = new c0(arrayList2);
                            c0Var.z = Boolean.TRUE;
                            if (arrayList2.isEmpty()) {
                                e0Var2 = null;
                            } else {
                                e0Var2.F = c0Var;
                            }
                        }
                    }
                }
                if (e0Var2 != null) {
                    arrayList.add(e0Var2);
                }
            } else {
                if (c(matcher20, str4)) {
                    this.c = b(matcher20, 1);
                } else {
                    boolean zStartsWith = str4.startsWith("Free memory until OOME ");
                    d dVar = this.g;
                    if (zStartsWith) {
                        dVar.z().F = d.C(str4.substring(23));
                    } else if (str4.startsWith("Free memory until GC ")) {
                        dVar.z().E = d.C(str4.substring(21));
                    } else if (str4.startsWith("Free memory ")) {
                        dVar.z().D = d.C(str4.substring(12));
                    } else if (str4.startsWith("Total memory ")) {
                        dVar.z().G = d.C(str4.substring(13));
                    } else if (str4.startsWith("Max memory ")) {
                        dVar.z().H = d.C(str4.substring(11));
                    } else if (str4.startsWith("Total time waiting for GC to complete: ")) {
                        dVar.z().C = d.D(str4.substring(39));
                    } else if (str4.startsWith("Total GC time: ")) {
                        dVar.z().y = d.D(str4.substring(15));
                    } else if (str4.startsWith("Total GC count: ")) {
                        io.sentry.protocol.c cVarZ = dVar.z();
                        try {
                            lValueOf = Long.valueOf(Long.parseLong(str4.substring(16).trim()));
                        } catch (NumberFormatException unused) {
                        }
                        cVarZ.x = lValueOf;
                    } else if (str4.startsWith("Total blocking GC time: ")) {
                        dVar.z().A = d.D(str4.substring(24));
                    } else if (str4.startsWith("Total blocking GC count: ")) {
                        io.sentry.protocol.c cVarZ2 = dVar.z();
                        try {
                            lValueOf = Long.valueOf(Long.parseLong(str4.substring(25).trim()));
                        } catch (NumberFormatException unused2) {
                        }
                        cVarZ2.z = lValueOf;
                    } else if (str4.startsWith("Total pre-OOME GC count: ")) {
                        io.sentry.protocol.c cVarZ3 = dVar.z();
                        try {
                            lValueOf = Long.valueOf(Long.parseLong(str4.substring(25).trim()));
                        } catch (NumberFormatException unused3) {
                        }
                        cVarZ3.B = lValueOf;
                    }
                }
                i2 = i2;
                pattern = pattern3;
                str2 = str2;
                matcher = matcher18;
                pattern2 = pattern4;
                matcher3 = matcher19;
                matcher2 = matcher20;
            }
            bVar2 = bVar;
            pattern3 = pattern;
            matcher18 = matcher;
            pattern4 = pattern2;
            matcher19 = matcher3;
            matcher20 = matcher2;
            str2 = str2;
            i2 = i2;
        }
    }
}
