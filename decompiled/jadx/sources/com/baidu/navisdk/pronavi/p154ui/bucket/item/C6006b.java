package com.baidu.navisdk.pronavi.p154ui.bucket.item;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNImageView;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6006b extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private int f28279i;

    /* JADX INFO: renamed from: j */
    private int f28280j;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.b$a */
    public class a extends AbstractC5950c {
        public a(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGBucketItem" + C6006b.this.getId() + "-" + C6006b.this.f28273d;
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6006b.this.mo28708d(), "useDefaultStyle: " + str);
            }
            if (TextUtils.isEmpty(str) || "RGCommonWidget".equals(str)) {
                C6006b.this.m29284z();
            }
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            ImageView imageViewM29283y = C6006b.this.m29283y();
            if (imageViewM29283y != null) {
                mo28981a((View) imageViewM29283y);
                mo28991b(imageViewM29283y);
            }
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: d */
        public String mo28997d(String str) {
            return "RGImageView".equals(str) ? C6006b.this.m29278a(str) : str;
        }
    }

    public C6006b(C5978b c5978b, C6002c c6002c, int i10, LifecycleOwner lifecycleOwner) {
        this(c5978b, c6002c, i10, C4662R.drawable.nsdk_rg_selector_common_control_btn_bg, lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public boolean mo29256a(Integer... numArr) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "registerStyleChangeHelper: " + Arrays.toString(numArr));
        }
        if (this.f28275f == null) {
            this.f28275f = new a(numArr);
        }
        C5952e.f28160a.m29021a(this.f28275f, m29282x());
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public Size mo29279d(int i10) {
        Resources resources = JarUtils.getResources();
        return i10 == 2 ? new Size(resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width), resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_height)) : new Size(resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width_new), resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_height_new));
    }

    /* JADX INFO: renamed from: e */
    public Size mo29280e(int i10) {
        Resources resources = JarUtils.getResources();
        return i10 == 2 ? new Size(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_34dp), resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_34dp)) : new Size(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_38dp), resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_38dp));
    }

    /* JADX INFO: renamed from: f */
    public void m29281f(int i10) {
        this.f28280j = i10;
        BNImageView bNImageViewM29283y = m29283y();
        if (bNImageViewM29283y != null) {
            C7080b.m37789a((ImageView) bNImageViewM29283y, i10);
            bNImageViewM29283y.setPadding();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        BNImageView bNImageViewM29283y = m29283y();
        if (bNImageViewM29283y != null) {
            bNImageViewM29283y.changeSize(mo29279d(i10), mo29280e(i10));
        }
    }

    /* JADX INFO: renamed from: x */
    public String[] m29282x() {
        return new String[]{"RGCommonWidget"};
    }

    /* JADX INFO: renamed from: y */
    public BNImageView m29283y() {
        View view = getView();
        if (view instanceof BNImageView) {
            return (BNImageView) view;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public void m29284z() {
        BNImageView bNImageViewM29283y = m29283y();
        if (bNImageViewM29283y != null) {
            C7080b.m37787a((View) bNImageViewM29283y, this.f28279i);
            C7080b.m37789a((ImageView) bNImageViewM29283y, this.f28280j);
            bNImageViewM29283y.setPadding();
        }
    }

    public C6006b(C5978b c5978b, C6002c c6002c, int i10, int i11, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        this.f28279i = i11;
        this.f28280j = i10;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        return m29277a(context, i10);
    }

    /* JADX INFO: renamed from: a */
    private BNImageView m29277a(Context context, int i10) {
        BNImageView bNImageView = new BNImageView(context);
        Size sizeMo29279d = mo29279d(i10);
        bNImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(sizeMo29279d.getWidth(), sizeMo29279d.getHeight()));
        C7080b.m37787a((View) bNImageView, this.f28279i);
        C7080b.m37789a((ImageView) bNImageView, this.f28280j);
        bNImageView.changeSize(sizeMo29279d, mo29280e(i10));
        return bNImageView;
    }

    /* JADX INFO: renamed from: a */
    public String m29278a(String str) {
        return str;
    }
}
