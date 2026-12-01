package p789zl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p467lq.C15836a;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20238t;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: zl.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C21277c {

    /* JADX INFO: renamed from: a */
    public static final C21277c f103088a = new C21277c();

    /* JADX INFO: renamed from: b */
    public static final Map<String, List<String>> f103089b = C20795m0.m97645k(C20238t.m95628a("Xiaomi", C20803r.m97728o("com.miui.securitycenter/com.miui.permcenter.autostart.AutoStartManagementActivity", "com.miui.securitycenter")), C20238t.m95628a("samsung", C20803r.m97728o("com.samsung.android.sm_cn/com.samsung.android.sm.ui.ram.AutoRunActivity", "com.samsung.android.sm_cn/com.samsung.android.sm.ui.appmanagement.AppManagementActivity", "com.samsung.android.sm_cn/com.samsung.android.sm.ui.cstyleboard.SmartManagerDashBoardActivity", "com.samsung.android.sm_cn/.ui.ram.RamActivity", "com.samsung.android.sm_cn/.app.dashboard.SmartManagerDashBoardActivity", "com.samsung.android.sm/com.samsung.android.sm.ui.ram.AutoRunActivity", "com.samsung.android.sm/com.samsung.android.sm.ui.appmanagement.AppManagementActivity", "com.samsung.android.sm/com.samsung.android.sm.ui.cstyleboard.SmartManagerDashBoardActivity", "com.samsung.android.sm/.ui.ram.RamActivity", "com.samsung.android.sm/.app.dashboard.SmartManagerDashBoardActivity", "com.samsung.android.lool/com.samsung.android.sm.ui.battery.BatteryActivity", "com.samsung.android.sm_cn", "com.samsung.android.sm")), C20238t.m95628a("HUAWEI", C20803r.m97728o("com.huawei.systemmanager/.startupmgr.ui.StartupNormalAppListActivity", "com.huawei.systemmanager/.appcontrol.activity.StartupAppControlActivity", "com.huawei.systemmanager/.optimize.process.ProtectActivity", "com.huawei.systemmanager/.optimize.bootstart.BootStartActivity", "com.huawei.systemmanager")), C20238t.m95628a("honor", C20803r.m97728o("com.hihonor.systemmanager/.startupmgr.ui.StartupNormalAppListActivity", "com.hihonor.systemmanager/.appcontrol.activity.StartupAppControlActivity", "com.hihonor.systemmanager/.optimize.process.ProtectActivity", "com.hihonor.systemmanager/.optimize.bootstart.BootStartActivity", "com.hihonor.systemmanager")), C20238t.m95628a("vivo", C20803r.m97728o("com.vivo.permissionmanager/.activity.BgStartUpManagerActivity", "com.iqoo.secure/.ui.phoneoptimize.BgStartUpManager", "com.iqoo.secure/.safeguard.PurviewTabActivity", "com.iqoo.secure", "com.vivo.permissionmanager")), C20238t.m95628a("Meizu", C20803r.m97728o("com.meizu.safe/.permission.SmartBGActivity", "com.meizu.safe/.permission.PermissionMainActivity", "com.meizu.safe")), C20238t.m95628a("OPPO", C20803r.m97728o("com.coloros.safecenter/.startupapp.StartupAppListActivity", "com.coloros.safecenter/.permission.startup.StartupAppListActivity", "com.oppo.safe/.permission.startup.StartupAppListActivity", "com.coloros.oppoguardelf/com.coloros.powermanager.fuelgaue.PowerUsageModelActivity", "com.coloros.safecenter/com.coloros.privacypermissionsentry.PermissionTopActivity", "com.coloros.safecenter", "com.oppo.safe", "com.coloros.oppoguardelf")), C20238t.m95628a("oneplus", C20803r.m97728o("com.oneplus.security/.chainlaunch.view.ChainLaunchAppListActivity", "com.oneplus.security")), C20238t.m95628a("letv", C20803r.m97728o("com.letv.android.letvsafe/.AutobootManageActivity", "com.letv.android.letvsafe/.BackgroundAppManageActivity", "com.letv.android.letvsafe")), C20238t.m95628a("zte", C20803r.m97728o("com.zte.heartyservice/.autorun.AppAutoRunManager", "com.zte.heartyservice")), C20238t.m95628a("F", C20803r.m97728o("com.gionee.softmanager/.MainActivity", "com.gionee.softmanager")), C20238t.m95628a("smartisanos", C20803r.m97728o("com.smartisanos.security/.invokeHistory.InvokeHistoryActivity", "com.smartisanos.security")), C20238t.m95628a("360", C20803r.m97728o("com.yulong.android.coolsafe/.ui.activity.autorun.AutoRunListActivity", "com.yulong.android.coolsafe")), C20238t.m95628a("ulong", C20803r.m97728o("com.yulong.android.coolsafe/.ui.activity.autorun.AutoRunListActivity", "com.yulong.android.coolsafe")), C20238t.m95628a("coolpad", C20803r.m97728o("com.yulong.android.security/com.yulong.android.seccenter.tabbarmain", "com.yulong.android.security")), C20238t.m95628a("lenovo", C20803r.m97728o("com.lenovo.security/.purebackground.PureBackgroundActivity", "com.lenovo.security")), C20238t.m95628a("htc", C20803r.m97728o("com.htc.pitroad/.landingpage.activity.LandingPageActivity", "com.htc.pitroad")), C20238t.m95628a("asus", C20803r.m97728o("com.asus.mobilemanager/.MainActivity", "com.asus.mobilemanager")));

    /* JADX INFO: renamed from: a */
    public final void m99179a(Context context) {
        Object next;
        context.getClass();
        C15836a.f84054a.m80962q("AutoStartPermissionUtil").mo80953a("当前手机厂商: " + Build.MANUFACTURER, new Object[0]);
        Iterator<T> it = f103089b.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C19606c0.m93815H(Build.MANUFACTURER, (String) ((Map.Entry) next).getKey(), true));
        Map.Entry entry = (Map.Entry) next;
        List list = entry != null ? (List) entry.getValue() : null;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (m99180b(context, (String) it2.next())) {
                    return;
                }
            }
        }
        try {
            Intent data = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").addFlags(268435456).setData(Uri.fromParts("package", context.getPackageName(), null));
            data.getClass();
            context.startActivity(data);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AutoStartPermissionUtil").mo80955c(e10, "打开应用详情设置页失败，退到系统设置首页", new Object[0]);
            try {
                context.startActivity(new Intent("android.settings.SETTINGS").addFlags(268435456));
            } catch (Exception e11) {
                C15836a.f84054a.m80962q("AutoStartPermissionUtil").mo80955c(e11, "打开系统设置首页失败", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m99180b(Context context, String str) {
        try {
            Intent component = C19614g0.m93895a0(str, WatchConstant.FAT_FS_ROOT, false, 2, null) ? new Intent().addFlags(268435456).setComponent(ComponentName.unflattenFromString(str)) : context.getPackageManager().getLaunchIntentForPackage(str);
            if (component == null) {
                return false;
            }
            context.startActivity(component);
            C15836a.f84054a.m80962q("AutoStartPermissionUtil").mo80953a("打开自启动管理页成功: " + str, new Object[0]);
            return true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AutoStartPermissionUtil").mo80953a("自启动候选入口不可用: " + str + ", " + e10.getMessage(), new Object[0]);
            return false;
        }
    }
}
