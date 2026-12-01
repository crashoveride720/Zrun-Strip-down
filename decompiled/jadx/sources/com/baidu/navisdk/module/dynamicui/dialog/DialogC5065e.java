package com.baidu.navisdk.module.dynamicui.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4757e;
import com.baidu.navisdk.module.dynamicui.talos.C5077b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.skyeye.event.C6441f;
import com.baidu.navisdk.skyeye.event.C6442g;
import com.baidu.talos.TalosManager;
import com.baidu.talos.playground.container.BMTalosRootContainer;
import com.baidu.talos.view.Container;
import com.baidu.talos.view.TalosContainerViewInitParams;
import com.p259uc.crashsdk.export.CrashStatKey;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.e */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC5065e extends DialogC4521a {

    /* JADX INFO: renamed from: g */
    public static boolean f24479g = false;

    /* JADX INFO: renamed from: a */
    private FrameLayout f24480a;

    /* JADX INFO: renamed from: b */
    private C5077b f24481b;

    /* JADX INFO: renamed from: c */
    private BMTalosRootContainer f24482c;

    /* JADX INFO: renamed from: d */
    private BMTalosRootContainer.OnEventListener f24483d;

    /* JADX INFO: renamed from: e */
    private Container.StateListener f24484e;

    /* JADX INFO: renamed from: f */
    private C4751a.a f24485f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.e$a */
    public class a implements BMTalosRootContainer.OnEventListener {
        public a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.e$b */
    public class b implements Container.StateListener {
        public b() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.e$c */
    public class c implements C4751a.a {
        public c() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4757e) {
                if (((C4757e) obj).f22418b == C4757e.a.START) {
                    DialogC5065e.this.dismiss();
                }
            } else if (obj instanceof C6441f) {
                DialogC5065e.this.dismiss();
            } else if ((obj instanceof C6442g) && ((C6442g) obj).f29735a == 256) {
                DialogC5065e.this.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.e$d */
    public class d implements DialogInterface.OnShowListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            DialogC5065e.f24479g = true;
            DialogC5065e.this.m23323c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.e$e */
    public class e implements DialogInterface.OnDismissListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            DialogC5065e.f24479g = false;
            DialogC5065e.this.m23324d();
        }
    }

    public DialogC5065e(Context context, C5077b c5077b) {
        super(context);
        this.f24483d = new a();
        this.f24484e = new b();
        this.f24485f = new c();
        this.f24481b = c5077b;
        m23319a();
        m23321b();
        setOnShowListener(new d());
        setOnDismissListener(new e());
    }

    /* JADX INFO: renamed from: a */
    private void m23319a() {
        getWindow().setLayout(-1, -1);
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        getWindow().getDecorView().setMinimumWidth(CrashStatKey.STATS_REPORT_FINISHED);
        setCanceledOnTouchOutside(true);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        if (Build.VERSION.SDK_INT >= 28) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23321b() {
        this.f24482c = TalosManager.getTalosContainerViewManager().createTalosContainer(C4665a.m20958c().m20961b(), new TalosContainerViewInitParams.Builder().packageName(this.f24481b.m23364b()).moudleName(this.f24481b.m23362a()).stateListener(this.f24484e).keepLoading(false).build(), new Bundle());
        View viewM37781a = C7080b.m37781a(getContext(), C4662R.layout.bnav_talos_dialog);
        setContentView(viewM37781a);
        FrameLayout frameLayout = (FrameLayout) viewM37781a.findViewById(C4662R.id.container);
        this.f24480a = frameLayout;
        frameLayout.addView(this.f24482c);
        this.f24482c.setEventListener(this.f24483d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m23323c() {
        C4751a.m21395a().m21400a(this.f24485f, C4757e.class, C6441f.class, C6442g.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m23324d() {
        C4751a.m21395a().m21399a(this.f24485f);
    }
}
