package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class dg {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        qs0 pm4Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                pm4Var = new pm4(clipData, 3);
            } else {
                rs0 rs0Var = new rs0();
                rs0Var.y = clipData;
                rs0Var.z = 3;
                pm4Var = rs0Var;
            }
            nw7.l(textView, pm4Var.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        qs0 pm4Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            pm4Var = new pm4(clipData, 3);
        } else {
            rs0 rs0Var = new rs0();
            rs0Var.y = clipData;
            rs0Var.z = 3;
            pm4Var = rs0Var;
        }
        nw7.l(view, pm4Var.build());
        return true;
    }
}
