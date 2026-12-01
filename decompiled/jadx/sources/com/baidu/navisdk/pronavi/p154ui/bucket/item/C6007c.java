package com.baidu.navisdk.pronavi.p154ui.bucket.item;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.view.C5955a;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6007c extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    protected int f28282i;

    /* JADX INFO: renamed from: j */
    protected CharSequence f28283j;

    /* JADX INFO: renamed from: k */
    protected int f28284k;

    /* JADX INFO: renamed from: l */
    protected int f28285l;

    /* JADX INFO: renamed from: m */
    protected C5955a f28286m;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6007c.this.mo29286a(view);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.c$b */
    public class b extends AbstractC5950c {
        public b(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGBucketItem" + C6007c.this.getId() + "-" + C6007c.this.f28273d;
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6007c.this.mo28708d(), "useDefaultStyle: " + str);
            }
            C6007c.this.mo29293z();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            C6007c.this.mo29287a(this);
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: d */
        public String mo28997d(String str) {
            return C6007c.this.mo29285a(str);
        }
    }

    public C6007c(C5978b c5978b, C6002c c6002c, int i10, int i11, LifecycleOwner lifecycleOwner) {
        this(c5978b, c6002c, i10, JarUtils.getResources().getString(i11), lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public boolean mo29256a(Integer... numArr) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGImgTextBucketItem", "registerStyleChangeHelper: " + Arrays.toString(numArr));
        }
        if (this.f28275f == null) {
            this.f28275f = new b(numArr);
        }
        C5952e.f28160a.m29021a(this.f28275f, mo29292y());
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m29290d(int i10) {
        this.f28282i = i10;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public View.OnClickListener getOnClickListener() {
        return new a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        this.f28286m = null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            rGImageTextBtnM29291x.m31170a(i10);
        }
    }

    /* JADX INFO: renamed from: x */
    public RGImageTextBtn m29291x() {
        View view = getView();
        if (view instanceof RGImageTextBtn) {
            return (RGImageTextBtn) view;
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public String[] mo29292y() {
        return new String[]{"RGCommonWidget"};
    }

    /* JADX INFO: renamed from: z */
    public void mo29293z() {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            rGImageTextBtnM29291x.setBg(this.f28284k);
            rGImageTextBtnM29291x.setTextColor(this.f28285l);
            rGImageTextBtnM29291x.setIcon(this.f28282i);
        }
    }

    public C6007c(C5978b c5978b, C6002c c6002c, int i10, CharSequence charSequence, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        this.f28284k = C4662R.drawable.bnav_rg_btn_new_transparency_bg;
        this.f28285l = C4662R.color.nsdk_cl_text_h;
        this.f28282i = i10;
        this.f28283j = charSequence;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        return RGImageTextBtn.f29492c.m31174a(context, this.f28282i, this.f28283j, i10, this.f28284k, this.f28285l);
    }

    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGImgTextBucketItem", "onClicked: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29289a(CharSequence charSequence) {
        this.f28283j = charSequence;
    }

    /* JADX INFO: renamed from: a */
    public String mo29285a(String str) {
        return str;
    }

    /* JADX INFO: renamed from: a */
    public void mo29287a(InterfaceC5953a interfaceC5953a) {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x == null || interfaceC5953a == null) {
            return;
        }
        interfaceC5953a.mo28983a(rGImageTextBtnM29291x.text);
        interfaceC5953a.mo28981a(rGImageTextBtnM29291x);
        interfaceC5953a.mo28991b(rGImageTextBtnM29291x.icon);
    }

    /* JADX INFO: renamed from: a */
    public void m29288a(InterfaceC5953a interfaceC5953a, String str) {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x == null || interfaceC5953a == null) {
            return;
        }
        if (this.f28286m == null) {
            this.f28286m = new C5955a();
        }
        this.f28286m.setBgView(rGImageTextBtnM29291x);
        this.f28286m.setImageView(rGImageTextBtnM29291x.icon);
        this.f28286m.setStrTextView(rGImageTextBtnM29291x.text);
        this.f28286m.setColorTextView(rGImageTextBtnM29291x.text);
        interfaceC5953a.mo28985a(str, this.f28286m);
    }
}
