package com.baidu.navisdk.ugc.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.video.InterfaceC6626a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6473g {

    /* JADX INFO: renamed from: a */
    private DialogC6467a f29905a;

    /* JADX INFO: renamed from: b */
    private ViewOnClickListenerC6470d f29906b;

    /* JADX INFO: renamed from: c */
    private DialogC6469c f29907c;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.g$a */
    public class a implements DialogInterface.OnCancelListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C6473g.this.m31606c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.g$b */
    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcDialogController", "onDismiss: ");
            }
            C6473g.this.f29906b = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.g$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static final C6473g f29910a = new C6473g(null);
    }

    private C6473g() {
        this.f29905a = null;
        this.f29906b = null;
        this.f29907c = null;
    }

    /* JADX INFO: renamed from: e */
    public static C6473g m31595e() {
        return c.f29910a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31604a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcDialogController", "isPicChooseActivityResult: " + i10 + SystemInfoUtil.COMMA + this.f29906b);
        }
        ViewOnClickListenerC6470d viewOnClickListenerC6470d = this.f29906b;
        return viewOnClickListenerC6470d != null && viewOnClickListenerC6470d.m31593a(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m31605b() {
        DialogC6469c dialogC6469c = this.f29907c;
        if (dialogC6469c != null) {
            dialogC6469c.hide();
            this.f29907c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m31606c() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("dismissPicChooseDialog ");
        }
        ViewOnClickListenerC6470d viewOnClickListenerC6470d = this.f29906b;
        if (viewOnClickListenerC6470d != null) {
            viewOnClickListenerC6470d.dismiss();
            this.f29906b = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m31607d() {
        ViewOnClickListenerC6470d viewOnClickListenerC6470d = this.f29906b;
        return viewOnClickListenerC6470d != null && viewOnClickListenerC6470d.isShowing();
    }

    public /* synthetic */ C6473g(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public void m31601a(Activity activity, C6468b c6468b) {
        DialogC6467a dialogC6467a = new DialogC6467a(activity, c6468b);
        this.f29905a = dialogC6467a;
        dialogC6467a.show();
    }

    /* JADX INFO: renamed from: a */
    public void m31596a() {
        DialogC6467a dialogC6467a = this.f29905a;
        if (dialogC6467a != null) {
            dialogC6467a.dismiss();
            this.f29905a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31598a(Activity activity, int i10, InterfaceC6526b interfaceC6526b, int i11) {
        m31599a(activity, i10, interfaceC6526b, null, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m31599a(Activity activity, int i10, InterfaceC6526b interfaceC6526b, InterfaceC6626a interfaceC6626a, int i11) {
        m31600a(activity, i10, interfaceC6526b, interfaceC6626a, null, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m31600a(Activity activity, int i10, InterfaceC6526b interfaceC6526b, InterfaceC6626a interfaceC6626a, InterfaceC6527c interfaceC6527c, int i11) {
        if (activity == null) {
            return;
        }
        ViewOnClickListenerC6470d viewOnClickListenerC6470d = new ViewOnClickListenerC6470d(activity, i10, i11);
        this.f29906b = viewOnClickListenerC6470d;
        viewOnClickListenerC6470d.m31590a(interfaceC6526b);
        this.f29906b.m31592a(interfaceC6626a);
        this.f29906b.m31591a(interfaceC6527c);
        this.f29906b.setOnCancelListener(new a());
        this.f29906b.setOnDismissListener(new b());
        this.f29906b.show();
    }

    /* JADX INFO: renamed from: a */
    public void m31597a(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcDialogController", "onPicChooseActivityResult: " + i10 + SystemInfoUtil.COMMA + i11);
        }
        ViewOnClickListenerC6470d viewOnClickListenerC6470d = this.f29906b;
        if (viewOnClickListenerC6470d != null) {
            viewOnClickListenerC6470d.m31589a(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31603a(InterfaceC6526b interfaceC6526b) {
        ViewOnClickListenerC6470d viewOnClickListenerC6470d = this.f29906b;
        if (viewOnClickListenerC6470d != null) {
            viewOnClickListenerC6470d.m31590a(interfaceC6526b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31602a(Activity activity, String str, View.OnClickListener onClickListener) {
        if (this.f29907c == null) {
            this.f29907c = new DialogC6469c(activity);
        }
        this.f29907c.m31570a(onClickListener);
        this.f29907c.m31571a(str);
        if (this.f29907c.isShowing()) {
            return;
        }
        this.f29907c.show();
    }
}
