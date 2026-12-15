package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.EditText;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.services.Service;
import expo.modules.notifications.R;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class s58 implements y53, t21, jb0, f00, ph6 {
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public s58(int i) {
        this.x = i;
        switch (i) {
            case 19:
                this.y = new qz3();
                this.z = null;
                break;
            case 26:
                this.y = new ArrayList();
                this.z = new HashMap();
                break;
            default:
                this.y = new tp2(null);
                this.z = new HashMap();
                break;
        }
    }

    public static ob d(ImageDecoder.Source source, int i, int i2, hy4 hy4Var) {
        Drawable drawableE = l5.e(source, new la1(i, i2, hy4Var));
        if (l5.t(drawableE)) {
            return new ob(0, l5.d(drawableE));
        }
        x61.g(drawableE, "Received unexpected drawable type for animated image, failing: ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a */
    public static s58 n(String... strArr) {
        String str;
        try {
            x80[] x80VarArr = new x80[strArr.length];
            v50 v50Var = new v50();
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = se3.B;
                v50Var.F0(34);
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i2 < i3) {
                                v50Var.K0(i2, i3, str2);
                            }
                            v50Var.L0(str);
                            i2 = i3 + 1;
                        }
                    } else if (cCharAt == 8232) {
                        str = "\\u2028";
                        if (i2 < i3) {
                            v50Var.K0(i2, i3, str2);
                        }
                        v50Var.L0(str);
                        i2 = i3 + 1;
                    } else if (cCharAt == 8233) {
                        str = "\\u2029";
                        if (i2 < i3) {
                            v50Var.K0(i2, i3, str2);
                        }
                        v50Var.L0(str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length) {
                    v50Var.K0(i2, length, str2);
                }
                v50Var.F0(34);
                v50Var.readByte();
                x80VarArr[i] = v50Var.t(v50Var.y);
            }
            return new s58((String[]) strArr.clone(), 17, bj2.n(x80VarArr));
        } catch (IOException e) {
            p70.g(e);
            return null;
        }
    }

    public void a(y05 y05Var) {
        hg7 hg7Var = (hg7) this.z;
        SparseArray sparseArray = hg7Var.h;
        be0 be0Var = (be0) this.y;
        if (y05Var.A() == 0 && (y05Var.A() & 128) != 0) {
            y05Var.O(6);
            int iA = y05Var.a() / 4;
            for (int i = 0; i < iA; i++) {
                y05Var.k(be0Var.b, 0, 4);
                be0Var.q(0);
                int i2 = be0Var.i(16);
                be0Var.t(3);
                if (i2 == 0) {
                    be0Var.t(13);
                } else {
                    int i3 = be0Var.i(13);
                    if (sparseArray.get(i3) == null) {
                        sparseArray.put(i3, new qh6(new wd7(hg7Var, i3)));
                        hg7Var.n++;
                    }
                }
            }
            if (hg7Var.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    /*  JADX ERROR: OOOO000oooO0O in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.OOOO000oooO0O: Not found exit edge by exit block: B:39:0x00e8
        	at oO0oooOO000.o0o0oOO0O00O00o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
        	at O0oooOooOOO.o00OO0OoO0O00o.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:99)
        	at O0oooOooOOO.o00OO0OoO0O00o.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:181)
        	at O0oooOooOOO.o00OO0OoO0O00o.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:73)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:45)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.o00OO0OoO0O00o.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:420)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:45)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.OOoooOoOo0OO.oOooOO00oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:23)
        */
    @Override // defpackage.f00
    public e00 b(b12 r19, long r20) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s58.b(b12, long):e00");
    }

    @Override // defpackage.f00
    public void e() {
        y05 y05Var = (y05) this.z;
        byte[] bArr = sq7.b;
        y05Var.getClass();
        y05Var.L(bArr, bArr.length);
    }

    public Object f(o85 o85Var) {
        HashMap map = (HashMap) this.z;
        tp2 tp2Var = (tp2) map.get(o85Var);
        if (tp2Var == null) {
            tp2Var = new tp2(o85Var);
            map.put(o85Var, tp2Var);
        } else {
            o85Var.a();
        }
        tp2 tp2Var2 = tp2Var.d;
        tp2Var2.c = tp2Var.c;
        tp2Var.c.d = tp2Var2;
        tp2 tp2Var3 = (tp2) this.y;
        tp2Var.d = tp2Var3;
        tp2 tp2Var4 = tp2Var3.c;
        tp2Var.c = tp2Var4;
        tp2Var4.d = tp2Var;
        tp2Var.d.c = tp2Var;
        ArrayList arrayList = tp2Var.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return tp2Var.b.remove(size - 1);
        }
        return null;
    }

    public synchronized List g(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.y).contains(str)) {
                ((ArrayList) this.y).add(str);
            }
            arrayList = (List) ((HashMap) this.z).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.z).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized ArrayList h(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            List<u36> list = (List) ((HashMap) this.z).get((String) it.next());
            if (list != null) {
                for (u36 u36Var : list) {
                    if ((u36Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(u36Var.b)) && !arrayList.contains(u36Var.b)) {
                        arrayList.add(u36Var.b);
                    }
                }
            }
        }
        return arrayList;
    }

    public String i(String str) {
        String str2 = (String) this.z;
        Resources resources = (Resources) this.y;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public Object j(qz3 qz3Var) {
        return (sp6) this.z;
    }

    public Object k(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        qz3 qz3Var = (qz3) this.y;
        qz3Var.a = f;
        qz3Var.b = f2;
        qz3Var.f = obj;
        qz3Var.g = obj2;
        qz3Var.c = f3;
        qz3Var.d = f4;
        qz3Var.e = f5;
        return j(qz3Var);
    }

    public boolean l(a84 a84Var, String str) {
        int i = a84Var.b;
        Context context = (Context) this.y;
        if (i < 0) {
            return context.getPackageManager().checkPermission(str, a84Var.a) == 0;
        }
        return context.checkPermission(str, i, a84Var.c) == 0;
    }

    public w21 m() {
        return new a81((Context) this.y, ((qv4) this.z).m());
    }

    public void o() {
        b32 b32Var = (b32) this.y;
        ky kyVar = b32Var.b;
        kyVar.c.d(kyVar, "NetworkFetchProducer");
        b32Var.a.a();
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        String str = o62.a;
        Log.e(str, String.valueOf(iOException.getMessage()));
        ((cd5) this.y).reject(str, iOException.getMessage(), iOException);
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        Bundle bundle = new Bundle();
        n62 n62Var = (n62) this.z;
        o46 o46Var = m46Var.D;
        bundle.putString(ExpoNotificationBuilder.EXTRAS_BODY_KEY, o46Var != null ? o46Var.G() : null);
        bundle.putInt("status", m46Var.A);
        bundle.putBundle("headers", n62.g(n62Var, m46Var.C));
        m46Var.close();
        ((cd5) this.y).resolve(bundle);
    }

    public void p(Exception exc) {
        b32 b32Var = (b32) this.y;
        ky kyVar = b32Var.b;
        kyVar.c.e(kyVar, "NetworkFetchProducer", exc, null);
        ky kyVar2 = b32Var.b;
        kyVar2.c.h(kyVar2, "NetworkFetchProducer", false);
        kyVar2.j("network", "default");
        b32Var.a.c(exc);
    }

    public void q(InputStream inputStream, int i) {
        ya4 ya4Var;
        ej2.z();
        pi1 pi1Var = (pi1) this.z;
        b32 b32Var = (b32) this.y;
        cm2 cm2Var = (cm2) pi1Var.c;
        be1 be1Var = (be1) pi1Var.b;
        if (i > 0) {
            be1Var.getClass();
            ya4Var = new ya4((qa4) be1Var.y, i);
        } else {
            be1Var.getClass();
            qa4 qa4Var = (qa4) be1Var.y;
            ya4Var = new ya4(qa4Var, qa4Var.G[0]);
        }
        byte[] bArr = (byte[]) cm2Var.get(16384);
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    ((v05) pi1Var.d).U(b32Var);
                    pi1Var.d(ya4Var, b32Var);
                    cm2Var.c(bArr);
                    ya4Var.close();
                    ej2.z();
                    return;
                }
                if (i2 > 0) {
                    ya4Var.write(bArr, 0, i2);
                    pi1Var.e(ya4Var, b32Var);
                    int i3 = ya4Var.z;
                    b32Var.a.g(i > 0 ? i3 / i : 1.0f - ((float) Math.exp(((double) (-i3)) / 50000.0d)));
                }
            } catch (Throwable th) {
                cm2Var.c(bArr);
                ya4Var.close();
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0110 */
    /* JADX WARN: Code duplicated, block: B:63:0x0109 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void r(Context context, XmlResourceParser xmlResourceParser) {
        kr0 kr0Var = new kr0();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    fr0 fr0VarD = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        if (fr0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        fr0VarD.d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        if (fr0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        fr0VarD.c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        fr0VarD = kr0.d(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        if (fr0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        fr0VarD.b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        if (fr0VarD == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        fr0VarD.e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        fr0VarD = kr0.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        fr0VarD.d.a = true;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        if (fr0VarD != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        tq0.a(context, xmlResourceParser, fr0VarD.f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        fr0VarD = kr0.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        fr0VarD.d.h0 = 1;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        if (fr0VarD != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        tq0.a(context, xmlResourceParser, fr0VarD.f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        fr0VarD = kr0.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    }
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        kr0Var.c.put(Integer.valueOf(fr0VarD.a), fr0VarD);
                                        fr0VarD = null;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        kr0Var.c.put(Integer.valueOf(fr0VarD.a), fr0VarD);
                                        fr0VarD = null;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        kr0Var.c.put(Integer.valueOf(fr0VarD.a), fr0VarD);
                                        fr0VarD = null;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        ((SparseArray) this.z).put(identifier, kr0Var);
                                        return;
                                    }
                                    break;
                                    break;
                                default:
                                    break;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e);
                } catch (XmlPullParserException e2) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e2);
                }
                ((SparseArray) this.z).put(identifier, kr0Var);
                return;
            }
        }
    }

    public void s(o85 o85Var, Object obj) {
        HashMap map = (HashMap) this.z;
        tp2 tp2Var = (tp2) map.get(o85Var);
        if (tp2Var == null) {
            tp2Var = new tp2(o85Var);
            tp2Var.d = tp2Var;
            tp2 tp2Var2 = (tp2) this.y;
            tp2Var.d = tp2Var2.d;
            tp2Var.c = tp2Var2;
            tp2Var2.d = tp2Var;
            tp2Var.d.c = tp2Var;
            map.put(o85Var, tp2Var);
        } else {
            o85Var.a();
        }
        if (tp2Var.b == null) {
            tp2Var.b = new ArrayList();
        }
        tp2Var.b.add(obj);
    }

    public void t(Class cls) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Service service;
        cls.getClass();
        Object obj = ((WeakReference) this.y).get();
        if (obj == null) {
            p70.s("Cannot register a service to an invalid app context.");
            return;
        }
        mh mhVar = (mh) obj;
        ReactApplicationContext reactApplicationContextF = mhVar.b.f();
        if (reactApplicationContextF == null) {
            p70.s("Required value was null.");
            return;
        }
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        Constructor constructor = (Constructor) zk.p0(constructors);
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        parameterTypes.getClass();
        if (parameterTypes.length == 0) {
            Object objNewInstance = constructor.newInstance(null);
            objNewInstance.getClass();
            service = (Service) objNewInstance;
        } else {
            if (parameterTypes.length != 1) {
                p70.s(dr0.j("Service ", cls.getSimpleName(), " has an invalid constructor."));
                return;
            }
            Class cls2 = (Class) zk.p0(parameterTypes);
            if (t73.d(cls2, Context.class)) {
                Object objNewInstance2 = constructor.newInstance(reactApplicationContextF);
                objNewInstance2.getClass();
                service = (Service) objNewInstance2;
            } else if (!t73.d(cls2, mh.class)) {
                p70.s(dr0.j("Service ", cls.getSimpleName(), " has an invalid constructor."));
                return;
            } else {
                Object objNewInstance3 = constructor.newInstance(mhVar);
                objNewInstance3.getClass();
                service = (Service) objNewInstance3;
            }
        }
        Class<?> cls3 = service.getClass();
        Annotation[] annotationsByType = cls3.getAnnotationsByType(dk6.class);
        annotationsByType.getClass();
        ArrayList arrayList = new ArrayList(annotationsByType.length);
        for (Annotation annotation : annotationsByType) {
            arrayList.add(((dk6) annotation).clazz());
        }
        List listS = arrayList.isEmpty() ? null : arrayList;
        if (listS == null) {
            listS = hl0.S(cls3);
        }
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            ((LinkedHashMap) this.z).put((Class) it.next(), service);
        }
    }

    public t53 toInstant() {
        throw new v53(((String) this.y) + " when parsing an Instant from \"" + ek8.M(64, (String) this.z) + '\"');
    }

    public String toString() {
        switch (this.x) {
            case 15:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                tp2 tp2Var = (tp2) this.y;
                tp2 tp2Var2 = tp2Var.c;
                boolean z = false;
                while (!tp2Var2.equals(tp2Var)) {
                    sb.append('{');
                    sb.append(tp2Var2.a);
                    sb.append(':');
                    ArrayList arrayList = tp2Var2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    tp2Var2 = tp2Var2.c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public Object u() {
        tp2 tp2Var = (tp2) this.y;
        tp2 tp2Var2 = tp2Var.d;
        while (true) {
            boolean zEquals = tp2Var2.equals(tp2Var);
            Object obj = tp2Var2.a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = tp2Var2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? tp2Var2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            tp2 tp2Var3 = tp2Var2.d;
            tp2Var3.c = tp2Var2.c;
            tp2Var2.c.d = tp2Var3;
            ((HashMap) this.z).remove(obj);
            ((o85) obj).a();
            tp2Var2 = tp2Var2.d;
        }
    }

    public /* synthetic */ s58(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public s58(String str, x78 x78Var, v60 v60Var) {
        this.x = 3;
        this.z = str;
        this.y = x78Var;
    }

    public s58(uu7 uu7Var) {
        this.x = 22;
        this.y = uu7Var;
        this.z = new WeakReference(null);
    }

    public s58(WeakReference weakReference) {
        this.x = 27;
        this.y = weakReference;
        this.z = new LinkedHashMap();
    }

    public /* synthetic */ s58(int i, boolean z) {
        this.x = i;
    }

    public s58(WorkDatabase_Impl workDatabase_Impl) {
        this.x = 0;
        this.y = workDatabase_Impl;
        this.z = new ae1(workDatabase_Impl, false, 3);
    }

    public s58(t58 t58Var) {
        this.x = 21;
        r57 r57Var = new r57(t58Var);
        ly6 ly6Var = new ly6();
        ly6Var.a = new HashMap();
        this.z = ly6Var;
        this.y = r57Var;
    }

    public s58(ji4 ji4Var, a5 a5Var) {
        this.x = 6;
        this.y = ji4Var;
        this.z = a5Var;
        if (a5Var.b == 1 && a5Var.c == 1) {
            return;
        }
        p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var, " was passed"));
        throw null;
    }

    public s58(sp6 sp6Var) {
        this.x = 19;
        this.y = new qz3();
        this.z = sp6Var;
    }

    public void c(qb7 qb7Var, c12 c12Var, yt5 yt5Var) {
    }

    public s58(qb7 qb7Var) {
        this.x = 25;
        this.y = qb7Var;
        this.z = new y05();
    }

    public s58(pi1 pi1Var, b32 b32Var) {
        this.x = 23;
        this.z = pi1Var;
        this.y = b32Var;
    }

    public s58(Context context, int i) {
        this.x = i;
        switch (i) {
            case 28:
                lq7.l(context);
                Resources resources = context.getResources();
                this.y = resources;
                this.z = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
            default:
                qv4 qv4Var = new qv4(3);
                this.y = context.getApplicationContext();
                this.z = qv4Var;
                break;
        }
    }

    public s58(MediaCodec.CryptoInfo cryptoInfo) {
        this.x = 9;
        this.y = cryptoInfo;
        this.z = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public s58(EditText editText) {
        this.x = 12;
        this.y = editText;
        tq1 tq1Var = new tq1(editText);
        this.z = tq1Var;
        editText.addTextChangedListener(tq1Var);
        if (iq1.b == null) {
            synchronized (iq1.a) {
                try {
                    if (iq1.b == null) {
                        iq1 iq1Var = new iq1();
                        try {
                            iq1.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, iq1.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        iq1.b = iq1Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(iq1.b);
    }

    public s58(kc1 kc1Var) {
        this.x = 11;
        this.z = kc1Var;
    }

    public s58(hg7 hg7Var) {
        this.x = 29;
        this.z = hg7Var;
        this.y = new be0(new byte[4], 4);
    }
}
