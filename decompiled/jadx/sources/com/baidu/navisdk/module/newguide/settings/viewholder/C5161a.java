package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5040b;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingCardImageView;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5161a extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private final BNSettingNewTextRadioGroup.InterfaceC5374a f24943b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5146a f24944c;

    /* JADX INFO: renamed from: d */
    private final TextView f24945d;

    /* JADX INFO: renamed from: e */
    private final ViewGroup f24946e;

    /* JADX INFO: renamed from: f */
    private final BNSettingNewTextRadioGroup f24947f;

    /* JADX INFO: renamed from: g */
    private final ImageView f24948g;

    /* JADX INFO: renamed from: h */
    private final View f24949h;

    /* JADX INFO: renamed from: i */
    private final BNSettingCardImageView f24950i;

    /* JADX INFO: renamed from: j */
    private final BNSettingCardImageView f24951j;

    /* JADX INFO: renamed from: k */
    private final BNSettingCardImageView f24952k;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5161a(Context context, View view, C5144h.a aVar, View.OnClickListener onClickListener, BNSettingNewTextRadioGroup.InterfaceC5374a interfaceC5374a, InterfaceC5146a interfaceC5146a) {
        super(6, view, aVar);
        context.getClass();
        onClickListener.getClass();
        interfaceC5374a.getClass();
        interfaceC5146a.getClass();
        this.f24943b = interfaceC5374a;
        this.f24944c = interfaceC5146a;
        view.getClass();
        View viewFindViewById = view.findViewById(C4662R.id.default_name);
        viewFindViewById.getClass();
        this.f24945d = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C4662R.id.ai_human_setting_view);
        viewFindViewById2.getClass();
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
        this.f24946e = viewGroup;
        View viewFindViewById3 = view.findViewById(C4662R.id.style_choose_view);
        viewFindViewById3.getClass();
        BNSettingNewTextRadioGroup bNSettingNewTextRadioGroup = (BNSettingNewTextRadioGroup) viewFindViewById3;
        this.f24947f = bNSettingNewTextRadioGroup;
        View viewFindViewById4 = view.findViewById(C4662R.id.ai_continuous_communicate);
        viewFindViewById4.getClass();
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f24948g = imageView;
        View viewFindViewById5 = view.findViewById(C4662R.id.communicate_style_setting_view);
        viewFindViewById5.getClass();
        this.f24949h = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(C4662R.id.card_1);
        viewFindViewById6.getClass();
        this.f24950i = (BNSettingCardImageView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(C4662R.id.card_2);
        viewFindViewById7.getClass();
        this.f24951j = (BNSettingCardImageView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(C4662R.id.card_3);
        viewFindViewById8.getClass();
        this.f24952k = (BNSettingCardImageView) viewFindViewById8;
        if (!C5040b.f24066g.m23159a().m23157c()) {
            viewFindViewById5.setVisibility(8);
            View viewM24006a = m24006a(C4662R.id.divide_line_2);
            viewM24006a.getClass();
            viewM24006a.setVisibility(8);
        }
        viewGroup.setOnClickListener(onClickListener);
        imageView.setOnClickListener(onClickListener);
        bNSettingNewTextRadioGroup.setOnRadioCheckedChangeListener(interfaceC5374a);
        m24087c();
        m24085b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m24084a(C5161a c5161a, String str) {
        c5161a.getClass();
        if (TextUtils.isEmpty(str)) {
            c5161a.f24945d.setText("去设置");
        } else {
            c5161a.f24945d.setText(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m24085b() {
        C5173a c5173aMo23979q = this.f24944c.mo23979q();
        c5173aMo23979q.getClass();
        LifecycleOwner lifecycleOwnerMo23980s = this.f24944c.mo23980s();
        lifecycleOwnerMo23980s.getClass();
        c5173aMo23979q.m24270c(30).observe(lifecycleOwnerMo23980s, new InterfaceC1017b0() { // from class: com.baidu.navisdk.module.newguide.settings.viewholder.h
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5161a.m24083a(this.f25069a, (Integer) obj);
            }
        });
        c5173aMo23979q.m24273d(31).observe(lifecycleOwnerMo23980s, new InterfaceC1017b0() { // from class: com.baidu.navisdk.module.newguide.settings.viewholder.i
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5161a.m24084a(this.f25070a, (String) obj);
            }
        });
        c5173aMo23979q.m24258a(29).observe(lifecycleOwnerMo23980s, new InterfaceC1017b0() { // from class: com.baidu.navisdk.module.newguide.settings.viewholder.j
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5161a.m24082a(this.f25071a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final void m24087c() {
        this.f24950i.m25777a("https://lbsnavi.cdn.bcebos.com/base/online/20220614173917/bnavi_setting_cont_bg_1.png");
        this.f24950i.m25778b("https://lbsnavi.cdn.bcebos.com/base/online/20220614204547/bnavi_setting_cont_icon_1.png");
        this.f24951j.m25777a("https://lbsnavi.cdn.bcebos.com/base/online/20220614173928/bnavi_setting_cont_bg_2.png");
        this.f24951j.m25778b("https://lbsnavi.cdn.bcebos.com/base/online/20220614204601/bnavi_setting_cont_icon_2.png");
        this.f24952k.m25777a("https://lbsnavi.cdn.bcebos.com/base/online/20220614173937/bnavi_setting_cont_bg_3.png");
        this.f24952k.m25778b("https://lbsnavi.cdn.bcebos.com/base/online/20220614204613/bnavi_setting_cont_icon_3.png");
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m24083a(C5161a c5161a, Integer num) {
        c5161a.getClass();
        if (num != null) {
            c5161a.f24947f.m25789b(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m24082a(C5161a c5161a, Boolean bool) {
        c5161a.getClass();
        ImageView imageView = c5161a.f24948g;
        bool.getClass();
        imageView.setSelected(bool.booleanValue());
    }
}
