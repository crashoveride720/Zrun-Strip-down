package com.baidu.platform.comapi.walknavi.p199k.p200d;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.platform.comapi.walknavi.p182c.C7701b;
import com.baidu.platform.comapi.walknavi.p199k.C7760c;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.d.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7761a {

    /* JADX INFO: renamed from: a */
    private ViewGroup f37660a;

    /* JADX INFO: renamed from: b */
    private LinearLayout f37661b;

    /* JADX INFO: renamed from: c */
    private View f37662c;

    /* JADX INFO: renamed from: d */
    private ListView f37663d;

    /* JADX INFO: renamed from: e */
    private View f37664e;

    /* JADX INFO: renamed from: f */
    private View f37665f;

    /* JADX INFO: renamed from: g */
    private Activity f37666g;

    /* JADX INFO: renamed from: h */
    private final C7760c f37667h;

    public C7761a(ViewGroup viewGroup, Activity activity, C7760c c7760c) {
        this.f37660a = viewGroup;
        this.f37666g = activity;
        this.f37667h = c7760c;
    }

    /* JADX INFO: renamed from: a */
    public void m41661a(MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
        if (mapBaseIndoorMapInfo == null) {
            return;
        }
        String id2 = mapBaseIndoorMapInfo.getID();
        String curFloor = mapBaseIndoorMapInfo.getCurFloor();
        int count = 0;
        this.f37661b.setVisibility(0);
        ArrayList<String> floors = mapBaseIndoorMapInfo.getFloors();
        if (floors == null || floors.size() == 0) {
            return;
        }
        this.f37663d.setLayoutParams(m41659a(floors, this.f37663d, this.f37663d.getLayoutParams()));
        C7701b c7701b = new C7701b(floors);
        if (floors.size() > 3) {
            c7701b.m41144b(true);
            View view = this.f37664e;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f37665f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            c7701b.m41144b(false);
            View view3 = this.f37664e;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.f37665f;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        c7701b.m41143a(true);
        c7701b.m41142a(id2);
        c7701b.m41139b(curFloor);
        this.f37663d.setAdapter((ListAdapter) c7701b);
        int iM41137a = c7701b.m41137a();
        if (iM41137a >= this.f37663d.getLastVisiblePosition()) {
            count = iM41137a + 2;
            if (count >= c7701b.getCount() - 1) {
                count = c7701b.getCount() - 1;
            }
        } else if (iM41137a > this.f37663d.getFirstVisiblePosition() || (iM41137a = iM41137a - 2) > 0) {
            count = iM41137a;
        }
        c7701b.notifyDataSetChanged();
        this.f37663d.setSelection(count);
    }

    /* JADX INFO: renamed from: b */
    public void m41663b() {
        this.f37661b = (LinearLayout) this.f37660a.findViewById(C3594R.id.indoor_bar_container);
        if (this.f37662c == null) {
            this.f37662c = C7865a.m42372a(this.f37666g, C3594R.layout.wsdk_layout_indoor_bar, null);
        }
        this.f37664e = this.f37662c.findViewById(C3594R.id.up_scroll);
        this.f37665f = this.f37662c.findViewById(C3594R.id.down_scroll);
        this.f37661b.addView(this.f37662c);
        this.f37663d = (ListView) this.f37662c.findViewById(C3594R.id.bar_a_list);
    }

    /* JADX INFO: renamed from: c */
    public void m41664c() {
        if (this.f37661b == null || !WorkModeConfig.m41893b().m41900d()) {
            return;
        }
        this.f37661b.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public void m41660a() {
        this.f37661b.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public void m41662a(String str) {
        int count = 0;
        this.f37661b.setVisibility(0);
        C7701b c7701b = (C7701b) this.f37663d.getAdapter();
        if (c7701b == null) {
            return;
        }
        c7701b.m41139b(str);
        int iM41137a = c7701b.m41137a();
        if (iM41137a >= this.f37663d.getLastVisiblePosition()) {
            count = iM41137a + 2;
            if (count >= c7701b.getCount() - 1) {
                count = c7701b.getCount() - 1;
            }
        } else if (iM41137a > this.f37663d.getFirstVisiblePosition() || (iM41137a = iM41137a - 2) > 0) {
            count = iM41137a;
        }
        c7701b.notifyDataSetChanged();
        this.f37663d.setSelection(count);
    }

    /* JADX INFO: renamed from: a */
    private ViewGroup.LayoutParams m41659a(List<String> list, View view, ViewGroup.LayoutParams layoutParams) {
        if (list != null) {
            int size = list.size();
            Activity activity = this.f37666g;
            if (size > 5) {
                layoutParams.height = C7857h.m42333a(activity, 185);
                return layoutParams;
            }
            layoutParams.height = C7857h.m42333a(activity, (list.size() * 37) - 2);
        }
        return layoutParams;
    }
}
