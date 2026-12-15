package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import io.sentry.a2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y44 extends o44 {
    public static final int[] X1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Y1;
    public static boolean Z1;
    public int A1;
    public int B1;
    public long C1;
    public int D1;
    public int E1;
    public int F1;
    public qg6 G1;
    public long H1;
    public boolean I1;
    public long J1;
    public int K1;
    public long L1;
    public nv7 M1;
    public nv7 N1;
    public int O1;
    public boolean P1;
    public int Q1;
    public x44 R1;
    public xt7 S1;
    public long T1;
    public long U1;
    public boolean V1;
    public int W1;
    public final Context f1;
    public final boolean g1;
    public final hv7 h1;
    public final int i1;
    public final boolean j1;
    public final zt7 k1;
    public final v40 l1;
    public final long m1;
    public final au7 n1;
    public final PriorityQueue o1;
    public a5 p1;
    public boolean q1;
    public boolean r1;
    public lv7 s1;
    public boolean t1;
    public int u1;
    public List v1;
    public Surface w1;
    public h45 x1;
    public zq6 y1;
    public boolean z1;

    /* JADX WARN: Illegal instructions before constructor call */
    public y44(w44 w44Var) {
        Context context = w44Var.a;
        super(context.getApplicationContext(), 2, w44Var.c, w44Var.e, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.f1 = applicationContext;
        this.i1 = w44Var.h;
        this.s1 = null;
        this.h1 = new hv7(w44Var.f, w44Var.g);
        this.g1 = this.s1 == null;
        this.k1 = new zt7(applicationContext, this, w44Var.d);
        this.l1 = new v40();
        this.j1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.y1 = zq6.c;
        this.A1 = 1;
        this.B1 = 0;
        this.M1 = nv7.d;
        this.Q1 = 0;
        this.N1 = null;
        this.O1 = -1000;
        this.T1 = -9223372036854775807L;
        this.U1 = -9223372036854775807L;
        this.o1 = new PriorityQueue();
        this.m1 = -9223372036854775807L;
        this.n1 = null;
        this.G1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0124 */
    /* JADX WARN: Code duplicated, block: B:102:0x0127 */
    /* JADX WARN: Code duplicated, block: B:105:0x0130 */
    /* JADX WARN: Code duplicated, block: B:106:0x0134 */
    /* JADX WARN: Code duplicated, block: B:109:0x013d */
    /* JADX WARN: Code duplicated, block: B:110:0x0141 */
    /* JADX WARN: Code duplicated, block: B:113:0x014a */
    /* JADX WARN: Code duplicated, block: B:114:0x014e */
    /* JADX WARN: Code duplicated, block: B:117:0x0157 */
    /* JADX WARN: Code duplicated, block: B:118:0x015b */
    /* JADX WARN: Code duplicated, block: B:121:0x0164 */
    /* JADX WARN: Code duplicated, block: B:122:0x0168 */
    /* JADX WARN: Code duplicated, block: B:125:0x0171 */
    /* JADX WARN: Code duplicated, block: B:126:0x0175 */
    /* JADX WARN: Code duplicated, block: B:129:0x017e */
    /* JADX WARN: Code duplicated, block: B:130:0x0182 */
    /* JADX WARN: Code duplicated, block: B:133:0x018b */
    /* JADX WARN: Code duplicated, block: B:134:0x018f */
    /* JADX WARN: Code duplicated, block: B:137:0x0198 */
    /* JADX WARN: Code duplicated, block: B:138:0x019c */
    /* JADX WARN: Code duplicated, block: B:141:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:142:0x01aa */
    /* JADX WARN: Code duplicated, block: B:145:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:146:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:149:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:153:0x01d0 */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:157:0x01de */
    /* JADX WARN: Code duplicated, block: B:158:0x01e2 */
    /* JADX WARN: Code duplicated, block: B:161:0x01ec */
    /* JADX WARN: Code duplicated, block: B:162:0x01f0 */
    /* JADX WARN: Code duplicated, block: B:165:0x01fa */
    /* JADX WARN: Code duplicated, block: B:166:0x01fe */
    /* JADX WARN: Code duplicated, block: B:169:0x0208 */
    /* JADX WARN: Code duplicated, block: B:170:0x020c */
    /* JADX WARN: Code duplicated, block: B:173:0x0216 */
    /* JADX WARN: Code duplicated, block: B:174:0x021a */
    /* JADX WARN: Code duplicated, block: B:177:0x0224 */
    /* JADX WARN: Code duplicated, block: B:178:0x0228 */
    /* JADX WARN: Code duplicated, block: B:181:0x0232 */
    /* JADX WARN: Code duplicated, block: B:182:0x0236 */
    /* JADX WARN: Code duplicated, block: B:185:0x0240 */
    /* JADX WARN: Code duplicated, block: B:186:0x0244 */
    /* JADX WARN: Code duplicated, block: B:189:0x024e */
    /* JADX WARN: Code duplicated, block: B:190:0x0252 */
    /* JADX WARN: Code duplicated, block: B:193:0x025c */
    /* JADX WARN: Code duplicated, block: B:194:0x0260 */
    /* JADX WARN: Code duplicated, block: B:197:0x026a */
    /* JADX WARN: Code duplicated, block: B:198:0x026e */
    /* JADX WARN: Code duplicated, block: B:201:0x0278 */
    /* JADX WARN: Code duplicated, block: B:202:0x027c */
    /* JADX WARN: Code duplicated, block: B:205:0x0286 */
    /* JADX WARN: Code duplicated, block: B:206:0x028a */
    /* JADX WARN: Code duplicated, block: B:209:0x0294 */
    /* JADX WARN: Code duplicated, block: B:210:0x0298 */
    /* JADX WARN: Code duplicated, block: B:213:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:214:0x02a6 */
    /* JADX WARN: Code duplicated, block: B:217:0x02b0 */
    /* JADX WARN: Code duplicated, block: B:218:0x02b4 */
    /* JADX WARN: Code duplicated, block: B:221:0x02be */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:225:0x02cc */
    /* JADX WARN: Code duplicated, block: B:226:0x02d0 */
    /* JADX WARN: Code duplicated, block: B:229:0x02da */
    /* JADX WARN: Code duplicated, block: B:230:0x02de */
    /* JADX WARN: Code duplicated, block: B:233:0x02e8 */
    /* JADX WARN: Code duplicated, block: B:234:0x02ec */
    /* JADX WARN: Code duplicated, block: B:237:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:238:0x02fa */
    /* JADX WARN: Code duplicated, block: B:241:0x0304 */
    /* JADX WARN: Code duplicated, block: B:242:0x0308 */
    /* JADX WARN: Code duplicated, block: B:245:0x0312 */
    /* JADX WARN: Code duplicated, block: B:246:0x0316 */
    /* JADX WARN: Code duplicated, block: B:249:0x0320 */
    /* JADX WARN: Code duplicated, block: B:250:0x0324 */
    /* JADX WARN: Code duplicated, block: B:253:0x032e */
    /* JADX WARN: Code duplicated, block: B:254:0x0332 */
    /* JADX WARN: Code duplicated, block: B:257:0x033c */
    /* JADX WARN: Code duplicated, block: B:258:0x0340 */
    /* JADX WARN: Code duplicated, block: B:261:0x034a */
    /* JADX WARN: Code duplicated, block: B:262:0x034e */
    /* JADX WARN: Code duplicated, block: B:265:0x0358 */
    /* JADX WARN: Code duplicated, block: B:266:0x035c */
    /* JADX WARN: Code duplicated, block: B:269:0x0366 */
    /* JADX WARN: Code duplicated, block: B:270:0x036a */
    /* JADX WARN: Code duplicated, block: B:273:0x0374 */
    /* JADX WARN: Code duplicated, block: B:274:0x0378 */
    /* JADX WARN: Code duplicated, block: B:277:0x0382 */
    /* JADX WARN: Code duplicated, block: B:278:0x0386 */
    /* JADX WARN: Code duplicated, block: B:281:0x0390 */
    /* JADX WARN: Code duplicated, block: B:282:0x0394 */
    /* JADX WARN: Code duplicated, block: B:285:0x039e */
    /* JADX WARN: Code duplicated, block: B:286:0x03a2 */
    /* JADX WARN: Code duplicated, block: B:289:0x03ac */
    /* JADX WARN: Code duplicated, block: B:290:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:293:0x03ba */
    /* JADX WARN: Code duplicated, block: B:294:0x03be */
    /* JADX WARN: Code duplicated, block: B:297:0x03c8 */
    /* JADX WARN: Code duplicated, block: B:298:0x03cc */
    /* JADX WARN: Code duplicated, block: B:301:0x03d6 */
    /* JADX WARN: Code duplicated, block: B:302:0x03da */
    /* JADX WARN: Code duplicated, block: B:305:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:306:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:309:0x03f2 */
    /* JADX WARN: Code duplicated, block: B:310:0x03f6 */
    /* JADX WARN: Code duplicated, block: B:313:0x0400 */
    /* JADX WARN: Code duplicated, block: B:314:0x0404 */
    /* JADX WARN: Code duplicated, block: B:317:0x040e */
    /* JADX WARN: Code duplicated, block: B:318:0x0412 */
    /* JADX WARN: Code duplicated, block: B:321:0x041c */
    /* JADX WARN: Code duplicated, block: B:322:0x0420 */
    /* JADX WARN: Code duplicated, block: B:325:0x042a */
    /* JADX WARN: Code duplicated, block: B:326:0x042e */
    /* JADX WARN: Code duplicated, block: B:329:0x0438 */
    /* JADX WARN: Code duplicated, block: B:330:0x043c */
    /* JADX WARN: Code duplicated, block: B:333:0x0446 */
    /* JADX WARN: Code duplicated, block: B:334:0x044a */
    /* JADX WARN: Code duplicated, block: B:337:0x0454 */
    /* JADX WARN: Code duplicated, block: B:338:0x0458 */
    /* JADX WARN: Code duplicated, block: B:341:0x0462 */
    /* JADX WARN: Code duplicated, block: B:342:0x0466 */
    /* JADX WARN: Code duplicated, block: B:345:0x0470 */
    /* JADX WARN: Code duplicated, block: B:346:0x0474 */
    /* JADX WARN: Code duplicated, block: B:349:0x047e */
    /* JADX WARN: Code duplicated, block: B:350:0x0482 */
    /* JADX WARN: Code duplicated, block: B:353:0x048c */
    /* JADX WARN: Code duplicated, block: B:354:0x0490 */
    /* JADX WARN: Code duplicated, block: B:357:0x049a */
    /* JADX WARN: Code duplicated, block: B:358:0x049e */
    /* JADX WARN: Code duplicated, block: B:361:0x04a8 */
    /* JADX WARN: Code duplicated, block: B:362:0x04ac */
    /* JADX WARN: Code duplicated, block: B:365:0x04b6 */
    /* JADX WARN: Code duplicated, block: B:366:0x04ba */
    /* JADX WARN: Code duplicated, block: B:369:0x04c4 */
    /* JADX WARN: Code duplicated, block: B:370:0x04c8 */
    /* JADX WARN: Code duplicated, block: B:373:0x04d2 */
    /* JADX WARN: Code duplicated, block: B:374:0x04d6 */
    /* JADX WARN: Code duplicated, block: B:377:0x04e0 */
    /* JADX WARN: Code duplicated, block: B:378:0x04e4 */
    /* JADX WARN: Code duplicated, block: B:381:0x04ee */
    /* JADX WARN: Code duplicated, block: B:382:0x04f2 */
    /* JADX WARN: Code duplicated, block: B:385:0x04fc */
    /* JADX WARN: Code duplicated, block: B:386:0x0500 */
    /* JADX WARN: Code duplicated, block: B:389:0x050a */
    /* JADX WARN: Code duplicated, block: B:390:0x050e */
    /* JADX WARN: Code duplicated, block: B:393:0x0518 */
    /* JADX WARN: Code duplicated, block: B:394:0x051c */
    /* JADX WARN: Code duplicated, block: B:397:0x0526 */
    /* JADX WARN: Code duplicated, block: B:398:0x052a */
    /* JADX WARN: Code duplicated, block: B:401:0x0534 */
    /* JADX WARN: Code duplicated, block: B:402:0x0538 */
    /* JADX WARN: Code duplicated, block: B:405:0x0542 */
    /* JADX WARN: Code duplicated, block: B:406:0x0546 */
    /* JADX WARN: Code duplicated, block: B:409:0x0550 */
    /* JADX WARN: Code duplicated, block: B:410:0x0554 */
    /* JADX WARN: Code duplicated, block: B:413:0x055e */
    /* JADX WARN: Code duplicated, block: B:414:0x0562 */
    /* JADX WARN: Code duplicated, block: B:417:0x056c */
    /* JADX WARN: Code duplicated, block: B:418:0x0570 */
    /* JADX WARN: Code duplicated, block: B:421:0x057a */
    /* JADX WARN: Code duplicated, block: B:422:0x057e */
    /* JADX WARN: Code duplicated, block: B:425:0x0588 */
    /* JADX WARN: Code duplicated, block: B:426:0x058c */
    /* JADX WARN: Code duplicated, block: B:429:0x0596 */
    /* JADX WARN: Code duplicated, block: B:430:0x059a */
    /* JADX WARN: Code duplicated, block: B:433:0x05a4 */
    /* JADX WARN: Code duplicated, block: B:434:0x05a8 */
    /* JADX WARN: Code duplicated, block: B:437:0x05b2 */
    /* JADX WARN: Code duplicated, block: B:438:0x05b6 */
    /* JADX WARN: Code duplicated, block: B:441:0x05c0 */
    /* JADX WARN: Code duplicated, block: B:442:0x05c4 */
    /* JADX WARN: Code duplicated, block: B:445:0x05ce */
    /* JADX WARN: Code duplicated, block: B:446:0x05d2 */
    /* JADX WARN: Code duplicated, block: B:449:0x05dc */
    /* JADX WARN: Code duplicated, block: B:450:0x05e0 */
    /* JADX WARN: Code duplicated, block: B:453:0x05ea */
    /* JADX WARN: Code duplicated, block: B:454:0x05ee */
    /* JADX WARN: Code duplicated, block: B:457:0x05f8 */
    /* JADX WARN: Code duplicated, block: B:458:0x05fc */
    /* JADX WARN: Code duplicated, block: B:461:0x0606 */
    /* JADX WARN: Code duplicated, block: B:462:0x060a */
    /* JADX WARN: Code duplicated, block: B:465:0x0614 */
    /* JADX WARN: Code duplicated, block: B:466:0x0618 */
    /* JADX WARN: Code duplicated, block: B:469:0x0622 */
    /* JADX WARN: Code duplicated, block: B:470:0x0626 */
    /* JADX WARN: Code duplicated, block: B:473:0x0630 */
    /* JADX WARN: Code duplicated, block: B:474:0x0634 */
    /* JADX WARN: Code duplicated, block: B:477:0x063e */
    /* JADX WARN: Code duplicated, block: B:478:0x0642 */
    /* JADX WARN: Code duplicated, block: B:481:0x064c */
    /* JADX WARN: Code duplicated, block: B:482:0x0650 */
    /* JADX WARN: Code duplicated, block: B:485:0x065a */
    /* JADX WARN: Code duplicated, block: B:486:0x065e */
    /* JADX WARN: Code duplicated, block: B:489:0x0668 */
    /* JADX WARN: Code duplicated, block: B:490:0x066c */
    /* JADX WARN: Code duplicated, block: B:493:0x0676 */
    /* JADX WARN: Code duplicated, block: B:494:0x067a */
    /* JADX WARN: Code duplicated, block: B:497:0x0684 */
    /* JADX WARN: Code duplicated, block: B:498:0x0688 */
    /* JADX WARN: Code duplicated, block: B:49:0x008b */
    /* JADX WARN: Code duplicated, block: B:501:0x0692 */
    /* JADX WARN: Code duplicated, block: B:502:0x0696 */
    /* JADX WARN: Code duplicated, block: B:505:0x06a0 */
    /* JADX WARN: Code duplicated, block: B:506:0x06a4 */
    /* JADX WARN: Code duplicated, block: B:509:0x06ae */
    /* JADX WARN: Code duplicated, block: B:50:0x008e */
    /* JADX WARN: Code duplicated, block: B:510:0x06b2 */
    /* JADX WARN: Code duplicated, block: B:513:0x06bc */
    /* JADX WARN: Code duplicated, block: B:514:0x06c0 */
    /* JADX WARN: Code duplicated, block: B:517:0x06ca */
    /* JADX WARN: Code duplicated, block: B:518:0x06ce */
    /* JADX WARN: Code duplicated, block: B:521:0x06d8 */
    /* JADX WARN: Code duplicated, block: B:522:0x06dc */
    /* JADX WARN: Code duplicated, block: B:525:0x06e6 */
    /* JADX WARN: Code duplicated, block: B:526:0x06ea */
    /* JADX WARN: Code duplicated, block: B:529:0x06f4 */
    /* JADX WARN: Code duplicated, block: B:530:0x06f8 */
    /* JADX WARN: Code duplicated, block: B:533:0x0702 */
    /* JADX WARN: Code duplicated, block: B:534:0x0706 */
    /* JADX WARN: Code duplicated, block: B:537:0x0710 */
    /* JADX WARN: Code duplicated, block: B:538:0x0714 */
    /* JADX WARN: Code duplicated, block: B:541:0x071e */
    /* JADX WARN: Code duplicated, block: B:542:0x0722 */
    /* JADX WARN: Code duplicated, block: B:545:0x072c */
    /* JADX WARN: Code duplicated, block: B:546:0x0730 */
    /* JADX WARN: Code duplicated, block: B:549:0x073a */
    /* JADX WARN: Code duplicated, block: B:552:0x0744 */
    /* JADX WARN: Code duplicated, block: B:553:0x0747 */
    /* JADX WARN: Code duplicated, block: B:556:0x0751 */
    /* JADX WARN: Code duplicated, block: B:557:0x0754 */
    /* JADX WARN: Code duplicated, block: B:55:0x009d */
    /* JADX WARN: Code duplicated, block: B:560:0x075e */
    /* JADX WARN: Code duplicated, block: B:561:0x0762 */
    /* JADX WARN: Code duplicated, block: B:564:0x076c */
    /* JADX WARN: Code duplicated, block: B:565:0x0770 */
    /* JADX WARN: Code duplicated, block: B:568:0x077a */
    /* JADX WARN: Code duplicated, block: B:569:0x077e */
    /* JADX WARN: Code duplicated, block: B:572:0x0788 */
    /* JADX WARN: Code duplicated, block: B:573:0x078c */
    /* JADX WARN: Code duplicated, block: B:576:0x0796 */
    /* JADX WARN: Code duplicated, block: B:577:0x079a */
    /* JADX WARN: Code duplicated, block: B:580:0x07a4 */
    /* JADX WARN: Code duplicated, block: B:581:0x07a8 */
    /* JADX WARN: Code duplicated, block: B:584:0x07b2 */
    /* JADX WARN: Code duplicated, block: B:585:0x07b6 */
    /* JADX WARN: Code duplicated, block: B:588:0x07c0 */
    /* JADX WARN: Code duplicated, block: B:589:0x07c4 */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab */
    /* JADX WARN: Code duplicated, block: B:592:0x07ce */
    /* JADX WARN: Code duplicated, block: B:593:0x07d2 */
    /* JADX WARN: Code duplicated, block: B:596:0x07dc */
    /* JADX WARN: Code duplicated, block: B:597:0x07e0 */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae */
    /* JADX WARN: Code duplicated, block: B:600:0x07ea */
    /* JADX WARN: Code duplicated, block: B:601:0x07ee */
    /* JADX WARN: Code duplicated, block: B:604:0x07f8 */
    /* JADX WARN: Code duplicated, block: B:605:0x07fc */
    /* JADX WARN: Code duplicated, block: B:608:0x0806 */
    /* JADX WARN: Code duplicated, block: B:609:0x080a */
    /* JADX WARN: Code duplicated, block: B:612:0x0814 */
    /* JADX WARN: Code duplicated, block: B:613:0x0818 */
    /* JADX WARN: Code duplicated, block: B:616:0x0822 */
    /* JADX WARN: Code duplicated, block: B:617:0x0826 */
    /* JADX WARN: Code duplicated, block: B:620:0x0830 */
    /* JADX WARN: Code duplicated, block: B:621:0x0834 */
    /* JADX WARN: Code duplicated, block: B:624:0x083e */
    /* JADX WARN: Code duplicated, block: B:625:0x0842 */
    /* JADX WARN: Code duplicated, block: B:628:0x084c */
    /* JADX WARN: Code duplicated, block: B:629:0x084f */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:632:0x0859 */
    /* JADX WARN: Code duplicated, block: B:633:0x085b */
    /* JADX WARN: Code duplicated, block: B:636:0x0865 */
    /* JADX WARN: Code duplicated, block: B:637:0x0867 */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba */
    /* JADX WARN: Code duplicated, block: B:640:0x0871 */
    /* JADX WARN: Code duplicated, block: B:641:0x0873 */
    /* JADX WARN: Code duplicated, block: B:644:0x087d */
    /* JADX WARN: Code duplicated, block: B:645:0x087f */
    /* JADX WARN: Code duplicated, block: B:648:0x0889 */
    /* JADX WARN: Code duplicated, block: B:649:0x088b */
    /* JADX WARN: Code duplicated, block: B:652:0x0895 */
    /* JADX WARN: Code duplicated, block: B:653:0x0897 */
    /* JADX WARN: Code duplicated, block: B:656:0x08a1 */
    /* JADX WARN: Code duplicated, block: B:657:0x08a3 */
    /* JADX WARN: Code duplicated, block: B:660:0x08ad */
    /* JADX WARN: Code duplicated, block: B:662:0x08b1 */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:682:? */
    /* JADX WARN: Code duplicated, block: B:683:? */
    /* JADX WARN: Code duplicated, block: B:684:? */
    /* JADX WARN: Code duplicated, block: B:685:? */
    /* JADX WARN: Code duplicated, block: B:686:? */
    /* JADX WARN: Code duplicated, block: B:687:? */
    /* JADX WARN: Code duplicated, block: B:688:? */
    /* JADX WARN: Code duplicated, block: B:689:? */
    /* JADX WARN: Code duplicated, block: B:690:? */
    /* JADX WARN: Code duplicated, block: B:691:? */
    /* JADX WARN: Code duplicated, block: B:692:? */
    /* JADX WARN: Code duplicated, block: B:693:? */
    /* JADX WARN: Code duplicated, block: B:694:? */
    /* JADX WARN: Code duplicated, block: B:695:? */
    /* JADX WARN: Code duplicated, block: B:696:? */
    /* JADX WARN: Code duplicated, block: B:697:? */
    /* JADX WARN: Code duplicated, block: B:698:? */
    /* JADX WARN: Code duplicated, block: B:699:? */
    /* JADX WARN: Code duplicated, block: B:700:? */
    /* JADX WARN: Code duplicated, block: B:701:? */
    /* JADX WARN: Code duplicated, block: B:702:? */
    /* JADX WARN: Code duplicated, block: B:703:? */
    /* JADX WARN: Code duplicated, block: B:704:? */
    /* JADX WARN: Code duplicated, block: B:705:? */
    /* JADX WARN: Code duplicated, block: B:706:? */
    /* JADX WARN: Code duplicated, block: B:707:? */
    /* JADX WARN: Code duplicated, block: B:708:? */
    /* JADX WARN: Code duplicated, block: B:709:? */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce */
    /* JADX WARN: Code duplicated, block: B:710:? */
    /* JADX WARN: Code duplicated, block: B:711:? */
    /* JADX WARN: Code duplicated, block: B:712:? */
    /* JADX WARN: Code duplicated, block: B:713:? */
    /* JADX WARN: Code duplicated, block: B:714:? */
    /* JADX WARN: Code duplicated, block: B:715:? */
    /* JADX WARN: Code duplicated, block: B:716:? */
    /* JADX WARN: Code duplicated, block: B:717:? */
    /* JADX WARN: Code duplicated, block: B:718:? */
    /* JADX WARN: Code duplicated, block: B:719:? */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:720:? */
    /* JADX WARN: Code duplicated, block: B:721:? */
    /* JADX WARN: Code duplicated, block: B:722:? */
    /* JADX WARN: Code duplicated, block: B:723:? */
    /* JADX WARN: Code duplicated, block: B:724:? */
    /* JADX WARN: Code duplicated, block: B:725:? */
    /* JADX WARN: Code duplicated, block: B:726:? */
    /* JADX WARN: Code duplicated, block: B:727:? */
    /* JADX WARN: Code duplicated, block: B:728:? */
    /* JADX WARN: Code duplicated, block: B:729:? */
    /* JADX WARN: Code duplicated, block: B:730:? */
    /* JADX WARN: Code duplicated, block: B:731:? */
    /* JADX WARN: Code duplicated, block: B:732:? */
    /* JADX WARN: Code duplicated, block: B:733:? */
    /* JADX WARN: Code duplicated, block: B:734:? */
    /* JADX WARN: Code duplicated, block: B:735:? */
    /* JADX WARN: Code duplicated, block: B:736:? */
    /* JADX WARN: Code duplicated, block: B:737:? */
    /* JADX WARN: Code duplicated, block: B:738:? */
    /* JADX WARN: Code duplicated, block: B:739:? */
    /* JADX WARN: Code duplicated, block: B:740:? */
    /* JADX WARN: Code duplicated, block: B:741:? */
    /* JADX WARN: Code duplicated, block: B:742:? */
    /* JADX WARN: Code duplicated, block: B:743:? */
    /* JADX WARN: Code duplicated, block: B:744:? */
    /* JADX WARN: Code duplicated, block: B:745:? */
    /* JADX WARN: Code duplicated, block: B:746:? */
    /* JADX WARN: Code duplicated, block: B:747:? */
    /* JADX WARN: Code duplicated, block: B:748:? */
    /* JADX WARN: Code duplicated, block: B:749:? */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:750:? */
    /* JADX WARN: Code duplicated, block: B:751:? */
    /* JADX WARN: Code duplicated, block: B:752:? */
    /* JADX WARN: Code duplicated, block: B:753:? */
    /* JADX WARN: Code duplicated, block: B:754:? */
    /* JADX WARN: Code duplicated, block: B:755:? */
    /* JADX WARN: Code duplicated, block: B:756:? */
    /* JADX WARN: Code duplicated, block: B:757:? */
    /* JADX WARN: Code duplicated, block: B:758:? */
    /* JADX WARN: Code duplicated, block: B:759:? */
    /* JADX WARN: Code duplicated, block: B:75:0x00db */
    /* JADX WARN: Code duplicated, block: B:760:? */
    /* JADX WARN: Code duplicated, block: B:761:? */
    /* JADX WARN: Code duplicated, block: B:762:? */
    /* JADX WARN: Code duplicated, block: B:763:? */
    /* JADX WARN: Code duplicated, block: B:764:? */
    /* JADX WARN: Code duplicated, block: B:765:? */
    /* JADX WARN: Code duplicated, block: B:766:? */
    /* JADX WARN: Code duplicated, block: B:767:? */
    /* JADX WARN: Code duplicated, block: B:768:? */
    /* JADX WARN: Code duplicated, block: B:769:? */
    /* JADX WARN: Code duplicated, block: B:770:? */
    /* JADX WARN: Code duplicated, block: B:771:? */
    /* JADX WARN: Code duplicated, block: B:772:? */
    /* JADX WARN: Code duplicated, block: B:773:? */
    /* JADX WARN: Code duplicated, block: B:774:? */
    /* JADX WARN: Code duplicated, block: B:775:? */
    /* JADX WARN: Code duplicated, block: B:776:? */
    /* JADX WARN: Code duplicated, block: B:777:? */
    /* JADX WARN: Code duplicated, block: B:778:? */
    /* JADX WARN: Code duplicated, block: B:779:? */
    /* JADX WARN: Code duplicated, block: B:780:? */
    /* JADX WARN: Code duplicated, block: B:781:? */
    /* JADX WARN: Code duplicated, block: B:782:? */
    /* JADX WARN: Code duplicated, block: B:783:? */
    /* JADX WARN: Code duplicated, block: B:784:? */
    /* JADX WARN: Code duplicated, block: B:785:? */
    /* JADX WARN: Code duplicated, block: B:786:? */
    /* JADX WARN: Code duplicated, block: B:787:? */
    /* JADX WARN: Code duplicated, block: B:788:? */
    /* JADX WARN: Code duplicated, block: B:789:? */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:790:? */
    /* JADX WARN: Code duplicated, block: B:791:? */
    /* JADX WARN: Code duplicated, block: B:792:? */
    /* JADX WARN: Code duplicated, block: B:793:? */
    /* JADX WARN: Code duplicated, block: B:794:? */
    /* JADX WARN: Code duplicated, block: B:795:? */
    /* JADX WARN: Code duplicated, block: B:796:? */
    /* JADX WARN: Code duplicated, block: B:797:? */
    /* JADX WARN: Code duplicated, block: B:798:? */
    /* JADX WARN: Code duplicated, block: B:799:? */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:800:? */
    /* JADX WARN: Code duplicated, block: B:801:? */
    /* JADX WARN: Code duplicated, block: B:802:? */
    /* JADX WARN: Code duplicated, block: B:803:? */
    /* JADX WARN: Code duplicated, block: B:804:? */
    /* JADX WARN: Code duplicated, block: B:805:? */
    /* JADX WARN: Code duplicated, block: B:806:? */
    /* JADX WARN: Code duplicated, block: B:807:? */
    /* JADX WARN: Code duplicated, block: B:808:? */
    /* JADX WARN: Code duplicated, block: B:809:? */
    /* JADX WARN: Code duplicated, block: B:810:? */
    /* JADX WARN: Code duplicated, block: B:811:? */
    /* JADX WARN: Code duplicated, block: B:812:? */
    /* JADX WARN: Code duplicated, block: B:813:? */
    /* JADX WARN: Code duplicated, block: B:814:? */
    /* JADX WARN: Code duplicated, block: B:815:? */
    /* JADX WARN: Code duplicated, block: B:816:? */
    /* JADX WARN: Code duplicated, block: B:817:? */
    /* JADX WARN: Code duplicated, block: B:818:? */
    /* JADX WARN: Code duplicated, block: B:819:? */
    /* JADX WARN: Code duplicated, block: B:820:? */
    /* JADX WARN: Code duplicated, block: B:821:? */
    /* JADX WARN: Code duplicated, block: B:822:? */
    /* JADX WARN: Code duplicated, block: B:823:? */
    /* JADX WARN: Code duplicated, block: B:824:? */
    /* JADX WARN: Code duplicated, block: B:825:? */
    /* JADX WARN: Code duplicated, block: B:826:? */
    /* JADX WARN: Code duplicated, block: B:827:? */
    /* JADX WARN: Code duplicated, block: B:828:? */
    /* JADX WARN: Code duplicated, block: B:829:? */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef */
    /* JADX WARN: Code duplicated, block: B:830:? */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc */
    /* JADX WARN: Code duplicated, block: B:90:0x0105 */
    /* JADX WARN: Code duplicated, block: B:91:0x0107 */
    /* JADX WARN: Code duplicated, block: B:94:0x0110 */
    /* JADX WARN: Code duplicated, block: B:96:0x0114 */
    /* JADX WARN: Code duplicated, block: B:98:0x0118 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean D0(String str) {
        String str2;
        byte b;
        String str3;
        byte b2;
        boolean z = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (y44.class) {
            try {
                if (!Y1) {
                    int i = Build.VERSION.SDK_INT;
                    byte b3 = 28;
                    if (i <= 28) {
                        String str4 = Build.DEVICE;
                        str4.getClass();
                        switch (str4.hashCode()) {
                            case -1339091551:
                                b2 = !str4.equals("dangal") ? (byte) -1 : (byte) 0;
                                break;
                            case -1220081023:
                                b2 = !str4.equals("dangalFHD") ? (byte) -1 : (byte) 1;
                                break;
                            case -1220066608:
                                b2 = !str4.equals("dangalUHD") ? (byte) -1 : (byte) 2;
                                break;
                            case -1012436106:
                                b2 = !str4.equals("oneday") ? (byte) -1 : (byte) 3;
                                break;
                            case -760312546:
                                b2 = !str4.equals("aquaman") ? (byte) -1 : (byte) 4;
                                break;
                            case -64886864:
                                b2 = !str4.equals("magnolia") ? (byte) -1 : (byte) 5;
                                break;
                            case 3415681:
                                b2 = !str4.equals("once") ? (byte) -1 : (byte) 6;
                                break;
                            case 825323514:
                                b2 = !str4.equals("machuca") ? (byte) -1 : (byte) 7;
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        switch (b2) {
                            default:
                                if (i <= 27 || !"HWEML".equals(Build.DEVICE)) {
                                    str2 = Build.MODEL;
                                    str2.getClass();
                                    switch (str2.hashCode()) {
                                        case -349662828:
                                            if (!str2.equals("AFTJMST12")) {
                                                b = 0;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case -321033677:
                                            if (!str2.equals("AFTKMST12")) {
                                                b = 1;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 2006354:
                                            if (!str2.equals("AFTA")) {
                                                b = 2;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 2006367:
                                            if (!str2.equals("AFTN")) {
                                                b = 3;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 2006371:
                                            if (!str2.equals("AFTR")) {
                                                b = 4;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 1785421873:
                                            if (!str2.equals("AFTEU011")) {
                                                b = 5;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 1785421876:
                                            if (!str2.equals("AFTEU014")) {
                                                b = 6;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 1798172390:
                                            if (!str2.equals("AFTSO001")) {
                                                b = 7;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        case 2119412532:
                                            if (!str2.equals("AFTEUFF014")) {
                                                b = 8;
                                            } else {
                                                b = -1;
                                            }
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    switch (b) {
                                        default:
                                            if (i <= 26) {
                                                str3 = Build.DEVICE;
                                                str3.getClass();
                                                switch (str3.hashCode()) {
                                                    case -2144781245:
                                                        if (!str3.equals("GIONEE_SWW1609")) {
                                                            b3 = 0;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -2144781185:
                                                        if (!str3.equals("GIONEE_SWW1627")) {
                                                            b3 = 1;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -2144781160:
                                                        if (!str3.equals("GIONEE_SWW1631")) {
                                                            b3 = 2;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -2097309513:
                                                        if (!str3.equals("K50a40")) {
                                                            b3 = 3;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -2022874474:
                                                        if (!str3.equals("CP8676_I02")) {
                                                            b3 = 4;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1978993182:
                                                        if (!str3.equals("NX541J")) {
                                                            b3 = 5;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1978990237:
                                                        if (!str3.equals("NX573J")) {
                                                            b3 = 6;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1936688988:
                                                        if (!str3.equals("PGN528")) {
                                                            b3 = 7;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1936688066:
                                                        if (!str3.equals("PGN610")) {
                                                            b3 = 8;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1936688065:
                                                        if (!str3.equals("PGN611")) {
                                                            b3 = 9;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1931988508:
                                                        if (!str3.equals("AquaPowerM")) {
                                                            b3 = 10;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1885099851:
                                                        if (!str3.equals("RAIJIN")) {
                                                            b3 = 11;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1696512866:
                                                        if (!str3.equals("XT1663")) {
                                                            b3 = 12;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1680025915:
                                                        if (!str3.equals("ComioS1")) {
                                                            b3 = 13;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1615810839:
                                                        if (!str3.equals("Phantom6")) {
                                                            b3 = 14;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1600724499:
                                                        if (!str3.equals("pacificrim")) {
                                                            b3 = 15;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1554255044:
                                                        if (!str3.equals("vernee_M5")) {
                                                            b3 = 16;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1481772737:
                                                        if (!str3.equals("panell_dl")) {
                                                            b3 = 17;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1481772730:
                                                        if (!str3.equals("panell_ds")) {
                                                            b3 = 18;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1481772729:
                                                        if (!str3.equals("panell_dt")) {
                                                            b3 = 19;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1320080169:
                                                        if (!str3.equals("GiONEE_GBL7319")) {
                                                            b3 = 20;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1217592143:
                                                        if (!str3.equals("BRAVIA_ATV2")) {
                                                            b3 = 21;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1180384755:
                                                        if (!str3.equals("iris60")) {
                                                            b3 = 22;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1139198265:
                                                        if (!str3.equals("Slate_Pro")) {
                                                            b3 = 23;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -1052835013:
                                                        if (!str3.equals("namath")) {
                                                            b3 = 24;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -993250464:
                                                        if (!str3.equals("A10-70F")) {
                                                            b3 = 25;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -993250458:
                                                        if (!str3.equals("A10-70L")) {
                                                            b3 = 26;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -965403638:
                                                        if (!str3.equals("s905x018")) {
                                                            b3 = 27;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -958336948:
                                                        if (!str3.equals("ELUGA_Ray_X")) {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -879245230:
                                                        if (!str3.equals("tcl_eu")) {
                                                            b3 = 29;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -842500323:
                                                        if (!str3.equals("nicklaus_f")) {
                                                            b3 = 30;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -821392978:
                                                        if (!str3.equals("A7000-a")) {
                                                            b3 = 31;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -797483286:
                                                        if (!str3.equals("SVP-DTV15")) {
                                                            b3 = 32;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -794946968:
                                                        if (!str3.equals("watson")) {
                                                            b3 = 33;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -788334647:
                                                        if (!str3.equals("whyred")) {
                                                            b3 = 34;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -782144577:
                                                        if (!str3.equals("OnePlus5T")) {
                                                            b3 = 35;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -575125681:
                                                        if (!str3.equals("GiONEE_CBL7513")) {
                                                            b3 = 36;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -521118391:
                                                        if (!str3.equals("GIONEE_GBL7360")) {
                                                            b3 = 37;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -430914369:
                                                        if (!str3.equals("Pixi4-7_3G")) {
                                                            b3 = 38;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -290434366:
                                                        if (!str3.equals("taido_row")) {
                                                            b3 = 39;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -282781963:
                                                        if (!str3.equals("BLACK-1X")) {
                                                            b3 = 40;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -277133239:
                                                        if (!str3.equals("Z12_PRO")) {
                                                            b3 = 41;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -173639913:
                                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                                            b3 = 42;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case -56598463:
                                                        if (!str3.equals("woods_fn")) {
                                                            b3 = 43;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2126:
                                                        if (!str3.equals("C1")) {
                                                            b3 = 44;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2564:
                                                        if (!str3.equals("Q5")) {
                                                            b3 = 45;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2715:
                                                        if (!str3.equals("V1")) {
                                                            b3 = 46;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2719:
                                                        if (!str3.equals("V5")) {
                                                            b3 = 47;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 3091:
                                                        if (!str3.equals("b5")) {
                                                            b3 = 48;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 3483:
                                                        if (!str3.equals("mh")) {
                                                            b3 = 49;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 73405:
                                                        if (!str3.equals("JGZ")) {
                                                            b3 = 50;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 75537:
                                                        if (!str3.equals("M04")) {
                                                            b3 = 51;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 75739:
                                                        if (!str3.equals("M5c")) {
                                                            b3 = 52;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 76779:
                                                        if (!str3.equals("MX6")) {
                                                            b3 = 53;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 78669:
                                                        if (!str3.equals("P85")) {
                                                            b3 = 54;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 79305:
                                                        if (!str3.equals("PLE")) {
                                                            b3 = 55;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 80618:
                                                        if (!str3.equals("QX1")) {
                                                            b3 = 56;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 88274:
                                                        if (!str3.equals("Z80")) {
                                                            b3 = 57;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 98846:
                                                        if (!str3.equals("cv1")) {
                                                            b3 = 58;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 98848:
                                                        if (!str3.equals("cv3")) {
                                                            b3 = 59;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 99329:
                                                        if (!str3.equals("deb")) {
                                                            b3 = 60;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 101481:
                                                        if (!str3.equals("flo")) {
                                                            b3 = 61;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1513190:
                                                        if (!str3.equals("1601")) {
                                                            b3 = 62;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1514184:
                                                        if (!str3.equals("1713")) {
                                                            b3 = 63;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1514185:
                                                        if (!str3.equals("1714")) {
                                                            b3 = 64;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2133089:
                                                        if (!str3.equals("F01H")) {
                                                            b3 = 65;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2133091:
                                                        if (!str3.equals("F01J")) {
                                                            b3 = 66;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2133120:
                                                        if (!str3.equals("F02H")) {
                                                            b3 = 67;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2133151:
                                                        if (!str3.equals("F03H")) {
                                                            b3 = 68;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2133182:
                                                        if (!str3.equals("F04H")) {
                                                            b3 = 69;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2133184:
                                                        if (!str3.equals("F04J")) {
                                                            b3 = 70;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2436959:
                                                        if (!str3.equals("P681")) {
                                                            b3 = 71;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2463773:
                                                        if (!str3.equals("Q350")) {
                                                            b3 = 72;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2464648:
                                                        if (!str3.equals("Q427")) {
                                                            b3 = 73;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2689555:
                                                        if (!str3.equals("XE2X")) {
                                                            b3 = 74;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 3154429:
                                                        if (!str3.equals("fugu")) {
                                                            b3 = 75;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 3284551:
                                                        if (!str3.equals("kate")) {
                                                            b3 = 76;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 3351335:
                                                        if (!str3.equals("mido")) {
                                                            b3 = 77;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 3386211:
                                                        if (!str3.equals("p212")) {
                                                            b3 = 78;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 41325051:
                                                        if (!str3.equals("MEIZU_M5")) {
                                                            b3 = 79;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 51349633:
                                                        if (!str3.equals("601LV")) {
                                                            b3 = 80;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 51350594:
                                                        if (!str3.equals("602LV")) {
                                                            b3 = 81;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 55178625:
                                                        if (!str3.equals("Aura_Note_2")) {
                                                            b3 = 82;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 61542055:
                                                        if (!str3.equals("A1601")) {
                                                            b3 = 83;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 65355429:
                                                        if (!str3.equals("E5643")) {
                                                            b3 = 84;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66214468:
                                                        if (!str3.equals("F3111")) {
                                                            b3 = 85;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66214470:
                                                        if (!str3.equals("F3113")) {
                                                            b3 = 86;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66214473:
                                                        if (!str3.equals("F3116")) {
                                                            b3 = 87;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66215429:
                                                        if (!str3.equals("F3211")) {
                                                            b3 = 88;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66215431:
                                                        if (!str3.equals("F3213")) {
                                                            b3 = 89;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66215433:
                                                        if (!str3.equals("F3215")) {
                                                            b3 = 90;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 66216390:
                                                        if (!str3.equals("F3311")) {
                                                            b3 = 91;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 76402249:
                                                        if (!str3.equals("PRO7S")) {
                                                            b3 = 92;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 76404105:
                                                        if (!str3.equals("Q4260")) {
                                                            b3 = 93;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 76404911:
                                                        if (!str3.equals("Q4310")) {
                                                            b3 = 94;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 80963634:
                                                        if (!str3.equals("V23GB")) {
                                                            b3 = 95;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 82882791:
                                                        if (!str3.equals("X3_HK")) {
                                                            b3 = 96;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 98715550:
                                                        if (!str3.equals("i9031")) {
                                                            b3 = 97;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 101370885:
                                                        if (!str3.equals("l5460")) {
                                                            b3 = 98;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 102844228:
                                                        if (!str3.equals("le_x6")) {
                                                            b3 = 99;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 165221241:
                                                        if (!str3.equals("A2016a40")) {
                                                            b3 = 100;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 182191441:
                                                        if (!str3.equals("CPY83_I00")) {
                                                            b3 = 101;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 245388979:
                                                        if (!str3.equals("marino_f")) {
                                                            b3 = 102;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 287431619:
                                                        if (!str3.equals("griffin")) {
                                                            b3 = 103;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 307593612:
                                                        if (!str3.equals("A7010a48")) {
                                                            b3 = 104;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 308517133:
                                                        if (!str3.equals("A7020a48")) {
                                                            b3 = 105;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 316215098:
                                                        if (!str3.equals("TB3-730F")) {
                                                            b3 = 106;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 316215116:
                                                        if (!str3.equals("TB3-730X")) {
                                                            b3 = 107;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 316246811:
                                                        if (!str3.equals("TB3-850F")) {
                                                            b3 = 108;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 316246818:
                                                        if (!str3.equals("TB3-850M")) {
                                                            b3 = 109;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 407160593:
                                                        if (!str3.equals("Pixi5-10_4G")) {
                                                            b3 = 110;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 507412548:
                                                        if (!str3.equals("QM16XE_U")) {
                                                            b3 = 111;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 793982701:
                                                        if (!str3.equals("GIONEE_WBL5708")) {
                                                            b3 = 112;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 794038622:
                                                        if (!str3.equals("GIONEE_WBL7365")) {
                                                            b3 = 113;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 794040393:
                                                        if (!str3.equals("GIONEE_WBL7519")) {
                                                            b3 = 114;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 835649806:
                                                        if (!str3.equals("manning")) {
                                                            b3 = 115;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 917340916:
                                                        if (!str3.equals("A7000plus")) {
                                                            b3 = 116;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 958008161:
                                                        if (!str3.equals("j2xlteins")) {
                                                            b3 = 117;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1060579533:
                                                        if (!str3.equals("panell_d")) {
                                                            b3 = 118;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1150207623:
                                                        if (!str3.equals("LS-5017")) {
                                                            b3 = 119;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1176899427:
                                                        if (!str3.equals("itel_S41")) {
                                                            b3 = 120;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1280332038:
                                                        if (!str3.equals("hwALE-H")) {
                                                            b3 = 121;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1306947716:
                                                        if (!str3.equals("EverStar_S")) {
                                                            b3 = 122;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1349174697:
                                                        if (!str3.equals("htc_e56ml_dtul")) {
                                                            b3 = 123;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1522194893:
                                                        if (!str3.equals("woods_f")) {
                                                            b3 = 124;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1691543273:
                                                        if (!str3.equals("CPH1609")) {
                                                            b3 = 125;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1691544261:
                                                        if (!str3.equals("CPH1715")) {
                                                            b3 = 126;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1709443163:
                                                        if (!str3.equals("iball8735_9806")) {
                                                            b3 = 127;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1865889110:
                                                        if (!str3.equals("santoni")) {
                                                            b3 = 128;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1906253259:
                                                        if (!str3.equals("PB2-670M")) {
                                                            b3 = 129;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 1977196784:
                                                        if (!str3.equals("Infinix-X572")) {
                                                            b3 = 130;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2006372676:
                                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                            b3 = 131;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2019281702:
                                                        if (!str3.equals("DM-01K")) {
                                                            b3 = 132;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2029784656:
                                                        if (!str3.equals("HWBLN-H")) {
                                                            b3 = 133;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2030379515:
                                                        if (!str3.equals("HWCAM-H")) {
                                                            b3 = 134;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2033393791:
                                                        if (!str3.equals("ASUS_X00AD_2")) {
                                                            b3 = 135;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2047190025:
                                                        if (!str3.equals("ELUGA_Note")) {
                                                            b3 = 136;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2047252157:
                                                        if (!str3.equals("ELUGA_Prim")) {
                                                            b3 = 137;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2048319463:
                                                        if (!str3.equals("HWVNS-H")) {
                                                            b3 = 138;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    case 2048855701:
                                                        if (!str3.equals("HWWAS-H")) {
                                                            b3 = 139;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b3 = -1;
                                                        break;
                                                }
                                                switch (b3) {
                                                    default:
                                                        if (str2.equals("JSN-L21")) {
                                                        }
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                    case 8:
                                                    case 9:
                                                    case 10:
                                                    case 11:
                                                    case 12:
                                                    case 13:
                                                    case 14:
                                                    case 15:
                                                    case 16:
                                                    case 17:
                                                    case 18:
                                                    case 19:
                                                    case 20:
                                                    case 21:
                                                    case 22:
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                    case 26:
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                    case 30:
                                                    case 31:
                                                    case 32:
                                                    case 33:
                                                    case 34:
                                                    case 35:
                                                    case 36:
                                                    case 37:
                                                    case 38:
                                                    case 39:
                                                    case 40:
                                                    case 41:
                                                    case 42:
                                                    case 43:
                                                    case 44:
                                                    case 45:
                                                    case 46:
                                                    case 47:
                                                    case 48:
                                                    case 49:
                                                    case 50:
                                                    case 51:
                                                    case 52:
                                                    case 53:
                                                    case 54:
                                                    case 55:
                                                    case 56:
                                                    case 57:
                                                    case 58:
                                                    case 59:
                                                    case 60:
                                                    case 61:
                                                    case 62:
                                                    case 63:
                                                    case 64:
                                                    case 65:
                                                    case 66:
                                                    case 67:
                                                    case 68:
                                                    case 69:
                                                    case 70:
                                                    case 71:
                                                    case 72:
                                                    case 73:
                                                    case 74:
                                                    case 75:
                                                    case 76:
                                                    case 77:
                                                    case 78:
                                                    case 79:
                                                    case 80:
                                                    case 81:
                                                    case 82:
                                                    case 83:
                                                    case 84:
                                                    case 85:
                                                    case 86:
                                                    case 87:
                                                    case 88:
                                                    case 89:
                                                    case 90:
                                                    case 91:
                                                    case 92:
                                                    case 93:
                                                    case 94:
                                                    case 95:
                                                    case 96:
                                                    case 97:
                                                    case 98:
                                                    case 99:
                                                    case 100:
                                                    case 101:
                                                    case 102:
                                                    case 103:
                                                    case 104:
                                                    case 105:
                                                    case 106:
                                                    case 107:
                                                    case 108:
                                                    case 109:
                                                    case 110:
                                                    case 111:
                                                    case 112:
                                                    case 113:
                                                    case 114:
                                                    case 115:
                                                    case 116:
                                                    case 117:
                                                    case 118:
                                                    case 119:
                                                    case 120:
                                                    case 121:
                                                    case 122:
                                                    case 123:
                                                    case 124:
                                                    case 125:
                                                    case 126:
                                                    case 127:
                                                    case 128:
                                                    case 129:
                                                    case 130:
                                                    case 131:
                                                    case 132:
                                                    case 133:
                                                    case 134:
                                                    case 135:
                                                    case 136:
                                                    case 137:
                                                    case 138:
                                                    case 139:
                                                        z = true;
                                                        break;
                                                }
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                            z = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                z = true;
                                break;
                        }
                    } else if (i <= 27) {
                        str2 = Build.MODEL;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -349662828:
                                if (!str2.equals("AFTJMST12")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -321033677:
                                if (!str2.equals("AFTKMST12")) {
                                    b = 1;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2006354:
                                if (!str2.equals("AFTA")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2006367:
                                if (!str2.equals("AFTN")) {
                                    b = 3;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2006371:
                                if (!str2.equals("AFTR")) {
                                    b = 4;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 1785421873:
                                if (!str2.equals("AFTEU011")) {
                                    b = 5;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 1785421876:
                                if (!str2.equals("AFTEU014")) {
                                    b = 6;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 1798172390:
                                if (!str2.equals("AFTSO001")) {
                                    b = 7;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2119412532:
                                if (!str2.equals("AFTEUFF014")) {
                                    b = 8;
                                } else {
                                    b = -1;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        switch (b) {
                            default:
                                if (i <= 26) {
                                    str3 = Build.DEVICE;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -2144781245:
                                            if (!str3.equals("GIONEE_SWW1609")) {
                                                b3 = 0;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -2144781185:
                                            if (!str3.equals("GIONEE_SWW1627")) {
                                                b3 = 1;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -2144781160:
                                            if (!str3.equals("GIONEE_SWW1631")) {
                                                b3 = 2;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -2097309513:
                                            if (!str3.equals("K50a40")) {
                                                b3 = 3;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -2022874474:
                                            if (!str3.equals("CP8676_I02")) {
                                                b3 = 4;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1978993182:
                                            if (!str3.equals("NX541J")) {
                                                b3 = 5;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1978990237:
                                            if (!str3.equals("NX573J")) {
                                                b3 = 6;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1936688988:
                                            if (!str3.equals("PGN528")) {
                                                b3 = 7;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1936688066:
                                            if (!str3.equals("PGN610")) {
                                                b3 = 8;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1936688065:
                                            if (!str3.equals("PGN611")) {
                                                b3 = 9;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1931988508:
                                            if (!str3.equals("AquaPowerM")) {
                                                b3 = 10;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1885099851:
                                            if (!str3.equals("RAIJIN")) {
                                                b3 = 11;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1696512866:
                                            if (!str3.equals("XT1663")) {
                                                b3 = 12;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1680025915:
                                            if (!str3.equals("ComioS1")) {
                                                b3 = 13;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1615810839:
                                            if (!str3.equals("Phantom6")) {
                                                b3 = 14;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1600724499:
                                            if (!str3.equals("pacificrim")) {
                                                b3 = 15;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1554255044:
                                            if (!str3.equals("vernee_M5")) {
                                                b3 = 16;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1481772737:
                                            if (!str3.equals("panell_dl")) {
                                                b3 = 17;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1481772730:
                                            if (!str3.equals("panell_ds")) {
                                                b3 = 18;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1481772729:
                                            if (!str3.equals("panell_dt")) {
                                                b3 = 19;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1320080169:
                                            if (!str3.equals("GiONEE_GBL7319")) {
                                                b3 = 20;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1217592143:
                                            if (!str3.equals("BRAVIA_ATV2")) {
                                                b3 = 21;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1180384755:
                                            if (!str3.equals("iris60")) {
                                                b3 = 22;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1139198265:
                                            if (!str3.equals("Slate_Pro")) {
                                                b3 = 23;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -1052835013:
                                            if (!str3.equals("namath")) {
                                                b3 = 24;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -993250464:
                                            if (!str3.equals("A10-70F")) {
                                                b3 = 25;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -993250458:
                                            if (!str3.equals("A10-70L")) {
                                                b3 = 26;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -965403638:
                                            if (!str3.equals("s905x018")) {
                                                b3 = 27;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -958336948:
                                            if (!str3.equals("ELUGA_Ray_X")) {
                                                b3 = -1;
                                            }
                                            break;
                                        case -879245230:
                                            if (!str3.equals("tcl_eu")) {
                                                b3 = 29;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -842500323:
                                            if (!str3.equals("nicklaus_f")) {
                                                b3 = 30;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -821392978:
                                            if (!str3.equals("A7000-a")) {
                                                b3 = 31;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -797483286:
                                            if (!str3.equals("SVP-DTV15")) {
                                                b3 = 32;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -794946968:
                                            if (!str3.equals("watson")) {
                                                b3 = 33;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -788334647:
                                            if (!str3.equals("whyred")) {
                                                b3 = 34;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -782144577:
                                            if (!str3.equals("OnePlus5T")) {
                                                b3 = 35;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -575125681:
                                            if (!str3.equals("GiONEE_CBL7513")) {
                                                b3 = 36;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -521118391:
                                            if (!str3.equals("GIONEE_GBL7360")) {
                                                b3 = 37;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -430914369:
                                            if (!str3.equals("Pixi4-7_3G")) {
                                                b3 = 38;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -290434366:
                                            if (!str3.equals("taido_row")) {
                                                b3 = 39;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -282781963:
                                            if (!str3.equals("BLACK-1X")) {
                                                b3 = 40;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -277133239:
                                            if (!str3.equals("Z12_PRO")) {
                                                b3 = 41;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -173639913:
                                            if (!str3.equals("ELUGA_A3_Pro")) {
                                                b3 = 42;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -56598463:
                                            if (!str3.equals("woods_fn")) {
                                                b3 = 43;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2126:
                                            if (!str3.equals("C1")) {
                                                b3 = 44;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2564:
                                            if (!str3.equals("Q5")) {
                                                b3 = 45;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2715:
                                            if (!str3.equals("V1")) {
                                                b3 = 46;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2719:
                                            if (!str3.equals("V5")) {
                                                b3 = 47;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 3091:
                                            if (!str3.equals("b5")) {
                                                b3 = 48;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 3483:
                                            if (!str3.equals("mh")) {
                                                b3 = 49;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 73405:
                                            if (!str3.equals("JGZ")) {
                                                b3 = 50;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 75537:
                                            if (!str3.equals("M04")) {
                                                b3 = 51;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 75739:
                                            if (!str3.equals("M5c")) {
                                                b3 = 52;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 76779:
                                            if (!str3.equals("MX6")) {
                                                b3 = 53;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 78669:
                                            if (!str3.equals("P85")) {
                                                b3 = 54;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 79305:
                                            if (!str3.equals("PLE")) {
                                                b3 = 55;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 80618:
                                            if (!str3.equals("QX1")) {
                                                b3 = 56;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 88274:
                                            if (!str3.equals("Z80")) {
                                                b3 = 57;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 98846:
                                            if (!str3.equals("cv1")) {
                                                b3 = 58;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 98848:
                                            if (!str3.equals("cv3")) {
                                                b3 = 59;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 99329:
                                            if (!str3.equals("deb")) {
                                                b3 = 60;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 101481:
                                            if (!str3.equals("flo")) {
                                                b3 = 61;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1513190:
                                            if (!str3.equals("1601")) {
                                                b3 = 62;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1514184:
                                            if (!str3.equals("1713")) {
                                                b3 = 63;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1514185:
                                            if (!str3.equals("1714")) {
                                                b3 = 64;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2133089:
                                            if (!str3.equals("F01H")) {
                                                b3 = 65;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2133091:
                                            if (!str3.equals("F01J")) {
                                                b3 = 66;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2133120:
                                            if (!str3.equals("F02H")) {
                                                b3 = 67;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2133151:
                                            if (!str3.equals("F03H")) {
                                                b3 = 68;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2133182:
                                            if (!str3.equals("F04H")) {
                                                b3 = 69;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2133184:
                                            if (!str3.equals("F04J")) {
                                                b3 = 70;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2436959:
                                            if (!str3.equals("P681")) {
                                                b3 = 71;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2463773:
                                            if (!str3.equals("Q350")) {
                                                b3 = 72;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2464648:
                                            if (!str3.equals("Q427")) {
                                                b3 = 73;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2689555:
                                            if (!str3.equals("XE2X")) {
                                                b3 = 74;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 3154429:
                                            if (!str3.equals("fugu")) {
                                                b3 = 75;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 3284551:
                                            if (!str3.equals("kate")) {
                                                b3 = 76;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 3351335:
                                            if (!str3.equals("mido")) {
                                                b3 = 77;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 3386211:
                                            if (!str3.equals("p212")) {
                                                b3 = 78;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 41325051:
                                            if (!str3.equals("MEIZU_M5")) {
                                                b3 = 79;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 51349633:
                                            if (!str3.equals("601LV")) {
                                                b3 = 80;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 51350594:
                                            if (!str3.equals("602LV")) {
                                                b3 = 81;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 55178625:
                                            if (!str3.equals("Aura_Note_2")) {
                                                b3 = 82;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 61542055:
                                            if (!str3.equals("A1601")) {
                                                b3 = 83;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 65355429:
                                            if (!str3.equals("E5643")) {
                                                b3 = 84;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66214468:
                                            if (!str3.equals("F3111")) {
                                                b3 = 85;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66214470:
                                            if (!str3.equals("F3113")) {
                                                b3 = 86;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66214473:
                                            if (!str3.equals("F3116")) {
                                                b3 = 87;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66215429:
                                            if (!str3.equals("F3211")) {
                                                b3 = 88;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66215431:
                                            if (!str3.equals("F3213")) {
                                                b3 = 89;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66215433:
                                            if (!str3.equals("F3215")) {
                                                b3 = 90;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 66216390:
                                            if (!str3.equals("F3311")) {
                                                b3 = 91;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 76402249:
                                            if (!str3.equals("PRO7S")) {
                                                b3 = 92;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 76404105:
                                            if (!str3.equals("Q4260")) {
                                                b3 = 93;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 76404911:
                                            if (!str3.equals("Q4310")) {
                                                b3 = 94;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 80963634:
                                            if (!str3.equals("V23GB")) {
                                                b3 = 95;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 82882791:
                                            if (!str3.equals("X3_HK")) {
                                                b3 = 96;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 98715550:
                                            if (!str3.equals("i9031")) {
                                                b3 = 97;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 101370885:
                                            if (!str3.equals("l5460")) {
                                                b3 = 98;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 102844228:
                                            if (!str3.equals("le_x6")) {
                                                b3 = 99;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 165221241:
                                            if (!str3.equals("A2016a40")) {
                                                b3 = 100;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 182191441:
                                            if (!str3.equals("CPY83_I00")) {
                                                b3 = 101;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 245388979:
                                            if (!str3.equals("marino_f")) {
                                                b3 = 102;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 287431619:
                                            if (!str3.equals("griffin")) {
                                                b3 = 103;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 307593612:
                                            if (!str3.equals("A7010a48")) {
                                                b3 = 104;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 308517133:
                                            if (!str3.equals("A7020a48")) {
                                                b3 = 105;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 316215098:
                                            if (!str3.equals("TB3-730F")) {
                                                b3 = 106;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 316215116:
                                            if (!str3.equals("TB3-730X")) {
                                                b3 = 107;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 316246811:
                                            if (!str3.equals("TB3-850F")) {
                                                b3 = 108;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 316246818:
                                            if (!str3.equals("TB3-850M")) {
                                                b3 = 109;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 407160593:
                                            if (!str3.equals("Pixi5-10_4G")) {
                                                b3 = 110;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 507412548:
                                            if (!str3.equals("QM16XE_U")) {
                                                b3 = 111;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 793982701:
                                            if (!str3.equals("GIONEE_WBL5708")) {
                                                b3 = 112;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 794038622:
                                            if (!str3.equals("GIONEE_WBL7365")) {
                                                b3 = 113;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 794040393:
                                            if (!str3.equals("GIONEE_WBL7519")) {
                                                b3 = 114;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 835649806:
                                            if (!str3.equals("manning")) {
                                                b3 = 115;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 917340916:
                                            if (!str3.equals("A7000plus")) {
                                                b3 = 116;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 958008161:
                                            if (!str3.equals("j2xlteins")) {
                                                b3 = 117;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1060579533:
                                            if (!str3.equals("panell_d")) {
                                                b3 = 118;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1150207623:
                                            if (!str3.equals("LS-5017")) {
                                                b3 = 119;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1176899427:
                                            if (!str3.equals("itel_S41")) {
                                                b3 = 120;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1280332038:
                                            if (!str3.equals("hwALE-H")) {
                                                b3 = 121;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1306947716:
                                            if (!str3.equals("EverStar_S")) {
                                                b3 = 122;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1349174697:
                                            if (!str3.equals("htc_e56ml_dtul")) {
                                                b3 = 123;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1522194893:
                                            if (!str3.equals("woods_f")) {
                                                b3 = 124;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1691543273:
                                            if (!str3.equals("CPH1609")) {
                                                b3 = 125;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1691544261:
                                            if (!str3.equals("CPH1715")) {
                                                b3 = 126;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1709443163:
                                            if (!str3.equals("iball8735_9806")) {
                                                b3 = 127;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1865889110:
                                            if (!str3.equals("santoni")) {
                                                b3 = 128;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1906253259:
                                            if (!str3.equals("PB2-670M")) {
                                                b3 = 129;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 1977196784:
                                            if (!str3.equals("Infinix-X572")) {
                                                b3 = 130;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2006372676:
                                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                b3 = 131;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2019281702:
                                            if (!str3.equals("DM-01K")) {
                                                b3 = 132;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2029784656:
                                            if (!str3.equals("HWBLN-H")) {
                                                b3 = 133;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2030379515:
                                            if (!str3.equals("HWCAM-H")) {
                                                b3 = 134;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2033393791:
                                            if (!str3.equals("ASUS_X00AD_2")) {
                                                b3 = 135;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2047190025:
                                            if (!str3.equals("ELUGA_Note")) {
                                                b3 = 136;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2047252157:
                                            if (!str3.equals("ELUGA_Prim")) {
                                                b3 = 137;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2048319463:
                                            if (!str3.equals("HWVNS-H")) {
                                                b3 = 138;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case 2048855701:
                                            if (!str3.equals("HWWAS-H")) {
                                                b3 = 139;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        default:
                                            b3 = -1;
                                            break;
                                    }
                                    switch (b3) {
                                        default:
                                            if (str2.equals("JSN-L21")) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                            z = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                z = true;
                                break;
                        }
                    } else {
                        str2 = Build.MODEL;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -349662828:
                                if (!str2.equals("AFTJMST12")) {
                                    b = -1;
                                } else {
                                    b = 0;
                                }
                                break;
                            case -321033677:
                                if (!str2.equals("AFTKMST12")) {
                                    b = -1;
                                } else {
                                    b = 1;
                                }
                                break;
                            case 2006354:
                                if (!str2.equals("AFTA")) {
                                    b = -1;
                                } else {
                                    b = 2;
                                }
                                break;
                            case 2006367:
                                if (!str2.equals("AFTN")) {
                                    b = -1;
                                } else {
                                    b = 3;
                                }
                                break;
                            case 2006371:
                                if (!str2.equals("AFTR")) {
                                    b = -1;
                                } else {
                                    b = 4;
                                }
                                break;
                            case 1785421873:
                                if (!str2.equals("AFTEU011")) {
                                    b = -1;
                                } else {
                                    b = 5;
                                }
                                break;
                            case 1785421876:
                                if (!str2.equals("AFTEU014")) {
                                    b = -1;
                                } else {
                                    b = 6;
                                }
                                break;
                            case 1798172390:
                                if (!str2.equals("AFTSO001")) {
                                    b = -1;
                                } else {
                                    b = 7;
                                }
                                break;
                            case 2119412532:
                                if (!str2.equals("AFTEUFF014")) {
                                    b = -1;
                                } else {
                                    b = 8;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        switch (b) {
                            default:
                                if (i <= 26) {
                                    str3 = Build.DEVICE;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -2144781245:
                                            if (!str3.equals("GIONEE_SWW1609")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 0;
                                            }
                                            break;
                                        case -2144781185:
                                            if (!str3.equals("GIONEE_SWW1627")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 1;
                                            }
                                            break;
                                        case -2144781160:
                                            if (!str3.equals("GIONEE_SWW1631")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 2;
                                            }
                                            break;
                                        case -2097309513:
                                            if (!str3.equals("K50a40")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 3;
                                            }
                                            break;
                                        case -2022874474:
                                            if (!str3.equals("CP8676_I02")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 4;
                                            }
                                            break;
                                        case -1978993182:
                                            if (!str3.equals("NX541J")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 5;
                                            }
                                            break;
                                        case -1978990237:
                                            if (!str3.equals("NX573J")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 6;
                                            }
                                            break;
                                        case -1936688988:
                                            if (!str3.equals("PGN528")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 7;
                                            }
                                            break;
                                        case -1936688066:
                                            if (!str3.equals("PGN610")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 8;
                                            }
                                            break;
                                        case -1936688065:
                                            if (!str3.equals("PGN611")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 9;
                                            }
                                            break;
                                        case -1931988508:
                                            if (!str3.equals("AquaPowerM")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 10;
                                            }
                                            break;
                                        case -1885099851:
                                            if (!str3.equals("RAIJIN")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 11;
                                            }
                                            break;
                                        case -1696512866:
                                            if (!str3.equals("XT1663")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 12;
                                            }
                                            break;
                                        case -1680025915:
                                            if (!str3.equals("ComioS1")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 13;
                                            }
                                            break;
                                        case -1615810839:
                                            if (!str3.equals("Phantom6")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 14;
                                            }
                                            break;
                                        case -1600724499:
                                            if (!str3.equals("pacificrim")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 15;
                                            }
                                            break;
                                        case -1554255044:
                                            if (!str3.equals("vernee_M5")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 16;
                                            }
                                            break;
                                        case -1481772737:
                                            if (!str3.equals("panell_dl")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 17;
                                            }
                                            break;
                                        case -1481772730:
                                            if (!str3.equals("panell_ds")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 18;
                                            }
                                            break;
                                        case -1481772729:
                                            if (!str3.equals("panell_dt")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 19;
                                            }
                                            break;
                                        case -1320080169:
                                            if (!str3.equals("GiONEE_GBL7319")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 20;
                                            }
                                            break;
                                        case -1217592143:
                                            if (!str3.equals("BRAVIA_ATV2")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 21;
                                            }
                                            break;
                                        case -1180384755:
                                            if (!str3.equals("iris60")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 22;
                                            }
                                            break;
                                        case -1139198265:
                                            if (!str3.equals("Slate_Pro")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 23;
                                            }
                                            break;
                                        case -1052835013:
                                            if (!str3.equals("namath")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 24;
                                            }
                                            break;
                                        case -993250464:
                                            if (!str3.equals("A10-70F")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 25;
                                            }
                                            break;
                                        case -993250458:
                                            if (!str3.equals("A10-70L")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 26;
                                            }
                                            break;
                                        case -965403638:
                                            if (!str3.equals("s905x018")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 27;
                                            }
                                            break;
                                        case -958336948:
                                            if (!str3.equals("ELUGA_Ray_X")) {
                                                b3 = -1;
                                            }
                                            break;
                                        case -879245230:
                                            if (!str3.equals("tcl_eu")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 29;
                                            }
                                            break;
                                        case -842500323:
                                            if (!str3.equals("nicklaus_f")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 30;
                                            }
                                            break;
                                        case -821392978:
                                            if (!str3.equals("A7000-a")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 31;
                                            }
                                            break;
                                        case -797483286:
                                            if (!str3.equals("SVP-DTV15")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 32;
                                            }
                                            break;
                                        case -794946968:
                                            if (!str3.equals("watson")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 33;
                                            }
                                            break;
                                        case -788334647:
                                            if (!str3.equals("whyred")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 34;
                                            }
                                            break;
                                        case -782144577:
                                            if (!str3.equals("OnePlus5T")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 35;
                                            }
                                            break;
                                        case -575125681:
                                            if (!str3.equals("GiONEE_CBL7513")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 36;
                                            }
                                            break;
                                        case -521118391:
                                            if (!str3.equals("GIONEE_GBL7360")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 37;
                                            }
                                            break;
                                        case -430914369:
                                            if (!str3.equals("Pixi4-7_3G")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 38;
                                            }
                                            break;
                                        case -290434366:
                                            if (!str3.equals("taido_row")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 39;
                                            }
                                            break;
                                        case -282781963:
                                            if (!str3.equals("BLACK-1X")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 40;
                                            }
                                            break;
                                        case -277133239:
                                            if (!str3.equals("Z12_PRO")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 41;
                                            }
                                            break;
                                        case -173639913:
                                            if (!str3.equals("ELUGA_A3_Pro")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 42;
                                            }
                                            break;
                                        case -56598463:
                                            if (!str3.equals("woods_fn")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 43;
                                            }
                                            break;
                                        case 2126:
                                            if (!str3.equals("C1")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 44;
                                            }
                                            break;
                                        case 2564:
                                            if (!str3.equals("Q5")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 45;
                                            }
                                            break;
                                        case 2715:
                                            if (!str3.equals("V1")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 46;
                                            }
                                            break;
                                        case 2719:
                                            if (!str3.equals("V5")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 47;
                                            }
                                            break;
                                        case 3091:
                                            if (!str3.equals("b5")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 48;
                                            }
                                            break;
                                        case 3483:
                                            if (!str3.equals("mh")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 49;
                                            }
                                            break;
                                        case 73405:
                                            if (!str3.equals("JGZ")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 50;
                                            }
                                            break;
                                        case 75537:
                                            if (!str3.equals("M04")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 51;
                                            }
                                            break;
                                        case 75739:
                                            if (!str3.equals("M5c")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 52;
                                            }
                                            break;
                                        case 76779:
                                            if (!str3.equals("MX6")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 53;
                                            }
                                            break;
                                        case 78669:
                                            if (!str3.equals("P85")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 54;
                                            }
                                            break;
                                        case 79305:
                                            if (!str3.equals("PLE")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 55;
                                            }
                                            break;
                                        case 80618:
                                            if (!str3.equals("QX1")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 56;
                                            }
                                            break;
                                        case 88274:
                                            if (!str3.equals("Z80")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 57;
                                            }
                                            break;
                                        case 98846:
                                            if (!str3.equals("cv1")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 58;
                                            }
                                            break;
                                        case 98848:
                                            if (!str3.equals("cv3")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 59;
                                            }
                                            break;
                                        case 99329:
                                            if (!str3.equals("deb")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 60;
                                            }
                                            break;
                                        case 101481:
                                            if (!str3.equals("flo")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 61;
                                            }
                                            break;
                                        case 1513190:
                                            if (!str3.equals("1601")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 62;
                                            }
                                            break;
                                        case 1514184:
                                            if (!str3.equals("1713")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 63;
                                            }
                                            break;
                                        case 1514185:
                                            if (!str3.equals("1714")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 64;
                                            }
                                            break;
                                        case 2133089:
                                            if (!str3.equals("F01H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 65;
                                            }
                                            break;
                                        case 2133091:
                                            if (!str3.equals("F01J")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 66;
                                            }
                                            break;
                                        case 2133120:
                                            if (!str3.equals("F02H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 67;
                                            }
                                            break;
                                        case 2133151:
                                            if (!str3.equals("F03H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 68;
                                            }
                                            break;
                                        case 2133182:
                                            if (!str3.equals("F04H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 69;
                                            }
                                            break;
                                        case 2133184:
                                            if (!str3.equals("F04J")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 70;
                                            }
                                            break;
                                        case 2436959:
                                            if (!str3.equals("P681")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 71;
                                            }
                                            break;
                                        case 2463773:
                                            if (!str3.equals("Q350")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 72;
                                            }
                                            break;
                                        case 2464648:
                                            if (!str3.equals("Q427")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 73;
                                            }
                                            break;
                                        case 2689555:
                                            if (!str3.equals("XE2X")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 74;
                                            }
                                            break;
                                        case 3154429:
                                            if (!str3.equals("fugu")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 75;
                                            }
                                            break;
                                        case 3284551:
                                            if (!str3.equals("kate")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 76;
                                            }
                                            break;
                                        case 3351335:
                                            if (!str3.equals("mido")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 77;
                                            }
                                            break;
                                        case 3386211:
                                            if (!str3.equals("p212")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 78;
                                            }
                                            break;
                                        case 41325051:
                                            if (!str3.equals("MEIZU_M5")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 79;
                                            }
                                            break;
                                        case 51349633:
                                            if (!str3.equals("601LV")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 80;
                                            }
                                            break;
                                        case 51350594:
                                            if (!str3.equals("602LV")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 81;
                                            }
                                            break;
                                        case 55178625:
                                            if (!str3.equals("Aura_Note_2")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 82;
                                            }
                                            break;
                                        case 61542055:
                                            if (!str3.equals("A1601")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 83;
                                            }
                                            break;
                                        case 65355429:
                                            if (!str3.equals("E5643")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 84;
                                            }
                                            break;
                                        case 66214468:
                                            if (!str3.equals("F3111")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 85;
                                            }
                                            break;
                                        case 66214470:
                                            if (!str3.equals("F3113")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 86;
                                            }
                                            break;
                                        case 66214473:
                                            if (!str3.equals("F3116")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 87;
                                            }
                                            break;
                                        case 66215429:
                                            if (!str3.equals("F3211")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 88;
                                            }
                                            break;
                                        case 66215431:
                                            if (!str3.equals("F3213")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 89;
                                            }
                                            break;
                                        case 66215433:
                                            if (!str3.equals("F3215")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 90;
                                            }
                                            break;
                                        case 66216390:
                                            if (!str3.equals("F3311")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 91;
                                            }
                                            break;
                                        case 76402249:
                                            if (!str3.equals("PRO7S")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 92;
                                            }
                                            break;
                                        case 76404105:
                                            if (!str3.equals("Q4260")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 93;
                                            }
                                            break;
                                        case 76404911:
                                            if (!str3.equals("Q4310")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 94;
                                            }
                                            break;
                                        case 80963634:
                                            if (!str3.equals("V23GB")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 95;
                                            }
                                            break;
                                        case 82882791:
                                            if (!str3.equals("X3_HK")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 96;
                                            }
                                            break;
                                        case 98715550:
                                            if (!str3.equals("i9031")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 97;
                                            }
                                            break;
                                        case 101370885:
                                            if (!str3.equals("l5460")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 98;
                                            }
                                            break;
                                        case 102844228:
                                            if (!str3.equals("le_x6")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 99;
                                            }
                                            break;
                                        case 165221241:
                                            if (!str3.equals("A2016a40")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 100;
                                            }
                                            break;
                                        case 182191441:
                                            if (!str3.equals("CPY83_I00")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 101;
                                            }
                                            break;
                                        case 245388979:
                                            if (!str3.equals("marino_f")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 102;
                                            }
                                            break;
                                        case 287431619:
                                            if (!str3.equals("griffin")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 103;
                                            }
                                            break;
                                        case 307593612:
                                            if (!str3.equals("A7010a48")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 104;
                                            }
                                            break;
                                        case 308517133:
                                            if (!str3.equals("A7020a48")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 105;
                                            }
                                            break;
                                        case 316215098:
                                            if (!str3.equals("TB3-730F")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 106;
                                            }
                                            break;
                                        case 316215116:
                                            if (!str3.equals("TB3-730X")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 107;
                                            }
                                            break;
                                        case 316246811:
                                            if (!str3.equals("TB3-850F")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 108;
                                            }
                                            break;
                                        case 316246818:
                                            if (!str3.equals("TB3-850M")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 109;
                                            }
                                            break;
                                        case 407160593:
                                            if (!str3.equals("Pixi5-10_4G")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 110;
                                            }
                                            break;
                                        case 507412548:
                                            if (!str3.equals("QM16XE_U")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 111;
                                            }
                                            break;
                                        case 793982701:
                                            if (!str3.equals("GIONEE_WBL5708")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 112;
                                            }
                                            break;
                                        case 794038622:
                                            if (!str3.equals("GIONEE_WBL7365")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 113;
                                            }
                                            break;
                                        case 794040393:
                                            if (!str3.equals("GIONEE_WBL7519")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 114;
                                            }
                                            break;
                                        case 835649806:
                                            if (!str3.equals("manning")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 115;
                                            }
                                            break;
                                        case 917340916:
                                            if (!str3.equals("A7000plus")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 116;
                                            }
                                            break;
                                        case 958008161:
                                            if (!str3.equals("j2xlteins")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 117;
                                            }
                                            break;
                                        case 1060579533:
                                            if (!str3.equals("panell_d")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 118;
                                            }
                                            break;
                                        case 1150207623:
                                            if (!str3.equals("LS-5017")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 119;
                                            }
                                            break;
                                        case 1176899427:
                                            if (!str3.equals("itel_S41")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 120;
                                            }
                                            break;
                                        case 1280332038:
                                            if (!str3.equals("hwALE-H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 121;
                                            }
                                            break;
                                        case 1306947716:
                                            if (!str3.equals("EverStar_S")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 122;
                                            }
                                            break;
                                        case 1349174697:
                                            if (!str3.equals("htc_e56ml_dtul")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 123;
                                            }
                                            break;
                                        case 1522194893:
                                            if (!str3.equals("woods_f")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 124;
                                            }
                                            break;
                                        case 1691543273:
                                            if (!str3.equals("CPH1609")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 125;
                                            }
                                            break;
                                        case 1691544261:
                                            if (!str3.equals("CPH1715")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 126;
                                            }
                                            break;
                                        case 1709443163:
                                            if (!str3.equals("iball8735_9806")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 127;
                                            }
                                            break;
                                        case 1865889110:
                                            if (!str3.equals("santoni")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 128;
                                            }
                                            break;
                                        case 1906253259:
                                            if (!str3.equals("PB2-670M")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 129;
                                            }
                                            break;
                                        case 1977196784:
                                            if (!str3.equals("Infinix-X572")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 130;
                                            }
                                            break;
                                        case 2006372676:
                                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 131;
                                            }
                                            break;
                                        case 2019281702:
                                            if (!str3.equals("DM-01K")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 132;
                                            }
                                            break;
                                        case 2029784656:
                                            if (!str3.equals("HWBLN-H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 133;
                                            }
                                            break;
                                        case 2030379515:
                                            if (!str3.equals("HWCAM-H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 134;
                                            }
                                            break;
                                        case 2033393791:
                                            if (!str3.equals("ASUS_X00AD_2")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 135;
                                            }
                                            break;
                                        case 2047190025:
                                            if (!str3.equals("ELUGA_Note")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 136;
                                            }
                                            break;
                                        case 2047252157:
                                            if (!str3.equals("ELUGA_Prim")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 137;
                                            }
                                            break;
                                        case 2048319463:
                                            if (!str3.equals("HWVNS-H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 138;
                                            }
                                            break;
                                        case 2048855701:
                                            if (!str3.equals("HWWAS-H")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 139;
                                            }
                                            break;
                                        default:
                                            b3 = -1;
                                            break;
                                    }
                                    switch (b3) {
                                        default:
                                            if (str2.equals("JSN-L21")) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                            z = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                z = true;
                                break;
                        }
                    }
                    Z1 = z;
                    Y1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Z1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x003f */
    public static int E0(l44 l44Var, ue2 ue2Var) {
        int i = ue2Var.u;
        int i2 = ue2Var.v;
        if (i != -1 && i2 != -1) {
            String str = ue2Var.n;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairB = mk0.b(ue2Var);
                if (pairB == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairB.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    } else {
                        str = "video/hevc";
                    }
                }
            }
            switch (str) {
                case "video/3gpp":
                case "video/av01":
                case "video/mp4v-es":
                case "video/x-vnd.on2.vp8":
                    return ((i * i2) * 3) / 4;
                case "video/hevc":
                    return Math.max(2097152, ((i * i2) * 3) / 4);
                case "video/avc":
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !l44Var.f)))) {
                        return ((sq7.g(i2, 16) * sq7.g(i, 16)) * 768) / 4;
                    }
                    break;
                case "video/x-vnd.on2.vp9":
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List F0(Context context, p70 p70Var, ue2 ue2Var, boolean z, boolean z2) {
        String str = ue2Var.n;
        if (str == null) {
            return g06.B;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !a51.f(context)) {
            String strC = s44.c(ue2Var);
            List listA = strC == null ? g06.B : p70Var.a(strC, z, z2);
            if (!listA.isEmpty()) {
                return listA;
            }
        }
        return s44.g(p70Var, ue2Var, z, z2);
    }

    public static int G0(l44 l44Var, ue2 ue2Var) {
        int i = ue2Var.o;
        List list = ue2Var.q;
        if (i == -1) {
            return E0(l44Var, ue2Var);
        }
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return ue2Var.o + length;
    }

    public final void C(float f, float f2) {
        super.C(f, f2);
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            lv7Var.c(f);
        } else {
            this.k1.h(f);
        }
        au7 au7Var = this.n1;
        if (au7Var != null) {
            au7Var.c(f);
        }
    }

    public final boolean F(long j) {
        if (((o44) this).O0 == -9223372036854775807L || j < this.H1) {
            return false;
        }
        long j2 = ((o44) this).W0;
        return j2 == -9223372036854775807L || j > j2;
    }

    public final Surface H0(l44 l44Var) {
        boolean z;
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            return lv7Var.d();
        }
        Surface surface = this.w1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && l44Var.h) {
            return null;
        }
        t78.s(P0(l44Var));
        h45 h45Var = this.x1;
        if (h45Var != null && h45Var.x != l44Var.f && h45Var != null) {
            h45Var.release();
            this.x1 = null;
        }
        if (this.x1 == null) {
            Context context = this.f1;
            boolean z2 = l44Var.f;
            boolean z3 = false;
            if (!z2) {
                int i = h45.A;
                z = true;
            } else if (h45.b(context)) {
                z = true;
            } else {
                z = false;
            }
            t78.s(z);
            g45 g45Var = new g45("ExoPlayer:PlaceholderSurface");
            int i2 = z2 ? h45.A : 0;
            g45Var.start();
            Handler handler = new Handler(g45Var.getLooper(), g45Var);
            g45Var.y = handler;
            g45Var.x = new ap1(handler);
            synchronized (g45Var) {
                g45Var.y.obtainMessage(1, i2, 0).sendToTarget();
                while (g45Var.B == null && g45Var.A == null && g45Var.z == null) {
                    try {
                        g45Var.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = g45Var.A;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = g45Var.z;
            if (error != null) {
                throw error;
            }
            h45 h45Var2 = g45Var.B;
            h45Var2.getClass();
            this.x1 = h45Var2;
        }
        return this.x1;
    }

    public final k61 I(l44 l44Var, ue2 ue2Var, ue2 ue2Var2) {
        int i;
        k61 k61VarB = l44Var.b(ue2Var, ue2Var2);
        int i2 = k61VarB.e;
        a5 a5Var = this.p1;
        a5Var.getClass();
        if (ue2Var2.u > a5Var.a || ue2Var2.v > a5Var.b) {
            i2 |= 256;
        }
        if (G0(l44Var, ue2Var2) > a5Var.c) {
            i2 |= 64;
        }
        if (this.B1 != Integer.MIN_VALUE) {
            float f = ue2Var.y;
            if (f != -1.0f) {
                float f2 = ue2Var2.y;
                if (f2 != -1.0f && Math.abs(f2 - f) > 1.0f && ((i = Build.VERSION.SDK_INT) < 30 || (i == 30 && Build.MODEL.startsWith("MiTV")))) {
                    i2 |= 65536;
                }
            }
        }
        int i3 = i2;
        return new k61(l44Var.a, ue2Var, ue2Var2, i3 != 0 ? 0 : k61VarB.d, i3);
    }

    public final boolean I0(l44 l44Var) {
        if (this.s1 != null) {
            return true;
        }
        Surface surface = this.w1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && l44Var.h) || P0(l44Var);
        }
        return true;
    }

    public final k44 J(IllegalStateException illegalStateException, l44 l44Var) {
        Surface surface = this.w1;
        t44 t44Var = new t44(illegalStateException, l44Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return t44Var;
    }

    public final boolean J0(i61 i61Var) {
        if (l() || i61Var.i(536870912)) {
            return true;
        }
        long j = this.U1;
        return j == -9223372036854775807L || j - (i61Var.D - ((o44) this).V0.c) <= 100000;
    }

    public final void K0() {
        if (this.D1 > 0) {
            ((py) this).D.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.C1;
            int i = this.D1;
            hv7 hv7Var = this.h1;
            Handler handler = (Handler) hv7Var.x;
            if (handler != null) {
                handler.post(new fv7(hv7Var, i, j));
            }
            this.D1 = 0;
            this.C1 = jElapsedRealtime;
        }
    }

    public final void L0() {
        h44 h44Var;
        if (this.P1 && (h44Var = ((o44) this).l0) != null) {
            this.R1 = new x44(this, h44Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                h44Var.c(bundle);
            }
        }
    }

    public final void M0(h44 h44Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        h44Var.j(i, j);
        Trace.endSection();
        ((o44) this).U0.e++;
        this.E1 = 0;
        if (this.s1 == null) {
            nv7 nv7Var = this.M1;
            boolean zEquals = nv7Var.equals(nv7.d);
            hv7 hv7Var = this.h1;
            if (!zEquals && !nv7Var.equals(this.N1)) {
                this.N1 = nv7Var;
                hv7Var.a(nv7Var);
            }
            zt7 zt7Var = this.k1;
            boolean z = zt7Var.e != 3;
            zt7Var.e = 3;
            zt7Var.l.getClass();
            zt7Var.g = sq7.O(SystemClock.elapsedRealtime());
            if (!z || (surface = this.w1) == null) {
                return;
            }
            Handler handler = (Handler) hv7Var.x;
            if (handler != null) {
                handler.post(new gv7(hv7Var, surface, SystemClock.elapsedRealtime(), 0));
            }
            this.z1 = true;
        }
    }

    public final void N0(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.w1;
        hv7 hv7Var = this.h1;
        if (surface2 == surface) {
            if (surface != null) {
                nv7 nv7Var = this.N1;
                if (nv7Var != null) {
                    hv7Var.a(nv7Var);
                }
                Surface surface3 = this.w1;
                if (surface3 == null || !this.z1 || (handler = (Handler) hv7Var.x) == null) {
                    return;
                }
                handler.post(new gv7(hv7Var, surface3, SystemClock.elapsedRealtime(), 0));
                return;
            }
            return;
        }
        this.w1 = surface;
        lv7 lv7Var = this.s1;
        zt7 zt7Var = this.k1;
        if (lv7Var == null) {
            zt7Var.g(surface);
        }
        this.z1 = false;
        int i = ((py) this).E;
        h44 h44Var = ((o44) this).l0;
        if (h44Var != null && this.s1 == null) {
            l44 l44Var = ((o44) this).s0;
            l44Var.getClass();
            if (!I0(l44Var) || this.q1) {
                n0();
                X();
            } else {
                Surface surfaceH0 = H0(l44Var);
                if (surfaceH0 != null) {
                    h44Var.p(surfaceH0);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        a2.f();
                        return;
                    }
                    h44Var.i();
                }
            }
        }
        if (surface != null) {
            nv7 nv7Var2 = this.N1;
            if (nv7Var2 != null) {
                hv7Var.a(nv7Var2);
            }
        } else {
            this.N1 = null;
            lv7 lv7Var2 = this.s1;
            if (lv7Var2 != null) {
                lv7Var2.m();
            }
        }
        if (i == 2) {
            lv7 lv7Var3 = this.s1;
            if (lv7Var3 != null) {
                lv7Var3.t(true);
            } else {
                zt7Var.c(true);
            }
        }
        L0();
    }

    public final int O(i61 i61Var) {
        if (Build.VERSION.SDK_INT < 34) {
            return 0;
        }
        qg6 qg6Var = this.G1;
        return (((qg6Var == null || !qg6Var.e) && !this.P1) || i61Var.D >= ((py) this).I || J0(i61Var)) ? 0 : 32;
    }

    public final boolean O0(long j, long j2, boolean z, boolean z2) {
        if (this.s1 != null && this.g1) {
            j2 -= -this.T1;
        }
        if (j < -500000 && !z) {
            tc6 tc6Var = ((py) this).F;
            tc6Var.getClass();
            int iL = tc6Var.l(j2 - ((py) this).H);
            if (iL != 0) {
                this.H1 = j2;
                f61 f61Var = ((o44) this).U0;
                PriorityQueue priorityQueue = this.o1;
                if (z2) {
                    int i = f61Var.d + iL;
                    f61Var.d = i;
                    f61Var.f += this.F1;
                    f61Var.d = priorityQueue.size() + i;
                } else {
                    f61Var.j++;
                    R0(priorityQueue.size() + iL, this.F1);
                }
                if (((o44) this).l0 != null) {
                    if (x0()) {
                        n0();
                        X();
                    } else if (v0()) {
                        M();
                    } else {
                        ((o44) this).Z0 = true;
                    }
                }
                lv7 lv7Var = this.s1;
                if (lv7Var != null) {
                    lv7Var.q(false);
                }
                return true;
            }
        }
        return false;
    }

    public final float P(float f, ue2 ue2Var, ue2[] ue2VarArr) {
        l44 l44Var;
        float fMax = -1.0f;
        for (ue2 ue2Var2 : ue2VarArr) {
            float f2 = ue2Var2.y;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.G1 == null || (l44Var = ((o44) this).s0) == null) {
            return f3;
        }
        int i = ue2Var.u;
        int i2 = ue2Var.v;
        float f4 = -3.4028235E38f;
        if (l44Var.i) {
            float f5 = l44Var.l;
            if (f5 != -3.4028235E38f && l44Var.j == i && l44Var.k == i2) {
                f4 = f5;
            } else {
                f4 = 1024.0f;
                if (!l44Var.g(1024.0d, i, i2)) {
                    float f6 = 0.0f;
                    while (true) {
                        float f7 = f4 - f6;
                        if (Math.abs(f7) <= 5.0f) {
                            break;
                        }
                        float f8 = (f7 / 2.0f) + f6;
                        if (l44Var.g(f8, i, i2)) {
                            f6 = f8;
                        } else {
                            f4 = f8;
                        }
                    }
                    f4 = f6;
                }
                l44Var.l = f4;
                l44Var.j = i;
                l44Var.k = i2;
            }
        }
        return f3 != -1.0f ? Math.max(f3, f4) : f4;
    }

    public final boolean P0(l44 l44Var) {
        if (this.P1 || D0(l44Var.a)) {
            return false;
        }
        return !l44Var.f || h45.b(this.f1);
    }

    public final ArrayList Q(p70 p70Var, ue2 ue2Var, boolean z) {
        boolean z2 = this.P1;
        Context context = this.f1;
        List listF0 = F0(context, p70Var, ue2Var, z, z2);
        HashMap map = s44.a;
        ArrayList arrayList = new ArrayList(listF0);
        Collections.sort(arrayList, new bb3(2, new m60(context, 8, ue2Var)));
        return arrayList;
    }

    public final void Q0(h44 h44Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        h44Var.e(i);
        Trace.endSection();
        ((o44) this).U0.f++;
    }

    public final void R0(int i, int i2) {
        f61 f61Var = ((o44) this).U0;
        f61Var.h += i;
        int i3 = i + i2;
        f61Var.g += i3;
        this.D1 += i3;
        int i4 = this.E1 + i3;
        this.E1 = i4;
        f61Var.i = Math.max(i4, f61Var.i);
        int i5 = this.i1;
        if (i5 <= 0 || this.D1 < i5) {
            return;
        }
        K0();
    }

    public final void S0(z84 z84Var) {
        kb7 kb7Var = ((py) this).M;
        if (kb7Var.p()) {
            this.U1 = -9223372036854775807L;
            return;
        }
        int iB = kb7Var.b(z84Var.a);
        if (iB == -1) {
            this.U1 = -9223372036854775807L;
        } else {
            this.U1 = kb7Var.f(iB, new hb7(), false).d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x013c */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x013c, please report this as an issue */
    public final sa6 T(l44 l44Var, ue2 ue2Var, MediaCrypto mediaCrypto, float f) {
        sl0 sl0Var;
        int i;
        a5 a5Var;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        byte b;
        boolean z;
        Pair pairB;
        int iE0;
        String str = l44Var.c;
        ue2[] ue2VarArr = ((py) this).G;
        ue2VarArr.getClass();
        int i2 = ue2Var.u;
        float f2 = ue2Var.y;
        sl0 sl0Var2 = ue2Var.D;
        int i3 = ue2Var.v;
        int iG0 = G0(l44Var, ue2Var);
        if (ue2VarArr.length == 1) {
            if (iG0 != -1 && (iE0 = E0(l44Var, ue2Var)) != -1) {
                iG0 = Math.min((int) (iG0 * 1.5f), iE0);
            }
            a5Var = new a5(i2, i3, iG0);
            sl0Var = sl0Var2;
            i = i3;
        } else {
            int length = ue2VarArr.length;
            int iMax = i2;
            int iMax2 = i3;
            int i4 = 0;
            boolean z2 = false;
            while (i4 < length) {
                ue2 ue2Var2 = ue2VarArr[i4];
                ue2[] ue2VarArr2 = ue2VarArr;
                if (sl0Var2 != null && ue2Var2.D == null) {
                    te2 te2VarA = ue2Var2.a();
                    te2VarA.C = sl0Var2;
                    ue2Var2 = new ue2(te2VarA);
                }
                k61 k61VarB = l44Var.b(ue2Var, ue2Var2);
                int i5 = length;
                int i6 = ue2Var2.v;
                if (k61VarB.d != 0) {
                    int i7 = ue2Var2.u;
                    b = -1;
                    z2 |= i7 == -1 || i6 == -1;
                    iMax = Math.max(iMax, i7);
                    iMax2 = Math.max(iMax2, i6);
                    iG0 = Math.max(iG0, G0(l44Var, ue2Var2));
                } else {
                    b = -1;
                }
                length = i5;
                i4++;
                ue2VarArr = ue2VarArr2;
            }
            if (z2) {
                q40.I("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z3 = i3 > i2;
                int i8 = z3 ? i3 : i2;
                boolean z4 = z3;
                int i9 = z3 ? i2 : i3;
                float f3 = i9 / i8;
                int i10 = 0;
                while (true) {
                    sl0Var = sl0Var2;
                    if (i10 < 9) {
                        int i11 = X1[i10];
                        int i12 = i10;
                        int i13 = (int) (i11 * f3);
                        if (i11 > i8 && i13 > i9) {
                            if (!z4) {
                                i13 = i11;
                            }
                            if (!z4) {
                                i11 = i13;
                            }
                            int i14 = i9;
                            MediaCodecInfo.CodecCapabilities codecCapabilities = l44Var.d;
                            if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                point = null;
                            } else {
                                int widthAlignment = videoCapabilities.getWidthAlignment();
                                int heightAlignment = videoCapabilities.getHeightAlignment();
                                point = new Point(sq7.g(i13, widthAlignment) * widthAlignment, sq7.g(i11, heightAlignment) * heightAlignment);
                            }
                            if (point != null) {
                                i = i3;
                                if (l44Var.g(f2, point.x, point.y)) {
                                }
                            } else {
                                i = i3;
                            }
                            i10 = i12 + 1;
                            i3 = i;
                            sl0Var2 = sl0Var;
                            i9 = i14;
                            i8 = i8;
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            te2 te2VarA2 = ue2Var.a();
                            te2VarA2.t = iMax;
                            te2VarA2.u = iMax2;
                            iG0 = Math.max(iG0, E0(l44Var, new ue2(te2VarA2)));
                            q40.I("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                        }
                    }
                    i = i3;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        te2 te2VarA3 = ue2Var.a();
                        te2VarA3.t = iMax;
                        te2VarA3.u = iMax2;
                        iG0 = Math.max(iG0, E0(l44Var, new ue2(te2VarA3)));
                        q40.I("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                    }
                }
            } else {
                sl0Var = sl0Var2;
                i = i3;
            }
            a5Var = new a5(iMax, iMax2, iG0);
        }
        this.p1 = a5Var;
        int i15 = this.P1 ? this.Q1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i2);
        mediaFormat.setInteger("height", i);
        ua1.F(mediaFormat, ue2Var.q);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        ua1.s(mediaFormat, "rotation-degrees", ue2Var.z);
        if (sl0Var != null) {
            sl0 sl0Var3 = sl0Var;
            ua1.s(mediaFormat, "color-transfer", sl0Var3.c);
            ua1.s(mediaFormat, "color-standard", sl0Var3.a);
            ua1.s(mediaFormat, "color-range", sl0Var3.b);
            byte[] bArr = sl0Var3.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(ue2Var.n) && (pairB = mk0.b(ue2Var)) != null) {
            ua1.s(mediaFormat, "profile", ((Integer) pairB.first).intValue());
        }
        mediaFormat.setInteger("max-width", a5Var.a);
        mediaFormat.setInteger("max-height", a5Var.b);
        ua1.s(mediaFormat, "max-input-size", a5Var.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.j1) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i15 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i15);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.O1));
        }
        G(mediaFormat);
        Surface surfaceH0 = H0(l44Var);
        if (this.s1 != null && !sq7.K(this.f1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new sa6(l44Var, mediaFormat, ue2Var, surfaceH0, mediaCrypto, null);
    }

    public final void T0(long j) {
        f61 f61Var = ((o44) this).U0;
        f61Var.k += j;
        f61Var.l++;
        this.J1 += j;
        this.K1++;
    }

    public final void U(i61 i61Var) {
        if (this.r1) {
            ByteBuffer byteBuffer = i61Var.E;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        h44 h44Var = ((o44) this).l0;
                        h44Var.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        h44Var.c(bundle);
                    }
                }
            }
        }
    }

    public final boolean Z(ue2 ue2Var) throws fx1 {
        lv7 lv7Var = this.s1;
        if (lv7Var == null || lv7Var.b()) {
            return true;
        }
        try {
            return this.s1.p(ue2Var);
        } catch (kv7 e) {
            throw d(e, ue2Var, false, 7000);
        }
    }

    public final void a0(Exception exc) {
        q40.m("MediaCodecVideoRenderer", "Video codec error", exc);
        hv7 hv7Var = this.h1;
        Handler handler = (Handler) hv7Var.x;
        if (handler != null) {
            handler.post(new fv7(hv7Var, exc, 1));
        }
    }

    public final void b0(long j, String str, long j2) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        hv7 hv7Var = this.h1;
        Handler handler = (Handler) hv7Var.x;
        if (handler != null) {
            str2 = str;
            handler.post(new fv7(hv7Var, str2, j, j2));
        } else {
            str2 = str;
        }
        this.q1 = D0(str2);
        l44 l44Var = ((o44) this).s0;
        l44Var.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(l44Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = l44Var.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.r1 = z;
        L0();
    }

    public final void c(int i, Object obj) {
        if (i == 1) {
            N0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            xt7 xt7Var = (xt7) obj;
            this.S1 = xt7Var;
            lv7 lv7Var = this.s1;
            if (lv7Var != null) {
                lv7Var.v(xt7Var);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.Q1 != iIntValue) {
                this.Q1 = iIntValue;
                if (this.P1) {
                    n0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.A1 = iIntValue2;
            h44 h44Var = ((o44) this).l0;
            if (h44Var != null) {
                h44Var.m(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.B1 = iIntValue3;
            lv7 lv7Var2 = this.s1;
            if (lv7Var2 != null) {
                lv7Var2.l(iIntValue3);
                return;
            }
            eu7 eu7Var = this.k1.b;
            if (eu7Var.j == iIntValue3) {
                return;
            }
            eu7Var.j = iIntValue3;
            eu7Var.d(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(yt7.a)) {
                lv7 lv7Var3 = this.s1;
                if (lv7Var3 == null || !lv7Var3.b()) {
                    return;
                }
                this.s1.w();
                return;
            }
            this.v1 = list;
            lv7 lv7Var4 = this.s1;
            if (lv7Var4 != null) {
                lv7Var4.r(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            zq6 zq6Var = (zq6) obj;
            if (zq6Var.a == 0 || zq6Var.b == 0) {
                return;
            }
            this.y1 = zq6Var;
            lv7 lv7Var5 = this.s1;
            if (lv7Var5 != null) {
                Surface surface = this.w1;
                surface.getClass();
                lv7Var5.e(surface, zq6Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.O1 = ((Integer) obj).intValue();
                h44 h44Var2 = ((o44) this).l0;
                if (h44Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.O1));
                    h44Var2.c(bundle);
                }
                break;
            case 17:
                Surface surface2 = this.w1;
                N0(null);
                obj.getClass();
                ((y44) obj).c(1, surface2);
                break;
            case 18:
                qg6 qg6Var = this.G1;
                boolean z = qg6Var != null && qg6Var.b;
                qg6 qg6Var2 = (qg6) obj;
                this.G1 = qg6Var2;
                if (z != (qg6Var2 != null && qg6Var2.b)) {
                    A0(((o44) this).m0);
                }
                break;
            default:
                super.c(i, obj);
                break;
        }
    }

    public final void c0(lk0 lk0Var) {
        hv7 hv7Var = this.h1;
        Handler handler = (Handler) hv7Var.x;
        if (handler != null) {
            handler.post(new wp5(hv7Var, 15, lk0Var));
        }
    }

    public final void d0(String str) {
        hv7 hv7Var = this.h1;
        Handler handler = (Handler) hv7Var.x;
        if (handler != null) {
            handler.post(new fv7(hv7Var, str, 2));
        }
    }

    public final k61 e0(d68 d68Var) {
        k61 k61VarE0 = super.e0(d68Var);
        ue2 ue2Var = (ue2) d68Var.z;
        ue2Var.getClass();
        hv7 hv7Var = this.h1;
        Handler handler = (Handler) hv7Var.x;
        if (handler != null) {
            handler.post(new cs(hv7Var, ue2Var, k61VarE0, 24));
        }
        au7 au7Var = this.n1;
        if (au7Var != null) {
            au7Var.b();
        }
        return k61VarE0;
    }

    public final void f0(ue2 ue2Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        h44 h44Var = ((o44) this).l0;
        if (h44Var != null) {
            h44Var.m(this.A1);
        }
        if (this.P1) {
            i = ue2Var.u;
            integer = ue2Var.v;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = ue2Var.A;
        int i2 = ue2Var.z;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.M1 = new nv7(f, i, integer);
        lv7 lv7Var = this.s1;
        if (lv7Var == null || !this.V1) {
            this.k1.f(ue2Var.y);
        } else {
            te2 te2VarA = ue2Var.a();
            te2VarA.t = i;
            te2VarA.u = integer;
            te2VarA.z = f;
            ue2 ue2Var2 = new ue2(te2VarA);
            int i4 = this.u1;
            List list = this.v1;
            if (list == null) {
                c33 c33Var = e33.y;
                list = g06.B;
            }
            lv7Var.i(ue2Var2, ((o44) this).V0.b, i4, list);
            this.u1 = 2;
        }
        this.V1 = false;
    }

    public final void h() {
        lv7 lv7Var = this.s1;
        if (lv7Var == null) {
            zt7 zt7Var = this.k1;
            if (zt7Var.e == 0) {
                zt7Var.e = 1;
                return;
            }
            return;
        }
        int i = this.u1;
        if (i == 0 || i == 1) {
            this.u1 = 0;
        } else {
            lv7Var.x();
        }
    }

    public final void h0(long j) {
        super.h0(j);
        if (this.P1) {
            return;
        }
        this.F1--;
    }

    public final void i0() {
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            lv7Var.k();
            if (this.T1 == -9223372036854775807L) {
                this.T1 = ((o44) this).V0.b;
            }
            this.s1.j(-this.T1);
        } else {
            this.k1.e(2);
        }
        this.V1 = true;
        L0();
    }

    public final void j0(i61 i61Var) {
        this.W1 = 0;
        int iO = O(i61Var);
        if ((Build.VERSION.SDK_INT < 34 || (iO & 32) == 0) && !this.P1) {
            this.F1++;
        }
    }

    public final String k() {
        return "MediaCodecVideoRenderer";
    }

    public final boolean l0(long j, long j2, h44 h44Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ue2 ue2Var) {
        h44Var.getClass();
        long j4 = j3 - ((o44) this).V0.c;
        int i4 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.o1;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            i4++;
            priorityQueue.poll();
        }
        R0(i4, 0);
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            if (!z || z2) {
                return lv7Var.o(j3, new v44(this, h44Var, i, j4));
            }
            Q0(h44Var, i);
            return true;
        }
        int iA = this.k1.a(j3, j, j2, ((o44) this).V0.b, z, z2, this.l1);
        v40 v40Var = this.l1;
        au7 au7Var = this.n1;
        if (au7Var != null && iA != 5 && iA != 4) {
            au7Var.a(j3, v40Var.a);
        }
        if (iA == 0) {
            ((py) this).D.getClass();
            long jNanoTime = System.nanoTime();
            xt7 xt7Var = this.S1;
            if (xt7Var != null) {
                xt7Var.d(j4, jNanoTime, ue2Var, ((o44) this).n0);
            }
            M0(h44Var, i, jNanoTime);
            T0(v40Var.a);
            return true;
        }
        if (iA == 1) {
            long j5 = v40Var.b;
            long j6 = v40Var.a;
            if (j5 == this.L1) {
                Q0(h44Var, i);
            } else {
                xt7 xt7Var2 = this.S1;
                if (xt7Var2 != null) {
                    xt7Var2.d(j4, j5, ue2Var, ((o44) this).n0);
                }
                M0(h44Var, i, j5);
            }
            T0(j6);
            this.L1 = j5;
            return true;
        }
        if (iA == 2) {
            Trace.beginSection("dropVideoBuffer");
            h44Var.e(i);
            Trace.endSection();
            R0(0, 1);
            T0(v40Var.a);
            return true;
        }
        if (iA == 3) {
            Q0(h44Var, i);
            T0(v40Var.a);
            return true;
        }
        if (iA != 4 && iA != 5) {
            a66.m(String.valueOf(iA));
        }
        return false;
    }

    public final boolean m() {
        if (!((o44) this).Q0) {
            return false;
        }
        lv7 lv7Var = this.s1;
        return lv7Var == null || lv7Var.f();
    }

    public final boolean o() {
        boolean z;
        boolean zH;
        if (((o44) this).c0 == null) {
            z = false;
        } else {
            if (l()) {
                zH = ((py) this).K;
            } else {
                tc6 tc6Var = ((py) this).F;
                tc6Var.getClass();
                zH = tc6Var.h();
            }
            if (!zH && ((o44) this).B0 < 0) {
                if (((o44) this).z0 != -9223372036854775807L) {
                    ((py) this).D.getClass();
                    if (SystemClock.elapsedRealtime() < ((o44) this).z0) {
                    }
                }
                z = false;
            }
            z = true;
        }
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            return lv7Var.u(z);
        }
        if (z && (((o44) this).l0 == null || this.P1)) {
            return true;
        }
        return this.k1.b(z);
    }

    public final void o0() {
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            lv7Var.k();
        }
    }

    public final void p() {
        f61 f61Var;
        hv7 hv7Var = this.h1;
        this.N1 = null;
        this.U1 = -9223372036854775807L;
        L0();
        this.z1 = false;
        this.R1 = null;
        this.I1 = true;
        int i = 17;
        try {
            super.p();
            f61Var = ((o44) this).U0;
            hv7Var.getClass();
            synchronized (f61Var) {
            }
        } finally {
            f61Var = ((o44) this).U0;
            hv7Var.getClass();
            synchronized (f61Var) {
                Handler handler = (Handler) hv7Var.x;
                if (handler != null) {
                    handler.post(new wp5(hv7Var, i, f61Var));
                }
                hv7Var.a(nv7.d);
            }
        }
    }

    public final void q(boolean z, boolean z2) {
        lv7 lv7Var;
        ((o44) this).U0 = new f61();
        q16 q16Var = ((py) this).A;
        q16Var.getClass();
        boolean z3 = q16Var.b;
        t78.s((z3 && this.Q1 == 0) ? false : true);
        if (this.P1 != z3) {
            this.P1 = z3;
            n0();
        }
        f61 f61Var = ((o44) this).U0;
        hv7 hv7Var = this.h1;
        Handler handler = (Handler) hv7Var.x;
        if (handler != null) {
            handler.post(new fv7(hv7Var, f61Var, 5));
        }
        boolean z4 = this.t1;
        zt7 zt7Var = this.k1;
        if (!z4) {
            if (this.v1 != null && this.s1 == null) {
                g55 g55Var = new g55(this.f1, zt7Var);
                g55Var.d = true;
                long j = this.m1;
                g55Var.g = j != -9223372036854775807L ? -j : -9223372036854775807L;
                j57 j57Var = ((py) this).D;
                j57Var.getClass();
                g55Var.e = j57Var;
                t78.s(!g55Var.f);
                if (g55Var.c == null) {
                    g55Var.c = new j55();
                }
                l55 l55Var = new l55(g55Var);
                g55Var.f = true;
                if (1 >= l55Var.p) {
                    l55Var.p = 1;
                }
                SparseArray sparseArray = l55Var.c;
                if (sq7.l(sparseArray, 0)) {
                    lv7Var = (lv7) sparseArray.get(0);
                } else {
                    h55 h55Var = new h55(l55Var, l55Var.a);
                    l55Var.g.add(h55Var);
                    sparseArray.put(0, h55Var);
                    lv7Var = h55Var;
                }
                this.s1 = lv7Var;
            }
            this.t1 = true;
        }
        lv7 lv7Var2 = this.s1;
        if (lv7Var2 == null) {
            j57 j57Var2 = ((py) this).D;
            j57Var2.getClass();
            zt7Var.l = j57Var2;
            zt7Var.e(!z2 ? 1 : 0);
            return;
        }
        lv7Var2.n(new u44(this));
        xt7 xt7Var = this.S1;
        if (xt7Var != null) {
            this.s1.v(xt7Var);
        }
        if (this.w1 != null && !this.y1.equals(zq6.c)) {
            this.s1.e(this.w1, this.y1);
        }
        this.s1.l(this.B1);
        this.s1.c(((o44) this).j0);
        List list = this.v1;
        if (list != null) {
            this.s1.r(list);
        }
        this.u1 = !z2 ? 1 : 0;
        ((o44) this).Y0 = true;
    }

    public final void q0() {
        super.q0();
        this.o1.clear();
        this.F1 = 0;
        this.W1 = 0;
        this.I1 = false;
    }

    public final void r(boolean z, boolean z2, long j) {
        lv7 lv7Var = this.s1;
        if (lv7Var != null && !z) {
            lv7Var.q(true);
        }
        if (z2) {
            this.H1 = j;
        }
        super.r(z, z2, j);
        lv7 lv7Var2 = this.s1;
        zt7 zt7Var = this.k1;
        if (lv7Var2 == null) {
            zt7Var.b.b();
            zt7Var.h = -9223372036854775807L;
            zt7Var.f = -9223372036854775807L;
            zt7Var.e = Math.min(zt7Var.e, 1);
            zt7Var.i = -9223372036854775807L;
        }
        au7 au7Var = this.n1;
        if (au7Var != null) {
            au7Var.b();
        }
        if (z) {
            lv7 lv7Var3 = this.s1;
            if (lv7Var3 != null) {
                lv7Var3.t(false);
            } else {
                zt7Var.c(false);
            }
        }
        L0();
        this.E1 = 0;
    }

    public final void s() {
        lv7 lv7Var = this.s1;
        if (lv7Var == null || !this.g1) {
            return;
        }
        lv7Var.a();
    }

    public final void t() {
        try {
            try {
                ((o44) this).E0 = false;
                p0();
                n0();
                tm1 tm1Var = ((o44) this).f0;
                if (tm1Var != null) {
                    tm1Var.c(null);
                }
                ((o44) this).f0 = null;
                this.t1 = false;
                this.T1 = -9223372036854775807L;
                h45 h45Var = this.x1;
                if (h45Var != null) {
                    h45Var.release();
                    this.x1 = null;
                }
            } catch (Throwable th) {
                tm1 tm1Var2 = ((o44) this).f0;
                if (tm1Var2 != null) {
                    tm1Var2.c(null);
                }
                ((o44) this).f0 = null;
                throw th;
            }
        } catch (Throwable th2) {
            this.t1 = false;
            this.T1 = -9223372036854775807L;
            h45 h45Var2 = this.x1;
            if (h45Var2 != null) {
                h45Var2.release();
                this.x1 = null;
            }
            throw th2;
        }
    }

    public final void u() {
        this.D1 = 0;
        ((py) this).D.getClass();
        this.C1 = SystemClock.elapsedRealtime();
        this.J1 = 0L;
        this.K1 = 0;
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            lv7Var.h();
        } else {
            this.k1.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b */
    public final boolean u0(i61 i61Var) {
        boolean z;
        long j;
        boolean z2 = false;
        if (!J0(i61Var)) {
            long j2 = i61Var.D;
            boolean z3 = j2 < ((py) this).I;
            au7 au7Var = this.n1;
            if (au7Var != null) {
                long j3 = au7Var.a;
                if (j3 == -9223372036854775807L) {
                    j = -9223372036854775807L;
                } else {
                    j = (long) (((j2 - j3) * au7Var.c) + au7Var.b);
                }
                if (j == -9223372036854775807L || j >= this.m1) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if ((z3 || z) && !i61Var.i(268435456)) {
                if (i61Var.i(67108864)) {
                    i61Var.x();
                    z2 = true;
                }
                if (z2) {
                    if (z3) {
                        ((o44) this).U0.d++;
                    } else {
                        this.o1.add(Long.valueOf(i61Var.D));
                        this.W1++;
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final void v() {
        K0();
        int i = this.K1;
        if (i != 0) {
            long j = this.J1;
            hv7 hv7Var = this.h1;
            Handler handler = (Handler) hv7Var.x;
            if (handler != null) {
                handler.post(new fv7(hv7Var, j, i));
            }
            this.J1 = 0L;
            this.K1 = 0;
        }
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            lv7Var.g();
        } else {
            zt7 zt7Var = this.k1;
            zt7Var.d = false;
            zt7Var.i = -9223372036854775807L;
            eu7 eu7Var = zt7Var.b;
            eu7Var.d = false;
            bu7 bu7Var = eu7Var.c;
            if (bu7Var != null) {
                bu7Var.b();
            }
            eu7Var.a();
        }
        au7 au7Var = this.n1;
        if (au7Var != null) {
            au7Var.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027 */
    public final boolean v0() {
        boolean z;
        ue2 ue2Var = ((o44) this).m0;
        long j = this.U1;
        if (j != -9223372036854775807L) {
            if (((o44) this).a1 + 1 + j > Long.MAX_VALUE - (((o44) this).V0.c + j)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        qg6 qg6Var = this.G1;
        return qg6Var == null || !qg6Var.c || this.I1 || this.P1 || (ue2Var != null && ue2Var.p > 0) || z || ((o44) this).V0.e != -9223372036854775807L;
    }

    public final void w(ue2[] ue2VarArr, long j, long j2, z84 z84Var) {
        super.w(ue2VarArr, j, j2, z84Var);
        S0(z84Var);
        au7 au7Var = this.n1;
        if (au7Var != null) {
            au7Var.b();
        }
    }

    public final boolean w0(l44 l44Var) {
        return I0(l44Var);
    }

    public final void x() {
        z84 z84Var = ((py) this).N;
        if (z84Var != null) {
            S0(z84Var);
        }
    }

    public final boolean x0() {
        l44 l44Var = ((o44) this).s0;
        if (this.s1 != null && l44Var != null) {
            String str = l44Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.x0();
    }

    public final void z(long j, long j2) throws fx1 {
        lv7 lv7Var = this.s1;
        if (lv7Var != null) {
            try {
                lv7Var.s(j, j2);
            } catch (kv7 e) {
                throw d(e, e.x, false, 7001);
            }
        }
        super.z(j, j2);
    }

    public final int z0(p70 p70Var, ue2 ue2Var) {
        boolean z;
        int i = 0;
        if (!je4.o(ue2Var.n)) {
            return py.b(0, 0, 0, 0);
        }
        boolean z2 = ue2Var.r != null;
        Context context = this.f1;
        List listF0 = F0(context, p70Var, ue2Var, z2, false);
        if (z2 && listF0.isEmpty()) {
            listF0 = F0(context, p70Var, ue2Var, false, false);
        }
        if (listF0.isEmpty()) {
            return py.b(1, 0, 0, 0);
        }
        int i2 = ue2Var.O;
        if (i2 != 0 && i2 != 2) {
            return py.b(2, 0, 0, 0);
        }
        l44 l44Var = (l44) listF0.get(0);
        boolean zE = l44Var.e(context, ue2Var);
        if (!zE) {
            int i3 = 1;
            while (true) {
                if (i3 >= listF0.size()) {
                    z = true;
                    break;
                }
                l44 l44Var2 = (l44) listF0.get(i3);
                if (l44Var2.e(context, ue2Var)) {
                    z = false;
                    zE = true;
                    l44Var = l44Var2;
                    break;
                }
                i3++;
            }
        } else {
            z = true;
            break;
        }
        int i4 = zE ? 4 : 3;
        int i5 = l44Var.f(ue2Var) ? 16 : 8;
        int i6 = l44Var.g ? 64 : 0;
        int i7 = z ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(ue2Var.n) && !a51.f(context)) {
            i7 = 256;
        }
        if (zE) {
            List listF1 = F0(context, p70Var, ue2Var, z2, true);
            if (!listF1.isEmpty()) {
                HashMap map = s44.a;
                ArrayList arrayList = new ArrayList(listF1);
                Collections.sort(arrayList, new bb3(2, new m60(context, 8, ue2Var)));
                l44 l44Var3 = (l44) arrayList.get(0);
                if (l44Var3.e(context, ue2Var) && l44Var3.f(ue2Var)) {
                    i = 32;
                }
            }
        }
        return i4 | i5 | i | i6 | i7;
    }
}
