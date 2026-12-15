package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;
import expo.modules.interfaces.imageloader.ImageLoaderInterface;
import expo.modules.kotlin.records.Field;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class kh implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ kh(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053 */
    /* JADX WARN: Code duplicated, block: B:176:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:178:0x0028 */
    /* JADX WARN: Code duplicated, block: B:17:0x0055 */
    /* JADX WARN: Code duplicated, block: B:183:0x008d */
    /* JADX WARN: Code duplicated, block: B:20:0x006c */
    /* JADX WARN: Code duplicated, block: B:22:0x006f */
    /* JADX WARN: Code duplicated, block: B:26:0x0081 */
    /* JADX WARN: Code duplicated, block: B:32:0x0092 */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 */
    public final Object invoke() {
        s58 s58Var;
        boolean z;
        w73 w73Var;
        String[] strArrNames;
        Collection collectionValues;
        Object next;
        Field field;
        String strKey;
        Iterator it;
        Object next2;
        boolean z2;
        Pair pair;
        List listB1 = null;
        switch (this.x) {
            case 0:
                return new i68((mh) this.y, (WeakReference) this.z);
            case 1:
                int i = ((w21) this.y).read((byte[]) this.z, 0, 8192);
                Integer numValueOf = Integer.valueOf(i);
                if (i != -1) {
                    return numValueOf;
                }
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((bi0) this.y).a.remove((Class) this.z);
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Context context = (Context) this.y;
                Uri uri = (Uri) this.z;
                ContentResolver contentResolver = context.getContentResolver();
                if (Build.VERSION.SDK_INT < 28) {
                    return MediaStore.Images.Media.getBitmap(contentResolver, uri);
                }
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(contentResolver, uri);
                sourceCreateSource.getClass();
                return ImageDecoder.decodeBitmap(sourceCreateSource);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                sw swVar = (sw) this.y;
                Uri uri2 = (Uri) this.z;
                Object obj = ((LinkedHashMap) ((n13) swVar.z).getAppContext().j.z).get(ImageLoaderInterface.class);
                if (!(obj instanceof ImageLoaderInterface)) {
                    obj = null;
                }
                ImageLoaderInterface imageLoaderInterface = (ImageLoaderInterface) obj;
                if (imageLoaderInterface == null) {
                    throw new qe4("Module 'ImageLoader' not found. Are you sure all modules are linked correctly?", null);
                }
                String string = uri2.toString();
                string.getClass();
                try {
                    return (Bitmap) imageLoaderInterface.c(string).get();
                } catch (ExecutionException e) {
                    throw new z12(hj7.Q(uri2), e);
                }
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                lq7.w((String) this.y, (String) this.z);
                return Unit.INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                y73 y73Var = (y73) this.y;
                kh7 kh7Var = (kh7) this.z;
                zy4 zy4VarB = ((lh7) ((ko8) y73Var).y).a.b();
                if (zy4VarB == null) {
                    p70.s("Introspectable data is required for IntrospectableRecordConversionStrategy");
                    return null;
                }
                cz4[] cz4VarArr = zy4VarB.a;
                ArrayList arrayList = new ArrayList();
                for (cz4 cz4Var : cz4VarArr) {
                    s58[] s58VarArr = cz4Var.b;
                    String str = cz4Var.a;
                    int length = s58VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            s58Var = s58VarArr[i2];
                            if (!((Class) s58Var.y).equals(Field.class)) {
                                i2++;
                            }
                        } else {
                            s58Var = null;
                        }
                    }
                    if (s58Var == null) {
                        w73Var = null;
                    } else {
                        Object orDefault = ((Map) s58Var.z).getOrDefault("key", str);
                        orDefault.getClass();
                        String str2 = (String) orDefault;
                        String str3 = str2.length() == 0 ? str : str2;
                        s58[] s58VarArr2 = cz4Var.b;
                        int length2 = s58VarArr2.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                z = false;
                            } else if (((Class) s58VarArr2[i3].y).equals(d36.class)) {
                                z = true;
                            } else {
                                i3++;
                            }
                        }
                        lh7 lh7Var = new lh7(q40.H(cz4Var.c), new u7(20));
                        x73 x73Var = new x73(2, cz4Var, cz4.class, "set", "set(Ljava/lang/Object;Ljava/lang/Object;)V", 0, 0);
                        yh7.h(2, x73Var);
                        w73Var = new w73(str3, lh7Var, x73Var, kh7Var.a(lh7Var), z);
                    }
                    if (w73Var != null) {
                        arrayList.add(w73Var);
                    }
                }
                return arrayList;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                pj6 pj6Var = (pj6) this.y;
                sc3 sc3Var = (sc3) this.z;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                bd3 bd3Var = sc3Var.a;
                vv.A(sc3Var, pj6Var);
                int iD = pj6Var.d();
                for (int i4 = 0; i4 < iD; i4++) {
                    List listF = pj6Var.f(i4);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listF) {
                        if (obj2 instanceof be3) {
                            arrayList2.add(obj2);
                        }
                    }
                    be3 be3Var = (be3) gl0.T0(arrayList2);
                    if (be3Var != null && (strArrNames = be3Var.names()) != null) {
                        for (String str4 : strArrNames) {
                            String str5 = t73.d(pj6Var.k(), vj6.s) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str4)) {
                                throw new vd3("The suggested name '" + str4 + "' for " + str5 + ' ' + pj6Var.e(i4) + " is already one of the names for " + str5 + ' ' + pj6Var.e(((Number) x14.S(linkedHashMap, str4)).intValue()) + " in " + pj6Var);
                            }
                            linkedHashMap.put(str4, Integer.valueOf(i4));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? er1.x : linkedHashMap;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                in4 in4Var = (in4) this.y;
                ArrayList arrayList3 = (ArrayList) this.z;
                synchronized (in4Var.a) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        in4Var.e.add(((an4) it2.next()).a);
                    }
                }
                return Unit.INSTANCE;
            case 9:
                return x14.W((Map) ((su4) this.y).a.invoke(), (Map) ((su4) this.z).a.invoke());
            case 10:
                tj5 tj5Var = (tj5) this.y;
                mm2 mm2Var = (mm2) this.z;
                synchronized (tj5Var) {
                    try {
                        Map map = (Map) tj5Var.d.get(Integer.valueOf(mm2Var.d));
                        if (map != null && (collectionValues = map.values()) != null) {
                            listB1 = gl0.b1(collectionValues);
                        }
                        if (listB1 == null) {
                            listB1 = dr1.x;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                Iterator it3 = listB1.iterator();
                while (it3.hasNext()) {
                    ((Function1) it3.next()).invoke(mm2Var);
                }
                return Unit.INSTANCE;
            case 11:
                return sp5.c((sp5) this.y, (Canvas) this.z);
            case 12:
                hq5 hq5Var = (hq5) this.y;
                wn0 wn0Var = (wn0) this.z;
                fq5 fq5Var = hq5Var.A;
                if (fq5Var == null) {
                    a66.m("onRequestClose callback must be set if back key is expected to close the modal");
                    return null;
                }
                fm fmVar = (fm) fq5Var;
                ReactModalHostManager.b((EventDispatcher) fmVar.y, (z97) fmVar.z, (hq5) fmVar.A, wn0Var);
                return Unit.INSTANCE;
            default:
                lh7 lh7Var2 = (lh7) this.y;
                kh7 kh7Var2 = (kh7) this.z;
                ArrayList<oj3> arrayListZ = t78.z(yh7.t(lh7Var2.a.a()));
                ArrayList arrayList4 = new ArrayList();
                for (oj3 oj3Var : arrayListZ) {
                    Iterator it4 = oj3Var.getAnnotations().iterator();
                    do {
                        if (it4.hasNext()) {
                            next = it4.next();
                        } else {
                            next = null;
                        }
                        field = (Field) next;
                        if (field == null) {
                            pair = null;
                        } else {
                            hh7 hh7VarA = kh7Var2.a(x78.G(oj3Var.getReturnType()));
                            strKey = field.key();
                            if (m17.s0(strKey)) {
                                strKey = null;
                            }
                            if (strKey == null) {
                                strKey = oj3Var.getName();
                            }
                            it = oj3Var.getAnnotations().iterator();
                            do {
                                if (it.hasNext()) {
                                    next2 = it.next();
                                } else {
                                    next2 = null;
                                }
                                if (((d36) next2) != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                pair = new Pair(oj3Var, new pz5(hh7VarA, strKey, z2));
                            } while (!(((Annotation) next2) instanceof d36));
                            if (((d36) next2) != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            pair = new Pair(oj3Var, new pz5(hh7VarA, strKey, z2));
                        }
                        if (pair != null) {
                            arrayList4.add(pair);
                        }
                    } while (!(((Annotation) next) instanceof Field));
                    field = (Field) next;
                    if (field == null) {
                        pair = null;
                    } else {
                        hh7 hh7VarA2 = kh7Var2.a(x78.G(oj3Var.getReturnType()));
                        strKey = field.key();
                        if (m17.s0(strKey)) {
                            strKey = null;
                        }
                        if (strKey == null) {
                            strKey = oj3Var.getName();
                        }
                        it = oj3Var.getAnnotations().iterator();
                        do {
                            if (it.hasNext()) {
                                next2 = it.next();
                            } else {
                                next2 = null;
                            }
                            if (((d36) next2) != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            pair = new Pair(oj3Var, new pz5(hh7VarA2, strKey, z2));
                        } while (!(((Annotation) next2) instanceof d36));
                        if (((d36) next2) != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pair = new Pair(oj3Var, new pz5(hh7VarA2, strKey, z2));
                    }
                    if (pair != null) {
                        arrayList4.add(pair);
                    }
                }
                return x14.a0(arrayList4);
        }
    }
}
