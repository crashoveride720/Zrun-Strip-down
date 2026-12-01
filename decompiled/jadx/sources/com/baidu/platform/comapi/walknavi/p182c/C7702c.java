package com.baidu.platform.comapi.walknavi.p182c;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.c.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7702c extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public ArrayList<String> f37358a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f37359b;

    /* JADX INFO: renamed from: c */
    public boolean f37360c;

    /* JADX INFO: renamed from: d */
    public String f37361d;

    /* JADX INFO: renamed from: e */
    private boolean f37362e;

    /* JADX INFO: renamed from: f */
    protected Activity f37363f;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.c.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public View f37364a;

        /* JADX INFO: renamed from: b */
        public ImageView f37365b;

        /* JADX INFO: renamed from: c */
        public TextView f37366c;

        /* JADX INFO: renamed from: d */
        public String f37367d;

        /* JADX INFO: renamed from: e */
        public String f37368e;
    }

    public C7702c(ArrayList<String> arrayList) {
        Activity activity = (Activity) C7699b.m41013m().m41092e();
        this.f37363f = activity;
        if (activity != null) {
            this.f37359b = (LayoutInflater) activity.getSystemService("layout_inflater");
        }
        this.f37358a = arrayList;
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: a */
    public void m41141a(int i10, View view, a aVar) {
        if (getCount() == 1) {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bar_item_all_bac));
            return;
        }
        if (i10 == 0) {
            if (this.f37360c && this.f37362e) {
                aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bar_item_middle_bac));
                return;
            } else {
                aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bar_item_up_bac));
                return;
            }
        }
        if (i10 != getCount() - 1) {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bar_item_middle_bac));
        } else if (this.f37360c && this.f37362e) {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bar_item_middle_bac));
        } else {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bar_item_down_bac));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m41144b(boolean z10) {
        this.f37362e = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<String> arrayList = this.f37358a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public void m41143a(boolean z10) {
        this.f37360c = z10;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String getItem(int i10) {
        ArrayList<String> arrayList = this.f37358a;
        if (arrayList == null || arrayList.size() <= i10 || i10 < 0) {
            return null;
        }
        return this.f37358a.get(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m41142a(String str) {
        this.f37361d = str;
    }
}
