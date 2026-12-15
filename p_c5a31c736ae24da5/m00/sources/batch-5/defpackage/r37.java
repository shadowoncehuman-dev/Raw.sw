package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r37 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public r37(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        q37 q37Var = new q37(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    of7.n("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                of7.n("Unexpected end of document");
                return;
            }
            Menu menu2 = q37Var.a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fi5.p);
                        q37Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        q37Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        q37Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        q37Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        q37Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        q37Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, fi5.q);
                        q37Var.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        q37Var.j = (typedArrayObtainStyledAttributes2.getInt(5, q37Var.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, q37Var.d) & 65535);
                        q37Var.k = typedArrayObtainStyledAttributes2.getText(7);
                        q37Var.l = typedArrayObtainStyledAttributes2.getText(8);
                        q37Var.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        q37Var.n = string == null ? (char) 0 : string.charAt(0);
                        q37Var.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        q37Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                        q37Var.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            q37Var.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            q37Var.r = q37Var.e;
                        }
                        q37Var.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        q37Var.t = typedArrayObtainStyledAttributes2.getBoolean(4, q37Var.f);
                        q37Var.u = typedArrayObtainStyledAttributes2.getBoolean(1, q37Var.g);
                        q37Var.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        q37Var.y = typedArrayObtainStyledAttributes2.getString(12);
                        q37Var.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        q37Var.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && q37Var.w == 0 && q37Var.x == null) {
                            q37Var.z = (nb4) q37Var.a(string3, f, this.b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            q37Var.z = null;
                        }
                        q37Var.A = typedArrayObtainStyledAttributes2.getText(17);
                        q37Var.B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            q37Var.D = zl1.c(typedArrayObtainStyledAttributes2.getInt(19, -1), q37Var.D);
                        } else {
                            q37Var.D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = lq7.y(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            q37Var.C = colorStateList;
                        } else {
                            q37Var.C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        q37Var.h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        q37Var.h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(q37Var.b, q37Var.i, q37Var.j, q37Var.k);
                        q37Var.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        q37Var.b = 0;
                        q37Var.c = 0;
                        q37Var.d = 0;
                        q37Var.e = 0;
                        q37Var.f = true;
                        q37Var.g = true;
                    } else if (name3.equals("item")) {
                        if (!q37Var.h) {
                            nb4 nb4Var = q37Var.z;
                            if (nb4Var == null || !nb4Var.b.hasSubMenu()) {
                                q37Var.h = true;
                                q37Var.b(menu2.add(q37Var.b, q37Var.i, q37Var.j, q37Var.k));
                            } else {
                                q37Var.h = true;
                                q37Var.b(menu2.addSubMenu(q37Var.b, q37Var.i, q37Var.j, q37Var.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof jb4)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof jb4) {
                    jb4 jb4Var = (jb4) menu;
                    if (!jb4Var.p) {
                        jb4Var.w();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((jb4) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((jb4) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
