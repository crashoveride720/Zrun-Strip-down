package com.baidu.navisdk.module.vmsr;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4763k;
import com.baidu.navisdk.p159ui.widget.BNBaseFloatView;
import com.baidu.navisdk.util.common.C7288s;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.vmsr.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5380b extends BNBaseFloatView implements C4751a.a {

    /* JADX INFO: renamed from: a */
    private ListView f26311a;

    /* JADX INFO: renamed from: b */
    private ArrayAdapter f26312b;

    /* JADX INFO: renamed from: c */
    private ArrayList f26313c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vmsr.b$a */
    public static class a extends ArrayAdapter {
        public a(Context context, int i10, List<String> list) {
            super(context, i10, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = new TextView(getContext());
            }
            TextView textView = (TextView) view;
            textView.setText((String) getItem(i10));
            textView.setTextColor(-256);
            return view;
        }
    }

    public C5380b(Activity activity) {
        super(activity);
        new Handler(Looper.getMainLooper());
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseFloatView
    public void hide() {
        C4751a.m21395a().m21399a((C4751a.a) this);
        super.hide();
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseFloatView
    public View initViews() {
        View viewInflate = JarUtils.inflate(getContext(), C4662R.layout.vmsr_debug_layout, null);
        this.f26311a = (ListView) viewInflate.findViewById(C4662R.id.vmsr_debug_list);
        this.f26313c = new ArrayList();
        a aVar = new a(getContext(), R.layout.simple_expandable_list_item_1, this.f26313c);
        this.f26312b = aVar;
        this.f26311a.setAdapter((ListAdapter) aVar);
        this.f26311a.setStackFromBottom(true);
        return viewInflate;
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4763k) {
            this.f26313c.add("[" + C7288s.m38270a(C7288s.f34832b) + "]" + ((C4763k) obj).f22444a);
            this.f26312b.notifyDataSetInvalidated();
            getFloatView().requestLayout();
            getFloatView().invalidate();
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseFloatView
    public boolean show() {
        C4751a.m21395a().m21400a(this, C4763k.class, new Class[0]);
        return super.show();
    }
}
