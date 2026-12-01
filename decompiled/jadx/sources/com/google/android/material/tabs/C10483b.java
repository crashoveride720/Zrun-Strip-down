package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.material.tabs.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C10483b {

    /* JADX INFO: renamed from: a */
    public final TabLayout f63611a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f63612b;

    /* JADX INFO: renamed from: c */
    public final boolean f63613c;

    /* JADX INFO: renamed from: d */
    public final boolean f63614d;

    /* JADX INFO: renamed from: e */
    public final b f63615e;

    /* JADX INFO: renamed from: f */
    public RecyclerView.AbstractC1126h<?> f63616f;

    /* JADX INFO: renamed from: g */
    public boolean f63617g;

    /* JADX INFO: renamed from: h */
    public c f63618h;

    /* JADX INFO: renamed from: i */
    public TabLayout.InterfaceC10475d f63619i;

    /* JADX INFO: renamed from: j */
    public RecyclerView.AbstractC1128j f63620j;

    /* JADX INFO: renamed from: com.google.android.material.tabs.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo61173a(TabLayout.C10478g c10478g, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.b$c */
    public static class c extends ViewPager2.AbstractC1269i {

        /* JADX INFO: renamed from: a */
        public final WeakReference<TabLayout> f63622a;

        /* JADX INFO: renamed from: b */
        public int f63623b;

        /* JADX INFO: renamed from: c */
        public int f63624c;

        public c(TabLayout tabLayout) {
            this.f63622a = new WeakReference<>(tabLayout);
            m61174d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
        /* JADX INFO: renamed from: a */
        public void mo6740a(int i10) {
            this.f63623b = this.f63624c;
            this.f63624c = i10;
            TabLayout tabLayout = this.f63622a.get();
            if (tabLayout != null) {
                tabLayout.m61089U(this.f63624c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
        /* JADX INFO: renamed from: b */
        public void mo6761b(int i10, float f10, int i11) {
            TabLayout tabLayout = this.f63622a.get();
            if (tabLayout != null) {
                int i12 = this.f63624c;
                boolean z10 = true;
                if (i12 == 2 && this.f63623b != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.f63623b == 0) {
                    z10 = false;
                }
                tabLayout.m61083O(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
        /* JADX INFO: renamed from: c */
        public void mo6741c(int i10) {
            TabLayout tabLayout = this.f63622a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f63624c;
            tabLayout.m61079K(tabLayout.getTabAt(i10), i11 == 0 || (i11 == 2 && this.f63623b == 0));
        }

        /* JADX INFO: renamed from: d */
        public void m61174d() {
            this.f63624c = 0;
            this.f63623b = 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.b$d */
    public static class d implements TabLayout.InterfaceC10475d {

        /* JADX INFO: renamed from: a */
        public final ViewPager2 f63625a;

        /* JADX INFO: renamed from: b */
        public final boolean f63626b;

        public d(ViewPager2 viewPager2, boolean z10) {
            this.f63625a = viewPager2;
            this.f63626b = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC10474c
        /* JADX INFO: renamed from: a */
        public void mo61110a(TabLayout.C10478g c10478g) {
            this.f63625a.m6730j(c10478g.m61130g(), this.f63626b);
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC10474c
        /* JADX INFO: renamed from: b */
        public void mo61111b(TabLayout.C10478g c10478g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC10474c
        /* JADX INFO: renamed from: c */
        public void mo61112c(TabLayout.C10478g c10478g) {
        }
    }

    public C10483b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, boolean z11, b bVar) {
        this.f63611a = tabLayout;
        this.f63612b = viewPager2;
        this.f63613c = z10;
        this.f63614d = z11;
        this.f63615e = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m61171a() {
        if (this.f63617g) {
            C18248r0.m88772a("TabLayoutMediator is already attached");
            return;
        }
        RecyclerView.AbstractC1126h<?> adapter = this.f63612b.getAdapter();
        this.f63616f = adapter;
        if (adapter == null) {
            C18248r0.m88772a("TabLayoutMediator attached before ViewPager2 has an adapter");
            return;
        }
        this.f63617g = true;
        c cVar = new c(this.f63611a);
        this.f63618h = cVar;
        this.f63612b.m6727g(cVar);
        d dVar = new d(this.f63612b, this.f63614d);
        this.f63619i = dVar;
        this.f63611a.m61091h(dVar);
        if (this.f63613c) {
            a aVar = new a();
            this.f63620j = aVar;
            this.f63616f.registerAdapterDataObserver(aVar);
        }
        m61172b();
        this.f63611a.m61081M(this.f63612b.getCurrentItem(), LlmConfig.TEMPERATURE_MIN, true);
    }

    /* JADX INFO: renamed from: b */
    public void m61172b() {
        this.f63611a.m61075G();
        RecyclerView.AbstractC1126h<?> abstractC1126h = this.f63616f;
        if (abstractC1126h != null) {
            int itemCount = abstractC1126h.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                TabLayout.C10478g c10478gM61072D = this.f63611a.m61072D();
                this.f63615e.mo61173a(c10478gM61072D, i10);
                this.f63611a.m61094k(c10478gM61072D, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f63612b.getCurrentItem(), this.f63611a.getTabCount() - 1);
                if (iMin != this.f63611a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f63611a;
                    tabLayout.m61078J(tabLayout.getTabAt(iMin));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.b$a */
    public class a extends RecyclerView.AbstractC1128j {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            C10483b.this.m61172b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeChanged(int i10, int i11) {
            C10483b.this.m61172b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeInserted(int i10, int i11) {
            C10483b.this.m61172b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeMoved(int i10, int i11, int i12) {
            C10483b.this.m61172b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeRemoved(int i10, int i11) {
            C10483b.this.m61172b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            C10483b.this.m61172b();
        }
    }

    public C10483b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, b bVar) {
        this(tabLayout, viewPager2, z10, true, bVar);
    }

    public C10483b(TabLayout tabLayout, ViewPager2 viewPager2, b bVar) {
        this(tabLayout, viewPager2, true, bVar);
    }
}
