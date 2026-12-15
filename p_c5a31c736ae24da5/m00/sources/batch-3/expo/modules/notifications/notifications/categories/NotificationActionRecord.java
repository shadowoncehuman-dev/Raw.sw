package expo.modules.notifications.notifications.categories;

import defpackage.s58;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u001d\u001e\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u000e\u0010\n\u0012\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000f\u0010\fR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lexpo/modules/notifications/notifications/categories/NotificationActionRecord;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "", NotificationsService.IDENTIFIER_KEY, "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "getIdentifier$annotations", "buttonTitle", "getButtonTitle", "getButtonTitle$annotations", "Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$TextInput;", "textInput", "Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$TextInput;", "getTextInput", "()Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$TextInput;", "getTextInput$annotations", "Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$Options;", "options", "Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$Options;", "getOptions", "()Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$Options;",
    "getOptions$annotations", "TextInput", "Options", "__Pika", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NotificationActionRecord implements Record, az4 {
    public TextInput textInput;
    public String identifier = "";
    public String buttonTitle = "";
    public Options options = new Options();

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$__Pika;", "", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class __Pika implements dz4 {
        public static final __Pika INSTANCE;
        public static final zy4 __pika$IntrospectionData;

        static {
            __Pika __pika = new __Pika();
            INSTANCE = __pika;
            er1 er1Var = er1.x;
            s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
            s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var), new s58(d36.class, 24, er1Var)};
            fz4 fz4Var = kz4.i;
            mz4 mz4Var = mz4.x;
            __pika$IntrospectionData = new zy4(NotificationActionRecord.class, s58VarArr, new cz4[]{new cz4(NotificationsService.IDENTIFIER_KEY, mz4Var, s58VarArr2, fz4Var, 0, __pika), new cz4("buttonTitle", mz4Var, new s58[]{new s58(Field.class, 24, er1Var), new s58(d36.class, 24, er1Var)}, fz4Var, 1, __pika), new cz4("textInput", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(TextInput.class, true, TextInput.__Pika.__pika$IntrospectionData), 2, __pika), new cz4("options", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Options.class, false, Options.__Pika.__pika$IntrospectionData), 3, __pika)}, un2.c);
        }

        private __Pika() {
        }

        public Object __pika$PropertyGet(Object obj, int i) {
            if (i == 0) {
                obj.getClass();
                return ((NotificationActionRecord) obj).getIdentifier();
            }
            if (i == 1) {
                obj.getClass();
                return ((NotificationActionRecord) obj).getButtonTitle();
            }
            if (i == 2) {
                obj.getClass();
                return ((NotificationActionRecord) obj).getTextInput();
            }
            if (i == 3) {
                obj.getClass();
                return ((NotificationActionRecord) obj).getOptions();
            }
            jf4.k(String.valueOf(i));
            return null;
        }

        public void __pika$PropertySet(Object obj, int i, Object obj2) {
            if (i == 0) {
                obj.getClass();
                obj2.getClass();
                ((NotificationActionRecord) obj).identifier = (String) obj2;
                return;
            }
            if (i == 1) {
                obj.getClass();
                obj2.getClass();
                ((NotificationActionRecord) obj).buttonTitle = (String) obj2;
                return;
            }
            if (i == 2) {
                obj.getClass();
                ((NotificationActionRecord) obj).textInput = (TextInput) obj2;
            } else {
                if (i != 3) {
                    jf4.k(String.valueOf(i));
                    return;
                }
                obj.getClass();
                obj2.getClass();
                ((NotificationActionRecord) obj).options = (Options) obj2;
            }
        }
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public zy4 getIntrospectionData() {
        return __Pika.__pika$IntrospectionData;
    }

    public final Options getOptions() {
        return this.options;
    }

    public final TextInput getTextInput() {
        return this.textInput;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$Options;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "", "opensAppToForeground", "Z", "getOpensAppToForeground", "()Z", "getOpensAppToForeground$annotations", "__Pika", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class Options implements Record, az4 {
        public boolean opensAppToForeground = true;

        /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$Options$__Pika;", "", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
        public static final class __Pika implements dz4 {
            public static final __Pika INSTANCE;
            public static final zy4 __pika$IntrospectionData;

            static {
                __Pika __pika = new __Pika();
                INSTANCE = __pika;
                er1 er1Var = er1.x;
                __pika$IntrospectionData = new zy4(Options.class, new s58[]{new s58(by4.class, 24, er1Var)}, new cz4[]{new cz4("opensAppToForeground", mz4.x, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 0, __pika)}, un2.c);
            }

            private __Pika() {
            }

            public Object __pika$PropertyGet(Object obj, int i) {
                if (i == 0) {
                    obj.getClass();
                    return Boolean.valueOf(((Options) obj).getOpensAppToForeground());
                }
                jf4.k(String.valueOf(i));
                return null;
            }

            public void __pika$PropertySet(Object obj, int i, Object obj2) {
                if (i != 0) {
                    jf4.k(String.valueOf(i));
                    return;
                }
                obj.getClass();
                obj2.getClass();
                ((Options) obj).opensAppToForeground = ((Boolean) obj2).booleanValue();
            }
        }

        public zy4 getIntrospectionData() {
            return __Pika.__pika$IntrospectionData;
        }

        public final boolean getOpensAppToForeground() {
            return this.opensAppToForeground;
        }

        @Field
        public static /* synthetic */ void getOpensAppToForeground$annotations() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$TextInput;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "", "placeholder", "Ljava/lang/String;", "getPlaceholder", "()Ljava/lang/String;", "getPlaceholder$annotations", "__Pika", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class TextInput implements Record, az4 {
        public String placeholder = "";

        /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/notifications/categories/NotificationActionRecord$TextInput$__Pika;", "", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
        public static final class __Pika implements dz4 {
            public static final __Pika INSTANCE;
            public static final zy4 __pika$IntrospectionData;

            static {
                __Pika __pika = new __Pika();
                INSTANCE = __pika;
                er1 er1Var = er1.x;
                __pika$IntrospectionData = new zy4(TextInput.class, new s58[]{new s58(by4.class, 24, er1Var)}, new cz4[]{new cz4("placeholder", mz4.x, new s58[]{new s58(Field.class, 24, er1Var), new s58(d36.class, 24, er1Var)}, kz4.i, 0, __pika)}, un2.c);
            }

            private __Pika() {
            }

            public Object __pika$PropertyGet(Object obj, int i) {
                if (i == 0) {
                    obj.getClass();
                    return ((TextInput) obj).getPlaceholder();
                }
                jf4.k(String.valueOf(i));
                return null;
            }

            public void __pika$PropertySet(Object obj, int i, Object obj2) {
                if (i != 0) {
                    jf4.k(String.valueOf(i));
                    return;
                }
                obj.getClass();
                obj2.getClass();
                ((TextInput) obj).placeholder = (String) obj2;
            }
        }

        public zy4 getIntrospectionData() {
            return __Pika.__pika$IntrospectionData;
        }

        public final String getPlaceholder() {
            return this.placeholder;
        }

        @d36
        @Field
        public static /* synthetic */ void getPlaceholder$annotations() {
        }
    }

    @d36
    @Field
    public static /* synthetic */ void getButtonTitle$annotations() {
    }

    @d36
    @Field
    public static /* synthetic */ void getIdentifier$annotations() {
    }

    @Field
    public static /* synthetic */ void getOptions$annotations() {
    }

    @Field
    public static /* synthetic */ void getTextInput$annotations() {
    }
}
