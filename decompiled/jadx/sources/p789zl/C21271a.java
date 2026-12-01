package p789zl;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import cm.C2298v0;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.component.audio.AudioConfig;
import com.jieli.watchtool.util.WatchTestConstant;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p765yn.C20796n;
import p765yn.C20799o0;
import p765yn.C20803r;

/* JADX INFO: renamed from: zl.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C21271a {

    /* JADX INFO: renamed from: a */
    public static final C21271a f103065a = new C21271a();

    /* JADX INFO: renamed from: b */
    public static final Set<String> f103066b = C20799o0.m97711f("huawei", "xiaomi", "oppo", "vivo", "honor");

    /* JADX INFO: renamed from: a */
    public final List<C2298v0> m99131a(Context context) {
        Context context2;
        context.getClass();
        ArrayList arrayList = new ArrayList();
        Set<String> set = f103066b;
        String str = Build.MANUFACTURER;
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        if (set.contains(lowerCase)) {
            String string = context.getString(R.string.permission_autostart_title);
            string.getClass();
            String string2 = context.getString(R.string.permission_autostart_desc);
            string2.getClass();
            arrayList.add(new C2298v0("auto_start", string, string2, C20803r.m97725l(), false));
        }
        C21295i.a aVar = C21295i.f103124a;
        if (aVar.m99217c()) {
            String string3 = context.getString(R.string.permission_overlay_title);
            string3.getClass();
            String string4 = context.getString(R.string.permission_overlay_desc);
            string4.getClass();
            arrayList.add(new C2298v0("overlay", string3, string4, C20803r.m97725l(), Settings.canDrawOverlays(context)));
        }
        String string5 = context.getString(R.string.permission_battery_title);
        string5.getClass();
        String string6 = context.getString(R.string.permission_battery_desc);
        string6.getClass();
        arrayList.add(new C2298v0("battery_optimization", string5, string6, C20803r.m97725l(), C21286f.f103108a.m99200a(context)));
        if (aVar.m99219e()) {
            context2 = context;
        } else {
            context2 = context;
            arrayList.add(m99134d(context, "storage", R.string.permission_storage_title, R.string.permission_storage_desc, Permission.READ_MEDIA_IMAGES, Permission.READ_MEDIA_VIDEO, Permission.READ_MEDIA_VISUAL_USER_SELECTED));
        }
        arrayList.add(m99134d(context2, "location", R.string.permission_location_title, R.string.permission_location_desc, Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION));
        arrayList.add(m99134d(context2, PixelReadParams.DEFAULT_FILTER_ID, R.string.permission_camera_title, R.string.permission_camera_desc, Permission.CAMERA));
        arrayList.add(m99134d(context2, "call_log", R.string.permission_call_log_title, R.string.permission_call_log_desc, Permission.READ_CALL_LOG));
        arrayList.add(m99134d(context2, WatchTestConstant.DIR_CONTACTS, R.string.permission_contacts_title, R.string.permission_contacts_desc, Permission.READ_CONTACTS));
        arrayList.add(m99134d(context2, "phone_state", R.string.permission_phone_state_title, R.string.permission_phone_state_desc, Permission.READ_PHONE_STATE, Permission.ANSWER_PHONE_CALLS));
        arrayList.add(m99134d(context2, AudioConfig.DIR_AUDIO, R.string.permission_audio_title, R.string.permission_audio_desc, Permission.RECORD_AUDIO));
        arrayList.add(m99134d(context2, "sms", R.string.permission_sms_title, R.string.permission_sms_desc, Permission.READ_SMS, Permission.RECEIVE_SMS));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            arrayList.add(m99134d(context2, "notification", R.string.permission_notification_title, R.string.permission_notification_desc, Permission.POST_NOTIFICATIONS));
        }
        if (i10 >= 31) {
            arrayList.add(m99134d(context2, BluetoothConstant.BLUETOOTH_MANAGER, R.string.permission_bluetooth_title, R.string.permission_bluetooth_desc, Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_CONNECT));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m99132b() {
        Set<String> set = f103066b;
        String str = Build.MANUFACTURER;
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return set.contains(lowerCase);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m99133c(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            return strArr != null && C20796n.m97661C(strArr, str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final C2298v0 m99134d(Context context, String str, int i10, int i11, String... strArr) {
        String string = context.getString(i10);
        string.getClass();
        String string2 = context.getString(i11);
        string2.getClass();
        C2298v0 c2298v0 = new C2298v0(str, string, string2, C20796n.m97695k0(strArr), false, 16, null);
        List<String> listM9605f = c2298v0.m9605f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM9605f) {
            if (f103065a.m99133c(context, (String) obj)) {
                arrayList.add(obj);
            }
        }
        return C2298v0.m9600b(c2298v0, null, null, null, arrayList, !arrayList.isEmpty() && XXPermissions.isGrantedPermissions(context, arrayList), 7, null);
    }
}
