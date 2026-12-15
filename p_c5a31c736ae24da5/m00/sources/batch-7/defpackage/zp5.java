package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zp5 implements LifecycleEventListener, ActivityEventListener {
    public final WeakReference x;

    public zp5(mh mhVar) {
        this.x = new WeakReference(mhVar);
    }

    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        activity.getClass();
        mh mhVar = (mh) this.x.get();
        if (mhVar != null) {
            mhVar.l.x.c(i, i2, intent);
            tf4 tf4Var = mhVar.i;
            jw4 jw4Var = new jw4(i, i2, intent);
            tf4Var.getClass();
            fv1 fv1Var = fv1.D;
            if (tf4Var.a(fv1Var, activity, jw4Var)) {
                return;
            }
            Iterator it = tf4Var.iterator();
            while (it.hasNext()) {
                ((qf4) it.next()).e(fv1Var, activity, jw4Var);
            }
        }
    }

    public final void onHostDestroy() {
        mh mhVar = (mh) this.x.get();
        if (mhVar != null) {
            Activity activityD = mhVar.d();
            if (activityD != null) {
                if (!(activityD instanceof re)) {
                    Activity activityD2 = mhVar.d();
                    of7.g(dr0.i("Current Activity is of incorrect class, expected AppCompatActivity, received ", activityD2 != null ? activityD2.getLocalClassName() : null));
                    return;
                }
                b8 b8Var = mhVar.l;
                b8Var.getClass();
                yh yhVar = b8Var.x;
                yhVar.getClass();
                n21 n21Var = new n21((re) activityD);
                ArrayList<String> arrayList = (ArrayList) yhVar.h;
                arrayList.getClass();
                Bundle bundle = (Bundle) n21Var.y;
                bundle.putStringArrayList("launchedKeys", arrayList);
                HashMap map = (HashMap) yhVar.d;
                map.getClass();
                Pair[] pairArr = (Pair[]) x14.Z(map).toArray(new Pair[0]);
                bundle.putBundle("keyToRequestCode", vv.d((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
                HashMap map2 = (HashMap) yhVar.g;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    if (((ArrayList) yhVar.h).contains((String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Pair[] pairArr2 = (Pair[]) x14.Z(linkedHashMap).toArray(new Pair[0]);
                bundle.putBundle("keyToParamsForFallbackCallback", vv.d((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length)));
                Bundle bundle2 = (Bundle) yhVar.i;
                bundle2.getClass();
                bundle.putBundle("pendingResult", bundle2);
                Random random = (Random) yhVar.b;
                random.getClass();
                bundle.putSerializable("random", random);
                SharedPreferences.Editor editorEdit = ((SharedPreferences) n21Var.x).edit();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeBundle(bundle);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                String strEncodeToString = Base64.encodeToString(bArrMarshall, 0);
                strEncodeToString.getClass();
                editorEdit.putString("bundle", strEncodeToString);
                editorEdit.putLong("expire", new Date().getTime() + 300000);
                editorEdit.commit();
            }
            mhVar.i.d(fv1.B);
            mhVar.e = true;
        }
    }

    public final void onHostPause() {
        mh mhVar = (mh) this.x.get();
        if (mhVar != null) {
            mhVar.i.d(fv1.A);
        }
    }

    public final void onHostResume() {
        mh mhVar = (mh) this.x.get();
        if (mhVar != null) {
            tf4 tf4Var = mhVar.i;
            Activity activityD = mhVar.d();
            if (activityD == null) {
                return;
            }
            if (!(activityD instanceof re)) {
                Activity activityD2 = mhVar.d();
                of7.g(dr0.i("Current Activity is of incorrect class, expected AppCompatActivity, received ", activityD2 != null ? activityD2.getLocalClassName() : null));
                return;
            }
            if (mhVar.e) {
                mhVar.e = false;
                tf4Var.i();
            }
            b8 b8Var = mhVar.l;
            re reVar = (re) activityD;
            b8Var.getClass();
            be1 be1Var = b8Var.z;
            be1Var.getClass();
            be1Var.z = new WeakReference(reVar);
            reVar.runOnUiThread(new e(be1Var, 2, reVar));
            tf4Var.d(fv1.z);
        }
    }

    public final void onNewIntent(Intent intent) {
        intent.getClass();
        mh mhVar = (mh) this.x.get();
        if (mhVar != null) {
            tf4 tf4Var = mhVar.i;
            tf4Var.getClass();
            fv1 fv1Var = fv1.C;
            if (tf4Var.a(fv1Var, intent, null)) {
                return;
            }
            Iterator it = tf4Var.iterator();
            while (it.hasNext()) {
            }
        }
    }

    public final void onUserLeaveHint(Activity activity) {
        activity.getClass();
        mh mhVar = (mh) this.x.get();
        if (mhVar != null) {
            mhVar.i.d(fv1.E);
        }
    }
}
