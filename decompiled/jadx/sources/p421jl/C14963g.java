package p421jl;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.view.View;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.zijun.zrun.R;
import com.zijun.zrun.core.services.SliderVerificationReminderService;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17779z0;
import p683vj.C19531e;
import p789zl.C21271a;
import p789zl.C21275b0;
import p789zl.C21286f;
import p789zl.C21295i;
import p789zl.C21328y0;

/* JADX INFO: renamed from: jl.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14963g {

    /* JADX INFO: renamed from: a */
    public static final C14963g f81212a = new C14963g();

    /* JADX INFO: renamed from: b */
    public static MessageDialog f81213b;

    /* JADX INFO: renamed from: c */
    public static volatile boolean f81214c;

    /* JADX INFO: renamed from: a */
    public static boolean m77454a(MessageDialog messageDialog, View view) {
        C21275b0.f103086a.m99175p("chat_autostart_never", Boolean.TRUE);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77455b(boolean z10, Activity activity, MessageDialog messageDialog, View view) {
        f81214c = true;
        if (z10) {
            f81212a.m77464k(activity);
            return false;
        }
        C21286f.f103108a.m99201b(activity);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m77456c(Activity activity, MessageDialog messageDialog, View view) {
        f81212a.m77465l(activity);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m77457d(MessageDialog messageDialog, View view) {
        C21275b0.f103086a.m99175p("chat_autostart_handled", Boolean.TRUE);
        C19531e.m93722s(C17709h.m86336c("/app/AutoStartGuideActivity"), null, null, 3, null);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static void m77458e(Activity activity, int i10) {
        f81212a.m77460g(activity, i10 + 1);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m77459f(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m77460g(final Activity activity, final int i10) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        MessageDialog messageDialog = f81213b;
        if (messageDialog == null || !messageDialog.isShow()) {
            if (SliderVerificationReminderService.f69703a.m67048q()) {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("滑块验证会话进行中，权限弹窗推迟（下次绑定成功边沿再检）", new Object[0]);
                return;
            }
            if (!C17779z0.f91531a.m87005m()) {
                if (m77466m(activity)) {
                    return;
                }
                m77465l(activity);
            } else if (i10 >= 5) {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("OTA 弹窗持续在飞，本次检查放弃（下次绑定成功边沿再检）", new Object[0]);
            } else {
                activity.getWindow().getDecorView().postDelayed(new Runnable() { // from class: jl.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        C14963g.m77458e(activity, i10);
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m77461h() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        return bArrM99168c.length >= 8 && C21328y0.f103277a.m99412h(bArrM99168c, 63) == 1;
    }

    /* JADX INFO: renamed from: i */
    public final void m77462i(Activity activity) {
        activity.getClass();
        if (C21295i.f103124a.m99217c()) {
            if (!m77461h()) {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("设备未声明聊天助手能力（bit63=0），跳过权限检查链", new Object[0]);
            } else {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("绑定成功边沿，开始必备权限检查链", new Object[0]);
                m77460g(activity, 0);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m77463j(Activity activity) {
        activity.getClass();
        if (C21295i.f103124a.m99217c() && f81214c) {
            f81214c = false;
            if (!m77461h()) {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("设备未声明聊天助手能力（bit63=0），放弃设置返回重检", new Object[0]);
            } else {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("从设置页返回，重检权限状态", new Object[0]);
                m77460g(activity, 0);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m77464k(Activity activity) {
        try {
            try {
                activity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + activity.getPackageName())));
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("ChatPermGuard").mo80955c(e10, "open overlay settings failed", new Object[0]);
            }
        } catch (Exception unused) {
            activity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + activity.getPackageName())));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m77465l(Activity activity) {
        if (C21271a.f103065a.m99132b()) {
            C21275b0 c21275b0 = C21275b0.f103086a;
            if (C21275b0.m99160b(c21275b0, "chat_autostart_never", false, 2, null) || C21275b0.m99160b(c21275b0, "chat_autostart_handled", false, 2, null)) {
                return;
            }
            C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("弹自启动引导", new Object[0]);
            MessageDialog cancelButton = MessageDialog.build().setTitle(R.string.chat_perm_autostart_title).setMessage(R.string.chat_perm_autostart_message).setOkButton(R.string.chat_perm_autostart_go, new OnDialogButtonClickListener() { // from class: jl.d
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C14963g.m77457d((MessageDialog) baseDialog, view);
                }
            }).setOtherButton(R.string.chat_perm_autostart_never, new OnDialogButtonClickListener() { // from class: jl.e
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C14963g.m77454a((MessageDialog) baseDialog, view);
                }
            }).setCancelButton(R.string.common_cancel, new OnDialogButtonClickListener() { // from class: jl.f
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C14963g.m77459f((MessageDialog) baseDialog, view);
                }
            });
            f81213b = cancelButton;
            cancelButton.show();
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m77466m(final Activity activity) {
        boolean zCanDrawOverlays = Settings.canDrawOverlays(activity);
        final boolean z10 = !zCanDrawOverlays;
        boolean zM99200a = C21286f.f103108a.m99200a(activity);
        boolean z11 = !zM99200a;
        if (zCanDrawOverlays && zM99200a) {
            return false;
        }
        C15836a.f84054a.m80962q("ChatPermGuard").mo80953a("必备权限缺失：needOverlay=" + z10 + ", needBattery=" + z11, new Object[0]);
        MessageDialog cancelButton = MessageDialog.build().setTitle(R.string.chat_perm_required_title).setMessage(!zCanDrawOverlays ? R.string.chat_perm_required_message_both : R.string.chat_perm_required_message_battery).setOkButton(R.string.chat_perm_go, new OnDialogButtonClickListener() { // from class: jl.b
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C14963g.m77455b(z10, activity, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(R.string.chat_perm_later, new OnDialogButtonClickListener() { // from class: jl.c
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C14963g.m77456c(activity, (MessageDialog) baseDialog, view);
            }
        });
        f81213b = cancelButton;
        cancelButton.show();
        return true;
    }
}
