package com.baidu.navisdk.ugc.pictures.show;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class UgcDetailShowPicLayout extends ShowPicLayout {

    /* JADX INFO: renamed from: d */
    private String[] f30694d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6532a f30695e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.show.UgcDetailShowPicLayout$a */
    public interface InterfaceC6532a {
        /* JADX INFO: renamed from: a */
        void mo32226a(int i10, String[] strArr);
    }

    public UgcDetailShowPicLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void m32560a(String[] strArr) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("showImages(), picPathList = ");
            sb2.append(strArr == null ? "null" : Arrays.toString(strArr));
            enumC7268i.m38122e("UgcDetailShowPicLayout", sb2.toString());
        }
        if (strArr == null || strArr.length == 0) {
            return;
        }
        this.f30694d = strArr;
        for (int i10 = 0; i10 < strArr.length && i10 < 3; i10++) {
            ImageView[] imageViewArr = this.f30693c;
            ImageView imageView = imageViewArr[i10];
            if (imageView == null) {
                imageViewArr[i10] = m32557a(i10);
            } else {
                C7089k.m37849b(imageView);
            }
            ImageLoader.with(getContext()).load(strArr[i10]).rectRoundCorner(ScreenUtil.getInstance().dip2px(4)).placeHolder(C4662R.color.ugc_place_holder).into(this.f30693c[i10]);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String[] strArr;
        int iIntValue = ((Integer) view.getTag(C4662R.id.view_tag_first)).intValue();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcDetailShowPicLayout", "onClick index: " + iIntValue);
        }
        InterfaceC6532a interfaceC6532a = this.f30695e;
        if (interfaceC6532a == null || (strArr = this.f30694d) == null || iIntValue >= strArr.length) {
            return;
        }
        interfaceC6532a.mo32226a(iIntValue, strArr);
    }

    public void setListener(InterfaceC6532a interfaceC6532a) {
        this.f30695e = interfaceC6532a;
    }

    public UgcDetailShowPicLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UgcDetailShowPicLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.ugc.pictures.show.ShowPicLayout
    /* JADX INFO: renamed from: a */
    public void mo32558a() {
        super.mo32558a();
        this.f30695e = null;
        this.f30694d = null;
    }
}
