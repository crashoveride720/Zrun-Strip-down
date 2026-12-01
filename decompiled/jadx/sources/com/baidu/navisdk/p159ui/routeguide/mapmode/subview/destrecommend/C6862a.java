package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6862a extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    private List<C6864c.b> f32735a;

    /* JADX INFO: renamed from: b */
    private Context f32736b;

    /* JADX INFO: renamed from: c */
    private boolean f32737c = true;

    /* JADX INFO: renamed from: d */
    private int f32738d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        final View f32739a;

        /* JADX INFO: renamed from: b */
        final ImageView f32740b;

        /* JADX INFO: renamed from: c */
        final TextView f32741c;

        public a(View view) {
            this.f32739a = view;
            this.f32740b = (ImageView) view.findViewById(C4662R.id.item_icon);
            this.f32741c = (TextView) view.findViewById(C4662R.id.item_text);
        }
    }

    public C6862a(Context context, List<C6864c.b> list) {
        this.f32736b = context;
        this.f32735a = list;
    }

    /* JADX INFO: renamed from: a */
    public void m35569a(int i10) {
        this.f32738d = i10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<C6864c.b> list = this.f32735a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        List<C6864c.b> list = this.f32735a;
        if (list == null) {
            return null;
        }
        return list.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = LayoutInflater.from(this.f32736b).inflate(C4662R.layout.nsdk_layout_dest_recommend_grid_item, viewGroup, false);
            aVar = new a(view);
            aVar.f32741c.getPaint().setFakeBoldText(true);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        C6864c.b bVar = (C6864c.b) getItem(i10);
        aVar.f32741c.setText(bVar.f32771a);
        if (TextUtils.isEmpty(bVar.f32772b)) {
            aVar.f32740b.setVisibility(8);
        } else {
            ImageLoader.with(this.f32736b).load(bVar.f32772b).asBitmap().into(aVar.f32740b);
            aVar.f32740b.setVisibility(0);
        }
        int i11 = this.f32738d;
        View view2 = aVar.f32739a;
        if (i11 == i10) {
            view2.setBackgroundResource(C4662R.drawable.nsdk_dest_recommend_grid_item_bg_selected);
            aVar.f32741c.setTextColor(Color.parseColor("#3385FF"));
            aVar.f32740b.setColorFilter(Color.parseColor("#3385FF"));
            return view;
        }
        view2.setBackgroundResource(C4662R.drawable.nsdk_dest_recommend_grid_item_bg_normal);
        boolean z10 = this.f32737c;
        TextView textView = aVar.f32741c;
        if (z10) {
            textView.setTextColor(Color.parseColor("#222222"));
            aVar.f32740b.clearColorFilter();
            return view;
        }
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        aVar.f32740b.setColorFilter(Color.parseColor("#AAAFC3"));
        return view;
    }

    /* JADX INFO: renamed from: a */
    public void m35570a(boolean z10) {
        this.f32737c = z10;
    }
}
