package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.font.FontFaceRecord;
import expo.modules.kotlin.exception.CodedException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tc2 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ uc2 y;
    public final /* synthetic */ yx5 z;

    public tc2(yx5 yx5Var, uc2 uc2Var) {
        this.x = 2;
        this.z = yx5Var;
        this.y = uc2Var;
    }

    public final Object invoke(Object obj) throws CodedException {
        int iIntValue;
        Typeface typefaceG;
        int i = this.x;
        boolean z = true;
        int i2 = 0;
        uc2 uc2Var = this.y;
        yx5 yx5Var = this.z;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                ko5.e.b.put(str, uc2Var.b(str, (String) objArr[1]));
                Set setE1 = gl0.e1(uc2.a(yx5Var, uc2Var));
                setE1.add(str);
                yx5Var.x = gl0.b1(setE1);
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj2 = objArr2[0];
                List list = (List) objArr2[1];
                String str2 = (String) obj2;
                if (list.isEmpty()) {
                    throw new CodedException(dr0.j("Could not load font family '", str2, "' because 'faces' is empty. Pass at least one face with a 'localUri' pointing to a font file."), null);
                }
                str2.getClass();
                Iterator it = list.iterator();
                do {
                    iIntValue = 400;
                    if (it.hasNext()) {
                        FontFaceRecord fontFaceRecord = (FontFaceRecord) it.next();
                        Integer weight = fontFaceRecord.getWeight();
                        iIntValue = weight != null ? weight.intValue() : 400;
                        if (1 <= iIntValue) {
                        }
                        throw new CodedException(dr0.l(dr0.o("Font face '", fontFaceRecord.getLocalUri(), "' for family '", str2, "' declares weight "), iIntValue, ", but weight must be between 1 and 1000. Set the 'weight' of this face to a value in that range."), null);
                    }
                    FontFaceRecord fontFaceRecord2 = (FontFaceRecord) gl0.B0(list);
                    if (list.size() == 1 && fontFaceRecord2.getWeight() == null && fontFaceRecord2.getStyle() == null) {
                        typefaceG = uc2Var.b(str2, fontFaceRecord2.getLocalUri());
                    } else if (Build.VERSION.SDK_INT < 29) {
                        int i3 = Integer.MAX_VALUE;
                        int i4 = 0;
                        for (Object obj3 : list) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            FontFaceRecord fontFaceRecord3 = (FontFaceRecord) obj3;
                            Integer weight2 = fontFaceRecord3.getWeight();
                            int iAbs = Math.abs((weight2 != null ? weight2.intValue() : 400) - 400);
                            boolean zD = t73.d(fontFaceRecord3.getStyle(), "italic");
                            if (iAbs < i3 || (iAbs == i3 && z && !zD)) {
                                i2 = i4;
                                z = zD;
                                i3 = iAbs;
                            }
                            i4 = i5;
                        }
                        typefaceG = uc2Var.b(str2, ((FontFaceRecord) list.get(i2)).getLocalUri());
                    } else {
                        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            String localUri = ((FontFaceRecord) it2.next()).getLocalUri();
                            ReactApplicationContext reactApplicationContextF = uc2Var.getAppContext().b.f();
                            if (reactApplicationContextF == null) {
                                of7.o();
                                return null;
                            }
                            arrayList.add(uo4.r(localUri, str2, reactApplicationContextF));
                        }
                        ArrayList<Pair> arrayListH1 = gl0.h1(list, arrayList);
                        ArrayList<ih4> arrayList2 = new ArrayList(il0.j0(arrayListH1, 10));
                        for (Pair pair : arrayListH1) {
                            FontFaceRecord fontFaceRecord4 = (FontFaceRecord) pair.x;
                            try {
                                arrayList2.add(f66.d(fontFaceRecord4, (md2) pair.y));
                            } catch (IOException e) {
                                throw new CodedException(dr0.k("Could not read font face '", fontFaceRecord4.getLocalUri(), "' for family '", str2, "'. The file may be corrupted or in a format Android can't parse. Open it in a font editor to check it, or replace it with a valid .ttf or .otf file."), e);
                            }
                        }
                        ArrayList arrayListH2 = gl0.h1(list, arrayList2);
                        ArrayList<FontFaceRecord> arrayList3 = new ArrayList(il0.j0(arrayListH2, 10));
                        Iterator it3 = arrayListH2.iterator();
                        while (true) {
                            String str3 = "normal";
                            if (it3.hasNext()) {
                                Pair pair2 = (Pair) it3.next();
                                FontFaceRecord fontFaceRecord5 = (FontFaceRecord) pair2.x;
                                ih4 ih4Var = (ih4) pair2.y;
                                String localUri2 = fontFaceRecord5.getLocalUri();
                                Integer numValueOf = Integer.valueOf(jd2.b(jd2.k(ih4Var.a)));
                                if (jd2.y(jd2.k(ih4Var.a)) == 1) {
                                    str3 = "italic";
                                }
                                arrayList3.add(new FontFaceRecord(localUri2, numValueOf, str3));
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (FontFaceRecord fontFaceRecord6 : arrayList3) {
                                    Integer weight3 = fontFaceRecord6.getWeight();
                                    int iIntValue2 = weight3 != null ? weight3.intValue() : iIntValue;
                                    boolean zD2 = t73.d(fontFaceRecord6.getStyle(), "italic");
                                    Pair pair3 = new Pair(Integer.valueOf(iIntValue2), Boolean.valueOf(zD2));
                                    String str4 = (String) linkedHashMap.get(pair3);
                                    if (str4 != null) {
                                        String str5 = zD2 ? "italic" : "normal";
                                        String localUri3 = fontFaceRecord6.getLocalUri();
                                        StringBuilder sb = new StringBuilder("Font family '");
                                        sb.append(str2);
                                        sb.append("' declares two faces with weight ");
                                        sb.append(iIntValue2);
                                        sb.append(" and style '");
                                        dr0.s(sb, str5, "': '", str4, "' and '");
                                        throw new CodedException(bv0.j(sb, localUri3, "'. Give each face of a family a distinct weight or style so the correct file is selected at render time."), null);
                                    }
                                    linkedHashMap.put(pair3, fontFaceRecord6.getLocalUri());
                                    iIntValue = 400;
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                ArrayList arrayList4 = new ArrayList();
                                for (ih4 ih4Var2 : arrayList2) {
                                    Font font = ih4Var2.a;
                                    linkedHashSet.add(new Pair(Integer.valueOf(jd2.b(jd2.k(font))), Integer.valueOf(jd2.y(jd2.k(font)))));
                                    arrayList4.add(ih4Var2.a);
                                }
                                Iterator it4 = arrayList2.iterator();
                                while (it4.hasNext()) {
                                    Iterator it5 = ((ih4) it4.next()).b.iterator();
                                    while (it5.hasNext()) {
                                        Font fontJ = jd2.j(it5.next());
                                        if (linkedHashSet.add(new Pair(Integer.valueOf(jd2.b(jd2.k(fontJ))), Integer.valueOf(jd2.y(jd2.k(fontJ)))))) {
                                            arrayList4.add(fontJ);
                                        }
                                    }
                                }
                                l16.p();
                                FontFamily.Builder builderL = l16.l(jd2.j(arrayList4.get(0)));
                                Iterator it6 = gl0.x0(1, arrayList4).iterator();
                                while (it6.hasNext()) {
                                    try {
                                        hh4.r(builderL, jd2.j(it6.next()));
                                    } catch (IllegalArgumentException e2) {
                                        throw new CodedException(dr0.j("expo-font couldn't build the font family '", str2, "' because of an internal error. Please report this at https://github.com/expo/expo/issues."), e2);
                                    }
                                }
                                FontFamily fontFamilyM = l16.m(builderL);
                                fontFamilyM.getClass();
                                typefaceG = l16.g(l16.e(l16.z(fontFamilyM)));
                                typefaceG.getClass();
                            }
                        }
                    }
                    ko5.e.b.put(str2, typefaceG);
                    Set setE2 = gl0.e1(uc2.a(yx5Var, uc2Var));
                    setE2.add(str2);
                    yx5Var.x = gl0.b1(setE2);
                    return Unit.INSTANCE;
                } while (iIntValue < 1001);
                throw new CodedException(dr0.l(dr0.o("Font face '", fontFaceRecord.getLocalUri(), "' for family '", str2, "' declares weight "), iIntValue, ", but weight must be between 1 and 1000. Set the 'weight' of this face to a value in that range."), null);
            default:
                ((Object[]) obj).getClass();
                return uc2.a(yx5Var, uc2Var);
        }
    }

    public /* synthetic */ tc2(uc2 uc2Var, yx5 yx5Var, int i) {
        this.x = i;
        this.y = uc2Var;
        this.z = yx5Var;
    }
}
