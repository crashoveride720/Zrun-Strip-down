package p778z9;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import kotlin.jvm.internal.C15520o0;
import p678v9.C19275e;
import p752y9.InterfaceC20565c;
import p752y9.InterfaceC20570h;

/* JADX INFO: renamed from: z9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C21113a extends C1167l.e {

    /* JADX INFO: renamed from: e */
    public int f102616e;

    /* JADX INFO: renamed from: f */
    public C19275e.a f102617f;

    /* JADX INFO: renamed from: g */
    public C19275e.a f102618g;

    /* JADX INFO: renamed from: h */
    public Integer f102619h;

    /* JADX INFO: renamed from: a */
    public void m98630a(C19275e.a aVar, C19275e.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        recyclerView.getClass();
        abstractC1122d0.getClass();
        super.clearView(recyclerView, abstractC1122d0);
        View viewFindViewWithTag = abstractC1122d0.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        }
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        int iM96991a;
        recyclerView.getClass();
        abstractC1122d0.getClass();
        int i10 = 0;
        if (abstractC1122d0 instanceof C19275e.a) {
            Object objM93082k = ((C19275e.a) abstractC1122d0).m93082k();
            int iM96984a = objM93082k instanceof InterfaceC20565c ? ((InterfaceC20565c) objM93082k).m96984a() : 0;
            iM96991a = objM93082k instanceof InterfaceC20570h ? ((InterfaceC20570h) objM93082k).m96991a() : 0;
            i10 = iM96984a;
        } else {
            iM96991a = 0;
        }
        return C1167l.e.makeMovementFlags(i10, iM96991a);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public float getSwipeThreshold(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        abstractC1122d0.getClass();
        return 1.0f;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, float f10, float f11, int i10, boolean z10) {
        canvas.getClass();
        recyclerView.getClass();
        abstractC1122d0.getClass();
        if (i10 != 1) {
            super.onChildDraw(canvas, recyclerView, abstractC1122d0, f10, f11, i10, z10);
            return;
        }
        View viewFindViewWithTag = abstractC1122d0.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(f10);
        } else {
            super.onChildDraw(canvas, recyclerView, abstractC1122d0, f10, f11, i10, z10);
        }
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1) {
        recyclerView.getClass();
        abstractC1122d0.getClass();
        abstractC1122d1.getClass();
        C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
        if (c19275eM8221f == null) {
            c19275eM8221f = null;
        }
        if (c19275eM8221f == null) {
            return false;
        }
        int childLayoutPosition = recyclerView.getChildLayoutPosition(abstractC1122d0.itemView);
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(abstractC1122d1.itemView);
        List<Object> listM93043E = c19275eM8221f.m93043E();
        List<Object> list = C15520o0.m79923l(listM93043E) ? listM93043E : null;
        if (list == null || !(abstractC1122d0 instanceof C19275e.a) || !(abstractC1122d1 instanceof C19275e.a) || !c19275eM8221f.m93051M(childLayoutPosition2)) {
            return false;
        }
        int iM93073y = childLayoutPosition - c19275eM8221f.m93073y();
        int iM93073y2 = childLayoutPosition2 - c19275eM8221f.m93073y();
        Object obj = list.get(iM93073y);
        list.remove(iM93073y);
        list.add(iM93073y2, obj);
        c19275eM8221f.notifyItemMoved(childLayoutPosition, childLayoutPosition2);
        if (this.f102619h == null) {
            this.f102619h = Integer.valueOf(((C19275e.a) abstractC1122d1).getBindingAdapterPosition());
        }
        this.f102617f = (C19275e.a) abstractC1122d0;
        this.f102618g = (C19275e.a) abstractC1122d1;
        return true;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onSelectedChanged(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        Integer num;
        if (i10 != 0) {
            this.f102616e = i10;
            return;
        }
        C19275e.a aVar = this.f102617f;
        C19275e.a aVar2 = this.f102618g;
        if (this.f102616e == 2 && aVar != null && aVar2 != null && (num = this.f102619h) != null) {
            int bindingAdapterPosition = aVar.getBindingAdapterPosition();
            if (num == null || num.intValue() != bindingAdapterPosition) {
                m98630a(aVar, aVar2);
            }
        }
        this.f102619h = null;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onSwiped(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        abstractC1122d0.getClass();
        RecyclerView.AbstractC1126h<? extends RecyclerView.AbstractC1122d0> bindingAdapter = abstractC1122d0.getBindingAdapter();
        C19275e c19275e = bindingAdapter instanceof C19275e ? (C19275e) bindingAdapter : null;
        if (c19275e == null) {
            return;
        }
        int layoutPosition = abstractC1122d0.getLayoutPosition();
        int iM93073y = c19275e.m93073y();
        if (layoutPosition < iM93073y) {
            c19275e.m93061W(Integer.valueOf(layoutPosition), true);
            return;
        }
        List<Object> listM93043E = c19275e.m93043E();
        List<Object> list = C15520o0.m79923l(listM93043E) ? listM93043E : null;
        if (list != null) {
            list.remove(layoutPosition - iM93073y);
            c19275e.notifyItemRemoved(layoutPosition);
        }
    }
}
