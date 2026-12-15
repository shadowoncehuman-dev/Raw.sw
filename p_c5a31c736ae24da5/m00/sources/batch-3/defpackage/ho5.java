package defpackage;

import android.view.View;
import android.view.ViewGroup;
import expo.modules.notifications.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ho5 {
    public static final ArrayList a = new ArrayList();
    public static final HashMap b = new HashMap();

    public static final View a(View view, String str) {
        Object tag = view.getTag(R.id.view_tag_native_id);
        if (t73.d(tag instanceof String ? (String) tag : null, str)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                View viewA = a(childAt, str);
                if (viewA != null) {
                    return viewA;
                }
            }
        }
        return null;
    }
}
