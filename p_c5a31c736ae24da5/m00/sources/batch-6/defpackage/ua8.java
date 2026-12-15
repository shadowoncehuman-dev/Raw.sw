package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ua8 extends oo8 {
    public String B;
    public HashSet C;
    public ok D;
    public Long E;
    public Long F;

    /* JADX WARN: Code duplicated, block: B:102:0x0242 */
    /* JADX WARN: Code duplicated, block: B:117:0x0274 */
    /* JADX WARN: Code duplicated, block: B:121:0x027e */
    /* JADX WARN: Code duplicated, block: B:123:0x0289 */
    /* JADX WARN: Code duplicated, block: B:125:0x0294 */
    /* JADX WARN: Code duplicated, block: B:131:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:133:0x02d3 */
    /* JADX WARN: Code duplicated, block: B:142:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:159:0x0335 */
    /* JADX WARN: Code duplicated, block: B:162:0x0343 */
    /* JADX WARN: Code duplicated, block: B:164:0x035a */
    /* JADX WARN: Code duplicated, block: B:190:0x0455 */
    /* JADX WARN: Code duplicated, block: B:194:0x0466 */
    /* JADX WARN: Code duplicated, block: B:196:0x0486 */
    /* JADX WARN: Code duplicated, block: B:202:0x049d */
    /* JADX WARN: Code duplicated, block: B:206:0x04b9 */
    /* JADX WARN: Code duplicated, block: B:207:0x04c2 */
    /* JADX WARN: Code duplicated, block: B:211:0x04d0 */
    /* JADX WARN: Code duplicated, block: B:217:0x04e7 */
    /* JADX WARN: Code duplicated, block: B:223:0x051d */
    /* JADX WARN: Code duplicated, block: B:226:0x0526 */
    /* JADX WARN: Code duplicated, block: B:228:0x0532 */
    /* JADX WARN: Code duplicated, block: B:230:0x0554 */
    /* JADX WARN: Code duplicated, block: B:231:0x0558 */
    /* JADX WARN: Code duplicated, block: B:232:0x055a */
    /* JADX WARN: Code duplicated, block: B:236:0x0571 */
    /* JADX WARN: Code duplicated, block: B:247:0x0590 */
    /* JADX WARN: Code duplicated, block: B:249:0x05ac */
    /* JADX WARN: Code duplicated, block: B:252:0x05be */
    /* JADX WARN: Code duplicated, block: B:255:0x05cb */
    /* JADX WARN: Code duplicated, block: B:262:0x060d */
    /* JADX WARN: Code duplicated, block: B:265:0x0621 */
    /* JADX WARN: Code duplicated, block: B:271:0x0654 */
    /* JADX WARN: Code duplicated, block: B:275:0x0695 */
    /* JADX WARN: Code duplicated, block: B:282:0x06bd */
    /* JADX WARN: Code duplicated, block: B:288:0x06cc */
    /* JADX WARN: Code duplicated, block: B:299:0x06f9 */
    /* JADX WARN: Code duplicated, block: B:300:0x06fc */
    /* JADX WARN: Code duplicated, block: B:315:0x072c */
    /* JADX WARN: Code duplicated, block: B:320:0x0737 */
    /* JADX WARN: Code duplicated, block: B:322:0x073b */
    /* JADX WARN: Code duplicated, block: B:326:0x074d */
    /* JADX WARN: Code duplicated, block: B:332:0x077c */
    /* JADX WARN: Code duplicated, block: B:334:0x07a7 */
    /* JADX WARN: Code duplicated, block: B:336:0x07ae */
    /* JADX WARN: Code duplicated, block: B:339:0x07bf */
    /* JADX WARN: Code duplicated, block: B:343:0x07d9 */
    /* JADX WARN: Code duplicated, block: B:346:0x07e6 */
    /* JADX WARN: Code duplicated, block: B:349:0x07ee */
    /* JADX WARN: Code duplicated, block: B:352:0x07fd */
    /* JADX WARN: Code duplicated, block: B:354:0x0810 */
    /* JADX WARN: Code duplicated, block: B:358:0x084b */
    /* JADX WARN: Code duplicated, block: B:365:0x0873 */
    /* JADX WARN: Code duplicated, block: B:371:0x0884 */
    /* JADX WARN: Code duplicated, block: B:382:0x08b3 */
    /* JADX WARN: Code duplicated, block: B:385:0x08ba */
    /* JADX WARN: Code duplicated, block: B:400:0x08ee */
    /* JADX WARN: Code duplicated, block: B:404:0x08f8 */
    /* JADX WARN: Code duplicated, block: B:406:0x08fc */
    /* JADX WARN: Code duplicated, block: B:410:0x090c */
    /* JADX WARN: Code duplicated, block: B:414:0x092d */
    /* JADX WARN: Code duplicated, block: B:417:0x093e */
    /* JADX WARN: Code duplicated, block: B:419:0x0955 */
    /* JADX WARN: Code duplicated, block: B:421:0x0963 */
    /* JADX WARN: Code duplicated, block: B:423:0x096e */
    /* JADX WARN: Code duplicated, block: B:425:0x0999 */
    /* JADX WARN: Code duplicated, block: B:428:0x09a3 */
    /* JADX WARN: Code duplicated, block: B:441:0x0a0e */
    /* JADX WARN: Code duplicated, block: B:442:0x0a17 */
    /* JADX WARN: Code duplicated, block: B:446:0x0a2a */
    /* JADX WARN: Code duplicated, block: B:451:0x0a53 */
    /* JADX WARN: Code duplicated, block: B:464:0x0ad9 */
    /* JADX WARN: Code duplicated, block: B:467:0x0ae1 */
    /* JADX WARN: Code duplicated, block: B:533:0x062f */
    /* JADX WARN: Code duplicated, block: B:534:0x0646 */
    /* JADX WARN: Code duplicated, block: B:536:0x061b */
    /* JADX WARN: Code duplicated, block: B:537:0x061b */
    /* JADX WARN: Code duplicated, block: B:539:0x06f4 */
    /* JADX WARN: Code duplicated, block: B:540:0x076b */
    /* JADX WARN: Code duplicated, block: B:541:0x075f */
    /* JADX WARN: Code duplicated, block: B:545:0x07cc */
    /* JADX WARN: Code duplicated, block: B:546:0x07d2 */
    /* JADX WARN: Code duplicated, block: B:550:0x08ae */
    /* JADX WARN: Code duplicated, block: B:551:0x091e */
    /* JADX WARN: Code duplicated, block: B:553:0x0a2f */
    /* JADX WARN: Code duplicated, block: B:554:0x0a22 */
    /* JADX WARN: Code duplicated, block: B:555:0x09fa */
    /* JADX WARN: Code duplicated, block: B:559:0x0aaf */
    /* JADX WARN: Code duplicated, block: B:561:0x0a4d */
    /* JADX WARN: Code duplicated, block: B:568:0x04a9 */
    /* JADX WARN: Code duplicated, block: B:570:0x0497 */
    /* JADX WARN: Code duplicated, block: B:573:0x04f3 */
    /* JADX WARN: Code duplicated, block: B:576:0x04e1 */
    /* JADX WARN: Code duplicated, block: B:584:0x05d2 */
    /* JADX WARN: Code duplicated, block: B:587:0x0360 */
    /* JADX WARN: Code duplicated, block: B:601:0x023e */
    /* JADX WARN: Code duplicated, block: B:64:0x018e */
    /* JADX WARN: Code duplicated, block: B:67:0x0195 */
    /* JADX WARN: Code duplicated, block: B:74:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v209 */
    /* JADX WARN: Type inference failed for: r0v210 */
    /* JADX WARN: Type inference failed for: r0v31, types: [np6, ok] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20, types: [np6, ok] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2, types: [ni8] */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29, types: [ni8] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v36 */
    /* JADX WARN: Type inference failed for: r17v37 */
    /* JADX WARN: Type inference failed for: r17v38 */
    /* JADX WARN: Type inference failed for: r17v39 */
    /* JADX WARN: Type inference failed for: r17v40 */
    /* JADX WARN: Type inference failed for: r17v41 */
    /* JADX WARN: Type inference failed for: r17v42 */
    /* JADX WARN: Type inference failed for: r17v43 */
    /* JADX WARN: Type inference failed for: r17v44 */
    /* JADX WARN: Type inference failed for: r17v45 */
    /* JADX WARN: Type inference failed for: r17v46 */
    /* JADX WARN: Type inference failed for: r17v47 */
    /* JADX WARN: Type inference failed for: r17v48 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v20, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v30 */
    /* JADX WARN: Type inference failed for: r19v31 */
    /* JADX WARN: Type inference failed for: r19v32 */
    /* JADX WARN: Type inference failed for: r19v33 */
    /* JADX WARN: Type inference failed for: r19v34 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v30 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v32 */
    /* JADX WARN: Type inference failed for: r21v37 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v73, types: [a20] */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v69, types: [a20] */
    /* JADX WARN: Type inference failed for: r3v83, types: [a20] */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r41v10 */
    /* JADX WARN: Type inference failed for: r41v11 */
    /* JADX WARN: Type inference failed for: r41v13 */
    /* JADX WARN: Type inference failed for: r41v14, types: [ni8] */
    /* JADX WARN: Type inference failed for: r41v15 */
    /* JADX WARN: Type inference failed for: r41v16 */
    /* JADX WARN: Type inference failed for: r41v17 */
    /* JADX WARN: Type inference failed for: r41v18 */
    /* JADX WARN: Type inference failed for: r41v19 */
    /* JADX WARN: Type inference failed for: r41v20 */
    /* JADX WARN: Type inference failed for: r41v21 */
    /* JADX WARN: Type inference failed for: r41v22 */
    /* JADX WARN: Type inference failed for: r41v23, types: [ni8] */
    /* JADX WARN: Type inference failed for: r41v24 */
    /* JADX WARN: Type inference failed for: r41v25 */
    /* JADX WARN: Type inference failed for: r41v26 */
    /* JADX WARN: Type inference failed for: r41v27 */
    /* JADX WARN: Type inference failed for: r41v28 */
    /* JADX WARN: Type inference failed for: r41v29 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r41v30 */
    /* JADX WARN: Type inference failed for: r41v31 */
    /* JADX WARN: Type inference failed for: r41v32 */
    /* JADX WARN: Type inference failed for: r41v33 */
    /* JADX WARN: Type inference failed for: r41v34 */
    /* JADX WARN: Type inference failed for: r41v35 */
    /* JADX WARN: Type inference failed for: r41v37 */
    /* JADX WARN: Type inference failed for: r41v38 */
    /* JADX WARN: Type inference failed for: r41v39 */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r41v40 */
    /* JADX WARN: Type inference failed for: r41v41 */
    /* JADX WARN: Type inference failed for: r41v42 */
    /* JADX WARN: Type inference failed for: r41v43 */
    /* JADX WARN: Type inference failed for: r41v44 */
    /* JADX WARN: Type inference failed for: r41v45 */
    /* JADX WARN: Type inference failed for: r41v46 */
    /* JADX WARN: Type inference failed for: r41v47 */
    /* JADX WARN: Type inference failed for: r41v48 */
    /* JADX WARN: Type inference failed for: r41v49 */
    /* JADX WARN: Type inference failed for: r41v5 */
    /* JADX WARN: Type inference failed for: r41v50 */
    /* JADX WARN: Type inference failed for: r41v51 */
    /* JADX WARN: Type inference failed for: r41v52 */
    /* JADX WARN: Type inference failed for: r41v53 */
    /* JADX WARN: Type inference failed for: r41v54 */
    /* JADX WARN: Type inference failed for: r41v55 */
    /* JADX WARN: Type inference failed for: r41v56 */
    /* JADX WARN: Type inference failed for: r41v57 */
    /* JADX WARN: Type inference failed for: r41v58 */
    /* JADX WARN: Type inference failed for: r41v59 */
    /* JADX WARN: Type inference failed for: r41v6 */
    /* JADX WARN: Type inference failed for: r41v60 */
    /* JADX WARN: Type inference failed for: r41v7 */
    /* JADX WARN: Type inference failed for: r41v8 */
    /* JADX WARN: Type inference failed for: r41v9 */
    /* JADX WARN: Type inference failed for: r42v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r42v10 */
    /* JADX WARN: Type inference failed for: r42v11 */
    /* JADX WARN: Type inference failed for: r42v12 */
    /* JADX WARN: Type inference failed for: r42v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r42v14 */
    /* JADX WARN: Type inference failed for: r42v15 */
    /* JADX WARN: Type inference failed for: r42v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r42v17 */
    /* JADX WARN: Type inference failed for: r42v18 */
    /* JADX WARN: Type inference failed for: r42v19 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v20 */
    /* JADX WARN: Type inference failed for: r42v21 */
    /* JADX WARN: Type inference failed for: r42v22 */
    /* JADX WARN: Type inference failed for: r42v23 */
    /* JADX WARN: Type inference failed for: r42v24 */
    /* JADX WARN: Type inference failed for: r42v25 */
    /* JADX WARN: Type inference failed for: r42v26 */
    /* JADX WARN: Type inference failed for: r42v27 */
    /* JADX WARN: Type inference failed for: r42v28 */
    /* JADX WARN: Type inference failed for: r42v29 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v30 */
    /* JADX WARN: Type inference failed for: r42v31 */
    /* JADX WARN: Type inference failed for: r42v32 */
    /* JADX WARN: Type inference failed for: r42v33 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r42v6 */
    /* JADX WARN: Type inference failed for: r42v7 */
    /* JADX WARN: Type inference failed for: r42v8 */
    /* JADX WARN: Type inference failed for: r42v9 */
    /* JADX WARN: Type inference failed for: r4v31, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v36, types: [ni8] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v50, types: [qp1] */
    /* JADX WARN: Type inference failed for: r7v51, types: [qp1] */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v70, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v71, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r7v92 */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r7v98 */
    /* JADX WARN: Type inference failed for: r9v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList k1(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        boolean z2;
        boolean z3;
        String str2;
        ?? r7;
        Map map;
        ?? Query;
        Object obj;
        ?? r5;
        SQLiteDatabase sQLiteDatabaseV1;
        Throwable th;
        SQLiteException e;
        ?? r17;
        Object obj2;
        Object obj3;
        ?? r21;
        Map map2;
        String str3;
        ni8 ni8Var;
        Map map3;
        Iterator it;
        Object obj4;
        Object obj5;
        Map map4;
        Map map5;
        Map map6;
        String str4;
        Integer num;
        ui8 ui8Var;
        BitSet bitSet;
        BitSet bitSet2;
        ok okVar;
        ui8 ui8Var2;
        ok okVar2;
        List<lf8> list3;
        long jLongValue;
        Integer numValueOf;
        int i;
        boolean z4;
        Iterator it2;
        xi8 xi8Var;
        Long lValueOf;
        String str5;
        ec8 ec8VarE0;
        String str6;
        ?? okVar3;
        Throwable th2;
        ?? r8;
        SQLiteException e2;
        Cursor cursorRawQuery;
        ?? r0;
        ok okVar4;
        Iterator it3;
        Integer num2;
        ui8 ui8Var3;
        List list4;
        ?? r18;
        Iterator it4;
        ni8 ni8Var2;
        Integer numValueOf2;
        List arrayList;
        ?? r41;
        ?? it5;
        ?? it6;
        String str7;
        ArrayList arrayList2;
        ec8 ec8VarE1;
        ni8 ni8Var3;
        String str8;
        ContentValues contentValues;
        SQLiteException e3;
        ?? r42;
        ?? r19;
        ?? it7;
        np6 okVar5;
        String strQ;
        Map map7;
        ?? r110;
        ?? r43;
        ?? r16;
        Map map8;
        Iterator it8;
        ?? r44;
        ?? r111;
        np6 np6Var;
        Map map9;
        Integer num3;
        int iIntValue;
        Iterator it9;
        boolean zB;
        ?? r45;
        np6 np6Var2;
        Map map10;
        Map map11;
        sf8 sf8Var;
        Integer numValueOf3;
        oa8 oa8Var;
        int i2;
        Integer numValueOf4;
        ec8 ec8VarE2;
        ?? r9;
        ?? r10;
        ok okVar6;
        Throwable th3;
        Cursor cursor;
        SQLiteException e4;
        ?? r112;
        ?? r46;
        ?? r113;
        Map map12;
        ?? r47;
        ?? r114;
        ?? r115;
        Map map13;
        Cursor cursorQuery;
        Integer numValueOf5;
        List list5;
        ?? r48;
        List arrayList3;
        ?? qp1Var;
        ?? okVar7;
        zh8 zh8Var;
        zh8 zh8VarD;
        rc8 rc8VarM1;
        long j;
        String strR;
        Map map14;
        Integer num4;
        int iIntValue2;
        Iterator it10;
        boolean zA;
        ?? r11;
        Map map15;
        Integer num5;
        oa8 oa8Var2;
        ?? r49;
        int iP;
        rr8 rr8Var;
        boolean z5;
        ec8 ec8VarE3;
        String str9;
        ok okVar8;
        Throwable th4;
        ?? r12;
        SQLiteException e5;
        ?? r116;
        ?? r2;
        ?? r410;
        ?? r411;
        ?? Query2;
        ?? r412;
        ?? r413;
        ?? r117;
        ?? r414;
        Integer numValueOf6;
        List list6;
        ?? r415;
        List arrayList4;
        String[] strArr;
        String[] strArr2;
        Object obj6;
        ok okVar9;
        Object obj7;
        int i3;
        ?? r6;
        Object obj8;
        Object obj9;
        Throwable th5;
        ?? r13;
        SQLiteException e6;
        ?? r118;
        ?? r119;
        ?? r14;
        List list7;
        String[] strArr3;
        ni8 ni8Var4 = (ni8) ((ko8) this).y;
        lq7.i(str);
        lq7.l(list);
        lq7.l(list2);
        this.B = str;
        this.C = new HashSet();
        this.D = new ok();
        this.E = l;
        this.F = l2;
        Iterator it11 = list.iterator();
        while (true) {
            if (!it11.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((zh8) it11.next()).r())) {
                z2 = true;
                break;
            }
        }
        up8.a();
        boolean zQ1 = ni8Var4.A.q1(this.B, xf8.F0);
        up8.a();
        boolean zQ2 = ni8Var4.A.q1(this.B, xf8.E0);
        fp8 fp8Var = ((eo8) this).z;
        if (z2) {
            ec8 ec8VarE4 = fp8Var.e0();
            String str10 = this.B;
            ec8VarE4.h1();
            ec8VarE4.f1();
            lq7.i(str10);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                strArr3 = new String[]{str10};
                ec8VarE4.V1().update("events", contentValues2, "app_id = ?", strArr3);
            } catch (SQLiteException e7) {
                ((ni8) ((ko8) ec8VarE4).y).q().k1().d(yg8.o1(str10), e7, "Error resetting session-scoped event counts. appId");
            }
        }
        Map map16 = Collections.EMPTY_MAP;
        Object obj10 = "Failed to merge filter. appId";
        Object objO1 = "Database error querying filters. appId";
        String str11 = "audience_id";
        try {
            try {
                try {
                    if (zQ2 && zQ1) {
                        ec8 ec8VarE5 = fp8Var.e0();
                        ni8 ni8Var5 = (ni8) ((ko8) ec8VarE5).y;
                        String str12 = this.B;
                        lq7.i(str12);
                        z3 = z2;
                        ok okVar10 = new ok();
                        try {
                            ?? Query3 = ec8VarE5.V1().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str12}, null, null, null);
                            try {
                                try {
                                    if (Query3.moveToFirst()) {
                                        str2 = "data";
                                        Query3 = Query3;
                                        ?? r120 = "event_filters";
                                        while (true) {
                                            try {
                                                try {
                                                    try {
                                                        lf8 lf8Var = (lf8) ((kf8) dh8.T1(lf8.A(), Query3.getBlob(1))).d();
                                                        if (lf8Var.u()) {
                                                            Integer numValueOf7 = Integer.valueOf(Query3.getInt(0));
                                                            List list8 = (List) okVar10.get(numValueOf7);
                                                            if (list8 == null) {
                                                                ArrayList arrayList5 = new ArrayList();
                                                                okVar10.put(numValueOf7, arrayList5);
                                                                list7 = arrayList5;
                                                            } else {
                                                                list7 = list8;
                                                            }
                                                            list7.add(lf8Var);
                                                            r14 = list7;
                                                            r120 = Query3;
                                                        } else {
                                                            r120 = Query3;
                                                            r14 = Query3;
                                                        }
                                                    } catch (IOException e8) {
                                                        r120 = Query3;
                                                        a20 a20VarK1 = ni8Var5.q().k1();
                                                        wg8 wg8VarO1 = yg8.o1(str12);
                                                        a20VarK1.d(wg8VarO1, e8, "Failed to merge filter. appId");
                                                        r14 = wg8VarO1;
                                                    }
                                                    if (!r120.moveToNext()) {
                                                        break;
                                                    }
                                                    Query3 = r120;
                                                    r120 = r120;
                                                } catch (SQLiteException e9) {
                                                    e6 = e9;
                                                    r119 = Query3;
                                                    r13 = r119;
                                                    try {
                                                        ni8Var5.q().k1().d(yg8.o1(str12), e6, "Database error querying filters. appId");
                                                        map16 = Collections.EMPTY_MAP;
                                                        r7 = r13;
                                                        if (r13 != 0) {
                                                            r13.close();
                                                            r7 = r13;
                                                        }
                                                        map = map16;
                                                        Query = r7;
                                                    } catch (Throwable th6) {
                                                        th5 = th6;
                                                        if (r13 != 0) {
                                                            r13.close();
                                                        }
                                                        throw th5;
                                                    }
                                                }
                                            } catch (SQLiteException e10) {
                                                e6 = e10;
                                                r119 = r120;
                                                r13 = r119;
                                                try {
                                                    ni8Var5.q().k1().d(yg8.o1(str12), e6, "Database error querying filters. appId");
                                                    map16 = Collections.EMPTY_MAP;
                                                    r7 = r13;
                                                    if (r13 != 0) {
                                                        r13.close();
                                                        r7 = r13;
                                                    }
                                                    map = map16;
                                                    Query = r7;
                                                } catch (Throwable th7) {
                                                    th5 = th7;
                                                    if (r13 != 0) {
                                                        r13.close();
                                                    }
                                                    throw th5;
                                                }
                                            } catch (Throwable th8) {
                                                th5 = th8;
                                                r118 = r120;
                                                r13 = r118;
                                                if (r13 != 0) {
                                                    r13.close();
                                                }
                                                throw th5;
                                            }
                                        }
                                        r120.close();
                                        map = okVar10;
                                        Query = r14;
                                    } else {
                                        str2 = "data";
                                        Query3.close();
                                        r7 = Query3;
                                    }
                                } catch (Throwable th9) {
                                    th5 = th9;
                                    r118 = Query3;
                                }
                            } catch (SQLiteException e11) {
                                e6 = e11;
                                str2 = "data";
                            }
                        } catch (SQLiteException e12) {
                            e6 = e12;
                            str2 = "data";
                            r13 = 0;
                        } catch (Throwable th10) {
                            th5 = th10;
                            r13 = 0;
                        }
                        ec8 ec8VarE6 = fp8Var.e0();
                        obj = (ni8) ((ko8) ec8VarE6).y;
                        r5 = this.B;
                        ec8VarE6.h1();
                        ec8VarE6.f1();
                        lq7.i(r5);
                        sQLiteDatabaseV1 = ec8VarE6.V1();
                        try {
                            try {
                                strArr = new String[]{"audience_id", "current_results"};
                                obj3 = "app_id=?";
                                strArr2 = new String[]{r5};
                                Query = sQLiteDatabaseV1.query("audience_filter_values", strArr, "app_id=?", strArr2, null, null, null);
                                try {
                                    if (Query.moveToFirst()) {
                                        okVar9 = new ok();
                                        r17 = obj;
                                        obj7 = "Failed to merge filter. appId";
                                        r21 = r5;
                                        obj2 = strArr;
                                        r21 = strArr2;
                                        while (true) {
                                            try {
                                                try {
                                                    i3 = Query.getInt(0);
                                                    try {
                                                        ui8 ui8Var4 = (ui8) ((ti8) dh8.T1(ui8.w(), Query.getBlob(1))).d();
                                                        Object objValueOf = Integer.valueOf(i3);
                                                        okVar9.put(objValueOf, ui8Var4);
                                                        obj2 = obj7;
                                                        obj3 = objO1;
                                                        obj9 = objValueOf;
                                                        obj8 = obj7;
                                                        r6 = r21;
                                                    } catch (IOException e13) {
                                                        a20 a20VarK2 = r17.q().k1();
                                                        obj2 = obj7;
                                                        obj3 = objO1;
                                                        try {
                                                            objO1 = yg8.o1(r21);
                                                            Integer numValueOf8 = Integer.valueOf(i3);
                                                            a20VarK2.e(objO1, numValueOf8, e13, "Failed to merge filter results. appId, audienceId, error");
                                                            obj9 = a20VarK2;
                                                            obj8 = "Failed to merge filter results. appId, audienceId, error";
                                                            r6 = numValueOf8;
                                                            obj2 = obj2;
                                                        } catch (SQLiteException e14) {
                                                            e = e14;
                                                            r21 = r21;
                                                            r17.q().k1().d(yg8.o1(r21), e, "Database error querying filter results. appId");
                                                            Map map17 = Collections.EMPTY_MAP;
                                                            if (Query != 0) {
                                                                Query.close();
                                                            }
                                                            map2 = map17;
                                                        }
                                                    }
                                                    if (!Query.moveToNext()) {
                                                        break;
                                                    }
                                                    obj7 = obj2;
                                                    objO1 = obj3;
                                                    r21 = r21;
                                                    obj2 = obj2;
                                                    r21 = r21;
                                                } catch (SQLiteException e15) {
                                                    e = e15;
                                                    obj6 = obj7;
                                                    r21 = r21;
                                                    r17 = r17;
                                                    obj2 = obj6;
                                                    obj3 = objO1;
                                                    r21 = r21;
                                                    r17.q().k1().d(yg8.o1(r21), e, "Database error querying filter results. appId");
                                                    Map map18 = Collections.EMPTY_MAP;
                                                    if (Query != 0) {
                                                        Query.close();
                                                    }
                                                    map2 = map18;
                                                    if (map2.isEmpty()) {
                                                        str4 = "audience_id";
                                                        ni8Var = ni8Var4;
                                                        it6 = r17;
                                                        it5 = obj2;
                                                        r41 = str;
                                                    } else {
                                                        HashSet hashSet = new HashSet(map2.keySet());
                                                        if (z3) {
                                                            str5 = this.B;
                                                            ec8VarE0 = fp8Var.e0();
                                                            str6 = this.B;
                                                            ec8VarE0.h1();
                                                            ec8VarE0.f1();
                                                            lq7.i(str6);
                                                            okVar3 = new ok();
                                                            try {
                                                                try {
                                                                    cursorRawQuery = ec8VarE0.V1().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                                    try {
                                                                        if (cursorRawQuery.moveToFirst()) {
                                                                            do {
                                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                arrayList = (List) okVar3.get(numValueOf2);
                                                                                if (arrayList == null) {
                                                                                    arrayList = new ArrayList();
                                                                                    okVar3.put(numValueOf2, arrayList);
                                                                                }
                                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                            } while (cursorRawQuery.moveToNext());
                                                                        } else {
                                                                            okVar3 = Collections.EMPTY_MAP;
                                                                        }
                                                                    } catch (SQLiteException e16) {
                                                                        e2 = e16;
                                                                        ((ni8) ((ko8) ec8VarE0).y).q().k1().d(yg8.o1(str6), e2, "Database error querying scoped filters. appId");
                                                                        okVar3 = Collections.EMPTY_MAP;
                                                                        r0 = okVar3;
                                                                        if (cursorRawQuery != null) {
                                                                        }
                                                                        lq7.i(str5);
                                                                        okVar4 = new ok();
                                                                        if (!map2.isEmpty()) {
                                                                            it3 = map2.keySet().iterator();
                                                                            while (it3.hasNext()) {
                                                                                num2 = (Integer) it3.next();
                                                                                num2.getClass();
                                                                                ui8Var3 = (ui8) map2.get(num2);
                                                                                list4 = (List) r0.get(num2);
                                                                                if (list4 != null) {
                                                                                }
                                                                                r18 = r0;
                                                                                it4 = it3;
                                                                                ni8Var2 = ni8Var4;
                                                                                okVar4.put(num2, ui8Var3);
                                                                                r0 = r18;
                                                                                str11 = str11;
                                                                                it3 = it4;
                                                                                ni8Var4 = ni8Var2;
                                                                            }
                                                                        }
                                                                        str3 = str11;
                                                                        ni8Var = ni8Var4;
                                                                        map3 = okVar4;
                                                                        it = hashSet.iterator();
                                                                        map6 = map3;
                                                                        map5 = map;
                                                                        map4 = map2;
                                                                        obj5 = obj2;
                                                                        obj4 = str;
                                                                        while (it.hasNext()) {
                                                                            num = (Integer) it.next();
                                                                            num.getClass();
                                                                            ui8Var = (ui8) map6.get(num);
                                                                            bitSet = new BitSet();
                                                                            bitSet2 = new BitSet();
                                                                            okVar = new ok();
                                                                            if (ui8Var != null) {
                                                                                for (xh8 xh8Var : ui8Var.s()) {
                                                                                    if (xh8Var.o()) {
                                                                                        ui8 ui8Var5 = ui8Var;
                                                                                        Integer numValueOf9 = Integer.valueOf(xh8Var.p());
                                                                                        if (xh8Var.q()) {
                                                                                            lValueOf = Long.valueOf(xh8Var.r());
                                                                                        } else {
                                                                                            lValueOf = null;
                                                                                        }
                                                                                        okVar.put(numValueOf9, lValueOf);
                                                                                        ui8Var = ui8Var5;
                                                                                    }
                                                                                }
                                                                            }
                                                                            ui8Var2 = ui8Var;
                                                                            okVar2 = new ok();
                                                                            if (ui8Var2 != null) {
                                                                                it2 = ui8Var2.u().iterator();
                                                                                while (it2.hasNext()) {
                                                                                    xi8Var = (xi8) it2.next();
                                                                                    if (!xi8Var.o()) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            Map map19 = map6;
                                                                            if (ui8Var2 != null) {
                                                                                i = 0;
                                                                                while (i < ui8Var2.p() * 64) {
                                                                                    if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                                                                        z4 = zQ1;
                                                                                        ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                        bitSet2.set(i);
                                                                                        if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                                                            bitSet.set(i);
                                                                                        } else {
                                                                                            okVar.remove(Integer.valueOf(i));
                                                                                        }
                                                                                    } else {
                                                                                        z4 = zQ1;
                                                                                        okVar.remove(Integer.valueOf(i));
                                                                                    }
                                                                                    i++;
                                                                                    zQ1 = z4;
                                                                                }
                                                                            }
                                                                            boolean z6 = zQ1;
                                                                            ui8 ui8Var6 = (ui8) map4.get(num);
                                                                            if (zQ2) {
                                                                                for (lf8 lf8Var2 : list3) {
                                                                                    int iP2 = lf8Var2.p();
                                                                                    Integer num6 = num;
                                                                                    jLongValue = this.F.longValue() / 1000;
                                                                                    if (lf8Var2.x()) {
                                                                                        jLongValue = this.E.longValue() / 1000;
                                                                                    }
                                                                                    numValueOf = Integer.valueOf(iP2);
                                                                                    if (okVar.containsKey(numValueOf)) {
                                                                                        okVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                                    }
                                                                                    if (okVar2.containsKey(numValueOf)) {
                                                                                        okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                    }
                                                                                    num = num6;
                                                                                }
                                                                            }
                                                                            Map map20 = map4;
                                                                            this.D.put(num, new rr8(this, this.B, ui8Var6, bitSet, bitSet2, okVar, okVar2));
                                                                            map5 = map5;
                                                                            zQ1 = z6;
                                                                            map4 = map20;
                                                                            zQ2 = zQ2;
                                                                            obj5 = obj5;
                                                                            map6 = map19;
                                                                            obj4 = map20;
                                                                        }
                                                                        str4 = str3;
                                                                        it6 = it;
                                                                        it5 = obj5;
                                                                        r41 = obj4;
                                                                        str7 = str2;
                                                                        ?? r15 = it5;
                                                                        ?? r121 = obj3;
                                                                        if (!list.isEmpty()) {
                                                                            qp1Var = new qp1(this);
                                                                            okVar7 = new ok();
                                                                            it6 = list.iterator();
                                                                            while (it6.hasNext()) {
                                                                                zh8Var = (zh8) it6.next();
                                                                                zh8VarD = qp1Var.d(this.B, zh8Var);
                                                                                if (zh8VarD != null) {
                                                                                    rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                                                                    fp8Var.e0().F1("events", rc8VarM1);
                                                                                    if (z) {
                                                                                        continue;
                                                                                    } else {
                                                                                        j = rc8VarM1.c;
                                                                                        strR = zh8VarD.r();
                                                                                        map14 = (Map) okVar7.get(strR);
                                                                                        if (map14 == null) {
                                                                                            ec8VarE3 = fp8Var.e0();
                                                                                            ni8 ni8Var6 = (ni8) ((ko8) ec8VarE3).y;
                                                                                            str9 = this.B;
                                                                                            ec8VarE3.h1();
                                                                                            ec8VarE3.f1();
                                                                                            lq7.i(str9);
                                                                                            lq7.i(strR);
                                                                                            okVar8 = new ok();
                                                                                            try {
                                                                                                Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (Query2.moveToFirst()) {
                                                                                                                it5 = str9;
                                                                                                                Query2 = Query2;
                                                                                                                list = list;
                                                                                                                while (true) {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            lf8 lf8Var3 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                                                                            numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                                                                            list6 = (List) okVar8.get(numValueOf6);
                                                                                                                            if (list6 == null) {
                                                                                                                                list = Query2;
                                                                                                                                arrayList4 = new ArrayList();
                                                                                                                                okVar8.put(numValueOf6, arrayList4);
                                                                                                                                r415 = list;
                                                                                                                            } else {
                                                                                                                                r415 = Query2;
                                                                                                                                arrayList4 = list6;
                                                                                                                            }
                                                                                                                            arrayList4.add(lf8Var3);
                                                                                                                            r414 = r415;
                                                                                                                        } catch (IOException e17) {
                                                                                                                            r414 = Query2;
                                                                                                                            ni8Var6.q().k1().d(yg8.o1(it5), e17, r15);
                                                                                                                        }
                                                                                                                        if (!r414.moveToNext()) {
                                                                                                                            break;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        Query2 = r414;
                                                                                                                        list = r414;
                                                                                                                    } catch (SQLiteException e18) {
                                                                                                                        e5 = e18;
                                                                                                                        r413 = Query2;
                                                                                                                        r117 = it5;
                                                                                                                        r2 = r413;
                                                                                                                        r116 = r117;
                                                                                                                        r410 = r413;
                                                                                                                        try {
                                                                                                                            ni8Var6.q().k1().d(yg8.o1(r116), e5, r121);
                                                                                                                            map14 = Collections.EMPTY_MAP;
                                                                                                                            r411 = r410;
                                                                                                                            if (r2 != 0) {
                                                                                                                                r2.close();
                                                                                                                                r411 = r410;
                                                                                                                            }
                                                                                                                        } catch (Throwable th11) {
                                                                                                                            th4 = th11;
                                                                                                                            r12 = r2;
                                                                                                                            if (r12 != 0) {
                                                                                                                                r12.close();
                                                                                                                            }
                                                                                                                            throw th4;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                r414.close();
                                                                                                                map14 = okVar8;
                                                                                                                r411 = r414;
                                                                                                            } else {
                                                                                                                ?? r416 = Query2;
                                                                                                                map14 = Collections.EMPTY_MAP;
                                                                                                                r416.close();
                                                                                                                r411 = r416;
                                                                                                            }
                                                                                                        } catch (SQLiteException e19) {
                                                                                                            e5 = e19;
                                                                                                            r117 = it5;
                                                                                                            r413 = list;
                                                                                                            r2 = r413;
                                                                                                            r116 = r117;
                                                                                                            r410 = r413;
                                                                                                            try {
                                                                                                                ni8Var6.q().k1().d(yg8.o1(r116), e5, r121);
                                                                                                                map14 = Collections.EMPTY_MAP;
                                                                                                                r411 = r410;
                                                                                                                if (r2 != 0) {
                                                                                                                    r2.close();
                                                                                                                    r411 = r410;
                                                                                                                }
                                                                                                            } catch (Throwable th12) {
                                                                                                                th4 = th12;
                                                                                                                r12 = r2;
                                                                                                                if (r12 != 0) {
                                                                                                                    r12.close();
                                                                                                                }
                                                                                                                throw th4;
                                                                                                            }
                                                                                                        } catch (Throwable th13) {
                                                                                                            th4 = th13;
                                                                                                            r412 = list;
                                                                                                            r12 = r412;
                                                                                                            if (r12 != 0) {
                                                                                                                r12.close();
                                                                                                            }
                                                                                                            throw th4;
                                                                                                        }
                                                                                                    } catch (SQLiteException e20) {
                                                                                                        e5 = e20;
                                                                                                        it5 = str9;
                                                                                                    }
                                                                                                } catch (Throwable th14) {
                                                                                                    th4 = th14;
                                                                                                    r412 = Query2;
                                                                                                }
                                                                                            } catch (SQLiteException e21) {
                                                                                                e5 = e21;
                                                                                                r116 = str9;
                                                                                                r2 = 0;
                                                                                                r410 = list;
                                                                                            } catch (Throwable th15) {
                                                                                                th4 = th15;
                                                                                                r12 = 0;
                                                                                            }
                                                                                            okVar7.put(strR, map14);
                                                                                            r41 = ni8Var6;
                                                                                            list = r411;
                                                                                        } else {
                                                                                            r41 = r41;
                                                                                            list = list;
                                                                                        }
                                                                                        it5 = map14.keySet().iterator();
                                                                                        while (it5.hasNext()) {
                                                                                            num4 = (Integer) it5.next();
                                                                                            iIntValue2 = num4.intValue();
                                                                                            if (this.C.contains(num4)) {
                                                                                                ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                                                                            } else {
                                                                                                it10 = ((List) map14.get(num4)).iterator();
                                                                                                zA = true;
                                                                                                r11 = qp1Var;
                                                                                                while (true) {
                                                                                                    if (it10.hasNext()) {
                                                                                                        map15 = map14;
                                                                                                        r41 = r11;
                                                                                                        num5 = num4;
                                                                                                        break;
                                                                                                    }
                                                                                                    lf8 lf8Var4 = (lf8) it10.next();
                                                                                                    r49 = r11;
                                                                                                    num5 = num4;
                                                                                                    map15 = map14;
                                                                                                    oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var4, 0);
                                                                                                    Long l3 = this.E;
                                                                                                    Long l4 = this.F;
                                                                                                    iP = lf8Var4.p();
                                                                                                    rr8Var = (rr8) this.D.get(num5);
                                                                                                    if (rr8Var == null) {
                                                                                                        z5 = false;
                                                                                                    } else {
                                                                                                        z5 = rr8Var.d.get(iP);
                                                                                                    }
                                                                                                    zA = oa8Var2.a(l3, l4, zh8VarD, j, rc8VarM1, z5);
                                                                                                    if (zA) {
                                                                                                        this.C.add(num5);
                                                                                                        r41 = r49;
                                                                                                        break;
                                                                                                    }
                                                                                                    l1(num5).a(oa8Var2);
                                                                                                    num4 = num5;
                                                                                                    map14 = map15;
                                                                                                    r11 = r49;
                                                                                                }
                                                                                                if (!zA) {
                                                                                                    this.C.add(num5);
                                                                                                }
                                                                                                qp1Var = r41;
                                                                                                map14 = map15;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (!z) {
                                                                            return new ArrayList();
                                                                        }
                                                                        if (!list2.isEmpty()) {
                                                                            okVar5 = new ok();
                                                                            it7 = list2.iterator();
                                                                            r19 = it6;
                                                                            r42 = r41;
                                                                            while (it7.hasNext()) {
                                                                                bj8 bj8Var = (bj8) it7.next();
                                                                                strQ = bj8Var.q();
                                                                                map7 = (Map) okVar5.get(strQ);
                                                                                if (map7 == null) {
                                                                                    ec8VarE2 = fp8Var.e0();
                                                                                    r9 = (ni8) ((ko8) ec8VarE2).y;
                                                                                    r10 = this.B;
                                                                                    ec8VarE2.h1();
                                                                                    ec8VarE2.f1();
                                                                                    lq7.i(r10);
                                                                                    lq7.i(strQ);
                                                                                    okVar6 = new ok();
                                                                                    try {
                                                                                        cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (cursorQuery.moveToFirst()) {
                                                                                                        r19 = it7;
                                                                                                        r9 = r9;
                                                                                                        r10 = r10;
                                                                                                        r42 = r42;
                                                                                                        while (true) {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        sf8 sf8Var2 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                                                                        numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                                                                        list5 = (List) okVar6.get(numValueOf5);
                                                                                                                        if (list5 == null) {
                                                                                                                            r42 = r9;
                                                                                                                            arrayList3 = new ArrayList();
                                                                                                                            okVar6.put(numValueOf5, arrayList3);
                                                                                                                            r48 = r42;
                                                                                                                        } else {
                                                                                                                            r48 = r9;
                                                                                                                            arrayList3 = list5;
                                                                                                                        }
                                                                                                                        arrayList3.add(sf8Var2);
                                                                                                                        r111 = r10;
                                                                                                                        r42 = r48;
                                                                                                                    } catch (IOException e22) {
                                                                                                                        ?? r417 = r9;
                                                                                                                        ?? r122 = r10;
                                                                                                                        r417.q().k1().d(yg8.o1(r122), e22, "Failed to merge filter");
                                                                                                                        r111 = r122;
                                                                                                                        r42 = r417;
                                                                                                                    }
                                                                                                                    if (!cursorQuery.moveToNext()) {
                                                                                                                        break;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    r9 = r42;
                                                                                                                    r10 = r111;
                                                                                                                    r42 = r42;
                                                                                                                } catch (SQLiteException e23) {
                                                                                                                    e4 = e23;
                                                                                                                    r111 = r10;
                                                                                                                    cursor = cursorQuery;
                                                                                                                    r113 = r111;
                                                                                                                    r112 = r19;
                                                                                                                    r46 = r42;
                                                                                                                    try {
                                                                                                                        r46.q().k1().d(yg8.o1(r113), e4, r121);
                                                                                                                        map12 = Collections.EMPTY_MAP;
                                                                                                                        map13 = map12;
                                                                                                                        r115 = r113;
                                                                                                                        r114 = r112;
                                                                                                                        r47 = r46;
                                                                                                                        if (cursor != null) {
                                                                                                                            cursor.close();
                                                                                                                            map13 = map12;
                                                                                                                            r115 = r113;
                                                                                                                            r114 = r112;
                                                                                                                            r47 = r46;
                                                                                                                        }
                                                                                                                    } catch (Throwable th16) {
                                                                                                                        th3 = th16;
                                                                                                                        if (cursor != null) {
                                                                                                                            cursor.close();
                                                                                                                        }
                                                                                                                        throw th3;
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (SQLiteException e24) {
                                                                                                                e4 = e24;
                                                                                                                r42 = r9;
                                                                                                                r111 = r10;
                                                                                                                cursor = cursorQuery;
                                                                                                                r113 = r111;
                                                                                                                r112 = r19;
                                                                                                                r46 = r42;
                                                                                                                try {
                                                                                                                    r46.q().k1().d(yg8.o1(r113), e4, r121);
                                                                                                                    map12 = Collections.EMPTY_MAP;
                                                                                                                    map13 = map12;
                                                                                                                    r115 = r113;
                                                                                                                    r114 = r112;
                                                                                                                    r47 = r46;
                                                                                                                    if (cursor != null) {
                                                                                                                        cursor.close();
                                                                                                                        map13 = map12;
                                                                                                                        r115 = r113;
                                                                                                                        r114 = r112;
                                                                                                                        r47 = r46;
                                                                                                                    }
                                                                                                                } catch (Throwable th17) {
                                                                                                                    th3 = th17;
                                                                                                                    if (cursor != null) {
                                                                                                                        cursor.close();
                                                                                                                    }
                                                                                                                    throw th3;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        cursorQuery.close();
                                                                                                        map13 = okVar6;
                                                                                                        r115 = r111;
                                                                                                        r114 = r19;
                                                                                                        r47 = r42;
                                                                                                    } else {
                                                                                                        r114 = it7;
                                                                                                        r47 = r9;
                                                                                                        r115 = r10;
                                                                                                        Map map21 = Collections.EMPTY_MAP;
                                                                                                        cursorQuery.close();
                                                                                                        map13 = map21;
                                                                                                    }
                                                                                                } catch (SQLiteException e25) {
                                                                                                    e4 = e25;
                                                                                                    cursor = cursorQuery;
                                                                                                    r113 = r111;
                                                                                                    r112 = r19;
                                                                                                    r46 = r42;
                                                                                                    try {
                                                                                                        r46.q().k1().d(yg8.o1(r113), e4, r121);
                                                                                                        map12 = Collections.EMPTY_MAP;
                                                                                                        map13 = map12;
                                                                                                        r115 = r113;
                                                                                                        r114 = r112;
                                                                                                        r47 = r46;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                            map13 = map12;
                                                                                                            r115 = r113;
                                                                                                            r114 = r112;
                                                                                                            r47 = r46;
                                                                                                        }
                                                                                                    } catch (Throwable th18) {
                                                                                                        th3 = th18;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                        }
                                                                                                        throw th3;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th19) {
                                                                                                th3 = th19;
                                                                                                cursor = cursorQuery;
                                                                                                if (cursor != null) {
                                                                                                    cursor.close();
                                                                                                }
                                                                                                throw th3;
                                                                                            }
                                                                                        } catch (SQLiteException e26) {
                                                                                            e4 = e26;
                                                                                            r19 = it7;
                                                                                        }
                                                                                    } catch (SQLiteException e27) {
                                                                                        e4 = e27;
                                                                                        r112 = it7;
                                                                                        r46 = r9;
                                                                                        r113 = r10;
                                                                                        cursor = null;
                                                                                    } catch (Throwable th20) {
                                                                                        th3 = th20;
                                                                                        cursor = null;
                                                                                    }
                                                                                    okVar5.put(strQ, map13);
                                                                                    map8 = map13;
                                                                                    r16 = r115;
                                                                                    r110 = r114;
                                                                                    r43 = r47;
                                                                                } else {
                                                                                    r110 = it7;
                                                                                    map8 = map7;
                                                                                    r16 = r111;
                                                                                    r43 = r42;
                                                                                }
                                                                                it8 = map8.keySet().iterator();
                                                                                map9 = map8;
                                                                                np6Var = okVar5;
                                                                                r111 = r16;
                                                                                r44 = r43;
                                                                                while (it8.hasNext()) {
                                                                                    num3 = (Integer) it8.next();
                                                                                    iIntValue = num3.intValue();
                                                                                    if (this.C.contains(num3)) {
                                                                                        ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    it9 = ((List) map9.get(num3)).iterator();
                                                                                    zB = true;
                                                                                    map10 = map9;
                                                                                    np6Var2 = np6Var;
                                                                                    r45 = r44;
                                                                                    while (true) {
                                                                                        if (it9.hasNext()) {
                                                                                            sf8Var = (sf8) it9.next();
                                                                                            map11 = map10;
                                                                                            if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                                                                a20 a20VarN1 = ni8Var.q().n1();
                                                                                                if (sf8Var.o()) {
                                                                                                    numValueOf4 = Integer.valueOf(sf8Var.p());
                                                                                                } else {
                                                                                                    numValueOf4 = null;
                                                                                                }
                                                                                                a20VarN1.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                                                                ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                                                                            }
                                                                                            if (sf8Var.o()) {
                                                                                            }
                                                                                            a20 a20VarL1 = ni8Var.q().l1();
                                                                                            wg8 wg8VarO2 = yg8.o1(this.B);
                                                                                            if (sf8Var.o()) {
                                                                                                numValueOf3 = Integer.valueOf(sf8Var.p());
                                                                                            } else {
                                                                                                numValueOf3 = null;
                                                                                            }
                                                                                            a20VarL1.d(wg8VarO2, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                            this.C.add(num3);
                                                                                            map9 = map11;
                                                                                            np6Var = np6Var2;
                                                                                            it8 = it8;
                                                                                            r111 = map11;
                                                                                            r44 = r45;
                                                                                        } else {
                                                                                            map11 = map10;
                                                                                            np6Var2 = np6Var2;
                                                                                            it8 = it8;
                                                                                            r45 = r45;
                                                                                        }
                                                                                        if (!zB) {
                                                                                            this.C.add(num3);
                                                                                        }
                                                                                        map9 = map11;
                                                                                        np6Var = np6Var2;
                                                                                        it8 = it8;
                                                                                        r111 = map11;
                                                                                        r44 = r45;
                                                                                        l1(num3).a(oa8Var);
                                                                                        iIntValue = i2;
                                                                                        map10 = map11;
                                                                                        np6Var2 = np6Var2;
                                                                                        it8 = it8;
                                                                                        r45 = oa8Var;
                                                                                    }
                                                                                }
                                                                                it7 = r110;
                                                                                okVar5 = np6Var;
                                                                                r19 = r110;
                                                                                r42 = r44;
                                                                            }
                                                                        }
                                                                        arrayList2 = new ArrayList();
                                                                        kk<Integer> kkVar = (kk) this.D.keySet();
                                                                        kkVar.removeAll(this.C);
                                                                        for (Integer num7 : kkVar) {
                                                                            int iIntValue3 = num7.intValue();
                                                                            rr8 rr8Var2 = (rr8) this.D.get(num7);
                                                                            lq7.l(rr8Var2);
                                                                            oh8 oh8VarB = rr8Var2.b(iIntValue3);
                                                                            arrayList2.add(oh8VarB);
                                                                            ec8VarE1 = fp8Var.e0();
                                                                            ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                                                                            str8 = this.B;
                                                                            ui8 ui8VarQ = oh8VarB.q();
                                                                            ec8VarE1.h1();
                                                                            ec8VarE1.f1();
                                                                            lq7.i(str8);
                                                                            lq7.l(ui8VarQ);
                                                                            byte[] bArrA = ui8VarQ.a();
                                                                            contentValues = new ContentValues();
                                                                            contentValues.put("app_id", str8);
                                                                            contentValues.put(str4, num7);
                                                                            contentValues.put("current_results", bArrA);
                                                                            try {
                                                                                try {
                                                                                    if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                        ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                                                                    }
                                                                                } catch (SQLiteException e28) {
                                                                                    e3 = e28;
                                                                                    ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                                                                }
                                                                            } catch (SQLiteException e29) {
                                                                                e3 = e29;
                                                                            }
                                                                        }
                                                                        return arrayList2;
                                                                    }
                                                                } catch (SQLiteException e30) {
                                                                    e2 = e30;
                                                                    cursorRawQuery = null;
                                                                } catch (Throwable th21) {
                                                                    th2 = th21;
                                                                    r8 = 0;
                                                                    if (r8 != 0) {
                                                                        r8.close();
                                                                    }
                                                                    throw th2;
                                                                }
                                                                cursorRawQuery.close();
                                                                r0 = okVar3;
                                                                lq7.i(str5);
                                                                okVar4 = new ok();
                                                                if (!map2.isEmpty()) {
                                                                    it3 = map2.keySet().iterator();
                                                                    while (it3.hasNext()) {
                                                                        num2 = (Integer) it3.next();
                                                                        num2.getClass();
                                                                        ui8Var3 = (ui8) map2.get(num2);
                                                                        list4 = (List) r0.get(num2);
                                                                        if (list4 != null) {
                                                                        }
                                                                        r18 = r0;
                                                                        it4 = it3;
                                                                        ni8Var2 = ni8Var4;
                                                                        okVar4.put(num2, ui8Var3);
                                                                        r0 = r18;
                                                                        str11 = str11;
                                                                        it3 = it4;
                                                                        ni8Var4 = ni8Var2;
                                                                    }
                                                                }
                                                                str3 = str11;
                                                                ni8Var = ni8Var4;
                                                                map3 = okVar4;
                                                            } catch (Throwable th22) {
                                                                th2 = th22;
                                                                r8 = hashSet;
                                                            }
                                                        } else {
                                                            str3 = "audience_id";
                                                            ni8Var = ni8Var4;
                                                            map3 = map2;
                                                        }
                                                        it = hashSet.iterator();
                                                        map6 = map3;
                                                        map5 = map;
                                                        map4 = map2;
                                                        obj5 = obj2;
                                                        obj4 = str;
                                                        while (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            num.getClass();
                                                            ui8Var = (ui8) map6.get(num);
                                                            bitSet = new BitSet();
                                                            bitSet2 = new BitSet();
                                                            okVar = new ok();
                                                            if (ui8Var != null) {
                                                                while (r3.hasNext()) {
                                                                    if (xh8Var.o()) {
                                                                        ui8 ui8Var7 = ui8Var;
                                                                        Integer numValueOf10 = Integer.valueOf(xh8Var.p());
                                                                        if (xh8Var.q()) {
                                                                            lValueOf = Long.valueOf(xh8Var.r());
                                                                        } else {
                                                                            lValueOf = null;
                                                                        }
                                                                        okVar.put(numValueOf10, lValueOf);
                                                                        ui8Var = ui8Var7;
                                                                    }
                                                                }
                                                            }
                                                            ui8Var2 = ui8Var;
                                                            okVar2 = new ok();
                                                            if (ui8Var2 != null) {
                                                                it2 = ui8Var2.u().iterator();
                                                                while (it2.hasNext()) {
                                                                    xi8Var = (xi8) it2.next();
                                                                    if (!xi8Var.o()) {
                                                                    }
                                                                }
                                                            }
                                                            Map map110 = map6;
                                                            if (ui8Var2 != null) {
                                                                i = 0;
                                                                while (i < ui8Var2.p() * 64) {
                                                                    if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                                                        z4 = zQ1;
                                                                        ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                        bitSet2.set(i);
                                                                        if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                                            bitSet.set(i);
                                                                        } else {
                                                                            okVar.remove(Integer.valueOf(i));
                                                                        }
                                                                    } else {
                                                                        z4 = zQ1;
                                                                        okVar.remove(Integer.valueOf(i));
                                                                    }
                                                                    i++;
                                                                    zQ1 = z4;
                                                                }
                                                            }
                                                            boolean z7 = zQ1;
                                                            ui8 ui8Var8 = (ui8) map4.get(num);
                                                            if (zQ2) {
                                                                while (r2.hasNext()) {
                                                                    int iP3 = lf8Var2.p();
                                                                    Integer num8 = num;
                                                                    jLongValue = this.F.longValue() / 1000;
                                                                    if (lf8Var2.x()) {
                                                                        jLongValue = this.E.longValue() / 1000;
                                                                    }
                                                                    numValueOf = Integer.valueOf(iP3);
                                                                    if (okVar.containsKey(numValueOf)) {
                                                                        okVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                    }
                                                                    if (okVar2.containsKey(numValueOf)) {
                                                                        okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                    }
                                                                    num = num8;
                                                                }
                                                            }
                                                            Map map22 = map4;
                                                            this.D.put(num, new rr8(this, this.B, ui8Var8, bitSet, bitSet2, okVar, okVar2));
                                                            map5 = map5;
                                                            zQ1 = z7;
                                                            map4 = map22;
                                                            zQ2 = zQ2;
                                                            obj5 = obj5;
                                                            map6 = map110;
                                                            obj4 = map22;
                                                        }
                                                        str4 = str3;
                                                        it6 = it;
                                                        it5 = obj5;
                                                        r41 = obj4;
                                                    }
                                                    str7 = str2;
                                                    ?? r123 = it5;
                                                    ?? r124 = obj3;
                                                    if (!list.isEmpty()) {
                                                        qp1Var = new qp1(this);
                                                        okVar7 = new ok();
                                                        it6 = list.iterator();
                                                        while (it6.hasNext()) {
                                                            zh8Var = (zh8) it6.next();
                                                            zh8VarD = qp1Var.d(this.B, zh8Var);
                                                            if (zh8VarD != null) {
                                                                rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                                                fp8Var.e0().F1("events", rc8VarM1);
                                                                if (z) {
                                                                    j = rc8VarM1.c;
                                                                    strR = zh8VarD.r();
                                                                    map14 = (Map) okVar7.get(strR);
                                                                    if (map14 == null) {
                                                                        ec8VarE3 = fp8Var.e0();
                                                                        ni8 ni8Var7 = (ni8) ((ko8) ec8VarE3).y;
                                                                        str9 = this.B;
                                                                        ec8VarE3.h1();
                                                                        ec8VarE3.f1();
                                                                        lq7.i(str9);
                                                                        lq7.i(strR);
                                                                        okVar8 = new ok();
                                                                        try {
                                                                            Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (Query2.moveToFirst()) {
                                                                                            it5 = str9;
                                                                                            Query2 = Query2;
                                                                                            list = list;
                                                                                            while (true) {
                                                                                                try {
                                                                                                    try {
                                                                                                        lf8 lf8Var5 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                                                        numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                                                        list6 = (List) okVar8.get(numValueOf6);
                                                                                                        if (list6 == null) {
                                                                                                            list = Query2;
                                                                                                            arrayList4 = new ArrayList();
                                                                                                            okVar8.put(numValueOf6, arrayList4);
                                                                                                            r415 = list;
                                                                                                        } else {
                                                                                                            r415 = Query2;
                                                                                                            arrayList4 = list6;
                                                                                                        }
                                                                                                        arrayList4.add(lf8Var5);
                                                                                                        r414 = r415;
                                                                                                    } catch (IOException e110) {
                                                                                                        r414 = Query2;
                                                                                                        ni8Var7.q().k1().d(yg8.o1(it5), e110, r123);
                                                                                                    }
                                                                                                    if (!r414.moveToNext()) {
                                                                                                        break;
                                                                                                        break;
                                                                                                    }
                                                                                                    Query2 = r414;
                                                                                                    list = r414;
                                                                                                } catch (SQLiteException e111) {
                                                                                                    e5 = e111;
                                                                                                    r413 = Query2;
                                                                                                    r117 = it5;
                                                                                                    r2 = r413;
                                                                                                    r116 = r117;
                                                                                                    r410 = r413;
                                                                                                    try {
                                                                                                        ni8Var7.q().k1().d(yg8.o1(r116), e5, r124);
                                                                                                        map14 = Collections.EMPTY_MAP;
                                                                                                        r411 = r410;
                                                                                                        if (r2 != 0) {
                                                                                                            r2.close();
                                                                                                            r411 = r410;
                                                                                                        }
                                                                                                    } catch (Throwable th110) {
                                                                                                        th4 = th110;
                                                                                                        r12 = r2;
                                                                                                        if (r12 != 0) {
                                                                                                            r12.close();
                                                                                                        }
                                                                                                        throw th4;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            r414.close();
                                                                                            map14 = okVar8;
                                                                                            r411 = r414;
                                                                                        } else {
                                                                                            ?? r418 = Query2;
                                                                                            map14 = Collections.EMPTY_MAP;
                                                                                            r418.close();
                                                                                            r411 = r418;
                                                                                        }
                                                                                    } catch (SQLiteException e112) {
                                                                                        e5 = e112;
                                                                                        r117 = it5;
                                                                                        r413 = list;
                                                                                        r2 = r413;
                                                                                        r116 = r117;
                                                                                        r410 = r413;
                                                                                        try {
                                                                                            ni8Var7.q().k1().d(yg8.o1(r116), e5, r124);
                                                                                            map14 = Collections.EMPTY_MAP;
                                                                                            r411 = r410;
                                                                                            if (r2 != 0) {
                                                                                                r2.close();
                                                                                                r411 = r410;
                                                                                            }
                                                                                        } catch (Throwable th111) {
                                                                                            th4 = th111;
                                                                                            r12 = r2;
                                                                                            if (r12 != 0) {
                                                                                                r12.close();
                                                                                            }
                                                                                            throw th4;
                                                                                        }
                                                                                    } catch (Throwable th112) {
                                                                                        th4 = th112;
                                                                                        r412 = list;
                                                                                        r12 = r412;
                                                                                        if (r12 != 0) {
                                                                                            r12.close();
                                                                                        }
                                                                                        throw th4;
                                                                                    }
                                                                                } catch (SQLiteException e210) {
                                                                                    e5 = e210;
                                                                                    it5 = str9;
                                                                                }
                                                                            } catch (Throwable th113) {
                                                                                th4 = th113;
                                                                                r412 = Query2;
                                                                            }
                                                                        } catch (SQLiteException e211) {
                                                                            e5 = e211;
                                                                            r116 = str9;
                                                                            r2 = 0;
                                                                            r410 = list;
                                                                        } catch (Throwable th114) {
                                                                            th4 = th114;
                                                                            r12 = 0;
                                                                        }
                                                                        okVar7.put(strR, map14);
                                                                        r41 = ni8Var7;
                                                                        list = r411;
                                                                    } else {
                                                                        r41 = r41;
                                                                        list = list;
                                                                    }
                                                                    it5 = map14.keySet().iterator();
                                                                    while (it5.hasNext()) {
                                                                        num4 = (Integer) it5.next();
                                                                        iIntValue2 = num4.intValue();
                                                                        if (this.C.contains(num4)) {
                                                                            ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                                                        } else {
                                                                            it10 = ((List) map14.get(num4)).iterator();
                                                                            zA = true;
                                                                            r11 = qp1Var;
                                                                            while (true) {
                                                                                if (it10.hasNext()) {
                                                                                    map15 = map14;
                                                                                    r41 = r11;
                                                                                    num5 = num4;
                                                                                    break;
                                                                                }
                                                                                lf8 lf8Var6 = (lf8) it10.next();
                                                                                r49 = r11;
                                                                                num5 = num4;
                                                                                map15 = map14;
                                                                                oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var6, 0);
                                                                                Long l5 = this.E;
                                                                                Long l6 = this.F;
                                                                                iP = lf8Var6.p();
                                                                                rr8Var = (rr8) this.D.get(num5);
                                                                                if (rr8Var == null) {
                                                                                    z5 = false;
                                                                                } else {
                                                                                    z5 = rr8Var.d.get(iP);
                                                                                }
                                                                                zA = oa8Var2.a(l5, l6, zh8VarD, j, rc8VarM1, z5);
                                                                                if (zA) {
                                                                                    this.C.add(num5);
                                                                                    r41 = r49;
                                                                                    break;
                                                                                }
                                                                                l1(num5).a(oa8Var2);
                                                                                num4 = num5;
                                                                                map14 = map15;
                                                                                r11 = r49;
                                                                            }
                                                                            if (!zA) {
                                                                                this.C.add(num5);
                                                                            }
                                                                            qp1Var = r41;
                                                                            map14 = map15;
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (!z) {
                                                        return new ArrayList();
                                                    }
                                                    if (!list2.isEmpty()) {
                                                        okVar5 = new ok();
                                                        it7 = list2.iterator();
                                                        r19 = it6;
                                                        r42 = r41;
                                                        while (it7.hasNext()) {
                                                            bj8 bj8Var2 = (bj8) it7.next();
                                                            strQ = bj8Var2.q();
                                                            map7 = (Map) okVar5.get(strQ);
                                                            if (map7 == null) {
                                                                ec8VarE2 = fp8Var.e0();
                                                                r9 = (ni8) ((ko8) ec8VarE2).y;
                                                                r10 = this.B;
                                                                ec8VarE2.h1();
                                                                ec8VarE2.f1();
                                                                lq7.i(r10);
                                                                lq7.i(strQ);
                                                                okVar6 = new ok();
                                                                try {
                                                                    cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (cursorQuery.moveToFirst()) {
                                                                                    r19 = it7;
                                                                                    r9 = r9;
                                                                                    r10 = r10;
                                                                                    r42 = r42;
                                                                                    while (true) {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    sf8 sf8Var3 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                                                    numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                                                    list5 = (List) okVar6.get(numValueOf5);
                                                                                                    if (list5 == null) {
                                                                                                        r42 = r9;
                                                                                                        arrayList3 = new ArrayList();
                                                                                                        okVar6.put(numValueOf5, arrayList3);
                                                                                                        r48 = r42;
                                                                                                    } else {
                                                                                                        r48 = r9;
                                                                                                        arrayList3 = list5;
                                                                                                    }
                                                                                                    arrayList3.add(sf8Var3);
                                                                                                    r111 = r10;
                                                                                                    r42 = r48;
                                                                                                } catch (IOException e212) {
                                                                                                    ?? r419 = r9;
                                                                                                    ?? r125 = r10;
                                                                                                    r419.q().k1().d(yg8.o1(r125), e212, "Failed to merge filter");
                                                                                                    r111 = r125;
                                                                                                    r42 = r419;
                                                                                                }
                                                                                                if (!cursorQuery.moveToNext()) {
                                                                                                    break;
                                                                                                    break;
                                                                                                }
                                                                                                r9 = r42;
                                                                                                r10 = r111;
                                                                                                r42 = r42;
                                                                                            } catch (SQLiteException e213) {
                                                                                                e4 = e213;
                                                                                                r111 = r10;
                                                                                                cursor = cursorQuery;
                                                                                                r113 = r111;
                                                                                                r112 = r19;
                                                                                                r46 = r42;
                                                                                                try {
                                                                                                    r46.q().k1().d(yg8.o1(r113), e4, r124);
                                                                                                    map12 = Collections.EMPTY_MAP;
                                                                                                    map13 = map12;
                                                                                                    r115 = r113;
                                                                                                    r114 = r112;
                                                                                                    r47 = r46;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                        map13 = map12;
                                                                                                        r115 = r113;
                                                                                                        r114 = r112;
                                                                                                        r47 = r46;
                                                                                                    }
                                                                                                } catch (Throwable th115) {
                                                                                                    th3 = th115;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                    }
                                                                                                    throw th3;
                                                                                                }
                                                                                            }
                                                                                        } catch (SQLiteException e214) {
                                                                                            e4 = e214;
                                                                                            r42 = r9;
                                                                                            r111 = r10;
                                                                                            cursor = cursorQuery;
                                                                                            r113 = r111;
                                                                                            r112 = r19;
                                                                                            r46 = r42;
                                                                                            try {
                                                                                                r46.q().k1().d(yg8.o1(r113), e4, r124);
                                                                                                map12 = Collections.EMPTY_MAP;
                                                                                                map13 = map12;
                                                                                                r115 = r113;
                                                                                                r114 = r112;
                                                                                                r47 = r46;
                                                                                                if (cursor != null) {
                                                                                                    cursor.close();
                                                                                                    map13 = map12;
                                                                                                    r115 = r113;
                                                                                                    r114 = r112;
                                                                                                    r47 = r46;
                                                                                                }
                                                                                            } catch (Throwable th116) {
                                                                                                th3 = th116;
                                                                                                if (cursor != null) {
                                                                                                    cursor.close();
                                                                                                }
                                                                                                throw th3;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    cursorQuery.close();
                                                                                    map13 = okVar6;
                                                                                    r115 = r111;
                                                                                    r114 = r19;
                                                                                    r47 = r42;
                                                                                } else {
                                                                                    r114 = it7;
                                                                                    r47 = r9;
                                                                                    r115 = r10;
                                                                                    Map map23 = Collections.EMPTY_MAP;
                                                                                    cursorQuery.close();
                                                                                    map13 = map23;
                                                                                }
                                                                            } catch (SQLiteException e215) {
                                                                                e4 = e215;
                                                                                cursor = cursorQuery;
                                                                                r113 = r111;
                                                                                r112 = r19;
                                                                                r46 = r42;
                                                                                try {
                                                                                    r46.q().k1().d(yg8.o1(r113), e4, r124);
                                                                                    map12 = Collections.EMPTY_MAP;
                                                                                    map13 = map12;
                                                                                    r115 = r113;
                                                                                    r114 = r112;
                                                                                    r47 = r46;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                        map13 = map12;
                                                                                        r115 = r113;
                                                                                        r114 = r112;
                                                                                        r47 = r46;
                                                                                    }
                                                                                } catch (Throwable th117) {
                                                                                    th3 = th117;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                    }
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th118) {
                                                                            th3 = th118;
                                                                            cursor = cursorQuery;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            throw th3;
                                                                        }
                                                                    } catch (SQLiteException e216) {
                                                                        e4 = e216;
                                                                        r19 = it7;
                                                                    }
                                                                } catch (SQLiteException e217) {
                                                                    e4 = e217;
                                                                    r112 = it7;
                                                                    r46 = r9;
                                                                    r113 = r10;
                                                                    cursor = null;
                                                                } catch (Throwable th23) {
                                                                    th3 = th23;
                                                                    cursor = null;
                                                                }
                                                                okVar5.put(strQ, map13);
                                                                map8 = map13;
                                                                r16 = r115;
                                                                r110 = r114;
                                                                r43 = r47;
                                                            } else {
                                                                r110 = it7;
                                                                map8 = map7;
                                                                r16 = r111;
                                                                r43 = r42;
                                                            }
                                                            it8 = map8.keySet().iterator();
                                                            map9 = map8;
                                                            np6Var = okVar5;
                                                            r111 = r16;
                                                            r44 = r43;
                                                            while (it8.hasNext()) {
                                                                num3 = (Integer) it8.next();
                                                                iIntValue = num3.intValue();
                                                                if (this.C.contains(num3)) {
                                                                    ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                                                    break;
                                                                    break;
                                                                }
                                                                it9 = ((List) map9.get(num3)).iterator();
                                                                zB = true;
                                                                map10 = map9;
                                                                np6Var2 = np6Var;
                                                                r45 = r44;
                                                                while (true) {
                                                                    if (it9.hasNext()) {
                                                                        sf8Var = (sf8) it9.next();
                                                                        map11 = map10;
                                                                        if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                                            a20 a20VarN2 = ni8Var.q().n1();
                                                                            if (sf8Var.o()) {
                                                                                numValueOf4 = Integer.valueOf(sf8Var.p());
                                                                            } else {
                                                                                numValueOf4 = null;
                                                                            }
                                                                            a20VarN2.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                                            ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                                                        }
                                                                        if (sf8Var.o()) {
                                                                        }
                                                                        a20 a20VarL2 = ni8Var.q().l1();
                                                                        wg8 wg8VarO3 = yg8.o1(this.B);
                                                                        if (sf8Var.o()) {
                                                                            numValueOf3 = Integer.valueOf(sf8Var.p());
                                                                        } else {
                                                                            numValueOf3 = null;
                                                                        }
                                                                        a20VarL2.d(wg8VarO3, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                        this.C.add(num3);
                                                                        map9 = map11;
                                                                        np6Var = np6Var2;
                                                                        it8 = it8;
                                                                        r111 = map11;
                                                                        r44 = r45;
                                                                    } else {
                                                                        map11 = map10;
                                                                        np6Var2 = np6Var2;
                                                                        it8 = it8;
                                                                        r45 = r45;
                                                                    }
                                                                    if (!zB) {
                                                                        this.C.add(num3);
                                                                    }
                                                                    map9 = map11;
                                                                    np6Var = np6Var2;
                                                                    it8 = it8;
                                                                    r111 = map11;
                                                                    r44 = r45;
                                                                    l1(num3).a(oa8Var);
                                                                    iIntValue = i2;
                                                                    map10 = map11;
                                                                    np6Var2 = np6Var2;
                                                                    it8 = it8;
                                                                    r45 = oa8Var;
                                                                }
                                                            }
                                                            it7 = r110;
                                                            okVar5 = np6Var;
                                                            r19 = r110;
                                                            r42 = r44;
                                                        }
                                                    }
                                                    arrayList2 = new ArrayList();
                                                    kk<Integer> kkVar2 = (kk) this.D.keySet();
                                                    kkVar2.removeAll(this.C);
                                                    while (r3.hasNext()) {
                                                        int iIntValue4 = num7.intValue();
                                                        rr8 rr8Var3 = (rr8) this.D.get(num7);
                                                        lq7.l(rr8Var3);
                                                        oh8 oh8VarB2 = rr8Var3.b(iIntValue4);
                                                        arrayList2.add(oh8VarB2);
                                                        ec8VarE1 = fp8Var.e0();
                                                        ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                                                        str8 = this.B;
                                                        ui8 ui8VarQ2 = oh8VarB2.q();
                                                        ec8VarE1.h1();
                                                        ec8VarE1.f1();
                                                        lq7.i(str8);
                                                        lq7.l(ui8VarQ2);
                                                        byte[] bArrA2 = ui8VarQ2.a();
                                                        contentValues = new ContentValues();
                                                        contentValues.put("app_id", str8);
                                                        contentValues.put(str4, num7);
                                                        contentValues.put("current_results", bArrA2);
                                                        try {
                                                            try {
                                                                if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                    ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                                                }
                                                            } catch (SQLiteException e218) {
                                                                e3 = e218;
                                                                ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                                            }
                                                        } catch (SQLiteException e219) {
                                                            e3 = e219;
                                                        }
                                                    }
                                                    return arrayList2;
                                                }
                                            } catch (SQLiteException e31) {
                                                e = e31;
                                                r17.q().k1().d(yg8.o1(r21), e, "Database error querying filter results. appId");
                                                Map map111 = Collections.EMPTY_MAP;
                                                if (Query != 0) {
                                                    Query.close();
                                                }
                                                map2 = map111;
                                            }
                                        }
                                        Query.close();
                                        obj = obj9;
                                        obj10 = obj8;
                                        r5 = r6;
                                        map2 = okVar9;
                                        r17 = r17;
                                        obj2 = obj2;
                                    } else {
                                        Map map24 = Collections.EMPTY_MAP;
                                        Query.close();
                                        map2 = map24;
                                        obj2 = "Failed to merge filter. appId";
                                        obj3 = "Database error querying filters. appId";
                                        obj = obj;
                                        obj10 = "Failed to merge filter. appId";
                                        r5 = r5;
                                        r17 = sQLiteDatabaseV1;
                                    }
                                } catch (SQLiteException e32) {
                                    e = e32;
                                    r17 = obj;
                                    obj6 = obj10;
                                    r21 = r5;
                                }
                            } catch (Throwable th24) {
                                th = th24;
                                if (Query != 0) {
                                    Query.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e33) {
                            e = e33;
                            r17 = obj;
                            obj2 = "Failed to merge filter. appId";
                            obj3 = "Database error querying filters. appId";
                            r21 = r5;
                            Query = 0;
                        } catch (Throwable th25) {
                            th = th25;
                            Query = 0;
                            if (Query != 0) {
                                Query.close();
                            }
                            throw th;
                        }
                        if (map2.isEmpty()) {
                            str4 = "audience_id";
                            ni8Var = ni8Var4;
                            it6 = r17;
                            it5 = obj2;
                            r41 = str;
                        } else {
                            HashSet hashSet2 = new HashSet(map2.keySet());
                            if (z3) {
                                str5 = this.B;
                                ec8VarE0 = fp8Var.e0();
                                str6 = this.B;
                                ec8VarE0.h1();
                                ec8VarE0.f1();
                                lq7.i(str6);
                                okVar3 = new ok();
                                try {
                                    try {
                                        cursorRawQuery = ec8VarE0.V1().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                do {
                                                    numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                    arrayList = (List) okVar3.get(numValueOf2);
                                                    if (arrayList == null) {
                                                        arrayList = new ArrayList();
                                                        okVar3.put(numValueOf2, arrayList);
                                                    }
                                                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                } while (cursorRawQuery.moveToNext());
                                            } else {
                                                okVar3 = Collections.EMPTY_MAP;
                                            }
                                        } catch (SQLiteException e113) {
                                            e2 = e113;
                                            ((ni8) ((ko8) ec8VarE0).y).q().k1().d(yg8.o1(str6), e2, "Database error querying scoped filters. appId");
                                            okVar3 = Collections.EMPTY_MAP;
                                            r0 = okVar3;
                                            if (cursorRawQuery != null) {
                                            }
                                            lq7.i(str5);
                                            okVar4 = new ok();
                                            if (!map2.isEmpty()) {
                                                it3 = map2.keySet().iterator();
                                                while (it3.hasNext()) {
                                                    num2 = (Integer) it3.next();
                                                    num2.getClass();
                                                    ui8Var3 = (ui8) map2.get(num2);
                                                    list4 = (List) r0.get(num2);
                                                    if (list4 != null) {
                                                    }
                                                    r18 = r0;
                                                    it4 = it3;
                                                    ni8Var2 = ni8Var4;
                                                    okVar4.put(num2, ui8Var3);
                                                    r0 = r18;
                                                    str11 = str11;
                                                    it3 = it4;
                                                    ni8Var4 = ni8Var2;
                                                }
                                            }
                                            str3 = str11;
                                            ni8Var = ni8Var4;
                                            map3 = okVar4;
                                            it = hashSet2.iterator();
                                            map6 = map3;
                                            map5 = map;
                                            map4 = map2;
                                            obj5 = obj2;
                                            obj4 = str;
                                            while (it.hasNext()) {
                                                num = (Integer) it.next();
                                                num.getClass();
                                                ui8Var = (ui8) map6.get(num);
                                                bitSet = new BitSet();
                                                bitSet2 = new BitSet();
                                                okVar = new ok();
                                                if (ui8Var != null) {
                                                    for (xh8 xh8Var2 : ui8Var.s()) {
                                                        if (xh8Var2.o()) {
                                                            ui8 ui8Var9 = ui8Var;
                                                            Integer numValueOf11 = Integer.valueOf(xh8Var2.p());
                                                            if (xh8Var2.q()) {
                                                                lValueOf = Long.valueOf(xh8Var2.r());
                                                            } else {
                                                                lValueOf = null;
                                                            }
                                                            okVar.put(numValueOf11, lValueOf);
                                                            ui8Var = ui8Var9;
                                                        }
                                                    }
                                                }
                                                ui8Var2 = ui8Var;
                                                okVar2 = new ok();
                                                if (ui8Var2 != null) {
                                                    it2 = ui8Var2.u().iterator();
                                                    while (it2.hasNext()) {
                                                        xi8Var = (xi8) it2.next();
                                                        if (!xi8Var.o()) {
                                                        }
                                                    }
                                                }
                                                Map map112 = map6;
                                                if (ui8Var2 != null) {
                                                    i = 0;
                                                    while (i < ui8Var2.p() * 64) {
                                                        if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                                            z4 = zQ1;
                                                            ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                            bitSet2.set(i);
                                                            if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                                bitSet.set(i);
                                                            } else {
                                                                okVar.remove(Integer.valueOf(i));
                                                            }
                                                        } else {
                                                            z4 = zQ1;
                                                            okVar.remove(Integer.valueOf(i));
                                                        }
                                                        i++;
                                                        zQ1 = z4;
                                                    }
                                                }
                                                boolean z8 = zQ1;
                                                ui8 ui8Var10 = (ui8) map4.get(num);
                                                if (zQ2) {
                                                    for (lf8 lf8Var7 : list3) {
                                                        int iP4 = lf8Var7.p();
                                                        Integer num9 = num;
                                                        jLongValue = this.F.longValue() / 1000;
                                                        if (lf8Var7.x()) {
                                                            jLongValue = this.E.longValue() / 1000;
                                                        }
                                                        numValueOf = Integer.valueOf(iP4);
                                                        if (okVar.containsKey(numValueOf)) {
                                                            okVar.put(numValueOf, Long.valueOf(jLongValue));
                                                        }
                                                        if (okVar2.containsKey(numValueOf)) {
                                                            okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                        }
                                                        num = num9;
                                                    }
                                                }
                                                Map map25 = map4;
                                                this.D.put(num, new rr8(this, this.B, ui8Var10, bitSet, bitSet2, okVar, okVar2));
                                                map5 = map5;
                                                zQ1 = z8;
                                                map4 = map25;
                                                zQ2 = zQ2;
                                                obj5 = obj5;
                                                map6 = map112;
                                                obj4 = map25;
                                            }
                                            str4 = str3;
                                            it6 = it;
                                            it5 = obj5;
                                            r41 = obj4;
                                            str7 = str2;
                                            ?? r126 = it5;
                                            ?? r127 = obj3;
                                            if (!list.isEmpty()) {
                                                qp1Var = new qp1(this);
                                                okVar7 = new ok();
                                                it6 = list.iterator();
                                                while (it6.hasNext()) {
                                                    zh8Var = (zh8) it6.next();
                                                    zh8VarD = qp1Var.d(this.B, zh8Var);
                                                    if (zh8VarD != null) {
                                                        rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                                        fp8Var.e0().F1("events", rc8VarM1);
                                                        if (z) {
                                                            continue;
                                                        } else {
                                                            j = rc8VarM1.c;
                                                            strR = zh8VarD.r();
                                                            map14 = (Map) okVar7.get(strR);
                                                            if (map14 == null) {
                                                                ec8VarE3 = fp8Var.e0();
                                                                ni8 ni8Var8 = (ni8) ((ko8) ec8VarE3).y;
                                                                str9 = this.B;
                                                                ec8VarE3.h1();
                                                                ec8VarE3.f1();
                                                                lq7.i(str9);
                                                                lq7.i(strR);
                                                                okVar8 = new ok();
                                                                try {
                                                                    Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (Query2.moveToFirst()) {
                                                                                    it5 = str9;
                                                                                    Query2 = Query2;
                                                                                    list = list;
                                                                                    while (true) {
                                                                                        try {
                                                                                            try {
                                                                                                lf8 lf8Var8 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                                                numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                                                list6 = (List) okVar8.get(numValueOf6);
                                                                                                if (list6 == null) {
                                                                                                    list = Query2;
                                                                                                    arrayList4 = new ArrayList();
                                                                                                    okVar8.put(numValueOf6, arrayList4);
                                                                                                    r415 = list;
                                                                                                } else {
                                                                                                    r415 = Query2;
                                                                                                    arrayList4 = list6;
                                                                                                }
                                                                                                arrayList4.add(lf8Var8);
                                                                                                r414 = r415;
                                                                                            } catch (IOException e114) {
                                                                                                r414 = Query2;
                                                                                                ni8Var8.q().k1().d(yg8.o1(it5), e114, r126);
                                                                                            }
                                                                                            if (!r414.moveToNext()) {
                                                                                                break;
                                                                                                break;
                                                                                            }
                                                                                            Query2 = r414;
                                                                                            list = r414;
                                                                                        } catch (SQLiteException e115) {
                                                                                            e5 = e115;
                                                                                            r413 = Query2;
                                                                                            r117 = it5;
                                                                                            r2 = r413;
                                                                                            r116 = r117;
                                                                                            r410 = r413;
                                                                                            try {
                                                                                                ni8Var8.q().k1().d(yg8.o1(r116), e5, r127);
                                                                                                map14 = Collections.EMPTY_MAP;
                                                                                                r411 = r410;
                                                                                                if (r2 != 0) {
                                                                                                    r2.close();
                                                                                                    r411 = r410;
                                                                                                }
                                                                                            } catch (Throwable th119) {
                                                                                                th4 = th119;
                                                                                                r12 = r2;
                                                                                                if (r12 != 0) {
                                                                                                    r12.close();
                                                                                                }
                                                                                                throw th4;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    r414.close();
                                                                                    map14 = okVar8;
                                                                                    r411 = r414;
                                                                                } else {
                                                                                    ?? r4110 = Query2;
                                                                                    map14 = Collections.EMPTY_MAP;
                                                                                    r4110.close();
                                                                                    r411 = r4110;
                                                                                }
                                                                            } catch (SQLiteException e116) {
                                                                                e5 = e116;
                                                                                r117 = it5;
                                                                                r413 = list;
                                                                                r2 = r413;
                                                                                r116 = r117;
                                                                                r410 = r413;
                                                                                try {
                                                                                    ni8Var8.q().k1().d(yg8.o1(r116), e5, r127);
                                                                                    map14 = Collections.EMPTY_MAP;
                                                                                    r411 = r410;
                                                                                    if (r2 != 0) {
                                                                                        r2.close();
                                                                                        r411 = r410;
                                                                                    }
                                                                                } catch (Throwable th1110) {
                                                                                    th4 = th1110;
                                                                                    r12 = r2;
                                                                                    if (r12 != 0) {
                                                                                        r12.close();
                                                                                    }
                                                                                    throw th4;
                                                                                }
                                                                            } catch (Throwable th1111) {
                                                                                th4 = th1111;
                                                                                r412 = list;
                                                                                r12 = r412;
                                                                                if (r12 != 0) {
                                                                                    r12.close();
                                                                                }
                                                                                throw th4;
                                                                            }
                                                                        } catch (SQLiteException e2110) {
                                                                            e5 = e2110;
                                                                            it5 = str9;
                                                                        }
                                                                    } catch (Throwable th1112) {
                                                                        th4 = th1112;
                                                                        r412 = Query2;
                                                                    }
                                                                } catch (SQLiteException e2111) {
                                                                    e5 = e2111;
                                                                    r116 = str9;
                                                                    r2 = 0;
                                                                    r410 = list;
                                                                } catch (Throwable th1113) {
                                                                    th4 = th1113;
                                                                    r12 = 0;
                                                                }
                                                                okVar7.put(strR, map14);
                                                                r41 = ni8Var8;
                                                                list = r411;
                                                            } else {
                                                                r41 = r41;
                                                                list = list;
                                                            }
                                                            it5 = map14.keySet().iterator();
                                                            while (it5.hasNext()) {
                                                                num4 = (Integer) it5.next();
                                                                iIntValue2 = num4.intValue();
                                                                if (this.C.contains(num4)) {
                                                                    ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                                                } else {
                                                                    it10 = ((List) map14.get(num4)).iterator();
                                                                    zA = true;
                                                                    r11 = qp1Var;
                                                                    while (true) {
                                                                        if (it10.hasNext()) {
                                                                            map15 = map14;
                                                                            r41 = r11;
                                                                            num5 = num4;
                                                                            break;
                                                                        }
                                                                        lf8 lf8Var9 = (lf8) it10.next();
                                                                        r49 = r11;
                                                                        num5 = num4;
                                                                        map15 = map14;
                                                                        oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var9, 0);
                                                                        Long l7 = this.E;
                                                                        Long l8 = this.F;
                                                                        iP = lf8Var9.p();
                                                                        rr8Var = (rr8) this.D.get(num5);
                                                                        if (rr8Var == null) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = rr8Var.d.get(iP);
                                                                        }
                                                                        zA = oa8Var2.a(l7, l8, zh8VarD, j, rc8VarM1, z5);
                                                                        if (zA) {
                                                                            this.C.add(num5);
                                                                            r41 = r49;
                                                                            break;
                                                                        }
                                                                        l1(num5).a(oa8Var2);
                                                                        num4 = num5;
                                                                        map14 = map15;
                                                                        r11 = r49;
                                                                    }
                                                                    if (!zA) {
                                                                        this.C.add(num5);
                                                                    }
                                                                    qp1Var = r41;
                                                                    map14 = map15;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (!z) {
                                                return new ArrayList();
                                            }
                                            if (!list2.isEmpty()) {
                                                okVar5 = new ok();
                                                it7 = list2.iterator();
                                                r19 = it6;
                                                r42 = r41;
                                                while (it7.hasNext()) {
                                                    bj8 bj8Var3 = (bj8) it7.next();
                                                    strQ = bj8Var3.q();
                                                    map7 = (Map) okVar5.get(strQ);
                                                    if (map7 == null) {
                                                        ec8VarE2 = fp8Var.e0();
                                                        r9 = (ni8) ((ko8) ec8VarE2).y;
                                                        r10 = this.B;
                                                        ec8VarE2.h1();
                                                        ec8VarE2.f1();
                                                        lq7.i(r10);
                                                        lq7.i(strQ);
                                                        okVar6 = new ok();
                                                        try {
                                                            cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (cursorQuery.moveToFirst()) {
                                                                            r19 = it7;
                                                                            r9 = r9;
                                                                            r10 = r10;
                                                                            r42 = r42;
                                                                            while (true) {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            sf8 sf8Var4 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                                            numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                                            list5 = (List) okVar6.get(numValueOf5);
                                                                                            if (list5 == null) {
                                                                                                r42 = r9;
                                                                                                arrayList3 = new ArrayList();
                                                                                                okVar6.put(numValueOf5, arrayList3);
                                                                                                r48 = r42;
                                                                                            } else {
                                                                                                r48 = r9;
                                                                                                arrayList3 = list5;
                                                                                            }
                                                                                            arrayList3.add(sf8Var4);
                                                                                            r111 = r10;
                                                                                            r42 = r48;
                                                                                        } catch (IOException e2112) {
                                                                                            ?? r4111 = r9;
                                                                                            ?? r128 = r10;
                                                                                            r4111.q().k1().d(yg8.o1(r128), e2112, "Failed to merge filter");
                                                                                            r111 = r128;
                                                                                            r42 = r4111;
                                                                                        }
                                                                                        if (!cursorQuery.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        r9 = r42;
                                                                                        r10 = r111;
                                                                                        r42 = r42;
                                                                                    } catch (SQLiteException e2113) {
                                                                                        e4 = e2113;
                                                                                        r111 = r10;
                                                                                        cursor = cursorQuery;
                                                                                        r113 = r111;
                                                                                        r112 = r19;
                                                                                        r46 = r42;
                                                                                        try {
                                                                                            r46.q().k1().d(yg8.o1(r113), e4, r127);
                                                                                            map12 = Collections.EMPTY_MAP;
                                                                                            map13 = map12;
                                                                                            r115 = r113;
                                                                                            r114 = r112;
                                                                                            r47 = r46;
                                                                                            if (cursor != null) {
                                                                                                cursor.close();
                                                                                                map13 = map12;
                                                                                                r115 = r113;
                                                                                                r114 = r112;
                                                                                                r47 = r46;
                                                                                            }
                                                                                        } catch (Throwable th1114) {
                                                                                            th3 = th1114;
                                                                                            if (cursor != null) {
                                                                                                cursor.close();
                                                                                            }
                                                                                            throw th3;
                                                                                        }
                                                                                    }
                                                                                } catch (SQLiteException e2114) {
                                                                                    e4 = e2114;
                                                                                    r42 = r9;
                                                                                    r111 = r10;
                                                                                    cursor = cursorQuery;
                                                                                    r113 = r111;
                                                                                    r112 = r19;
                                                                                    r46 = r42;
                                                                                    try {
                                                                                        r46.q().k1().d(yg8.o1(r113), e4, r127);
                                                                                        map12 = Collections.EMPTY_MAP;
                                                                                        map13 = map12;
                                                                                        r115 = r113;
                                                                                        r114 = r112;
                                                                                        r47 = r46;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                            map13 = map12;
                                                                                            r115 = r113;
                                                                                            r114 = r112;
                                                                                            r47 = r46;
                                                                                        }
                                                                                    } catch (Throwable th1115) {
                                                                                        th3 = th1115;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        throw th3;
                                                                                    }
                                                                                }
                                                                            }
                                                                            cursorQuery.close();
                                                                            map13 = okVar6;
                                                                            r115 = r111;
                                                                            r114 = r19;
                                                                            r47 = r42;
                                                                        } else {
                                                                            r114 = it7;
                                                                            r47 = r9;
                                                                            r115 = r10;
                                                                            Map map26 = Collections.EMPTY_MAP;
                                                                            cursorQuery.close();
                                                                            map13 = map26;
                                                                        }
                                                                    } catch (SQLiteException e2115) {
                                                                        e4 = e2115;
                                                                        cursor = cursorQuery;
                                                                        r113 = r111;
                                                                        r112 = r19;
                                                                        r46 = r42;
                                                                        try {
                                                                            r46.q().k1().d(yg8.o1(r113), e4, r127);
                                                                            map12 = Collections.EMPTY_MAP;
                                                                            map13 = map12;
                                                                            r115 = r113;
                                                                            r114 = r112;
                                                                            r47 = r46;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                                map13 = map12;
                                                                                r115 = r113;
                                                                                r114 = r112;
                                                                                r47 = r46;
                                                                            }
                                                                        } catch (Throwable th1116) {
                                                                            th3 = th1116;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                } catch (Throwable th1117) {
                                                                    th3 = th1117;
                                                                    cursor = cursorQuery;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    throw th3;
                                                                }
                                                            } catch (SQLiteException e2116) {
                                                                e4 = e2116;
                                                                r19 = it7;
                                                            }
                                                        } catch (SQLiteException e2117) {
                                                            e4 = e2117;
                                                            r112 = it7;
                                                            r46 = r9;
                                                            r113 = r10;
                                                            cursor = null;
                                                        } catch (Throwable th26) {
                                                            th3 = th26;
                                                            cursor = null;
                                                        }
                                                        okVar5.put(strQ, map13);
                                                        map8 = map13;
                                                        r16 = r115;
                                                        r110 = r114;
                                                        r43 = r47;
                                                    } else {
                                                        r110 = it7;
                                                        map8 = map7;
                                                        r16 = r111;
                                                        r43 = r42;
                                                    }
                                                    it8 = map8.keySet().iterator();
                                                    map9 = map8;
                                                    np6Var = okVar5;
                                                    r111 = r16;
                                                    r44 = r43;
                                                    while (it8.hasNext()) {
                                                        num3 = (Integer) it8.next();
                                                        iIntValue = num3.intValue();
                                                        if (this.C.contains(num3)) {
                                                            ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                                            break;
                                                            break;
                                                        }
                                                        it9 = ((List) map9.get(num3)).iterator();
                                                        zB = true;
                                                        map10 = map9;
                                                        np6Var2 = np6Var;
                                                        r45 = r44;
                                                        while (true) {
                                                            if (it9.hasNext()) {
                                                                sf8Var = (sf8) it9.next();
                                                                map11 = map10;
                                                                if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                                    a20 a20VarN3 = ni8Var.q().n1();
                                                                    if (sf8Var.o()) {
                                                                        numValueOf4 = Integer.valueOf(sf8Var.p());
                                                                    } else {
                                                                        numValueOf4 = null;
                                                                    }
                                                                    a20VarN3.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                                    ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                                                }
                                                                if (sf8Var.o()) {
                                                                }
                                                                a20 a20VarL3 = ni8Var.q().l1();
                                                                wg8 wg8VarO4 = yg8.o1(this.B);
                                                                if (sf8Var.o()) {
                                                                    numValueOf3 = Integer.valueOf(sf8Var.p());
                                                                } else {
                                                                    numValueOf3 = null;
                                                                }
                                                                a20VarL3.d(wg8VarO4, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                this.C.add(num3);
                                                                map9 = map11;
                                                                np6Var = np6Var2;
                                                                it8 = it8;
                                                                r111 = map11;
                                                                r44 = r45;
                                                            } else {
                                                                map11 = map10;
                                                                np6Var2 = np6Var2;
                                                                it8 = it8;
                                                                r45 = r45;
                                                            }
                                                            if (!zB) {
                                                                this.C.add(num3);
                                                            }
                                                            map9 = map11;
                                                            np6Var = np6Var2;
                                                            it8 = it8;
                                                            r111 = map11;
                                                            r44 = r45;
                                                            l1(num3).a(oa8Var);
                                                            iIntValue = i2;
                                                            map10 = map11;
                                                            np6Var2 = np6Var2;
                                                            it8 = it8;
                                                            r45 = oa8Var;
                                                        }
                                                    }
                                                    it7 = r110;
                                                    okVar5 = np6Var;
                                                    r19 = r110;
                                                    r42 = r44;
                                                }
                                            }
                                            arrayList2 = new ArrayList();
                                            kk<Integer> kkVar3 = (kk) this.D.keySet();
                                            kkVar3.removeAll(this.C);
                                            for (Integer num10 : kkVar3) {
                                                int iIntValue5 = num10.intValue();
                                                rr8 rr8Var4 = (rr8) this.D.get(num10);
                                                lq7.l(rr8Var4);
                                                oh8 oh8VarB3 = rr8Var4.b(iIntValue5);
                                                arrayList2.add(oh8VarB3);
                                                ec8VarE1 = fp8Var.e0();
                                                ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                                                str8 = this.B;
                                                ui8 ui8VarQ3 = oh8VarB3.q();
                                                ec8VarE1.h1();
                                                ec8VarE1.f1();
                                                lq7.i(str8);
                                                lq7.l(ui8VarQ3);
                                                byte[] bArrA3 = ui8VarQ3.a();
                                                contentValues = new ContentValues();
                                                contentValues.put("app_id", str8);
                                                contentValues.put(str4, num10);
                                                contentValues.put("current_results", bArrA3);
                                                try {
                                                    try {
                                                        if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                            ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                                        }
                                                    } catch (SQLiteException e2118) {
                                                        e3 = e2118;
                                                        ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                                    }
                                                } catch (SQLiteException e2119) {
                                                    e3 = e2119;
                                                }
                                            }
                                            return arrayList2;
                                        }
                                    } catch (SQLiteException e34) {
                                        e2 = e34;
                                        cursorRawQuery = null;
                                    } catch (Throwable th27) {
                                        th2 = th27;
                                        r8 = 0;
                                        if (r8 != 0) {
                                            r8.close();
                                        }
                                        throw th2;
                                    }
                                    cursorRawQuery.close();
                                    r0 = okVar3;
                                    lq7.i(str5);
                                    okVar4 = new ok();
                                    if (!map2.isEmpty()) {
                                        it3 = map2.keySet().iterator();
                                        while (it3.hasNext()) {
                                            num2 = (Integer) it3.next();
                                            num2.getClass();
                                            ui8Var3 = (ui8) map2.get(num2);
                                            list4 = (List) r0.get(num2);
                                            if (list4 != null || list4.isEmpty()) {
                                                r18 = r0;
                                                it4 = it3;
                                                ni8Var2 = ni8Var4;
                                                okVar4.put(num2, ui8Var3);
                                                r0 = r18;
                                                str11 = str11;
                                                it3 = it4;
                                                ni8Var4 = ni8Var2;
                                            } else {
                                                ?? r129 = r0;
                                                it4 = it3;
                                                List listP1 = fp8Var.i0().P1((hm8) ui8Var3.q(), list4);
                                                if (listP1.isEmpty()) {
                                                    r0 = r129;
                                                    it3 = it4;
                                                } else {
                                                    ti8 ti8Var = (ti8) ui8Var3.h();
                                                    ti8Var.h();
                                                    ti8Var.b();
                                                    ((ui8) ((xl8) ti8Var).y).A(listP1);
                                                    List listP2 = fp8Var.i0().P1((hm8) ui8Var3.o(), list4);
                                                    ti8Var.g();
                                                    ti8Var.b();
                                                    ((ui8) ((xl8) ti8Var).y).y(listP2);
                                                    ArrayList arrayList6 = new ArrayList();
                                                    Iterator it12 = ui8Var3.s().iterator();
                                                    while (it12.hasNext()) {
                                                        Iterator it13 = it12;
                                                        xh8 xh8Var3 = (xh8) it12.next();
                                                        ni8 ni8Var9 = ni8Var4;
                                                        if (!list4.contains(Integer.valueOf(xh8Var3.p()))) {
                                                            arrayList6.add(xh8Var3);
                                                        }
                                                        it12 = it13;
                                                        ni8Var4 = ni8Var9;
                                                    }
                                                    ni8Var2 = ni8Var4;
                                                    ti8Var.j();
                                                    ti8Var.b();
                                                    ((ui8) ((xl8) ti8Var).y).C(arrayList6);
                                                    ArrayList arrayList7 = new ArrayList();
                                                    for (xi8 xi8Var2 : ui8Var3.u()) {
                                                        if (!list4.contains(Integer.valueOf(xi8Var2.p()))) {
                                                            arrayList7.add(xi8Var2);
                                                        }
                                                    }
                                                    ti8Var.k();
                                                    ti8Var.b();
                                                    ((ui8) ((xl8) ti8Var).y).E(arrayList7);
                                                    okVar4.put(num2, (ui8) ti8Var.d());
                                                    r18 = r129;
                                                    r0 = r18;
                                                    str11 = str11;
                                                    it3 = it4;
                                                    ni8Var4 = ni8Var2;
                                                }
                                            }
                                        }
                                    }
                                    str3 = str11;
                                    ni8Var = ni8Var4;
                                    map3 = okVar4;
                                } catch (Throwable th28) {
                                    th2 = th28;
                                    r8 = hashSet2;
                                }
                            } else {
                                str3 = "audience_id";
                                ni8Var = ni8Var4;
                                map3 = map2;
                            }
                            it = hashSet2.iterator();
                            map6 = map3;
                            map5 = map;
                            map4 = map2;
                            obj5 = obj2;
                            obj4 = str;
                            while (it.hasNext()) {
                                num = (Integer) it.next();
                                num.getClass();
                                ui8Var = (ui8) map6.get(num);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                okVar = new ok();
                                if (ui8Var != null && ui8Var.t() != 0) {
                                    while (r3.hasNext()) {
                                        if (xh8Var2.o()) {
                                            ui8 ui8Var11 = ui8Var;
                                            Integer numValueOf12 = Integer.valueOf(xh8Var2.p());
                                            if (xh8Var2.q()) {
                                                lValueOf = Long.valueOf(xh8Var2.r());
                                            } else {
                                                lValueOf = null;
                                            }
                                            okVar.put(numValueOf12, lValueOf);
                                            ui8Var = ui8Var11;
                                        }
                                    }
                                }
                                ui8Var2 = ui8Var;
                                okVar2 = new ok();
                                if (ui8Var2 != null && ui8Var2.v() != 0) {
                                    it2 = ui8Var2.u().iterator();
                                    while (it2.hasNext()) {
                                        xi8Var = (xi8) it2.next();
                                        if (!xi8Var.o() && xi8Var.r() > 0) {
                                            okVar2.put(Integer.valueOf(xi8Var.p()), Long.valueOf(xi8Var.s(xi8Var.r() - 1)));
                                            it2 = it2;
                                            map6 = map6;
                                        }
                                    }
                                }
                                Map map113 = map6;
                                if (ui8Var2 != null) {
                                    i = 0;
                                    while (i < ui8Var2.p() * 64) {
                                        if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                            z4 = zQ1;
                                            ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                            bitSet2.set(i);
                                            if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                bitSet.set(i);
                                            } else {
                                                okVar.remove(Integer.valueOf(i));
                                            }
                                        } else {
                                            z4 = zQ1;
                                            okVar.remove(Integer.valueOf(i));
                                        }
                                        i++;
                                        zQ1 = z4;
                                    }
                                }
                                boolean z9 = zQ1;
                                ui8 ui8Var12 = (ui8) map4.get(num);
                                if (zQ2 && z9 && (list3 = (List) map5.get(num)) != null && this.F != null && this.E != null) {
                                    while (r2.hasNext()) {
                                        int iP5 = lf8Var7.p();
                                        Integer num11 = num;
                                        jLongValue = this.F.longValue() / 1000;
                                        if (lf8Var7.x()) {
                                            jLongValue = this.E.longValue() / 1000;
                                        }
                                        numValueOf = Integer.valueOf(iP5);
                                        if (okVar.containsKey(numValueOf)) {
                                            okVar.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        if (okVar2.containsKey(numValueOf)) {
                                            okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        num = num11;
                                    }
                                }
                                Map map27 = map4;
                                this.D.put(num, new rr8(this, this.B, ui8Var12, bitSet, bitSet2, okVar, okVar2));
                                map5 = map5;
                                zQ1 = z9;
                                map4 = map27;
                                zQ2 = zQ2;
                                obj5 = obj5;
                                map6 = map113;
                                obj4 = map27;
                            }
                            str4 = str3;
                            it6 = it;
                            it5 = obj5;
                            r41 = obj4;
                        }
                        str7 = str2;
                        ?? r1210 = it5;
                        ?? r1211 = obj3;
                        if (!list.isEmpty()) {
                            qp1Var = new qp1(this);
                            okVar7 = new ok();
                            it6 = list.iterator();
                            while (it6.hasNext()) {
                                zh8Var = (zh8) it6.next();
                                zh8VarD = qp1Var.d(this.B, zh8Var);
                                if (zh8VarD != null) {
                                    rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                    fp8Var.e0().F1("events", rc8VarM1);
                                    if (z) {
                                        j = rc8VarM1.c;
                                        strR = zh8VarD.r();
                                        map14 = (Map) okVar7.get(strR);
                                        if (map14 == null) {
                                            ec8VarE3 = fp8Var.e0();
                                            ni8 ni8Var10 = (ni8) ((ko8) ec8VarE3).y;
                                            str9 = this.B;
                                            ec8VarE3.h1();
                                            ec8VarE3.f1();
                                            lq7.i(str9);
                                            lq7.i(strR);
                                            okVar8 = new ok();
                                            try {
                                                Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                try {
                                                    try {
                                                        try {
                                                            if (Query2.moveToFirst()) {
                                                                it5 = str9;
                                                                Query2 = Query2;
                                                                list = list;
                                                                while (true) {
                                                                    try {
                                                                        try {
                                                                            lf8 lf8Var10 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                            numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                            list6 = (List) okVar8.get(numValueOf6);
                                                                            if (list6 == null) {
                                                                                list = Query2;
                                                                                arrayList4 = new ArrayList();
                                                                                okVar8.put(numValueOf6, arrayList4);
                                                                                r415 = list;
                                                                            } else {
                                                                                r415 = Query2;
                                                                                arrayList4 = list6;
                                                                            }
                                                                            arrayList4.add(lf8Var10);
                                                                            r414 = r415;
                                                                        } catch (IOException e117) {
                                                                            r414 = Query2;
                                                                            ni8Var10.q().k1().d(yg8.o1(it5), e117, r1210);
                                                                        }
                                                                        if (!r414.moveToNext()) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        Query2 = r414;
                                                                        list = r414;
                                                                    } catch (SQLiteException e118) {
                                                                        e5 = e118;
                                                                        r413 = Query2;
                                                                        r117 = it5;
                                                                        r2 = r413;
                                                                        r116 = r117;
                                                                        r410 = r413;
                                                                        try {
                                                                            ni8Var10.q().k1().d(yg8.o1(r116), e5, r1211);
                                                                            map14 = Collections.EMPTY_MAP;
                                                                            r411 = r410;
                                                                            if (r2 != 0) {
                                                                                r2.close();
                                                                                r411 = r410;
                                                                            }
                                                                        } catch (Throwable th1118) {
                                                                            th4 = th1118;
                                                                            r12 = r2;
                                                                            if (r12 != 0) {
                                                                                r12.close();
                                                                            }
                                                                            throw th4;
                                                                        }
                                                                    }
                                                                }
                                                                r414.close();
                                                                map14 = okVar8;
                                                                r411 = r414;
                                                            } else {
                                                                ?? r4112 = Query2;
                                                                map14 = Collections.EMPTY_MAP;
                                                                r4112.close();
                                                                r411 = r4112;
                                                            }
                                                        } catch (SQLiteException e119) {
                                                            e5 = e119;
                                                            r117 = it5;
                                                            r413 = list;
                                                            r2 = r413;
                                                            r116 = r117;
                                                            r410 = r413;
                                                            try {
                                                                ni8Var10.q().k1().d(yg8.o1(r116), e5, r1211);
                                                                map14 = Collections.EMPTY_MAP;
                                                                r411 = r410;
                                                                if (r2 != 0) {
                                                                    r2.close();
                                                                    r411 = r410;
                                                                }
                                                            } catch (Throwable th1119) {
                                                                th4 = th1119;
                                                                r12 = r2;
                                                                if (r12 != 0) {
                                                                    r12.close();
                                                                }
                                                                throw th4;
                                                            }
                                                        } catch (Throwable th11110) {
                                                            th4 = th11110;
                                                            r412 = list;
                                                            r12 = r412;
                                                            if (r12 != 0) {
                                                                r12.close();
                                                            }
                                                            throw th4;
                                                        }
                                                    } catch (SQLiteException e21110) {
                                                        e5 = e21110;
                                                        it5 = str9;
                                                    }
                                                } catch (Throwable th11111) {
                                                    th4 = th11111;
                                                    r412 = Query2;
                                                }
                                            } catch (SQLiteException e21111) {
                                                e5 = e21111;
                                                r116 = str9;
                                                r2 = 0;
                                                r410 = list;
                                            } catch (Throwable th11112) {
                                                th4 = th11112;
                                                r12 = 0;
                                            }
                                            okVar7.put(strR, map14);
                                            r41 = ni8Var10;
                                            list = r411;
                                        } else {
                                            r41 = r41;
                                            list = list;
                                        }
                                        it5 = map14.keySet().iterator();
                                        while (it5.hasNext()) {
                                            num4 = (Integer) it5.next();
                                            iIntValue2 = num4.intValue();
                                            if (this.C.contains(num4)) {
                                                ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                            } else {
                                                it10 = ((List) map14.get(num4)).iterator();
                                                zA = true;
                                                r11 = qp1Var;
                                                while (true) {
                                                    if (it10.hasNext()) {
                                                        map15 = map14;
                                                        r41 = r11;
                                                        num5 = num4;
                                                        break;
                                                    }
                                                    lf8 lf8Var11 = (lf8) it10.next();
                                                    r49 = r11;
                                                    num5 = num4;
                                                    map15 = map14;
                                                    oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var11, 0);
                                                    Long l9 = this.E;
                                                    Long l10 = this.F;
                                                    iP = lf8Var11.p();
                                                    rr8Var = (rr8) this.D.get(num5);
                                                    if (rr8Var == null) {
                                                        z5 = false;
                                                    } else {
                                                        z5 = rr8Var.d.get(iP);
                                                    }
                                                    zA = oa8Var2.a(l9, l10, zh8VarD, j, rc8VarM1, z5);
                                                    if (zA) {
                                                        this.C.add(num5);
                                                        r41 = r49;
                                                        break;
                                                    }
                                                    l1(num5).a(oa8Var2);
                                                    num4 = num5;
                                                    map14 = map15;
                                                    r11 = r49;
                                                }
                                                if (!zA) {
                                                    this.C.add(num5);
                                                }
                                                qp1Var = r41;
                                                map14 = map15;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        if (!z) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            okVar5 = new ok();
                            it7 = list2.iterator();
                            r19 = it6;
                            r42 = r41;
                            while (it7.hasNext()) {
                                bj8 bj8Var4 = (bj8) it7.next();
                                strQ = bj8Var4.q();
                                map7 = (Map) okVar5.get(strQ);
                                if (map7 == null) {
                                    ec8VarE2 = fp8Var.e0();
                                    r9 = (ni8) ((ko8) ec8VarE2).y;
                                    r10 = this.B;
                                    ec8VarE2.h1();
                                    ec8VarE2.f1();
                                    lq7.i(r10);
                                    lq7.i(strQ);
                                    okVar6 = new ok();
                                    try {
                                        cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                        try {
                                            try {
                                                try {
                                                    if (cursorQuery.moveToFirst()) {
                                                        r19 = it7;
                                                        r9 = r9;
                                                        r10 = r10;
                                                        r42 = r42;
                                                        while (true) {
                                                            try {
                                                                try {
                                                                    try {
                                                                        sf8 sf8Var5 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                        numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                        list5 = (List) okVar6.get(numValueOf5);
                                                                        if (list5 == null) {
                                                                            r42 = r9;
                                                                            arrayList3 = new ArrayList();
                                                                            okVar6.put(numValueOf5, arrayList3);
                                                                            r48 = r42;
                                                                        } else {
                                                                            r48 = r9;
                                                                            arrayList3 = list5;
                                                                        }
                                                                        arrayList3.add(sf8Var5);
                                                                        r111 = r10;
                                                                        r42 = r48;
                                                                    } catch (IOException e21112) {
                                                                        ?? r4113 = r9;
                                                                        ?? r1212 = r10;
                                                                        r4113.q().k1().d(yg8.o1(r1212), e21112, "Failed to merge filter");
                                                                        r111 = r1212;
                                                                        r42 = r4113;
                                                                    }
                                                                    if (!cursorQuery.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    r9 = r42;
                                                                    r10 = r111;
                                                                    r42 = r42;
                                                                } catch (SQLiteException e21113) {
                                                                    e4 = e21113;
                                                                    r111 = r10;
                                                                    cursor = cursorQuery;
                                                                    r113 = r111;
                                                                    r112 = r19;
                                                                    r46 = r42;
                                                                    try {
                                                                        r46.q().k1().d(yg8.o1(r113), e4, r1211);
                                                                        map12 = Collections.EMPTY_MAP;
                                                                        map13 = map12;
                                                                        r115 = r113;
                                                                        r114 = r112;
                                                                        r47 = r46;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                            map13 = map12;
                                                                            r115 = r113;
                                                                            r114 = r112;
                                                                            r47 = r46;
                                                                        }
                                                                    } catch (Throwable th11113) {
                                                                        th3 = th11113;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                        }
                                                                        throw th3;
                                                                    }
                                                                }
                                                            } catch (SQLiteException e21114) {
                                                                e4 = e21114;
                                                                r42 = r9;
                                                                r111 = r10;
                                                                cursor = cursorQuery;
                                                                r113 = r111;
                                                                r112 = r19;
                                                                r46 = r42;
                                                                try {
                                                                    r46.q().k1().d(yg8.o1(r113), e4, r1211);
                                                                    map12 = Collections.EMPTY_MAP;
                                                                    map13 = map12;
                                                                    r115 = r113;
                                                                    r114 = r112;
                                                                    r47 = r46;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                        map13 = map12;
                                                                        r115 = r113;
                                                                        r114 = r112;
                                                                        r47 = r46;
                                                                    }
                                                                } catch (Throwable th11114) {
                                                                    th3 = th11114;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    throw th3;
                                                                }
                                                            }
                                                        }
                                                        cursorQuery.close();
                                                        map13 = okVar6;
                                                        r115 = r111;
                                                        r114 = r19;
                                                        r47 = r42;
                                                    } else {
                                                        r114 = it7;
                                                        r47 = r9;
                                                        r115 = r10;
                                                        Map map28 = Collections.EMPTY_MAP;
                                                        cursorQuery.close();
                                                        map13 = map28;
                                                    }
                                                } catch (SQLiteException e21115) {
                                                    e4 = e21115;
                                                    cursor = cursorQuery;
                                                    r113 = r111;
                                                    r112 = r19;
                                                    r46 = r42;
                                                    try {
                                                        r46.q().k1().d(yg8.o1(r113), e4, r1211);
                                                        map12 = Collections.EMPTY_MAP;
                                                        map13 = map12;
                                                        r115 = r113;
                                                        r114 = r112;
                                                        r47 = r46;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                            map13 = map12;
                                                            r115 = r113;
                                                            r114 = r112;
                                                            r47 = r46;
                                                        }
                                                    } catch (Throwable th11115) {
                                                        th3 = th11115;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        throw th3;
                                                    }
                                                }
                                            } catch (Throwable th11116) {
                                                th3 = th11116;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th3;
                                            }
                                        } catch (SQLiteException e21116) {
                                            e4 = e21116;
                                            r19 = it7;
                                        }
                                    } catch (SQLiteException e21117) {
                                        e4 = e21117;
                                        r112 = it7;
                                        r46 = r9;
                                        r113 = r10;
                                        cursor = null;
                                    } catch (Throwable th29) {
                                        th3 = th29;
                                        cursor = null;
                                    }
                                    okVar5.put(strQ, map13);
                                    map8 = map13;
                                    r16 = r115;
                                    r110 = r114;
                                    r43 = r47;
                                } else {
                                    r110 = it7;
                                    map8 = map7;
                                    r16 = r111;
                                    r43 = r42;
                                }
                                it8 = map8.keySet().iterator();
                                map9 = map8;
                                np6Var = okVar5;
                                r111 = r16;
                                r44 = r43;
                                while (it8.hasNext()) {
                                    num3 = (Integer) it8.next();
                                    iIntValue = num3.intValue();
                                    if (this.C.contains(num3)) {
                                        ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                        break;
                                        break;
                                    }
                                    it9 = ((List) map9.get(num3)).iterator();
                                    zB = true;
                                    map10 = map9;
                                    np6Var2 = np6Var;
                                    r45 = r44;
                                    while (true) {
                                        if (it9.hasNext()) {
                                            sf8Var = (sf8) it9.next();
                                            map11 = map10;
                                            if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                a20 a20VarN4 = ni8Var.q().n1();
                                                if (sf8Var.o()) {
                                                    numValueOf4 = Integer.valueOf(sf8Var.p());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                a20VarN4.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                            }
                                            if (sf8Var.o() || sf8Var.p() > 256) {
                                                a20 a20VarL4 = ni8Var.q().l1();
                                                wg8 wg8VarO5 = yg8.o1(this.B);
                                                if (sf8Var.o()) {
                                                    numValueOf3 = Integer.valueOf(sf8Var.p());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                a20VarL4.d(wg8VarO5, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                this.C.add(num3);
                                                map9 = map11;
                                                np6Var = np6Var2;
                                                it8 = it8;
                                                r111 = map11;
                                                r44 = r45;
                                            } else {
                                                i2 = iIntValue;
                                                oa8Var = new oa8(this, this.B, i2, sf8Var, 1);
                                                Long l11 = this.E;
                                                Long l12 = this.F;
                                                int iP6 = sf8Var.p();
                                                rr8 rr8Var5 = (rr8) this.D.get(num3);
                                                zB = oa8Var.b(l11, l12, bj8Var4, rr8Var5 == null ? false : rr8Var5.d.get(iP6));
                                                if (zB) {
                                                    l1(num3).a(oa8Var);
                                                    iIntValue = i2;
                                                    map10 = map11;
                                                    np6Var2 = np6Var2;
                                                    it8 = it8;
                                                    r45 = oa8Var;
                                                } else {
                                                    this.C.add(num3);
                                                    map11 = map11;
                                                    np6Var2 = np6Var2;
                                                    r45 = oa8Var;
                                                }
                                            }
                                        } else {
                                            map11 = map10;
                                            np6Var2 = np6Var2;
                                            it8 = it8;
                                            r45 = r45;
                                        }
                                        if (!zB) {
                                            this.C.add(num3);
                                        }
                                        map9 = map11;
                                        np6Var = np6Var2;
                                        it8 = it8;
                                        r111 = map11;
                                        r44 = r45;
                                    }
                                }
                                it7 = r110;
                                okVar5 = np6Var;
                                r19 = r110;
                                r42 = r44;
                            }
                        }
                        arrayList2 = new ArrayList();
                        kk<Integer> kkVar4 = (kk) this.D.keySet();
                        kkVar4.removeAll(this.C);
                        while (r3.hasNext()) {
                            int iIntValue6 = num10.intValue();
                            rr8 rr8Var6 = (rr8) this.D.get(num10);
                            lq7.l(rr8Var6);
                            oh8 oh8VarB4 = rr8Var6.b(iIntValue6);
                            arrayList2.add(oh8VarB4);
                            ec8VarE1 = fp8Var.e0();
                            ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                            str8 = this.B;
                            ui8 ui8VarQ4 = oh8VarB4.q();
                            ec8VarE1.h1();
                            ec8VarE1.f1();
                            lq7.i(str8);
                            lq7.l(ui8VarQ4);
                            byte[] bArrA4 = ui8VarQ4.a();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str8);
                            contentValues.put(str4, num10);
                            contentValues.put("current_results", bArrA4);
                            try {
                                try {
                                    if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                        ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                    }
                                } catch (SQLiteException e21118) {
                                    e3 = e21118;
                                    ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                }
                            } catch (SQLiteException e21119) {
                                e3 = e21119;
                            }
                        }
                        return arrayList2;
                    }
                    z3 = z2;
                    str2 = "data";
                    r7 = strArr3;
                    if (Query.moveToFirst()) {
                        Map map29 = Collections.EMPTY_MAP;
                        Query.close();
                        map2 = map29;
                        obj2 = "Failed to merge filter. appId";
                        obj3 = "Database error querying filters. appId";
                        obj = obj;
                        obj10 = "Failed to merge filter. appId";
                        r5 = r5;
                        r17 = sQLiteDatabaseV1;
                    } else {
                        okVar9 = new ok();
                        r17 = obj;
                        obj7 = "Failed to merge filter. appId";
                        r21 = r5;
                        obj2 = strArr;
                        r21 = strArr2;
                        while (true) {
                            try {
                                try {
                                    i3 = Query.getInt(0);
                                    try {
                                        ui8 ui8Var13 = (ui8) ((ti8) dh8.T1(ui8.w(), Query.getBlob(1))).d();
                                        Object objValueOf2 = Integer.valueOf(i3);
                                        okVar9.put(objValueOf2, ui8Var13);
                                        obj2 = obj7;
                                        obj3 = objO1;
                                        obj9 = objValueOf2;
                                        obj8 = obj7;
                                        r6 = r21;
                                    } catch (IOException e120) {
                                        a20 a20VarK3 = r17.q().k1();
                                        obj2 = obj7;
                                        obj3 = objO1;
                                        try {
                                            objO1 = yg8.o1(r21);
                                            Integer numValueOf13 = Integer.valueOf(i3);
                                            a20VarK3.e(objO1, numValueOf13, e120, "Failed to merge filter results. appId, audienceId, error");
                                            obj9 = a20VarK3;
                                            obj8 = "Failed to merge filter results. appId, audienceId, error";
                                            r6 = numValueOf13;
                                            obj2 = obj2;
                                        } catch (SQLiteException e121) {
                                            e = e121;
                                            r21 = r21;
                                            r17.q().k1().d(yg8.o1(r21), e, "Database error querying filter results. appId");
                                            Map map114 = Collections.EMPTY_MAP;
                                            if (Query != 0) {
                                                Query.close();
                                            }
                                            map2 = map114;
                                        }
                                    }
                                    if (!Query.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    obj7 = obj2;
                                    objO1 = obj3;
                                    r21 = r21;
                                    obj2 = obj2;
                                    r21 = r21;
                                } catch (SQLiteException e122) {
                                    e = e122;
                                    obj6 = obj7;
                                    r21 = r21;
                                    r17 = r17;
                                    obj2 = obj6;
                                    obj3 = objO1;
                                    r21 = r21;
                                    r17.q().k1().d(yg8.o1(r21), e, "Database error querying filter results. appId");
                                    Map map115 = Collections.EMPTY_MAP;
                                    if (Query != 0) {
                                        Query.close();
                                    }
                                    map2 = map115;
                                    if (map2.isEmpty()) {
                                        str4 = "audience_id";
                                        ni8Var = ni8Var4;
                                        it6 = r17;
                                        it5 = obj2;
                                        r41 = str;
                                    } else {
                                        HashSet hashSet3 = new HashSet(map2.keySet());
                                        if (z3) {
                                            str5 = this.B;
                                            ec8VarE0 = fp8Var.e0();
                                            str6 = this.B;
                                            ec8VarE0.h1();
                                            ec8VarE0.f1();
                                            lq7.i(str6);
                                            okVar3 = new ok();
                                            try {
                                                try {
                                                    cursorRawQuery = ec8VarE0.V1().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                    try {
                                                        if (cursorRawQuery.moveToFirst()) {
                                                            do {
                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                arrayList = (List) okVar3.get(numValueOf2);
                                                                if (arrayList == null) {
                                                                    arrayList = new ArrayList();
                                                                    okVar3.put(numValueOf2, arrayList);
                                                                }
                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                            } while (cursorRawQuery.moveToNext());
                                                        } else {
                                                            okVar3 = Collections.EMPTY_MAP;
                                                        }
                                                    } catch (SQLiteException e1110) {
                                                        e2 = e1110;
                                                        ((ni8) ((ko8) ec8VarE0).y).q().k1().d(yg8.o1(str6), e2, "Database error querying scoped filters. appId");
                                                        okVar3 = Collections.EMPTY_MAP;
                                                        r0 = okVar3;
                                                        if (cursorRawQuery != null) {
                                                        }
                                                        lq7.i(str5);
                                                        okVar4 = new ok();
                                                        if (!map2.isEmpty()) {
                                                            it3 = map2.keySet().iterator();
                                                            while (it3.hasNext()) {
                                                                num2 = (Integer) it3.next();
                                                                num2.getClass();
                                                                ui8Var3 = (ui8) map2.get(num2);
                                                                list4 = (List) r0.get(num2);
                                                                if (list4 != null) {
                                                                }
                                                                r18 = r0;
                                                                it4 = it3;
                                                                ni8Var2 = ni8Var4;
                                                                okVar4.put(num2, ui8Var3);
                                                                r0 = r18;
                                                                str11 = str11;
                                                                it3 = it4;
                                                                ni8Var4 = ni8Var2;
                                                            }
                                                        }
                                                        str3 = str11;
                                                        ni8Var = ni8Var4;
                                                        map3 = okVar4;
                                                        it = hashSet3.iterator();
                                                        map6 = map3;
                                                        map5 = map;
                                                        map4 = map2;
                                                        obj5 = obj2;
                                                        obj4 = str;
                                                        while (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            num.getClass();
                                                            ui8Var = (ui8) map6.get(num);
                                                            bitSet = new BitSet();
                                                            bitSet2 = new BitSet();
                                                            okVar = new ok();
                                                            if (ui8Var != null) {
                                                                for (xh8 xh8Var4 : ui8Var.s()) {
                                                                    if (xh8Var4.o()) {
                                                                        ui8 ui8Var14 = ui8Var;
                                                                        Integer numValueOf14 = Integer.valueOf(xh8Var4.p());
                                                                        if (xh8Var4.q()) {
                                                                            lValueOf = Long.valueOf(xh8Var4.r());
                                                                        } else {
                                                                            lValueOf = null;
                                                                        }
                                                                        okVar.put(numValueOf14, lValueOf);
                                                                        ui8Var = ui8Var14;
                                                                    }
                                                                }
                                                            }
                                                            ui8Var2 = ui8Var;
                                                            okVar2 = new ok();
                                                            if (ui8Var2 != null) {
                                                                it2 = ui8Var2.u().iterator();
                                                                while (it2.hasNext()) {
                                                                    xi8Var = (xi8) it2.next();
                                                                    if (!xi8Var.o()) {
                                                                    }
                                                                }
                                                            }
                                                            Map map116 = map6;
                                                            if (ui8Var2 != null) {
                                                                i = 0;
                                                                while (i < ui8Var2.p() * 64) {
                                                                    if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                                                        z4 = zQ1;
                                                                        ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                        bitSet2.set(i);
                                                                        if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                                            bitSet.set(i);
                                                                        } else {
                                                                            okVar.remove(Integer.valueOf(i));
                                                                        }
                                                                    } else {
                                                                        z4 = zQ1;
                                                                        okVar.remove(Integer.valueOf(i));
                                                                    }
                                                                    i++;
                                                                    zQ1 = z4;
                                                                }
                                                            }
                                                            boolean z10 = zQ1;
                                                            ui8 ui8Var15 = (ui8) map4.get(num);
                                                            if (zQ2) {
                                                                for (lf8 lf8Var12 : list3) {
                                                                    int iP7 = lf8Var12.p();
                                                                    Integer num12 = num;
                                                                    jLongValue = this.F.longValue() / 1000;
                                                                    if (lf8Var12.x()) {
                                                                        jLongValue = this.E.longValue() / 1000;
                                                                    }
                                                                    numValueOf = Integer.valueOf(iP7);
                                                                    if (okVar.containsKey(numValueOf)) {
                                                                        okVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                    }
                                                                    if (okVar2.containsKey(numValueOf)) {
                                                                        okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                    }
                                                                    num = num12;
                                                                }
                                                            }
                                                            Map map210 = map4;
                                                            this.D.put(num, new rr8(this, this.B, ui8Var15, bitSet, bitSet2, okVar, okVar2));
                                                            map5 = map5;
                                                            zQ1 = z10;
                                                            map4 = map210;
                                                            zQ2 = zQ2;
                                                            obj5 = obj5;
                                                            map6 = map116;
                                                            obj4 = map210;
                                                        }
                                                        str4 = str3;
                                                        it6 = it;
                                                        it5 = obj5;
                                                        r41 = obj4;
                                                        str7 = str2;
                                                        ?? r1213 = it5;
                                                        ?? r1214 = obj3;
                                                        if (!list.isEmpty()) {
                                                            qp1Var = new qp1(this);
                                                            okVar7 = new ok();
                                                            it6 = list.iterator();
                                                            while (it6.hasNext()) {
                                                                zh8Var = (zh8) it6.next();
                                                                zh8VarD = qp1Var.d(this.B, zh8Var);
                                                                if (zh8VarD != null) {
                                                                    rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                                                    fp8Var.e0().F1("events", rc8VarM1);
                                                                    if (z) {
                                                                        continue;
                                                                    } else {
                                                                        j = rc8VarM1.c;
                                                                        strR = zh8VarD.r();
                                                                        map14 = (Map) okVar7.get(strR);
                                                                        if (map14 == null) {
                                                                            ec8VarE3 = fp8Var.e0();
                                                                            ni8 ni8Var11 = (ni8) ((ko8) ec8VarE3).y;
                                                                            str9 = this.B;
                                                                            ec8VarE3.h1();
                                                                            ec8VarE3.f1();
                                                                            lq7.i(str9);
                                                                            lq7.i(strR);
                                                                            okVar8 = new ok();
                                                                            try {
                                                                                Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (Query2.moveToFirst()) {
                                                                                                it5 = str9;
                                                                                                Query2 = Query2;
                                                                                                list = list;
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        try {
                                                                                                            lf8 lf8Var13 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                                                            numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                                                            list6 = (List) okVar8.get(numValueOf6);
                                                                                                            if (list6 == null) {
                                                                                                                list = Query2;
                                                                                                                arrayList4 = new ArrayList();
                                                                                                                okVar8.put(numValueOf6, arrayList4);
                                                                                                                r415 = list;
                                                                                                            } else {
                                                                                                                r415 = Query2;
                                                                                                                arrayList4 = list6;
                                                                                                            }
                                                                                                            arrayList4.add(lf8Var13);
                                                                                                            r414 = r415;
                                                                                                        } catch (IOException e1111) {
                                                                                                            r414 = Query2;
                                                                                                            ni8Var11.q().k1().d(yg8.o1(it5), e1111, r1213);
                                                                                                        }
                                                                                                        if (!r414.moveToNext()) {
                                                                                                            break;
                                                                                                            break;
                                                                                                        }
                                                                                                        Query2 = r414;
                                                                                                        list = r414;
                                                                                                    } catch (SQLiteException e1112) {
                                                                                                        e5 = e1112;
                                                                                                        r413 = Query2;
                                                                                                        r117 = it5;
                                                                                                        r2 = r413;
                                                                                                        r116 = r117;
                                                                                                        r410 = r413;
                                                                                                        try {
                                                                                                            ni8Var11.q().k1().d(yg8.o1(r116), e5, r1214);
                                                                                                            map14 = Collections.EMPTY_MAP;
                                                                                                            r411 = r410;
                                                                                                            if (r2 != 0) {
                                                                                                                r2.close();
                                                                                                                r411 = r410;
                                                                                                            }
                                                                                                        } catch (Throwable th11117) {
                                                                                                            th4 = th11117;
                                                                                                            r12 = r2;
                                                                                                            if (r12 != 0) {
                                                                                                                r12.close();
                                                                                                            }
                                                                                                            throw th4;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                r414.close();
                                                                                                map14 = okVar8;
                                                                                                r411 = r414;
                                                                                            } else {
                                                                                                ?? r4114 = Query2;
                                                                                                map14 = Collections.EMPTY_MAP;
                                                                                                r4114.close();
                                                                                                r411 = r4114;
                                                                                            }
                                                                                        } catch (SQLiteException e1113) {
                                                                                            e5 = e1113;
                                                                                            r117 = it5;
                                                                                            r413 = list;
                                                                                            r2 = r413;
                                                                                            r116 = r117;
                                                                                            r410 = r413;
                                                                                            try {
                                                                                                ni8Var11.q().k1().d(yg8.o1(r116), e5, r1214);
                                                                                                map14 = Collections.EMPTY_MAP;
                                                                                                r411 = r410;
                                                                                                if (r2 != 0) {
                                                                                                    r2.close();
                                                                                                    r411 = r410;
                                                                                                }
                                                                                            } catch (Throwable th11118) {
                                                                                                th4 = th11118;
                                                                                                r12 = r2;
                                                                                                if (r12 != 0) {
                                                                                                    r12.close();
                                                                                                }
                                                                                                throw th4;
                                                                                            }
                                                                                        } catch (Throwable th11119) {
                                                                                            th4 = th11119;
                                                                                            r412 = list;
                                                                                            r12 = r412;
                                                                                            if (r12 != 0) {
                                                                                                r12.close();
                                                                                            }
                                                                                            throw th4;
                                                                                        }
                                                                                    } catch (SQLiteException e211110) {
                                                                                        e5 = e211110;
                                                                                        it5 = str9;
                                                                                    }
                                                                                } catch (Throwable th111110) {
                                                                                    th4 = th111110;
                                                                                    r412 = Query2;
                                                                                }
                                                                            } catch (SQLiteException e211111) {
                                                                                e5 = e211111;
                                                                                r116 = str9;
                                                                                r2 = 0;
                                                                                r410 = list;
                                                                            } catch (Throwable th111111) {
                                                                                th4 = th111111;
                                                                                r12 = 0;
                                                                            }
                                                                            okVar7.put(strR, map14);
                                                                            r41 = ni8Var11;
                                                                            list = r411;
                                                                        } else {
                                                                            r41 = r41;
                                                                            list = list;
                                                                        }
                                                                        it5 = map14.keySet().iterator();
                                                                        while (it5.hasNext()) {
                                                                            num4 = (Integer) it5.next();
                                                                            iIntValue2 = num4.intValue();
                                                                            if (this.C.contains(num4)) {
                                                                                ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                                                            } else {
                                                                                it10 = ((List) map14.get(num4)).iterator();
                                                                                zA = true;
                                                                                r11 = qp1Var;
                                                                                while (true) {
                                                                                    if (it10.hasNext()) {
                                                                                        map15 = map14;
                                                                                        r41 = r11;
                                                                                        num5 = num4;
                                                                                        break;
                                                                                    }
                                                                                    lf8 lf8Var14 = (lf8) it10.next();
                                                                                    r49 = r11;
                                                                                    num5 = num4;
                                                                                    map15 = map14;
                                                                                    oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var14, 0);
                                                                                    Long l13 = this.E;
                                                                                    Long l14 = this.F;
                                                                                    iP = lf8Var14.p();
                                                                                    rr8Var = (rr8) this.D.get(num5);
                                                                                    if (rr8Var == null) {
                                                                                        z5 = false;
                                                                                    } else {
                                                                                        z5 = rr8Var.d.get(iP);
                                                                                    }
                                                                                    zA = oa8Var2.a(l13, l14, zh8VarD, j, rc8VarM1, z5);
                                                                                    if (zA) {
                                                                                        this.C.add(num5);
                                                                                        r41 = r49;
                                                                                        break;
                                                                                    }
                                                                                    l1(num5).a(oa8Var2);
                                                                                    num4 = num5;
                                                                                    map14 = map15;
                                                                                    r11 = r49;
                                                                                }
                                                                                if (!zA) {
                                                                                    this.C.add(num5);
                                                                                }
                                                                                qp1Var = r41;
                                                                                map14 = map15;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (!z) {
                                                            return new ArrayList();
                                                        }
                                                        if (!list2.isEmpty()) {
                                                            okVar5 = new ok();
                                                            it7 = list2.iterator();
                                                            r19 = it6;
                                                            r42 = r41;
                                                            while (it7.hasNext()) {
                                                                bj8 bj8Var5 = (bj8) it7.next();
                                                                strQ = bj8Var5.q();
                                                                map7 = (Map) okVar5.get(strQ);
                                                                if (map7 == null) {
                                                                    ec8VarE2 = fp8Var.e0();
                                                                    r9 = (ni8) ((ko8) ec8VarE2).y;
                                                                    r10 = this.B;
                                                                    ec8VarE2.h1();
                                                                    ec8VarE2.f1();
                                                                    lq7.i(r10);
                                                                    lq7.i(strQ);
                                                                    okVar6 = new ok();
                                                                    try {
                                                                        cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (cursorQuery.moveToFirst()) {
                                                                                        r19 = it7;
                                                                                        r9 = r9;
                                                                                        r10 = r10;
                                                                                        r42 = r42;
                                                                                        while (true) {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        sf8 sf8Var6 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                                                        numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                                                        list5 = (List) okVar6.get(numValueOf5);
                                                                                                        if (list5 == null) {
                                                                                                            r42 = r9;
                                                                                                            arrayList3 = new ArrayList();
                                                                                                            okVar6.put(numValueOf5, arrayList3);
                                                                                                            r48 = r42;
                                                                                                        } else {
                                                                                                            r48 = r9;
                                                                                                            arrayList3 = list5;
                                                                                                        }
                                                                                                        arrayList3.add(sf8Var6);
                                                                                                        r111 = r10;
                                                                                                        r42 = r48;
                                                                                                    } catch (IOException e211112) {
                                                                                                        ?? r4115 = r9;
                                                                                                        ?? r1215 = r10;
                                                                                                        r4115.q().k1().d(yg8.o1(r1215), e211112, "Failed to merge filter");
                                                                                                        r111 = r1215;
                                                                                                        r42 = r4115;
                                                                                                    }
                                                                                                    if (!cursorQuery.moveToNext()) {
                                                                                                        break;
                                                                                                        break;
                                                                                                    }
                                                                                                    r9 = r42;
                                                                                                    r10 = r111;
                                                                                                    r42 = r42;
                                                                                                } catch (SQLiteException e211113) {
                                                                                                    e4 = e211113;
                                                                                                    r111 = r10;
                                                                                                    cursor = cursorQuery;
                                                                                                    r113 = r111;
                                                                                                    r112 = r19;
                                                                                                    r46 = r42;
                                                                                                    try {
                                                                                                        r46.q().k1().d(yg8.o1(r113), e4, r1214);
                                                                                                        map12 = Collections.EMPTY_MAP;
                                                                                                        map13 = map12;
                                                                                                        r115 = r113;
                                                                                                        r114 = r112;
                                                                                                        r47 = r46;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                            map13 = map12;
                                                                                                            r115 = r113;
                                                                                                            r114 = r112;
                                                                                                            r47 = r46;
                                                                                                        }
                                                                                                    } catch (Throwable th111112) {
                                                                                                        th3 = th111112;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                        }
                                                                                                        throw th3;
                                                                                                    }
                                                                                                }
                                                                                            } catch (SQLiteException e211114) {
                                                                                                e4 = e211114;
                                                                                                r42 = r9;
                                                                                                r111 = r10;
                                                                                                cursor = cursorQuery;
                                                                                                r113 = r111;
                                                                                                r112 = r19;
                                                                                                r46 = r42;
                                                                                                try {
                                                                                                    r46.q().k1().d(yg8.o1(r113), e4, r1214);
                                                                                                    map12 = Collections.EMPTY_MAP;
                                                                                                    map13 = map12;
                                                                                                    r115 = r113;
                                                                                                    r114 = r112;
                                                                                                    r47 = r46;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                        map13 = map12;
                                                                                                        r115 = r113;
                                                                                                        r114 = r112;
                                                                                                        r47 = r46;
                                                                                                    }
                                                                                                } catch (Throwable th111113) {
                                                                                                    th3 = th111113;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                    }
                                                                                                    throw th3;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        cursorQuery.close();
                                                                                        map13 = okVar6;
                                                                                        r115 = r111;
                                                                                        r114 = r19;
                                                                                        r47 = r42;
                                                                                    } else {
                                                                                        r114 = it7;
                                                                                        r47 = r9;
                                                                                        r115 = r10;
                                                                                        Map map211 = Collections.EMPTY_MAP;
                                                                                        cursorQuery.close();
                                                                                        map13 = map211;
                                                                                    }
                                                                                } catch (SQLiteException e211115) {
                                                                                    e4 = e211115;
                                                                                    cursor = cursorQuery;
                                                                                    r113 = r111;
                                                                                    r112 = r19;
                                                                                    r46 = r42;
                                                                                    try {
                                                                                        r46.q().k1().d(yg8.o1(r113), e4, r1214);
                                                                                        map12 = Collections.EMPTY_MAP;
                                                                                        map13 = map12;
                                                                                        r115 = r113;
                                                                                        r114 = r112;
                                                                                        r47 = r46;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                            map13 = map12;
                                                                                            r115 = r113;
                                                                                            r114 = r112;
                                                                                            r47 = r46;
                                                                                        }
                                                                                    } catch (Throwable th111114) {
                                                                                        th3 = th111114;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        throw th3;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th111115) {
                                                                                th3 = th111115;
                                                                                cursor = cursorQuery;
                                                                                if (cursor != null) {
                                                                                    cursor.close();
                                                                                }
                                                                                throw th3;
                                                                            }
                                                                        } catch (SQLiteException e211116) {
                                                                            e4 = e211116;
                                                                            r19 = it7;
                                                                        }
                                                                    } catch (SQLiteException e211117) {
                                                                        e4 = e211117;
                                                                        r112 = it7;
                                                                        r46 = r9;
                                                                        r113 = r10;
                                                                        cursor = null;
                                                                    } catch (Throwable th210) {
                                                                        th3 = th210;
                                                                        cursor = null;
                                                                    }
                                                                    okVar5.put(strQ, map13);
                                                                    map8 = map13;
                                                                    r16 = r115;
                                                                    r110 = r114;
                                                                    r43 = r47;
                                                                } else {
                                                                    r110 = it7;
                                                                    map8 = map7;
                                                                    r16 = r111;
                                                                    r43 = r42;
                                                                }
                                                                it8 = map8.keySet().iterator();
                                                                map9 = map8;
                                                                np6Var = okVar5;
                                                                r111 = r16;
                                                                r44 = r43;
                                                                while (it8.hasNext()) {
                                                                    num3 = (Integer) it8.next();
                                                                    iIntValue = num3.intValue();
                                                                    if (this.C.contains(num3)) {
                                                                        ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it9 = ((List) map9.get(num3)).iterator();
                                                                    zB = true;
                                                                    map10 = map9;
                                                                    np6Var2 = np6Var;
                                                                    r45 = r44;
                                                                    while (true) {
                                                                        if (it9.hasNext()) {
                                                                            sf8Var = (sf8) it9.next();
                                                                            map11 = map10;
                                                                            if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                                                a20 a20VarN5 = ni8Var.q().n1();
                                                                                if (sf8Var.o()) {
                                                                                    numValueOf4 = Integer.valueOf(sf8Var.p());
                                                                                } else {
                                                                                    numValueOf4 = null;
                                                                                }
                                                                                a20VarN5.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                                                ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                                                            }
                                                                            if (sf8Var.o()) {
                                                                            }
                                                                            a20 a20VarL5 = ni8Var.q().l1();
                                                                            wg8 wg8VarO6 = yg8.o1(this.B);
                                                                            if (sf8Var.o()) {
                                                                                numValueOf3 = Integer.valueOf(sf8Var.p());
                                                                            } else {
                                                                                numValueOf3 = null;
                                                                            }
                                                                            a20VarL5.d(wg8VarO6, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                            this.C.add(num3);
                                                                            map9 = map11;
                                                                            np6Var = np6Var2;
                                                                            it8 = it8;
                                                                            r111 = map11;
                                                                            r44 = r45;
                                                                        } else {
                                                                            map11 = map10;
                                                                            np6Var2 = np6Var2;
                                                                            it8 = it8;
                                                                            r45 = r45;
                                                                        }
                                                                        if (!zB) {
                                                                            this.C.add(num3);
                                                                        }
                                                                        map9 = map11;
                                                                        np6Var = np6Var2;
                                                                        it8 = it8;
                                                                        r111 = map11;
                                                                        r44 = r45;
                                                                        l1(num3).a(oa8Var);
                                                                        iIntValue = i2;
                                                                        map10 = map11;
                                                                        np6Var2 = np6Var2;
                                                                        it8 = it8;
                                                                        r45 = oa8Var;
                                                                    }
                                                                }
                                                                it7 = r110;
                                                                okVar5 = np6Var;
                                                                r19 = r110;
                                                                r42 = r44;
                                                            }
                                                        }
                                                        arrayList2 = new ArrayList();
                                                        kk<Integer> kkVar5 = (kk) this.D.keySet();
                                                        kkVar5.removeAll(this.C);
                                                        for (Integer num13 : kkVar5) {
                                                            int iIntValue7 = num13.intValue();
                                                            rr8 rr8Var7 = (rr8) this.D.get(num13);
                                                            lq7.l(rr8Var7);
                                                            oh8 oh8VarB5 = rr8Var7.b(iIntValue7);
                                                            arrayList2.add(oh8VarB5);
                                                            ec8VarE1 = fp8Var.e0();
                                                            ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                                                            str8 = this.B;
                                                            ui8 ui8VarQ5 = oh8VarB5.q();
                                                            ec8VarE1.h1();
                                                            ec8VarE1.f1();
                                                            lq7.i(str8);
                                                            lq7.l(ui8VarQ5);
                                                            byte[] bArrA5 = ui8VarQ5.a();
                                                            contentValues = new ContentValues();
                                                            contentValues.put("app_id", str8);
                                                            contentValues.put(str4, num13);
                                                            contentValues.put("current_results", bArrA5);
                                                            try {
                                                                try {
                                                                    if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                        ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                                                    }
                                                                } catch (SQLiteException e211118) {
                                                                    e3 = e211118;
                                                                    ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                                                }
                                                            } catch (SQLiteException e211119) {
                                                                e3 = e211119;
                                                            }
                                                        }
                                                        return arrayList2;
                                                    }
                                                } catch (SQLiteException e35) {
                                                    e2 = e35;
                                                    cursorRawQuery = null;
                                                } catch (Throwable th211) {
                                                    th2 = th211;
                                                    r8 = 0;
                                                    if (r8 != 0) {
                                                        r8.close();
                                                    }
                                                    throw th2;
                                                }
                                                cursorRawQuery.close();
                                                r0 = okVar3;
                                                lq7.i(str5);
                                                okVar4 = new ok();
                                                if (!map2.isEmpty()) {
                                                    it3 = map2.keySet().iterator();
                                                    while (it3.hasNext()) {
                                                        num2 = (Integer) it3.next();
                                                        num2.getClass();
                                                        ui8Var3 = (ui8) map2.get(num2);
                                                        list4 = (List) r0.get(num2);
                                                        if (list4 != null) {
                                                        }
                                                        r18 = r0;
                                                        it4 = it3;
                                                        ni8Var2 = ni8Var4;
                                                        okVar4.put(num2, ui8Var3);
                                                        r0 = r18;
                                                        str11 = str11;
                                                        it3 = it4;
                                                        ni8Var4 = ni8Var2;
                                                    }
                                                }
                                                str3 = str11;
                                                ni8Var = ni8Var4;
                                                map3 = okVar4;
                                            } catch (Throwable th212) {
                                                th2 = th212;
                                                r8 = hashSet3;
                                            }
                                        } else {
                                            str3 = "audience_id";
                                            ni8Var = ni8Var4;
                                            map3 = map2;
                                        }
                                        it = hashSet3.iterator();
                                        map6 = map3;
                                        map5 = map;
                                        map4 = map2;
                                        obj5 = obj2;
                                        obj4 = str;
                                        while (it.hasNext()) {
                                            num = (Integer) it.next();
                                            num.getClass();
                                            ui8Var = (ui8) map6.get(num);
                                            bitSet = new BitSet();
                                            bitSet2 = new BitSet();
                                            okVar = new ok();
                                            if (ui8Var != null) {
                                                while (r3.hasNext()) {
                                                    if (xh8Var4.o()) {
                                                        ui8 ui8Var16 = ui8Var;
                                                        Integer numValueOf15 = Integer.valueOf(xh8Var4.p());
                                                        if (xh8Var4.q()) {
                                                            lValueOf = Long.valueOf(xh8Var4.r());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        okVar.put(numValueOf15, lValueOf);
                                                        ui8Var = ui8Var16;
                                                    }
                                                }
                                            }
                                            ui8Var2 = ui8Var;
                                            okVar2 = new ok();
                                            if (ui8Var2 != null) {
                                                it2 = ui8Var2.u().iterator();
                                                while (it2.hasNext()) {
                                                    xi8Var = (xi8) it2.next();
                                                    if (!xi8Var.o()) {
                                                    }
                                                }
                                            }
                                            Map map117 = map6;
                                            if (ui8Var2 != null) {
                                                i = 0;
                                                while (i < ui8Var2.p() * 64) {
                                                    if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                                        z4 = zQ1;
                                                        ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                        bitSet2.set(i);
                                                        if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                            bitSet.set(i);
                                                        } else {
                                                            okVar.remove(Integer.valueOf(i));
                                                        }
                                                    } else {
                                                        z4 = zQ1;
                                                        okVar.remove(Integer.valueOf(i));
                                                    }
                                                    i++;
                                                    zQ1 = z4;
                                                }
                                            }
                                            boolean z11 = zQ1;
                                            ui8 ui8Var17 = (ui8) map4.get(num);
                                            if (zQ2) {
                                                while (r2.hasNext()) {
                                                    int iP8 = lf8Var12.p();
                                                    Integer num14 = num;
                                                    jLongValue = this.F.longValue() / 1000;
                                                    if (lf8Var12.x()) {
                                                        jLongValue = this.E.longValue() / 1000;
                                                    }
                                                    numValueOf = Integer.valueOf(iP8);
                                                    if (okVar.containsKey(numValueOf)) {
                                                        okVar.put(numValueOf, Long.valueOf(jLongValue));
                                                    }
                                                    if (okVar2.containsKey(numValueOf)) {
                                                        okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                    }
                                                    num = num14;
                                                }
                                            }
                                            Map map212 = map4;
                                            this.D.put(num, new rr8(this, this.B, ui8Var17, bitSet, bitSet2, okVar, okVar2));
                                            map5 = map5;
                                            zQ1 = z11;
                                            map4 = map212;
                                            zQ2 = zQ2;
                                            obj5 = obj5;
                                            map6 = map117;
                                            obj4 = map212;
                                        }
                                        str4 = str3;
                                        it6 = it;
                                        it5 = obj5;
                                        r41 = obj4;
                                    }
                                    str7 = str2;
                                    ?? r1216 = it5;
                                    ?? r1217 = obj3;
                                    if (!list.isEmpty()) {
                                        qp1Var = new qp1(this);
                                        okVar7 = new ok();
                                        it6 = list.iterator();
                                        while (it6.hasNext()) {
                                            zh8Var = (zh8) it6.next();
                                            zh8VarD = qp1Var.d(this.B, zh8Var);
                                            if (zh8VarD != null) {
                                                rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                                fp8Var.e0().F1("events", rc8VarM1);
                                                if (z) {
                                                    j = rc8VarM1.c;
                                                    strR = zh8VarD.r();
                                                    map14 = (Map) okVar7.get(strR);
                                                    if (map14 == null) {
                                                        ec8VarE3 = fp8Var.e0();
                                                        ni8 ni8Var12 = (ni8) ((ko8) ec8VarE3).y;
                                                        str9 = this.B;
                                                        ec8VarE3.h1();
                                                        ec8VarE3.f1();
                                                        lq7.i(str9);
                                                        lq7.i(strR);
                                                        okVar8 = new ok();
                                                        try {
                                                            Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (Query2.moveToFirst()) {
                                                                            it5 = str9;
                                                                            Query2 = Query2;
                                                                            list = list;
                                                                            while (true) {
                                                                                try {
                                                                                    try {
                                                                                        lf8 lf8Var15 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                                        numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                                        list6 = (List) okVar8.get(numValueOf6);
                                                                                        if (list6 == null) {
                                                                                            list = Query2;
                                                                                            arrayList4 = new ArrayList();
                                                                                            okVar8.put(numValueOf6, arrayList4);
                                                                                            r415 = list;
                                                                                        } else {
                                                                                            r415 = Query2;
                                                                                            arrayList4 = list6;
                                                                                        }
                                                                                        arrayList4.add(lf8Var15);
                                                                                        r414 = r415;
                                                                                    } catch (IOException e1114) {
                                                                                        r414 = Query2;
                                                                                        ni8Var12.q().k1().d(yg8.o1(it5), e1114, r1216);
                                                                                    }
                                                                                    if (!r414.moveToNext()) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    Query2 = r414;
                                                                                    list = r414;
                                                                                } catch (SQLiteException e1115) {
                                                                                    e5 = e1115;
                                                                                    r413 = Query2;
                                                                                    r117 = it5;
                                                                                    r2 = r413;
                                                                                    r116 = r117;
                                                                                    r410 = r413;
                                                                                    try {
                                                                                        ni8Var12.q().k1().d(yg8.o1(r116), e5, r1217);
                                                                                        map14 = Collections.EMPTY_MAP;
                                                                                        r411 = r410;
                                                                                        if (r2 != 0) {
                                                                                            r2.close();
                                                                                            r411 = r410;
                                                                                        }
                                                                                    } catch (Throwable th111116) {
                                                                                        th4 = th111116;
                                                                                        r12 = r2;
                                                                                        if (r12 != 0) {
                                                                                            r12.close();
                                                                                        }
                                                                                        throw th4;
                                                                                    }
                                                                                }
                                                                            }
                                                                            r414.close();
                                                                            map14 = okVar8;
                                                                            r411 = r414;
                                                                        } else {
                                                                            ?? r4116 = Query2;
                                                                            map14 = Collections.EMPTY_MAP;
                                                                            r4116.close();
                                                                            r411 = r4116;
                                                                        }
                                                                    } catch (SQLiteException e1116) {
                                                                        e5 = e1116;
                                                                        r117 = it5;
                                                                        r413 = list;
                                                                        r2 = r413;
                                                                        r116 = r117;
                                                                        r410 = r413;
                                                                        try {
                                                                            ni8Var12.q().k1().d(yg8.o1(r116), e5, r1217);
                                                                            map14 = Collections.EMPTY_MAP;
                                                                            r411 = r410;
                                                                            if (r2 != 0) {
                                                                                r2.close();
                                                                                r411 = r410;
                                                                            }
                                                                        } catch (Throwable th111117) {
                                                                            th4 = th111117;
                                                                            r12 = r2;
                                                                            if (r12 != 0) {
                                                                                r12.close();
                                                                            }
                                                                            throw th4;
                                                                        }
                                                                    } catch (Throwable th111118) {
                                                                        th4 = th111118;
                                                                        r412 = list;
                                                                        r12 = r412;
                                                                        if (r12 != 0) {
                                                                            r12.close();
                                                                        }
                                                                        throw th4;
                                                                    }
                                                                } catch (SQLiteException e2111110) {
                                                                    e5 = e2111110;
                                                                    it5 = str9;
                                                                }
                                                            } catch (Throwable th111119) {
                                                                th4 = th111119;
                                                                r412 = Query2;
                                                            }
                                                        } catch (SQLiteException e2111111) {
                                                            e5 = e2111111;
                                                            r116 = str9;
                                                            r2 = 0;
                                                            r410 = list;
                                                        } catch (Throwable th1111110) {
                                                            th4 = th1111110;
                                                            r12 = 0;
                                                        }
                                                        okVar7.put(strR, map14);
                                                        r41 = ni8Var12;
                                                        list = r411;
                                                    } else {
                                                        r41 = r41;
                                                        list = list;
                                                    }
                                                    it5 = map14.keySet().iterator();
                                                    while (it5.hasNext()) {
                                                        num4 = (Integer) it5.next();
                                                        iIntValue2 = num4.intValue();
                                                        if (this.C.contains(num4)) {
                                                            ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                                        } else {
                                                            it10 = ((List) map14.get(num4)).iterator();
                                                            zA = true;
                                                            r11 = qp1Var;
                                                            while (true) {
                                                                if (it10.hasNext()) {
                                                                    map15 = map14;
                                                                    r41 = r11;
                                                                    num5 = num4;
                                                                    break;
                                                                }
                                                                lf8 lf8Var16 = (lf8) it10.next();
                                                                r49 = r11;
                                                                num5 = num4;
                                                                map15 = map14;
                                                                oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var16, 0);
                                                                Long l15 = this.E;
                                                                Long l16 = this.F;
                                                                iP = lf8Var16.p();
                                                                rr8Var = (rr8) this.D.get(num5);
                                                                if (rr8Var == null) {
                                                                    z5 = false;
                                                                } else {
                                                                    z5 = rr8Var.d.get(iP);
                                                                }
                                                                zA = oa8Var2.a(l15, l16, zh8VarD, j, rc8VarM1, z5);
                                                                if (zA) {
                                                                    this.C.add(num5);
                                                                    r41 = r49;
                                                                    break;
                                                                }
                                                                l1(num5).a(oa8Var2);
                                                                num4 = num5;
                                                                map14 = map15;
                                                                r11 = r49;
                                                            }
                                                            if (!zA) {
                                                                this.C.add(num5);
                                                            }
                                                            qp1Var = r41;
                                                            map14 = map15;
                                                        }
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                    if (!z) {
                                        return new ArrayList();
                                    }
                                    if (!list2.isEmpty()) {
                                        okVar5 = new ok();
                                        it7 = list2.iterator();
                                        r19 = it6;
                                        r42 = r41;
                                        while (it7.hasNext()) {
                                            bj8 bj8Var6 = (bj8) it7.next();
                                            strQ = bj8Var6.q();
                                            map7 = (Map) okVar5.get(strQ);
                                            if (map7 == null) {
                                                ec8VarE2 = fp8Var.e0();
                                                r9 = (ni8) ((ko8) ec8VarE2).y;
                                                r10 = this.B;
                                                ec8VarE2.h1();
                                                ec8VarE2.f1();
                                                lq7.i(r10);
                                                lq7.i(strQ);
                                                okVar6 = new ok();
                                                try {
                                                    cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                                    try {
                                                        try {
                                                            try {
                                                                if (cursorQuery.moveToFirst()) {
                                                                    r19 = it7;
                                                                    r9 = r9;
                                                                    r10 = r10;
                                                                    r42 = r42;
                                                                    while (true) {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    sf8 sf8Var7 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                                    numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                                    list5 = (List) okVar6.get(numValueOf5);
                                                                                    if (list5 == null) {
                                                                                        r42 = r9;
                                                                                        arrayList3 = new ArrayList();
                                                                                        okVar6.put(numValueOf5, arrayList3);
                                                                                        r48 = r42;
                                                                                    } else {
                                                                                        r48 = r9;
                                                                                        arrayList3 = list5;
                                                                                    }
                                                                                    arrayList3.add(sf8Var7);
                                                                                    r111 = r10;
                                                                                    r42 = r48;
                                                                                } catch (IOException e2111112) {
                                                                                    ?? r4117 = r9;
                                                                                    ?? r1218 = r10;
                                                                                    r4117.q().k1().d(yg8.o1(r1218), e2111112, "Failed to merge filter");
                                                                                    r111 = r1218;
                                                                                    r42 = r4117;
                                                                                }
                                                                                if (!cursorQuery.moveToNext()) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                r9 = r42;
                                                                                r10 = r111;
                                                                                r42 = r42;
                                                                            } catch (SQLiteException e2111113) {
                                                                                e4 = e2111113;
                                                                                r111 = r10;
                                                                                cursor = cursorQuery;
                                                                                r113 = r111;
                                                                                r112 = r19;
                                                                                r46 = r42;
                                                                                try {
                                                                                    r46.q().k1().d(yg8.o1(r113), e4, r1217);
                                                                                    map12 = Collections.EMPTY_MAP;
                                                                                    map13 = map12;
                                                                                    r115 = r113;
                                                                                    r114 = r112;
                                                                                    r47 = r46;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                        map13 = map12;
                                                                                        r115 = r113;
                                                                                        r114 = r112;
                                                                                        r47 = r46;
                                                                                    }
                                                                                } catch (Throwable th1111111) {
                                                                                    th3 = th1111111;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                    }
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                        } catch (SQLiteException e2111114) {
                                                                            e4 = e2111114;
                                                                            r42 = r9;
                                                                            r111 = r10;
                                                                            cursor = cursorQuery;
                                                                            r113 = r111;
                                                                            r112 = r19;
                                                                            r46 = r42;
                                                                            try {
                                                                                r46.q().k1().d(yg8.o1(r113), e4, r1217);
                                                                                map12 = Collections.EMPTY_MAP;
                                                                                map13 = map12;
                                                                                r115 = r113;
                                                                                r114 = r112;
                                                                                r47 = r46;
                                                                                if (cursor != null) {
                                                                                    cursor.close();
                                                                                    map13 = map12;
                                                                                    r115 = r113;
                                                                                    r114 = r112;
                                                                                    r47 = r46;
                                                                                }
                                                                            } catch (Throwable th1111112) {
                                                                                th3 = th1111112;
                                                                                if (cursor != null) {
                                                                                    cursor.close();
                                                                                }
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    }
                                                                    cursorQuery.close();
                                                                    map13 = okVar6;
                                                                    r115 = r111;
                                                                    r114 = r19;
                                                                    r47 = r42;
                                                                } else {
                                                                    r114 = it7;
                                                                    r47 = r9;
                                                                    r115 = r10;
                                                                    Map map213 = Collections.EMPTY_MAP;
                                                                    cursorQuery.close();
                                                                    map13 = map213;
                                                                }
                                                            } catch (SQLiteException e2111115) {
                                                                e4 = e2111115;
                                                                cursor = cursorQuery;
                                                                r113 = r111;
                                                                r112 = r19;
                                                                r46 = r42;
                                                                try {
                                                                    r46.q().k1().d(yg8.o1(r113), e4, r1217);
                                                                    map12 = Collections.EMPTY_MAP;
                                                                    map13 = map12;
                                                                    r115 = r113;
                                                                    r114 = r112;
                                                                    r47 = r46;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                        map13 = map12;
                                                                        r115 = r113;
                                                                        r114 = r112;
                                                                        r47 = r46;
                                                                    }
                                                                } catch (Throwable th1111113) {
                                                                    th3 = th1111113;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th1111114) {
                                                            th3 = th1111114;
                                                            cursor = cursorQuery;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            throw th3;
                                                        }
                                                    } catch (SQLiteException e2111116) {
                                                        e4 = e2111116;
                                                        r19 = it7;
                                                    }
                                                } catch (SQLiteException e2111117) {
                                                    e4 = e2111117;
                                                    r112 = it7;
                                                    r46 = r9;
                                                    r113 = r10;
                                                    cursor = null;
                                                } catch (Throwable th213) {
                                                    th3 = th213;
                                                    cursor = null;
                                                }
                                                okVar5.put(strQ, map13);
                                                map8 = map13;
                                                r16 = r115;
                                                r110 = r114;
                                                r43 = r47;
                                            } else {
                                                r110 = it7;
                                                map8 = map7;
                                                r16 = r111;
                                                r43 = r42;
                                            }
                                            it8 = map8.keySet().iterator();
                                            map9 = map8;
                                            np6Var = okVar5;
                                            r111 = r16;
                                            r44 = r43;
                                            while (it8.hasNext()) {
                                                num3 = (Integer) it8.next();
                                                iIntValue = num3.intValue();
                                                if (this.C.contains(num3)) {
                                                    ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                                    break;
                                                    break;
                                                }
                                                it9 = ((List) map9.get(num3)).iterator();
                                                zB = true;
                                                map10 = map9;
                                                np6Var2 = np6Var;
                                                r45 = r44;
                                                while (true) {
                                                    if (it9.hasNext()) {
                                                        sf8Var = (sf8) it9.next();
                                                        map11 = map10;
                                                        if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                            a20 a20VarN6 = ni8Var.q().n1();
                                                            if (sf8Var.o()) {
                                                                numValueOf4 = Integer.valueOf(sf8Var.p());
                                                            } else {
                                                                numValueOf4 = null;
                                                            }
                                                            a20VarN6.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                            ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                                        }
                                                        if (sf8Var.o()) {
                                                        }
                                                        a20 a20VarL6 = ni8Var.q().l1();
                                                        wg8 wg8VarO7 = yg8.o1(this.B);
                                                        if (sf8Var.o()) {
                                                            numValueOf3 = Integer.valueOf(sf8Var.p());
                                                        } else {
                                                            numValueOf3 = null;
                                                        }
                                                        a20VarL6.d(wg8VarO7, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                        this.C.add(num3);
                                                        map9 = map11;
                                                        np6Var = np6Var2;
                                                        it8 = it8;
                                                        r111 = map11;
                                                        r44 = r45;
                                                    } else {
                                                        map11 = map10;
                                                        np6Var2 = np6Var2;
                                                        it8 = it8;
                                                        r45 = r45;
                                                    }
                                                    if (!zB) {
                                                        this.C.add(num3);
                                                    }
                                                    map9 = map11;
                                                    np6Var = np6Var2;
                                                    it8 = it8;
                                                    r111 = map11;
                                                    r44 = r45;
                                                    l1(num3).a(oa8Var);
                                                    iIntValue = i2;
                                                    map10 = map11;
                                                    np6Var2 = np6Var2;
                                                    it8 = it8;
                                                    r45 = oa8Var;
                                                }
                                            }
                                            it7 = r110;
                                            okVar5 = np6Var;
                                            r19 = r110;
                                            r42 = r44;
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    kk<Integer> kkVar6 = (kk) this.D.keySet();
                                    kkVar6.removeAll(this.C);
                                    while (r3.hasNext()) {
                                        int iIntValue8 = num13.intValue();
                                        rr8 rr8Var8 = (rr8) this.D.get(num13);
                                        lq7.l(rr8Var8);
                                        oh8 oh8VarB6 = rr8Var8.b(iIntValue8);
                                        arrayList2.add(oh8VarB6);
                                        ec8VarE1 = fp8Var.e0();
                                        ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                                        str8 = this.B;
                                        ui8 ui8VarQ6 = oh8VarB6.q();
                                        ec8VarE1.h1();
                                        ec8VarE1.f1();
                                        lq7.i(str8);
                                        lq7.l(ui8VarQ6);
                                        byte[] bArrA6 = ui8VarQ6.a();
                                        contentValues = new ContentValues();
                                        contentValues.put("app_id", str8);
                                        contentValues.put(str4, num13);
                                        contentValues.put("current_results", bArrA6);
                                        try {
                                            try {
                                                if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                    ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                                }
                                            } catch (SQLiteException e2111118) {
                                                e3 = e2111118;
                                                ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                            }
                                        } catch (SQLiteException e2111119) {
                                            e3 = e2111119;
                                        }
                                    }
                                    return arrayList2;
                                }
                            } catch (SQLiteException e36) {
                                e = e36;
                                r17.q().k1().d(yg8.o1(r21), e, "Database error querying filter results. appId");
                                Map map118 = Collections.EMPTY_MAP;
                                if (Query != 0) {
                                    Query.close();
                                }
                                map2 = map118;
                            }
                        }
                        Query.close();
                        obj = obj9;
                        obj10 = obj8;
                        r5 = r6;
                        map2 = okVar9;
                        r17 = r17;
                        obj2 = obj2;
                    }
                } catch (SQLiteException e37) {
                    e = e37;
                    r17 = obj;
                    obj6 = obj10;
                    r21 = r5;
                }
                strArr = new String[]{"audience_id", "current_results"};
                obj3 = "app_id=?";
                strArr2 = new String[]{r5};
                Query = sQLiteDatabaseV1.query("audience_filter_values", strArr, "app_id=?", strArr2, null, null, null);
            } catch (Throwable th214) {
                th = th214;
                if (Query != 0) {
                    Query.close();
                }
                throw th;
            }
        } catch (SQLiteException e38) {
            e = e38;
            r17 = obj;
            obj2 = "Failed to merge filter. appId";
            obj3 = "Database error querying filters. appId";
            r21 = r5;
            Query = 0;
        } catch (Throwable th215) {
            th = th215;
            Query = 0;
            if (Query != 0) {
                Query.close();
            }
            throw th;
        }
        map = map16;
        Query = r7;
        ec8 ec8VarE7 = fp8Var.e0();
        obj = (ni8) ((ko8) ec8VarE7).y;
        r5 = this.B;
        ec8VarE7.h1();
        ec8VarE7.f1();
        lq7.i(r5);
        sQLiteDatabaseV1 = ec8VarE7.V1();
        if (map2.isEmpty()) {
            str4 = "audience_id";
            ni8Var = ni8Var4;
            it6 = r17;
            it5 = obj2;
            r41 = str;
        } else {
            HashSet hashSet4 = new HashSet(map2.keySet());
            if (z3) {
                str5 = this.B;
                ec8VarE0 = fp8Var.e0();
                str6 = this.B;
                ec8VarE0.h1();
                ec8VarE0.f1();
                lq7.i(str6);
                okVar3 = new ok();
                try {
                    try {
                        cursorRawQuery = ec8VarE0.V1().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                do {
                                    numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                    arrayList = (List) okVar3.get(numValueOf2);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        okVar3.put(numValueOf2, arrayList);
                                    }
                                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                } while (cursorRawQuery.moveToNext());
                            } else {
                                okVar3 = Collections.EMPTY_MAP;
                            }
                        } catch (SQLiteException e1117) {
                            e2 = e1117;
                            ((ni8) ((ko8) ec8VarE0).y).q().k1().d(yg8.o1(str6), e2, "Database error querying scoped filters. appId");
                            okVar3 = Collections.EMPTY_MAP;
                            r0 = okVar3;
                            if (cursorRawQuery != null) {
                            }
                            lq7.i(str5);
                            okVar4 = new ok();
                            if (!map2.isEmpty()) {
                                it3 = map2.keySet().iterator();
                                while (it3.hasNext()) {
                                    num2 = (Integer) it3.next();
                                    num2.getClass();
                                    ui8Var3 = (ui8) map2.get(num2);
                                    list4 = (List) r0.get(num2);
                                    if (list4 != null) {
                                    }
                                    r18 = r0;
                                    it4 = it3;
                                    ni8Var2 = ni8Var4;
                                    okVar4.put(num2, ui8Var3);
                                    r0 = r18;
                                    str11 = str11;
                                    it3 = it4;
                                    ni8Var4 = ni8Var2;
                                }
                            }
                            str3 = str11;
                            ni8Var = ni8Var4;
                            map3 = okVar4;
                            it = hashSet4.iterator();
                            map6 = map3;
                            map5 = map;
                            map4 = map2;
                            obj5 = obj2;
                            obj4 = str;
                            while (it.hasNext()) {
                                num = (Integer) it.next();
                                num.getClass();
                                ui8Var = (ui8) map6.get(num);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                okVar = new ok();
                                if (ui8Var != null) {
                                    for (xh8 xh8Var5 : ui8Var.s()) {
                                        if (xh8Var5.o()) {
                                            ui8 ui8Var18 = ui8Var;
                                            Integer numValueOf16 = Integer.valueOf(xh8Var5.p());
                                            if (xh8Var5.q()) {
                                                lValueOf = Long.valueOf(xh8Var5.r());
                                            } else {
                                                lValueOf = null;
                                            }
                                            okVar.put(numValueOf16, lValueOf);
                                            ui8Var = ui8Var18;
                                        }
                                    }
                                }
                                ui8Var2 = ui8Var;
                                okVar2 = new ok();
                                if (ui8Var2 != null) {
                                    it2 = ui8Var2.u().iterator();
                                    while (it2.hasNext()) {
                                        xi8Var = (xi8) it2.next();
                                        if (!xi8Var.o()) {
                                        }
                                    }
                                }
                                Map map119 = map6;
                                if (ui8Var2 != null) {
                                    i = 0;
                                    while (i < ui8Var2.p() * 64) {
                                        if (dh8.N1((hm8) ui8Var2.o(), i)) {
                                            z4 = zQ1;
                                            ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                            bitSet2.set(i);
                                            if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                                bitSet.set(i);
                                            } else {
                                                okVar.remove(Integer.valueOf(i));
                                            }
                                        } else {
                                            z4 = zQ1;
                                            okVar.remove(Integer.valueOf(i));
                                        }
                                        i++;
                                        zQ1 = z4;
                                    }
                                }
                                boolean z12 = zQ1;
                                ui8 ui8Var19 = (ui8) map4.get(num);
                                if (zQ2) {
                                    for (lf8 lf8Var17 : list3) {
                                        int iP9 = lf8Var17.p();
                                        Integer num15 = num;
                                        jLongValue = this.F.longValue() / 1000;
                                        if (lf8Var17.x()) {
                                            jLongValue = this.E.longValue() / 1000;
                                        }
                                        numValueOf = Integer.valueOf(iP9);
                                        if (okVar.containsKey(numValueOf)) {
                                            okVar.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        if (okVar2.containsKey(numValueOf)) {
                                            okVar2.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        num = num15;
                                    }
                                }
                                Map map214 = map4;
                                this.D.put(num, new rr8(this, this.B, ui8Var19, bitSet, bitSet2, okVar, okVar2));
                                map5 = map5;
                                zQ1 = z12;
                                map4 = map214;
                                zQ2 = zQ2;
                                obj5 = obj5;
                                map6 = map119;
                                obj4 = map214;
                            }
                            str4 = str3;
                            it6 = it;
                            it5 = obj5;
                            r41 = obj4;
                            str7 = str2;
                            ?? r1219 = it5;
                            ?? r12110 = obj3;
                            if (!list.isEmpty()) {
                                qp1Var = new qp1(this);
                                okVar7 = new ok();
                                it6 = list.iterator();
                                while (it6.hasNext()) {
                                    zh8Var = (zh8) it6.next();
                                    zh8VarD = qp1Var.d(this.B, zh8Var);
                                    if (zh8VarD != null) {
                                        rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                                        fp8Var.e0().F1("events", rc8VarM1);
                                        if (z) {
                                            continue;
                                        } else {
                                            j = rc8VarM1.c;
                                            strR = zh8VarD.r();
                                            map14 = (Map) okVar7.get(strR);
                                            if (map14 == null) {
                                                ec8VarE3 = fp8Var.e0();
                                                ni8 ni8Var13 = (ni8) ((ko8) ec8VarE3).y;
                                                str9 = this.B;
                                                ec8VarE3.h1();
                                                ec8VarE3.f1();
                                                lq7.i(str9);
                                                lq7.i(strR);
                                                okVar8 = new ok();
                                                try {
                                                    Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                                    try {
                                                        try {
                                                            try {
                                                                if (Query2.moveToFirst()) {
                                                                    it5 = str9;
                                                                    Query2 = Query2;
                                                                    list = list;
                                                                    while (true) {
                                                                        try {
                                                                            try {
                                                                                lf8 lf8Var18 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                                                numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                                                list6 = (List) okVar8.get(numValueOf6);
                                                                                if (list6 == null) {
                                                                                    list = Query2;
                                                                                    arrayList4 = new ArrayList();
                                                                                    okVar8.put(numValueOf6, arrayList4);
                                                                                    r415 = list;
                                                                                } else {
                                                                                    r415 = Query2;
                                                                                    arrayList4 = list6;
                                                                                }
                                                                                arrayList4.add(lf8Var18);
                                                                                r414 = r415;
                                                                            } catch (IOException e1118) {
                                                                                r414 = Query2;
                                                                                ni8Var13.q().k1().d(yg8.o1(it5), e1118, r1219);
                                                                            }
                                                                            if (!r414.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            Query2 = r414;
                                                                            list = r414;
                                                                        } catch (SQLiteException e1119) {
                                                                            e5 = e1119;
                                                                            r413 = Query2;
                                                                            r117 = it5;
                                                                            r2 = r413;
                                                                            r116 = r117;
                                                                            r410 = r413;
                                                                            try {
                                                                                ni8Var13.q().k1().d(yg8.o1(r116), e5, r12110);
                                                                                map14 = Collections.EMPTY_MAP;
                                                                                r411 = r410;
                                                                                if (r2 != 0) {
                                                                                    r2.close();
                                                                                    r411 = r410;
                                                                                }
                                                                            } catch (Throwable th1111115) {
                                                                                th4 = th1111115;
                                                                                r12 = r2;
                                                                                if (r12 != 0) {
                                                                                    r12.close();
                                                                                }
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                    r414.close();
                                                                    map14 = okVar8;
                                                                    r411 = r414;
                                                                } else {
                                                                    ?? r4118 = Query2;
                                                                    map14 = Collections.EMPTY_MAP;
                                                                    r4118.close();
                                                                    r411 = r4118;
                                                                }
                                                            } catch (SQLiteException e11110) {
                                                                e5 = e11110;
                                                                r117 = it5;
                                                                r413 = list;
                                                                r2 = r413;
                                                                r116 = r117;
                                                                r410 = r413;
                                                                try {
                                                                    ni8Var13.q().k1().d(yg8.o1(r116), e5, r12110);
                                                                    map14 = Collections.EMPTY_MAP;
                                                                    r411 = r410;
                                                                    if (r2 != 0) {
                                                                        r2.close();
                                                                        r411 = r410;
                                                                    }
                                                                } catch (Throwable th1111116) {
                                                                    th4 = th1111116;
                                                                    r12 = r2;
                                                                    if (r12 != 0) {
                                                                        r12.close();
                                                                    }
                                                                    throw th4;
                                                                }
                                                            } catch (Throwable th1111117) {
                                                                th4 = th1111117;
                                                                r412 = list;
                                                                r12 = r412;
                                                                if (r12 != 0) {
                                                                    r12.close();
                                                                }
                                                                throw th4;
                                                            }
                                                        } catch (SQLiteException e21111110) {
                                                            e5 = e21111110;
                                                            it5 = str9;
                                                        }
                                                    } catch (Throwable th1111118) {
                                                        th4 = th1111118;
                                                        r412 = Query2;
                                                    }
                                                } catch (SQLiteException e21111111) {
                                                    e5 = e21111111;
                                                    r116 = str9;
                                                    r2 = 0;
                                                    r410 = list;
                                                } catch (Throwable th1111119) {
                                                    th4 = th1111119;
                                                    r12 = 0;
                                                }
                                                okVar7.put(strR, map14);
                                                r41 = ni8Var13;
                                                list = r411;
                                            } else {
                                                r41 = r41;
                                                list = list;
                                            }
                                            it5 = map14.keySet().iterator();
                                            while (it5.hasNext()) {
                                                num4 = (Integer) it5.next();
                                                iIntValue2 = num4.intValue();
                                                if (this.C.contains(num4)) {
                                                    ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                                                } else {
                                                    it10 = ((List) map14.get(num4)).iterator();
                                                    zA = true;
                                                    r11 = qp1Var;
                                                    while (true) {
                                                        if (it10.hasNext()) {
                                                            map15 = map14;
                                                            r41 = r11;
                                                            num5 = num4;
                                                            break;
                                                        }
                                                        lf8 lf8Var19 = (lf8) it10.next();
                                                        r49 = r11;
                                                        num5 = num4;
                                                        map15 = map14;
                                                        oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var19, 0);
                                                        Long l17 = this.E;
                                                        Long l18 = this.F;
                                                        iP = lf8Var19.p();
                                                        rr8Var = (rr8) this.D.get(num5);
                                                        if (rr8Var == null) {
                                                            z5 = false;
                                                        } else {
                                                            z5 = rr8Var.d.get(iP);
                                                        }
                                                        zA = oa8Var2.a(l17, l18, zh8VarD, j, rc8VarM1, z5);
                                                        if (zA) {
                                                            this.C.add(num5);
                                                            r41 = r49;
                                                            break;
                                                        }
                                                        l1(num5).a(oa8Var2);
                                                        num4 = num5;
                                                        map14 = map15;
                                                        r11 = r49;
                                                    }
                                                    if (!zA) {
                                                        this.C.add(num5);
                                                    }
                                                    qp1Var = r41;
                                                    map14 = map15;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (!z) {
                                return new ArrayList();
                            }
                            if (!list2.isEmpty()) {
                                okVar5 = new ok();
                                it7 = list2.iterator();
                                r19 = it6;
                                r42 = r41;
                                while (it7.hasNext()) {
                                    bj8 bj8Var7 = (bj8) it7.next();
                                    strQ = bj8Var7.q();
                                    map7 = (Map) okVar5.get(strQ);
                                    if (map7 == null) {
                                        ec8VarE2 = fp8Var.e0();
                                        r9 = (ni8) ((ko8) ec8VarE2).y;
                                        r10 = this.B;
                                        ec8VarE2.h1();
                                        ec8VarE2.f1();
                                        lq7.i(r10);
                                        lq7.i(strQ);
                                        okVar6 = new ok();
                                        try {
                                            cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                                            try {
                                                try {
                                                    try {
                                                        if (cursorQuery.moveToFirst()) {
                                                            r19 = it7;
                                                            r9 = r9;
                                                            r10 = r10;
                                                            r42 = r42;
                                                            while (true) {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            sf8 sf8Var8 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                                            numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                                            list5 = (List) okVar6.get(numValueOf5);
                                                                            if (list5 == null) {
                                                                                r42 = r9;
                                                                                arrayList3 = new ArrayList();
                                                                                okVar6.put(numValueOf5, arrayList3);
                                                                                r48 = r42;
                                                                            } else {
                                                                                r48 = r9;
                                                                                arrayList3 = list5;
                                                                            }
                                                                            arrayList3.add(sf8Var8);
                                                                            r111 = r10;
                                                                            r42 = r48;
                                                                        } catch (IOException e21111112) {
                                                                            ?? r4119 = r9;
                                                                            ?? r12111 = r10;
                                                                            r4119.q().k1().d(yg8.o1(r12111), e21111112, "Failed to merge filter");
                                                                            r111 = r12111;
                                                                            r42 = r4119;
                                                                        }
                                                                        if (!cursorQuery.moveToNext()) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        r9 = r42;
                                                                        r10 = r111;
                                                                        r42 = r42;
                                                                    } catch (SQLiteException e21111113) {
                                                                        e4 = e21111113;
                                                                        r111 = r10;
                                                                        cursor = cursorQuery;
                                                                        r113 = r111;
                                                                        r112 = r19;
                                                                        r46 = r42;
                                                                        try {
                                                                            r46.q().k1().d(yg8.o1(r113), e4, r12110);
                                                                            map12 = Collections.EMPTY_MAP;
                                                                            map13 = map12;
                                                                            r115 = r113;
                                                                            r114 = r112;
                                                                            r47 = r46;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                                map13 = map12;
                                                                                r115 = r113;
                                                                                r114 = r112;
                                                                                r47 = r46;
                                                                            }
                                                                        } catch (Throwable th11111110) {
                                                                            th3 = th11111110;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                } catch (SQLiteException e21111114) {
                                                                    e4 = e21111114;
                                                                    r42 = r9;
                                                                    r111 = r10;
                                                                    cursor = cursorQuery;
                                                                    r113 = r111;
                                                                    r112 = r19;
                                                                    r46 = r42;
                                                                    try {
                                                                        r46.q().k1().d(yg8.o1(r113), e4, r12110);
                                                                        map12 = Collections.EMPTY_MAP;
                                                                        map13 = map12;
                                                                        r115 = r113;
                                                                        r114 = r112;
                                                                        r47 = r46;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                            map13 = map12;
                                                                            r115 = r113;
                                                                            r114 = r112;
                                                                            r47 = r46;
                                                                        }
                                                                    } catch (Throwable th11111111) {
                                                                        th3 = th11111111;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                        }
                                                                        throw th3;
                                                                    }
                                                                }
                                                            }
                                                            cursorQuery.close();
                                                            map13 = okVar6;
                                                            r115 = r111;
                                                            r114 = r19;
                                                            r47 = r42;
                                                        } else {
                                                            r114 = it7;
                                                            r47 = r9;
                                                            r115 = r10;
                                                            Map map215 = Collections.EMPTY_MAP;
                                                            cursorQuery.close();
                                                            map13 = map215;
                                                        }
                                                    } catch (SQLiteException e21111115) {
                                                        e4 = e21111115;
                                                        cursor = cursorQuery;
                                                        r113 = r111;
                                                        r112 = r19;
                                                        r46 = r42;
                                                        try {
                                                            r46.q().k1().d(yg8.o1(r113), e4, r12110);
                                                            map12 = Collections.EMPTY_MAP;
                                                            map13 = map12;
                                                            r115 = r113;
                                                            r114 = r112;
                                                            r47 = r46;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                                map13 = map12;
                                                                r115 = r113;
                                                                r114 = r112;
                                                                r47 = r46;
                                                            }
                                                        } catch (Throwable th11111112) {
                                                            th3 = th11111112;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th11111113) {
                                                    th3 = th11111113;
                                                    cursor = cursorQuery;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    throw th3;
                                                }
                                            } catch (SQLiteException e21111116) {
                                                e4 = e21111116;
                                                r19 = it7;
                                            }
                                        } catch (SQLiteException e21111117) {
                                            e4 = e21111117;
                                            r112 = it7;
                                            r46 = r9;
                                            r113 = r10;
                                            cursor = null;
                                        } catch (Throwable th216) {
                                            th3 = th216;
                                            cursor = null;
                                        }
                                        okVar5.put(strQ, map13);
                                        map8 = map13;
                                        r16 = r115;
                                        r110 = r114;
                                        r43 = r47;
                                    } else {
                                        r110 = it7;
                                        map8 = map7;
                                        r16 = r111;
                                        r43 = r42;
                                    }
                                    it8 = map8.keySet().iterator();
                                    map9 = map8;
                                    np6Var = okVar5;
                                    r111 = r16;
                                    r44 = r43;
                                    while (it8.hasNext()) {
                                        num3 = (Integer) it8.next();
                                        iIntValue = num3.intValue();
                                        if (this.C.contains(num3)) {
                                            ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                                            break;
                                            break;
                                        }
                                        it9 = ((List) map9.get(num3)).iterator();
                                        zB = true;
                                        map10 = map9;
                                        np6Var2 = np6Var;
                                        r45 = r44;
                                        while (true) {
                                            if (it9.hasNext()) {
                                                sf8Var = (sf8) it9.next();
                                                map11 = map10;
                                                if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                                    a20 a20VarN7 = ni8Var.q().n1();
                                                    if (sf8Var.o()) {
                                                        numValueOf4 = Integer.valueOf(sf8Var.p());
                                                    } else {
                                                        numValueOf4 = null;
                                                    }
                                                    a20VarN7.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                                    ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                                                }
                                                if (sf8Var.o()) {
                                                }
                                                a20 a20VarL7 = ni8Var.q().l1();
                                                wg8 wg8VarO8 = yg8.o1(this.B);
                                                if (sf8Var.o()) {
                                                    numValueOf3 = Integer.valueOf(sf8Var.p());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                a20VarL7.d(wg8VarO8, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                this.C.add(num3);
                                                map9 = map11;
                                                np6Var = np6Var2;
                                                it8 = it8;
                                                r111 = map11;
                                                r44 = r45;
                                            } else {
                                                map11 = map10;
                                                np6Var2 = np6Var2;
                                                it8 = it8;
                                                r45 = r45;
                                            }
                                            if (!zB) {
                                                this.C.add(num3);
                                            }
                                            map9 = map11;
                                            np6Var = np6Var2;
                                            it8 = it8;
                                            r111 = map11;
                                            r44 = r45;
                                            l1(num3).a(oa8Var);
                                            iIntValue = i2;
                                            map10 = map11;
                                            np6Var2 = np6Var2;
                                            it8 = it8;
                                            r45 = oa8Var;
                                        }
                                    }
                                    it7 = r110;
                                    okVar5 = np6Var;
                                    r19 = r110;
                                    r42 = r44;
                                }
                            }
                            arrayList2 = new ArrayList();
                            kk<Integer> kkVar7 = (kk) this.D.keySet();
                            kkVar7.removeAll(this.C);
                            for (Integer num16 : kkVar7) {
                                int iIntValue9 = num16.intValue();
                                rr8 rr8Var9 = (rr8) this.D.get(num16);
                                lq7.l(rr8Var9);
                                oh8 oh8VarB7 = rr8Var9.b(iIntValue9);
                                arrayList2.add(oh8VarB7);
                                ec8VarE1 = fp8Var.e0();
                                ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
                                str8 = this.B;
                                ui8 ui8VarQ7 = oh8VarB7.q();
                                ec8VarE1.h1();
                                ec8VarE1.f1();
                                lq7.i(str8);
                                lq7.l(ui8VarQ7);
                                byte[] bArrA7 = ui8VarQ7.a();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str8);
                                contentValues.put(str4, num16);
                                contentValues.put("current_results", bArrA7);
                                try {
                                    try {
                                        if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                            ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                                        }
                                    } catch (SQLiteException e21111118) {
                                        e3 = e21111118;
                                        ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                                    }
                                } catch (SQLiteException e21111119) {
                                    e3 = e21111119;
                                }
                            }
                            return arrayList2;
                        }
                    } catch (SQLiteException e39) {
                        e2 = e39;
                        cursorRawQuery = null;
                    } catch (Throwable th217) {
                        th2 = th217;
                        r8 = 0;
                        if (r8 != 0) {
                            r8.close();
                        }
                        throw th2;
                    }
                    cursorRawQuery.close();
                    r0 = okVar3;
                    lq7.i(str5);
                    okVar4 = new ok();
                    if (!map2.isEmpty()) {
                        it3 = map2.keySet().iterator();
                        while (it3.hasNext()) {
                            num2 = (Integer) it3.next();
                            num2.getClass();
                            ui8Var3 = (ui8) map2.get(num2);
                            list4 = (List) r0.get(num2);
                            if (list4 != null) {
                            }
                            r18 = r0;
                            it4 = it3;
                            ni8Var2 = ni8Var4;
                            okVar4.put(num2, ui8Var3);
                            r0 = r18;
                            str11 = str11;
                            it3 = it4;
                            ni8Var4 = ni8Var2;
                        }
                    }
                    str3 = str11;
                    ni8Var = ni8Var4;
                    map3 = okVar4;
                } catch (Throwable th218) {
                    th2 = th218;
                    r8 = hashSet4;
                }
            } else {
                str3 = "audience_id";
                ni8Var = ni8Var4;
                map3 = map2;
            }
            it = hashSet4.iterator();
            map6 = map3;
            map5 = map;
            map4 = map2;
            obj5 = obj2;
            obj4 = str;
            while (it.hasNext()) {
                num = (Integer) it.next();
                num.getClass();
                ui8Var = (ui8) map6.get(num);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                okVar = new ok();
                if (ui8Var != null) {
                    while (r3.hasNext()) {
                        if (xh8Var5.o()) {
                            ui8 ui8Var110 = ui8Var;
                            Integer numValueOf17 = Integer.valueOf(xh8Var5.p());
                            if (xh8Var5.q()) {
                                lValueOf = Long.valueOf(xh8Var5.r());
                            } else {
                                lValueOf = null;
                            }
                            okVar.put(numValueOf17, lValueOf);
                            ui8Var = ui8Var110;
                        }
                    }
                }
                ui8Var2 = ui8Var;
                okVar2 = new ok();
                if (ui8Var2 != null) {
                    it2 = ui8Var2.u().iterator();
                    while (it2.hasNext()) {
                        xi8Var = (xi8) it2.next();
                        if (!xi8Var.o()) {
                        }
                    }
                }
                Map map1110 = map6;
                if (ui8Var2 != null) {
                    i = 0;
                    while (i < ui8Var2.p() * 64) {
                        if (dh8.N1((hm8) ui8Var2.o(), i)) {
                            z4 = zQ1;
                            ni8Var.q().n1().d(num, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                            bitSet2.set(i);
                            if (dh8.N1((hm8) ui8Var2.q(), i)) {
                                bitSet.set(i);
                            } else {
                                okVar.remove(Integer.valueOf(i));
                            }
                        } else {
                            z4 = zQ1;
                            okVar.remove(Integer.valueOf(i));
                        }
                        i++;
                        zQ1 = z4;
                    }
                }
                boolean z13 = zQ1;
                ui8 ui8Var111 = (ui8) map4.get(num);
                if (zQ2) {
                    while (r2.hasNext()) {
                        int iP10 = lf8Var17.p();
                        Integer num17 = num;
                        jLongValue = this.F.longValue() / 1000;
                        if (lf8Var17.x()) {
                            jLongValue = this.E.longValue() / 1000;
                        }
                        numValueOf = Integer.valueOf(iP10);
                        if (okVar.containsKey(numValueOf)) {
                            okVar.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        if (okVar2.containsKey(numValueOf)) {
                            okVar2.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        num = num17;
                    }
                }
                Map map216 = map4;
                this.D.put(num, new rr8(this, this.B, ui8Var111, bitSet, bitSet2, okVar, okVar2));
                map5 = map5;
                zQ1 = z13;
                map4 = map216;
                zQ2 = zQ2;
                obj5 = obj5;
                map6 = map1110;
                obj4 = map216;
            }
            str4 = str3;
            it6 = it;
            it5 = obj5;
            r41 = obj4;
        }
        str7 = str2;
        ?? r12112 = it5;
        ?? r12113 = obj3;
        if (!list.isEmpty()) {
            qp1Var = new qp1(this);
            okVar7 = new ok();
            it6 = list.iterator();
            while (it6.hasNext()) {
                zh8Var = (zh8) it6.next();
                zh8VarD = qp1Var.d(this.B, zh8Var);
                if (zh8VarD != null) {
                    rc8VarM1 = fp8Var.e0().M1(this.B, zh8Var, zh8VarD.r());
                    fp8Var.e0().F1("events", rc8VarM1);
                    if (z) {
                        j = rc8VarM1.c;
                        strR = zh8VarD.r();
                        map14 = (Map) okVar7.get(strR);
                        if (map14 == null) {
                            ec8VarE3 = fp8Var.e0();
                            ni8 ni8Var14 = (ni8) ((ko8) ec8VarE3).y;
                            str9 = this.B;
                            ec8VarE3.h1();
                            ec8VarE3.f1();
                            lq7.i(str9);
                            lq7.i(strR);
                            okVar8 = new ok();
                            try {
                                Query2 = ec8VarE3.V1().query("event_filters", new String[]{str4, str7}, "app_id=? AND event_name=?", new String[]{str9, strR}, null, null, null);
                                try {
                                    try {
                                        try {
                                            if (Query2.moveToFirst()) {
                                                it5 = str9;
                                                Query2 = Query2;
                                                list = list;
                                                while (true) {
                                                    try {
                                                        try {
                                                            lf8 lf8Var110 = (lf8) ((kf8) dh8.T1(lf8.A(), Query2.getBlob(1))).d();
                                                            numValueOf6 = Integer.valueOf(Query2.getInt(0));
                                                            list6 = (List) okVar8.get(numValueOf6);
                                                            if (list6 == null) {
                                                                list = Query2;
                                                                arrayList4 = new ArrayList();
                                                                okVar8.put(numValueOf6, arrayList4);
                                                                r415 = list;
                                                            } else {
                                                                r415 = Query2;
                                                                arrayList4 = list6;
                                                            }
                                                            arrayList4.add(lf8Var110);
                                                            r414 = r415;
                                                        } catch (IOException e11111) {
                                                            r414 = Query2;
                                                            ni8Var14.q().k1().d(yg8.o1(it5), e11111, r12112);
                                                        }
                                                        if (!r414.moveToNext()) {
                                                            break;
                                                            break;
                                                        }
                                                        Query2 = r414;
                                                        list = r414;
                                                    } catch (SQLiteException e11112) {
                                                        e5 = e11112;
                                                        r413 = Query2;
                                                        r117 = it5;
                                                        r2 = r413;
                                                        r116 = r117;
                                                        r410 = r413;
                                                        try {
                                                            ni8Var14.q().k1().d(yg8.o1(r116), e5, r12113);
                                                            map14 = Collections.EMPTY_MAP;
                                                            r411 = r410;
                                                            if (r2 != 0) {
                                                                r2.close();
                                                                r411 = r410;
                                                            }
                                                        } catch (Throwable th11111114) {
                                                            th4 = th11111114;
                                                            r12 = r2;
                                                            if (r12 != 0) {
                                                                r12.close();
                                                            }
                                                            throw th4;
                                                        }
                                                    }
                                                }
                                                r414.close();
                                                map14 = okVar8;
                                                r411 = r414;
                                            } else {
                                                ?? r41110 = Query2;
                                                map14 = Collections.EMPTY_MAP;
                                                r41110.close();
                                                r411 = r41110;
                                            }
                                        } catch (SQLiteException e11113) {
                                            e5 = e11113;
                                            r117 = it5;
                                            r413 = list;
                                            r2 = r413;
                                            r116 = r117;
                                            r410 = r413;
                                            try {
                                                ni8Var14.q().k1().d(yg8.o1(r116), e5, r12113);
                                                map14 = Collections.EMPTY_MAP;
                                                r411 = r410;
                                                if (r2 != 0) {
                                                    r2.close();
                                                    r411 = r410;
                                                }
                                            } catch (Throwable th11111115) {
                                                th4 = th11111115;
                                                r12 = r2;
                                                if (r12 != 0) {
                                                    r12.close();
                                                }
                                                throw th4;
                                            }
                                        } catch (Throwable th11111116) {
                                            th4 = th11111116;
                                            r412 = list;
                                            r12 = r412;
                                            if (r12 != 0) {
                                                r12.close();
                                            }
                                            throw th4;
                                        }
                                    } catch (SQLiteException e211111110) {
                                        e5 = e211111110;
                                        it5 = str9;
                                    }
                                } catch (Throwable th11111117) {
                                    th4 = th11111117;
                                    r412 = Query2;
                                }
                            } catch (SQLiteException e211111111) {
                                e5 = e211111111;
                                r116 = str9;
                                r2 = 0;
                                r410 = list;
                            } catch (Throwable th11111118) {
                                th4 = th11111118;
                                r12 = 0;
                            }
                            okVar7.put(strR, map14);
                            r41 = ni8Var14;
                            list = r411;
                        } else {
                            r41 = r41;
                            list = list;
                        }
                        it5 = map14.keySet().iterator();
                        while (it5.hasNext()) {
                            num4 = (Integer) it5.next();
                            iIntValue2 = num4.intValue();
                            if (this.C.contains(num4)) {
                                ni8Var.q().n1().c(num4, "Skipping failed audience ID");
                            } else {
                                it10 = ((List) map14.get(num4)).iterator();
                                zA = true;
                                r11 = qp1Var;
                                while (true) {
                                    if (it10.hasNext()) {
                                        map15 = map14;
                                        r41 = r11;
                                        num5 = num4;
                                        break;
                                    }
                                    lf8 lf8Var111 = (lf8) it10.next();
                                    r49 = r11;
                                    num5 = num4;
                                    map15 = map14;
                                    oa8Var2 = new oa8(this, this.B, iIntValue2, lf8Var111, 0);
                                    Long l19 = this.E;
                                    Long l110 = this.F;
                                    iP = lf8Var111.p();
                                    rr8Var = (rr8) this.D.get(num5);
                                    if (rr8Var == null) {
                                        z5 = false;
                                    } else {
                                        z5 = rr8Var.d.get(iP);
                                    }
                                    zA = oa8Var2.a(l19, l110, zh8VarD, j, rc8VarM1, z5);
                                    if (zA) {
                                        this.C.add(num5);
                                        r41 = r49;
                                        break;
                                    }
                                    l1(num5).a(oa8Var2);
                                    num4 = num5;
                                    map14 = map15;
                                    r11 = r49;
                                }
                                if (!zA) {
                                    this.C.add(num5);
                                }
                                qp1Var = r41;
                                map14 = map15;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            okVar5 = new ok();
            it7 = list2.iterator();
            r19 = it6;
            r42 = r41;
            while (it7.hasNext()) {
                bj8 bj8Var8 = (bj8) it7.next();
                strQ = bj8Var8.q();
                map7 = (Map) okVar5.get(strQ);
                if (map7 == null) {
                    ec8VarE2 = fp8Var.e0();
                    r9 = (ni8) ((ko8) ec8VarE2).y;
                    r10 = this.B;
                    ec8VarE2.h1();
                    ec8VarE2.f1();
                    lq7.i(r10);
                    lq7.i(strQ);
                    okVar6 = new ok();
                    try {
                        cursorQuery = ec8VarE2.V1().query("property_filters", new String[]{str4, str7}, "app_id=? AND property_name=?", new String[]{r10, strQ}, null, null, null);
                        try {
                            try {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        r19 = it7;
                                        r9 = r9;
                                        r10 = r10;
                                        r42 = r42;
                                        while (true) {
                                            try {
                                                try {
                                                    try {
                                                        sf8 sf8Var9 = (sf8) ((rf8) dh8.T1(sf8.w(), cursorQuery.getBlob(1))).d();
                                                        numValueOf5 = Integer.valueOf(cursorQuery.getInt(0));
                                                        list5 = (List) okVar6.get(numValueOf5);
                                                        if (list5 == null) {
                                                            r42 = r9;
                                                            arrayList3 = new ArrayList();
                                                            okVar6.put(numValueOf5, arrayList3);
                                                            r48 = r42;
                                                        } else {
                                                            r48 = r9;
                                                            arrayList3 = list5;
                                                        }
                                                        arrayList3.add(sf8Var9);
                                                        r111 = r10;
                                                        r42 = r48;
                                                    } catch (IOException e211111112) {
                                                        ?? r41111 = r9;
                                                        ?? r12114 = r10;
                                                        r41111.q().k1().d(yg8.o1(r12114), e211111112, "Failed to merge filter");
                                                        r111 = r12114;
                                                        r42 = r41111;
                                                    }
                                                    if (!cursorQuery.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    r9 = r42;
                                                    r10 = r111;
                                                    r42 = r42;
                                                } catch (SQLiteException e211111113) {
                                                    e4 = e211111113;
                                                    r111 = r10;
                                                    cursor = cursorQuery;
                                                    r113 = r111;
                                                    r112 = r19;
                                                    r46 = r42;
                                                    try {
                                                        r46.q().k1().d(yg8.o1(r113), e4, r12113);
                                                        map12 = Collections.EMPTY_MAP;
                                                        map13 = map12;
                                                        r115 = r113;
                                                        r114 = r112;
                                                        r47 = r46;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                            map13 = map12;
                                                            r115 = r113;
                                                            r114 = r112;
                                                            r47 = r46;
                                                        }
                                                    } catch (Throwable th11111119) {
                                                        th3 = th11111119;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        throw th3;
                                                    }
                                                }
                                            } catch (SQLiteException e211111114) {
                                                e4 = e211111114;
                                                r42 = r9;
                                                r111 = r10;
                                                cursor = cursorQuery;
                                                r113 = r111;
                                                r112 = r19;
                                                r46 = r42;
                                                try {
                                                    r46.q().k1().d(yg8.o1(r113), e4, r12113);
                                                    map12 = Collections.EMPTY_MAP;
                                                    map13 = map12;
                                                    r115 = r113;
                                                    r114 = r112;
                                                    r47 = r46;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                        map13 = map12;
                                                        r115 = r113;
                                                        r114 = r112;
                                                        r47 = r46;
                                                    }
                                                } catch (Throwable th111111110) {
                                                    th3 = th111111110;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    throw th3;
                                                }
                                            }
                                        }
                                        cursorQuery.close();
                                        map13 = okVar6;
                                        r115 = r111;
                                        r114 = r19;
                                        r47 = r42;
                                    } else {
                                        r114 = it7;
                                        r47 = r9;
                                        r115 = r10;
                                        Map map217 = Collections.EMPTY_MAP;
                                        cursorQuery.close();
                                        map13 = map217;
                                    }
                                } catch (SQLiteException e211111115) {
                                    e4 = e211111115;
                                    cursor = cursorQuery;
                                    r113 = r111;
                                    r112 = r19;
                                    r46 = r42;
                                    try {
                                        r46.q().k1().d(yg8.o1(r113), e4, r12113);
                                        map12 = Collections.EMPTY_MAP;
                                        map13 = map12;
                                        r115 = r113;
                                        r114 = r112;
                                        r47 = r46;
                                        if (cursor != null) {
                                            cursor.close();
                                            map13 = map12;
                                            r115 = r113;
                                            r114 = r112;
                                            r47 = r46;
                                        }
                                    } catch (Throwable th111111111) {
                                        th3 = th111111111;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th111111112) {
                                th3 = th111111112;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th3;
                            }
                        } catch (SQLiteException e211111116) {
                            e4 = e211111116;
                            r19 = it7;
                        }
                    } catch (SQLiteException e211111117) {
                        e4 = e211111117;
                        r112 = it7;
                        r46 = r9;
                        r113 = r10;
                        cursor = null;
                    } catch (Throwable th219) {
                        th3 = th219;
                        cursor = null;
                    }
                    okVar5.put(strQ, map13);
                    map8 = map13;
                    r16 = r115;
                    r110 = r114;
                    r43 = r47;
                } else {
                    r110 = it7;
                    map8 = map7;
                    r16 = r111;
                    r43 = r42;
                }
                it8 = map8.keySet().iterator();
                map9 = map8;
                np6Var = okVar5;
                r111 = r16;
                r44 = r43;
                while (it8.hasNext()) {
                    num3 = (Integer) it8.next();
                    iIntValue = num3.intValue();
                    if (this.C.contains(num3)) {
                        ni8Var.q().n1().c(num3, "Skipping failed audience ID");
                        break;
                        break;
                    }
                    it9 = ((List) map9.get(num3)).iterator();
                    zB = true;
                    map10 = map9;
                    np6Var2 = np6Var;
                    r45 = r44;
                    while (true) {
                        if (it9.hasNext()) {
                            sf8Var = (sf8) it9.next();
                            map11 = map10;
                            if (Log.isLoggable(ni8Var.q().q1(), 2)) {
                                a20 a20VarN8 = ni8Var.q().n1();
                                if (sf8Var.o()) {
                                    numValueOf4 = Integer.valueOf(sf8Var.p());
                                } else {
                                    numValueOf4 = null;
                                }
                                a20VarN8.e(num3, numValueOf4, ni8Var.h().c(sf8Var.q()), "Evaluating filter. audience, filter, property");
                                ni8Var.q().n1().c(fp8Var.i0().K1(sf8Var), "Filter definition");
                            }
                            if (sf8Var.o()) {
                            }
                            a20 a20VarL8 = ni8Var.q().l1();
                            wg8 wg8VarO9 = yg8.o1(this.B);
                            if (sf8Var.o()) {
                                numValueOf3 = Integer.valueOf(sf8Var.p());
                            } else {
                                numValueOf3 = null;
                            }
                            a20VarL8.d(wg8VarO9, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                            this.C.add(num3);
                            map9 = map11;
                            np6Var = np6Var2;
                            it8 = it8;
                            r111 = map11;
                            r44 = r45;
                        } else {
                            map11 = map10;
                            np6Var2 = np6Var2;
                            it8 = it8;
                            r45 = r45;
                        }
                        if (!zB) {
                            this.C.add(num3);
                        }
                        map9 = map11;
                        np6Var = np6Var2;
                        it8 = it8;
                        r111 = map11;
                        r44 = r45;
                        l1(num3).a(oa8Var);
                        iIntValue = i2;
                        map10 = map11;
                        np6Var2 = np6Var2;
                        it8 = it8;
                        r45 = oa8Var;
                    }
                }
                it7 = r110;
                okVar5 = np6Var;
                r19 = r110;
                r42 = r44;
            }
        }
        arrayList2 = new ArrayList();
        kk<Integer> kkVar8 = (kk) this.D.keySet();
        kkVar8.removeAll(this.C);
        while (r3.hasNext()) {
            int iIntValue10 = num16.intValue();
            rr8 rr8Var10 = (rr8) this.D.get(num16);
            lq7.l(rr8Var10);
            oh8 oh8VarB8 = rr8Var10.b(iIntValue10);
            arrayList2.add(oh8VarB8);
            ec8VarE1 = fp8Var.e0();
            ni8Var3 = (ni8) ((ko8) ec8VarE1).y;
            str8 = this.B;
            ui8 ui8VarQ8 = oh8VarB8.q();
            ec8VarE1.h1();
            ec8VarE1.f1();
            lq7.i(str8);
            lq7.l(ui8VarQ8);
            byte[] bArrA8 = ui8VarQ8.a();
            contentValues = new ContentValues();
            contentValues.put("app_id", str8);
            contentValues.put(str4, num16);
            contentValues.put("current_results", bArrA8);
            try {
                try {
                    if (ec8VarE1.V1().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                        ni8Var3.q().k1().c(yg8.o1(str8), "Failed to insert filter results (got -1). appId");
                    }
                } catch (SQLiteException e211111118) {
                    e3 = e211111118;
                    ni8Var3.q().k1().d(yg8.o1(str8), e3, "Error storing filter results. appId");
                }
            } catch (SQLiteException e211111119) {
                e3 = e211111119;
            }
        }
        return arrayList2;
    }

    public final rr8 l1(Integer num) {
        if (this.D.containsKey(num)) {
            return (rr8) this.D.get(num);
        }
        rr8 rr8Var = new rr8(this, this.B);
        this.D.put(num, rr8Var);
        return rr8Var;
    }

    public final void j1() {
    }
}
