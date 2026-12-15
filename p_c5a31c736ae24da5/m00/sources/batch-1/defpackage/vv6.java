package defpackage;

import android.util.Pair;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vv6 {
    public String a;
    public String b;
    public final Object c;
    public final AbstractCollection d;

    public vv6() {
        this.c = new CopyOnWriteArraySet();
        this.d = new CopyOnWriteArraySet();
        this.a = null;
        this.b = null;
    }

    public static int h(XmlPullParser xmlPullParser, String str) throws b15 {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return -1;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e) {
            throw b15.b(null, e);
        }
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        try {
            return Long.parseLong(attributeValue);
        } catch (NumberFormatException e) {
            throw b15.b(null, e);
        }
    }

    public static int j(XmlPullParser xmlPullParser, String str) throws b15 {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            throw new wv6(str);
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e) {
            throw b15.b(null, e);
        }
    }

    public void b(String str) {
        ((CopyOnWriteArraySet) this.c).add(str);
        ((CopyOnWriteArraySet) this.d).remove(str);
    }

    public abstract Object c();

    public Object d(String str) {
        LinkedList linkedList = (LinkedList) this.d;
        for (int i = 0; i < linkedList.size(); i++) {
            Pair pair = (Pair) linkedList.get(i);
            if (((String) pair.first).equals(str)) {
                return pair.second;
            }
        }
        vv6 vv6Var = (vv6) this.c;
        if (vv6Var == null) {
            return null;
        }
        return vv6Var.d(str);
    }

    public boolean e(String str) {
        return false;
    }

    public Object f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        boolean z = false;
        int i = 0;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            vv6 aw6Var = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (this.b.equals(name)) {
                    k(xmlPullParser);
                    z = true;
                } else if (z) {
                    if (i > 0) {
                        i++;
                    } else if (e(name)) {
                        k(xmlPullParser);
                    } else {
                        String str = this.a;
                        if ("QualityLevel".equals(name)) {
                            aw6Var = new yv6(this, str, "QualityLevel");
                        } else if ("Protection".equals(name)) {
                            aw6Var = new xv6(this, str, "Protection");
                        } else if ("StreamIndex".equals(name)) {
                            aw6Var = new aw6(this, str);
                        }
                        if (aw6Var == null) {
                            i = 1;
                        } else {
                            a(aw6Var.f(xmlPullParser));
                        }
                    }
                }
            } else if (eventType != 3) {
                if (eventType == 4 && z && i == 0) {
                    l(xmlPullParser);
                }
            } else if (!z) {
                continue;
            } else if (i > 0) {
                i--;
            } else {
                String name2 = xmlPullParser.getName();
                g(xmlPullParser);
                if (!e(name2)) {
                    return c();
                }
            }
            xmlPullParser.next();
        }
    }

    public abstract void k(XmlPullParser xmlPullParser);

    public void m(Object obj, String str) {
        ((LinkedList) this.d).add(Pair.create(str, obj));
    }

    public void n(boolean z) {
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) this.c;
        if (z) {
            copyOnWriteArraySet2.add("android.widget.ImageView");
            copyOnWriteArraySet.remove("android.widget.ImageView");
        } else {
            copyOnWriteArraySet.add("android.widget.ImageView");
            copyOnWriteArraySet2.remove("android.widget.ImageView");
        }
    }

    public void o(boolean z) {
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) this.c;
        if (z) {
            copyOnWriteArraySet2.add("android.widget.TextView");
            copyOnWriteArraySet.remove("android.widget.TextView");
        } else {
            copyOnWriteArraySet.add("android.widget.TextView");
            copyOnWriteArraySet2.remove("android.widget.TextView");
        }
    }

    public abstract void p();

    public vv6(vv6 vv6Var, String str, String str2) {
        this.c = vv6Var;
        this.a = str;
        this.b = str2;
        this.d = new LinkedList();
    }

    public void a(Object obj) {
    }

    public void g(XmlPullParser xmlPullParser) {
    }

    public void l(XmlPullParser xmlPullParser) {
    }
}
