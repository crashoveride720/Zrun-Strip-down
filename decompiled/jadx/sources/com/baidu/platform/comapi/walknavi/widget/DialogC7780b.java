package com.baidu.platform.comapi.walknavi.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.b */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC7780b extends Dialog {

    /* JADX INFO: renamed from: a */
    private TextView f37843a;

    /* JADX INFO: renamed from: b */
    private TextView f37844b;

    /* JADX INFO: renamed from: c */
    private TextView f37845c;

    /* JADX INFO: renamed from: d */
    private TextView f37846d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f37847e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f37848f;

    /* JADX INFO: renamed from: g */
    private c f37849g;

    /* JADX INFO: renamed from: h */
    private c f37850h;

    /* JADX INFO: renamed from: i */
    private boolean f37851i;

    /* JADX INFO: renamed from: j */
    private boolean f37852j;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DialogC7780b.this.f37849g != null) {
                DialogC7780b.this.f37849g.mo40288a();
            }
            DialogC7780b.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DialogC7780b.this.f37850h != null) {
                DialogC7780b.this.f37850h.mo40288a();
            }
            DialogC7780b.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.b$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo40288a();
    }

    public DialogC7780b(Activity activity) {
        this(activity, C3594R.style.WNaviDialog);
        View viewM42372a = C7865a.m42372a(activity, C3594R.layout.wsdk_layout_common_dialog, null);
        requestWindowFeature(1);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        setContentView(viewM42372a);
        this.f37843a = (TextView) viewM42372a.findViewById(C3594R.id.title_bar);
        this.f37844b = (TextView) viewM42372a.findViewById(C3594R.id.content_message);
        this.f37845c = (TextView) viewM42372a.findViewById(C3594R.id.first_btn);
        this.f37846d = (TextView) viewM42372a.findViewById(C3594R.id.second_btn);
        this.f37847e = (LinearLayout) viewM42372a.findViewById(C3594R.id.left_div);
        this.f37848f = (LinearLayout) viewM42372a.findViewById(C3594R.id.right_div);
        this.f37845c.setOnClickListener(new a());
        this.f37846d.setOnClickListener(new b());
        this.f37851i = false;
        this.f37852j = false;
        this.f37843a.setVisibility(8);
        this.f37844b.setVisibility(8);
        this.f37845c.setVisibility(8);
        this.f37846d.setVisibility(8);
        this.f37847e.setVisibility(8);
        this.f37848f.setVisibility(8);
        setCanceledOnTouchOutside(false);
    }

    /* JADX INFO: renamed from: b */
    private void m41800b() {
        if (!this.f37851i) {
            this.f37845c.setVisibility(8);
            this.f37846d.setVisibility(8);
            this.f37847e.setVisibility(8);
            this.f37848f.setVisibility(8);
            return;
        }
        boolean z10 = this.f37852j;
        TextView textView = this.f37845c;
        if (z10) {
            textView.setVisibility(0);
            this.f37846d.setVisibility(0);
            this.f37847e.setVisibility(8);
            this.f37848f.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        this.f37846d.setVisibility(8);
        this.f37847e.setVisibility(8);
        this.f37848f.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public DialogC7780b m41803a(String str) {
        TextView textView = this.f37844b;
        if (str == null) {
            textView.setVisibility(8);
            this.f37844b.setText("", TextView.BufferType.SPANNABLE);
            return this;
        }
        textView.setVisibility(0);
        this.f37844b.setText(str, TextView.BufferType.SPANNABLE);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public DialogC7780b m41808c(String str) {
        if (str == null) {
            this.f37852j = false;
            this.f37846d.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.f37852j = true;
            this.f37846d.setText(str, TextView.BufferType.SPANNABLE);
        }
        m41800b();
        return this;
    }

    /* JADX INFO: renamed from: d */
    public DialogC7780b m41810d(String str) {
        TextView textView = this.f37843a;
        if (str == null) {
            textView.setVisibility(8);
            this.f37843a.setText("", TextView.BufferType.SPANNABLE);
            return this;
        }
        textView.setVisibility(0);
        this.f37843a.setText(str, TextView.BufferType.SPANNABLE);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public DialogC7780b m41807c() {
        this.f37845c.setTextColor(-12352272);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public DialogC7780b m41809d() {
        this.f37846d.setTextColor(-12352272);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public DialogC7780b m41802a(c cVar) {
        this.f37849g = cVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public DialogC7780b m41804a(boolean z10) {
        super.setCancelable(z10);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public TextView m41801a() {
        return this.f37846d;
    }

    /* JADX INFO: renamed from: b */
    public DialogC7780b m41806b(String str) {
        if (str == null) {
            this.f37851i = false;
            this.f37845c.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.f37851i = true;
            this.f37845c.setText(str, TextView.BufferType.SPANNABLE);
        }
        m41800b();
        return this;
    }

    /* JADX INFO: renamed from: b */
    public DialogC7780b m41805b(c cVar) {
        this.f37850h = cVar;
        return this;
    }

    public DialogC7780b(Context context) {
        super(context);
    }

    public DialogC7780b(Context context, int i10) {
        super(context);
    }
}
