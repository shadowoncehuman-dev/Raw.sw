package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.testranker.android.MainActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ba5 implements ib0, ma4, n12, wi4, ki0 {
    public static g58 A;
    public static final Object z = new Object();
    public Object x;
    public Object y;

    public ba5(int i) {
        switch (i) {
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                this.x = new SparseIntArray();
                this.y = new SparseIntArray();
                break;
            case 17:
            case 19:
            default:
                this.x = new HashSet();
                this.y = new n21(6);
                break;
            case 18:
                this.x = new HashMap();
                this.y = new HashMap();
                break;
            case 20:
                this.y = new HashMap();
                break;
        }
    }

    public static int H0(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public static boolean M0(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            g12.w("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", new Object[]{bitmap});
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        g12.w("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", new Object[]{bitmap});
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0044 */
    /* JADX WARN: Code duplicated, block: B:35:0x003f */
    public static ba5 i0(Context context) {
        Throwable e;
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new ba5(channel, fileLockLock);
                } catch (IOException e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused3) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return null;
                } catch (OverlappingFileLockException e4) {
                    e = e4;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused5) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused6) {
                        }
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e5) {
                e = e5;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e6) {
            e = e6;
            channel = null;
            fileLockLock = null;
        }
    }

    public static or8 t0(Context context, Intent intent, boolean z2) {
        g58 g58Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (z) {
            try {
                if (A == null) {
                    A = new g58(context);
                }
                g58Var = A;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            return g58Var.b(intent).i(new wj(2), new x61(28));
        }
        if (fk6.D().G(context)) {
            synchronized (vv.d) {
                try {
                    vv.e(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        vv.e.a();
                    }
                    g58Var.b(intent).h(new k84(21, intent));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            g58Var.b(intent);
        }
        return q23.r(-1);
    }

    @Override // defpackage.ki0
    public bq6 A(vn3 vn3Var) {
        return q58.n(vn3Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f5 */
    public sc A0(he5 he5Var, wi4 wi4Var) {
        Map mapA0;
        he5Var.getClass();
        wi4Var.getClass();
        if4 if4VarV = qx4.v((nf4) this.x, yh7.n(wi4Var, he5Var.z), (r57) this.y);
        if (he5Var.A.size() == 0 || au1.f(if4VarV)) {
            mapA0 = er1.x;
        } else {
            int i = ye1.a;
            if (ye1.m(if4VarV, wh0.B)) {
                Collection collectionJ = if4VarV.j();
                collectionJ.getClass();
                jh0 jh0Var = (jh0) gl0.S0(collectionJ);
                if (jh0Var != null) {
                    List listK = jh0Var.K();
                    listK.getClass();
                    int iQ = y14.Q(il0.j0(listK, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                    for (Object obj : listK) {
                        linkedHashMap.put(((bs7) obj).getName(), obj);
                    }
                    List<fe5> list = he5Var.A;
                    list.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (fe5 fe5Var : list) {
                        fe5Var.getClass();
                        bs7 bs7Var = (bs7) linkedHashMap.get(vi4.d(wi4Var.getString(fe5Var.z)));
                        Object pair = null;
                        if (bs7Var != null) {
                            vi4 vi4VarD = vi4.d(wi4Var.getString(fe5Var.z));
                            vn3 type = bs7Var.getType();
                            type.getClass();
                            ee5 ee5Var = fe5Var.A;
                            ee5Var.getClass();
                            pq0 pq0VarZ0 = Z0(type, ee5Var, wi4Var);
                            pair = B0(pq0VarZ0, type, ee5Var) ? pq0VarZ0 : null;
                            if (pair == null) {
                                pair = new bu1("Unexpected argument value: actual type " + ee5Var.z + " != expected type " + type);
                            }
                            pair = new Pair(vi4VarD, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapA0 = x14.a0(arrayList);
                } else {
                    mapA0 = er1.x;
                }
            } else {
                mapA0 = er1.x;
            }
        }
        return new sc(if4VarV.Z(), mapA0, dt6.l);
    }

    @Override // defpackage.ki0
    public boolean B(u56 u56Var) {
        u56Var.getClass();
        return q58.l(u56Var) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean B0(pq0 pq0Var, vn3 vn3Var, ee5 ee5Var) {
        pq0 pq0Var2;
        ee5 ee5Var2;
        nf4 nf4Var = (nf4) this.x;
        de5 de5Var = ee5Var.z;
        int i = de5Var == null ? -1 : tc.a[de5Var.ordinal()];
        if (i == 10) {
            li0 li0VarA = vn3Var.L().a();
            if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
            if (if4Var != null) {
                vi4 vi4Var = gn3.e;
                if (!gn3.b(if4Var, uy6.Q)) {
                    return false;
                }
            }
            return true;
        }
        if (i != 13) {
            return t73.d(pq0Var.a(nf4Var), vn3Var);
        }
        if (pq0Var instanceof xk) {
            Object obj = ((pq0) ((xk) pq0Var)).a;
            if (((List) obj).size() == ee5Var.H.size()) {
                vn3 vn3VarG = nf4Var.g().g(vn3Var);
                if (vn3VarG != null) {
                    Collection collection = (Collection) obj;
                    collection.getClass();
                    l63 l63Var = new l63(0, collection.size() - 1, 1);
                    if (!(l63Var instanceof Collection) || !((Collection) l63Var).isEmpty()) {
                        Iterator it = l63Var.iterator();
                        do {
                            k63 k63Var = (k63) it;
                            if (k63Var.z) {
                                int iNextInt = k63Var.nextInt();
                                pq0Var2 = (pq0) ((List) obj).get(iNextInt);
                                ee5Var2 = (ee5) ee5Var.H.get(iNextInt);
                                ee5Var2.getClass();
                            }
                        } while (B0(pq0Var2, vn3VarG, ee5Var2));
                    }
                    return true;
                }
                return false;
            }
        }
        jf4.i(pq0Var, "Deserialized ArrayValue should have the same number of elements as the original array value: ");
        return false;
    }

    @Override // defpackage.ki0
    public qi7 C(ei7 ei7Var) {
        return q58.Q(ei7Var);
    }

    public Bitmap C0(int i) {
        Object objPollFirst;
        n21 n21Var = (n21) this.y;
        synchronized (n21Var) {
            q50 q50Var = (q50) ((SparseArray) n21Var.x).get(i);
            if (q50Var == null) {
                objPollFirst = null;
            } else {
                objPollFirst = q50Var.c.pollFirst();
                if (((q50) n21Var.y) != q50Var) {
                    n21Var.B(q50Var);
                    q50 q50Var2 = (q50) n21Var.y;
                    if (q50Var2 == null) {
                        n21Var.y = q50Var;
                        n21Var.z = q50Var;
                    } else {
                        q50Var.d = q50Var2;
                        q50Var2.a = q50Var;
                        n21Var.y = q50Var;
                    }
                }
            }
        }
        if (objPollFirst != null) {
            synchronized (this) {
                ((HashSet) this.x).remove(objPollFirst);
            }
        }
        Bitmap bitmap = (Bitmap) objPollFirst;
        if (bitmap == null || !M0(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    @Override // defpackage.ib0
    public void D(xa0 xa0Var, l46 l46Var) {
        ((p71) this.y).x.execute(new cs(this, (ib0) this.x, l46Var, 2));
    }

    public Object D0(Class cls) {
        cls.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.y;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = ((Function1) this.x).invoke(cls);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objInvoke);
        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
    }

    @Override // defpackage.ki0
    public boolean E(u56 u56Var) {
        return q58.d0(q58.V0(u56Var));
    }

    public a12 E0(Object... objArr) {
        Constructor constructorB;
        synchronized (((AtomicBoolean) this.y)) {
            try {
                if (((AtomicBoolean) this.y).get()) {
                    constructorB = null;
                } else {
                    try {
                        constructorB = ((x61) this.x).b();
                    } catch (ClassNotFoundException unused) {
                        ((AtomicBoolean) this.y).set(true);
                        constructorB = null;
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating extension", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (constructorB == null) {
            return null;
        }
        try {
            return (a12) constructorB.newInstance(objArr);
        } catch (Exception e2) {
            c82.m("Unexpected error creating extractor", e2);
            return null;
        }
    }

    @Override // defpackage.ki0
    public kd0 F(bq6 bq6Var) {
        return q58.k(this, bq6Var);
    }

    public KeyListener F0(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((s58) ((z98) this.y).y).getClass();
        if (keyListener instanceof nq1) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new nq1(keyListener);
    }

    public String G(int i) {
        ag7 ag7VarB1 = b1(i);
        List list = (List) ag7VarB1.x;
        String strH0 = gl0.H0((List) ag7VarB1.y, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strH0;
        }
        return gl0.H0(list, "/", null, null, null, 62) + '/' + strH0;
    }

    public Long G0(String str) {
        e66 e66Var = (e66) this.x;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT long_value FROM Preference where `key`=?");
        i66VarC.u(1, str);
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            Long lValueOf = null;
            if (cursorZ.moveToFirst() && !cursorZ.isNull(0)) {
                lValueOf = Long.valueOf(cursorZ.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorZ.close();
            i66VarC.p();
        }
    }

    @Override // defpackage.ki0
    public ji0 H(u56 u56Var) {
        return q58.S0(this, u56Var);
    }

    @Override // defpackage.ki0
    public Set I(u56 u56Var) {
        return q58.F0(this, u56Var);
    }

    public ViewGroup I0() {
        return (ViewGroup) ((z47) this.y).getValue();
    }

    @Override // defpackage.ki0
    public ln7 J(zn3 zn3Var) {
        return q58.r0(zn3Var);
    }

    public UUID J0() {
        Object value = ((z47) this.y).getValue();
        value.getClass();
        return (UUID) value;
    }

    @Override // defpackage.ki0
    public ln7 K(ei7 ei7Var) {
        return q58.O(this, ei7Var);
    }

    public void K0(aa5 aa5Var) {
        e66 e66Var = (e66) this.x;
        e66Var.b();
        e66Var.c();
        try {
            ((ae1) this.y).f(aa5Var);
            e66Var.u();
        } finally {
            e66Var.h();
        }
    }

    @Override // defpackage.ki0
    public void L(u56 u56Var) {
        q58.n0(u56Var);
    }

    public void L0() {
        ((SparseIntArray) this.x).clear();
    }

    @Override // defpackage.ki0
    public int M(fh7 fh7Var) {
        return q58.D0(fh7Var);
    }

    @Override // defpackage.ki0
    public boolean N(ai7 ai7Var, fh7 fh7Var) {
        return q58.S(ai7Var, fh7Var);
    }

    public void N0(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.x).getContext().obtainStyledAttributes(attributeSet, fi5.i, i, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            a1(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.ki0
    public bq6 O(zn3 zn3Var) {
        bq6 bq6VarW0;
        zn3Var.getClass();
        ab2 ab2VarM = q58.m(zn3Var);
        if (ab2VarM != null && (bq6VarW0 = q58.W0(ab2VarM)) != null) {
            return bq6VarW0;
        }
        bq6 bq6VarN = q58.n(zn3Var);
        bq6VarN.getClass();
        return bq6VarN;
    }

    public void O0() throws IOException {
        String str = (String) this.x;
        if (((FileChannel) this.y) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.y = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.y;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.y = null;
            c82.m(dr0.j("Unable to lock file: '", str, "'."), th);
        }
    }

    @Override // defpackage.ib0
    public void P(xa0 xa0Var, Throwable th) {
        ((p71) this.y).x.execute(new cs(this, (ib0) this.x, th, 3));
    }

    public ch7 P0() {
        return new ch7(true, true, this, ao3.a, bo3.a);
    }

    @Override // defpackage.ki0
    public bq6 Q(u56 u56Var) {
        return q58.Y0(u56Var, false);
    }

    public kq1 Q0(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        z98 z98Var = (z98) this.y;
        if (inputConnection == null) {
            z98Var.getClass();
            inputConnection2 = null;
        } else {
            s58 s58Var = (s58) z98Var.y;
            s58Var.getClass();
            if (!(inputConnection instanceof kq1)) {
                inputConnection = new kq1(editorInfo, inputConnection, (EditText) s58Var.y);
            }
            inputConnection2 = inputConnection;
        }
        return (kq1) inputConnection2;
    }

    @Override // defpackage.ki0
    public bq6 R(u56 u56Var) {
        return q58.Y0(u56Var, true);
    }

    public void R0(dd2 dd2Var) {
        na naVar = (na) this.y;
        fv6 fv6Var = (fv6) this.x;
        int i = dd2Var.b;
        if (i == 0) {
            naVar.execute(new jl2(fv6Var, 7, dd2Var.a));
        } else {
            naVar.execute(new rb0(i, 0, fv6Var));
        }
    }

    public boolean S(int i) {
        return ((Boolean) b1(i).z).booleanValue();
    }

    public dq6 S0(u56 u56Var) {
        bq6 bq6Var;
        u56Var.getClass();
        sc1 sc1VarL = q58.l(u56Var);
        return (sc1VarL == null || (bq6Var = sc1VarL.y) == null) ? (dq6) u56Var : bq6Var;
    }

    @Override // defpackage.ki0
    public ln7 T(ArrayList arrayList) {
        bq6 bq6Var;
        int size = arrayList.size();
        if (size == 0) {
            a66.m("Expected some types");
            return null;
        }
        if (size == 1) {
            return (ln7) gl0.Q0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            ln7 ln7Var = (ln7) it.next();
            z2 = z2 || a51.n(ln7Var);
            if (ln7Var instanceof bq6) {
                bq6Var = (bq6) ln7Var;
            } else {
                if (!(ln7Var instanceof ab2)) {
                    c82.b();
                    return null;
                }
                bq6Var = ((ab2) ln7Var).y;
                z3 = true;
            }
            arrayList2.add(bq6Var);
        }
        if (z2) {
            return au1.c(zt1.U, new String[]{arrayList.toString()});
        }
        xh7 xh7Var = xh7.a;
        if (!z3) {
            return xh7Var.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(f66.E((ln7) it2.next()));
        }
        return l70.k(xh7Var.b(arrayList2), xh7Var.b(arrayList3));
    }

    public void T0(Bundle bundle) {
        jj2 jj2Var = (jj2) this.x;
        fd6 fd6Var = (fd6) jj2Var.d;
        if (!jj2Var.a) {
            jj2Var.a();
        }
        if (fd6Var.j().d.compareTo(vq3.A) >= 0) {
            jf4.i(fd6Var.j().d, "performRestore cannot be called when owner is ");
            return;
        }
        if (jj2Var.b) {
            a66.m("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleC = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleC = t78.C("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        jj2Var.h = bundleC;
        jj2Var.b = true;
    }

    @Override // defpackage.ki0
    public xy6 U(zn3 zn3Var) {
        return q58.o(zn3Var);
    }

    public void U0(Bundle bundle) {
        jj2 jj2Var = (jj2) this.x;
        Bundle bundleD = vv.d((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = (Bundle) jj2Var.h;
        if (bundle2 != null) {
            bundleD.putAll(bundle2);
        }
        synchronized (((xe4) jj2Var.f)) {
            for (Map.Entry entry : ((LinkedHashMap) jj2Var.g).entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleA = ((ed6) entry.getValue()).a();
                str.getClass();
                bundleD.putBundle(str, bundleA);
            }
        }
        if (bundleD.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleD);
    }

    @Override // defpackage.ki0
    public bq6 V(ab2 ab2Var) {
        return q58.W0(ab2Var);
    }

    public Object V0() {
        Object obj;
        n21 n21Var = (n21) this.y;
        synchronized (n21Var) {
            q50 q50Var = (q50) n21Var.z;
            if (q50Var == null) {
                obj = null;
            } else {
                Object objPollLast = q50Var.c.pollLast();
                if (q50Var.c.isEmpty()) {
                    n21Var.B(q50Var);
                    ((SparseArray) n21Var.x).remove(q50Var.b);
                }
                obj = objPollLast;
            }
        }
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            ((HashSet) this.x).remove(obj);
        }
        return obj;
    }

    @Override // defpackage.ki0
    public boolean W(u56 u56Var, u56 u56Var2) {
        return q58.T(u56Var, u56Var2);
    }

    public or8 W0(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.x;
        wj wjVar = (wj) this.y;
        boolean z2 = v05.S() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z3 = (intent.getFlags() & 268435456) != 0;
        return (!z2 || z3) ? q23.g(new k60(context, 3, intent), wjVar).j(wjVar, new n22(context, intent, z3)) : t0(context, intent, z3);
    }

    @Override // defpackage.ki0
    public ai7 X(fh7 fh7Var, int i) {
        return q58.L(fh7Var, i);
    }

    public void X0() {
        try {
            ((FileLock) this.y).release();
            ((FileChannel) this.x).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    @Override // defpackage.ki0
    public boolean Y(fh7 fh7Var, fh7 fh7Var2) {
        fh7Var.getClass();
        fh7Var2.getClass();
        if (!(fh7Var instanceof eh7)) {
            p70.s("Failed requirement.");
            return false;
        }
        if (!(fh7Var2 instanceof eh7)) {
            p70.s("Failed requirement.");
            return false;
        }
        if (q58.h(fh7Var, fh7Var2)) {
            return true;
        }
        eh7 eh7Var = (eh7) fh7Var;
        eh7 eh7Var2 = (eh7) fh7Var2;
        Map map = (Map) this.x;
        if (((wn3) this.y).d(eh7Var, eh7Var2)) {
            return true;
        }
        if (map != null) {
            eh7 eh7Var3 = (eh7) map.get(eh7Var);
            eh7 eh7Var4 = (eh7) map.get(eh7Var2);
            if (eh7Var3 != null && eh7Var3.equals(eh7Var2)) {
                return true;
            }
            if (eh7Var4 != null && eh7Var4.equals(eh7Var)) {
                return true;
            }
        }
        return false;
    }

    public void Y0() {
        ViewParent parent = I0().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(I0());
        }
    }

    @Override // defpackage.ki0
    public boolean Z(u56 u56Var) {
        u56Var.getClass();
        bq6 bq6VarN = q58.n(u56Var);
        return (bq6VarN != null ? q58.k(this, S0(bq6VarN)) : null) != null;
    }

    public pq0 Z0(vn3 vn3Var, ee5 ee5Var, wi4 wi4Var) {
        ee5Var.getClass();
        wi4Var.getClass();
        boolean zBooleanValue = ya2.P.d(ee5Var.J).booleanValue();
        de5 de5Var = ee5Var.z;
        switch (de5Var == null ? -1 : tc.a[de5Var.ordinal()]) {
            case 1:
                byte b = (byte) ee5Var.A;
                return zBooleanValue ? new nj7(b) : new y80(b);
            case 2:
                return new of0(Character.valueOf((char) ee5Var.A));
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                short s = (short) ee5Var.A;
                return zBooleanValue ? new nj7(s) : new yo6(s);
            case 4:
                int i = (int) ee5Var.A;
                return zBooleanValue ? new nj7(i) : new o63(i);
            case 5:
                long j = ee5Var.A;
                return zBooleanValue ? new nj7(j) : new ly3(j);
            case 6:
                return new o30(ee5Var.B);
            case 7:
                return new o30(ee5Var.C);
            case 8:
                return new o30(Boolean.valueOf(ee5Var.A != 0));
            case 9:
                return new i17(wi4Var.getString(ee5Var.D));
            case 10:
                return new yh3(yh7.n(wi4Var, ee5Var.E), ee5Var.I);
            case 11:
                return new zs1(yh7.n(wi4Var, ee5Var.E), vi4.d(wi4Var.getString(ee5Var.F)));
            case 12:
                he5 he5Var = ee5Var.G;
                he5Var.getClass();
                return new ad((Object) A0(he5Var, wi4Var));
            case 13:
                List<ee5> list = ee5Var.H;
                list.getClass();
                ArrayList arrayList = new ArrayList(il0.j0(list, 10));
                for (ee5 ee5Var2 : list) {
                    bq6 bq6VarE = ((nf4) this.x).g().e();
                    ee5Var2.getClass();
                    arrayList.add(Z0(bq6VarE, ee5Var2, wi4Var));
                }
                return new vi7(arrayList, vn3Var);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + ee5Var.z + " (expected " + vn3Var + ')').toString());
        }
    }

    @Override // defpackage.ma4
    public boolean a(js jsVar) {
        return ((ma4) this.x).a(jsVar);
    }

    @Override // defpackage.ki0
    public boolean a0(zn3 zn3Var) {
        zn3Var.getClass();
        return zn3Var instanceof tp4;
    }

    public void a1(boolean z2) {
        tq1 tq1Var = (tq1) ((s58) ((z98) this.y).y).z;
        if (tq1Var.z != z2) {
            if (tq1Var.y != null) {
                fq1 fq1VarA = fq1.a();
                sq1 sq1Var = tq1Var.y;
                fq1VarA.getClass();
                qj8.e(sq1Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = fq1VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    fq1VarA.b.remove(sq1Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            tq1Var.z = z2;
            if (z2) {
                tq1.a(tq1Var.x, fq1.a().b());
            }
        }
    }

    @Override // defpackage.ma4
    public s71 b(Object obj, s71 s71Var) {
        ((oa4) this.y).w(obj);
        return ((ma4) this.x).b(obj, s71Var);
    }

    @Override // defpackage.ki0
    public void b0(u56 u56Var) {
        q58.o0(u56Var);
    }

    public ag7 b1(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z2 = false;
        while (i != -1) {
            lf5 lf5Var = (lf5) ((mf5) this.y).y.get(i);
            String str = (String) ((nf5) this.x).y.get(lf5Var.A);
            kf5 kf5Var = lf5Var.B;
            kf5Var.getClass();
            int iOrdinal = kf5Var.ordinal();
            if (iOrdinal == 0) {
                linkedList2.addFirst(str);
            } else if (iOrdinal == 1) {
                linkedList.addFirst(str);
            } else {
                if (iOrdinal != 2) {
                    c82.b();
                    return null;
                }
                linkedList2.addFirst(str);
                z2 = true;
            }
            i = lf5Var.z;
        }
        return new ag7(linkedList, linkedList2, Boolean.valueOf(z2));
    }

    @Override // defpackage.ki0
    public int c(zn3 zn3Var) {
        return q58.i(zn3Var);
    }

    @Override // defpackage.ki0
    public boolean c0(ei7 ei7Var) {
        return q58.m0(ei7Var);
    }

    @Override // defpackage.ki0
    public boolean d(kd0 kd0Var) {
        return kd0Var instanceof fd0;
    }

    @Override // defpackage.ki0
    public ab2 d0(zn3 zn3Var) {
        return q58.m(zn3Var);
    }

    @Override // defpackage.ki0
    public boolean e(u56 u56Var) {
        return q58.b0(u56Var);
    }

    @Override // defpackage.ki0
    public eh7 e0(zn3 zn3Var) {
        zn3Var.getClass();
        bq6 bq6VarN = q58.n(zn3Var);
        if (bq6VarN == null) {
            bq6VarN = s(zn3Var);
        }
        return q58.V0(bq6VarN);
    }

    @Override // defpackage.ki0
    public int f(yg7 yg7Var) {
        yg7Var.getClass();
        if (yg7Var instanceof u56) {
            return q58.i((zn3) yg7Var);
        }
        if (yg7Var instanceof zj) {
            return ((zj) yg7Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(yg7Var);
        jf4.n(sb, iz5.a.b(yg7Var.getClass()));
        return 0;
    }

    @Override // defpackage.ki0
    public boolean f0(fh7 fh7Var) {
        return q58.d0(fh7Var);
    }

    @Override // defpackage.ki0
    public void g(zn3 zn3Var) {
        zn3Var.getClass();
        q58.m(zn3Var);
    }

    @Override // defpackage.ki0
    public bq6 g0(u56 u56Var) {
        return q58.q(u56Var);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new kd4((Context) ((rr5) this.x).y, (n21) ((no2) this.y).get());
    }

    public String getString(int i) {
        String str = (String) ((nf5) this.x).y.get(i);
        str.getClass();
        return str;
    }

    @Override // defpackage.ki0
    public boolean h(fh7 fh7Var) {
        return q58.e0(fh7Var);
    }

    @Override // defpackage.ma4
    public int h0(t95 t95Var) {
        return ((ma4) this.x).h0(t95Var);
    }

    @Override // defpackage.ki0
    public fo4 i(kd0 kd0Var) {
        return q58.U0(kd0Var);
    }

    @Override // defpackage.ki0
    public qi7 j(ai7 ai7Var) {
        ai7Var.getClass();
        fs7 fs7VarC = ai7Var.C();
        fs7VarC.getClass();
        return ej2.g(fs7VarC);
    }

    @Override // defpackage.ki0
    public bq6 j0(zn3 zn3Var) {
        return q58.n(zn3Var);
    }

    @Override // defpackage.ki0
    public ei7 k(hd0 hd0Var) {
        return q58.G0(hd0Var);
    }

    @Override // defpackage.ki0
    public kd0 k0(u56 u56Var) {
        u56Var.getClass();
        return q58.k(this, S0(u56Var));
    }

    @Override // defpackage.ki0
    public boolean l(fh7 fh7Var) {
        return q58.Y(fh7Var);
    }

    @Override // defpackage.ki0
    public boolean l0(fh7 fh7Var) {
        return q58.X(fh7Var);
    }

    @Override // defpackage.ki0
    public boolean m(u56 u56Var) {
        u56Var.getClass();
        return q58.h0(e0(u56Var)) && !q58.i0(u56Var);
    }

    @Override // defpackage.ki0
    public boolean m0(kd0 kd0Var) {
        return q58.k0(kd0Var);
    }

    @Override // defpackage.ki0
    public boolean n(u56 u56Var) {
        u56Var.getClass();
        return q58.Y(q58.V0(u56Var));
    }

    @Override // defpackage.ki0
    public boolean n0(fh7 fh7Var) {
        return q58.h0(fh7Var);
    }

    @Override // defpackage.ki0
    public boolean o(ln7 ln7Var) {
        ln7Var.getClass();
        return q58.f0(s(ln7Var)) != q58.f0(O(ln7Var));
    }

    @Override // defpackage.ki0
    public ei7 o0(yg7 yg7Var, int i) {
        yg7Var.getClass();
        if (yg7Var instanceof dq6) {
            return q58.I((zn3) yg7Var, i);
        }
        if (yg7Var instanceof zj) {
            Object obj = ((zj) yg7Var).get(i);
            obj.getClass();
            return (ei7) obj;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(yg7Var);
        jf4.n(sb, iz5.a.b(yg7Var.getClass()));
        return null;
    }

    @Override // defpackage.ki0
    public ei7 p(u56 u56Var, int i) {
        u56Var.getClass();
        if (i < 0 || i >= q58.i(u56Var)) {
            return null;
        }
        return q58.I(u56Var, i);
    }

    @Override // defpackage.ki0
    public boolean p0(fh7 fh7Var) {
        return q58.Z(fh7Var);
    }

    @Override // defpackage.ki0
    public bq6 q(ab2 ab2Var) {
        return q58.p0(ab2Var);
    }

    @Override // defpackage.ki0
    public ei7 q0(zn3 zn3Var, int i) {
        return q58.I(zn3Var, i);
    }

    @Override // defpackage.ki0
    public bq6 r(ab2 ab2Var) {
        return q58.W0(ab2Var);
    }

    @Override // defpackage.ki0
    public boolean r0(zn3 zn3Var) {
        zn3Var.getClass();
        return !t73.d(q58.V0(s(zn3Var)), q58.V0(O(zn3Var)));
    }

    @Override // defpackage.ki0
    public bq6 s(zn3 zn3Var) {
        bq6 bq6VarP0;
        zn3Var.getClass();
        ab2 ab2VarM = q58.m(zn3Var);
        if (ab2VarM != null && (bq6VarP0 = q58.p0(ab2VarM)) != null) {
            return bq6VarP0;
        }
        bq6 bq6VarN = q58.n(zn3Var);
        bq6VarN.getClass();
        return bq6VarN;
    }

    @Override // defpackage.ki0
    public boolean s0(zn3 zn3Var) {
        return q58.f0(zn3Var);
    }

    @Override // defpackage.ki0
    public ln7 t(kd0 kd0Var) {
        return q58.q0(kd0Var);
    }

    @Override // defpackage.ki0
    public Collection u(fh7 fh7Var) {
        return q58.T0(fh7Var);
    }

    @Override // defpackage.ki0
    public boolean v(fh7 fh7Var) {
        return q58.a0(fh7Var);
    }

    @Override // defpackage.ki0
    public yg7 v0(u56 u56Var) {
        return q58.j(u56Var);
    }

    @Override // defpackage.ki0
    public bq6 w(ab2 ab2Var) {
        return q58.p0(ab2Var);
    }

    @Override // defpackage.ki0
    public ln7 w0(dq6 dq6Var, dq6 dq6Var2) {
        return q58.B(this, dq6Var, dq6Var2);
    }

    @Override // defpackage.ki0
    public eh7 x(u56 u56Var) {
        return q58.V0(u56Var);
    }

    @Override // defpackage.ki0
    public zn3 x0(zn3 zn3Var) {
        return q58.X0(this, zn3Var);
    }

    @Override // defpackage.ki0
    public ed0 y(kd0 kd0Var) {
        return q58.r(kd0Var);
    }

    public void y0() {
        View rootView = ((ViewGroup) ((MainActivity) this.x).findViewById(R.id.content)).getRootView();
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup != null) {
            viewGroup.addView((ViewGroup) ((z47) this.y).getValue());
        }
    }

    @Override // defpackage.ki0
    public boolean z(zn3 zn3Var) {
        zn3Var.getClass();
        bq6 bq6VarN = q58.n(zn3Var);
        return (bq6VarN != null ? q58.l(bq6VarN) : null) != null;
    }

    public String z0(byte[] bArr, int i) {
        byte[] bArr2 = (byte[]) this.y;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, bArr2.length, i);
            i += bArr2.length;
            bArr = bArr3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i);
        byte[] bArr4 = null;
        boolean z2 = false;
        int i2 = 0;
        CharBuffer charBufferDecode = null;
        while (!z2 && i2 < 4) {
            try {
                charBufferDecode = ((CharsetDecoder) this.x).decode(byteBufferWrap);
                z2 = true;
            } catch (CharacterCodingException unused) {
                i2++;
                byteBufferWrap = ByteBuffer.wrap(bArr, 0, i - i2);
            }
        }
        if (z2 && i2 > 0) {
            bArr4 = new byte[i2];
            System.arraycopy(bArr, i - i2, bArr4, 0, i2);
        }
        this.y = bArr4;
        if (!z2) {
            g12.s("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBufferDecode == null) {
            return "";
        }
        char[] cArrArray = charBufferDecode.array();
        cArrArray.getClass();
        return new String(cArrArray, 0, charBufferDecode.length());
    }

    @Override // defpackage.ma4
    public s71 get(Object obj) {
        s71 s71Var = ((ma4) this.x).get(obj);
        oa4 oa4Var = (oa4) this.y;
        if (s71Var == null) {
            oa4Var.q(obj);
            return s71Var;
        }
        oa4Var.p(obj);
        return s71Var;
    }

    @Override // defpackage.ki0
    public void u0(u56 u56Var, fh7 fh7Var) {
    }

    public ba5(HashMap map, wn3 wn3Var) {
        wn3Var.getClass();
        this.x = map;
        this.y = wn3Var;
    }

    public ba5(jj2 jj2Var) {
        this.x = jj2Var;
        this.y = new d74(28, jj2Var);
    }

    public ba5(Function1 function1) {
        this.x = function1;
        this.y = new ConcurrentHashMap();
    }

    public /* synthetic */ ba5(Object obj, Object obj2) {
        this.x = obj;
        this.y = obj2;
    }

    public ba5(nf4 nf4Var, r57 r57Var) {
        nf4Var.getClass();
        r57Var.getClass();
        this.x = nf4Var;
        this.y = r57Var;
    }

    public ba5(EditText editText) {
        this.x = editText;
        this.y = new z98(editText);
    }

    public ba5(Context context, int i) {
        switch (i) {
            case 12:
                context.getClass();
                this.x = context;
                this.y = new z47(new jd(15, this));
                break;
            default:
                this.x = context;
                this.y = new wj(2);
                break;
        }
    }

    public ba5(MainActivity mainActivity) {
        this.x = mainActivity;
        this.y = new z47(new gf4(15, this));
    }

    public ba5(x61 x61Var) {
        this.x = x61Var;
        this.y = new AtomicBoolean(false);
    }
}
