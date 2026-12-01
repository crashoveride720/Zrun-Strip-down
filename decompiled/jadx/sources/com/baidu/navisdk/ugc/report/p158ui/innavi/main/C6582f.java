package com.baidu.navisdk.ugc.report.p158ui.innavi.main;

import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6582f {

    /* JADX INFO: renamed from: f */
    private InterfaceC6583g f31045f;

    /* JADX INFO: renamed from: a */
    private Button f31040a = null;

    /* JADX INFO: renamed from: b */
    private Button f31041b = null;

    /* JADX INFO: renamed from: c */
    private ImageView f31042c = null;

    /* JADX INFO: renamed from: d */
    private TextView f31043d = null;

    /* JADX INFO: renamed from: e */
    private boolean f31044e = false;

    /* JADX INFO: renamed from: g */
    private View.OnClickListener f31046g = new a();

    /* JADX INFO: renamed from: h */
    private View.OnTouchListener f31047h = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.f$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == C4662R.id.ugc_navi_upload_immediately_upload_btn) {
                if (C6582f.this.f31045f != null) {
                    C6582f.this.f31045f.mo32961t();
                }
            } else {
                if (id2 != C4662R.id.ugc_navi_upload_content_fill_btn || C6582f.this.f31045f == null) {
                    return;
                }
                C6582f.this.f31045f.mo32952b(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.f$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.getId() != C4662R.id.ugc_navi_upload_content_fill_btn) {
                return false;
            }
            C6582f.this.m32939a("6A6A6A", view, motionEvent);
            return false;
        }
    }

    public C6582f(InterfaceC6583g interfaceC6583g) {
        this.f31045f = null;
        this.f31045f = interfaceC6583g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32939a(String str, View view, MotionEvent motionEvent) {
        if (view instanceof TextView) {
            RectF rectFM32936a = m32936a(view);
            if (motionEvent.getAction() == 0) {
                this.f31044e = false;
                ((TextView) view).setTextColor(Color.parseColor("#66" + str));
                return;
            }
            if (motionEvent.getAction() != 2) {
                ((TextView) view).setTextColor(Color.parseColor("#" + str));
            } else if (m32940a(rectFM32936a, motionEvent) && !this.f31044e) {
                ((TextView) view).setTextColor(Color.parseColor("#66" + str));
            } else {
                this.f31044e = true;
                ((TextView) view).setTextColor(Color.parseColor("#" + str));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public View m32941a(Context context, int i10) {
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_report_sub_tips_view, null);
        this.f31040a = (Button) viewInflate.findViewById(C4662R.id.ugc_navi_upload_immediately_upload_btn);
        this.f31041b = (Button) viewInflate.findViewById(C4662R.id.ugc_navi_upload_content_fill_btn);
        this.f31042c = (ImageView) viewInflate.findViewById(C4662R.id.ugc_sub_title_iv);
        this.f31043d = (TextView) viewInflate.findViewById(C4662R.id.ugc_sub_title_type_tv);
        InterfaceC6583g interfaceC6583g = this.f31045f;
        if (interfaceC6583g != null) {
            m32943a(interfaceC6583g.mo32955i());
        }
        Button button = this.f31040a;
        if (button != null && this.f31041b != null) {
            button.setOnClickListener(this.f31046g);
            this.f31041b.setOnClickListener(this.f31046g);
            this.f31041b.setOnTouchListener(this.f31047h);
        }
        TextView textView = this.f31043d;
        if (textView != null && this.f31042c != null) {
            textView.setText(this.f31045f.mo32958p());
            this.f31045f.mo32945a(i10, this.f31042c);
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: a */
    public void m32942a() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m32940a(RectF rectF, MotionEvent motionEvent) {
        return motionEvent != null && rectF.contains(motionEvent.getRawX(), motionEvent.getRawY());
    }

    /* JADX INFO: renamed from: a */
    private RectF m32936a(View view) {
        int[] iArr = new int[2];
        if (view == null) {
            return new RectF();
        }
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        return new RectF(i10, iArr[1], i10 + view.getWidth(), iArr[1] + view.getHeight());
    }

    /* JADX INFO: renamed from: a */
    public void m32943a(int i10) {
        Button button = this.f31040a;
        if (button != null) {
            button.setText(String.format("%s(%ds)", "立即上报", Integer.valueOf(i10)));
        }
    }
}
