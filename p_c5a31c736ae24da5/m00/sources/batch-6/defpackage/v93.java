package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class v93 {
    public static final Pattern a = Pattern.compile("\\b((?:seg-\\d+(?:_\\d+)?|\\d+)\\.js)");

    /* JADX WARN: Code duplicated, block: B:18:0x005e */
    public static final String a(String str, ReadableArray readableArray) {
        String strT;
        String string;
        readableArray.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append(", stack:\n");
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map != null) {
                sb.append(map.getString("methodName"));
                sb.append("@");
                if (!map.hasKey("file") || map.isNull("file") || map.getType("file") != ReadableType.String || (string = map.getString("file")) == null) {
                    strT = "";
                } else {
                    Matcher matcher = a.matcher(string);
                    if (matcher.find()) {
                        strT = dr0.t(matcher.group(1), ":");
                    } else {
                        strT = "";
                    }
                }
                sb.append(strT);
                if (map.hasKey("lineNumber") && !map.isNull("lineNumber") && map.getType("lineNumber") == ReadableType.Number) {
                    sb.append(map.getInt("lineNumber"));
                } else {
                    sb.append(-1);
                }
                if (map.hasKey("column") && !map.isNull("column") && map.getType("column") == ReadableType.Number) {
                    sb.append(":");
                    sb.append(map.getInt("column"));
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
