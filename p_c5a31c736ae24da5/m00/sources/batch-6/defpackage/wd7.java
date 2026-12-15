package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.core.graphics.drawable.IconCompat;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class wd7 implements t21, ci7, ph6 {
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.content.Context, android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public wd7(cq4 cq4Var) {
        String str;
        ArrayList arrayList;
        Bundle[] bundleArr;
        int i;
        ArrayList arrayList2;
        int i2;
        this.x = 4;
        this.C = new Bundle();
        this.B = cq4Var;
        Context context = cq4Var.a;
        ArrayList arrayList3 = cq4Var.z;
        ArrayList arrayList4 = cq4Var.c;
        ArrayList arrayList5 = cq4Var.d;
        this.z = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.A = wd.b(context, cq4Var.t);
        } else {
            this.A = new Notification.Builder(context);
        }
        Notification notification = cq4Var.w;
        ?? r10 = 0;
        int i3 = 0;
        ((Notification.Builder) this.A).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(cq4Var.e).setContentText(cq4Var.f).setContentInfo(null).setContentIntent(cq4Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(cq4Var.i).setProgress(0, 0, false);
        Notification.Builder builder = (Notification.Builder) this.A;
        IconCompat iconCompat = cq4Var.h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.f(context));
        ((Notification.Builder) this.A).setSubText(cq4Var.m).setUsesChronometer(false).setPriority(cq4Var.j);
        Iterator it = cq4Var.b.iterator();
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (!it.hasNext()) {
                break;
            }
            yp4 yp4Var = (yp4) it.next();
            if (yp4Var.b == null && (i2 = yp4Var.f) != 0) {
                yp4Var.b = IconCompat.b(r10, "", i2);
            }
            IconCompat iconCompat2 = yp4Var.b;
            boolean z = yp4Var.d;
            Bundle bundle = yp4Var.a;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != 0 ? iconCompat2.f(r10) : r10, yp4Var.g, yp4Var.h);
            d16[] d16VarArr = yp4Var.c;
            if (d16VarArr != null) {
                RemoteInput[] remoteInputArrB = d16.b(d16VarArr);
                int length = remoteInputArrB.length;
                for (int i4 = i3; i4 < length; i4++) {
                    builder2.addRemoteInput(remoteInputArrB[i4]);
                }
            }
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28) {
                lt0.t(builder2);
            }
            if (i5 >= 29) {
                yi.q(builder2);
            }
            if (i5 >= 31) {
                dq4.a(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", yp4Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.A).addAction(builder2.build());
            r10 = 0;
            i3 = 0;
        }
        Bundle bundle3 = cq4Var.q;
        if (bundle3 != null) {
            ((Bundle) this.C).putAll(bundle3);
        }
        ((Notification.Builder) this.A).setShowWhen(cq4Var.k);
        ((Notification.Builder) this.A).setLocalOnly(cq4Var.p);
        ((Notification.Builder) this.A).setGroup(cq4Var.n);
        ((Notification.Builder) this.A).setSortKey(null);
        ((Notification.Builder) this.A).setGroupSummary(cq4Var.o);
        this.y = cq4Var.u;
        ((Notification.Builder) this.A).setCategory(null);
        ((Notification.Builder) this.A).setColor(cq4Var.r);
        ((Notification.Builder) this.A).setVisibility(cq4Var.s);
        ((Notification.Builder) this.A).setPublicVersion(null);
        ((Notification.Builder) this.A).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                Iterator it2 = arrayList4.iterator();
                if (it2.hasNext()) {
                    throw pa3.f(it2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    tk tkVar = new tk(arrayList3.size() + arrayList2.size());
                    tkVar.addAll(arrayList2);
                    tkVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(tkVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((Notification.Builder) this.A).addPerson((String) it3.next());
            }
        }
        if (arrayList5.size() > 0) {
            if (cq4Var.q == null) {
                cq4Var.q = new Bundle();
            }
            Bundle bundle4 = cq4Var.q.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList5.size()) {
                String string = Integer.toString(i6);
                yp4 yp4Var2 = (yp4) arrayList5.get(i6);
                Bundle bundle7 = new Bundle();
                if (yp4Var2.b == null && (i = yp4Var2.f) != 0) {
                    yp4Var2.b = IconCompat.b(null, "", i);
                }
                IconCompat iconCompat3 = yp4Var2.b;
                Bundle bundle8 = yp4Var2.a;
                ArrayList arrayList6 = arrayList5;
                bundle7.putInt("icon", iconCompat3 != null ? iconCompat3.c() : 0);
                bundle7.putCharSequence("title", yp4Var2.g);
                bundle7.putParcelable("actionIntent", yp4Var2.h);
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean(str, yp4Var2.d);
                bundle7.putBundle("extras", bundle9);
                d16[] d16VarArr2 = yp4Var2.c;
                if (d16VarArr2 == null) {
                    bundleArr = null;
                } else {
                    Bundle[] bundleArr2 = new Bundle[d16VarArr2.length];
                    int i7 = 0;
                    while (i7 < d16VarArr2.length) {
                        d16 d16Var = d16VarArr2[i7];
                        d16[] d16VarArr3 = d16VarArr2;
                        Bundle bundle10 = new Bundle();
                        d16Var.getClass();
                        int i8 = i7;
                        String str2 = str;
                        bundle10.putString("resultKey", "userTextResponse");
                        bundle10.putCharSequence("label", d16Var.a);
                        bundle10.putCharSequenceArray("choices", null);
                        bundle10.putBoolean("allowFreeFormInput", true);
                        bundle10.putBundle("extras", d16Var.b);
                        HashSet hashSet = d16Var.c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList7 = new ArrayList<>(hashSet.size());
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                arrayList7.add((String) it4.next());
                            }
                            bundle10.putStringArrayList("allowedDataTypes", arrayList7);
                        }
                        bundleArr2[i8] = bundle10;
                        i7 = i8 + 1;
                        d16VarArr2 = d16VarArr3;
                        str = str2;
                    }
                    bundleArr = bundleArr2;
                }
                String str3 = str;
                bundle7.putParcelableArray("remoteInputs", bundleArr);
                bundle7.putBoolean("showsUserInterface", yp4Var2.e);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(string, bundle7);
                i6++;
                arrayList4 = arrayList4;
                arrayList5 = arrayList6;
                str = str3;
            }
            arrayList = arrayList4;
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (cq4Var.q == null) {
                cq4Var.q = new Bundle();
            }
            cq4Var.q.putBundle("android.car.EXTENSIONS", bundle4);
            ((Bundle) this.C).putBundle("android.car.EXTENSIONS", bundle5);
        } else {
            arrayList = arrayList4;
        }
        Icon icon = cq4Var.y;
        if (icon != null) {
            ((Notification.Builder) this.A).setSmallIcon(icon);
        }
        ((Notification.Builder) this.A).setExtras(cq4Var.q);
        ((Notification.Builder) this.A).setRemoteInputHistory(null);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            wd.u((Notification.Builder) this.A);
            wd.A((Notification.Builder) this.A);
            wd.B((Notification.Builder) this.A);
            wd.C((Notification.Builder) this.A);
            wd.w((Notification.Builder) this.A, cq4Var.u);
            if (!TextUtils.isEmpty(cq4Var.t)) {
                ((Notification.Builder) this.A).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i9 >= 28) {
            Iterator it5 = arrayList.iterator();
            if (it5.hasNext()) {
                throw pa3.f(it5);
            }
        }
        if (i9 >= 29) {
            yi.n((Notification.Builder) this.A, cq4Var.v);
            yi.p((Notification.Builder) this.A);
        }
        if (i9 >= 36) {
            t5.f((Notification.Builder) this.A);
        }
        if (cq4Var.x) {
            if (((cq4) this.B).o) {
                this.y = 2;
            } else {
                this.y = 1;
            }
            ((Notification.Builder) this.A).setVibrate(null);
            ((Notification.Builder) this.A).setSound(null);
            int i10 = notification.defaults & (-4);
            notification.defaults = i10;
            ((Notification.Builder) this.A).setDefaults(i10);
            if (i9 >= 26) {
                if (TextUtils.isEmpty(((cq4) this.B).n)) {
                    ((Notification.Builder) this.A).setGroup("silent");
                }
                wd.w((Notification.Builder) this.A, this.y);
            }
        }
    }

    public static void b(int i, int i2, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        ve2.h(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        ve2.g();
    }

    public static /* synthetic */ void q(wd7 wd7Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = wd7Var.y;
        }
        wd7Var.p(str, i, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0141 */
    public void a(y05 y05Var) {
        qb7 qb7Var;
        qb7 qb7Var2;
        SparseArray sparseArray;
        int i;
        be0 be0Var;
        char c;
        SparseArray sparseArray2 = (SparseArray) this.A;
        SparseIntArray sparseIntArray = (SparseIntArray) this.B;
        be0 be0Var2 = (be0) this.z;
        hg7 hg7Var = (hg7) this.C;
        SparseArray sparseArray3 = hg7Var.h;
        SparseBooleanArray sparseBooleanArray = hg7Var.i;
        dc1 dc1Var = hg7Var.f;
        List list = hg7Var.c;
        int i2 = hg7Var.a;
        if (y05Var.A() != 2) {
            return;
        }
        if (i2 == 1 || i2 == 2 || hg7Var.n == 1) {
            qb7Var = (qb7) list.get(0);
        } else {
            qb7Var = new qb7(((qb7) list.get(0)).d());
            list.add(qb7Var);
        }
        if ((y05Var.A() & 128) == 0) {
            return;
        }
        y05Var.O(1);
        int iH = y05Var.H();
        y05Var.O(3);
        y05Var.k(be0Var2.b, 0, 2);
        be0Var2.q(0);
        be0Var2.t(3);
        hg7Var.t = be0Var2.i(13);
        y05Var.k(be0Var2.b, 0, 2);
        be0Var2.q(0);
        be0Var2.t(4);
        y05Var.O(be0Var2.i(12));
        if (i2 == 2 && hg7Var.r == null) {
            jg7 jg7VarA = dc1Var.a(21, new mr8(21, null, 0, null, sq7.b));
            hg7Var.r = jg7VarA;
            if (jg7VarA != null) {
                jg7VarA.c(qb7Var, hg7Var.m, new yt5(iH, 21, 8192));
            }
        }
        sparseArray2.clear();
        sparseIntArray.clear();
        int iA = y05Var.a();
        while (iA > 0) {
            y05Var.k(be0Var2.b, 0, 5);
            be0Var2.q(0);
            int i3 = be0Var2.i(8);
            be0Var2.t(3);
            int i4 = be0Var2.i(13);
            be0Var2.t(4);
            int i5 = be0Var2.i(12);
            int i6 = y05Var.b;
            int i7 = i6 + i5;
            int i8 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            int iA2 = 0;
            int i9 = iA;
            while (true) {
                if (y05Var.b >= i7) {
                    be0Var = be0Var2;
                    break;
                }
                int iA3 = y05Var.A();
                be0Var = be0Var2;
                int iA4 = y05Var.b + y05Var.A();
                if (iA4 > i7) {
                    break;
                }
                SparseArray sparseArray4 = sparseArray3;
                if (iA3 == 5) {
                    long jC = y05Var.C();
                    if (jC == 1094921523) {
                        i8 = 129;
                    } else if (jC == 1161904947) {
                        i8 = 135;
                    } else if (jC == 1094921524) {
                        i8 = 172;
                    } else if (jC == 1212503619) {
                        i8 = 36;
                    }
                } else if (iA3 == 106) {
                    iA4 = iA4;
                    i8 = 129;
                } else if (iA3 == 122) {
                    i8 = 135;
                    iA4 = iA4;
                } else if (iA3 == 127) {
                    int iA5 = y05Var.A();
                    if (iA5 == 21) {
                        i8 = 172;
                    } else if (iA5 == 14) {
                        i8 = 136;
                    } else if (iA5 == 33) {
                        i8 = 139;
                    }
                } else if (iA3 == 123) {
                    i8 = 138;
                } else if (iA3 == 10) {
                    strTrim = y05Var.y(3, StandardCharsets.UTF_8).trim();
                    iA2 = y05Var.A();
                } else if (iA3 == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (y05Var.b < iA4) {
                        String strTrim2 = y05Var.y(3, StandardCharsets.UTF_8).trim();
                        y05Var.A();
                        qb7 qb7Var3 = qb7Var;
                        byte[] bArr = new byte[4];
                        y05Var.k(bArr, 0, 4);
                        arrayList2.add(new ig7(strTrim2, bArr));
                        qb7Var = qb7Var3;
                        iA4 = iA4;
                        iH = iH;
                    }
                    iA4 = iA4;
                    iH = iH;
                    qb7Var = qb7Var;
                    arrayList = arrayList2;
                    i8 = 89;
                } else {
                    iA4 = iA4;
                    iH = iH;
                    qb7Var = qb7Var;
                    if (iA3 == 111) {
                        i8 = 257;
                    }
                }
                y05Var.O(iA4 - y05Var.b);
                qb7Var = qb7Var;
                be0Var2 = be0Var;
                sparseArray3 = sparseArray4;
                iH = iH;
            }
            SparseArray sparseArray5 = sparseArray3;
            int i10 = iH;
            qb7 qb7Var4 = qb7Var;
            y05Var.N(i7);
            mr8 mr8Var = new mr8(i8, strTrim, iA2, arrayList, Arrays.copyOfRange(y05Var.a, i6, i7));
            if (i3 == 6 || i3 == 5) {
                i3 = i8;
            }
            int i11 = i9 - (i5 + 5);
            int i12 = i2 == 2 ? i3 : i4;
            if (sparseBooleanArray.get(i12)) {
                c = 21;
            } else {
                c = 21;
                jg7 jg7VarA2 = (i2 == 2 && i3 == 21) ? hg7Var.r : dc1Var.a(i3, mr8Var);
                if (i2 != 2 || i4 < sparseIntArray.get(i12, 8192)) {
                    sparseIntArray.put(i12, i4);
                    sparseArray2.put(i12, jg7VarA2);
                }
            }
            iA = i11;
            qb7Var = qb7Var4;
            be0Var2 = be0Var;
            sparseArray3 = sparseArray5;
            iH = i10;
        }
        SparseArray sparseArray6 = sparseArray3;
        int i13 = iH;
        qb7 qb7Var5 = qb7Var;
        int size = sparseIntArray.size();
        int i14 = 0;
        while (i14 < size) {
            int iKeyAt = sparseIntArray.keyAt(i14);
            int iValueAt = sparseIntArray.valueAt(i14);
            sparseBooleanArray.put(iKeyAt, true);
            hg7Var.j.put(iValueAt, true);
            jg7 jg7Var = (jg7) sparseArray2.valueAt(i14);
            if (jg7Var != null) {
                if (jg7Var != hg7Var.r) {
                    i = i13;
                    qb7Var2 = qb7Var5;
                    jg7Var.c(qb7Var2, hg7Var.m, new yt5(i, iKeyAt, 8192));
                } else {
                    qb7Var2 = qb7Var5;
                    i = i13;
                }
                sparseArray = sparseArray6;
                sparseArray.put(iValueAt, jg7Var);
            } else {
                qb7Var2 = qb7Var5;
                sparseArray = sparseArray6;
                i = i13;
            }
            i14++;
            sparseArray6 = sparseArray;
            i13 = i;
            qb7Var5 = qb7Var2;
        }
        SparseArray sparseArray7 = sparseArray6;
        if (i2 == 2) {
            if (hg7Var.o) {
                return;
            }
            hg7Var.m.o();
            hg7Var.n = 0;
            hg7Var.o = true;
            return;
        }
        sparseArray7.remove(this.y);
        int i15 = i2 == 1 ? 0 : hg7Var.n - 1;
        hg7Var.n = i15;
        if (i15 == 0) {
            hg7Var.m.o();
            hg7Var.o = true;
        }
    }

    public int d(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.B).append((char) (r(i + 3, charSequence) + (r(i, charSequence) << 12) + (r(i + 1, charSequence) << 8) + (r(i + 2, charSequence) << 4)));
            return i2;
        }
        this.y = i;
        if (i2 < charSequence.length()) {
            return d(this.y, charSequence);
        }
        q(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public ai7 e(az5 az5Var) {
        az5Var.getClass();
        vp3 vp3Var = (vp3) ((t52) this.C).invoke(az5Var);
        return vp3Var != null ? vp3Var : ((ci7) ((fk6) this.z).y).e(az5Var);
    }

    public boolean f() {
        int i = this.y;
        if (i == -1) {
            return false;
        }
        String str = (String) this.C;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.y = i;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i++;
        }
        this.y = i;
        return false;
    }

    public void g(int i, String str) {
        String str2 = (String) this.C;
        if (str2.length() - i < str.length()) {
            q(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                q(this, "Expected valid boolean literal prefix, but had '" + o() + '\'', 0, 6);
                throw null;
            }
        }
        this.y = str.length() + i;
    }

    public String h() {
        String string;
        StringBuilder sb = (StringBuilder) this.B;
        String str = (String) this.C;
        k('\"');
        int i = this.y;
        int iP0 = m17.p0(str, '\"', i, 4);
        if (iP0 == -1) {
            o();
            int i2 = this.y;
            q(this, dr0.j("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
            throw null;
        }
        int i3 = i;
        while (i3 < iP0) {
            if (str.charAt(i3) == '\\') {
                int iW = this.y;
                char cCharAt = str.charAt(i3);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iW, i3);
                        int iW2 = w(i3 + 1);
                        if (iW2 == -1) {
                            q(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int iD = iW2 + 1;
                        char cCharAt2 = str.charAt(iW2);
                        if (cCharAt2 == 'u') {
                            iD = d(iD, str);
                        } else {
                            char c = cCharAt2 < 'u' ? ef0.a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                q(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iW = w(iD);
                        if (iW == -1) {
                            q(this, "Unexpected EOF", iW, 4);
                            throw null;
                        }
                    } else {
                        i3++;
                        if (i3 >= str.length()) {
                            sb.append((CharSequence) str, iW, i3);
                            iW = w(i3);
                            if (iW == -1) {
                                q(this, "Unexpected EOF", iW, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i3);
                    }
                    i3 = iW;
                    z = true;
                    cCharAt = str.charAt(i3);
                }
                if (z) {
                    sb.append((CharSequence) str, iW, i3);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    string = string2;
                } else {
                    string = str.subSequence(iW, i3).toString();
                }
                this.y = i3 + 1;
                return string;
            }
            i3++;
        }
        this.y = iP0 + 1;
        return str.substring(i, iP0);
    }

    public byte i() {
        String str = (String) this.C;
        int i = this.y;
        while (i != -1 && i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.y = i2;
                return pb6.h(cCharAt);
            }
            i = i2;
        }
        this.y = str.length();
        return (byte) 10;
    }

    public byte j(byte b) {
        String str = (String) this.C;
        byte bI = i();
        if (bI == b) {
            return bI;
        }
        String strU = pb6.U(b);
        int i = this.y;
        int i2 = i - 1;
        q(this, dr0.k("Expected ", strU, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public void k(char c) {
        int i = this.y;
        if (i == -1) {
            z(c);
            throw null;
        }
        String str = (String) this.C;
        while (i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.y = i2;
                if (cCharAt == c) {
                    return;
                }
                z(c);
                throw null;
            }
            i = i2;
        }
        this.y = -1;
        z(c);
        throw null;
    }

    public long l() {
        boolean z;
        long j;
        long j2;
        double dPow;
        int iW = w(x());
        String str = (String) this.C;
        int i = 6;
        if (iW >= str.length() || iW == -1) {
            q(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(iW) == '\"') {
            iW++;
            if (iW == str.length()) {
                q(this, "EOF", 0, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = iW;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            j = j4;
            if (i2 == str.length()) {
                break;
            }
            char cCharAt = str.charAt(i2);
            if ((cCharAt != 'e' && cCharAt != 'E') || z3) {
                if (cCharAt == '-' && z3) {
                    if (i2 == iW) {
                        q(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (cCharAt != '+' || !z3) {
                    if (cCharAt != '-') {
                        if (pb6.h(cCharAt) != 0) {
                            break;
                        }
                        i2++;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, 6);
                            throw null;
                        }
                        if (z3) {
                            j3 = (j3 * 10) + ((long) i3);
                        } else {
                            j5 = (j5 * 10) - ((long) i3);
                            if (j5 > j) {
                                q(this, "Numeric value overflow", 0, 6);
                                throw null;
                            }
                        }
                    } else {
                        if (i2 != iW) {
                            q(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        i = 6;
                        z4 = true;
                    }
                } else {
                    if (i2 == iW) {
                        q(this, "Unexpected symbol '+' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    i = 6;
                    z2 = true;
                }
                i = 6;
            } else {
                if (i2 == iW) {
                    q(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, i);
                    throw null;
                }
                i2++;
                z2 = true;
                z3 = true;
            }
        }
        boolean z5 = i2 != iW;
        if (iW == i2 || (z4 && iW == i2 - 1)) {
            q(this, "Expected numeric literal", 0, 6);
            throw null;
        }
        if (z) {
            if (!z5) {
                q(this, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(i2) != '\"') {
                q(this, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            i2++;
        }
        this.y = i2;
        long j6 = j5;
        if (z3) {
            double d = j6;
            if (!z2) {
                dPow = Math.pow(10.0d, -j3);
            } else {
                if (!z2) {
                    c82.b();
                    return j;
                }
                dPow = Math.pow(10.0d, j3);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                q(this, "Numeric value overflow", 0, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                q(this, "Can't convert " + d2 + " to Long", 0, 6);
                throw null;
            }
            j2 = (long) d2;
        } else {
            j2 = j6;
        }
        if (z4) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        q(this, "Numeric value overflow", 0, 6);
        throw null;
    }

    public w21 m() {
        t21 t21Var = (t21) this.C;
        w21 w21VarM = t21Var != null ? t21Var.m() : null;
        int i = this.y;
        pp6 pp6Var = (pp6) this.z;
        pp6Var.getClass();
        return new da0(pp6Var, w21VarM, ((wo4) this.A).m(), w21VarM != null ? new ca0(pp6Var) : null, (ka0) this.B, i);
    }

    public String n() {
        String str = (String) this.A;
        if (str == null) {
            return h();
        }
        str.getClass();
        this.A = null;
        return str;
    }

    public String o() {
        String string;
        StringBuilder sb = (StringBuilder) this.B;
        String str = (String) this.C;
        String str2 = (String) this.A;
        if (str2 != null) {
            str2.getClass();
            this.A = null;
            return str2;
        }
        int iX = x();
        if (iX >= str.length() || iX == -1) {
            q(this, "EOF", iX, 4);
            throw null;
        }
        byte bH = pb6.h(str.charAt(iX));
        if (bH == 1) {
            return n();
        }
        if (bH != 0) {
            q(this, "Expected beginning of the string, but got " + str.charAt(iX), 0, 6);
            throw null;
        }
        boolean z = false;
        while (pb6.h(str.charAt(iX)) == 0) {
            iX++;
            if (iX >= str.length()) {
                sb.append((CharSequence) str, this.y, iX);
                int iW = w(iX);
                if (iW == -1) {
                    this.y = iX;
                    sb.append((CharSequence) str, 0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iX = iW;
                z = true;
            }
        }
        int i = this.y;
        if (z) {
            sb.append((CharSequence) str, i, iX);
            String string3 = sb.toString();
            sb.setLength(0);
            string = string3;
        } else {
            string = str.subSequence(i, iX).toString();
        }
        this.y = iX;
        return string;
    }

    public void p(String str, int i, String str2) {
        str2.getClass();
        String strConcat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder sbO = pa3.o(str, " at path: ");
        sbO.append(((qi2) this.z).z());
        sbO.append(strConcat);
        throw pb6.c(i, (String) this.C, sbO.toString());
    }

    public int r(int i, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        q(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public int s(String str) {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.y, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        ve2.g();
        return iGlGetAttribLocation;
    }

    public boolean t(wd7 wd7Var, int i) {
        return wd7Var != null && Objects.equals(((q16[]) this.z)[i], ((q16[]) wd7Var.z)[i]) && Objects.equals(((jy1[]) this.A)[i], ((jy1[]) wd7Var.A)[i]);
    }

    public String toString() {
        switch (this.x) {
            case 5:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.C);
                sb.append("', currentPosition=");
                sb.append(this.y);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public boolean u(int i) {
        return ((q16[]) this.z)[i] != null;
    }

    public byte v() {
        String str = (String) this.C;
        int i = this.y;
        while (true) {
            int iW = w(i);
            if (iW == -1) {
                this.y = iW;
                return (byte) 10;
            }
            char cCharAt = str.charAt(iW);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.y = iW;
                return pb6.h(cCharAt);
            }
            i = iW + 1;
        }
    }

    public int w(int i) {
        if (i < ((String) this.C).length()) {
            return i;
        }
        return -1;
    }

    public int x() {
        char cCharAt;
        int i = this.y;
        if (i == -1) {
            return i;
        }
        String str = (String) this.C;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.y = i;
        return i;
    }

    public boolean y() {
        int iX = x();
        String str = (String) this.C;
        if (iX >= str.length() || iX == -1 || str.charAt(iX) != ',') {
            return false;
        }
        this.y++;
        return true;
    }

    public void z(char c) {
        String str = (String) this.C;
        int i = this.y;
        if (i > 0 && c == '\"') {
            try {
                this.y = i - 1;
                String strO = o();
                this.y = i;
                if (t73.d(strO, "null")) {
                    p("Expected string literal but 'null' literal was found", this.y - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.y = i;
                throw th;
            }
        }
        String strU = pb6.U(pb6.h(c));
        int i2 = this.y;
        int i3 = i2 - 1;
        q(this, dr0.k("Expected ", strU, ", but had '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, 4);
        throw null;
    }

    public void c(qb7 qb7Var, c12 c12Var, yt5 yt5Var) {
    }

    public wd7(fk6 fk6Var, h51 h51Var, kb3 kb3Var, int i) {
        this.x = 3;
        fk6Var.getClass();
        kb3Var.getClass();
        this.z = fk6Var;
        this.A = h51Var;
        this.y = i;
        ArrayList typeParameters = kb3Var.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        this.B = linkedHashMap;
        this.C = ((ua3) ((fk6) this.z).x).a.c(new c1(25, this));
    }

    public /* synthetic */ wd7() {
        this.x = 1;
    }

    public wd7(String str, String str2) {
        this.x = 2;
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.y = iGlCreateProgram;
        ve2.g();
        b(iGlCreateProgram, 35633, str);
        b(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        ve2.h("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(iGlCreateProgram);
        this.B = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.z = new so4[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.y;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i4 = 0; i4 < i3; i4++) {
                if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                }
            }
            String str3 = new String(bArr, 0, i3);
            GLES20.glGetAttribLocation(i2, str3);
            so4 so4Var = new so4(26);
            ((so4[]) this.z)[i] = so4Var;
            ((HashMap) this.B).put(str3, so4Var);
        }
        this.C = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.y, 35718, iArr4, 0);
        this.A = new to4[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.y;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
            for (int i8 = 0; i8 < i7; i8++) {
                if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                }
            }
            String str4 = new String(bArr2, 0, i7);
            GLES20.glGetUniformLocation(i6, str4);
            to4 to4Var = new to4(26);
            ((to4[]) this.A)[i5] = to4Var;
            ((HashMap) this.C).put(str4, to4Var);
        }
        ve2.g();
    }

    public wd7(q16[] q16VarArr, jy1[] jy1VarArr, zd7 zd7Var, Object obj) {
        this.x = 0;
        t78.g(q16VarArr.length == jy1VarArr.length);
        this.z = q16VarArr;
        this.A = (jy1[]) jy1VarArr.clone();
        this.B = zd7Var;
        this.C = obj;
        this.y = q16VarArr.length;
    }

    public wd7(String str) {
        this.x = 5;
        str.getClass();
        qi2 qi2Var = new qi2(9, (byte) 0);
        qi2Var.z = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        qi2Var.A = iArr;
        qi2Var.y = -1;
        this.z = qi2Var;
        this.B = new StringBuilder();
        this.C = str;
    }

    public wd7(dh4 dh4Var, mv1 mv1Var, byte[] bArr, f21[] f21VarArr, int i) {
        this.x = 7;
        this.z = dh4Var;
        this.A = mv1Var;
        this.B = bArr;
        this.C = f21VarArr;
        this.y = i;
    }

    public wd7(hg7 hg7Var, int i) {
        this.x = 6;
        this.C = hg7Var;
        this.z = new be0(new byte[5], 5);
        this.A = new SparseArray();
        this.B = new SparseIntArray();
        this.y = i;
    }
}
