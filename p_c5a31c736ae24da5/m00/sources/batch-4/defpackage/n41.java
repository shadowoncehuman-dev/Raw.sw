package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n41 implements lo3 {
    public final Context a;
    public final bo7 b;
    public final File c;
    public final bo0 d;
    public final zu4 e;
    public final ax5 f;
    public final nv0 g;
    public final to4 h;
    public rn7 i;
    public String j;
    public Map k;
    public Exception l;
    public boolean m;

    public n41(Context context, bo7 bo7Var, File file, bo0 bo0Var, zu4 zu4Var, ax5 ax5Var, nv0 nv0Var) {
        context.getClass();
        ax5Var.getClass();
        nv0Var.getClass();
        this.a = context;
        this.b = bo7Var;
        this.c = file;
        this.d = bo0Var;
        this.e = zu4Var;
        this.f = ax5Var;
        this.g = nv0Var;
        this.h = new to4(28);
    }

    @Override // defpackage.lo3
    public final String a() {
        return null;
    }

    @Override // defpackage.lo3
    public final String b() {
        return this.j;
    }

    @Override // defpackage.lo3
    public final rn7 c() {
        return this.i;
    }

    @Override // defpackage.lo3
    public final Map d() {
        return this.k;
    }

    @Override // defpackage.lo3
    public final boolean e() {
        return this.k == null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017 */
    public final Object f(ql qlVar, UpdatesDatabase updatesDatabase, aq1 aq1Var, JSONObject jSONObject, tt0 tt0Var) {
        k41 k41Var;
        Exception e;
        UpdatesDatabase updatesDatabase2;
        ql qlVar2;
        ql qlVar3 = qlVar;
        if (tt0Var instanceof k41) {
            k41Var = (k41) tt0Var;
            int i = k41Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                k41Var.B = i - Integer.MIN_VALUE;
            } else {
                k41Var = new k41(this, tt0Var);
            }
        } else {
            k41Var = new k41(this, tt0Var);
        }
        k41 k41Var2 = k41Var;
        Object objT = k41Var2.z;
        int i2 = k41Var2.B;
        ho7 ho7Var = ho7.C;
        ax5 ax5Var = this.f;
        File file = this.c;
        File file2 = null;
        try {
            if (i2 == 0) {
                tn2.C(objT);
                String str = qlVar3.i;
                if (str == null) {
                    str = "";
                }
                File file3 = new File(file, str);
                boolean zExists = file3.exists();
                if (!zExists && aq1Var != null) {
                    Iterator it = aq1Var.b().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            qlVar2 = null;
                            break;
                        }
                        qlVar2 = (ql) it.next();
                        String str2 = qlVar2.a;
                        if (str2 != null && str2.equals(qlVar3.a)) {
                            break;
                        }
                    }
                    if (qlVar2 != null) {
                        try {
                            to4 to4Var = this.h;
                            Context context = this.a;
                            to4Var.getClass();
                            if (Arrays.equals(to4.m(qlVar2, file3, context), qlVar3.j)) {
                                zExists = true;
                            }
                        } catch (Exception e2) {
                            ax5Var.getClass();
                            ax5Var.b("Failed to copy matching embedded asset", e2, ho7Var, null);
                        }
                    }
                }
                if (zExists) {
                    return file3;
                }
                try {
                    bo0 bo0Var = this.d;
                    rn7 rn7Var = this.i;
                    k41Var2.x = qlVar3;
                    updatesDatabase2 = updatesDatabase;
                    k41Var2.y = updatesDatabase2;
                    k41Var2.B = 1;
                    objT = bo0Var.t(qlVar3, file, jSONObject, rn7Var, null, null, null, k41Var2);
                    ov0 ov0Var = ov0.x;
                    if (objT == ov0Var) {
                        return ov0Var;
                    }
                    qlVar3 = qlVar;
                } catch (Exception e3) {
                    e = e3;
                    qlVar3 = qlVar;
                    ax5Var.getClass();
                    ax5Var.b("Failed to load asset from disk or network", e, ho7Var, null);
                    if (qlVar3.m) {
                        this.l = e;
                    }
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UpdatesDatabase updatesDatabase3 = k41Var2.y;
                qlVar3 = k41Var2.x;
                tn2.C(objT);
                updatesDatabase2 = updatesDatabase3;
            }
            a42 a42Var = (a42) objT;
            updatesDatabase2.w().g(a42Var.a);
            String str3 = a42Var.a.i;
            str3.getClass();
            File file4 = new File(file, str3);
            if (file4.exists()) {
                file2 = file4;
            }
        } catch (Exception e4) {
            e = e4;
        }
        return file2;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x021e */
    /* JADX WARN: Code duplicated, block: B:136:0x021e */
    /* JADX WARN: Code duplicated, block: B:139:0x0204 */
    /* JADX WARN: Code duplicated, block: B:73:0x0207 */
    /* JADX WARN: Code duplicated, block: B:75:0x020b */
    /* JADX WARN: Code duplicated, block: B:79:0x0216 */
    /* JADX WARN: Code duplicated, block: B:85:0x0224 */
    /* JADX WARN: Code duplicated, block: B:89:0x0245 */
    public final rn7 g(UpdatesDatabase updatesDatabase) throws Throwable {
        Throwable th;
        i66 i66Var;
        Object next;
        vn7 vn7Var;
        UUID uuid;
        rn7 rn7VarD;
        rn7 rn7VarD2;
        on7 on7VarY = updatesDatabase.y();
        bo7 bo7Var = this.b;
        String str = bo7Var.a;
        on7VarY.getClass();
        str.getClass();
        vn7 vn7Var2 = vn7.x;
        vn7 vn7Var3 = vn7.z;
        vn7 vn7Var4 = vn7.A;
        List<vn7> listT = hl0.T(new vn7[]{vn7Var2, vn7Var3, vn7Var4});
        e66 e66Var = on7VarY.a;
        bu0 bu0Var = on7VarY.c;
        StringBuilder sbM = bv0.m("SELECT * FROM updates WHERE scope_key = ? AND (successful_launch_count > 0 OR failed_launch_count < 1) AND status IN (");
        int size = listT.size();
        hl0.e(size, sbM);
        sbM.append(");");
        String string = sbM.toString();
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(size + 1, string);
        i66VarC.u(1, str);
        int i = 2;
        for (vn7 vn7Var5 : listT) {
            bu0Var.getClass();
            i66VarC.h(i, bu0.f(vn7Var5));
            i++;
        }
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            int iN = f66.n(cursorZ, "id");
            int iN2 = f66.n(cursorZ, "commit_time");
            int iN3 = f66.n(cursorZ, "runtime_version");
            int iN4 = f66.n(cursorZ, "scope_key");
            int iN5 = f66.n(cursorZ, "manifest");
            int iN6 = f66.n(cursorZ, "url");
            int iN7 = f66.n(cursorZ, "headers");
            int iN8 = f66.n(cursorZ, "launch_asset_id");
            int iN9 = f66.n(cursorZ, "status");
            i66Var = i66VarC;
            try {
                int iN10 = f66.n(cursorZ, "keep");
                vn7 vn7Var6 = vn7Var4;
                int iN11 = f66.n(cursorZ, "last_accessed");
                vn7 vn7Var7 = vn7Var3;
                int iN12 = f66.n(cursorZ, "successful_launch_count");
                int iN13 = f66.n(cursorZ, "failed_launch_count");
                ArrayList<rn7> arrayList = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    byte[] blob = cursorZ.getBlob(iN);
                    blob.getClass();
                    bu0Var.getClass();
                    UUID uuidA = bu0.a(blob);
                    Date dateE = bu0.e(cursorZ.isNull(iN2) ? null : Long.valueOf(cursorZ.getLong(iN2)));
                    if (dateE == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    String string2 = cursorZ.getString(iN3);
                    string2.getClass();
                    String string3 = cursorZ.getString(iN4);
                    string3.getClass();
                    JSONObject jSONObjectG = bu0Var.g(cursorZ.isNull(iN5) ? null : cursorZ.getString(iN5));
                    if (jSONObjectG == null) {
                        throw new IllegalStateException("Expected NON-NULL 'org.json.JSONObject', but it was NULL.");
                    }
                    rn7 rn7Var = new rn7(uuidA, dateE, string2, string3, jSONObjectG, bu0.i(cursorZ.isNull(iN6) ? null : cursorZ.getString(iN6)), bu0.h(cursorZ.isNull(iN7) ? null : cursorZ.getString(iN7)));
                    if (cursorZ.isNull(iN8)) {
                        rn7Var.h = null;
                    } else {
                        rn7Var.h = Long.valueOf(cursorZ.getLong(iN8));
                    }
                    rn7Var.i = bu0.c(cursorZ.getInt(iN9));
                    rn7Var.j = cursorZ.getInt(iN10) != 0;
                    Date dateE2 = bu0.e(cursorZ.isNull(iN11) ? null : Long.valueOf(cursorZ.getLong(iN11)));
                    if (dateE2 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    rn7Var.k = dateE2;
                    rn7Var.l = cursorZ.getInt(iN12);
                    int i2 = iN13;
                    rn7Var.m = cursorZ.getInt(i2);
                    arrayList.add(rn7Var);
                    iN13 = i2;
                    bu0Var = bu0Var;
                    iN = iN;
                }
                cursorZ.close();
                i66Var.p();
                aq1 aq1Var = pb6.k;
                Context context = this.a;
                context.getClass();
                aq1 aq1VarR = !bo7Var.h ? null : pb6.r(context, bo7Var);
                ArrayList arrayList2 = new ArrayList();
                for (rn7 rn7Var2 : arrayList) {
                    vn7 vn7Var8 = rn7Var2.i;
                    UUID uuid2 = rn7Var2.a;
                    if (vn7Var8 == vn7Var7) {
                        if (t73.d((aq1VarR == null || (rn7VarD2 = aq1VarR.d()) == null) ? null : rn7VarD2.a, uuid2)) {
                            if (bo7Var.g) {
                                vn7Var = vn7Var6;
                                if (rn7Var2.i == vn7Var) {
                                    arrayList2.add(rn7Var2);
                                } else {
                                    arrayList2.add(rn7Var2);
                                }
                                vn7Var6 = vn7Var;
                            } else {
                                if (aq1VarR != null) {
                                    uuid = null;
                                } else {
                                    uuid = null;
                                }
                                if (t73.d(uuid, uuid2)) {
                                    vn7Var = vn7Var6;
                                    if (rn7Var2.i == vn7Var) {
                                        arrayList2.add(rn7Var2);
                                    } else {
                                        arrayList2.add(rn7Var2);
                                    }
                                    vn7Var6 = vn7Var;
                                }
                            }
                        }
                    } else if (bo7Var.g) {
                        vn7Var = vn7Var6;
                        if (rn7Var2.i == vn7Var && updatesDatabase.y().d(uuid2) == null) {
                            this.f.u("Skipping launchable update with no launch asset. Debug info: ".concat(rn7Var2.a()), ho7.y, null, null);
                        } else {
                            arrayList2.add(rn7Var2);
                        }
                        vn7Var6 = vn7Var;
                    } else {
                        if (aq1VarR != null || (rn7VarD = aq1VarR.d()) == null) {
                            uuid = null;
                        } else {
                            uuid = rn7VarD.a;
                        }
                        if (t73.d(uuid, uuid2)) {
                            vn7Var = vn7Var6;
                            if (rn7Var2.i == vn7Var) {
                                arrayList2.add(rn7Var2);
                            } else {
                                arrayList2.add(rn7Var2);
                            }
                            vn7Var6 = vn7Var;
                        }
                    }
                }
                int i3 = hj7.g;
                JSONObject jSONObjectR = hj7.r(m93.MANIFEST_FILTERS, updatesDatabase, bo7Var);
                s58 s58Var = (s58) this.e.y;
                bo7 bo7Var2 = (bo7) s58Var.z;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    rn7 rn7Var3 = (rn7) obj;
                    if (((String) s58Var.y).equals(rn7Var3.c) && vv.y(rn7Var3, jSONObjectR)) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    rn7 rn7Var4 = (rn7) obj2;
                    Uri uri = rn7Var4.f;
                    Map map = rn7Var4.g;
                    if ((uri == null && map == null) || (t73.d(uri, bo7Var2.b) && t73.d(map, bo7Var2.i))) {
                        arrayList4.add(obj2);
                    }
                }
                Iterator it = arrayList4.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        Date date = ((rn7) next).b;
                        do {
                            Object next2 = it.next();
                            Date date2 = ((rn7) next2).b;
                            if (date.compareTo(date2) < 0) {
                                next = next2;
                                date = date2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                return (rn7) next;
            } catch (Throwable th2) {
                th = th2;
                cursorZ.close();
                i66Var.p();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i66Var = i66VarC;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0285 */
    /* JADX WARN: Code duplicated, block: B:103:0x0287 */
    /* JADX WARN: Code duplicated, block: B:106:0x0297 */
    /* JADX WARN: Code duplicated, block: B:107:0x0299 */
    /* JADX WARN: Code duplicated, block: B:110:0x02ad */
    /* JADX WARN: Code duplicated, block: B:113:0x02b4 */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0 */
    /* JADX WARN: Code duplicated, block: B:117:0x02c4 */
    /* JADX WARN: Code duplicated, block: B:120:0x02d3 */
    /* JADX WARN: Code duplicated, block: B:122:0x02d9 */
    /* JADX WARN: Code duplicated, block: B:125:0x02e6 */
    /* JADX WARN: Code duplicated, block: B:126:0x02e8 */
    /* JADX WARN: Code duplicated, block: B:133:0x030e */
    /* JADX WARN: Code duplicated, block: B:137:0x0338 */
    /* JADX WARN: Code duplicated, block: B:147:0x0391 */
    /* JADX WARN: Code duplicated, block: B:157:0x03bb */
    /* JADX WARN: Code duplicated, block: B:164:0x0401 */
    /* JADX WARN: Code duplicated, block: B:168:0x0412 */
    /* JADX WARN: Code duplicated, block: B:177:0x043d */
    /* JADX WARN: Code duplicated, block: B:180:0x0443 */
    /* JADX WARN: Code duplicated, block: B:205:0x0422 */
    /* JADX WARN: Code duplicated, block: B:207:0x040c */
    /* JADX WARN: Code duplicated, block: B:211:0x0347 */
    /* JADX WARN: Code duplicated, block: B:212:0x036e */
    /* JADX WARN: Code duplicated, block: B:213:0x034f */
    /* JADX WARN: Code duplicated, block: B:215:0x0332 */
    /* JADX WARN: Code duplicated, block: B:228:? */
    /* JADX WARN: Code duplicated, block: B:230:? */
    /* JADX WARN: Code duplicated, block: B:64:0x014c */
    /* JADX WARN: Code duplicated, block: B:73:0x0176 */
    /* JADX WARN: Code duplicated, block: B:79:0x021a */
    /* JADX WARN: Code duplicated, block: B:81:0x0220 */
    /* JADX WARN: Code duplicated, block: B:82:0x0222 */
    /* JADX WARN: Code duplicated, block: B:85:0x022e */
    /* JADX WARN: Code duplicated, block: B:87:0x0234 */
    /* JADX WARN: Code duplicated, block: B:8:0x0018 */
    /* JADX WARN: Code duplicated, block: B:90:0x024f */
    /* JADX WARN: Code duplicated, block: B:91:0x0251 */
    /* JADX WARN: Code duplicated, block: B:94:0x0261 */
    /* JADX WARN: Code duplicated, block: B:95:0x0263 */
    /* JADX WARN: Code duplicated, block: B:98:0x0273 */
    /* JADX WARN: Code duplicated, block: B:99:0x0275 */
    public final Object h(UpdatesDatabase updatesDatabase, tt0 tt0Var) throws Exception {
        l41 l41Var;
        UpdatesDatabase updatesDatabase2;
        n41 n41Var;
        ql qlVarD;
        JSONObject jSONObjectS;
        String strConcat;
        aq1 aq1Var;
        ov0 ov0Var;
        aq1 aq1Var2;
        UpdatesDatabase updatesDatabase3;
        List listB;
        Object next;
        String str;
        Exception exc;
        i66 i66VarC;
        bu0 bu0Var;
        Cursor cursorZ;
        Throwable th;
        i66 i66Var;
        int iN;
        int iN2;
        int iN3;
        int iN4;
        UpdatesDatabase updatesDatabase4;
        int iN5;
        int iN6;
        int iN7;
        int iN8;
        ov0 ov0Var2;
        int iN9;
        int iN10;
        ql qlVar;
        int iN11;
        int iN12;
        ArrayList arrayList;
        int iN13;
        aq1 aq1VarU;
        List<ql> listB2;
        n41 n41Var2;
        ax5 ax5Var;
        LinkedHashMap linkedHashMap;
        n41 n41Var3;
        Object objF;
        n41 n41Var4;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        String str2;
        n41 n41Var5;
        boolean z;
        String str3;
        String str4;
        String strG;
        String string;
        String string2;
        ql qlVar2;
        String string3;
        String string4;
        String string5;
        String string6;
        Long lValueOf;
        int i;
        boolean z2;
        ql qlVar3;
        File file;
        if (tt0Var instanceof l41) {
            l41Var = (l41) tt0Var;
            int i2 = l41Var.G;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l41Var.G = i2 - Integer.MIN_VALUE;
            } else {
                l41Var = new l41(this, tt0Var);
            }
        } else {
            l41Var = new l41(this, tt0Var);
        }
        l41 l41Var2 = l41Var;
        Object obj = l41Var2.E;
        int i3 = l41Var2.G;
        bo7 bo7Var = this.b;
        Context context = this.a;
        ov0 ov0Var3 = ov0.x;
        if (i3 != 0) {
            if (i3 == 1) {
                n41 n41Var6 = (n41) l41Var2.y;
                UpdatesDatabase updatesDatabase5 = l41Var2.x;
                tn2.C(obj);
                n41Var = n41Var6;
                updatesDatabase2 = updatesDatabase5;
            } else if (i3 == 2) {
                JSONObject jSONObject = l41Var2.A;
                aq1 aq1Var3 = l41Var2.z;
                ql qlVar4 = (ql) l41Var2.y;
                UpdatesDatabase updatesDatabase6 = l41Var2.x;
                tn2.C(obj);
                qlVarD = qlVar4;
                ov0Var = ov0Var3;
                aq1Var2 = aq1Var3;
                updatesDatabase3 = updatesDatabase6;
                l41Var = l41Var2;
                jSONObjectS = jSONObject;
                if (obj != null) {
                    exc = this.l;
                    if (exc != null) {
                        throw exc;
                    }
                    throw new Exception("Launch asset file was null after download attempt");
                }
                this.j = obj.toString();
                nl nlVarW = updatesDatabase3.w();
                rn7 rn7Var = this.i;
                rn7Var.getClass();
                UUID uuid = rn7Var.a;
                nlVarW.getClass();
                TreeMap treeMap = i66.F;
                i66VarC = j93.c(1, "SELECT assets.* FROM assets INNER JOIN updates_assets ON updates_assets.asset_id = assets.id INNER JOIN updates ON updates_assets.update_id = updates.id WHERE updates.id = ?;");
                bu0Var = nlVarW.c;
                bu0Var.getClass();
                i66VarC.X(bu0.j(uuid), 1);
                e66 e66Var = nlVarW.a;
                e66Var.b();
                cursorZ = g07.z(e66Var, i66VarC);
                try {
                    iN = f66.n(cursorZ, "key");
                    iN2 = f66.n(cursorZ, "type");
                    iN3 = f66.n(cursorZ, "id");
                    iN4 = f66.n(cursorZ, "url");
                    updatesDatabase4 = updatesDatabase3;
                    iN5 = f66.n(cursorZ, "headers");
                    aq1 aq1Var4 = aq1Var2;
                    iN6 = f66.n(cursorZ, "extra_request_headers");
                    JSONObject jSONObject2 = jSONObjectS;
                    iN7 = f66.n(cursorZ, "metadata");
                    i66Var = i66VarC;
                    try {
                        iN8 = f66.n(cursorZ, "download_time");
                        ov0Var2 = ov0Var;
                        iN9 = f66.n(cursorZ, "relative_path");
                        l41 l41Var3 = l41Var;
                        iN10 = f66.n(cursorZ, "hash");
                        qlVar = qlVarD;
                        iN11 = f66.n(cursorZ, "hash_type");
                        iN12 = f66.n(cursorZ, "expected_hash");
                        iN13 = f66.n(cursorZ, "marked_for_deletion");
                        arrayList = new ArrayList(cursorZ.getCount());
                        while (cursorZ.moveToNext()) {
                            if (cursorZ.isNull(iN)) {
                                string = null;
                            } else {
                                string = cursorZ.getString(iN);
                            }
                            if (cursorZ.isNull(iN2)) {
                                string2 = null;
                            } else {
                                string2 = cursorZ.getString(iN2);
                            }
                            int i4 = iN2;
                            qlVar2 = new ql(string, string2);
                            ArrayList arrayList2 = arrayList;
                            qlVar2.c = cursorZ.getLong(iN3);
                            if (cursorZ.isNull(iN4)) {
                                string3 = null;
                            } else {
                                string3 = cursorZ.getString(iN4);
                            }
                            qlVar2.d = bu0.i(string3);
                            if (cursorZ.isNull(iN5)) {
                                string4 = null;
                            } else {
                                string4 = cursorZ.getString(iN5);
                            }
                            qlVar2.e = bu0Var.g(string4);
                            if (cursorZ.isNull(iN6)) {
                                string5 = null;
                            } else {
                                string5 = cursorZ.getString(iN6);
                            }
                            qlVar2.f = bu0Var.g(string5);
                            if (cursorZ.isNull(iN7)) {
                                string6 = null;
                            } else {
                                string6 = cursorZ.getString(iN7);
                            }
                            qlVar2.g = bu0Var.g(string6);
                            if (cursorZ.isNull(iN8)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(cursorZ.getLong(iN8));
                            }
                            qlVar2.h = bu0.e(lValueOf);
                            if (cursorZ.isNull(iN9)) {
                                qlVar2.i = null;
                            } else {
                                qlVar2.i = cursorZ.getString(iN9);
                            }
                            if (cursorZ.isNull(iN10)) {
                                qlVar2.j = null;
                            } else {
                                qlVar2.j = cursorZ.getBlob(iN10);
                            }
                            cursorZ.getInt(iN11);
                            if (cursorZ.isNull(iN12)) {
                                qlVar2.k = null;
                            } else {
                                qlVar2.k = cursorZ.getString(iN12);
                            }
                            i = iN13;
                            if (cursorZ.getInt(i) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            qlVar2.l = z2;
                            arrayList2.add(qlVar2);
                            arrayList = arrayList2;
                            iN13 = i;
                            iN2 = i4;
                            iN = iN;
                        }
                        ArrayList<ql> arrayList3 = arrayList;
                        cursorZ.close();
                        i66Var.p();
                        aq1VarU = pb6.u(context, bo7Var);
                        if (aq1VarU != null || (listB2 = aq1VarU.b()) == null) {
                            listB2 = dr1.x;
                        }
                        String str5 = "embeddedAssetFileMap: embeddedAssets count = " + listB2.size();
                        n41Var2 = this;
                        ax5Var = n41Var2.f;
                        ax5.d(ax5Var, str5);
                        linkedHashMap = new LinkedHashMap();
                        for (ql qlVar5 : listB2) {
                            z = qlVar5.m;
                            str3 = qlVar5.b;
                            str4 = qlVar5.a;
                            if (!z) {
                                strG = vj8.g(qlVar5);
                                if (strG != null) {
                                    qlVar5.i = strG;
                                    linkedHashMap.put(qlVar5, strG);
                                    Object obj2 = linkedHashMap.get(qlVar5);
                                    StringBuilder sbO = dr0.o("embeddedAssetFileMap: ", str4, ",", str3, " => ");
                                    sbO.append(obj2);
                                    ax5Var.c(sbO.toString(), ho7.y, null, null);
                                } else {
                                    ax5Var.b(pa3.l("embeddedAssetFileMap: no file for ", str4, ",", str3), new Exception("Missing embedded asset"), ho7.C, null);
                                }
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (ql qlVar6 : arrayList3) {
                            if (qlVar6.c != qlVar.c && (str2 = qlVar6.i) != null) {
                                if (!u17.h0(str2, "file:///android_res/", false) || u17.h0(str2, "file:///android_asset/", false)) {
                                    n41Var5 = n41Var2;
                                    UpdatesDatabase updatesDatabase7 = updatesDatabase4;
                                    linkedHashMap.put(qlVar6, str2);
                                    updatesDatabase4 = updatesDatabase7;
                                } else {
                                    n41Var5 = n41Var2;
                                    arrayList4.add(qj8.b(n41Var5.g, new m41(n41Var5, qlVar6, updatesDatabase4, aq1Var4, jSONObject2, null)));
                                }
                                n41Var2 = n41Var5;
                            }
                        }
                        n41Var3 = n41Var2;
                        l41Var3.x = null;
                        l41Var3.y = null;
                        l41Var3.z = null;
                        l41Var3.A = null;
                        l41Var3.B = linkedHashMap;
                        l41Var3.C = linkedHashMap;
                        l41Var3.D = n41Var3;
                        l41Var3.G = 3;
                        objF = zj4.f(arrayList4, l41Var3);
                        if (objF == ov0Var2) {
                            return ov0Var2;
                        }
                        obj = objF;
                        n41Var4 = n41Var3;
                        linkedHashMap2 = linkedHashMap;
                        linkedHashMap3 = linkedHashMap2;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorZ.close();
                        i66Var.p();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i66Var = i66VarC;
                }
            } else {
                if (i3 != 3) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n41Var4 = l41Var2.D;
                linkedHashMap2 = l41Var2.C;
                linkedHashMap3 = l41Var2.B;
                tn2.C(obj);
            }
            for (Pair pair : (Iterable) obj) {
                qlVar3 = (ql) pair.x;
                file = (File) pair.y;
                if (file != null) {
                    linkedHashMap2.put(qlVar3, Uri.fromFile(file).toString());
                }
            }
            n41Var4.k = linkedHashMap3;
            return Unit.INSTANCE;
        }
        tn2.C(obj);
        if (this.m) {
            p70.g("DatabaseLauncher has already started. Create a new instance in order to launch a new version.");
            return null;
        }
        this.m = true;
        l41Var2.x = updatesDatabase;
        l41Var2.y = this;
        l41Var2.G = 1;
        rn7 rn7VarG = g(updatesDatabase);
        if (rn7VarG == ov0Var3) {
            return ov0Var3;
        }
        updatesDatabase2 = updatesDatabase;
        obj = rn7VarG;
        n41Var = this;
        n41Var.i = (rn7) obj;
        if (this.i == null) {
            throw new Exception("No launchable update was found. If this is a generic app, ensure expo-updates is configured correctly.");
        }
        on7 on7VarY = updatesDatabase2.y();
        rn7 rn7Var2 = this.i;
        rn7Var2.getClass();
        on7VarY.getClass();
        Date date = new Date();
        rn7Var2.k = date;
        UUID uuid2 = rn7Var2.a;
        e66 e66Var2 = on7VarY.a;
        e66Var2.b();
        ml mlVar = on7VarY.i;
        aj2 aj2VarA = mlVar.a();
        on7VarY.c.getClass();
        Long lB = bu0.b(date);
        if (lB == null) {
            aj2VarA.k(1);
        } else {
            aj2VarA.h(1, lB.longValue());
        }
        aj2VarA.X(bu0.j(uuid2), 2);
        try {
            e66Var2.c();
            try {
                aj2VarA.i();
                e66Var2.u();
                e66Var2.h();
                mlVar.d(aj2VarA);
                rn7 rn7Var3 = this.i;
                rn7Var3.getClass();
                if (rn7Var3.i == vn7.A) {
                    return Unit.INSTANCE;
                }
                on7 on7VarY2 = updatesDatabase2.y();
                rn7 rn7Var4 = this.i;
                rn7Var4.getClass();
                qlVarD = on7VarY2.d(rn7Var4.a);
                if (qlVarD == null) {
                    rn7 rn7Var5 = this.i;
                    rn7Var5.getClass();
                    throw new Exception("Launch asset not found for update. The update row has no launch asset; an interrupted registration in an older version of expo-updates can leave an update in this state, and it is replaced once a newer update is downloaded. Debug info: ".concat(rn7Var5.a()));
                }
                if (qlVarD.i == null) {
                    rn7 rn7Var6 = this.i;
                    rn7Var6.getClass();
                    throw new Exception("Launch asset relative path should not be null. Debug info: ".concat(rn7Var6.a()));
                }
                aq1 aq1VarU2 = pb6.u(context, bo7Var);
                jSONObjectS = ml6.s(this.i, aq1VarU2 != null ? aq1VarU2.d() : null, null);
                if (aq1VarU2 == null || (listB = aq1VarU2.b()) == null) {
                    strConcat = null;
                } else {
                    Iterator it = listB.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!t73.d(((ql) next).a, qlVarD.a));
                    ql qlVar7 = (ql) next;
                    if (qlVar7 == null || (str = qlVar7.n) == null) {
                        strConcat = null;
                    } else {
                        strConcat = "assets://".concat(str);
                    }
                }
                if (strConcat == null) {
                    l41Var2.x = updatesDatabase2;
                    l41Var2.y = qlVarD;
                    l41Var2.z = aq1VarU2;
                    l41Var2.A = jSONObjectS;
                    l41Var2.G = 2;
                    aq1Var = aq1VarU2;
                    Object objF2 = f(qlVarD, updatesDatabase2, aq1Var, jSONObjectS, l41Var2);
                    ov0Var = ov0Var3;
                    if (objF2 == ov0Var) {
                        return ov0Var;
                    }
                    obj = objF2;
                } else {
                    aq1Var = aq1VarU2;
                    ov0Var = ov0Var3;
                    obj = strConcat;
                }
                aq1Var2 = aq1Var;
                updatesDatabase3 = updatesDatabase2;
                if (obj != null) {
                    exc = this.l;
                    if (exc != null) {
                        throw exc;
                    }
                    throw new Exception("Launch asset file was null after download attempt");
                }
                this.j = obj.toString();
                nl nlVarW2 = updatesDatabase3.w();
                rn7 rn7Var7 = this.i;
                rn7Var7.getClass();
                UUID uuid3 = rn7Var7.a;
                nlVarW2.getClass();
                TreeMap treeMap2 = i66.F;
                i66VarC = j93.c(1, "SELECT assets.* FROM assets INNER JOIN updates_assets ON updates_assets.asset_id = assets.id INNER JOIN updates ON updates_assets.update_id = updates.id WHERE updates.id = ?;");
                bu0Var = nlVarW2.c;
                bu0Var.getClass();
                i66VarC.X(bu0.j(uuid3), 1);
                e66 e66Var3 = nlVarW2.a;
                e66Var3.b();
                cursorZ = g07.z(e66Var3, i66VarC);
                try {
                    iN = f66.n(cursorZ, "key");
                    iN2 = f66.n(cursorZ, "type");
                    iN3 = f66.n(cursorZ, "id");
                    iN4 = f66.n(cursorZ, "url");
                    updatesDatabase4 = updatesDatabase3;
                    iN5 = f66.n(cursorZ, "headers");
                    aq1 aq1Var5 = aq1Var2;
                    iN6 = f66.n(cursorZ, "extra_request_headers");
                    JSONObject jSONObject3 = jSONObjectS;
                    iN7 = f66.n(cursorZ, "metadata");
                    i66Var = i66VarC;
                    try {
                        iN8 = f66.n(cursorZ, "download_time");
                        ov0Var2 = ov0Var;
                        iN9 = f66.n(cursorZ, "relative_path");
                        l41 l41Var4 = l41Var;
                        iN10 = f66.n(cursorZ, "hash");
                        qlVar = qlVarD;
                        iN11 = f66.n(cursorZ, "hash_type");
                        iN12 = f66.n(cursorZ, "expected_hash");
                        iN13 = f66.n(cursorZ, "marked_for_deletion");
                        arrayList = new ArrayList(cursorZ.getCount());
                        while (cursorZ.moveToNext()) {
                            if (cursorZ.isNull(iN)) {
                                string = null;
                            } else {
                                string = cursorZ.getString(iN);
                            }
                            if (cursorZ.isNull(iN2)) {
                                string2 = null;
                            } else {
                                string2 = cursorZ.getString(iN2);
                            }
                            int i5 = iN2;
                            qlVar2 = new ql(string, string2);
                            ArrayList arrayList5 = arrayList;
                            qlVar2.c = cursorZ.getLong(iN3);
                            if (cursorZ.isNull(iN4)) {
                                string3 = null;
                            } else {
                                string3 = cursorZ.getString(iN4);
                            }
                            qlVar2.d = bu0.i(string3);
                            if (cursorZ.isNull(iN5)) {
                                string4 = null;
                            } else {
                                string4 = cursorZ.getString(iN5);
                            }
                            qlVar2.e = bu0Var.g(string4);
                            if (cursorZ.isNull(iN6)) {
                                string5 = null;
                            } else {
                                string5 = cursorZ.getString(iN6);
                            }
                            qlVar2.f = bu0Var.g(string5);
                            if (cursorZ.isNull(iN7)) {
                                string6 = null;
                            } else {
                                string6 = cursorZ.getString(iN7);
                            }
                            qlVar2.g = bu0Var.g(string6);
                            if (cursorZ.isNull(iN8)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(cursorZ.getLong(iN8));
                            }
                            qlVar2.h = bu0.e(lValueOf);
                            if (cursorZ.isNull(iN9)) {
                                qlVar2.i = null;
                            } else {
                                qlVar2.i = cursorZ.getString(iN9);
                            }
                            if (cursorZ.isNull(iN10)) {
                                qlVar2.j = null;
                            } else {
                                qlVar2.j = cursorZ.getBlob(iN10);
                            }
                            cursorZ.getInt(iN11);
                            if (cursorZ.isNull(iN12)) {
                                qlVar2.k = null;
                            } else {
                                qlVar2.k = cursorZ.getString(iN12);
                            }
                            i = iN13;
                            if (cursorZ.getInt(i) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            qlVar2.l = z2;
                            arrayList5.add(qlVar2);
                            arrayList = arrayList5;
                            iN13 = i;
                            iN2 = i5;
                            iN = iN;
                        }
                        ArrayList<ql> arrayList6 = arrayList;
                        cursorZ.close();
                        i66Var.p();
                        aq1VarU = pb6.u(context, bo7Var);
                        if (aq1VarU != null) {
                            listB2 = dr1.x;
                        } else {
                            listB2 = dr1.x;
                        }
                        String str6 = "embeddedAssetFileMap: embeddedAssets count = " + listB2.size();
                        n41Var2 = this;
                        ax5Var = n41Var2.f;
                        ax5.d(ax5Var, str6);
                        linkedHashMap = new LinkedHashMap();
                        while (r0.hasNext()) {
                            z = qlVar5.m;
                            str3 = qlVar5.b;
                            str4 = qlVar5.a;
                            if (!z) {
                                strG = vj8.g(qlVar5);
                                if (strG != null) {
                                    qlVar5.i = strG;
                                    linkedHashMap.put(qlVar5, strG);
                                    Object obj3 = linkedHashMap.get(qlVar5);
                                    StringBuilder sbO2 = dr0.o("embeddedAssetFileMap: ", str4, ",", str3, " => ");
                                    sbO2.append(obj3);
                                    ax5Var.c(sbO2.toString(), ho7.y, null, null);
                                } else {
                                    ax5Var.b(pa3.l("embeddedAssetFileMap: no file for ", str4, ",", str3), new Exception("Missing embedded asset"), ho7.C, null);
                                }
                            }
                        }
                        ArrayList arrayList7 = new ArrayList();
                        while (r9.hasNext()) {
                            if (qlVar6.c != qlVar.c) {
                                if (u17.h0(str2, "file:///android_res/", false)) {
                                    n41Var5 = n41Var2;
                                    UpdatesDatabase updatesDatabase8 = updatesDatabase4;
                                    linkedHashMap.put(qlVar6, str2);
                                    updatesDatabase4 = updatesDatabase8;
                                } else {
                                    n41Var5 = n41Var2;
                                    UpdatesDatabase updatesDatabase9 = updatesDatabase4;
                                    linkedHashMap.put(qlVar6, str2);
                                    updatesDatabase4 = updatesDatabase9;
                                }
                                n41Var2 = n41Var5;
                            }
                        }
                        n41Var3 = n41Var2;
                        l41Var4.x = null;
                        l41Var4.y = null;
                        l41Var4.z = null;
                        l41Var4.A = null;
                        l41Var4.B = linkedHashMap;
                        l41Var4.C = linkedHashMap;
                        l41Var4.D = n41Var3;
                        l41Var4.G = 3;
                        objF = zj4.f(arrayList7, l41Var4);
                        if (objF == ov0Var2) {
                            return ov0Var2;
                        }
                        obj = objF;
                        n41Var4 = n41Var3;
                        linkedHashMap2 = linkedHashMap;
                        linkedHashMap3 = linkedHashMap2;
                        while (r1.hasNext()) {
                            qlVar3 = (ql) pair.x;
                            file = (File) pair.y;
                            if (file != null) {
                                linkedHashMap2.put(qlVar3, Uri.fromFile(file).toString());
                            }
                        }
                        n41Var4.k = linkedHashMap3;
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        cursorZ.close();
                        i66Var.p();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i66Var = i66VarC;
                }
            } catch (Throwable th6) {
                e66Var2.h();
                throw th6;
            }
        } catch (Throwable th7) {
            mlVar.d(aj2VarA);
            throw th7;
        }
    }
}
