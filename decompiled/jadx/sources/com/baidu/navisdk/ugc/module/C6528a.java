package com.baidu.navisdk.ugc.module;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.hjq.permissions.Permission;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.module.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6528a {

    /* JADX INFO: renamed from: b */
    private static final String f30648b = C7285q0.m38240j().m38250f() + "/ugc_camera_temp.jpg";

    /* JADX INFO: renamed from: a */
    private InterfaceC6526b f30649a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.module.a$a */
    public class a implements C7289s0.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f30650a;

        public a(Activity activity) {
            this.f30650a = activity;
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("openCamera onPermissionResult, requestCode: ");
                sb2.append(i10);
                sb2.append(",accepted: ");
                sb2.append(z10);
                sb2.append(", deniedPermissions: ");
                sb2.append(arrayList != null ? arrayList.toString() : "null");
                enumC7268i.m38122e("CameraFunc", sb2.toString());
            }
            if (i10 == 3004) {
                if (z10) {
                    C6528a.this.m32513b(this.f30650a);
                    return;
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有照相机权限，请打开后重试");
                if (C6528a.this.f30649a != null) {
                    C6528a.this.f30649a.mo32130a("没有权限");
                }
            }
        }
    }

    public C6528a(InterfaceC6526b interfaceC6526b) {
        this.f30649a = interfaceC6526b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m32513b(Activity activity) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", m32510a(new File(f30648b)));
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CameraFunc", "goToCapture");
        }
        try {
            activity.startActivityForResult(intent, 4098);
        } catch (Exception e10) {
            if (EnumC7268i.UGC.m38117c()) {
                EnumC7268i.UGC.m38116c("CameraFunc", "goToCapture exception: " + e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32515a(int i10, int i11, Intent intent, Activity activity) {
        if (i10 == 4098) {
            C7265g0.a aVarM38088a = null;
            if (i11 == -1) {
                try {
                    String str = f30648b;
                    aVarM38088a = C7265g0.m38088a(activity.getContentResolver(), m32510a(new File(str)), str, ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels());
                } catch (Exception e10) {
                    EnumC7268i enumC7268i = EnumC7268i.UGC;
                    if (enumC7268i.m38117c()) {
                        enumC7268i.m38116c("CameraFunc", "carema result exception: " + e10.toString());
                    }
                }
            }
            InterfaceC6526b interfaceC6526b = this.f30649a;
            if (aVarM38088a != null) {
                if (interfaceC6526b != null) {
                    interfaceC6526b.mo32129a(aVarM38088a);
                }
            } else if (interfaceC6526b != null) {
                interfaceC6526b.mo32130a("异常");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32516a(Activity activity) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CameraFunc", "openCamera(), activity = " + activity);
        }
        if (activity == null) {
            return;
        }
        if (!C7287r0.m38267a(activity, Permission.CAMERA)) {
            C7289s0.m38274b().m38276a(VoiceErrorCode.LLM_RATE_LIMITED, new a(activity));
            return;
        }
        m32513b(activity);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CameraFunc", "openCamera(), activity = " + activity);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Uri m32510a(File file) {
        String str;
        if (C4820j.m21710e()) {
            str = C4665a.m20958c().m20959a().getPackageName() + ".provider";
        } else {
            str = C4665a.m20958c().m20959a().getPackageName() + ".bnav_provider";
        }
        return FileProvider.getUriForFile(C4665a.m20958c().m20959a(), str, file);
    }

    /* JADX INFO: renamed from: a */
    public boolean m32517a(int i10) {
        return i10 == 4098;
    }

    /* JADX INFO: renamed from: a */
    public void m32514a() {
        this.f30649a = null;
    }
}
