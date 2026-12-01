package com.baidu.navisdk.module.carlogo.views;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.AbstractC1259a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.carlogo.datas.C5014c;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5030a extends AbstractC1259a {

    /* JADX INFO: renamed from: a */
    private Context f24041a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C5014c> f24042b;

    /* JADX INFO: renamed from: c */
    private SparseArray<BN3DCarLogoPageItem> f24043c;

    /* JADX INFO: renamed from: d */
    private b f24044d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.a$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24045a;

        public a(int i10) {
            this.f24045a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5030a.this.f24044d != null) {
                C5030a.this.f24044d.mo23068b(this.f24045a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo23066a();

        /* JADX INFO: renamed from: a */
        boolean mo23067a(int i10);

        /* JADX INFO: renamed from: b */
        void mo23068b(int i10);
    }

    public C5030a(Context context, ArrayList<C5014c> arrayList, b bVar) {
        this.f24041a = context;
        this.f24044d = bVar;
        m23097a(arrayList);
    }

    /* JADX INFO: renamed from: c */
    private boolean m23094c(int i10) {
        b bVar = this.f24044d;
        return bVar != null && bVar.mo23067a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m23096a() {
        SparseArray<BN3DCarLogoPageItem> sparseArray;
        SparseArray<BN3DCarLogoPageItem> sparseArray2 = this.f24043c;
        if (sparseArray2 != null && sparseArray2.size() > 0) {
            int size = this.f24043c.size();
            int i10 = 0;
            while (true) {
                sparseArray = this.f24043c;
                if (i10 >= size) {
                    break;
                }
                BN3DCarLogoPageItem bN3DCarLogoPageItemValueAt = sparseArray.valueAt(i10);
                if (bN3DCarLogoPageItemValueAt != null) {
                    bN3DCarLogoPageItemValueAt.setOnClickListener(null);
                    bN3DCarLogoPageItemValueAt.m23077b();
                }
                i10++;
            }
            sparseArray.clear();
            this.f24043c = null;
        }
        this.f24042b = null;
        this.f24044d = null;
        this.f24041a = null;
    }

    /* JADX INFO: renamed from: b */
    public BN3DCarLogoPageItem m23098b(int i10) {
        SparseArray<BN3DCarLogoPageItem> sparseArray;
        C5014c c5014c;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoAdapter", "getPageItemByCarId: " + i10);
        }
        ArrayList<C5014c> arrayList = this.f24042b;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i11 = 0;
            while (i11 < this.f24042b.size() && ((c5014c = this.f24042b.get(i11)) == null || c5014c.f23982a != i10)) {
                i11++;
            }
            if (i11 != this.f24042b.size() && (sparseArray = this.f24043c) != null) {
                return sparseArray.get(i11);
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        SparseArray<BN3DCarLogoPageItem> sparseArray = this.f24043c;
        if (sparseArray != null) {
            sparseArray.remove(i10);
        }
        if (obj instanceof BN3DCarLogoPageItem) {
            BN3DCarLogoPageItem bN3DCarLogoPageItem = (BN3DCarLogoPageItem) obj;
            viewGroup.removeView(bN3DCarLogoPageItem);
            bN3DCarLogoPageItem.setOnClickListener(null);
            bN3DCarLogoPageItem.m23077b();
        }
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getCount() {
        ArrayList<C5014c> arrayList = this.f24042b;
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
        BN3DCarLogoPageItem bN3DCarLogoPageItem = (BN3DCarLogoPageItem) LayoutInflater.from(this.f24041a).inflate(C4662R.layout.nsdk_layout_3d_car_logo_item, viewGroup, false);
        C5014c c5014c = this.f24042b.get(i10);
        bN3DCarLogoPageItem.m23076a(c5014c.m23023a(this.f24044d.mo23066a()), m23094c(i10));
        if (c5014c.m23028h()) {
            bN3DCarLogoPageItem.m23074a(c5014c.f23981q);
        }
        bN3DCarLogoPageItem.setTag(Integer.valueOf(c5014c.f23982a));
        SparseArray<BN3DCarLogoPageItem> sparseArray = this.f24043c;
        if (sparseArray != null) {
            sparseArray.put(i10, bN3DCarLogoPageItem);
        }
        bN3DCarLogoPageItem.setOnClickListener(new a(i10));
        viewGroup.addView(bN3DCarLogoPageItem);
        return bN3DCarLogoPageItem;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    /* JADX INFO: renamed from: a */
    public void m23097a(ArrayList<C5014c> arrayList) {
        if (arrayList != null) {
            this.f24042b = new ArrayList<>(arrayList);
        } else {
            this.f24042b = null;
        }
        if (this.f24043c != null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f24043c = new SparseArray<>(arrayList.size());
    }

    /* JADX INFO: renamed from: a */
    public BN3DCarLogoPageItem m23095a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoAdapter", "getPageItem: " + i10);
        }
        SparseArray<BN3DCarLogoPageItem> sparseArray = this.f24043c;
        if (sparseArray != null) {
            return sparseArray.get(i10);
        }
        return null;
    }
}
