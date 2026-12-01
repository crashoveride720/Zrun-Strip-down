package com.baidu.navisdk.ugc.quickinput.sugs;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ugc.report.data.datarepository.C6568j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class QuickInputPromptView extends LinearLayout implements InterfaceC6538a, View.OnClickListener, InterfaceC6539b {

    /* JADX INFO: renamed from: a */
    private int f30722a;

    /* JADX INFO: renamed from: b */
    private int f30723b;

    /* JADX INFO: renamed from: c */
    private C6536a[] f30724c;

    /* JADX INFO: renamed from: d */
    private View f30725d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6537b f30726e;

    /* JADX INFO: renamed from: f */
    private C6568j f30727f;

    /* JADX INFO: renamed from: g */
    private C6541d f30728g;

    /* JADX INFO: renamed from: h */
    private int f30729h;

    /* JADX INFO: renamed from: i */
    private boolean f30730i;

    /* JADX INFO: renamed from: j */
    private boolean f30731j;

    /* JADX INFO: renamed from: k */
    private int f30732k;

    /* JADX INFO: renamed from: l */
    private int f30733l;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView$b */
    public interface InterfaceC6537b {
        /* JADX INFO: renamed from: a */
        void mo32131a(String str, String str2);
    }

    public QuickInputPromptView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30722a = 4;
        this.f30723b = 1;
        this.f30729h = -1;
        this.f30730i = false;
        this.f30731j = false;
    }

    /* JADX INFO: renamed from: b */
    private void m32579b() {
        C6536a[] c6536aArr = new C6536a[4];
        this.f30724c = c6536aArr;
        c6536aArr[3] = new C6536a((TextView) findViewById(C4662R.id.ugc_quick_input_prompt_tv1), findViewById(C4662R.id.ugc_quick_input_prompt_line1));
        this.f30724c[2] = new C6536a((TextView) findViewById(C4662R.id.ugc_quick_input_prompt_tv2), findViewById(C4662R.id.ugc_quick_input_prompt_line2));
        this.f30724c[1] = new C6536a((TextView) findViewById(C4662R.id.ugc_quick_input_prompt_tv3), findViewById(C4662R.id.ugc_quick_input_prompt_line3));
        this.f30724c[0] = new C6536a((TextView) findViewById(C4662R.id.ugc_quick_input_prompt_tv4), null);
        this.f30725d = findViewById(C4662R.id.ugc_quick_input_prompt_line4);
        for (C6536a c6536a : this.f30724c) {
            c6536a.m32587a(this);
        }
        setVisibility(8);
        if (this.f30728g == null) {
            this.f30728g = new C6541d(this);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m32580c() {
        C6568j c6568j = this.f30727f;
        if (c6568j == null || c6568j.m32821d()) {
            setVisibility(8);
            return;
        }
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        int iM32820c = this.f30727f.m32820c();
        int iMin = this.f30723b == 2 ? Math.min(iM32820c, 2) : Math.min(iM32820c, this.f30722a);
        int i10 = 0;
        while (i10 < iMin) {
            String strM32815a = this.f30727f.m32815a(i10);
            if (TextUtils.isEmpty(strM32815a)) {
                break;
            }
            this.f30724c[i10].m32586a(0);
            this.f30724c[i10].m32589a(strM32815a);
            i10++;
        }
        for (int length = this.f30724c.length - 1; length >= i10; length--) {
            this.f30724c[length].m32586a(8);
        }
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    /* JADX INFO: renamed from: a */
    public void mo32584a(String str) {
        if (this.f30730i) {
            this.f30730i = false;
            return;
        }
        InterfaceC6537b interfaceC6537b = this.f30726e;
        if (interfaceC6537b != null) {
            interfaceC6537b.mo32131a(null, null);
        }
        if (TextUtils.isEmpty(str) || str.length() > 6) {
            C6541d c6541d = this.f30728g;
            if (c6541d != null) {
                c6541d.m32599a();
            }
            mo32582a((C6568j) null);
            return;
        }
        C6541d c6541d2 = this.f30728g;
        if (c6541d2 != null) {
            c6541d2.m32601a(str, this.f30729h);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strM32815a;
        if (this.f30726e == null || this.f30727f == null) {
            return;
        }
        int id2 = view.getId();
        if (id2 == C4662R.id.ugc_quick_input_prompt_tv1) {
            strM32815a = this.f30727f.m32815a(3);
        } else if (id2 == C4662R.id.ugc_quick_input_prompt_tv2) {
            strM32815a = this.f30727f.m32815a(2);
        } else if (id2 == C4662R.id.ugc_quick_input_prompt_tv3) {
            strM32815a = this.f30727f.m32815a(1);
        } else {
            strM32815a = id2 == C4662R.id.ugc_quick_input_prompt_tv4 ? this.f30727f.m32815a(0) : null;
        }
        if (this.f30726e == null || TextUtils.isEmpty(strM32815a) || this.f30727f == null) {
            return;
        }
        this.f30730i = true;
        this.f30726e.mo32131a(strM32815a.replaceAll("<\\/{0,1}font.*?>", ""), this.f30727f.m32814a());
        int i10 = TextUtils.isEmpty(this.f30727f.m32814a()) ? 1 : 2;
        C7411b.m39083r().m39087a("3.u.7", this.f30733l + "", this.f30732k + "", "" + i10);
        mo32582a((C6568j) null);
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void onDestroy() {
        setVisibility(8);
        this.f30724c = null;
        this.f30727f = null;
        C6541d c6541d = this.f30728g;
        if (c6541d != null) {
            c6541d.m32602b();
            this.f30728g = null;
        }
        this.f30726e = null;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m32579b();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setClickPromptListener(InterfaceC6537b interfaceC6537b) {
        this.f30726e = interfaceC6537b;
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setEventType(int i10) {
        this.f30729h = i10;
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setHasInitTextInEdit(boolean z10) {
        this.f30731j = z10;
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setIsShowTags(boolean z10) {
        if (z10) {
            this.f30722a = Math.min(this.f30722a, 3);
            return;
        }
        View view = this.f30725d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setPageFrom(int i10) {
        this.f30733l = i10;
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setScreenOrientation(int i10) {
        if (i10 != 1 && i10 != 2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_Sug", String.format(Locale.getDefault(), "QuickInputPromptView orientation value is %d, the value must %d or %d", Integer.valueOf(i10), 1, 2));
                return;
            }
            return;
        }
        this.f30723b = i10;
        int iDip2px = i10 == 2 ? ScreenUtil.getInstance().dip2px(34) : ScreenUtil.getInstance().dip2px(45);
        LinearLayout.LayoutParams layoutParamsM32585a = null;
        for (C6536a c6536a : this.f30724c) {
            if (layoutParamsM32585a == null) {
                layoutParamsM32585a = c6536a.m32585a();
            }
            layoutParamsM32585a.height = iDip2px;
            c6536a.m32588a(layoutParamsM32585a);
        }
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    public void setSourceFrom(int i10) {
        this.f30732k = i10;
    }

    public QuickInputPromptView(Context context) {
        this(context, null);
    }

    @TargetApi(11)
    public QuickInputPromptView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30722a = 4;
        this.f30723b = 1;
        this.f30729h = -1;
        this.f30730i = false;
        this.f30731j = false;
    }

    @TargetApi(21)
    public QuickInputPromptView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f30722a = 4;
        this.f30723b = 1;
        this.f30729h = -1;
        this.f30730i = false;
        this.f30731j = false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView$a */
    public static class C6536a {

        /* JADX INFO: renamed from: a */
        private TextView f30734a;

        /* JADX INFO: renamed from: b */
        private View f30735b;

        public C6536a(TextView textView, View view) {
            this.f30734a = textView;
            this.f30735b = view;
        }

        /* JADX INFO: renamed from: a */
        public void m32586a(int i10) {
            TextView textView = this.f30734a;
            if (textView != null && textView.getVisibility() != i10) {
                this.f30734a.setVisibility(i10);
            }
            View view = this.f30735b;
            if (view == null || view.getVisibility() == i10) {
                return;
            }
            this.f30735b.setVisibility(i10);
        }

        /* JADX INFO: renamed from: a */
        public void m32589a(String str) {
            TextView textView = this.f30734a;
            if (textView != null) {
                textView.setText(Html.fromHtml(str));
            }
        }

        /* JADX INFO: renamed from: a */
        public void m32587a(View.OnClickListener onClickListener) {
            TextView textView = this.f30734a;
            if (textView != null) {
                textView.setOnClickListener(onClickListener);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m32588a(LinearLayout.LayoutParams layoutParams) {
            TextView textView = this.f30734a;
            if (textView != null) {
                textView.setLayoutParams(layoutParams);
            }
        }

        /* JADX INFO: renamed from: a */
        public LinearLayout.LayoutParams m32585a() {
            TextView textView = this.f30734a;
            if (textView != null) {
                return (LinearLayout.LayoutParams) textView.getLayoutParams();
            }
            return new LinearLayout.LayoutParams(-1, -2);
        }
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a
    /* JADX INFO: renamed from: a */
    public void mo32581a() {
        C6541d c6541d = this.f30728g;
        if (c6541d == null || this.f30731j) {
            return;
        }
        c6541d.m32600a(this.f30729h);
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6539b
    /* JADX INFO: renamed from: a */
    public void mo32582a(C6568j c6568j) {
        this.f30727f = c6568j;
        m32580c();
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6539b
    /* JADX INFO: renamed from: a */
    public void mo32583a(C6568j c6568j, boolean z10) {
        if (z10) {
            this.f30727f = c6568j;
            m32580c();
        }
    }
}
