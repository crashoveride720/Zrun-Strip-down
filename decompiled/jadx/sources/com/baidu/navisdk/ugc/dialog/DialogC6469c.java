package com.baidu.navisdk.ugc.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ScrollView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.c */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC6469c extends DialogC6472f {

    /* JADX INFO: renamed from: c */
    private final Context f29881c;

    /* JADX INFO: renamed from: d */
    private View f29882d;

    /* JADX INFO: renamed from: e */
    private View f29883e;

    /* JADX INFO: renamed from: f */
    private TextView f29884f;

    /* JADX INFO: renamed from: g */
    private final ScrollView f29885g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.c$a */
    public static final class a implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewTreeObserver f29887b;

        public a(ViewTreeObserver viewTreeObserver) {
            this.f29887b = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            int measuredHeight = DialogC6469c.this.m31569a().getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = DialogC6469c.this.m31572b().getLayoutParams();
            int iDip2px = ScreenUtil.getInstance().dip2px(290);
            if (measuredHeight < iDip2px) {
                layoutParams.height = measuredHeight;
            } else {
                layoutParams.height = iDip2px;
            }
            DialogC6469c.this.m31572b().setLayoutParams(layoutParams);
            if (this.f29887b.isAlive()) {
                this.f29887b.removeOnDrawListener(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC6469c(Context context) {
        super(context, C4662R.style.BNDialog);
        context.getClass();
        this.f29881c = context;
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_description_dialog, null);
        viewInflate.getClass();
        this.f29882d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C4662R.id.close_icon);
        viewFindViewById.getClass();
        this.f29883e = viewFindViewById;
        View viewFindViewById2 = this.f29882d.findViewById(C4662R.id.description_detail_content);
        viewFindViewById2.getClass();
        this.f29884f = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.f29882d.findViewById(C4662R.id.description_scrollview);
        viewFindViewById3.getClass();
        ScrollView scrollView = (ScrollView) viewFindViewById3;
        this.f29885g = scrollView;
        setContentView(this.f29882d);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setCarLifeDialogGravity(80);
        Window window2 = getWindow();
        WindowManager.LayoutParams attributes = window2 != null ? window2.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        Window window3 = getWindow();
        WindowManager.LayoutParams attributes2 = window3 != null ? window3.getAttributes() : null;
        if (attributes2 != null) {
            attributes2.windowAnimations = C4662R.anim.nsdk_anim_dialog_slide_in_from_bottom;
        }
        ViewTreeObserver viewTreeObserver = scrollView.getViewTreeObserver();
        viewTreeObserver.addOnDrawListener(new a(viewTreeObserver));
    }

    /* JADX INFO: renamed from: a */
    public final void m31571a(String str) {
        str.getClass();
        this.f29884f.setText(str);
    }

    /* JADX INFO: renamed from: b */
    public final ScrollView m31572b() {
        return this.f29885g;
    }

    /* JADX INFO: renamed from: a */
    public final TextView m31569a() {
        return this.f29884f;
    }

    /* JADX INFO: renamed from: a */
    public final void m31570a(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        this.f29883e.setOnClickListener(onClickListener);
    }
}
