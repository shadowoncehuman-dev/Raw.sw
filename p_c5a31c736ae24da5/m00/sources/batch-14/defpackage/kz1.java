package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.Image;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.enums.Priority;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.ContentPosition;
import expo.modules.image.records.DecodeFormat;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.ImageTransition;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfThree;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkz1;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class kz1 extends hf4 {
    public volatile boolean a;

    /* JADX WARN: Code duplicated, block: B:27:0x00ae */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (r1 != r7) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.kz1 r19, expo.modules.kotlin.types.Either r20, kotlin.jvm.functions.Function1 r21, tt0 r22) {
        /*
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof dz1
            if (r2 == 0) goto L17
            r2 = r1
            dz1 r2 = (dz1) r2
            int r3 = r2.z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.z = r3
            goto L1c
        L17:
            dz1 r2 = new dz1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.y
            int r3 = r2.z
            r4 = 2
            r5 = 1
            r6 = 0
            ov0 r7 = ov0.x
            if (r3 == 0) goto L3b
            if (r3 == r5) goto L35
            if (r3 != r4) goto L2f
            tn2.C(r1)
            return r1
        L2f:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r0)
            return r6
        L35:
            kotlin.jvm.functions.Function1 r0 = r2.x
            tn2.C(r1)
            goto L98
        L3b:
            tn2.C(r1)
            jz5 r1 = iz5.a
            java.lang.Class<expo.modules.image.Image> r3 = expo.modules.image.Image.class
            r1.b(r3)
            r0.getClass()
            boolean r8 = r0.b(r5)
            if (r8 == 0) goto L5b
            r1.b(r3)
            java.lang.Object r0 = r0.a(r5)
            expo.modules.image.Image r0 = (expo.modules.image.Image) r0
            r1 = r0
            r0 = r21
            goto L9a
        L5b:
            n21 r3 = new n21
            mh r8 = r19.getAppContext()
            expo.modules.image.records.SourceMap r9 = new expo.modules.image.records.SourceMap
            java.lang.Class<java.net.URL> r10 = java.net.URL.class
            r1.b(r10)
            r1 = 0
            java.lang.Object r0 = r0.a(r1)
            java.net.URL r0 = (java.net.URL) r0
            java.lang.String r10 = r0.toString()
            r17 = 62
            r18 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r9.<init>(r10, r11, r12, r13, r15, r16, r17, r18)
            expo.modules.image.records.ImageLoadOptions r10 = new expo.modules.image.records.ImageLoadOptions
            r14 = 7
            r13 = 0
            r10.<init>(r11, r12, r13, r14, r15)
            r3.<init>(r8, r9, r10)
            r0 = r21
            r2.x = r0
            r2.z = r5
            java.lang.Object r1 = r3.x(r2)
            if (r1 != r7) goto L98
            goto Lad
        L98:
            expo.modules.image.Image r1 = (expo.modules.image.Image) r1
        L9a:
            ra1 r3 = xj1.a
            li r5 = new li
            r8 = 9
            r5.<init>(r0, r1, r6, r8)
            r2.x = r6
            r2.z = r4
            java.lang.Object r0 = qj8.F(r3, r5, r2)
            if (r0 != r7) goto Lae
        Lad:
            return r7
        Lae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz1.a(kz1, expo.modules.kotlin.types.Either, kotlin.jvm.functions.Function1, tt0):java.lang.Object");
    }

    public final void b(int i, int i2, String str) {
        str.getClass();
        if (!this.a || i <= 0 || i2 <= 0 || str.length() == 0) {
            return;
        }
        sendEvent("imageLoaded", x14.U(new Pair[]{new Pair("url", str), new Pair("width", Integer.valueOf(i)), new Pair("height", Integer.valueOf(i2))}));
    }

    /* JADX WARN: Code duplicated, block: B:321:0x0a33 */
    /* JADX WARN: Code duplicated, block: B:324:0x0a38 */
    /* JADX WARN: Code duplicated, block: B:325:0x0a39 */
    /* JADX WARN: Code duplicated, block: B:329:0x0ab1 */
    /* JADX WARN: Code duplicated, block: B:330:0x0ab4 */
    /* JADX WARN: Code duplicated, block: B:337:0x0ad4 */
    /* JADX WARN: Code duplicated, block: B:340:0x0ad9 */
    /* JADX WARN: Code duplicated, block: B:341:0x0ada */
    /* JADX WARN: Code duplicated, block: B:346:0x0b13 */
    /* JADX WARN: Code duplicated, block: B:353:0x0b31 */
    /* JADX WARN: Code duplicated, block: B:356:0x0b36 */
    /* JADX WARN: Code duplicated, block: B:357:0x0b37 */
    /* JADX WARN: Code duplicated, block: B:373:0x0b95 */
    /* JADX WARN: Code duplicated, block: B:376:0x0b9a */
    /* JADX WARN: Code duplicated, block: B:377:0x0b9b */
    /* JADX WARN: Code duplicated, block: B:388:0x0bee */
    /* JADX WARN: Code duplicated, block: B:391:0x0bf3 */
    /* JADX WARN: Code duplicated, block: B:392:0x0bf4 */
    /* JADX WARN: Code duplicated, block: B:408:0x0c52 */
    /* JADX WARN: Code duplicated, block: B:411:0x0c57 */
    /* JADX WARN: Code duplicated, block: B:412:0x0c58 */
    /* JADX WARN: Code duplicated, block: B:423:0x0cab */
    /* JADX WARN: Code duplicated, block: B:426:0x0cb0 */
    /* JADX WARN: Code duplicated, block: B:427:0x0cb1 */
    /* JADX WARN: Code duplicated, block: B:432:0x0cea */
    /* JADX WARN: Code duplicated, block: B:444:0x0d1c */
    /* JADX WARN: Code duplicated, block: B:447:0x0d21 */
    /* JADX WARN: Code duplicated, block: B:448:0x0d22 */
    /* JADX WARN: Code duplicated, block: B:459:0x0d99 */
    /* JADX WARN: Code duplicated, block: B:462:0x0d9e */
    /* JADX WARN: Code duplicated, block: B:463:0x0d9f */
    /* JADX WARN: Code duplicated, block: B:474:0x0e07 */
    /* JADX WARN: Code duplicated, block: B:477:0x0e0c */
    /* JADX WARN: Code duplicated, block: B:478:0x0e0d */
    /* JADX WARN: Code duplicated, block: B:489:0x0e60 */
    /* JADX WARN: Code duplicated, block: B:492:0x0e65 */
    /* JADX WARN: Code duplicated, block: B:493:0x0e66 */
    /* JADX WARN: Code duplicated, block: B:504:0x0eb9 */
    /* JADX WARN: Code duplicated, block: B:507:0x0ebe */
    /* JADX WARN: Code duplicated, block: B:508:0x0ebf */
    /* JADX WARN: Code duplicated, block: B:513:0x0ef8 */
    /* JADX WARN: Code duplicated, block: B:520:0x0f18 */
    /* JADX WARN: Code duplicated, block: B:523:0x0f1d */
    /* JADX WARN: Code duplicated, block: B:524:0x0f1e */
    /* JADX WARN: Code duplicated, block: B:529:0x0f57 */
    /* JADX WARN: Code duplicated, block: B:536:0x0f77 */
    /* JADX WARN: Code duplicated, block: B:539:0x0f7c */
    /* JADX WARN: Code duplicated, block: B:540:0x0f7d */
    /* JADX WARN: Code duplicated, block: B:551:0x0fd0 */
    /* JADX WARN: Code duplicated, block: B:554:0x0fd5 */
    /* JADX WARN: Code duplicated, block: B:555:0x0fd6 */
    /* JADX WARN: Code duplicated, block: B:566:0x1029 */
    /* JADX WARN: Code duplicated, block: B:569:0x102e */
    /* JADX WARN: Code duplicated, block: B:570:0x102f */
    /* JADX WARN: Code duplicated, block: B:581:0x1082 */
    /* JADX WARN: Code duplicated, block: B:584:0x1087 */
    /* JADX WARN: Code duplicated, block: B:585:0x1088 */
    /* JADX WARN: Code duplicated, block: B:590:0x10c1 */
    /* JADX WARN: Code duplicated, block: B:597:0x10e1 */
    /* JADX WARN: Code duplicated, block: B:600:0x10e6 */
    /* JADX WARN: Code duplicated, block: B:601:0x10e7 */
    /* JADX WARN: Code duplicated, block: B:606:0x111e */
    /* JADX WARN: Code duplicated, block: B:613:0x113c */
    /* JADX WARN: Code duplicated, block: B:616:0x1141 */
    /* JADX WARN: Code duplicated, block: B:617:0x1142 */
    /* JADX WARN: Code duplicated, block: B:621:0x1163 */
    /* JADX WARN: Code duplicated, block: B:622:0x116a */
    /* JADX WARN: Code duplicated, block: B:624:0x1170 */
    /* JADX WARN: Code duplicated, block: B:625:0x1177 */
    /* JADX WARN: Code duplicated, block: B:627:0x117d */
    /* JADX WARN: Code duplicated, block: B:628:0x1184 */
    /* JADX WARN: Code duplicated, block: B:630:0x118a */
    /* JADX WARN: Code duplicated, block: B:631:0x1191 */
    /* JADX WARN: Code duplicated, block: B:633:0x1197 */
    /* JADX WARN: Code duplicated, block: B:634:0x119e */
    /* JADX WARN: Code duplicated, block: B:638:0x11c7 */
    /* JADX WARN: Code duplicated, block: B:645:0x11e5 */
    /* JADX WARN: Code duplicated, block: B:648:0x11ea */
    /* JADX WARN: Code duplicated, block: B:649:0x11eb */
    /* JADX WARN: Code duplicated, block: B:653:0x120a */
    /* JADX WARN: Code duplicated, block: B:654:0x1211 */
    /* JADX WARN: Code duplicated, block: B:656:0x1217 */
    /* JADX WARN: Code duplicated, block: B:657:0x121e */
    /* JADX WARN: Code duplicated, block: B:659:0x1224 */
    /* JADX WARN: Code duplicated, block: B:660:0x122b */
    /* JADX WARN: Code duplicated, block: B:662:0x1231 */
    /* JADX WARN: Code duplicated, block: B:663:0x1238 */
    /* JADX WARN: Code duplicated, block: B:665:0x123e */
    /* JADX WARN: Code duplicated, block: B:666:0x1245 */
    /* JADX WARN: Code duplicated, block: B:670:0x126e */
    /* JADX WARN: Code duplicated, block: B:677:0x128c */
    /* JADX WARN: Code duplicated, block: B:680:0x1291 */
    /* JADX WARN: Code duplicated, block: B:681:0x1292 */
    /* JADX WARN: Code duplicated, block: B:685:0x12b2 */
    /* JADX WARN: Code duplicated, block: B:686:0x12b9 */
    /* JADX WARN: Code duplicated, block: B:688:0x12bf */
    /* JADX WARN: Code duplicated, block: B:689:0x12c6 */
    /* JADX WARN: Code duplicated, block: B:691:0x12cc */
    /* JADX WARN: Code duplicated, block: B:692:0x12d3 */
    /* JADX WARN: Code duplicated, block: B:694:0x12d9 */
    /* JADX WARN: Code duplicated, block: B:695:0x12e0 */
    /* JADX WARN: Code duplicated, block: B:697:0x12e6 */
    /* JADX WARN: Code duplicated, block: B:698:0x12ed */
    /* JADX WARN: Code duplicated, block: B:702:0x1316 */
    /* JADX WARN: Code duplicated, block: B:709:0x1334 */
    /* JADX WARN: Code duplicated, block: B:712:0x1339 */
    /* JADX WARN: Code duplicated, block: B:713:0x133a */
    /* JADX WARN: Code duplicated, block: B:717:0x1359 */
    /* JADX WARN: Code duplicated, block: B:718:0x1360 */
    /* JADX WARN: Code duplicated, block: B:720:0x1366 */
    /* JADX WARN: Code duplicated, block: B:721:0x136d */
    /* JADX WARN: Code duplicated, block: B:723:0x1373 */
    /* JADX WARN: Code duplicated, block: B:724:0x137a */
    /* JADX WARN: Code duplicated, block: B:726:0x1380 */
    /* JADX WARN: Code duplicated, block: B:727:0x1387 */
    /* JADX WARN: Code duplicated, block: B:729:0x138d */
    /* JADX WARN: Code duplicated, block: B:730:0x1394 */
    /* JADX WARN: Code duplicated, block: B:734:0x13bd */
    /* JADX WARN: Code duplicated, block: B:741:0x13db */
    /* JADX WARN: Code duplicated, block: B:744:0x13e0 */
    /* JADX WARN: Code duplicated, block: B:745:0x13e1 */
    /* JADX WARN: Code duplicated, block: B:749:0x1400 */
    /* JADX WARN: Code duplicated, block: B:750:0x1407 */
    /* JADX WARN: Code duplicated, block: B:752:0x140d */
    /* JADX WARN: Code duplicated, block: B:753:0x1414 */
    /* JADX WARN: Code duplicated, block: B:755:0x141a */
    /* JADX WARN: Code duplicated, block: B:756:0x1421 */
    /* JADX WARN: Code duplicated, block: B:758:0x1427 */
    /* JADX WARN: Code duplicated, block: B:759:0x142e */
    /* JADX WARN: Code duplicated, block: B:761:0x1434 */
    /* JADX WARN: Code duplicated, block: B:762:0x143b */
    /* JADX WARN: Code duplicated, block: B:771:0x0c91 */
    /* JADX WARN: Code duplicated, block: B:775:0x0bd4 */
    /* JADX WARN: Code duplicated, block: B:789:0x0e9f */
    /* JADX WARN: Code duplicated, block: B:794:0x1068 */
    /* JADX WARN: Code duplicated, block: B:800:0x0ded */
    /* JADX WARN: Code duplicated, block: B:816:0x0fb6 */
    /* JADX WARN: Code duplicated, block: B:818:0x0c2d */
    /* JADX WARN: Code duplicated, block: B:822:0x0b70 */
    /* JADX WARN: Code duplicated, block: B:834:0x0d6d */
    /* JADX WARN: Code duplicated, block: B:844:0x0e46 */
    /* JADX WARN: Code duplicated, block: B:864:0x100f */
    public final mf4 definition() {
        Throwable th;
        Class cls;
        Object objF;
        kd kdVar;
        Object objF2;
        kd kdVar2;
        Object objF3;
        kd kdVar3;
        Object objF4;
        Object objF5;
        kd kdVar4;
        Object objF6;
        Object objF7;
        kd kdVar5;
        Object objF8;
        kd kdVar6;
        Class cls2;
        tw j30Var;
        tw j30Var2;
        Object objF9;
        im imVar;
        Object objF10;
        Object objF11;
        Throwable th2;
        Class cls3;
        Class cls4;
        Class cls5;
        Class cls6;
        lf4 lf4Var;
        Object objF12;
        lh7 lh7VarG;
        Class cls7;
        kd kdVar7;
        Class cls8;
        Object objF13;
        lh7 lh7VarG2;
        kd kdVar8;
        kd kdVar9;
        Throwable th3;
        Class cls9;
        Object objF14;
        lh7 lh7VarG3;
        kd kdVar10;
        Object objF15;
        lh7 lh7VarG4;
        kd kdVar11;
        Throwable th4;
        Class cls10;
        Object objF16;
        lh7 lh7VarG5;
        kd kdVar12;
        Object objF17;
        lh7 lh7VarG6;
        kd kdVar13;
        kd kdVar14;
        Object objF18;
        lh7 lh7VarG7;
        kd kdVar15;
        Object objF19;
        lh7 lh7VarG8;
        kd kdVar16;
        Object objF20;
        lh7 lh7VarG9;
        kd kdVar17;
        Object objF21;
        lh7 lh7VarG10;
        kd kdVar18;
        kd kdVar19;
        kd kdVar20;
        Object objF22;
        lh7 lh7VarG11;
        kd kdVar21;
        Object objF23;
        lh7 lh7VarG12;
        kd kdVar22;
        Object objF24;
        lh7 lh7VarG13;
        kd kdVar23;
        kd kdVar24;
        kd[] kdVarArr;
        hz1 hz1Var;
        tw imVar2;
        kd kdVar25;
        kd[] kdVarArr2;
        hz1 hz1Var2;
        tw imVar3;
        kd kdVar26;
        kd[] kdVarArr3;
        hz1 hz1Var3;
        tw imVar4;
        kd kdVar27;
        kd[] kdVarArr4;
        hz1 hz1Var4;
        tw imVar5;
        kd kdVar28;
        kd[] kdVarArr5;
        hz1 hz1Var5;
        tw imVar6;
        Object objF25;
        lh7 lh7VarG14;
        Object objF26;
        lh7 lh7VarG15;
        Object objF27;
        lh7 lh7VarG16;
        Object objF28;
        lh7 lh7VarG17;
        Object objF29;
        lh7 lh7VarG18;
        Object objF30;
        lh7 lh7VarG19;
        Object objF31;
        lh7 lh7VarG20;
        Object objF32;
        lh7 lh7VarG21;
        Throwable th5;
        Class cls11;
        Object objF33;
        lh7 lh7VarG22;
        hz4[] hz4VarArr;
        Object objF34;
        lh7 lh7VarG23;
        Object objF35;
        Object objF36;
        Object objF37;
        Class<Bitmap> cls12 = Bitmap.class;
        Class<EitherOfThree> cls13 = EitherOfThree.class;
        xq7.f("[ExpoModulesCore] ".concat(kz1.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var2 = new lf4(this);
            lf4Var2.k("ExpoImage");
            lf4Var2.b(new String[]{"imageLoaded"});
            lf4Var2.c("imageLoaded", new az1(this, 0));
            lf4Var2.d("imageLoaded", new az1(this, 1));
            LinkedHashMap linkedHashMapO = lf4Var2.o();
            fv1 fv1Var = fv1.x;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new az1(this, 2)));
            LinkedHashMap linkedHashMapO2 = lf4Var2.o();
            fv1 fv1Var2 = fv1.y;
            linkedHashMapO2.put(fv1Var2, new fz(fv1Var2, new az1(this, 3)));
            LinkedHashMap linkedHashMapO3 = lf4Var2.o();
            fv1 fv1Var3 = fv1.A;
            linkedHashMapO3.put(fv1Var3, new fz(fv1Var3, new tu7(23)));
            LinkedHashMap linkedHashMapO4 = lf4Var2.o();
            fv1 fv1Var4 = fv1.z;
            linkedHashMapO4.put(fv1Var4, new fz(fv1Var4, new tu7(24)));
            ih7 ih7VarH = lf4Var2.h();
            Map map = od.a;
            kd kdVar29 = (kd) od.a().get(new Pair(iz5.a(List.class), Boolean.FALSE));
            if (kdVar29 != null) {
                cls = String.class;
                kdVar = kdVar29;
            } else {
                try {
                    cls = String.class;
                    try {
                        objF = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(kz4.i))), vy1.G);
                    } catch (Throwable th6) {
                        th = th6;
                        objF = tn2.f(th);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    cls = String.class;
                }
                if (a56.b(objF)) {
                    objF = null;
                }
                lh7 lh7VarG24 = (lh7) objF;
                if (lh7VarG24 == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG24 = x78.G(iz5.e(List.class, ek8.s(iz5.d(cls))));
                }
                kdVar = new kd(lh7VarG24, ih7VarH);
            }
            Map map2 = od.a;
            kd kdVar30 = (kd) od.a().get(new Pair(iz5.a(CachePolicy.class), Boolean.FALSE));
            if (kdVar30 != null) {
                kdVar2 = kdVar30;
            } else {
                try {
                    objF2 = new lh7(q40.H(kz4.a(CachePolicy.class, false, null)), vy1.H);
                } catch (Throwable th8) {
                    objF2 = tn2.f(th8);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG25 = (lh7) objF2;
                if (lh7VarG25 == null) {
                    lh7VarG25 = x78.G(iz5.d(CachePolicy.class));
                }
                kdVar2 = new kd(lh7VarG25, ih7VarH);
            }
            Map map3 = od.a;
            kd kdVar31 = (kd) od.a().get(new Pair(iz5.a(Map.class), Boolean.TRUE));
            if (kdVar31 == null) {
                try {
                    fz4 fz4Var = kz4.i;
                    objF37 = new lh7(q40.H(kz4.b(Map.class, true, Arrays.asList(fz4Var, fz4Var))), vy1.I);
                } catch (Throwable th9) {
                    objF37 = tn2.f(th9);
                }
                if (a56.b(objF37)) {
                    objF37 = null;
                }
                lh7 lh7VarG26 = (lh7) objF37;
                if (lh7VarG26 == null) {
                    lk3 lk3Var2 = lk3.c;
                    lh7VarG26 = x78.G(iz5.c(Map.class, ek8.s(iz5.d(cls)), ek8.s(iz5.d(cls))));
                }
                kdVar31 = new kd(lh7VarG26, ih7VarH);
            }
            lf4Var2.f().put("prefetch", new im("prefetch", new kd[]{kdVar, kdVar2, kdVar31}, new yy1(this, 2), 0));
            em emVarA = lf4Var2.a("writeToCacheAsync");
            String strB = emVarA.b();
            ih7 ih7VarA = emVarA.a();
            Map map4 = od.a;
            kd kdVar32 = (kd) od.a().get(new Pair(iz5.a(Either.class), Boolean.FALSE));
            if (kdVar32 != null) {
                kdVar3 = kdVar32;
            } else {
                try {
                    objF3 = new lh7(q40.H(kz4.b(Either.class, false, Arrays.asList(kz4.a(URL.class, false, null), kz4.a(Image.class, false, null)))), vy1.M);
                } catch (Throwable th10) {
                    objF3 = tn2.f(th10);
                }
                if (a56.b(objF3)) {
                    objF3 = null;
                }
                lh7 lh7VarG27 = (lh7) objF3;
                if (lh7VarG27 == null) {
                    lk3 lk3Var3 = lk3.c;
                    lh7VarG27 = x78.G(iz5.f(Either.class, ek8.s(iz5.d(URL.class)), ek8.s(iz5.d(Image.class))));
                }
                kdVar3 = new kd(lh7VarG27, ih7VarA);
            }
            Map map5 = od.a;
            kd kdVar33 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.FALSE));
            if (kdVar33 == null) {
                try {
                    objF4 = new lh7(q40.H(kz4.i), vy1.N);
                } catch (Throwable th11) {
                    objF4 = tn2.f(th11);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG28 = (lh7) objF4;
                if (lh7VarG28 == null) {
                    lh7VarG28 = x78.G(iz5.d(cls));
                }
                kdVar33 = new kd(lh7VarG28, ih7VarA);
            }
            emVarA.c(new f47(strB, new kd[]{kdVar3, kdVar33}, new gz1(null, this)));
            em emVarA2 = lf4Var2.a("loadAsync");
            String strB2 = emVarA2.b();
            ih7 ih7VarA2 = emVarA2.a();
            Map map6 = od.a;
            kd kdVar34 = (kd) od.a().get(new Pair(iz5.a(SourceMap.class), Boolean.FALSE));
            if (kdVar34 != null) {
                kdVar4 = kdVar34;
            } else {
                try {
                    objF5 = new lh7(q40.H(kz4.a(SourceMap.class, false, ft6.a)), vy1.O);
                } catch (Throwable th12) {
                    objF5 = tn2.f(th12);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG29 = (lh7) objF5;
                if (lh7VarG29 == null) {
                    lh7VarG29 = x78.G(iz5.d(SourceMap.class));
                }
                kdVar4 = new kd(lh7VarG29, ih7VarA2);
            }
            Map map7 = od.a;
            kd kdVar35 = (kd) od.a().get(new Pair(iz5.a(ImageLoadOptions.class), Boolean.TRUE));
            if (kdVar35 == null) {
                try {
                    objF6 = new lh7(q40.H(kz4.a(ImageLoadOptions.class, true, g03.a)), vy1.P);
                } catch (Throwable th13) {
                    objF6 = tn2.f(th13);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG30 = (lh7) objF6;
                if (lh7VarG30 == null) {
                    lh7VarG30 = x78.G(iz5.b(ImageLoadOptions.class));
                }
                kdVar35 = new kd(lh7VarG30, ih7VarA2);
            }
            emVarA2.c(new f47(strB2, new kd[]{kdVar4, kdVar35}, new jj0(1, null, this)));
            em emVarA3 = lf4Var2.a("generateBlurhashAsync");
            String strB3 = emVarA3.b();
            ih7 ih7VarA3 = emVarA3.a();
            Map map8 = od.a;
            kd kdVar36 = (kd) od.a().get(new Pair(iz5.a(Either.class), Boolean.FALSE));
            if (kdVar36 != null) {
                kdVar5 = kdVar36;
            } else {
                try {
                    objF7 = new lh7(q40.H(kz4.b(Either.class, false, Arrays.asList(kz4.a(URL.class, false, null), kz4.a(Image.class, false, null)))), vy1.Q);
                } catch (Throwable th14) {
                    objF7 = tn2.f(th14);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG31 = (lh7) objF7;
                if (lh7VarG31 == null) {
                    lk3 lk3Var4 = lk3.c;
                    lh7VarG31 = x78.G(iz5.f(Either.class, ek8.s(iz5.d(URL.class)), ek8.s(iz5.d(Image.class))));
                }
                kdVar5 = new kd(lh7VarG31, ih7VarA3);
            }
            Map map9 = od.a;
            kd kdVar37 = (kd) od.a().get(new Pair(iz5.a(Pair.class), Boolean.FALSE));
            Class cls14 = Integer.TYPE;
            if (kdVar37 == null) {
                try {
                    fz4 fz4Var2 = kz4.a;
                    objF36 = new lh7(q40.H(kz4.b(Pair.class, false, Arrays.asList(fz4Var2, fz4Var2))), vy1.R);
                } catch (Throwable th15) {
                    objF36 = tn2.f(th15);
                }
                if (a56.b(objF36)) {
                    objF36 = null;
                }
                lh7 lh7VarG32 = (lh7) objF36;
                if (lh7VarG32 == null) {
                    lk3 lk3Var5 = lk3.c;
                    lh7VarG32 = x78.G(iz5.f(Pair.class, ek8.s(iz5.d(cls14)), ek8.s(iz5.d(cls14))));
                }
                kdVar37 = new kd(lh7VarG32, ih7VarA3);
            }
            emVarA3.c(new f47(strB3, new kd[]{kdVar5, kdVar37}, new fz1(null, this, 2)));
            em emVarA4 = lf4Var2.a("generateThumbhashAsync");
            String strB4 = emVarA4.b();
            ih7 ih7VarA4 = emVarA4.a();
            Map map10 = od.a;
            kd kdVar38 = (kd) od.a().get(new Pair(iz5.a(Either.class), Boolean.FALSE));
            if (kdVar38 == null) {
                try {
                    objF35 = new lh7(q40.H(kz4.b(Either.class, false, Arrays.asList(kz4.a(URL.class, false, null), kz4.a(Image.class, false, null)))), vy1.K);
                } catch (Throwable th16) {
                    objF35 = tn2.f(th16);
                }
                if (a56.b(objF35)) {
                    objF35 = null;
                }
                lh7 lh7VarG33 = (lh7) objF35;
                if (lh7VarG33 == null) {
                    lk3 lk3Var6 = lk3.c;
                    lh7VarG33 = x78.G(iz5.f(Either.class, ek8.s(iz5.d(URL.class)), ek8.s(iz5.d(Image.class))));
                }
                kdVar38 = new kd(lh7VarG33, ih7VarA4);
            }
            emVarA4.c(new f47(strB4, new kd[]{kdVar38}, new fz1(null, this, 0)));
            nh3 nh3VarA = iz5.a(Image.class);
            hf4 hf4VarP = lf4Var2.p();
            if (hf4VarP == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext = hf4VarP.getAppContext();
            String simpleName = yh7.q(nh3VarA).getSimpleName();
            Map map11 = od.a;
            kd kdVar39 = (kd) od.a().get(new Pair(iz5.a(Image.class), Boolean.FALSE));
            if (kdVar39 != null) {
                kdVar6 = kdVar39;
            } else {
                try {
                    objF8 = new lh7(q40.H(kz4.a(Image.class, false, null)), vy1.J);
                } catch (Throwable th17) {
                    objF8 = tn2.f(th17);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG34 = (lh7) objF8;
                if (lh7VarG34 == null) {
                    lh7VarG34 = x78.G(iz5.d(Image.class));
                }
                kdVar6 = new kd(lh7VarG34, null);
            }
            ih0 ih0Var = new ih0(appContext, simpleName, nh3VarA, kdVar6, lf4Var2.h());
            qd5 qd5Var = new qd5(ih0Var.m().a(), "width");
            kd[] kdVarArr6 = {new kd(qd5Var.c())};
            h56 h56Var = (h56) j56.a().get(Integer.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Integer.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Integer.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                j56.a().put(Integer.class, h56Var2);
                h56Var = h56Var2;
            }
            u47 u47Var = new u47("get", kdVarArr6, h56Var, new hz1(0));
            u47Var.f(qd5Var.c());
            u47Var.e();
            qd5Var.a(u47Var);
            ih0Var.i().put("width", qd5Var);
            qd5 qd5Var2 = new qd5(ih0Var.m().a(), "height");
            kd[] kdVarArr7 = {new kd(qd5Var2.c())};
            h56 h56Var3 = (h56) j56.a().get(Integer.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Integer.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Integer.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                j56.a().put(Integer.class, h56Var4);
                h56Var3 = h56Var4;
            }
            u47 u47Var2 = new u47("get", kdVarArr7, h56Var3, new hz1(1));
            u47Var2.f(qd5Var2.c());
            u47Var2.e();
            qd5Var2.a(u47Var2);
            ih0Var.i().put("height", qd5Var2);
            qd5 qd5Var3 = new qd5(ih0Var.m().a(), "scale");
            kd[] kdVarArr8 = {new kd(qd5Var3.c())};
            h56 h56Var5 = (h56) j56.a().get(Float.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(Float.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(Float.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                j56.a().put(Float.class, h56Var6);
                h56Var5 = h56Var6;
            }
            u47 u47Var3 = new u47("get", kdVarArr8, h56Var5, new ez1(this, 3));
            u47Var3.f(qd5Var3.c());
            u47Var3.e();
            qd5Var3.a(u47Var3);
            ih0Var.i().put("scale", qd5Var3);
            qd5 qd5Var4 = new qd5(ih0Var.m().a(), "isAnimated");
            kd[] kdVarArr9 = {new kd(qd5Var4.c())};
            h56 h56Var7 = (h56) j56.a().get(Boolean.class);
            if (h56Var7 == null) {
                x93 x93VarS4 = un2.s(Boolean.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(Boolean.class, null);
                }
                h56 h56Var8 = new h56(x93VarS4);
                j56.a().put(Boolean.class, h56Var8);
                h56Var7 = h56Var8;
            }
            u47 u47Var4 = new u47("get", kdVarArr9, h56Var7, new hz1(2));
            u47Var4.f(qd5Var4.c());
            u47Var4.e();
            qd5Var4.a(u47Var4);
            ih0Var.i().put("isAnimated", qd5Var4);
            pd5 pd5Var = new pd5("mediaType");
            kd[] kdVarArr10 = new kd[0];
            h56 h56Var9 = (h56) j56.a().get(Object.class);
            if (h56Var9 == null) {
                x93 x93VarS5 = un2.s(Object.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(Object.class, null);
                }
                h56 h56Var10 = new h56(x93VarS5);
                j56.a().put(Object.class, h56Var10);
                h56Var9 = h56Var10;
            }
            pd5Var.a(new u47("get", kdVarArr10, h56Var9, new hz1(3)));
            ih0Var.i().put("mediaType", pd5Var);
            lf4Var2.n().add(ih0Var.l());
            im imVar7 = new im("clearMemoryCache", new kd[0], new ez1(this, 2), 1);
            lf4Var2.f().put("clearMemoryCache", imVar7);
            imVar7.g();
            kd[] kdVarArr11 = new kd[0];
            ez1 ez1Var = new ez1(this, 0);
            boolean zD = t73.d(Boolean.class, cls14);
            Class cls15 = Float.TYPE;
            Class cls16 = Double.TYPE;
            Class cls17 = Boolean.TYPE;
            if (zD) {
                j30Var2 = new j30("clearDiskCache", kdVarArr11, ez1Var, 3);
                j30Var = j30Var2;
                cls2 = cls;
            } else if (t73.d(Boolean.class, cls17)) {
                j30Var2 = new j30("clearDiskCache", kdVarArr11, ez1Var, 0);
                j30Var = j30Var2;
                cls2 = cls;
            } else if (t73.d(Boolean.class, cls16)) {
                j30Var2 = new j30("clearDiskCache", kdVarArr11, ez1Var, 1);
                j30Var = j30Var2;
                cls2 = cls;
            } else if (t73.d(Boolean.class, cls15)) {
                j30Var2 = new j30("clearDiskCache", kdVarArr11, ez1Var, 2);
                j30Var = j30Var2;
                cls2 = cls;
            } else {
                cls2 = cls;
                j30Var = t73.d(Boolean.class, cls2) ? new j30("clearDiskCache", kdVarArr11, ez1Var, 4) : new im("clearDiskCache", kdVarArr11, ez1Var, 1);
            }
            lf4Var2.f().put("clearDiskCache", j30Var);
            if (t73.d(cls2, cd5.class)) {
                imVar = new im("getCachePathAsync", new kd[0], new yy1(this, 1), 0);
            } else {
                ih7 ih7VarH2 = lf4Var2.h();
                Map map12 = od.a;
                kd kdVar40 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                if (kdVar40 == null) {
                    try {
                        objF9 = new lh7(q40.H(kz4.i), vy1.F);
                    } catch (Throwable th18) {
                        objF9 = tn2.f(th18);
                    }
                    if (a56.b(objF9)) {
                        objF9 = null;
                    }
                    lh7 lh7VarG35 = (lh7) objF9;
                    if (lh7VarG35 == null) {
                        lh7VarG35 = x78.G(iz5.d(cls2));
                    }
                    kdVar40 = new kd(lh7VarG35, ih7VarH2);
                }
                imVar = new im("getCachePathAsync", new kd[]{kdVar40}, new ez1(this, 1), 1);
            }
            lf4Var2.f().put("getCachePathAsync", imVar);
            em emVarA5 = lf4Var2.a("readFromCacheAsync");
            String strB5 = emVarA5.b();
            ih7 ih7VarA5 = emVarA5.a();
            Map map13 = od.a;
            kd kdVar41 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar41 == null) {
                try {
                    objF10 = new lh7(q40.H(kz4.i), vy1.L);
                } catch (Throwable th19) {
                    objF10 = tn2.f(th19);
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7 lh7VarG36 = (lh7) objF10;
                if (lh7VarG36 == null) {
                    lh7VarG36 = x78.G(iz5.d(cls2));
                }
                kdVar41 = new kd(lh7VarG36, ih7VarA5);
            }
            emVarA5.c(new f47(strB5, new kd[]{kdVar41}, new fz1(null, this, 1)));
            nh3 nh3VarA2 = iz5.a(ExpoImageViewWrapper.class);
            try {
                objF11 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.S);
            } catch (Throwable th20) {
                objF11 = tn2.f(th20);
            }
            if (a56.b(objF11)) {
                objF11 = null;
            }
            lh7 lh7VarG37 = (lh7) objF11;
            if (lh7VarG37 == null) {
                lh7VarG37 = x78.G(iz5.d(ExpoImageViewWrapper.class));
            }
            aq1 aq1Var = new aq1(nh3VarA2, lh7VarG37, lf4Var2.h());
            ua1.b(aq1Var);
            aq1Var.h = new jm4(7, new String[]{"onLoadStart", "onProgress", "onError", "onLoad", "onDisplay"});
            yy1 yy1Var = new yy1(this, 0);
            Map map14 = od.a;
            kd kdVar42 = (kd) od.a().get(new Pair(iz5.a(cls13), Boolean.TRUE));
            if (kdVar42 != null) {
                lf4Var = lf4Var2;
                cls3 = Integer.class;
                cls6 = List.class;
            } else {
                try {
                    cls6 = List.class;
                    try {
                        ez4 ez4VarB = kz4.b(cls6, false, Arrays.asList(kz4.a(SourceMap.class, false, ft6.a)));
                        cls7 = Drawable.class;
                        cls3 = Integer.class;
                        try {
                            cls4 = SharedRef.class;
                            cls5 = cls7;
                            try {
                                ez4 ez4VarB2 = kz4.b(cls4, false, Arrays.asList(kz4.a(cls7, false, null)));
                                lf4Var = lf4Var2;
                                try {
                                    cls13 = cls13;
                                    try {
                                        cls12 = cls12;
                                        try {
                                            objF12 = new lh7(q40.H(kz4.b(cls13, true, Arrays.asList(ez4VarB, ez4VarB2, kz4.b(cls4, false, Arrays.asList(kz4.a(cls12, false, null)))))), iz1.D);
                                        } catch (Throwable th21) {
                                            th2 = th21;
                                            objF12 = tn2.f(th2);
                                        }
                                    } catch (Throwable th22) {
                                        th2 = th22;
                                        cls12 = cls12;
                                        objF12 = tn2.f(th2);
                                        if (a56.b(objF12)) {
                                            objF12 = null;
                                        }
                                        lh7VarG = (lh7) objF12;
                                        if (lh7VarG != null) {
                                            lk3 lk3Var7 = lk3.c;
                                            lk3[] lk3VarArr = {ek8.s(iz5.e(cls6, ek8.s(iz5.d(SourceMap.class)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls5)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls12))))};
                                            jz5 jz5Var = iz5.a;
                                            lh7VarG = x78.G(jz5Var.j(jz5Var.b(cls13), zk.x0(lk3VarArr), true));
                                        }
                                        kdVar42 = new kd(lh7VarG, null);
                                        aq1Var.g().put("source", new zo0("source", kdVar42, yy1Var));
                                        d1 d1Var = d1.a0;
                                        Map map15 = od.a;
                                        kdVar7 = (kd) od.a().get(new Pair(iz5.a(ContentFit.class), Boolean.TRUE));
                                        if (kdVar7 != null) {
                                            cls8 = ContentFit.class;
                                        } else {
                                            cls8 = ContentFit.class;
                                            try {
                                                objF13 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.E);
                                            } catch (Throwable th23) {
                                                objF13 = tn2.f(th23);
                                            }
                                            if (a56.b(objF13)) {
                                                objF13 = null;
                                            }
                                            lh7VarG2 = (lh7) objF13;
                                            if (lh7VarG2 != null) {
                                                lh7VarG2 = x78.G(iz5.b(cls8));
                                            }
                                            kdVar7 = new kd(lh7VarG2, null);
                                        }
                                        aq1Var.g().put("contentFit", new zo0("contentFit", kdVar7, d1Var));
                                        d1 d1Var2 = d1.b0;
                                        Map map16 = od.a;
                                        kdVar8 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
                                        if (kdVar8 == null) {
                                            try {
                                                objF34 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.F);
                                            } catch (Throwable th24) {
                                                objF34 = tn2.f(th24);
                                            }
                                            if (a56.b(objF34)) {
                                                objF34 = null;
                                            }
                                            lh7VarG23 = (lh7) objF34;
                                            if (lh7VarG23 != null) {
                                                lh7VarG23 = x78.G(iz5.b(cls8));
                                            }
                                            kdVar8 = new kd(lh7VarG23, null);
                                        }
                                        aq1Var.g().put("placeholderContentFit", new zo0("placeholderContentFit", kdVar8, d1Var2));
                                        zy1 zy1Var = zy1.y;
                                        Map map17 = od.a;
                                        kdVar9 = (kd) od.a().get(new Pair(iz5.a(ContentPosition.class), Boolean.TRUE));
                                        if (kdVar9 == null) {
                                            try {
                                                cls9 = ContentPosition.class;
                                                try {
                                                    objF14 = new lh7(q40.H(kz4.a(cls9, true, zs0.a)), iz1.G);
                                                } catch (Throwable th25) {
                                                    th3 = th25;
                                                    objF14 = tn2.f(th3);
                                                }
                                            } catch (Throwable th26) {
                                                th3 = th26;
                                                cls9 = ContentPosition.class;
                                            }
                                            if (a56.b(objF14)) {
                                                objF14 = null;
                                            }
                                            lh7VarG3 = (lh7) objF14;
                                            if (lh7VarG3 != null) {
                                                lh7VarG3 = x78.G(iz5.b(cls9));
                                            }
                                            kdVar9 = new kd(lh7VarG3, null);
                                        }
                                        aq1Var.g().put("contentPosition", new zo0("contentPosition", kdVar9, zy1Var));
                                        zy1 zy1Var2 = zy1.z;
                                        Map map18 = od.a;
                                        kdVar10 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
                                        if (kdVar10 == null) {
                                            try {
                                                objF15 = new lh7(q40.H(kz4.b), iz1.H);
                                            } catch (Throwable th27) {
                                                objF15 = tn2.f(th27);
                                            }
                                            if (a56.b(objF15)) {
                                                objF15 = null;
                                            }
                                            lh7VarG4 = (lh7) objF15;
                                            if (lh7VarG4 != null) {
                                                lh7VarG4 = x78.G(iz5.b(cls3));
                                            }
                                            kdVar10 = new kd(lh7VarG4, null);
                                        }
                                        aq1Var.g().put("blurRadius", new zo0("blurRadius", kdVar10, zy1Var2));
                                        zy1 zy1Var3 = zy1.A;
                                        Map map19 = od.a;
                                        kdVar11 = (kd) od.a().get(new Pair(iz5.a(ImageTransition.class), Boolean.TRUE));
                                        if (kdVar11 == null) {
                                            try {
                                                cls10 = ImageTransition.class;
                                                try {
                                                    objF16 = new lh7(q40.H(kz4.a(cls10, true, o23.a)), iz1.I);
                                                } catch (Throwable th28) {
                                                    th4 = th28;
                                                    objF16 = tn2.f(th4);
                                                }
                                            } catch (Throwable th29) {
                                                th4 = th29;
                                                cls10 = ImageTransition.class;
                                            }
                                            if (a56.b(objF16)) {
                                                objF16 = null;
                                            }
                                            lh7VarG5 = (lh7) objF16;
                                            if (lh7VarG5 != null) {
                                                lh7VarG5 = x78.G(iz5.b(cls10));
                                            }
                                            kdVar11 = new kd(lh7VarG5, null);
                                        }
                                        aq1Var.g().put("transition", new zo0("transition", kdVar11, zy1Var3));
                                        zy1 zy1Var4 = zy1.B;
                                        Map map20 = od.a;
                                        kdVar12 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
                                        if (kdVar12 == null) {
                                            try {
                                                objF17 = new lh7(q40.H(kz4.b), iz1.J);
                                            } catch (Throwable th30) {
                                                objF17 = tn2.f(th30);
                                            }
                                            if (a56.b(objF17)) {
                                                objF17 = null;
                                            }
                                            lh7VarG6 = (lh7) objF17;
                                            if (lh7VarG6 != null) {
                                                lh7VarG6 = x78.G(iz5.b(cls3));
                                            }
                                            kdVar12 = new kd(lh7VarG6, null);
                                        }
                                        aq1Var.g().put("tintColor", new zo0("tintColor", kdVar12, zy1Var4));
                                        zy1 zy1Var5 = zy1.C;
                                        Map map21 = od.a;
                                        kdVar13 = (kd) od.a().get(new Pair(iz5.a(Map.class), Boolean.TRUE));
                                        if (kdVar13 == null) {
                                            try {
                                                fz4 fz4Var3 = kz4.i;
                                                hz4VarArr = new hz4[]{fz4Var3, fz4Var3};
                                                cls11 = Map.class;
                                                try {
                                                    objF33 = new lh7(q40.H(kz4.b(cls11, true, Arrays.asList(hz4VarArr))), iz1.K);
                                                } catch (Throwable th31) {
                                                    th5 = th31;
                                                    objF33 = tn2.f(th5);
                                                }
                                            } catch (Throwable th32) {
                                                th5 = th32;
                                                cls11 = Map.class;
                                            }
                                            if (a56.b(objF33)) {
                                                objF33 = null;
                                            }
                                            lh7VarG22 = (lh7) objF33;
                                            if (lh7VarG22 != null) {
                                                lk3 lk3Var8 = lk3.c;
                                                lh7VarG22 = x78.G(iz5.c(cls11, ek8.s(iz5.d(cls2)), ek8.s(iz5.d(cls2))));
                                            }
                                            kdVar13 = new kd(lh7VarG22, null);
                                        }
                                        aq1Var.g().put("svgVariables", new zo0("svgVariables", kdVar13, zy1Var5));
                                        zy1 zy1Var6 = zy1.D;
                                        Map map22 = od.a;
                                        kdVar14 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.TRUE));
                                        if (kdVar14 == null) {
                                            try {
                                                objF18 = new lh7(q40.H(kz4.b(cls6, true, Arrays.asList(kz4.a(SourceMap.class, false, ft6.a)))), iz1.L);
                                            } catch (Throwable th33) {
                                                objF18 = tn2.f(th33);
                                            }
                                            if (a56.b(objF18)) {
                                                objF18 = null;
                                            }
                                            lh7VarG7 = (lh7) objF18;
                                            if (lh7VarG7 != null) {
                                                lk3 lk3Var9 = lk3.c;
                                                lk3 lk3VarS = ek8.s(iz5.d(SourceMap.class));
                                                jz5 jz5Var2 = iz5.a;
                                                lh7VarG7 = x78.G(jz5Var2.j(jz5Var2.b(cls6), Collections.singletonList(lk3VarS), true));
                                            }
                                            kdVar14 = new kd(lh7VarG7, null);
                                        }
                                        aq1Var.g().put("placeholder", new zo0("placeholder", kdVar14, zy1Var6));
                                        d1 d1Var3 = d1.R;
                                        Map map23 = od.a;
                                        kdVar15 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                        if (kdVar15 == null) {
                                            try {
                                                objF19 = new lh7(q40.H(kz4.l), vy1.Y);
                                            } catch (Throwable th34) {
                                                objF19 = tn2.f(th34);
                                            }
                                            if (a56.b(objF19)) {
                                                objF19 = null;
                                            }
                                            lh7VarG8 = (lh7) objF19;
                                            if (lh7VarG8 != null) {
                                                lh7VarG8 = x78.G(iz5.b(Boolean.class));
                                            }
                                            kdVar15 = new kd(lh7VarG8, null);
                                        }
                                        aq1Var.g().put("accessible", new zo0("accessible", kdVar15, d1Var3));
                                        d1 d1Var4 = d1.S;
                                        Map map24 = od.a;
                                        kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
                                        if (kdVar16 == null) {
                                            try {
                                                objF20 = new lh7(q40.H(kz4.j), vy1.Z);
                                            } catch (Throwable th35) {
                                                objF20 = tn2.f(th35);
                                            }
                                            if (a56.b(objF20)) {
                                                objF20 = null;
                                            }
                                            lh7VarG9 = (lh7) objF20;
                                            if (lh7VarG9 != null) {
                                                lh7VarG9 = x78.G(iz5.b(cls2));
                                            }
                                            kdVar16 = new kd(lh7VarG9, null);
                                        }
                                        aq1Var.g().put("accessibilityLabel", new zo0("accessibilityLabel", kdVar16, d1Var4));
                                        d1 d1Var5 = d1.T;
                                        Map map25 = od.a;
                                        kdVar17 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                        if (kdVar17 == null) {
                                            try {
                                                objF21 = new lh7(q40.H(kz4.l), vy1.a0);
                                            } catch (Throwable th36) {
                                                objF21 = tn2.f(th36);
                                            }
                                            if (a56.b(objF21)) {
                                                objF21 = null;
                                            }
                                            lh7VarG10 = (lh7) objF21;
                                            if (lh7VarG10 != null) {
                                                lh7VarG10 = x78.G(iz5.b(Boolean.class));
                                            }
                                            kdVar17 = new kd(lh7VarG10, null);
                                        }
                                        aq1Var.g().put("focusable", new zo0("focusable", kdVar17, d1Var5));
                                        d1 d1Var6 = d1.U;
                                        Map map26 = od.a;
                                        kdVar18 = (kd) od.a().get(new Pair(iz5.a(Priority.class), Boolean.TRUE));
                                        if (kdVar18 == null) {
                                            try {
                                                objF32 = new lh7(q40.H(kz4.a(Priority.class, true, null)), vy1.b0);
                                            } catch (Throwable th37) {
                                                objF32 = tn2.f(th37);
                                            }
                                            if (a56.b(objF32)) {
                                                objF32 = null;
                                            }
                                            lh7VarG21 = (lh7) objF32;
                                            if (lh7VarG21 != null) {
                                                lh7VarG21 = x78.G(iz5.b(Priority.class));
                                            }
                                            kdVar18 = new kd(lh7VarG21, null);
                                        }
                                        aq1Var.g().put("priority", new zo0("priority", kdVar18, d1Var6));
                                        d1 d1Var7 = d1.V;
                                        Map map27 = od.a;
                                        kdVar19 = (kd) od.a().get(new Pair(iz5.a(CachePolicy.class), Boolean.TRUE));
                                        if (kdVar19 == null) {
                                            try {
                                                objF31 = new lh7(q40.H(kz4.a(CachePolicy.class, true, null)), iz1.y);
                                            } catch (Throwable th38) {
                                                objF31 = tn2.f(th38);
                                            }
                                            if (a56.b(objF31)) {
                                                objF31 = null;
                                            }
                                            lh7VarG20 = (lh7) objF31;
                                            if (lh7VarG20 != null) {
                                                lh7VarG20 = x78.G(iz5.b(CachePolicy.class));
                                            }
                                            kdVar19 = new kd(lh7VarG20, null);
                                        }
                                        aq1Var.g().put("cachePolicy", new zo0("cachePolicy", kdVar19, d1Var7));
                                        d1 d1Var8 = d1.W;
                                        Map map28 = od.a;
                                        kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
                                        if (kdVar20 == null) {
                                            try {
                                                objF22 = new lh7(q40.H(kz4.j), iz1.z);
                                            } catch (Throwable th39) {
                                                objF22 = tn2.f(th39);
                                            }
                                            if (a56.b(objF22)) {
                                                objF22 = null;
                                            }
                                            lh7VarG11 = (lh7) objF22;
                                            if (lh7VarG11 != null) {
                                                lh7VarG11 = x78.G(iz5.b(cls2));
                                            }
                                            kdVar20 = new kd(lh7VarG11, null);
                                        }
                                        aq1Var.g().put("recyclingKey", new zo0("recyclingKey", kdVar20, d1Var8));
                                        d1 d1Var9 = d1.X;
                                        Map map29 = od.a;
                                        kdVar21 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                        if (kdVar21 == null) {
                                            try {
                                                objF23 = new lh7(q40.H(kz4.l), iz1.A);
                                            } catch (Throwable th40) {
                                                objF23 = tn2.f(th40);
                                            }
                                            if (a56.b(objF23)) {
                                                objF23 = null;
                                            }
                                            lh7VarG12 = (lh7) objF23;
                                            if (lh7VarG12 != null) {
                                                lh7VarG12 = x78.G(iz5.b(Boolean.class));
                                            }
                                            kdVar21 = new kd(lh7VarG12, null);
                                        }
                                        aq1Var.g().put("allowDownscaling", new zo0("allowDownscaling", kdVar21, d1Var9));
                                        d1 d1Var10 = d1.Y;
                                        Map map30 = od.a;
                                        kdVar22 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                        if (kdVar22 == null) {
                                            try {
                                                objF24 = new lh7(q40.H(kz4.l), iz1.B);
                                            } catch (Throwable th41) {
                                                objF24 = tn2.f(th41);
                                            }
                                            if (a56.b(objF24)) {
                                                objF24 = null;
                                            }
                                            lh7VarG13 = (lh7) objF24;
                                            if (lh7VarG13 != null) {
                                                lh7VarG13 = x78.G(iz5.b(Boolean.class));
                                            }
                                            kdVar22 = new kd(lh7VarG13, null);
                                        }
                                        aq1Var.g().put("autoplay", new zo0("autoplay", kdVar22, d1Var10));
                                        d1 d1Var11 = d1.Z;
                                        Map map31 = od.a;
                                        kdVar23 = (kd) od.a().get(new Pair(iz5.a(DecodeFormat.class), Boolean.TRUE));
                                        if (kdVar23 == null) {
                                            try {
                                                objF30 = new lh7(q40.H(kz4.a(DecodeFormat.class, true, null)), iz1.C);
                                            } catch (Throwable th42) {
                                                objF30 = tn2.f(th42);
                                            }
                                            if (a56.b(objF30)) {
                                                objF30 = null;
                                            }
                                            lh7VarG19 = (lh7) objF30;
                                            if (lh7VarG19 != null) {
                                                lh7VarG19 = x78.G(iz5.b(DecodeFormat.class));
                                            }
                                            kdVar23 = new kd(lh7VarG19, null);
                                        }
                                        aq1Var.g().put("decodeFormat", new zo0("decodeFormat", kdVar23, d1Var11));
                                        Map map32 = od.a;
                                        kdVar24 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                        if (kdVar24 == null) {
                                            try {
                                                objF29 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.V);
                                            } catch (Throwable th43) {
                                                objF29 = tn2.f(th43);
                                            }
                                            if (a56.b(objF29)) {
                                                objF29 = null;
                                            }
                                            lh7VarG18 = (lh7) objF29;
                                            if (lh7VarG18 != null) {
                                                lh7VarG18 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                            }
                                            kdVar24 = new kd(lh7VarG18, null);
                                        }
                                        kdVarArr = new kd[]{kdVar24};
                                        hz1Var = new hz1(6);
                                        if (t73.d(Unit.class, cls14)) {
                                            imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 3);
                                        } else if (t73.d(Unit.class, cls17)) {
                                            imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 0);
                                        } else if (t73.d(Unit.class, cls16)) {
                                            imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 1);
                                        } else if (t73.d(Unit.class, cls15)) {
                                            imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 2);
                                        } else if (t73.d(Unit.class, cls2)) {
                                            imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 4);
                                        } else {
                                            imVar2 = new im("startAnimating", kdVarArr, hz1Var, 1);
                                        }
                                        aq1Var.f().put("startAnimating", imVar2);
                                        Map map33 = od.a;
                                        kdVar25 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                        if (kdVar25 == null) {
                                            try {
                                                objF28 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.W);
                                            } catch (Throwable th44) {
                                                objF28 = tn2.f(th44);
                                            }
                                            if (a56.b(objF28)) {
                                                objF28 = null;
                                            }
                                            lh7VarG17 = (lh7) objF28;
                                            if (lh7VarG17 != null) {
                                                lh7VarG17 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                            }
                                            kdVar25 = new kd(lh7VarG17, null);
                                        }
                                        kdVarArr2 = new kd[]{kdVar25};
                                        hz1Var2 = new hz1(7);
                                        if (t73.d(Unit.class, cls14)) {
                                            imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 3);
                                        } else if (t73.d(Unit.class, cls17)) {
                                            imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 0);
                                        } else if (t73.d(Unit.class, cls16)) {
                                            imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 1);
                                        } else if (t73.d(Unit.class, cls15)) {
                                            imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 2);
                                        } else if (t73.d(Unit.class, cls2)) {
                                            imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 4);
                                        } else {
                                            imVar3 = new im("stopAnimating", kdVarArr2, hz1Var2, 1);
                                        }
                                        aq1Var.f().put("stopAnimating", imVar3);
                                        Map map34 = od.a;
                                        kdVar26 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                        if (kdVar26 == null) {
                                            try {
                                                objF27 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.X);
                                            } catch (Throwable th45) {
                                                objF27 = tn2.f(th45);
                                            }
                                            if (a56.b(objF27)) {
                                                objF27 = null;
                                            }
                                            lh7VarG16 = (lh7) objF27;
                                            if (lh7VarG16 != null) {
                                                lh7VarG16 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                            }
                                            kdVar26 = new kd(lh7VarG16, null);
                                        }
                                        kdVarArr3 = new kd[]{kdVar26};
                                        hz1Var3 = new hz1(8);
                                        if (t73.d(Unit.class, cls14)) {
                                            imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 3);
                                        } else if (t73.d(Unit.class, cls17)) {
                                            imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 0);
                                        } else if (t73.d(Unit.class, cls16)) {
                                            imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 1);
                                        } else if (t73.d(Unit.class, cls15)) {
                                            imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 2);
                                        } else if (t73.d(Unit.class, cls2)) {
                                            imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 4);
                                        } else {
                                            imVar4 = new im("lockResourceAsync", kdVarArr3, hz1Var3, 1);
                                        }
                                        aq1Var.f().put("lockResourceAsync", imVar4);
                                        Map map35 = od.a;
                                        kdVar27 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                        if (kdVar27 == null) {
                                            try {
                                                objF26 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.T);
                                            } catch (Throwable th46) {
                                                objF26 = tn2.f(th46);
                                            }
                                            if (a56.b(objF26)) {
                                                objF26 = null;
                                            }
                                            lh7VarG15 = (lh7) objF26;
                                            if (lh7VarG15 != null) {
                                                lh7VarG15 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                            }
                                            kdVar27 = new kd(lh7VarG15, null);
                                        }
                                        kdVarArr4 = new kd[]{kdVar27};
                                        hz1Var4 = new hz1(4);
                                        if (t73.d(Unit.class, cls14)) {
                                            imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 3);
                                        } else if (t73.d(Unit.class, cls17)) {
                                            imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 0);
                                        } else if (t73.d(Unit.class, cls16)) {
                                            imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
                                        } else if (t73.d(Unit.class, cls15)) {
                                            imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 2);
                                        } else if (t73.d(Unit.class, cls2)) {
                                            imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 4);
                                        } else {
                                            imVar5 = new im("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
                                        }
                                        aq1Var.f().put("unlockResourceAsync", imVar5);
                                        Map map36 = od.a;
                                        kdVar28 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                        if (kdVar28 == null) {
                                            try {
                                                objF25 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.U);
                                            } catch (Throwable th47) {
                                                objF25 = tn2.f(th47);
                                            }
                                            if (a56.b(objF25)) {
                                                objF25 = null;
                                            }
                                            lh7VarG14 = (lh7) objF25;
                                            if (lh7VarG14 != null) {
                                                lh7VarG14 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                            }
                                            kdVar28 = new kd(lh7VarG14, null);
                                        }
                                        kdVarArr5 = new kd[]{kdVar28};
                                        hz1Var5 = new hz1(5);
                                        if (t73.d(Unit.class, cls14)) {
                                            imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 3);
                                        } else if (t73.d(Unit.class, cls17)) {
                                            imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 0);
                                        } else if (t73.d(Unit.class, cls16)) {
                                            imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 1);
                                        } else if (t73.d(Unit.class, cls15)) {
                                            imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 2);
                                        } else if (t73.d(Unit.class, cls2)) {
                                            imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 4);
                                        } else {
                                            imVar6 = new im("reloadAsync", kdVarArr5, hz1Var5, 1);
                                        }
                                        aq1Var.f().put("reloadAsync", imVar6);
                                        aq1Var.g = new hz1(10);
                                        aq1Var.f = new hz1(9);
                                        lf4 lf4Var3 = lf4Var;
                                        lf4Var3.q(aq1Var.e());
                                        mf4 mf4VarM = lf4Var3.m();
                                        xq7.w();
                                        return mf4VarM;
                                    }
                                } catch (Throwable th48) {
                                    th2 = th48;
                                    cls13 = cls13;
                                }
                            } catch (Throwable th49) {
                                th2 = th49;
                                lf4Var = lf4Var2;
                                objF12 = tn2.f(th2);
                                if (a56.b(objF12)) {
                                    objF12 = null;
                                }
                                lh7VarG = (lh7) objF12;
                                if (lh7VarG != null) {
                                    lk3 lk3Var10 = lk3.c;
                                    lk3[] lk3VarArr2 = {ek8.s(iz5.e(cls6, ek8.s(iz5.d(SourceMap.class)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls5)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls12))))};
                                    jz5 jz5Var3 = iz5.a;
                                    lh7VarG = x78.G(jz5Var3.j(jz5Var3.b(cls13), zk.x0(lk3VarArr2), true));
                                }
                                kdVar42 = new kd(lh7VarG, null);
                                aq1Var.g().put("source", new zo0("source", kdVar42, yy1Var));
                                d1 d1Var12 = d1.a0;
                                Map map110 = od.a;
                                kdVar7 = (kd) od.a().get(new Pair(iz5.a(ContentFit.class), Boolean.TRUE));
                                if (kdVar7 != null) {
                                    cls8 = ContentFit.class;
                                } else {
                                    cls8 = ContentFit.class;
                                    try {
                                        objF13 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.E);
                                    } catch (Throwable th210) {
                                        objF13 = tn2.f(th210);
                                    }
                                    if (a56.b(objF13)) {
                                        objF13 = null;
                                    }
                                    lh7VarG2 = (lh7) objF13;
                                    if (lh7VarG2 != null) {
                                        lh7VarG2 = x78.G(iz5.b(cls8));
                                    }
                                    kdVar7 = new kd(lh7VarG2, null);
                                }
                                aq1Var.g().put("contentFit", new zo0("contentFit", kdVar7, d1Var12));
                                d1 d1Var13 = d1.b0;
                                Map map111 = od.a;
                                kdVar8 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
                                if (kdVar8 == null) {
                                    try {
                                        objF34 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.F);
                                    } catch (Throwable th211) {
                                        objF34 = tn2.f(th211);
                                    }
                                    if (a56.b(objF34)) {
                                        objF34 = null;
                                    }
                                    lh7VarG23 = (lh7) objF34;
                                    if (lh7VarG23 != null) {
                                        lh7VarG23 = x78.G(iz5.b(cls8));
                                    }
                                    kdVar8 = new kd(lh7VarG23, null);
                                }
                                aq1Var.g().put("placeholderContentFit", new zo0("placeholderContentFit", kdVar8, d1Var13));
                                zy1 zy1Var7 = zy1.y;
                                Map map112 = od.a;
                                kdVar9 = (kd) od.a().get(new Pair(iz5.a(ContentPosition.class), Boolean.TRUE));
                                if (kdVar9 == null) {
                                    try {
                                        cls9 = ContentPosition.class;
                                        try {
                                            objF14 = new lh7(q40.H(kz4.a(cls9, true, zs0.a)), iz1.G);
                                        } catch (Throwable th212) {
                                            th3 = th212;
                                            objF14 = tn2.f(th3);
                                        }
                                    } catch (Throwable th213) {
                                        th3 = th213;
                                        cls9 = ContentPosition.class;
                                    }
                                    if (a56.b(objF14)) {
                                        objF14 = null;
                                    }
                                    lh7VarG3 = (lh7) objF14;
                                    if (lh7VarG3 != null) {
                                        lh7VarG3 = x78.G(iz5.b(cls9));
                                    }
                                    kdVar9 = new kd(lh7VarG3, null);
                                }
                                aq1Var.g().put("contentPosition", new zo0("contentPosition", kdVar9, zy1Var7));
                                zy1 zy1Var8 = zy1.z;
                                Map map113 = od.a;
                                kdVar10 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
                                if (kdVar10 == null) {
                                    try {
                                        objF15 = new lh7(q40.H(kz4.b), iz1.H);
                                    } catch (Throwable th214) {
                                        objF15 = tn2.f(th214);
                                    }
                                    if (a56.b(objF15)) {
                                        objF15 = null;
                                    }
                                    lh7VarG4 = (lh7) objF15;
                                    if (lh7VarG4 != null) {
                                        lh7VarG4 = x78.G(iz5.b(cls3));
                                    }
                                    kdVar10 = new kd(lh7VarG4, null);
                                }
                                aq1Var.g().put("blurRadius", new zo0("blurRadius", kdVar10, zy1Var8));
                                zy1 zy1Var9 = zy1.A;
                                Map map114 = od.a;
                                kdVar11 = (kd) od.a().get(new Pair(iz5.a(ImageTransition.class), Boolean.TRUE));
                                if (kdVar11 == null) {
                                    try {
                                        cls10 = ImageTransition.class;
                                        try {
                                            objF16 = new lh7(q40.H(kz4.a(cls10, true, o23.a)), iz1.I);
                                        } catch (Throwable th215) {
                                            th4 = th215;
                                            objF16 = tn2.f(th4);
                                        }
                                    } catch (Throwable th216) {
                                        th4 = th216;
                                        cls10 = ImageTransition.class;
                                    }
                                    if (a56.b(objF16)) {
                                        objF16 = null;
                                    }
                                    lh7VarG5 = (lh7) objF16;
                                    if (lh7VarG5 != null) {
                                        lh7VarG5 = x78.G(iz5.b(cls10));
                                    }
                                    kdVar11 = new kd(lh7VarG5, null);
                                }
                                aq1Var.g().put("transition", new zo0("transition", kdVar11, zy1Var9));
                                zy1 zy1Var10 = zy1.B;
                                Map map210 = od.a;
                                kdVar12 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
                                if (kdVar12 == null) {
                                    try {
                                        objF17 = new lh7(q40.H(kz4.b), iz1.J);
                                    } catch (Throwable th310) {
                                        objF17 = tn2.f(th310);
                                    }
                                    if (a56.b(objF17)) {
                                        objF17 = null;
                                    }
                                    lh7VarG6 = (lh7) objF17;
                                    if (lh7VarG6 != null) {
                                        lh7VarG6 = x78.G(iz5.b(cls3));
                                    }
                                    kdVar12 = new kd(lh7VarG6, null);
                                }
                                aq1Var.g().put("tintColor", new zo0("tintColor", kdVar12, zy1Var10));
                                zy1 zy1Var11 = zy1.C;
                                Map map211 = od.a;
                                kdVar13 = (kd) od.a().get(new Pair(iz5.a(Map.class), Boolean.TRUE));
                                if (kdVar13 == null) {
                                    try {
                                        fz4 fz4Var4 = kz4.i;
                                        hz4VarArr = new hz4[]{fz4Var4, fz4Var4};
                                        cls11 = Map.class;
                                        try {
                                            objF33 = new lh7(q40.H(kz4.b(cls11, true, Arrays.asList(hz4VarArr))), iz1.K);
                                        } catch (Throwable th311) {
                                            th5 = th311;
                                            objF33 = tn2.f(th5);
                                        }
                                    } catch (Throwable th312) {
                                        th5 = th312;
                                        cls11 = Map.class;
                                    }
                                    if (a56.b(objF33)) {
                                        objF33 = null;
                                    }
                                    lh7VarG22 = (lh7) objF33;
                                    if (lh7VarG22 != null) {
                                        lk3 lk3Var11 = lk3.c;
                                        lh7VarG22 = x78.G(iz5.c(cls11, ek8.s(iz5.d(cls2)), ek8.s(iz5.d(cls2))));
                                    }
                                    kdVar13 = new kd(lh7VarG22, null);
                                }
                                aq1Var.g().put("svgVariables", new zo0("svgVariables", kdVar13, zy1Var11));
                                zy1 zy1Var12 = zy1.D;
                                Map map212 = od.a;
                                kdVar14 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.TRUE));
                                if (kdVar14 == null) {
                                    try {
                                        objF18 = new lh7(q40.H(kz4.b(cls6, true, Arrays.asList(kz4.a(SourceMap.class, false, ft6.a)))), iz1.L);
                                    } catch (Throwable th313) {
                                        objF18 = tn2.f(th313);
                                    }
                                    if (a56.b(objF18)) {
                                        objF18 = null;
                                    }
                                    lh7VarG7 = (lh7) objF18;
                                    if (lh7VarG7 != null) {
                                        lk3 lk3Var12 = lk3.c;
                                        lk3 lk3VarS2 = ek8.s(iz5.d(SourceMap.class));
                                        jz5 jz5Var4 = iz5.a;
                                        lh7VarG7 = x78.G(jz5Var4.j(jz5Var4.b(cls6), Collections.singletonList(lk3VarS2), true));
                                    }
                                    kdVar14 = new kd(lh7VarG7, null);
                                }
                                aq1Var.g().put("placeholder", new zo0("placeholder", kdVar14, zy1Var12));
                                d1 d1Var14 = d1.R;
                                Map map213 = od.a;
                                kdVar15 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                if (kdVar15 == null) {
                                    try {
                                        objF19 = new lh7(q40.H(kz4.l), vy1.Y);
                                    } catch (Throwable th314) {
                                        objF19 = tn2.f(th314);
                                    }
                                    if (a56.b(objF19)) {
                                        objF19 = null;
                                    }
                                    lh7VarG8 = (lh7) objF19;
                                    if (lh7VarG8 != null) {
                                        lh7VarG8 = x78.G(iz5.b(Boolean.class));
                                    }
                                    kdVar15 = new kd(lh7VarG8, null);
                                }
                                aq1Var.g().put("accessible", new zo0("accessible", kdVar15, d1Var14));
                                d1 d1Var15 = d1.S;
                                Map map214 = od.a;
                                kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
                                if (kdVar16 == null) {
                                    try {
                                        objF20 = new lh7(q40.H(kz4.j), vy1.Z);
                                    } catch (Throwable th315) {
                                        objF20 = tn2.f(th315);
                                    }
                                    if (a56.b(objF20)) {
                                        objF20 = null;
                                    }
                                    lh7VarG9 = (lh7) objF20;
                                    if (lh7VarG9 != null) {
                                        lh7VarG9 = x78.G(iz5.b(cls2));
                                    }
                                    kdVar16 = new kd(lh7VarG9, null);
                                }
                                aq1Var.g().put("accessibilityLabel", new zo0("accessibilityLabel", kdVar16, d1Var15));
                                d1 d1Var16 = d1.T;
                                Map map215 = od.a;
                                kdVar17 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                if (kdVar17 == null) {
                                    try {
                                        objF21 = new lh7(q40.H(kz4.l), vy1.a0);
                                    } catch (Throwable th316) {
                                        objF21 = tn2.f(th316);
                                    }
                                    if (a56.b(objF21)) {
                                        objF21 = null;
                                    }
                                    lh7VarG10 = (lh7) objF21;
                                    if (lh7VarG10 != null) {
                                        lh7VarG10 = x78.G(iz5.b(Boolean.class));
                                    }
                                    kdVar17 = new kd(lh7VarG10, null);
                                }
                                aq1Var.g().put("focusable", new zo0("focusable", kdVar17, d1Var16));
                                d1 d1Var17 = d1.U;
                                Map map216 = od.a;
                                kdVar18 = (kd) od.a().get(new Pair(iz5.a(Priority.class), Boolean.TRUE));
                                if (kdVar18 == null) {
                                    try {
                                        objF32 = new lh7(q40.H(kz4.a(Priority.class, true, null)), vy1.b0);
                                    } catch (Throwable th317) {
                                        objF32 = tn2.f(th317);
                                    }
                                    if (a56.b(objF32)) {
                                        objF32 = null;
                                    }
                                    lh7VarG21 = (lh7) objF32;
                                    if (lh7VarG21 != null) {
                                        lh7VarG21 = x78.G(iz5.b(Priority.class));
                                    }
                                    kdVar18 = new kd(lh7VarG21, null);
                                }
                                aq1Var.g().put("priority", new zo0("priority", kdVar18, d1Var17));
                                d1 d1Var18 = d1.V;
                                Map map217 = od.a;
                                kdVar19 = (kd) od.a().get(new Pair(iz5.a(CachePolicy.class), Boolean.TRUE));
                                if (kdVar19 == null) {
                                    try {
                                        objF31 = new lh7(q40.H(kz4.a(CachePolicy.class, true, null)), iz1.y);
                                    } catch (Throwable th318) {
                                        objF31 = tn2.f(th318);
                                    }
                                    if (a56.b(objF31)) {
                                        objF31 = null;
                                    }
                                    lh7VarG20 = (lh7) objF31;
                                    if (lh7VarG20 != null) {
                                        lh7VarG20 = x78.G(iz5.b(CachePolicy.class));
                                    }
                                    kdVar19 = new kd(lh7VarG20, null);
                                }
                                aq1Var.g().put("cachePolicy", new zo0("cachePolicy", kdVar19, d1Var18));
                                d1 d1Var19 = d1.W;
                                Map map218 = od.a;
                                kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
                                if (kdVar20 == null) {
                                    try {
                                        objF22 = new lh7(q40.H(kz4.j), iz1.z);
                                    } catch (Throwable th319) {
                                        objF22 = tn2.f(th319);
                                    }
                                    if (a56.b(objF22)) {
                                        objF22 = null;
                                    }
                                    lh7VarG11 = (lh7) objF22;
                                    if (lh7VarG11 != null) {
                                        lh7VarG11 = x78.G(iz5.b(cls2));
                                    }
                                    kdVar20 = new kd(lh7VarG11, null);
                                }
                                aq1Var.g().put("recyclingKey", new zo0("recyclingKey", kdVar20, d1Var19));
                                d1 d1Var20 = d1.X;
                                Map map219 = od.a;
                                kdVar21 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                if (kdVar21 == null) {
                                    try {
                                        objF23 = new lh7(q40.H(kz4.l), iz1.A);
                                    } catch (Throwable th410) {
                                        objF23 = tn2.f(th410);
                                    }
                                    if (a56.b(objF23)) {
                                        objF23 = null;
                                    }
                                    lh7VarG12 = (lh7) objF23;
                                    if (lh7VarG12 != null) {
                                        lh7VarG12 = x78.G(iz5.b(Boolean.class));
                                    }
                                    kdVar21 = new kd(lh7VarG12, null);
                                }
                                aq1Var.g().put("allowDownscaling", new zo0("allowDownscaling", kdVar21, d1Var20));
                                d1 d1Var110 = d1.Y;
                                Map map37 = od.a;
                                kdVar22 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                if (kdVar22 == null) {
                                    try {
                                        objF24 = new lh7(q40.H(kz4.l), iz1.B);
                                    } catch (Throwable th411) {
                                        objF24 = tn2.f(th411);
                                    }
                                    if (a56.b(objF24)) {
                                        objF24 = null;
                                    }
                                    lh7VarG13 = (lh7) objF24;
                                    if (lh7VarG13 != null) {
                                        lh7VarG13 = x78.G(iz5.b(Boolean.class));
                                    }
                                    kdVar22 = new kd(lh7VarG13, null);
                                }
                                aq1Var.g().put("autoplay", new zo0("autoplay", kdVar22, d1Var110));
                                d1 d1Var111 = d1.Z;
                                Map map38 = od.a;
                                kdVar23 = (kd) od.a().get(new Pair(iz5.a(DecodeFormat.class), Boolean.TRUE));
                                if (kdVar23 == null) {
                                    try {
                                        objF30 = new lh7(q40.H(kz4.a(DecodeFormat.class, true, null)), iz1.C);
                                    } catch (Throwable th412) {
                                        objF30 = tn2.f(th412);
                                    }
                                    if (a56.b(objF30)) {
                                        objF30 = null;
                                    }
                                    lh7VarG19 = (lh7) objF30;
                                    if (lh7VarG19 != null) {
                                        lh7VarG19 = x78.G(iz5.b(DecodeFormat.class));
                                    }
                                    kdVar23 = new kd(lh7VarG19, null);
                                }
                                aq1Var.g().put("decodeFormat", new zo0("decodeFormat", kdVar23, d1Var111));
                                Map map39 = od.a;
                                kdVar24 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                if (kdVar24 == null) {
                                    try {
                                        objF29 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.V);
                                    } catch (Throwable th413) {
                                        objF29 = tn2.f(th413);
                                    }
                                    if (a56.b(objF29)) {
                                        objF29 = null;
                                    }
                                    lh7VarG18 = (lh7) objF29;
                                    if (lh7VarG18 != null) {
                                        lh7VarG18 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                    }
                                    kdVar24 = new kd(lh7VarG18, null);
                                }
                                kdVarArr = new kd[]{kdVar24};
                                hz1Var = new hz1(6);
                                if (t73.d(Unit.class, cls14)) {
                                    imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 3);
                                } else if (t73.d(Unit.class, cls17)) {
                                    imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 0);
                                } else if (t73.d(Unit.class, cls16)) {
                                    imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 1);
                                } else if (t73.d(Unit.class, cls15)) {
                                    imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 2);
                                } else if (t73.d(Unit.class, cls2)) {
                                    imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 4);
                                } else {
                                    imVar2 = new im("startAnimating", kdVarArr, hz1Var, 1);
                                }
                                aq1Var.f().put("startAnimating", imVar2);
                                Map map310 = od.a;
                                kdVar25 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                if (kdVar25 == null) {
                                    try {
                                        objF28 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.W);
                                    } catch (Throwable th414) {
                                        objF28 = tn2.f(th414);
                                    }
                                    if (a56.b(objF28)) {
                                        objF28 = null;
                                    }
                                    lh7VarG17 = (lh7) objF28;
                                    if (lh7VarG17 != null) {
                                        lh7VarG17 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                    }
                                    kdVar25 = new kd(lh7VarG17, null);
                                }
                                kdVarArr2 = new kd[]{kdVar25};
                                hz1Var2 = new hz1(7);
                                if (t73.d(Unit.class, cls14)) {
                                    imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 3);
                                } else if (t73.d(Unit.class, cls17)) {
                                    imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 0);
                                } else if (t73.d(Unit.class, cls16)) {
                                    imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 1);
                                } else if (t73.d(Unit.class, cls15)) {
                                    imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 2);
                                } else if (t73.d(Unit.class, cls2)) {
                                    imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 4);
                                } else {
                                    imVar3 = new im("stopAnimating", kdVarArr2, hz1Var2, 1);
                                }
                                aq1Var.f().put("stopAnimating", imVar3);
                                Map map311 = od.a;
                                kdVar26 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                if (kdVar26 == null) {
                                    try {
                                        objF27 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.X);
                                    } catch (Throwable th415) {
                                        objF27 = tn2.f(th415);
                                    }
                                    if (a56.b(objF27)) {
                                        objF27 = null;
                                    }
                                    lh7VarG16 = (lh7) objF27;
                                    if (lh7VarG16 != null) {
                                        lh7VarG16 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                    }
                                    kdVar26 = new kd(lh7VarG16, null);
                                }
                                kdVarArr3 = new kd[]{kdVar26};
                                hz1Var3 = new hz1(8);
                                if (t73.d(Unit.class, cls14)) {
                                    imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 3);
                                } else if (t73.d(Unit.class, cls17)) {
                                    imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 0);
                                } else if (t73.d(Unit.class, cls16)) {
                                    imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 1);
                                } else if (t73.d(Unit.class, cls15)) {
                                    imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 2);
                                } else if (t73.d(Unit.class, cls2)) {
                                    imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 4);
                                } else {
                                    imVar4 = new im("lockResourceAsync", kdVarArr3, hz1Var3, 1);
                                }
                                aq1Var.f().put("lockResourceAsync", imVar4);
                                Map map312 = od.a;
                                kdVar27 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                if (kdVar27 == null) {
                                    try {
                                        objF26 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.T);
                                    } catch (Throwable th416) {
                                        objF26 = tn2.f(th416);
                                    }
                                    if (a56.b(objF26)) {
                                        objF26 = null;
                                    }
                                    lh7VarG15 = (lh7) objF26;
                                    if (lh7VarG15 != null) {
                                        lh7VarG15 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                    }
                                    kdVar27 = new kd(lh7VarG15, null);
                                }
                                kdVarArr4 = new kd[]{kdVar27};
                                hz1Var4 = new hz1(4);
                                if (t73.d(Unit.class, cls14)) {
                                    imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 3);
                                } else if (t73.d(Unit.class, cls17)) {
                                    imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 0);
                                } else if (t73.d(Unit.class, cls16)) {
                                    imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
                                } else if (t73.d(Unit.class, cls15)) {
                                    imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 2);
                                } else if (t73.d(Unit.class, cls2)) {
                                    imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 4);
                                } else {
                                    imVar5 = new im("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
                                }
                                aq1Var.f().put("unlockResourceAsync", imVar5);
                                Map map313 = od.a;
                                kdVar28 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                                if (kdVar28 == null) {
                                    try {
                                        objF25 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.U);
                                    } catch (Throwable th417) {
                                        objF25 = tn2.f(th417);
                                    }
                                    if (a56.b(objF25)) {
                                        objF25 = null;
                                    }
                                    lh7VarG14 = (lh7) objF25;
                                    if (lh7VarG14 != null) {
                                        lh7VarG14 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                    }
                                    kdVar28 = new kd(lh7VarG14, null);
                                }
                                kdVarArr5 = new kd[]{kdVar28};
                                hz1Var5 = new hz1(5);
                                if (t73.d(Unit.class, cls14)) {
                                    imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 3);
                                } else if (t73.d(Unit.class, cls17)) {
                                    imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 0);
                                } else if (t73.d(Unit.class, cls16)) {
                                    imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 1);
                                } else if (t73.d(Unit.class, cls15)) {
                                    imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 2);
                                } else if (t73.d(Unit.class, cls2)) {
                                    imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 4);
                                } else {
                                    imVar6 = new im("reloadAsync", kdVarArr5, hz1Var5, 1);
                                }
                                aq1Var.f().put("reloadAsync", imVar6);
                                aq1Var.g = new hz1(10);
                                aq1Var.f = new hz1(9);
                                lf4 lf4Var4 = lf4Var;
                                lf4Var4.q(aq1Var.e());
                                mf4 mf4VarM2 = lf4Var4.m();
                                xq7.w();
                                return mf4VarM2;
                            }
                        } catch (Throwable th50) {
                            th2 = th50;
                            cls4 = SharedRef.class;
                            cls5 = cls7;
                            lf4Var = lf4Var2;
                            objF12 = tn2.f(th2);
                            if (a56.b(objF12)) {
                                objF12 = null;
                            }
                            lh7VarG = (lh7) objF12;
                            if (lh7VarG != null) {
                                lk3 lk3Var13 = lk3.c;
                                lk3[] lk3VarArr3 = {ek8.s(iz5.e(cls6, ek8.s(iz5.d(SourceMap.class)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls5)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls12))))};
                                jz5 jz5Var5 = iz5.a;
                                lh7VarG = x78.G(jz5Var5.j(jz5Var5.b(cls13), zk.x0(lk3VarArr3), true));
                            }
                            kdVar42 = new kd(lh7VarG, null);
                            aq1Var.g().put("source", new zo0("source", kdVar42, yy1Var));
                            d1 d1Var112 = d1.a0;
                            Map map115 = od.a;
                            kdVar7 = (kd) od.a().get(new Pair(iz5.a(ContentFit.class), Boolean.TRUE));
                            if (kdVar7 != null) {
                                cls8 = ContentFit.class;
                            } else {
                                cls8 = ContentFit.class;
                                try {
                                    objF13 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.E);
                                } catch (Throwable th217) {
                                    objF13 = tn2.f(th217);
                                }
                                if (a56.b(objF13)) {
                                    objF13 = null;
                                }
                                lh7VarG2 = (lh7) objF13;
                                if (lh7VarG2 != null) {
                                    lh7VarG2 = x78.G(iz5.b(cls8));
                                }
                                kdVar7 = new kd(lh7VarG2, null);
                            }
                            aq1Var.g().put("contentFit", new zo0("contentFit", kdVar7, d1Var112));
                            d1 d1Var113 = d1.b0;
                            Map map116 = od.a;
                            kdVar8 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
                            if (kdVar8 == null) {
                                try {
                                    objF34 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.F);
                                } catch (Throwable th218) {
                                    objF34 = tn2.f(th218);
                                }
                                if (a56.b(objF34)) {
                                    objF34 = null;
                                }
                                lh7VarG23 = (lh7) objF34;
                                if (lh7VarG23 != null) {
                                    lh7VarG23 = x78.G(iz5.b(cls8));
                                }
                                kdVar8 = new kd(lh7VarG23, null);
                            }
                            aq1Var.g().put("placeholderContentFit", new zo0("placeholderContentFit", kdVar8, d1Var113));
                            zy1 zy1Var13 = zy1.y;
                            Map map117 = od.a;
                            kdVar9 = (kd) od.a().get(new Pair(iz5.a(ContentPosition.class), Boolean.TRUE));
                            if (kdVar9 == null) {
                                try {
                                    cls9 = ContentPosition.class;
                                    try {
                                        objF14 = new lh7(q40.H(kz4.a(cls9, true, zs0.a)), iz1.G);
                                    } catch (Throwable th219) {
                                        th3 = th219;
                                        objF14 = tn2.f(th3);
                                    }
                                } catch (Throwable th2110) {
                                    th3 = th2110;
                                    cls9 = ContentPosition.class;
                                }
                                if (a56.b(objF14)) {
                                    objF14 = null;
                                }
                                lh7VarG3 = (lh7) objF14;
                                if (lh7VarG3 != null) {
                                    lh7VarG3 = x78.G(iz5.b(cls9));
                                }
                                kdVar9 = new kd(lh7VarG3, null);
                            }
                            aq1Var.g().put("contentPosition", new zo0("contentPosition", kdVar9, zy1Var13));
                            zy1 zy1Var14 = zy1.z;
                            Map map118 = od.a;
                            kdVar10 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
                            if (kdVar10 == null) {
                                try {
                                    objF15 = new lh7(q40.H(kz4.b), iz1.H);
                                } catch (Throwable th2111) {
                                    objF15 = tn2.f(th2111);
                                }
                                if (a56.b(objF15)) {
                                    objF15 = null;
                                }
                                lh7VarG4 = (lh7) objF15;
                                if (lh7VarG4 != null) {
                                    lh7VarG4 = x78.G(iz5.b(cls3));
                                }
                                kdVar10 = new kd(lh7VarG4, null);
                            }
                            aq1Var.g().put("blurRadius", new zo0("blurRadius", kdVar10, zy1Var14));
                            zy1 zy1Var15 = zy1.A;
                            Map map119 = od.a;
                            kdVar11 = (kd) od.a().get(new Pair(iz5.a(ImageTransition.class), Boolean.TRUE));
                            if (kdVar11 == null) {
                                try {
                                    cls10 = ImageTransition.class;
                                    try {
                                        objF16 = new lh7(q40.H(kz4.a(cls10, true, o23.a)), iz1.I);
                                    } catch (Throwable th2112) {
                                        th4 = th2112;
                                        objF16 = tn2.f(th4);
                                    }
                                } catch (Throwable th2113) {
                                    th4 = th2113;
                                    cls10 = ImageTransition.class;
                                }
                                if (a56.b(objF16)) {
                                    objF16 = null;
                                }
                                lh7VarG5 = (lh7) objF16;
                                if (lh7VarG5 != null) {
                                    lh7VarG5 = x78.G(iz5.b(cls10));
                                }
                                kdVar11 = new kd(lh7VarG5, null);
                            }
                            aq1Var.g().put("transition", new zo0("transition", kdVar11, zy1Var15));
                            zy1 zy1Var16 = zy1.B;
                            Map map2110 = od.a;
                            kdVar12 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
                            if (kdVar12 == null) {
                                try {
                                    objF17 = new lh7(q40.H(kz4.b), iz1.J);
                                } catch (Throwable th3110) {
                                    objF17 = tn2.f(th3110);
                                }
                                if (a56.b(objF17)) {
                                    objF17 = null;
                                }
                                lh7VarG6 = (lh7) objF17;
                                if (lh7VarG6 != null) {
                                    lh7VarG6 = x78.G(iz5.b(cls3));
                                }
                                kdVar12 = new kd(lh7VarG6, null);
                            }
                            aq1Var.g().put("tintColor", new zo0("tintColor", kdVar12, zy1Var16));
                            zy1 zy1Var17 = zy1.C;
                            Map map2111 = od.a;
                            kdVar13 = (kd) od.a().get(new Pair(iz5.a(Map.class), Boolean.TRUE));
                            if (kdVar13 == null) {
                                try {
                                    fz4 fz4Var5 = kz4.i;
                                    hz4VarArr = new hz4[]{fz4Var5, fz4Var5};
                                    cls11 = Map.class;
                                    try {
                                        objF33 = new lh7(q40.H(kz4.b(cls11, true, Arrays.asList(hz4VarArr))), iz1.K);
                                    } catch (Throwable th3111) {
                                        th5 = th3111;
                                        objF33 = tn2.f(th5);
                                    }
                                } catch (Throwable th3112) {
                                    th5 = th3112;
                                    cls11 = Map.class;
                                }
                                if (a56.b(objF33)) {
                                    objF33 = null;
                                }
                                lh7VarG22 = (lh7) objF33;
                                if (lh7VarG22 != null) {
                                    lk3 lk3Var14 = lk3.c;
                                    lh7VarG22 = x78.G(iz5.c(cls11, ek8.s(iz5.d(cls2)), ek8.s(iz5.d(cls2))));
                                }
                                kdVar13 = new kd(lh7VarG22, null);
                            }
                            aq1Var.g().put("svgVariables", new zo0("svgVariables", kdVar13, zy1Var17));
                            zy1 zy1Var18 = zy1.D;
                            Map map2112 = od.a;
                            kdVar14 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.TRUE));
                            if (kdVar14 == null) {
                                try {
                                    objF18 = new lh7(q40.H(kz4.b(cls6, true, Arrays.asList(kz4.a(SourceMap.class, false, ft6.a)))), iz1.L);
                                } catch (Throwable th3113) {
                                    objF18 = tn2.f(th3113);
                                }
                                if (a56.b(objF18)) {
                                    objF18 = null;
                                }
                                lh7VarG7 = (lh7) objF18;
                                if (lh7VarG7 != null) {
                                    lk3 lk3Var15 = lk3.c;
                                    lk3 lk3VarS3 = ek8.s(iz5.d(SourceMap.class));
                                    jz5 jz5Var6 = iz5.a;
                                    lh7VarG7 = x78.G(jz5Var6.j(jz5Var6.b(cls6), Collections.singletonList(lk3VarS3), true));
                                }
                                kdVar14 = new kd(lh7VarG7, null);
                            }
                            aq1Var.g().put("placeholder", new zo0("placeholder", kdVar14, zy1Var18));
                            d1 d1Var114 = d1.R;
                            Map map2113 = od.a;
                            kdVar15 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                            if (kdVar15 == null) {
                                try {
                                    objF19 = new lh7(q40.H(kz4.l), vy1.Y);
                                } catch (Throwable th3114) {
                                    objF19 = tn2.f(th3114);
                                }
                                if (a56.b(objF19)) {
                                    objF19 = null;
                                }
                                lh7VarG8 = (lh7) objF19;
                                if (lh7VarG8 != null) {
                                    lh7VarG8 = x78.G(iz5.b(Boolean.class));
                                }
                                kdVar15 = new kd(lh7VarG8, null);
                            }
                            aq1Var.g().put("accessible", new zo0("accessible", kdVar15, d1Var114));
                            d1 d1Var115 = d1.S;
                            Map map2114 = od.a;
                            kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
                            if (kdVar16 == null) {
                                try {
                                    objF20 = new lh7(q40.H(kz4.j), vy1.Z);
                                } catch (Throwable th3115) {
                                    objF20 = tn2.f(th3115);
                                }
                                if (a56.b(objF20)) {
                                    objF20 = null;
                                }
                                lh7VarG9 = (lh7) objF20;
                                if (lh7VarG9 != null) {
                                    lh7VarG9 = x78.G(iz5.b(cls2));
                                }
                                kdVar16 = new kd(lh7VarG9, null);
                            }
                            aq1Var.g().put("accessibilityLabel", new zo0("accessibilityLabel", kdVar16, d1Var115));
                            d1 d1Var116 = d1.T;
                            Map map2115 = od.a;
                            kdVar17 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                            if (kdVar17 == null) {
                                try {
                                    objF21 = new lh7(q40.H(kz4.l), vy1.a0);
                                } catch (Throwable th3116) {
                                    objF21 = tn2.f(th3116);
                                }
                                if (a56.b(objF21)) {
                                    objF21 = null;
                                }
                                lh7VarG10 = (lh7) objF21;
                                if (lh7VarG10 != null) {
                                    lh7VarG10 = x78.G(iz5.b(Boolean.class));
                                }
                                kdVar17 = new kd(lh7VarG10, null);
                            }
                            aq1Var.g().put("focusable", new zo0("focusable", kdVar17, d1Var116));
                            d1 d1Var117 = d1.U;
                            Map map2116 = od.a;
                            kdVar18 = (kd) od.a().get(new Pair(iz5.a(Priority.class), Boolean.TRUE));
                            if (kdVar18 == null) {
                                try {
                                    objF32 = new lh7(q40.H(kz4.a(Priority.class, true, null)), vy1.b0);
                                } catch (Throwable th3117) {
                                    objF32 = tn2.f(th3117);
                                }
                                if (a56.b(objF32)) {
                                    objF32 = null;
                                }
                                lh7VarG21 = (lh7) objF32;
                                if (lh7VarG21 != null) {
                                    lh7VarG21 = x78.G(iz5.b(Priority.class));
                                }
                                kdVar18 = new kd(lh7VarG21, null);
                            }
                            aq1Var.g().put("priority", new zo0("priority", kdVar18, d1Var117));
                            d1 d1Var118 = d1.V;
                            Map map2117 = od.a;
                            kdVar19 = (kd) od.a().get(new Pair(iz5.a(CachePolicy.class), Boolean.TRUE));
                            if (kdVar19 == null) {
                                try {
                                    objF31 = new lh7(q40.H(kz4.a(CachePolicy.class, true, null)), iz1.y);
                                } catch (Throwable th3118) {
                                    objF31 = tn2.f(th3118);
                                }
                                if (a56.b(objF31)) {
                                    objF31 = null;
                                }
                                lh7VarG20 = (lh7) objF31;
                                if (lh7VarG20 != null) {
                                    lh7VarG20 = x78.G(iz5.b(CachePolicy.class));
                                }
                                kdVar19 = new kd(lh7VarG20, null);
                            }
                            aq1Var.g().put("cachePolicy", new zo0("cachePolicy", kdVar19, d1Var118));
                            d1 d1Var119 = d1.W;
                            Map map2118 = od.a;
                            kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
                            if (kdVar20 == null) {
                                try {
                                    objF22 = new lh7(q40.H(kz4.j), iz1.z);
                                } catch (Throwable th3119) {
                                    objF22 = tn2.f(th3119);
                                }
                                if (a56.b(objF22)) {
                                    objF22 = null;
                                }
                                lh7VarG11 = (lh7) objF22;
                                if (lh7VarG11 != null) {
                                    lh7VarG11 = x78.G(iz5.b(cls2));
                                }
                                kdVar20 = new kd(lh7VarG11, null);
                            }
                            aq1Var.g().put("recyclingKey", new zo0("recyclingKey", kdVar20, d1Var119));
                            d1 d1Var21 = d1.X;
                            Map map2119 = od.a;
                            kdVar21 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                            if (kdVar21 == null) {
                                try {
                                    objF23 = new lh7(q40.H(kz4.l), iz1.A);
                                } catch (Throwable th418) {
                                    objF23 = tn2.f(th418);
                                }
                                if (a56.b(objF23)) {
                                    objF23 = null;
                                }
                                lh7VarG12 = (lh7) objF23;
                                if (lh7VarG12 != null) {
                                    lh7VarG12 = x78.G(iz5.b(Boolean.class));
                                }
                                kdVar21 = new kd(lh7VarG12, null);
                            }
                            aq1Var.g().put("allowDownscaling", new zo0("allowDownscaling", kdVar21, d1Var21));
                            d1 d1Var1110 = d1.Y;
                            Map map314 = od.a;
                            kdVar22 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                            if (kdVar22 == null) {
                                try {
                                    objF24 = new lh7(q40.H(kz4.l), iz1.B);
                                } catch (Throwable th419) {
                                    objF24 = tn2.f(th419);
                                }
                                if (a56.b(objF24)) {
                                    objF24 = null;
                                }
                                lh7VarG13 = (lh7) objF24;
                                if (lh7VarG13 != null) {
                                    lh7VarG13 = x78.G(iz5.b(Boolean.class));
                                }
                                kdVar22 = new kd(lh7VarG13, null);
                            }
                            aq1Var.g().put("autoplay", new zo0("autoplay", kdVar22, d1Var1110));
                            d1 d1Var1111 = d1.Z;
                            Map map315 = od.a;
                            kdVar23 = (kd) od.a().get(new Pair(iz5.a(DecodeFormat.class), Boolean.TRUE));
                            if (kdVar23 == null) {
                                try {
                                    objF30 = new lh7(q40.H(kz4.a(DecodeFormat.class, true, null)), iz1.C);
                                } catch (Throwable th4110) {
                                    objF30 = tn2.f(th4110);
                                }
                                if (a56.b(objF30)) {
                                    objF30 = null;
                                }
                                lh7VarG19 = (lh7) objF30;
                                if (lh7VarG19 != null) {
                                    lh7VarG19 = x78.G(iz5.b(DecodeFormat.class));
                                }
                                kdVar23 = new kd(lh7VarG19, null);
                            }
                            aq1Var.g().put("decodeFormat", new zo0("decodeFormat", kdVar23, d1Var1111));
                            Map map316 = od.a;
                            kdVar24 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                            if (kdVar24 == null) {
                                try {
                                    objF29 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.V);
                                } catch (Throwable th4111) {
                                    objF29 = tn2.f(th4111);
                                }
                                if (a56.b(objF29)) {
                                    objF29 = null;
                                }
                                lh7VarG18 = (lh7) objF29;
                                if (lh7VarG18 != null) {
                                    lh7VarG18 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                }
                                kdVar24 = new kd(lh7VarG18, null);
                            }
                            kdVarArr = new kd[]{kdVar24};
                            hz1Var = new hz1(6);
                            if (t73.d(Unit.class, cls14)) {
                                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 3);
                            } else if (t73.d(Unit.class, cls17)) {
                                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 0);
                            } else if (t73.d(Unit.class, cls16)) {
                                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 1);
                            } else if (t73.d(Unit.class, cls15)) {
                                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 2);
                            } else if (t73.d(Unit.class, cls2)) {
                                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 4);
                            } else {
                                imVar2 = new im("startAnimating", kdVarArr, hz1Var, 1);
                            }
                            aq1Var.f().put("startAnimating", imVar2);
                            Map map317 = od.a;
                            kdVar25 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                            if (kdVar25 == null) {
                                try {
                                    objF28 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.W);
                                } catch (Throwable th4112) {
                                    objF28 = tn2.f(th4112);
                                }
                                if (a56.b(objF28)) {
                                    objF28 = null;
                                }
                                lh7VarG17 = (lh7) objF28;
                                if (lh7VarG17 != null) {
                                    lh7VarG17 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                }
                                kdVar25 = new kd(lh7VarG17, null);
                            }
                            kdVarArr2 = new kd[]{kdVar25};
                            hz1Var2 = new hz1(7);
                            if (t73.d(Unit.class, cls14)) {
                                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 3);
                            } else if (t73.d(Unit.class, cls17)) {
                                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 0);
                            } else if (t73.d(Unit.class, cls16)) {
                                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 1);
                            } else if (t73.d(Unit.class, cls15)) {
                                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 2);
                            } else if (t73.d(Unit.class, cls2)) {
                                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 4);
                            } else {
                                imVar3 = new im("stopAnimating", kdVarArr2, hz1Var2, 1);
                            }
                            aq1Var.f().put("stopAnimating", imVar3);
                            Map map318 = od.a;
                            kdVar26 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                            if (kdVar26 == null) {
                                try {
                                    objF27 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.X);
                                } catch (Throwable th4113) {
                                    objF27 = tn2.f(th4113);
                                }
                                if (a56.b(objF27)) {
                                    objF27 = null;
                                }
                                lh7VarG16 = (lh7) objF27;
                                if (lh7VarG16 != null) {
                                    lh7VarG16 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                }
                                kdVar26 = new kd(lh7VarG16, null);
                            }
                            kdVarArr3 = new kd[]{kdVar26};
                            hz1Var3 = new hz1(8);
                            if (t73.d(Unit.class, cls14)) {
                                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 3);
                            } else if (t73.d(Unit.class, cls17)) {
                                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 0);
                            } else if (t73.d(Unit.class, cls16)) {
                                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 1);
                            } else if (t73.d(Unit.class, cls15)) {
                                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 2);
                            } else if (t73.d(Unit.class, cls2)) {
                                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 4);
                            } else {
                                imVar4 = new im("lockResourceAsync", kdVarArr3, hz1Var3, 1);
                            }
                            aq1Var.f().put("lockResourceAsync", imVar4);
                            Map map319 = od.a;
                            kdVar27 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                            if (kdVar27 == null) {
                                try {
                                    objF26 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.T);
                                } catch (Throwable th4114) {
                                    objF26 = tn2.f(th4114);
                                }
                                if (a56.b(objF26)) {
                                    objF26 = null;
                                }
                                lh7VarG15 = (lh7) objF26;
                                if (lh7VarG15 != null) {
                                    lh7VarG15 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                }
                                kdVar27 = new kd(lh7VarG15, null);
                            }
                            kdVarArr4 = new kd[]{kdVar27};
                            hz1Var4 = new hz1(4);
                            if (t73.d(Unit.class, cls14)) {
                                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 3);
                            } else if (t73.d(Unit.class, cls17)) {
                                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 0);
                            } else if (t73.d(Unit.class, cls16)) {
                                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
                            } else if (t73.d(Unit.class, cls15)) {
                                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 2);
                            } else if (t73.d(Unit.class, cls2)) {
                                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 4);
                            } else {
                                imVar5 = new im("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
                            }
                            aq1Var.f().put("unlockResourceAsync", imVar5);
                            Map map3110 = od.a;
                            kdVar28 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
                            if (kdVar28 == null) {
                                try {
                                    objF25 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.U);
                                } catch (Throwable th4115) {
                                    objF25 = tn2.f(th4115);
                                }
                                if (a56.b(objF25)) {
                                    objF25 = null;
                                }
                                lh7VarG14 = (lh7) objF25;
                                if (lh7VarG14 != null) {
                                    lh7VarG14 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                                }
                                kdVar28 = new kd(lh7VarG14, null);
                            }
                            kdVarArr5 = new kd[]{kdVar28};
                            hz1Var5 = new hz1(5);
                            if (t73.d(Unit.class, cls14)) {
                                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 3);
                            } else if (t73.d(Unit.class, cls17)) {
                                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 0);
                            } else if (t73.d(Unit.class, cls16)) {
                                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 1);
                            } else if (t73.d(Unit.class, cls15)) {
                                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 2);
                            } else if (t73.d(Unit.class, cls2)) {
                                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 4);
                            } else {
                                imVar6 = new im("reloadAsync", kdVarArr5, hz1Var5, 1);
                            }
                            aq1Var.f().put("reloadAsync", imVar6);
                            aq1Var.g = new hz1(10);
                            aq1Var.f = new hz1(9);
                            lf4 lf4Var5 = lf4Var;
                            lf4Var5.q(aq1Var.e());
                            mf4 mf4VarM3 = lf4Var5.m();
                            xq7.w();
                            return mf4VarM3;
                        }
                    } catch (Throwable th51) {
                        th2 = th51;
                        cls7 = Drawable.class;
                        cls3 = Integer.class;
                    }
                } catch (Throwable th52) {
                    th2 = th52;
                    cls3 = Integer.class;
                    cls4 = SharedRef.class;
                    cls5 = Drawable.class;
                    cls6 = List.class;
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7VarG = (lh7) objF12;
                if (lh7VarG != null) {
                    lk3 lk3Var16 = lk3.c;
                    lk3[] lk3VarArr4 = {ek8.s(iz5.e(cls6, ek8.s(iz5.d(SourceMap.class)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls5)))), ek8.s(iz5.e(cls4, ek8.s(iz5.d(cls12))))};
                    jz5 jz5Var7 = iz5.a;
                    lh7VarG = x78.G(jz5Var7.j(jz5Var7.b(cls13), zk.x0(lk3VarArr4), true));
                }
                kdVar42 = new kd(lh7VarG, null);
            }
            aq1Var.g().put("source", new zo0("source", kdVar42, yy1Var));
            d1 d1Var1112 = d1.a0;
            Map map1110 = od.a;
            kdVar7 = (kd) od.a().get(new Pair(iz5.a(ContentFit.class), Boolean.TRUE));
            if (kdVar7 != null) {
                cls8 = ContentFit.class;
            } else {
                cls8 = ContentFit.class;
                try {
                    objF13 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.E);
                } catch (Throwable th2114) {
                    objF13 = tn2.f(th2114);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7VarG2 = (lh7) objF13;
                if (lh7VarG2 != null) {
                    lh7VarG2 = x78.G(iz5.b(cls8));
                }
                kdVar7 = new kd(lh7VarG2, null);
            }
            aq1Var.g().put("contentFit", new zo0("contentFit", kdVar7, d1Var1112));
            d1 d1Var1113 = d1.b0;
            Map map1111 = od.a;
            kdVar8 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
            if (kdVar8 == null) {
                try {
                    objF34 = new lh7(q40.H(kz4.a(cls8, true, null)), iz1.F);
                } catch (Throwable th2115) {
                    objF34 = tn2.f(th2115);
                }
                if (a56.b(objF34)) {
                    objF34 = null;
                }
                lh7VarG23 = (lh7) objF34;
                if (lh7VarG23 != null) {
                    lh7VarG23 = x78.G(iz5.b(cls8));
                }
                kdVar8 = new kd(lh7VarG23, null);
            }
            aq1Var.g().put("placeholderContentFit", new zo0("placeholderContentFit", kdVar8, d1Var1113));
            zy1 zy1Var19 = zy1.y;
            Map map1112 = od.a;
            kdVar9 = (kd) od.a().get(new Pair(iz5.a(ContentPosition.class), Boolean.TRUE));
            if (kdVar9 == null) {
                try {
                    cls9 = ContentPosition.class;
                    try {
                        objF14 = new lh7(q40.H(kz4.a(cls9, true, zs0.a)), iz1.G);
                    } catch (Throwable th2116) {
                        th3 = th2116;
                        objF14 = tn2.f(th3);
                    }
                } catch (Throwable th2117) {
                    th3 = th2117;
                    cls9 = ContentPosition.class;
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7VarG3 = (lh7) objF14;
                if (lh7VarG3 != null) {
                    lh7VarG3 = x78.G(iz5.b(cls9));
                }
                kdVar9 = new kd(lh7VarG3, null);
            }
            aq1Var.g().put("contentPosition", new zo0("contentPosition", kdVar9, zy1Var19));
            zy1 zy1Var110 = zy1.z;
            Map map1113 = od.a;
            kdVar10 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
            if (kdVar10 == null) {
                try {
                    objF15 = new lh7(q40.H(kz4.b), iz1.H);
                } catch (Throwable th2118) {
                    objF15 = tn2.f(th2118);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7VarG4 = (lh7) objF15;
                if (lh7VarG4 != null) {
                    lh7VarG4 = x78.G(iz5.b(cls3));
                }
                kdVar10 = new kd(lh7VarG4, null);
            }
            aq1Var.g().put("blurRadius", new zo0("blurRadius", kdVar10, zy1Var110));
            zy1 zy1Var111 = zy1.A;
            Map map1114 = od.a;
            kdVar11 = (kd) od.a().get(new Pair(iz5.a(ImageTransition.class), Boolean.TRUE));
            if (kdVar11 == null) {
                try {
                    cls10 = ImageTransition.class;
                    try {
                        objF16 = new lh7(q40.H(kz4.a(cls10, true, o23.a)), iz1.I);
                    } catch (Throwable th2119) {
                        th4 = th2119;
                        objF16 = tn2.f(th4);
                    }
                } catch (Throwable th21110) {
                    th4 = th21110;
                    cls10 = ImageTransition.class;
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7VarG5 = (lh7) objF16;
                if (lh7VarG5 != null) {
                    lh7VarG5 = x78.G(iz5.b(cls10));
                }
                kdVar11 = new kd(lh7VarG5, null);
            }
            aq1Var.g().put("transition", new zo0("transition", kdVar11, zy1Var111));
            zy1 zy1Var112 = zy1.B;
            Map map21110 = od.a;
            kdVar12 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
            if (kdVar12 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.b), iz1.J);
                } catch (Throwable th31110) {
                    objF17 = tn2.f(th31110);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7VarG6 = (lh7) objF17;
                if (lh7VarG6 != null) {
                    lh7VarG6 = x78.G(iz5.b(cls3));
                }
                kdVar12 = new kd(lh7VarG6, null);
            }
            aq1Var.g().put("tintColor", new zo0("tintColor", kdVar12, zy1Var112));
            zy1 zy1Var113 = zy1.C;
            Map map21111 = od.a;
            kdVar13 = (kd) od.a().get(new Pair(iz5.a(Map.class), Boolean.TRUE));
            if (kdVar13 == null) {
                try {
                    fz4 fz4Var6 = kz4.i;
                    hz4VarArr = new hz4[]{fz4Var6, fz4Var6};
                    cls11 = Map.class;
                    try {
                        objF33 = new lh7(q40.H(kz4.b(cls11, true, Arrays.asList(hz4VarArr))), iz1.K);
                    } catch (Throwable th31111) {
                        th5 = th31111;
                        objF33 = tn2.f(th5);
                    }
                } catch (Throwable th31112) {
                    th5 = th31112;
                    cls11 = Map.class;
                }
                if (a56.b(objF33)) {
                    objF33 = null;
                }
                lh7VarG22 = (lh7) objF33;
                if (lh7VarG22 != null) {
                    lk3 lk3Var17 = lk3.c;
                    lh7VarG22 = x78.G(iz5.c(cls11, ek8.s(iz5.d(cls2)), ek8.s(iz5.d(cls2))));
                }
                kdVar13 = new kd(lh7VarG22, null);
            }
            aq1Var.g().put("svgVariables", new zo0("svgVariables", kdVar13, zy1Var113));
            zy1 zy1Var114 = zy1.D;
            Map map21112 = od.a;
            kdVar14 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.TRUE));
            if (kdVar14 == null) {
                try {
                    objF18 = new lh7(q40.H(kz4.b(cls6, true, Arrays.asList(kz4.a(SourceMap.class, false, ft6.a)))), iz1.L);
                } catch (Throwable th31113) {
                    objF18 = tn2.f(th31113);
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7VarG7 = (lh7) objF18;
                if (lh7VarG7 != null) {
                    lk3 lk3Var18 = lk3.c;
                    lk3 lk3VarS4 = ek8.s(iz5.d(SourceMap.class));
                    jz5 jz5Var8 = iz5.a;
                    lh7VarG7 = x78.G(jz5Var8.j(jz5Var8.b(cls6), Collections.singletonList(lk3VarS4), true));
                }
                kdVar14 = new kd(lh7VarG7, null);
            }
            aq1Var.g().put("placeholder", new zo0("placeholder", kdVar14, zy1Var114));
            d1 d1Var1114 = d1.R;
            Map map21113 = od.a;
            kdVar15 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar15 == null) {
                try {
                    objF19 = new lh7(q40.H(kz4.l), vy1.Y);
                } catch (Throwable th31114) {
                    objF19 = tn2.f(th31114);
                }
                if (a56.b(objF19)) {
                    objF19 = null;
                }
                lh7VarG8 = (lh7) objF19;
                if (lh7VarG8 != null) {
                    lh7VarG8 = x78.G(iz5.b(Boolean.class));
                }
                kdVar15 = new kd(lh7VarG8, null);
            }
            aq1Var.g().put("accessible", new zo0("accessible", kdVar15, d1Var1114));
            d1 d1Var1115 = d1.S;
            Map map21114 = od.a;
            kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
            if (kdVar16 == null) {
                try {
                    objF20 = new lh7(q40.H(kz4.j), vy1.Z);
                } catch (Throwable th31115) {
                    objF20 = tn2.f(th31115);
                }
                if (a56.b(objF20)) {
                    objF20 = null;
                }
                lh7VarG9 = (lh7) objF20;
                if (lh7VarG9 != null) {
                    lh7VarG9 = x78.G(iz5.b(cls2));
                }
                kdVar16 = new kd(lh7VarG9, null);
            }
            aq1Var.g().put("accessibilityLabel", new zo0("accessibilityLabel", kdVar16, d1Var1115));
            d1 d1Var1116 = d1.T;
            Map map21115 = od.a;
            kdVar17 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar17 == null) {
                try {
                    objF21 = new lh7(q40.H(kz4.l), vy1.a0);
                } catch (Throwable th31116) {
                    objF21 = tn2.f(th31116);
                }
                if (a56.b(objF21)) {
                    objF21 = null;
                }
                lh7VarG10 = (lh7) objF21;
                if (lh7VarG10 != null) {
                    lh7VarG10 = x78.G(iz5.b(Boolean.class));
                }
                kdVar17 = new kd(lh7VarG10, null);
            }
            aq1Var.g().put("focusable", new zo0("focusable", kdVar17, d1Var1116));
            d1 d1Var1117 = d1.U;
            Map map21116 = od.a;
            kdVar18 = (kd) od.a().get(new Pair(iz5.a(Priority.class), Boolean.TRUE));
            if (kdVar18 == null) {
                try {
                    objF32 = new lh7(q40.H(kz4.a(Priority.class, true, null)), vy1.b0);
                } catch (Throwable th31117) {
                    objF32 = tn2.f(th31117);
                }
                if (a56.b(objF32)) {
                    objF32 = null;
                }
                lh7VarG21 = (lh7) objF32;
                if (lh7VarG21 != null) {
                    lh7VarG21 = x78.G(iz5.b(Priority.class));
                }
                kdVar18 = new kd(lh7VarG21, null);
            }
            aq1Var.g().put("priority", new zo0("priority", kdVar18, d1Var1117));
            d1 d1Var1118 = d1.V;
            Map map21117 = od.a;
            kdVar19 = (kd) od.a().get(new Pair(iz5.a(CachePolicy.class), Boolean.TRUE));
            if (kdVar19 == null) {
                try {
                    objF31 = new lh7(q40.H(kz4.a(CachePolicy.class, true, null)), iz1.y);
                } catch (Throwable th31118) {
                    objF31 = tn2.f(th31118);
                }
                if (a56.b(objF31)) {
                    objF31 = null;
                }
                lh7VarG20 = (lh7) objF31;
                if (lh7VarG20 != null) {
                    lh7VarG20 = x78.G(iz5.b(CachePolicy.class));
                }
                kdVar19 = new kd(lh7VarG20, null);
            }
            aq1Var.g().put("cachePolicy", new zo0("cachePolicy", kdVar19, d1Var1118));
            d1 d1Var1119 = d1.W;
            Map map21118 = od.a;
            kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.TRUE));
            if (kdVar20 == null) {
                try {
                    objF22 = new lh7(q40.H(kz4.j), iz1.z);
                } catch (Throwable th31119) {
                    objF22 = tn2.f(th31119);
                }
                if (a56.b(objF22)) {
                    objF22 = null;
                }
                lh7VarG11 = (lh7) objF22;
                if (lh7VarG11 != null) {
                    lh7VarG11 = x78.G(iz5.b(cls2));
                }
                kdVar20 = new kd(lh7VarG11, null);
            }
            aq1Var.g().put("recyclingKey", new zo0("recyclingKey", kdVar20, d1Var1119));
            d1 d1Var22 = d1.X;
            Map map21119 = od.a;
            kdVar21 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar21 == null) {
                try {
                    objF23 = new lh7(q40.H(kz4.l), iz1.A);
                } catch (Throwable th4116) {
                    objF23 = tn2.f(th4116);
                }
                if (a56.b(objF23)) {
                    objF23 = null;
                }
                lh7VarG12 = (lh7) objF23;
                if (lh7VarG12 != null) {
                    lh7VarG12 = x78.G(iz5.b(Boolean.class));
                }
                kdVar21 = new kd(lh7VarG12, null);
            }
            aq1Var.g().put("allowDownscaling", new zo0("allowDownscaling", kdVar21, d1Var22));
            d1 d1Var11110 = d1.Y;
            Map map3111 = od.a;
            kdVar22 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar22 == null) {
                try {
                    objF24 = new lh7(q40.H(kz4.l), iz1.B);
                } catch (Throwable th4117) {
                    objF24 = tn2.f(th4117);
                }
                if (a56.b(objF24)) {
                    objF24 = null;
                }
                lh7VarG13 = (lh7) objF24;
                if (lh7VarG13 != null) {
                    lh7VarG13 = x78.G(iz5.b(Boolean.class));
                }
                kdVar22 = new kd(lh7VarG13, null);
            }
            aq1Var.g().put("autoplay", new zo0("autoplay", kdVar22, d1Var11110));
            d1 d1Var11111 = d1.Z;
            Map map3112 = od.a;
            kdVar23 = (kd) od.a().get(new Pair(iz5.a(DecodeFormat.class), Boolean.TRUE));
            if (kdVar23 == null) {
                try {
                    objF30 = new lh7(q40.H(kz4.a(DecodeFormat.class, true, null)), iz1.C);
                } catch (Throwable th4118) {
                    objF30 = tn2.f(th4118);
                }
                if (a56.b(objF30)) {
                    objF30 = null;
                }
                lh7VarG19 = (lh7) objF30;
                if (lh7VarG19 != null) {
                    lh7VarG19 = x78.G(iz5.b(DecodeFormat.class));
                }
                kdVar23 = new kd(lh7VarG19, null);
            }
            aq1Var.g().put("decodeFormat", new zo0("decodeFormat", kdVar23, d1Var11111));
            Map map3113 = od.a;
            kdVar24 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
            if (kdVar24 == null) {
                try {
                    objF29 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.V);
                } catch (Throwable th4119) {
                    objF29 = tn2.f(th4119);
                }
                if (a56.b(objF29)) {
                    objF29 = null;
                }
                lh7VarG18 = (lh7) objF29;
                if (lh7VarG18 != null) {
                    lh7VarG18 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                }
                kdVar24 = new kd(lh7VarG18, null);
            }
            kdVarArr = new kd[]{kdVar24};
            hz1Var = new hz1(6);
            if (t73.d(Unit.class, cls14)) {
                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 3);
            } else if (t73.d(Unit.class, cls17)) {
                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 0);
            } else if (t73.d(Unit.class, cls16)) {
                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 1);
            } else if (t73.d(Unit.class, cls15)) {
                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 2);
            } else if (t73.d(Unit.class, cls2)) {
                imVar2 = new j30("startAnimating", kdVarArr, hz1Var, 4);
            } else {
                imVar2 = new im("startAnimating", kdVarArr, hz1Var, 1);
            }
            aq1Var.f().put("startAnimating", imVar2);
            Map map3114 = od.a;
            kdVar25 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
            if (kdVar25 == null) {
                try {
                    objF28 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.W);
                } catch (Throwable th41110) {
                    objF28 = tn2.f(th41110);
                }
                if (a56.b(objF28)) {
                    objF28 = null;
                }
                lh7VarG17 = (lh7) objF28;
                if (lh7VarG17 != null) {
                    lh7VarG17 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                }
                kdVar25 = new kd(lh7VarG17, null);
            }
            kdVarArr2 = new kd[]{kdVar25};
            hz1Var2 = new hz1(7);
            if (t73.d(Unit.class, cls14)) {
                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 3);
            } else if (t73.d(Unit.class, cls17)) {
                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 0);
            } else if (t73.d(Unit.class, cls16)) {
                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 1);
            } else if (t73.d(Unit.class, cls15)) {
                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 2);
            } else if (t73.d(Unit.class, cls2)) {
                imVar3 = new j30("stopAnimating", kdVarArr2, hz1Var2, 4);
            } else {
                imVar3 = new im("stopAnimating", kdVarArr2, hz1Var2, 1);
            }
            aq1Var.f().put("stopAnimating", imVar3);
            Map map3115 = od.a;
            kdVar26 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
            if (kdVar26 == null) {
                try {
                    objF27 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.X);
                } catch (Throwable th41111) {
                    objF27 = tn2.f(th41111);
                }
                if (a56.b(objF27)) {
                    objF27 = null;
                }
                lh7VarG16 = (lh7) objF27;
                if (lh7VarG16 != null) {
                    lh7VarG16 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                }
                kdVar26 = new kd(lh7VarG16, null);
            }
            kdVarArr3 = new kd[]{kdVar26};
            hz1Var3 = new hz1(8);
            if (t73.d(Unit.class, cls14)) {
                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 3);
            } else if (t73.d(Unit.class, cls17)) {
                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 0);
            } else if (t73.d(Unit.class, cls16)) {
                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 1);
            } else if (t73.d(Unit.class, cls15)) {
                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 2);
            } else if (t73.d(Unit.class, cls2)) {
                imVar4 = new j30("lockResourceAsync", kdVarArr3, hz1Var3, 4);
            } else {
                imVar4 = new im("lockResourceAsync", kdVarArr3, hz1Var3, 1);
            }
            aq1Var.f().put("lockResourceAsync", imVar4);
            Map map3116 = od.a;
            kdVar27 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
            if (kdVar27 == null) {
                try {
                    objF26 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.T);
                } catch (Throwable th41112) {
                    objF26 = tn2.f(th41112);
                }
                if (a56.b(objF26)) {
                    objF26 = null;
                }
                lh7VarG15 = (lh7) objF26;
                if (lh7VarG15 != null) {
                    lh7VarG15 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                }
                kdVar27 = new kd(lh7VarG15, null);
            }
            kdVarArr4 = new kd[]{kdVar27};
            hz1Var4 = new hz1(4);
            if (t73.d(Unit.class, cls14)) {
                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 3);
            } else if (t73.d(Unit.class, cls17)) {
                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 0);
            } else if (t73.d(Unit.class, cls16)) {
                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
            } else if (t73.d(Unit.class, cls15)) {
                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 2);
            } else if (t73.d(Unit.class, cls2)) {
                imVar5 = new j30("unlockResourceAsync", kdVarArr4, hz1Var4, 4);
            } else {
                imVar5 = new im("unlockResourceAsync", kdVarArr4, hz1Var4, 1);
            }
            aq1Var.f().put("unlockResourceAsync", imVar5);
            Map map3117 = od.a;
            kdVar28 = (kd) od.a().get(new Pair(iz5.a(ExpoImageViewWrapper.class), Boolean.FALSE));
            if (kdVar28 == null) {
                try {
                    objF25 = new lh7(q40.H(kz4.a(ExpoImageViewWrapper.class, false, null)), vy1.U);
                } catch (Throwable th41113) {
                    objF25 = tn2.f(th41113);
                }
                if (a56.b(objF25)) {
                    objF25 = null;
                }
                lh7VarG14 = (lh7) objF25;
                if (lh7VarG14 != null) {
                    lh7VarG14 = x78.G(iz5.d(ExpoImageViewWrapper.class));
                }
                kdVar28 = new kd(lh7VarG14, null);
            }
            kdVarArr5 = new kd[]{kdVar28};
            hz1Var5 = new hz1(5);
            if (t73.d(Unit.class, cls14)) {
                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 3);
            } else if (t73.d(Unit.class, cls17)) {
                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 0);
            } else if (t73.d(Unit.class, cls16)) {
                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 1);
            } else if (t73.d(Unit.class, cls15)) {
                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 2);
            } else if (t73.d(Unit.class, cls2)) {
                imVar6 = new j30("reloadAsync", kdVarArr5, hz1Var5, 4);
            } else {
                imVar6 = new im("reloadAsync", kdVarArr5, hz1Var5, 1);
            }
            aq1Var.f().put("reloadAsync", imVar6);
            aq1Var.g = new hz1(10);
            aq1Var.f = new hz1(9);
            lf4 lf4Var6 = lf4Var;
            lf4Var6.q(aq1Var.e());
            mf4 mf4VarM4 = lf4Var6.m();
            xq7.w();
            return mf4VarM4;
        } catch (Throwable th53) {
            xq7.w();
            throw th53;
        }
    }
}
