package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Locale;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.viewpager2.widget.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1279e extends RecyclerView.AbstractC1139u {

    /* JADX INFO: renamed from: b */
    public ViewPager2.AbstractC1269i f5959b;

    /* JADX INFO: renamed from: c */
    public final ViewPager2 f5960c;

    /* JADX INFO: renamed from: d */
    public final RecyclerView f5961d;

    /* JADX INFO: renamed from: e */
    public final LinearLayoutManager f5962e;

    /* JADX INFO: renamed from: f */
    public int f5963f;

    /* JADX INFO: renamed from: g */
    public int f5964g;

    /* JADX INFO: renamed from: h */
    public a f5965h;

    /* JADX INFO: renamed from: i */
    public int f5966i;

    /* JADX INFO: renamed from: j */
    public int f5967j;

    /* JADX INFO: renamed from: k */
    public boolean f5968k;

    /* JADX INFO: renamed from: l */
    public boolean f5969l;

    /* JADX INFO: renamed from: m */
    public boolean f5970m;

    /* JADX INFO: renamed from: n */
    public boolean f5971n;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f5972a;

        /* JADX INFO: renamed from: b */
        public float f5973b;

        /* JADX INFO: renamed from: c */
        public int f5974c;

        /* JADX INFO: renamed from: a */
        public void m6792a() {
            this.f5972a = -1;
            this.f5973b = LlmConfig.TEMPERATURE_MIN;
            this.f5974c = 0;
        }
    }

    public C1279e(ViewPager2 viewPager2) {
        this.f5960c = viewPager2;
        RecyclerView recyclerView = viewPager2.f5919j;
        this.f5961d = recyclerView;
        this.f5962e = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f5965h = new a();
        m6788l();
    }

    /* JADX INFO: renamed from: a */
    public final void m6777a(int i10, float f10, int i11) {
        ViewPager2.AbstractC1269i abstractC1269i = this.f5959b;
        if (abstractC1269i != null) {
            abstractC1269i.mo6761b(i10, f10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6778b(int i10) {
        ViewPager2.AbstractC1269i abstractC1269i = this.f5959b;
        if (abstractC1269i != null) {
            abstractC1269i.mo6741c(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6779c(int i10) {
        if ((this.f5963f == 3 && this.f5964g == 0) || this.f5964g == i10) {
            return;
        }
        this.f5964g = i10;
        ViewPager2.AbstractC1269i abstractC1269i = this.f5959b;
        if (abstractC1269i != null) {
            abstractC1269i.mo6740a(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m6780d() {
        return this.f5962e.findFirstVisibleItemPosition();
    }

    /* JADX INFO: renamed from: e */
    public double m6781e() {
        m6791o();
        a aVar = this.f5965h;
        return ((double) aVar.f5972a) + ((double) aVar.f5973b);
    }

    /* JADX INFO: renamed from: f */
    public int m6782f() {
        return this.f5964g;
    }

    /* JADX INFO: renamed from: g */
    public boolean m6783g() {
        return this.f5971n;
    }

    /* JADX INFO: renamed from: h */
    public boolean m6784h() {
        return this.f5964g == 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6785i() {
        int i10 = this.f5963f;
        return i10 == 1 || i10 == 4;
    }

    /* JADX INFO: renamed from: j */
    public void m6786j() {
        this.f5970m = true;
    }

    /* JADX INFO: renamed from: k */
    public void m6787k(int i10, boolean z10) {
        this.f5963f = z10 ? 2 : 3;
        this.f5971n = false;
        boolean z11 = this.f5967j != i10;
        this.f5967j = i10;
        m6779c(2);
        if (z11) {
            m6778b(i10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6788l() {
        this.f5963f = 0;
        this.f5964g = 0;
        this.f5965h.m6792a();
        this.f5966i = -1;
        this.f5967j = -1;
        this.f5968k = false;
        this.f5969l = false;
        this.f5971n = false;
        this.f5970m = false;
    }

    /* JADX INFO: renamed from: m */
    public void m6789m(ViewPager2.AbstractC1269i abstractC1269i) {
        this.f5959b = abstractC1269i;
    }

    /* JADX INFO: renamed from: n */
    public final void m6790n(boolean z10) {
        this.f5971n = z10;
        this.f5963f = z10 ? 4 : 1;
        int i10 = this.f5967j;
        if (i10 != -1) {
            this.f5966i = i10;
            this.f5967j = -1;
        } else if (this.f5966i == -1) {
            this.f5966i = m6780d();
        }
        m6779c(1);
    }

    /* JADX INFO: renamed from: o */
    public final void m6791o() {
        int top;
        a aVar = this.f5965h;
        int iFindFirstVisibleItemPosition = this.f5962e.findFirstVisibleItemPosition();
        aVar.f5972a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            aVar.m6792a();
            return;
        }
        View viewFindViewByPosition = this.f5962e.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            aVar.m6792a();
            return;
        }
        int leftDecorationWidth = this.f5962e.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f5962e.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f5962e.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f5962e.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f5962e.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f5961d.getPaddingLeft();
            if (this.f5960c.m6724d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f5961d.getPaddingTop();
        }
        int i10 = -top;
        aVar.f5974c = i10;
        if (i10 >= 0) {
            aVar.f5973b = height == 0 ? LlmConfig.TEMPERATURE_MIN : i10 / height;
        } else if (new C1275a(this.f5962e).m6769d()) {
            C18248r0.m88772a("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            C18248r0.m88772a(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f5974c)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
    public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        if (!(this.f5963f == 1 && this.f5964g == 1) && i10 == 1) {
            m6790n(false);
            return;
        }
        if (m6785i() && i10 == 2) {
            if (this.f5969l) {
                m6779c(2);
                this.f5968k = true;
                return;
            }
            return;
        }
        if (m6785i() && i10 == 0) {
            m6791o();
            boolean z10 = this.f5969l;
            a aVar = this.f5965h;
            if (!z10) {
                int i11 = aVar.f5972a;
                if (i11 != -1) {
                    m6777a(i11, LlmConfig.TEMPERATURE_MIN, 0);
                }
            } else if (aVar.f5974c == 0) {
                int i12 = this.f5966i;
                int i13 = aVar.f5972a;
                if (i12 != i13) {
                    m6778b(i13);
                }
            }
            m6779c(0);
            m6788l();
        }
        if (this.f5963f == 2 && i10 == 0 && this.f5970m) {
            m6791o();
            a aVar2 = this.f5965h;
            if (aVar2.f5974c == 0) {
                int i14 = this.f5967j;
                int i15 = aVar2.f5972a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    m6778b(i15);
                }
                m6779c(0);
                m6788l();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        a aVar;
        int i12;
        this.f5969l = true;
        m6791o();
        if (this.f5968k) {
            this.f5968k = false;
            if (i11 > 0) {
                aVar = this.f5965h;
                if (aVar.f5974c != 0) {
                    i12 = aVar.f5972a + 1;
                } else {
                    i12 = this.f5965h.f5972a;
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f5960c.m6724d()) {
                        aVar = this.f5965h;
                        if (aVar.f5974c != 0) {
                            i12 = aVar.f5972a + 1;
                        }
                    }
                }
                i12 = this.f5965h.f5972a;
            }
            this.f5967j = i12;
            if (this.f5966i != i12) {
                m6778b(i12);
            }
        } else if (this.f5963f == 0) {
            int i13 = this.f5965h.f5972a;
            if (i13 == -1) {
                i13 = 0;
            }
            m6778b(i13);
        }
        a aVar2 = this.f5965h;
        int i14 = aVar2.f5972a;
        if (i14 == -1) {
            i14 = 0;
        }
        m6777a(i14, aVar2.f5973b, aVar2.f5974c);
        a aVar3 = this.f5965h;
        int i15 = aVar3.f5972a;
        int i16 = this.f5967j;
        if ((i15 == i16 || i16 == -1) && aVar3.f5974c == 0 && this.f5964g != 1) {
            m6779c(0);
            m6788l();
        }
    }
}
