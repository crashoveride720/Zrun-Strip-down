package com.baidu.navisdk.ugc.pictures.show;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class UgcInputShowPicLayout extends ShowPicLayout {

    /* JADX INFO: renamed from: d */
    private ArrayList<String> f30696d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6533a f30697e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.show.UgcInputShowPicLayout$a */
    public interface InterfaceC6533a {
        /* JADX INFO: renamed from: a */
        void mo32568a();

        /* JADX INFO: renamed from: a */
        void mo32569a(int i10, ArrayList<String> arrayList);
    }

    public UgcInputShowPicLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30696d = new ArrayList<>(3);
    }

    /* JADX INFO: renamed from: a */
    public void m32565a(String str, int i10) {
        ImageView imageView;
        int iM32563b = m32563b(str);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcInputShowPicLayout", "deleteImage(), path = " + str + " index = " + i10 + ", pathIndex:" + iM32563b);
        }
        if (iM32563b >= 3 || iM32563b < 0 || (imageView = this.f30693c[iM32563b]) == null) {
            return;
        }
        C7089k.m37849b(imageView);
        this.f30696d.remove(iM32563b);
        int size = this.f30696d.size();
        while (iM32563b < size) {
            ImageView imageView2 = this.f30693c[iM32563b];
            if (imageView2 != null) {
                C7089k.m37849b(imageView2);
                m32562a(this.f30696d.get(iM32563b), imageView2);
            }
            iM32563b++;
        }
        m32567b();
        int size2 = this.f30696d.size();
        while (true) {
            size2++;
            ImageView[] imageViewArr = this.f30693c;
            if (size2 >= imageViewArr.length) {
                return;
            } else {
                C7089k.m37849b(imageViewArr[size2]);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32567b() {
        int size = this.f30696d.size();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcInputShowPicLayout", "addPhotographIcon: " + size);
        }
        if (size >= 3) {
            return;
        }
        ImageView[] imageViewArr = this.f30693c;
        ImageView imageView = imageViewArr[size];
        if (imageView == null) {
            imageViewArr[size] = m32557a(size);
        } else {
            C7089k.m37849b(imageView);
        }
        ImageView.ScaleType scaleType = this.f30693c[size].getScaleType();
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        if (scaleType != scaleType2) {
            this.f30693c[size].setScaleType(scaleType2);
        }
        this.f30693c[size].setImageResource(C4662R.drawable.nsdk_ugc_sub_info_fill_photo_icon);
        this.f30693c[size].setBackgroundResource(C4662R.drawable.nsdk_truck_ugc_report_input_camer_bg);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIntValue = ((Integer) view.getTag(C4662R.id.view_tag_first)).intValue();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcInputShowPicLayout", "onClick index: " + iIntValue);
        }
        if (this.f30697e != null) {
            if (iIntValue < this.f30696d.size()) {
                ArrayList<String> arrayList = new ArrayList<>(this.f30696d.size());
                arrayList.addAll(this.f30696d);
                this.f30697e.mo32569a(iIntValue, arrayList);
            } else if (iIntValue == this.f30696d.size()) {
                this.f30697e.mo32568a();
            }
        }
    }

    public void setListener(InterfaceC6533a interfaceC6533a) {
        this.f30697e = interfaceC6533a;
    }

    public UgcInputShowPicLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UgcInputShowPicLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    private int m32563b(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcInputShowPicLayout", "findIndex path: " + str + ", picList:" + Arrays.toString(this.f30696d.toArray()));
        }
        if (TextUtils.isEmpty(str) || this.f30696d.isEmpty()) {
            return -1;
        }
        return this.f30696d.indexOf(str);
    }

    /* JADX INFO: renamed from: a */
    public void m32564a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcInputShowPicLayout", "addImage path: " + str + ", picList:" + Arrays.toString(this.f30696d.toArray()));
        }
        int size = this.f30696d.size();
        if (size >= 3) {
            return;
        }
        this.f30696d.add(str);
        ImageView[] imageViewArr = this.f30693c;
        ImageView imageView = imageViewArr[size];
        if (imageView == null) {
            imageViewArr[size] = m32557a(size);
        } else {
            C7089k.m37849b(imageView);
        }
        m32562a(str, this.f30693c[size]);
        m32567b();
    }

    /* JADX INFO: renamed from: a */
    public void m32566a(ArrayList<String> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("addImage(), picPathList = ");
            sb2.append(arrayList == null ? "null" : Arrays.toString(arrayList.toArray()));
            enumC7268i.m38122e("UgcInputShowPicLayout", sb2.toString());
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f30696d.size();
            int size2 = arrayList.size();
            int i10 = 3 - size;
            for (int i11 = 0; i11 < i10 && i11 < size2; i11++) {
                String str = arrayList.get(i11);
                this.f30696d.add(str);
                ImageView[] imageViewArr = this.f30693c;
                ImageView imageView = imageViewArr[size];
                if (imageView == null) {
                    imageViewArr[size] = m32557a(size);
                } else {
                    C7089k.m37849b(imageView);
                }
                m32562a(str, this.f30693c[size]);
                size = this.f30696d.size();
            }
            m32567b();
            return;
        }
        m32567b();
    }

    /* JADX INFO: renamed from: a */
    private void m32562a(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        m32561a(imageView);
        if (C4820j.m21710e()) {
            ImageLoader.with(getContext()).load(str).rectRoundCorner(ScreenUtil.getInstance().dip2px(4)).into(imageView);
        } else {
            imageView.setImageURI(Uri.fromFile(new File(str)));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32561a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        ImageView.ScaleType scaleType = imageView.getScaleType();
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.FIT_XY;
        if (scaleType != scaleType2) {
            imageView.setScaleType(scaleType2);
        }
    }

    @Override // com.baidu.navisdk.ugc.pictures.show.ShowPicLayout
    /* JADX INFO: renamed from: a */
    public void mo32558a() {
        super.mo32558a();
        this.f30697e = null;
        this.f30696d.clear();
        this.f30696d = null;
    }
}
