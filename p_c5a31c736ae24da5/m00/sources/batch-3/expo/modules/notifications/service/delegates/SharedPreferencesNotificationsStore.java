package expo.modules.notifications.service.delegates;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import expo.modules.notifications.notifications.model.NotificationRequest;
import expo.modules.notifications.service.NotificationsService;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ \u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000bH\u0002J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\rJ\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lexpo/modules/notifications/service/delegates/SharedPreferencesNotificationsStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getNotificationRequest", "Lexpo/modules/notifications/notifications/model/NotificationRequest;", NotificationsService.IDENTIFIER_KEY, "", "allNotificationRequests", "", "getAllNotificationRequests", "()Ljava/util/Collection;", "saveNotificationRequest", "", NotificationsService.NOTIFICATION_REQUEST_KEY, "removeNotificationRequest", "Landroid/content/SharedPreferences$Editor;", "kotlin.jvm.PlatformType", "editor", "removeAllNotificationRequests", "preferencesNotificationRequestKey", "Companion", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SharedPreferencesNotificationsStore {
    private static final String NOTIFICATION_REQUEST_KEY_PREFIX = "notification_request-";
    private static final String SHARED_PREFERENCES_NAME = "expo.modules.notifications.SharedPreferencesNotificationsStore";
    private final SharedPreferences sharedPreferences;

    public SharedPreferencesNotificationsStore(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0);
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
    }

    private final String preferencesNotificationRequestKey(String identifier) {
        return dr0.i(NOTIFICATION_REQUEST_KEY_PREFIX, identifier);
    }

    public final Collection<NotificationRequest> getAllNotificationRequests() {
        Map<String, ?> all = this.sharedPreferences.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            key.getClass();
            if (u17.h0(key, NOTIFICATION_REQUEST_KEY_PREFIX, false)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            NotificationRequest notificationRequest = null;
            try {
                String str = (String) ((Map.Entry) it.next()).getValue();
                if (str != null) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 2));
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                        try {
                            Object object = objectInputStream.readObject();
                            if (!(object instanceof NotificationRequest)) {
                                throw new InvalidClassException("Expected serialized object to be an instance of " + NotificationRequest.class + ". Found: " + object);
                            }
                            objectInputStream.close();
                            byteArrayInputStream.close();
                            notificationRequest = (NotificationRequest) object;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(objectInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            qj8.f(byteArrayInputStream, th3);
                            throw th4;
                        }
                    }
                    try {
                        throw th3;
                    } catch (Throwable th5) {
                        qj8.f(byteArrayInputStream, th3);
                        throw th5;
                    }
                }
            } catch (IOException | ClassNotFoundException unused) {
            }
            if (notificationRequest != null) {
                arrayList.add(notificationRequest);
            }
        }
        return arrayList;
    }

    public final NotificationRequest getNotificationRequest(String identifier) throws IOException {
        identifier.getClass();
        String string = this.sharedPreferences.getString(preferencesNotificationRequestKey(identifier), null);
        if (string == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(string, 2));
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                Object object = objectInputStream.readObject();
                if (object instanceof NotificationRequest) {
                    objectInputStream.close();
                    byteArrayInputStream.close();
                    return (NotificationRequest) object;
                }
                throw new InvalidClassException("Expected serialized object to be an instance of " + NotificationRequest.class + ". Found: " + object);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(objectInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(byteArrayInputStream, th3);
                throw th4;
            }
        }
        try {
            throw th3;
        } catch (Throwable th5) {
            qj8.f(byteArrayInputStream, th3);
            throw th5;
        }
    }

    public final Collection<String> removeAllNotificationRequests() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Collection<NotificationRequest> allNotificationRequests = getAllNotificationRequests();
        ArrayList arrayList = new ArrayList(il0.j0(allNotificationRequests, 10));
        for (NotificationRequest notificationRequest : allNotificationRequests) {
            editorEdit.getClass();
            String identifier = notificationRequest.getIdentifier();
            identifier.getClass();
            removeNotificationRequest(editorEdit, identifier);
            arrayList.add(notificationRequest.getIdentifier());
        }
        editorEdit.apply();
        return arrayList;
    }

    public final void removeNotificationRequest(String identifier) {
        identifier.getClass();
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.getClass();
        removeNotificationRequest(editorEdit, identifier).apply();
    }

    public final void saveNotificationRequest(NotificationRequest notificationRequest) {
        notificationRequest.getClass();
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        String identifier = notificationRequest.getIdentifier();
        identifier.getClass();
        editorEdit.putString(preferencesNotificationRequestKey(identifier), Base64SerializationKt.encodedInBase64(notificationRequest)).apply();
    }

    private final SharedPreferences.Editor removeNotificationRequest(SharedPreferences.Editor editor, String identifier) {
        return editor.remove(preferencesNotificationRequestKey(identifier));
    }
}
