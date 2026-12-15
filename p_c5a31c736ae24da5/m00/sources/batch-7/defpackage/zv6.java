package defpackage;

import java.math.RoundingMode;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zv6 extends vv6 {
    public final LinkedList e;
    public int f;
    public int g;
    public long h;
    public long i;
    public long j;
    public int k;
    public boolean l;
    public sv6 m;

    public zv6(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.k = -1;
        this.m = null;
        this.e = new LinkedList();
    }

    public final void a(Object obj) {
        if (obj instanceof tv6) {
            this.e.add((tv6) obj);
        } else if (obj instanceof sv6) {
            t78.s(this.m == null);
            this.m = (sv6) obj;
        }
    }

    public final Object c() {
        long jW;
        LinkedList linkedList = this.e;
        int size = linkedList.size();
        tv6[] tv6VarArr = new tv6[size];
        linkedList.toArray(tv6VarArr);
        sv6 sv6Var = this.m;
        if (sv6Var != null) {
            rm1 rm1Var = new rm1(new qm1[]{new qm1(sv6Var.a, null, "video/mp4", sv6Var.b)});
            for (int i = 0; i < size; i++) {
                tv6 tv6Var = tv6VarArr[i];
                int i2 = tv6Var.a;
                if (i2 == 2 || i2 == 1) {
                    ue2[] ue2VarArr = tv6Var.j;
                    for (int i3 = 0; i3 < ue2VarArr.length; i3++) {
                        te2 te2VarA = ue2VarArr[i3].a();
                        te2VarA.q = rm1Var;
                        ue2VarArr[i3] = new ue2(te2VarA);
                    }
                }
            }
        }
        int i4 = this.f;
        int i5 = this.g;
        long j = this.h;
        long j2 = this.i;
        long j3 = this.j;
        int i6 = this.k;
        boolean z = this.l;
        sv6 sv6Var2 = this.m;
        long jW2 = -9223372036854775807L;
        if (j2 == 0) {
            jW = -9223372036854775807L;
        } else {
            String str = sq7.a;
            jW = sq7.W(j2, 1000000L, j, RoundingMode.DOWN);
        }
        if (j3 != 0) {
            String str2 = sq7.a;
            jW2 = sq7.W(j3, 1000000L, j, RoundingMode.DOWN);
        }
        return new uv6(i4, i5, jW, jW2, i6, z, sv6Var2, tv6VarArr);
    }

    public final void k(XmlPullParser xmlPullParser) throws b15 {
        this.f = vv6.j(xmlPullParser, "MajorVersion");
        this.g = vv6.j(xmlPullParser, "MinorVersion");
        this.h = vv6.i(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new wv6("Duration");
        }
        try {
            this.i = Long.parseLong(attributeValue);
            this.j = vv6.i(xmlPullParser, "DVRWindowLength", 0L);
            this.k = vv6.h(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            m(Long.valueOf(this.h), "TimeScale");
        } catch (NumberFormatException e) {
            throw b15.b(null, e);
        }
    }
}
