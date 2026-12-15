package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.util.Pools;
import com.facebook.animated.gif.GifImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.Inflater;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fk6 implements ra0, mn3, ka0, v27, lh0, fp2 {
    public static fk6 B;
    public static final String[] C = {"id", "key", "metadata"};
    public Object A;
    public Object x;
    public Object y;
    public Object z;

    public fk6(int i) {
        switch (i) {
            case 3:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new b7(0));
                this.y = new HashMap();
                this.z = new ReferenceQueue();
                this.x = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new c7(0, this));
                break;
            case 6:
                Random random = new Random();
                this.z = new HashMap();
                this.A = random;
                this.x = new HashMap();
                this.y = new HashMap();
                break;
            case 11:
                this.x = new Pools.SimplePool(10);
                this.y = new np6(0);
                this.z = new ArrayList();
                this.A = new HashSet();
                break;
            case 13:
                this.x = new ArrayList();
                this.y = new HashMap();
                this.z = new HashMap();
                break;
            case 16:
                this.x = new y05();
                this.y = new y05();
                this.z = new k35();
                break;
            case 22:
                this.x = new ok(0);
                this.y = new SparseArray();
                this.z = new ky3();
                this.A = new ok(0);
                break;
            default:
                this.x = null;
                this.y = null;
                this.z = null;
                this.A = new ArrayDeque();
                break;
        }
    }

    public static synchronized fk6 D() {
        try {
            if (B == null) {
                B = new fk6(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return B;
    }

    public static void Q(long j, HashMap map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    public ArrayList A() {
        ArrayList arrayList = new ArrayList();
        for (ug2 ug2Var : ((HashMap) this.y).values()) {
            if (ug2Var != null) {
                arrayList.add(ug2Var);
            }
        }
        return arrayList;
    }

    public ArrayList B() {
        ArrayList arrayList = new ArrayList();
        for (ug2 ug2Var : ((HashMap) this.y).values()) {
            if (ug2Var != null) {
                arrayList.add(ug2Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List C() {
        ArrayList arrayList;
        if (((ArrayList) this.x).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.x)) {
            arrayList = new ArrayList((ArrayList) this.x);
        }
        return arrayList;
    }

    public tx7 E(nh3 nh3Var, String str) {
        tx7 tx7Var;
        tx7 tx7VarA;
        synchronized (((ph4) this.A)) {
            try {
                yx7 yx7Var = (yx7) this.x;
                yx7Var.getClass();
                tx7Var = (tx7) yx7Var.a.get(str);
                if (nh3Var.m(tx7Var)) {
                    wx7 wx7Var = (wx7) this.y;
                    if (wx7Var instanceof gd6) {
                        gd6 gd6Var = (gd6) wx7Var;
                        tx7Var.getClass();
                        ir3 ir3Var = gd6Var.d;
                        if (ir3Var != null) {
                            d74 d74Var = gd6Var.e;
                            d74Var.getClass();
                            sn2.e(tx7Var, d74Var, ir3Var);
                        }
                    }
                    tx7Var.getClass();
                } else {
                    ei4 ei4Var = new ei4((cx0) this.z);
                    ((cx0) ei4Var).a.put(hl0.g, str);
                    wx7 wx7Var2 = (wx7) this.y;
                    wx7Var2.getClass();
                    try {
                        tx7VarA = wx7Var2.c(nh3Var, ei4Var);
                    } catch (AbstractMethodError unused) {
                        try {
                            tx7VarA = wx7Var2.b(yh7.q(nh3Var), ei4Var);
                        } catch (AbstractMethodError unused2) {
                            tx7VarA = wx7Var2.a(yh7.q(nh3Var));
                        }
                    }
                    tx7Var = tx7VarA;
                    yx7 yx7Var2 = (yx7) this.x;
                    yx7Var2.getClass();
                    tx7Var.getClass();
                    tx7 tx7Var2 = (tx7) yx7Var2.a.put(str, tx7Var);
                    if (tx7Var2 != null) {
                        tx7Var2.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tx7Var;
    }

    public boolean F(Context context) {
        if (((Boolean) this.z) == null) {
            this.z = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.y).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.z).booleanValue();
    }

    public boolean G(Context context) {
        if (((Boolean) this.y) == null) {
            this.y = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.y).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.y).booleanValue();
    }

    public void H(SQLiteDatabase sQLiteDatabase) throws j41 {
        String str = (String) this.x;
        str.getClass();
        ft7.b(sQLiteDatabase, 1, str);
        String str2 = (String) this.A;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + ((String) this.A) + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }

    public void I(ug2 ug2Var) {
        uf2 uf2Var = ug2Var.c;
        String str = uf2Var.B;
        HashMap map = (HashMap) this.y;
        if (map.get(str) != null) {
            return;
        }
        map.put(uf2Var.B, ug2Var);
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + uf2Var);
        }
    }

    public void J(Object obj) {
        ArrayList arrayList = (ArrayList) this.x;
        sa6 sa6Var = (sa6) this.y;
        vi4 vi4Var = (vi4) this.z;
        Object objO = to4.o((of4) sa6Var.A, obj);
        if (objO == null) {
            objO = new bu1("Unsupported annotation argument: " + vi4Var);
        }
        arrayList.add(objO);
    }

    public void K(ug2 ug2Var) {
        HashMap map = (HashMap) this.y;
        uf2 uf2Var = ug2Var.c;
        if (uf2Var.Z) {
            ((og2) this.A).f(uf2Var);
        }
        if (map.get(uf2Var.B) == ug2Var && ((ug2) map.put(uf2Var.B, null)) != null && kg2.L(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + uf2Var);
        }
    }

    public boolean L(lr7 lr7Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.x).onActionItemClicked(z(lr7Var), new qb4((Context) this.y, (s37) menuItem));
    }

    public boolean M(lr7 lr7Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.x;
        n37 n37VarZ = z(lr7Var);
        np6 np6Var = (np6) this.A;
        Menu cc4Var = (Menu) np6Var.get(menu);
        if (cc4Var == null) {
            cc4Var = new cc4((Context) this.y, (jb4) menu);
            np6Var.put(menu, cc4Var);
        }
        return callback.onCreateActionMode(n37VarZ, cc4Var);
    }

    public void N(uh0 uh0Var, vi4 vi4Var) {
        ((ArrayList) this.x).add(new zs1(uh0Var, vi4Var));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x009e */
    public Pair O(float f, float f2, float f3, float f4, ml5 ml5Var) {
        Float fValueOf = Float.valueOf(0.0f);
        Pair[] pairArr = {new Pair(fValueOf, fValueOf), new Pair(Float.valueOf(f3), fValueOf), new Pair(Float.valueOf(f3), Float.valueOf(f4)), new Pair(fValueOf, Float.valueOf(f4))};
        int i = 0;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(f - ((Number) pairArr[0].x).floatValue(), 2.0d)) + ((float) Math.pow(f2 - ((Number) pairArr[0].y).floatValue(), 2.0d)));
        boolean z = ml5Var == ml5.B;
        for (int i2 = 1; i2 < 4; i2++) {
            float fSqrt2 = (float) Math.sqrt(((float) Math.pow(f - ((Number) pairArr[i2].x).floatValue(), 2.0d)) + ((float) Math.pow(f2 - ((Number) pairArr[i2].y).floatValue(), 2.0d)));
            if (z) {
                if (fSqrt2 < fSqrt) {
                    i = i2;
                    fSqrt = fSqrt2;
                }
            } else if (fSqrt2 > fSqrt) {
                i = i2;
                fSqrt = fSqrt2;
            }
        }
        if (((nl5) this.x) == nl5.y) {
            return new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt));
        }
        Pair pairP = P(f, f2, f3, f4, z ? ml5.z : ml5.A);
        float fFloatValue = ((Number) pairArr[i].x).floatValue() - f;
        float fFloatValue2 = ((Number) pairArr[i].y).floatValue() - f2;
        float fFloatValue3 = ((Number) pairP.x).floatValue() / ((Number) pairP.y).floatValue();
        if (fFloatValue3 == 0.0f || Math.abs(fFloatValue3) > Float.MAX_VALUE) {
            return new Pair(fValueOf, fValueOf);
        }
        float fSqrt3 = (float) Math.sqrt((fFloatValue2 * fFloatValue2 * fFloatValue3 * fFloatValue3) + (fFloatValue * fFloatValue));
        return new Pair(Float.valueOf(fSqrt3), Float.valueOf(fSqrt3 / fFloatValue3));
    }

    public Pair P(float f, float f2, float f3, float f4, ml5 ml5Var) {
        float fMax;
        float fMax2;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        ml5 ml5Var2 = ml5.z;
        if (ml5Var == ml5Var2) {
            fMax = Math.min(f, f5);
            fMax2 = Math.min(f2, f6);
        } else {
            fMax = Math.max(f, f5);
            fMax2 = Math.max(f2, f6);
        }
        if (((nl5) this.x) != nl5.y) {
            return new Pair(Float.valueOf(fMax), Float.valueOf(fMax2));
        }
        float fMin = ml5Var == ml5Var2 ? Math.min(fMax, fMax2) : Math.max(fMax, fMax2);
        return new Pair(Float.valueOf(fMin), Float.valueOf(fMin));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [fk6] */
    /* JADX WARN: Type inference failed for: r7v0, types: [fk6] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [li4] */
    /* JADX WARN: Type inference failed for: r7v4, types: [fk6] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [li4] */
    public Object R(tt0 tt0Var) throws Throwable {
        o76 o76Var;
        Throwable th;
        li4 li4Var;
        ?? r7;
        ?? r0;
        if (tt0Var instanceof o76) {
            o76Var = (o76) tt0Var;
            int i = o76Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                o76Var.B = i - Integer.MIN_VALUE;
            } else {
                o76Var = new o76(this, tt0Var);
            }
        } else {
            o76Var = new o76(this, tt0Var);
        }
        Object obj = o76Var.z;
        int i2 = o76Var.B;
        ov0 ov0Var = ov0.x;
        try {
            try {
                if (i2 == 0) {
                    tn2.C(obj);
                    if (((zm0) this.y).L()) {
                        return Unit.INSTANCE;
                    }
                    ni4 ni4Var = (ni4) this.x;
                    o76Var.x = this;
                    o76Var.y = ni4Var;
                    o76Var.B = 1;
                    Object objE = ni4Var.e(o76Var);
                    this = this;
                    li4Var = ni4Var;
                    if (objE != ov0Var) {
                    }
                    return ov0Var;
                }
                if (i2 == 1) {
                    li4 li4Var2 = o76Var.y;
                    fk6 fk6Var = o76Var.x;
                    tn2.C(obj);
                    li4Var = li4Var2;
                    r7 = fk6Var;
                } else {
                    if (i2 != 2) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    li4 li4Var3 = o76Var.y;
                    fk6 fk6Var2 = o76Var.x;
                    tn2.C(obj);
                    r0 = fk6Var2;
                    this = li4Var3;
                }
                zm0 zm0Var = (zm0) r0.y;
                Unit unit = Unit.INSTANCE;
                zm0Var.N(unit);
                this.i(null);
                return unit;
                if (((zm0) r7.y).L()) {
                    Unit unit2 = Unit.INSTANCE;
                    li4Var.i(null);
                    return unit2;
                }
                o76Var.x = r7;
                o76Var.y = li4Var;
                o76Var.B = 2;
                if (r7.v(o76Var) != ov0Var) {
                    r0 = r7;
                    this = li4Var;
                    zm0 zm0Var2 = (zm0) r0.y;
                    Unit unit3 = Unit.INSTANCE;
                    zm0Var2.N(unit3);
                    this.i(null);
                    return unit3;
                }
                return ov0Var;
            } catch (Throwable th2) {
                li4 li4Var4 = li4Var;
                th = th2;
                this = li4Var4;
                this.i(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public bz S(List list) {
        bz bzVar;
        HashMap map = (HashMap) this.z;
        ArrayList arrayListR = r(list);
        if (arrayListR.size() < 2) {
            return (bz) sn2.l(null, arrayListR);
        }
        Collections.sort(arrayListR, new uy(1));
        ArrayList arrayList = new ArrayList();
        int i = ((bz) arrayListR.get(0)).c;
        for (int i2 = 0; i2 < arrayListR.size(); i2++) {
            bz bzVar2 = (bz) arrayListR.get(i2);
            if (i != bzVar2.c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (bz) arrayListR.get(0);
            }
            arrayList.add(new android.util.Pair(bzVar2.b, Integer.valueOf(bzVar2.d)));
        }
        bz bzVar3 = (bz) map.get(arrayList);
        if (bzVar3 != null) {
            return bzVar3;
        }
        List listSubList = arrayListR.subList(0, arrayList.size());
        int i3 = 0;
        for (int i4 = 0; i4 < listSubList.size(); i4++) {
            i3 += ((bz) listSubList.get(i4)).d;
        }
        int iNextInt = ((Random) this.A).nextInt(i3);
        int i5 = 0;
        for (int i6 = 0; i6 < listSubList.size(); i6++) {
            bzVar = (bz) listSubList.get(i6);
            i5 += bzVar.d;
            if (iNextInt < i5) {
                map.put(arrayList, bzVar);
                return bzVar;
            }
        }
        bzVar = (bz) sn2.m(listSubList);
        map.put(arrayList, bzVar);
        return bzVar;
    }

    public Bundle T(String str, Bundle bundle) {
        HashMap map = (HashMap) this.z;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    public void U(cz6 cz6Var) {
        wp5 wp5Var = new wp5(this, 12, cz6Var);
        synchronized (this.z) {
        }
        ((Handler) ((j18) this.x).y).postDelayed(wp5Var, 5400000L);
    }

    public vb8 V(vb8 vb8Var) {
        return ((ca7) this.y).e(this, vb8Var);
    }

    public vb8 W(wa8 wa8Var) {
        vb8 vb8VarE = vb8.p;
        Iterator itM = wa8Var.m();
        while (itM.hasNext()) {
            vb8VarE = ((ca7) this.y).e(this, wa8Var.o(((Integer) itM.next()).intValue()));
            if (vb8VarE instanceof eb8) {
                break;
            }
        }
        return vb8VarE;
    }

    public fk6 X() {
        return new fk6(this, (ca7) this.y);
    }

    public boolean Y(String str) {
        if (((HashMap) this.z).containsKey(str)) {
            return true;
        }
        fk6 fk6Var = (fk6) this.x;
        if (fk6Var != null) {
            return fk6Var.Y(str);
        }
        return false;
    }

    public void Z(String str, vb8 vb8Var) {
        fk6 fk6Var;
        HashMap map = (HashMap) this.z;
        if (!map.containsKey(str) && (fk6Var = (fk6) this.x) != null && fk6Var.Y(str)) {
            fk6Var.Z(str, vb8Var);
        } else {
            if (((HashMap) this.A).containsKey(str)) {
                return;
            }
            if (vb8Var == null) {
                map.remove(str);
            } else {
                map.put(str, vb8Var);
            }
        }
    }

    @Override // defpackage.ka0
    public String a(f31 f31Var) {
        String strK;
        f31Var.getClass();
        String string = f31Var.a.toString();
        string.getClass();
        if (!string.equals((String) this.x) || (strK = (String) this.A) == null) {
            strK = oa0.a.k(string, (Map) this.z, (Context) this.y);
        }
        return strK.length() == 0 ? string : bv0.i(string, "#", strK);
    }

    public void a0(String str, vb8 vb8Var) {
        if (((HashMap) this.A).containsKey(str)) {
            return;
        }
        HashMap map = (HashMap) this.z;
        if (vb8Var == null) {
            map.remove(str);
        } else {
            map.put(str, vb8Var);
        }
    }

    public synchronized void b(rk3 rk3Var, ns1 ns1Var) {
        d7 d7Var = (d7) ((HashMap) this.y).put(rk3Var, new d7(rk3Var, ns1Var, (ReferenceQueue) this.z));
        if (d7Var != null) {
            d7Var.c = null;
            d7Var.clear();
        }
    }

    public vb8 b0(String str) {
        HashMap map = (HashMap) this.z;
        if (map.containsKey(str)) {
            return (vb8) map.get(str);
        }
        fk6 fk6Var = (fk6) this.x;
        if (fk6Var != null) {
            return fk6Var.b0(str);
        }
        p70.s(dr0.t(str, " is not defined"));
        return null;
    }

    @Override // defpackage.ra0
    public void d(HashMap map) throws j41 {
        try {
            SQLiteDatabase writableDatabase = ((oy6) this.y).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                H(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    p(writableDatabase, (qa0) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                ((SparseArray) this.z).clear();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    @Override // defpackage.ra0
    public void delete() throws j41 {
        oy6 oy6Var = (oy6) this.y;
        String str = (String) this.x;
        str.getClass();
        try {
            String strConcat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = oy6Var.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i = ft7.a;
                try {
                    String str2 = sq7.a;
                    if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS ".concat(strConcat));
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (SQLException e) {
                    throw new j41(e);
                }
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e2) {
            throw new j41(e2);
        }
    }

    @Override // defpackage.ra0
    public void e(qa0 qa0Var, boolean z) {
        SparseArray sparseArray = (SparseArray) this.z;
        int i = qa0Var.a;
        if (z) {
            sparseArray.delete(i);
        } else {
            sparseArray.put(i, null);
        }
    }

    @Override // defpackage.ra0
    public boolean exists() throws j41 {
        try {
            SQLiteDatabase readableDatabase = ((oy6) this.y).getReadableDatabase();
            String str = (String) this.x;
            str.getClass();
            return ft7.a(readableDatabase, 1, str) != -1;
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0088 */
    public void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        int[] iArr;
        ly0 ly0Var;
        int i3;
        int i4;
        int iA;
        int i5;
        int i6;
        int iD;
        k35 k35Var = (k35) this.z;
        y05 y05Var = (y05) this.y;
        y05 y05Var2 = (y05) this.x;
        y05Var2.L(bArr, i + i2);
        y05Var2.N(i);
        if (((Inflater) this.A) == null) {
            this.A = new Inflater();
        }
        Inflater inflater = (Inflater) this.A;
        String str = sq7.a;
        if (y05Var2.a() > 0 && y05Var2.j() == 120 && sq7.I(y05Var2, y05Var, inflater)) {
            y05Var2.L(y05Var.a, y05Var.c);
        }
        int i7 = 0;
        k35Var.d = 0;
        int[] iArr2 = k35Var.b;
        y05 y05Var3 = k35Var.a;
        k35Var.e = 0;
        k35Var.f = 0;
        k35Var.g = 0;
        k35Var.h = 0;
        k35Var.i = 0;
        y05Var3.K(0);
        k35Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (y05Var2.a() >= 3) {
            int i8 = y05Var2.c;
            int iA2 = y05Var2.A();
            int iH = y05Var2.H();
            int i9 = y05Var2.b + iH;
            if (i9 > i8) {
                y05Var2.N(i8);
                i3 = i7;
                iArr = iArr2;
                ly0Var = null;
            } else {
                char c = 128;
                if (iA2 != 128) {
                    switch (iA2) {
                        case 20:
                            if (iH % 5 == 2) {
                                y05Var2.O(2);
                                Arrays.fill(iArr2, i7);
                                int i10 = iH / 5;
                                int i11 = i7;
                                while (i11 < i10) {
                                    int iA3 = y05Var2.A();
                                    char c2 = c;
                                    double dA = y05Var2.A();
                                    double dA2 = y05Var2.A() - 128;
                                    int[] iArr3 = iArr2;
                                    double dA3 = y05Var2.A() - 128;
                                    iArr3[iA3] = sq7.j((int) ((dA3 * 1.772d) + dA), 0, 255) | (y05Var2.A() << 24) | (sq7.j((int) ((1.402d * dA2) + dA), 0, 255) << 16) | (sq7.j((int) ((dA - (0.34414d * dA3)) - (dA2 * 0.71414d)), 0, 255) << 8);
                                    i11++;
                                    c = c2;
                                    iArr2 = iArr3;
                                }
                                iArr = iArr2;
                                k35Var.c = true;
                            } else {
                                iArr = iArr2;
                            }
                            break;
                        case 21:
                            if (iH >= 4) {
                                y05Var2.O(3);
                                int i12 = iH - 4;
                                if (((128 & y05Var2.A()) != 0 ? 1 : i7) == 0) {
                                    i5 = y05Var3.b;
                                    i6 = y05Var3.c;
                                    if (i5 < i6 && i12 > 0) {
                                        int iMin = Math.min(i12, i6 - i5);
                                        y05Var2.k(y05Var3.a, i5, iMin);
                                        y05Var3.N(i5 + iMin);
                                    }
                                } else if (i12 >= 7 && (iD = y05Var2.D()) >= 4) {
                                    k35Var.h = y05Var2.H();
                                    k35Var.i = y05Var2.H();
                                    y05Var3.K(iD - 4);
                                    i12 = iH - 11;
                                    i5 = y05Var3.b;
                                    i6 = y05Var3.c;
                                    if (i5 < i6) {
                                        int iMin2 = Math.min(i12, i6 - i5);
                                        y05Var2.k(y05Var3.a, i5, iMin2);
                                        y05Var3.N(i5 + iMin2);
                                    }
                                }
                            }
                            iArr = iArr2;
                            break;
                        case 22:
                            if (iH >= 19) {
                                k35Var.d = y05Var2.H();
                                k35Var.e = y05Var2.H();
                                y05Var2.O(11);
                                k35Var.f = y05Var2.H();
                                k35Var.g = y05Var2.H();
                            }
                            iArr = iArr2;
                            break;
                        default:
                            iArr = iArr2;
                            break;
                    }
                    i3 = 0;
                    ly0Var = null;
                } else {
                    iArr = iArr2;
                    if (k35Var.d == 0 || k35Var.e == 0 || k35Var.h == 0 || k35Var.i == 0 || (i4 = y05Var3.c) == 0 || y05Var3.b != i4 || !k35Var.c) {
                        ly0Var = null;
                    } else {
                        y05Var3.N(0);
                        int i13 = k35Var.h * k35Var.i;
                        int[] iArr4 = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int iA4 = y05Var3.A();
                            if (iA4 != 0) {
                                iA = i14 + 1;
                                iArr4[i14] = iArr[iA4];
                            } else {
                                int iA5 = y05Var3.A();
                                if (iA5 != 0) {
                                    iA = ((iA5 & 64) == 0 ? iA5 & 63 : ((iA5 & 63) << 8) | y05Var3.A()) + i14;
                                    Arrays.fill(iArr4, i14, iA, (iA5 & 128) == 0 ? iArr[0] : iArr[y05Var3.A()]);
                                }
                            }
                            i14 = iA;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr4, k35Var.h, k35Var.i, Bitmap.Config.ARGB_8888);
                        float f = k35Var.f;
                        float f2 = k35Var.d;
                        float f3 = f / f2;
                        float f4 = k35Var.g;
                        float f5 = k35Var.e;
                        ly0Var = new ly0(null, null, null, bitmapCreateBitmap, f4 / f5, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, k35Var.h / f2, k35Var.i / f5, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    }
                    i3 = 0;
                    k35Var.d = 0;
                    k35Var.e = 0;
                    k35Var.f = 0;
                    k35Var.g = 0;
                    k35Var.h = 0;
                    k35Var.i = 0;
                    y05Var3.K(0);
                    k35Var.c = false;
                }
                y05Var2.N(i9);
            }
            if (ly0Var != null) {
                arrayList.add(ly0Var);
            }
            i7 = i3;
            iArr2 = iArr;
        }
        bs0Var.accept(new oy0(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public int g() {
        return 2;
    }

    @Override // defpackage.ra0
    public void h(qa0 qa0Var) {
        ((SparseArray) this.z).put(qa0Var.a, qa0Var);
    }

    @Override // defpackage.ra0
    public void i(HashMap map) throws j41 {
        SparseArray sparseArray = (SparseArray) this.z;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = ((oy6) this.y).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i = 0; i < sparseArray.size(); i++) {
                try {
                    qa0 qa0Var = (qa0) sparseArray.valueAt(i);
                    if (qa0Var == null) {
                        int iKeyAt = sparseArray.keyAt(i);
                        String str = (String) this.A;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                    } else {
                        p(writableDatabase, qa0Var);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new j41(e);
        }
    }

    public void j() {
        bo0 bo0Var = (bo0) this.A;
        vi4 vi4Var = (vi4) this.z;
        ArrayList arrayList = (ArrayList) this.x;
        arrayList.getClass();
        bs7 bs7VarK = to.k(vi4Var, (if4) bo0Var.A);
        if (bs7VarK != null) {
            HashMap map = (HashMap) bo0Var.x;
            List listC = vl8.c(arrayList);
            vn3 type = bs7VarK.getType();
            type.getClass();
            map.put(vi4Var, new vi7(listC, type));
            return;
        }
        if (((sa6) bo0Var.z).f0((uh0) bo0Var.B) && t73.d(vi4Var.b(), "value")) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof ad) {
                    arrayList2.add(obj);
                }
            }
            List list = (List) bo0Var.C;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                list.add((rc) ((pq0) ((ad) it.next())).a);
            }
        }
    }

    @Override // defpackage.ra0
    public void k(long j) {
        String hexString = Long.toHexString(j);
        this.x = hexString;
        this.A = dr0.i("ExoPlayerCacheIndex", hexString);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0083 */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff */
    /* JADX WARN: Code duplicated, block: B:63:0x0138 */
    /* JADX WARN: Code duplicated, block: B:65:0x0140 */
    /* JADX WARN: Code duplicated, block: B:79:0x0158 */
    public Shader l(float f, float f2) {
        float fA;
        float f3;
        t73 t73Var;
        boolean z;
        nl5 nl5Var;
        fk6 fk6Var;
        Pair pairO;
        pq3 pq3Var;
        float fE;
        pq3 pq3Var2;
        float fE2;
        float fFloatValue;
        float fFloatValue2;
        int i;
        RadialGradient radialGradient;
        int i2;
        Integer num;
        ml5 ml5Var;
        int iOrdinal;
        nl5 nl5Var2 = (nl5) this.x;
        float f4 = f / 2.0f;
        float fA2 = f2 / 2.0f;
        r57 r57Var = (r57) this.z;
        pq3 pq3Var3 = (pq3) r57Var.y;
        qq3 qq3Var = qq3.y;
        if (pq3Var3 != null) {
            fA2 = pq3Var3.b == qq3Var ? pq3Var3.a(f2) : ak4.E(pq3Var3.a(f2));
        } else {
            pq3 pq3Var4 = (pq3) r57Var.B;
            if (pq3Var4 != null) {
                fA2 = f2 - (pq3Var4.b == qq3Var ? pq3Var4.a(f2) : ak4.E(pq3Var4.a(f2)));
            }
        }
        float f5 = fA2;
        pq3 pq3Var5 = (pq3) r57Var.z;
        if (pq3Var5 == null) {
            pq3 pq3Var6 = (pq3) r57Var.A;
            if (pq3Var6 != null) {
                fA = f - (pq3Var6.b == qq3Var ? pq3Var6.a(f) : ak4.E(pq3Var6.a(f)));
            }
            f3 = f4;
            t73Var = (t73) this.y;
            z = t73Var instanceof ll5;
            nl5Var = nl5.y;
            if (z) {
                ml5Var = ((ll5) t73Var).d;
                iOrdinal = ml5Var.ordinal();
                if (iOrdinal != 0 || iOrdinal == 1) {
                    fk6Var = this;
                    pairO = fk6Var.P(f3, f5, f, f2, ml5Var);
                } else {
                    if (iOrdinal != 2 && iOrdinal != 3) {
                        c82.b();
                        return null;
                    }
                    fk6Var = this;
                    pairO = fk6Var.O(f3, f5, f, f2, ml5Var);
                }
            } else {
                fk6Var = this;
                if (t73Var instanceof kl5) {
                    kl5 kl5Var = (kl5) t73Var;
                    pq3Var = kl5Var.d;
                    if (pq3Var.b == qq3Var) {
                        fE = pq3Var.a(f);
                    } else {
                        fE = ak4.E(pq3Var.a(f));
                    }
                    pq3Var2 = kl5Var.e;
                    if (pq3Var2.b == qq3Var) {
                        fE2 = pq3Var2.a(f2);
                    } else {
                        fE2 = ak4.E(pq3Var2.a(f2));
                    }
                    if (nl5Var2 == nl5Var) {
                        float fMax = Math.max(fE, fE2);
                        pairO = new Pair(Float.valueOf(fMax), Float.valueOf(fMax));
                    } else {
                        pairO = new Pair(Float.valueOf(fE), Float.valueOf(fE2));
                    }
                } else {
                    pairO = fk6Var.O(f3, f5, f, f2, ml5.C);
                }
            }
            fFloatValue = ((Number) pairO.x).floatValue();
            fFloatValue2 = ((Number) pairO.y).floatValue();
            ArrayList arrayListQ = x78.q((ArrayList) fk6Var.A, Math.max(fFloatValue, fFloatValue2));
            int[] iArr = new int[arrayListQ.size()];
            float[] fArr = new float[arrayListQ.size()];
            i = 0;
            for (Object obj : arrayListQ) {
                i2 = i + 1;
                if (i >= 0) {
                    hl0.c0();
                    throw null;
                }
                rb5 rb5Var = (rb5) obj;
                num = rb5Var.a;
                Float f6 = rb5Var.b;
                if (num == null && f6 != null) {
                    iArr[i] = num.intValue();
                    fArr[i] = f6.floatValue();
                }
                i = i2;
            }
            radialGradient = new RadialGradient(f3, f5, Math.max(fFloatValue, 1.0E-5f), iArr, fArr, Shader.TileMode.CLAMP);
            if (nl5Var2 != nl5Var && !g07.n(fFloatValue, fFloatValue2)) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, fFloatValue2 / fFloatValue, f3, f5);
                radialGradient.setLocalMatrix(matrix);
            }
            return radialGradient;
        }
        fA = pq3Var5.b == qq3Var ? pq3Var5.a(f) : ak4.E(pq3Var5.a(f));
        f4 = fA;
        f3 = f4;
        t73Var = (t73) this.y;
        z = t73Var instanceof ll5;
        nl5Var = nl5.y;
        if (z) {
            ml5Var = ((ll5) t73Var).d;
            iOrdinal = ml5Var.ordinal();
            if (iOrdinal != 0) {
                fk6Var = this;
                pairO = fk6Var.P(f3, f5, f, f2, ml5Var);
            } else {
                fk6Var = this;
                pairO = fk6Var.P(f3, f5, f, f2, ml5Var);
            }
        } else {
            fk6Var = this;
            if (t73Var instanceof kl5) {
                kl5 kl5Var2 = (kl5) t73Var;
                pq3Var = kl5Var2.d;
                if (pq3Var.b == qq3Var) {
                    fE = pq3Var.a(f);
                } else {
                    fE = ak4.E(pq3Var.a(f));
                }
                pq3Var2 = kl5Var2.e;
                if (pq3Var2.b == qq3Var) {
                    fE2 = pq3Var2.a(f2);
                } else {
                    fE2 = ak4.E(pq3Var2.a(f2));
                }
                if (nl5Var2 == nl5Var) {
                    float fMax2 = Math.max(fE, fE2);
                    pairO = new Pair(Float.valueOf(fMax2), Float.valueOf(fMax2));
                } else {
                    pairO = new Pair(Float.valueOf(fE), Float.valueOf(fE2));
                }
            } else {
                pairO = fk6Var.O(f3, f5, f, f2, ml5.C);
            }
        }
        fFloatValue = ((Number) pairO.x).floatValue();
        fFloatValue2 = ((Number) pairO.y).floatValue();
        ArrayList arrayListQ2 = x78.q((ArrayList) fk6Var.A, Math.max(fFloatValue, fFloatValue2));
        int[] iArr2 = new int[arrayListQ2.size()];
        float[] fArr2 = new float[arrayListQ2.size()];
        i = 0;
        while (r15.hasNext()) {
            i2 = i + 1;
            if (i >= 0) {
                hl0.c0();
                throw null;
            }
            rb5 rb5Var2 = (rb5) obj;
            num = rb5Var2.a;
            Float f7 = rb5Var2.b;
            if (num == null) {
            }
            i = i2;
        }
        radialGradient = new RadialGradient(f3, f5, Math.max(fFloatValue, 1.0E-5f), iArr2, fArr2, Shader.TileMode.CLAMP);
        if (nl5Var2 != nl5Var) {
            Matrix matrix2 = new Matrix();
            matrix2.setScale(1.0f, fFloatValue2 / fFloatValue, f3, f5);
            radialGradient.setLocalMatrix(matrix2);
        }
        return radialGradient;
    }

    public ln3 m(uh0 uh0Var) {
        ArrayList arrayList = new ArrayList();
        return new r57(((sa6) this.y).i0(uh0Var, dt6.l, arrayList), this, arrayList);
    }

    @Override // defpackage.ra0
    public void n(HashMap map, SparseArray sparseArray) throws j41 {
        oy6 oy6Var = (oy6) this.y;
        t78.s(((SparseArray) this.z).size() == 0);
        try {
            SQLiteDatabase readableDatabase = oy6Var.getReadableDatabase();
            String str = (String) this.x;
            str.getClass();
            if (ft7.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = oy6Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    H(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = oy6Var.getReadableDatabase();
            String str2 = (String) this.A;
            str2.getClass();
            Cursor cursorQuery = readableDatabase2.query(str2, C, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    int i = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    string.getClass();
                    map.put(string, new qa0(i, string, sa6.p(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                    sparseArray.put(i, string);
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            cursorQuery.close();
        } catch (SQLiteException e) {
            map.clear();
            sparseArray.clear();
            throw new j41(e);
        }
    }

    public void o(uf2 uf2Var) {
        if (((ArrayList) this.x).contains(uf2Var)) {
            p70.r(uf2Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.x)) {
            ((ArrayList) this.x).add(uf2Var);
        }
        uf2Var.H = true;
    }

    public void p(SQLiteDatabase sQLiteDatabase, qa0 qa0Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sa6.q(qa0Var.e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(qa0Var.a));
        contentValues.put("key", qa0Var.b);
        contentValues.put("metadata", byteArray);
        String str = (String) this.A;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    public kh0 q(uh0 uh0Var) {
        uh0Var.getClass();
        ke5 ke5Var = (ke5) ((LinkedHashMap) this.A).get(uh0Var);
        if (ke5Var == null) {
            return null;
        }
        return new kh0((ba5) this.x, ke5Var, (a70) this.y, (dt6) ((zp) this.z).invoke(uh0Var));
    }

    public void q0(xh0 xh0Var) {
        ((ArrayList) this.x).add(new yh3(new wh3(xh0Var)));
    }

    public ArrayList r(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.x;
        Q(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.y;
        Q(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            bz bzVar = (bz) list.get(i);
            if (!map.containsKey(bzVar.b) && !map2.containsKey(Integer.valueOf(bzVar.c))) {
                arrayList.add(bzVar);
            }
        }
        return arrayList;
    }

    public void s(cz6 cz6Var) {
        Runnable runnable;
        cz6Var.getClass();
        synchronized (this.z) {
            runnable = (Runnable) ((LinkedHashMap) this.A).remove(cz6Var);
        }
        if (runnable != null) {
            ((Handler) ((j18) this.x).y).removeCallbacks(runnable);
        }
    }

    public void t(d7 d7Var) {
        p36 p36Var;
        synchronized (this) {
            ((HashMap) this.y).remove(d7Var.a);
            if (d7Var.b && (p36Var = d7Var.c) != null) {
                ((hs1) this.A).e(d7Var.a, new ns1(p36Var, true, false, d7Var.a, (hs1) this.A));
            }
        }
    }

    public void u(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            of7.n("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((np6) this.y).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                u(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r7 == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object v(tt0 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.A
            c41 r0 = (c41) r0
            boolean r1 = r7 instanceof defpackage.h31
            if (r1 == 0) goto L17
            r1 = r7
            h31 r1 = (defpackage.h31) r1
            int r2 = r1.A
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.A = r2
            goto L1c
        L17:
            h31 r1 = new h31
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.y
            int r2 = r1.A
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            fk6 r6 = r1.x
            tn2.C(r7)
            goto L61
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r6)
            return r3
        L35:
            fk6 r6 = r1.x
            tn2.C(r7)
            goto L70
        L3b:
            tn2.C(r7)
            java.lang.Object r7 = r6.z
            java.util.List r7 = (java.util.List) r7
            ov0 r2 = ov0.x
            if (r7 == 0) goto L64
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4d
            goto L64
        L4d:
            mq6 r7 = r0.f()
            k31 r5 = new k31
            r5.<init>(r0, r6, r3)
            r1.x = r6
            r1.A = r4
            java.lang.Object r7 = r7.b(r5, r1)
            if (r7 != r2) goto L61
            goto L6f
        L61:
            b21 r7 = (b21) r7
            goto L72
        L64:
            r1.x = r6
            r1.A = r5
            r7 = 0
            java.lang.Object r7 = c41.e(r0, r7, r1)
            if (r7 != r2) goto L70
        L6f:
            return r2
        L70:
            b21 r7 = (b21) r7
        L72:
            java.lang.Object r6 = r6.A
            c41 r6 = (c41) r6
            k66 r6 = r6.E
            r6.v(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk6.v(tt0):java.lang.Object");
    }

    public void w(Runnable runnable) {
        ((tj6) this.x).execute(runnable);
    }

    public uf2 x(String str) {
        ug2 ug2Var = (ug2) ((HashMap) this.y).get(str);
        if (ug2Var != null) {
            return ug2Var.c;
        }
        return null;
    }

    public uf2 y(String str) {
        for (ug2 ug2Var : ((HashMap) this.y).values()) {
            if (ug2Var != null) {
                uf2 uf2VarY = ug2Var.c;
                if (!str.equals(uf2VarY.B)) {
                    uf2VarY = ((kg2) uf2VarY.S).c.y(str);
                }
                if (uf2VarY != null) {
                    return uf2VarY;
                }
            }
        }
        return null;
    }

    public n37 z(lr7 lr7Var) {
        ArrayList arrayList = (ArrayList) this.z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            n37 n37Var = (n37) arrayList.get(i);
            if (n37Var != null && n37Var.b == lr7Var) {
                return n37Var;
            }
        }
        n37 n37Var2 = new n37((Context) this.y, lr7Var);
        arrayList.add(n37Var2);
        return n37Var2;
    }

    public fk6(fk6 fk6Var, ca7 ca7Var) {
        this.z = new HashMap();
        this.A = new HashMap();
        this.x = fk6Var;
        this.y = ca7Var;
    }

    public fk6(r57 r57Var) {
        ArrayList arrayList;
        this.y = (GifImage) r57Var.y;
        this.z = s71.q((s71) r57Var.z);
        ArrayList arrayList2 = (ArrayList) r57Var.A;
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(s71.q((s71) it.next()));
            }
            arrayList = arrayList3;
        }
        this.A = arrayList;
        this.x = (String) r57Var.B;
    }

    public fk6(yx7 yx7Var, wx7 wx7Var, cx0 cx0Var) {
        yx7Var.getClass();
        wx7Var.getClass();
        cx0Var.getClass();
        this.x = yx7Var;
        this.y = wx7Var;
        this.z = cx0Var;
        this.A = new ph4(8);
    }

    public fk6(ua3 ua3Var, ci7 ci7Var, Lazy lazy) {
        ci7Var.getClass();
        this.x = ua3Var;
        this.y = ci7Var;
        this.z = lazy;
        this.A = new t58(this, ci7Var);
    }

    public /* synthetic */ fk6(Object obj, Object obj2, Object obj3, Object obj4) {
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
        this.A = obj4;
    }

    public fk6(g06 g06Var, d68 d68Var, be1 be1Var, d74 d74Var) {
        Object objK;
        if (g06Var != null) {
            objK = e33.k(g06Var);
        } else {
            c33 c33Var = e33.y;
            objK = g06.B;
        }
        this.x = objK;
        this.y = d68Var;
        this.z = be1Var;
        this.A = d74Var;
    }
}
