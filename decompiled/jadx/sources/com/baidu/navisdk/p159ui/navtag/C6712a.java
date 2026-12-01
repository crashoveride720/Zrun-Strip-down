package com.baidu.navisdk.p159ui.navtag;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.AbstractC1259a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.navtag.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6712a extends AbstractC1259a {

    /* JADX INFO: renamed from: a */
    private List<String> f31714a;

    /* JADX INFO: renamed from: b */
    private final Context f31715b;

    /* JADX INFO: renamed from: c */
    private final Set<Integer> f31716c = new HashSet();

    public C6712a(Context context) {
        this.f31715b = context;
    }

    /* JADX INFO: renamed from: a */
    private View m33754a(ViewGroup viewGroup, int i10) {
        int size;
        List<String> list = this.f31714a;
        if (i10 == 0) {
            size = list.size() - 1;
        } else {
            size = i10 == list.size() + 1 ? 0 : i10 - 1;
        }
        String str = this.f31714a.get(size);
        View viewInflate = LayoutInflater.from(this.f31715b).inflate(C4662R.layout.bn_start_nav_tag_item_layout, (ViewGroup) null, false);
        ImageLoader.with(this.f31715b).load(str).asBitmap().into((ImageView) viewInflate.findViewById(C4662R.id.nav_tag_img));
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getCount() {
        List<String> list = this.f31714a;
        if (list == null) {
            return 0;
        }
        return list.size() + 2;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View viewM33754a = m33754a(viewGroup, i10);
        viewGroup.addView(viewM33754a);
        m33755a(i10);
        return viewM33754a;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    /* JADX INFO: renamed from: a */
    private void m33755a(int i10) {
        if (this.f31716c.contains(Integer.valueOf(i10))) {
            return;
        }
        this.f31716c.add(Integer.valueOf(i10));
        C7411b.m39083r().mo21702a("45.0.18.1611", i10 + "");
    }
}
