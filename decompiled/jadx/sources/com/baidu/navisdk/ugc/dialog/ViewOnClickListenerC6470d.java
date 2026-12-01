package com.baidu.navisdk.ugc.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.module.C6528a;
import com.baidu.navisdk.ugc.video.C6628c;
import com.baidu.navisdk.ugc.video.InterfaceC6626a;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.hjq.permissions.Permission;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.d */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6470d extends DialogC6472f implements View.OnClickListener {

    /* JADX INFO: renamed from: l */
    private static final String f29888l = C7285q0.m38240j().m38250f() + "/ugc_camera_temp.jpg";

    /* JADX INFO: renamed from: c */
    private TextView f29889c;

    /* JADX INFO: renamed from: d */
    private TextView f29890d;

    /* JADX INFO: renamed from: e */
    private TextView f29891e;

    /* JADX INFO: renamed from: f */
    private TextView f29892f;

    /* JADX INFO: renamed from: g */
    private Activity f29893g;

    /* JADX INFO: renamed from: h */
    private InterfaceC6526b f29894h;

    /* JADX INFO: renamed from: i */
    private InterfaceC6626a f29895i;

    /* JADX INFO: renamed from: j */
    private final int f29896j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6527c f29897k;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.d$a */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            ViewOnClickListenerC6470d.this.m31590a((InterfaceC6526b) null);
            ViewOnClickListenerC6470d.this.f29895i = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.d$b */
    public class b implements C7289s0.b {
        public b() {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("clickRecordVideo onPermissionResult, requestCode: ");
                sb2.append(i10);
                sb2.append(",accepted: ");
                sb2.append(z10);
                sb2.append(", deniedPermissions: ");
                sb2.append(arrayList != null ? arrayList.toString() : "null");
                enumC7268i.m38122e("UgcModule_PicDialog", sb2.toString());
            }
            if (i10 != 3005) {
                return;
            }
            ViewOnClickListenerC6470d viewOnClickListenerC6470d = ViewOnClickListenerC6470d.this;
            if (z10) {
                viewOnClickListenerC6470d.m31588i();
            } else {
                viewOnClickListenerC6470d.dismiss();
                ViewOnClickListenerC6470d.this.m31577a(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.d$c */
    public class c implements C7289s0.b {
        public c() {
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
                enumC7268i.m38122e("UgcModule_PicDialog", sb2.toString());
            }
            if (i10 == 3004) {
                if (z10) {
                    ViewOnClickListenerC6470d.this.m31581c();
                } else {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有照相机权限，请打开后重试");
                    ViewOnClickListenerC6470d.this.dismiss();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.d$d */
    public class d implements C7289s0.b {
        public d() {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("openGallery onPermissionResult, requestCode: ");
                sb2.append(i10);
                sb2.append(",accepted: ");
                sb2.append(z10);
                sb2.append(", deniedPermissions: ");
                sb2.append(arrayList != null ? arrayList.toString() : "null");
                enumC7268i.m38122e("UgcModule_PicDialog", sb2.toString());
            }
            if (i10 == 3010) {
                if (z10) {
                    ViewOnClickListenerC6470d.this.m31578b();
                } else {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有相册权限，请打开后重试");
                    ViewOnClickListenerC6470d.this.dismiss();
                }
            }
        }
    }

    public ViewOnClickListenerC6470d(Activity activity, int i10, int i11) {
        super(activity, C4662R.style.BNDialog);
        this.f29889c = null;
        this.f29890d = null;
        this.f29891e = null;
        this.f29892f = null;
        this.f29894h = null;
        this.f29895i = null;
        if ((i10 & 256) == 256 && !C6628c.m33315d() && (i10 = i10 ^ 256) == 0) {
            i10 = 16;
        }
        this.f29893g = activity;
        this.f29896j = i10;
        this.f29903a = i11 != 1;
        if ((i10 == 1 && i11 != 5) || i10 == 16 || i10 == 256) {
            m31579b(i10);
            return;
        }
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_ugc_report_pic_choose_dialog, null);
        if (viewInflate == null) {
            return;
        }
        this.f29892f = (TextView) viewInflate.findViewById(C4662R.id.choose_video_btn);
        this.f29889c = (TextView) viewInflate.findViewById(C4662R.id.choose_camera_btn);
        this.f29890d = (TextView) viewInflate.findViewById(C4662R.id.choose_album_btn);
        this.f29891e = (TextView) viewInflate.findViewById(C4662R.id.choose_pic_cancel_btn);
        if ((i10 & 256) != 256 || !C4820j.m21710e()) {
            this.f29892f.setVisibility(8);
            viewInflate.findViewById(C4662R.id.choose_video_line).setVisibility(8);
        }
        if ((i10 & 1) != 1) {
            this.f29889c.setVisibility(8);
            viewInflate.findViewById(C4662R.id.choose_camera_line).setVisibility(8);
        }
        if ((i10 & 16) != 16) {
            this.f29890d.setVisibility(8);
            viewInflate.findViewById(C4662R.id.choose_camera_line).setVisibility(8);
        }
        setContentView(viewInflate);
        m31585f();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            setCarLifeDialogGravity(80);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m31578b() {
        if (this.f29893g != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_PicDialog", "gallery: ");
            }
            InterfaceC6527c interfaceC6527c = this.f29897k;
            if (interfaceC6527c != null) {
                interfaceC6527c.mo32105a(true);
            }
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            Activity activity = this.f29893g;
            if (activity != null) {
                activity.startActivityForResult(intent, 4100);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m31581c() {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", C6528a.m32510a(new File(f29888l)));
        if (this.f29893g != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_PicDialog", "goToCapture");
            }
            try {
                this.f29893g.startActivityForResult(intent, 4098);
                InterfaceC6527c interfaceC6527c = this.f29897k;
                if (interfaceC6527c != null) {
                    interfaceC6527c.mo32105a(true);
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("UgcModule_PicDialog", "goToCapture exception: " + e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m31583d() {
        return C7287r0.m38267a(getContext(), Permission.CAMERA);
    }

    /* JADX INFO: renamed from: e */
    private boolean m31584e() {
        return C7287r0.m38267a(getContext(), Permission.RECORD_AUDIO);
    }

    /* JADX INFO: renamed from: f */
    private void m31585f() {
        TextView textView = this.f29889c;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.f29890d;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = this.f29891e;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        TextView textView4 = this.f29892f;
        if (textView4 != null) {
            textView4.setOnClickListener(this);
        }
        setOnDismissListener(new a());
    }

    /* JADX INFO: renamed from: g */
    private void m31586g() {
        if (C7287r0.m38267a(getContext(), Permission.CAMERA)) {
            m31581c();
        } else {
            C7289s0.m38274b().m38276a(VoiceErrorCode.LLM_RATE_LIMITED, new c());
        }
    }

    /* JADX INFO: renamed from: h */
    private void m31587h() {
        if (Build.VERSION.SDK_INT < 33) {
            m31578b();
        } else if (C7287r0.m38267a(getContext(), Permission.READ_MEDIA_IMAGES) || C7287r0.m38267a(getContext(), Permission.READ_MEDIA_VIDEO)) {
            m31578b();
        } else {
            C7289s0.m38274b().m38276a(3010, new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m31588i() {
        InterfaceC6626a interfaceC6626a = this.f29895i;
        if (interfaceC6626a != null) {
            interfaceC6626a.mo33300a(this.f29893g, 4105);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31589a(int i10, int i11, Intent intent) {
        InterfaceC6626a interfaceC6626a;
        C7265g0.a aVarM38087a = null;
        if (i10 == 4100) {
            if (i11 == -1 && intent != null) {
                try {
                    aVarM38087a = C7265g0.m38086a(this.f29893g.getContentResolver(), intent.getData());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            InterfaceC6526b interfaceC6526b = this.f29894h;
            if (aVarM38087a != null) {
                if (interfaceC6526b != null) {
                    interfaceC6526b.mo32129a(aVarM38087a);
                    return;
                }
                return;
            } else {
                if (interfaceC6526b != null) {
                    interfaceC6526b.mo32130a("异常");
                    return;
                }
                return;
            }
        }
        if (i10 != 4098) {
            if (i10 != 4105 || (interfaceC6626a = this.f29895i) == null) {
                return;
            }
            interfaceC6626a.mo33299a(i11, intent);
            return;
        }
        if (i11 == -1) {
            try {
                String str = f29888l;
                aVarM38087a = C7265g0.m38087a(this.f29893g.getContentResolver(), C6528a.m32510a(new File(str)), str);
            } catch (Exception e11) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("UgcModule_PicDialog", "carema result exception:" + e11);
                }
            }
        }
        InterfaceC6526b interfaceC6526b2 = this.f29894h;
        if (aVarM38087a != null) {
            if (interfaceC6526b2 != null) {
                interfaceC6526b2.mo32129a(aVarM38087a);
            }
        } else if (interfaceC6526b2 != null) {
            interfaceC6526b2.mo32130a("异常");
        }
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        InterfaceC6527c interfaceC6527c = this.f29897k;
        if (interfaceC6527c != null) {
            interfaceC6527c.mo32105a(false);
            this.f29897k = null;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PicDialog", "dismiss: ");
            enumC7268i.m38124f();
        }
        this.f29893g = null;
        this.f29894h = null;
        this.f29895i = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.choose_camera_btn) {
            m31579b(1);
            return;
        }
        if (id2 == C4662R.id.choose_album_btn) {
            m31579b(16);
        } else if (id2 == C4662R.id.choose_pic_cancel_btn) {
            dismiss();
        } else if (id2 == C4662R.id.choose_video_btn) {
            m31579b(256);
        }
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
    }

    /* JADX INFO: renamed from: b */
    private void m31579b(int i10) {
        if (i10 == 1) {
            m31586g();
        } else if (i10 == 16) {
            m31587h();
        } else {
            if (i10 != 256) {
                return;
            }
            m31574a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31590a(InterfaceC6526b interfaceC6526b) {
        this.f29894h = interfaceC6526b;
    }

    /* JADX INFO: renamed from: a */
    public void m31591a(InterfaceC6527c interfaceC6527c) {
        this.f29897k = interfaceC6527c;
    }

    /* JADX INFO: renamed from: a */
    public void m31592a(InterfaceC6626a interfaceC6626a) {
        if ((this.f29896j & 256) == 256) {
            this.f29895i = interfaceC6626a;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31574a() {
        boolean zM31583d = m31583d();
        boolean zM31584e = m31584e();
        if (zM31584e && zM31583d) {
            m31588i();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!zM31583d) {
            arrayList.add(Permission.CAMERA);
        }
        if (!zM31584e) {
            arrayList.add(Permission.RECORD_AUDIO);
        }
        C7289s0.m38274b().m38277a(VoiceErrorCode.LLM_INVALID_REQUEST, (String[]) arrayList.toArray(new String[0]), new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31577a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 2) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_record_video_auth_tip));
        } else if (Permission.RECORD_AUDIO.equals(arrayList.get(0))) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有麦克风权限，请打开后重试");
        } else {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有照相机权限，请打开后重试");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31593a(int i10) {
        return i10 == 4105 || i10 == 4098 || i10 == 4100;
    }
}
