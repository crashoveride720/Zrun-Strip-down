package p776z7;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: renamed from: z7.d */
/* JADX INFO: loaded from: classes.dex */
public class C21088d {

    /* JADX INFO: renamed from: a */
    public static String f102496a;

    /* JADX INFO: renamed from: b */
    public static String f102497b;

    static {
        Properties properties = new Properties();
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            f102496a = m98508b(properties, declaredMethod, "ro.miui.ui.version.name");
            f102497b = m98508b(properties, declaredMethod, "ro.build.display.id");
        } catch (Exception e10) {
            Log.d("PhoneInfoUtil", e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m98507a(Context context) {
        try {
            String str = Build.SERIAL;
            String str2 = Build.MANUFACTURER;
            String str3 = Build.MODEL;
            String str4 = Build.BRAND;
            String str5 = Build.DEVICE;
            Log.d("locke", "serialNum:" + str);
            Log.d("locke", "manufacturer:" + str2);
            Log.d("locke", "model:" + str3);
            Log.d("locke", "brand:" + str4);
            Log.d("locke", "device:" + str5);
            String string = Settings.System.getString(context.getContentResolver(), "android_id");
            Log.d("locke", "androidId:" + string);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(str3);
            stringBuffer.append(str4);
            stringBuffer.append(str5);
            if (TextUtils.isEmpty(str) || str == null || NetworkUtil.NETWORK_CLASS_UNKNOWN.equals(str.toLowerCase())) {
                stringBuffer.append(string);
            } else {
                stringBuffer.append(str);
            }
            String string2 = stringBuffer.toString();
            Log.d("locke", "id:" + string2);
            return string2;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m98508b(Properties properties, Method method, String str) {
        String property = properties.getProperty(str);
        if (property == null) {
            try {
                property = (String) method.invoke(null, str);
            } catch (Exception unused) {
            }
        }
        return property != null ? property.toLowerCase() : property;
    }
}
