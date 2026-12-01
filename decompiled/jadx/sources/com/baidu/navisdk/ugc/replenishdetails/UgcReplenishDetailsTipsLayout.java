package com.baidu.navisdk.ugc.replenishdetails;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes2.dex */
public class UgcReplenishDetailsTipsLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private ImageView f30762a;

    /* JADX INFO: renamed from: b */
    View f30763b;

    /* JADX INFO: renamed from: c */
    private TextView f30764c;

    /* JADX INFO: renamed from: d */
    private TextView f30765d;

    /* JADX INFO: renamed from: e */
    private TextView f30766e;

    /* JADX INFO: renamed from: f */
    private int f30767f;

    /* JADX INFO: renamed from: g */
    private String f30768g;

    /* JADX INFO: renamed from: h */
    private int f30769h;

    /* JADX INFO: renamed from: i */
    private String f30770i;

    /* JADX INFO: renamed from: j */
    private C6569a f30771j;

    /* JADX INFO: renamed from: k */
    private boolean f30772k;

    /* JADX INFO: renamed from: l */
    private InterfaceC6546c f30773l;

    /* JADX INFO: renamed from: m */
    private InterfaceC6547d f30774m;

    /* JADX INFO: renamed from: n */
    int f30775n;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout$a */
    public class ViewOnClickListenerC6544a implements View.OnClickListener {
        public ViewOnClickListenerC6544a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UgcReplenishDetailsTipsLayout.this.f30773l != null) {
                UgcReplenishDetailsTipsLayout.this.f30773l.mo32627a(UgcReplenishDetailsTipsLayout.this.f30768g, UgcReplenishDetailsTipsLayout.this.f30769h);
            }
            C7411b.m39083r().m39087a("e.1.3", UgcReplenishDetailsTipsLayout.this.f30775n + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout$b */
    public class ViewOnClickListenerC6545b implements View.OnClickListener {
        public ViewOnClickListenerC6545b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = UgcReplenishDetailsTipsLayout.this.f30772k;
            UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayout = UgcReplenishDetailsTipsLayout.this;
            if (z10) {
                if (ugcReplenishDetailsTipsLayout.f30773l != null) {
                    UgcReplenishDetailsTipsLayout.this.f30773l.mo32628a(UgcReplenishDetailsTipsLayout.this.f30768g, UgcReplenishDetailsTipsLayout.this.f30769h, UgcReplenishDetailsTipsLayout.this.f30770i);
                }
                C7411b.m39083r().m39087a("e.1.3", UgcReplenishDetailsTipsLayout.this.f30775n + "", "1", null);
                return;
            }
            if (ugcReplenishDetailsTipsLayout.f30774m != null) {
                UgcReplenishDetailsTipsLayout.this.f30774m.mo32629a(UgcReplenishDetailsTipsLayout.this.f30768g, UgcReplenishDetailsTipsLayout.this.f30767f, UgcReplenishDetailsTipsLayout.this.f30771j);
            }
            C7411b.m39083r().m39087a("e.1.1", UgcReplenishDetailsTipsLayout.this.f30775n + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout$c */
    public interface InterfaceC6546c {
        /* JADX INFO: renamed from: a */
        void mo32627a(String str, int i10);

        /* JADX INFO: renamed from: a */
        void mo32628a(String str, int i10, String str2);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout$d */
    public interface InterfaceC6547d {
        /* JADX INFO: renamed from: a */
        void mo32629a(String str, int i10, C6569a c6569a);
    }

    public UgcReplenishDetailsTipsLayout(Context context) {
        super(context);
        m32613a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m32612a(int i10, String str, boolean z10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_ReplenishUI", "showReplenishDetailsTips: ");
        }
        if (TextUtils.isEmpty(str)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        ImageView imageView = this.f30762a;
        if (imageView != null) {
            if (i10 <= 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageResource(i10);
            }
        }
        TextView textView = this.f30764c;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f30765d;
        if (textView2 != null) {
            textView2.setVisibility(z10 ? 0 : 8);
            if (z10) {
                this.f30765d.setOnClickListener(new ViewOnClickListenerC6544a());
            }
        }
        TextView textView3 = this.f30766e;
        if (textView3 != null) {
            textView3.setText(i11);
            if (z10) {
                m32614a(this.f30766e);
            } else {
                m32614a(this.f30763b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m32616b() {
        if (this.f30762a == null) {
            this.f30762a = (ImageView) findViewById(C4662R.id.ugc_replenish_event_icon);
            this.f30763b = findViewById(C4662R.id.ugc_replenish_layout);
            this.f30764c = (TextView) findViewById(C4662R.id.ugc_replenish_event_hints);
            this.f30765d = (TextView) findViewById(C4662R.id.ugc_replenish_event_verify);
            this.f30766e = (TextView) findViewById(C4662R.id.ugc_replenish_event_add);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m32616b();
    }

    public UgcReplenishDetailsTipsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32613a(context);
    }

    public UgcReplenishDetailsTipsLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m32613a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m32613a(Context context) {
        setOrientation(1);
        JarUtils.inflate(context, C4662R.layout.nsdk_ugc_replenish_details_tips_layout, this);
        m32616b();
    }

    /* JADX INFO: renamed from: a */
    public void m32626a(String str, C6569a c6569a, int i10, String str2, InterfaceC6547d interfaceC6547d, int i11) {
        this.f30772k = false;
        this.f30768g = str;
        this.f30771j = c6569a;
        this.f30774m = interfaceC6547d;
        this.f30775n = i11;
        m32612a(i10, str2, false, C4662R.string.nsdk_string_ugc_event_replenish_details);
        C7411b.m39083r().m39087a("e.1.1", i11 + "", "1", null);
    }

    /* JADX INFO: renamed from: a */
    public void m32624a(int i10, C6569a c6569a, int i11, String str, InterfaceC6547d interfaceC6547d) {
        this.f30772k = false;
        this.f30767f = i10;
        this.f30774m = interfaceC6547d;
        this.f30771j = c6569a;
        m32612a(i11, str, false, C4662R.string.nsdk_string_ugc_event_replenish_details);
    }

    /* JADX INFO: renamed from: a */
    public void m32625a(String str, int i10, int i11, String str2, String str3, InterfaceC6546c interfaceC6546c, int i12) {
        this.f30772k = true;
        this.f30768g = str;
        this.f30769h = i10;
        this.f30770i = str2;
        this.f30773l = interfaceC6546c;
        this.f30775n = i12;
        m32612a(i11, str3, true, C4662R.string.nsdk_string_ugc_event_replenish_progress);
        C7411b.m39083r().m39087a("e.1.3", i12 + "", "4", null);
    }

    /* JADX INFO: renamed from: a */
    private void m32614a(View view) {
        view.setOnClickListener(new ViewOnClickListenerC6545b());
    }

    /* JADX INFO: renamed from: a */
    public void m32623a() {
        TextView textView = this.f30766e;
        if (textView != null) {
            textView.setVisibility(8);
            this.f30766e.setOnClickListener(null);
        }
        TextView textView2 = this.f30765d;
        if (textView2 != null) {
            textView2.setVisibility(8);
            this.f30765d.setOnClickListener(null);
        }
        TextView textView3 = this.f30764c;
        if (textView3 != null) {
            textView3.setText(C4662R.string.nsdk_string_ugc_event_offline_hint);
        }
        this.f30768g = null;
        this.f30771j = null;
    }
}
