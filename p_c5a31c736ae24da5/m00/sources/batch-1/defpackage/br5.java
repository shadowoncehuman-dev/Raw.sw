package defpackage;

import android.app.DownloadManager;
import android.database.Cursor;
import android.os.Handler;
import android.os.Message;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class br5 implements Handler.Callback {
    public final /* synthetic */ dr5 x;

    public br5(dr5 dr5Var) {
        this.x = dr5Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        dr5 dr5Var = this.x;
        String str = dr5Var.y;
        if (message.what == 1314 && message.getData().getLong("downloadManagerId") == dr5Var.H) {
            DownloadManager downloadManager = (DownloadManager) yq5.b.getApplicationContext().getSystemService("download");
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(dr5Var.H);
            Cursor cursorQuery = downloadManager.query(query);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                long j = cursorQuery.getInt(cursorQuery.getColumnIndex("bytes_so_far"));
                long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("total_size"));
                cursorQuery.close();
                HashMap map = dr5.W;
                zq5 zq5Var = !map.containsKey(str) ? null : (zq5) map.get(str);
                float f = j2 > 0 ? j / j2 : 0.0f;
                if (zq5Var != null && zq5Var.a(f)) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("taskId", String.valueOf(str));
                    writableMapCreateMap.putString("written", String.valueOf(j));
                    writableMapCreateMap.putString("total", String.valueOf(j2));
                    writableMapCreateMap.putString("chunk", "");
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) yq5.b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", writableMapCreateMap);
                }
                if (j2 == j) {
                    dr5Var.S.cancel(true);
                }
            }
        }
        return true;
    }
}
