package com.baidu.navisdk.ugc.pictures.previews;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.AbstractC1259a;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6529a extends AbstractC1259a {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f30657a;

    /* JADX INFO: renamed from: b */
    private Context f30658b;

    public C6529a(Context context, ArrayList<String> arrayList, int i10) {
        this.f30657a = arrayList;
        this.f30658b = context;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            StringBuilder sb2 = new StringBuilder("PicViewPageAdapter(), picPathArray = ");
            sb2.append(arrayList == null ? "null" : Arrays.toString(arrayList.toArray()));
            sb2.append(" index = ");
            sb2.append(i10);
            enumC7268i.m38128g("PicViewPageAdapter", sb2.toString());
        }
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        View view = (View) obj;
        ((ViewPager) viewGroup).removeView(view);
        if (view instanceof ImageView) {
            C7089k.m37849b((ImageView) view);
        }
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getCount() {
        ArrayList<String> arrayList = this.f30657a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        ImageView imageView = new ImageView(this.f30658b);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (C4820j.m21710e()) {
            ImageLoader.with(this.f30658b).load(this.f30657a.get(i10)).into(imageView);
        } else {
            imageView.setImageURI(Uri.fromFile(new File(this.f30657a.get(i10))));
        }
        viewGroup.addView(imageView);
        return imageView;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
