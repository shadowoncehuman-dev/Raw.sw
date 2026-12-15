package defpackage;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aw6 extends vv6 {
    public final String e;
    public final LinkedList f;
    public int g;
    public String h;
    public long i;
    public String j;
    public String k;
    public int l;
    public int m;
    public int n;
    public int o;
    public String p;
    public ArrayList q;
    public long r;

    public aw6(vv6 vv6Var, String str) {
        super(vv6Var, str, "StreamIndex");
        this.e = str;
        this.f = new LinkedList();
    }

    @Override // defpackage.vv6
    public final void a(Object obj) {
        if (obj instanceof ue2) {
            this.f.add((ue2) obj);
        }
    }

    @Override // defpackage.vv6
    public final Object c() {
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        long[] jArr;
        long j3;
        long j4;
        int i4;
        int i5;
        ArrayList arrayList;
        LinkedList linkedList = this.f;
        ue2[] ue2VarArr = new ue2[linkedList.size()];
        linkedList.toArray(ue2VarArr);
        String str = this.k;
        int i6 = this.g;
        String str2 = this.h;
        long j5 = this.i;
        String str3 = this.j;
        int i7 = this.l;
        int i8 = this.m;
        int i9 = this.n;
        int i10 = this.o;
        String str4 = this.p;
        ArrayList arrayList2 = this.q;
        long j6 = this.r;
        String str5 = sq7.a;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int size = arrayList2.size();
        long[] jArr2 = new long[size];
        if (j5 < 1000000 || j5 % 1000000 != 0) {
            i = i6;
            long j7 = j5;
            String str6 = str;
            if (j5 >= 1000000 || 1000000 % j7 != 0) {
                int i11 = 0;
                while (i11 < size) {
                    long jLongValue = ((Long) arrayList2.get(i11)).longValue();
                    if (jLongValue == 0) {
                        j2 = j7;
                        i3 = i11;
                        jArr = jArr2;
                        j3 = 1000000;
                    } else {
                        if (j7 < jLongValue || j7 % jLongValue != 0) {
                            i2 = i11;
                            j = 1000000;
                            if (j7 >= jLongValue || jLongValue % j7 != 0) {
                                j2 = j7;
                                i3 = i2;
                                jArr = jArr2;
                                j3 = 1000000;
                                jArr[i3] = sq7.X(jLongValue, 1000000L, j2, roundingMode);
                            } else {
                                jArr2[i2] = pb6.P(1000000L, pb6.l(jLongValue, j7, RoundingMode.UNNECESSARY));
                            }
                        } else {
                            i2 = i11;
                            j = 1000000;
                            jArr2[i2] = pb6.l(1000000L, pb6.l(j7, jLongValue, RoundingMode.UNNECESSARY), roundingMode);
                        }
                        j2 = j7;
                        i3 = i2;
                        jArr = jArr2;
                        j3 = j;
                    }
                    i9 = i9;
                    i10 = i10;
                    arrayList2 = arrayList2;
                    jArr2 = jArr;
                    str6 = str6;
                    i11 = i3 + 1;
                    size = size;
                    j7 = j2;
                }
            } else {
                long jL = pb6.l(1000000L, j7, RoundingMode.UNNECESSARY);
                int i12 = 0;
                while (i12 < size) {
                    int i13 = i12;
                    jArr2[i13] = pb6.P(((Long) arrayList2.get(i12)).longValue(), jL);
                    i12 = i13 + 1;
                }
            }
            j4 = j7;
            i4 = i9;
            i5 = i10;
            arrayList = arrayList2;
            str = str6;
        } else {
            long jL2 = pb6.l(j5, 1000000L, RoundingMode.UNNECESSARY);
            int i14 = 0;
            while (i14 < size) {
                jArr2[i14] = pb6.l(((Long) arrayList2.get(i14)).longValue(), jL2, roundingMode);
                i14++;
                str = str;
                i6 = i6;
            }
            i = i6;
            j4 = j5;
            i4 = i9;
            i5 = i10;
            arrayList = arrayList2;
        }
        return new tv6(this.e, str, i, str2, j4, str3, i7, i8, i4, i5, str4, ue2VarArr, arrayList, jArr2, sq7.W(j6, 1000000L, j4, RoundingMode.DOWN));
    }

    @Override // defpackage.vv6
    public final boolean e(String str) {
        return "c".equals(str);
    }

    @Override // defpackage.vv6
    public final void k(XmlPullParser xmlPullParser) throws b15 {
        int i = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new wv6("Type");
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if ("video".equalsIgnoreCase(attributeValue)) {
                    i = 2;
                } else {
                    if (!"text".equalsIgnoreCase(attributeValue)) {
                        throw b15.b("Invalid key value[" + attributeValue + "]", null);
                    }
                    i = 3;
                }
            }
            this.g = i;
            m(Integer.valueOf(i), "Type");
            if (this.g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new wv6("Subtype");
                }
                this.h = attributeValue2;
            } else {
                this.h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            m(this.h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.j = attributeValue3;
            m(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new wv6("Url");
            }
            this.k = attributeValue4;
            this.l = vv6.h(xmlPullParser, "MaxWidth");
            this.m = vv6.h(xmlPullParser, "MaxHeight");
            this.n = vv6.h(xmlPullParser, "DisplayWidth");
            this.o = vv6.h(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.p = attributeValue5;
            m(attributeValue5, "Language");
            long jH = vv6.h(xmlPullParser, "TimeScale");
            this.i = jH;
            if (jH == -1) {
                this.i = ((Long) d("TimeScale")).longValue();
            }
            this.q = new ArrayList();
            return;
        }
        int size = this.q.size();
        long jI = vv6.i(xmlPullParser, "t", -9223372036854775807L);
        if (jI == -9223372036854775807L) {
            if (size == 0) {
                jI = 0;
            } else {
                if (this.r == -1) {
                    throw b15.b("Unable to infer start time", null);
                }
                jI = this.r + ((Long) this.q.get(size - 1)).longValue();
            }
        }
        this.q.add(Long.valueOf(jI));
        this.r = vv6.i(xmlPullParser, "d", -9223372036854775807L);
        long jI2 = vv6.i(xmlPullParser, "r", 1L);
        if (jI2 > 1 && this.r == -9223372036854775807L) {
            throw b15.b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j = i;
            if (j >= jI2) {
                return;
            }
            this.q.add(Long.valueOf((this.r * j) + jI));
            i++;
        }
    }
}
