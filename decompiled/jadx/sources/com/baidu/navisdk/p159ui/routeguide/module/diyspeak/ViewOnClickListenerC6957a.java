package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.a */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6957a extends DialogC4521a implements View.OnClickListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    private TextView f33876a;

    /* JADX INFO: renamed from: b */
    private ImageView f33877b;

    /* JADX INFO: renamed from: c */
    private String f33878c;

    /* JADX INFO: renamed from: d */
    private HandlerC7426a f33879d;

    /* JADX INFO: renamed from: e */
    private Runnable f33880e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC6957a.this.dismiss();
        }
    }

    public ViewOnClickListenerC6957a(Activity activity) {
        super(activity, C4662R.style.AnchorTipsDialog);
        this.f33878c = null;
        this.f33879d = new HandlerC7426a();
        this.f33880e = new a();
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_anchor_tips_dialog, null);
        setContentView(viewInflate);
        this.f33876a = (TextView) findViewById(C4662R.id.anchor_tips_tx);
        viewInflate.setOnClickListener(this);
        this.f33877b = (ImageView) findViewById(C4662R.id.anchor_arrow_iv);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setBackgroundDrawableResource(R.color.transparent);
        attributes.width = -2;
        attributes.height = -2;
        attributes.y = C7080b.m37804d(C4662R.dimen.navi_dimens_99dp);
        attributes.x = C7080b.m37804d(C4662R.dimen.navi_dimens_15dp);
        window.setAttributes(attributes);
        window.setGravity(51);
        setCarLifeDialogGravity(51);
    }

    /* JADX INFO: renamed from: a */
    public void m36905a(View view) {
        int left = view.getLeft() + ((view.getRight() - view.getLeft()) / 2);
        int iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_21dp);
        C6378a c6378a = C6378a.f29433a;
        if (left <= c6378a.m31101e() / 2) {
            ((LinearLayout.LayoutParams) this.f33877b.getLayoutParams()).leftMargin = left - iM37804d;
            setCarLifeDialogGravity(51);
        } else {
            getWindow().setGravity(53);
            setCarLifeDialogGravity(53);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f33877b.getLayoutParams();
            layoutParams.gravity = 5;
            layoutParams.rightMargin = (c6378a.m31101e() - left) - iM37804d;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f33879d.removeCallbacksAndMessages(null);
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        this.f33879d.postDelayed(this.f33880e, 5000L);
    }

    /* JADX INFO: renamed from: a */
    public void m36906a(String str) {
        this.f33878c = str;
        this.f33876a.setText(str);
    }
}
