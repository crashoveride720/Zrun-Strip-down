package com.baidu.navisdk.module.newguide.settings.drag;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.drag.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5139a extends C1167l.e {

    /* JADX INFO: renamed from: a */
    private Drawable f24810a = null;

    /* JADX INFO: renamed from: b */
    private int f24811b = -1;

    /* JADX INFO: renamed from: c */
    private a f24812c;

    /* JADX INFO: renamed from: d */
    private b f24813d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.drag.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo23940a(int i10, int i11);

        /* JADX INFO: renamed from: a */
        boolean mo23941a(int i10);

        /* JADX INFO: renamed from: b */
        void mo23942b(int i10);

        /* JADX INFO: renamed from: c */
        boolean mo23943c(int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.drag.a$b */
    public interface b {
        /* JADX INFO: renamed from: B */
        void mo23944B();

        /* JADX INFO: renamed from: c0 */
        void mo23945c0();
    }

    public C5139a(a aVar) {
        this.f24812c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public C5139a m23939a(b bVar) {
        this.f24813d = bVar;
        return this;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        super.clearView(recyclerView, abstractC1122d0);
        abstractC1122d0.itemView.setAlpha(1.0f);
        Drawable drawable = this.f24810a;
        if (drawable != null) {
            abstractC1122d0.itemView.setBackgroundDrawable(drawable);
        }
        int i10 = this.f24811b;
        if (i10 != -1) {
            abstractC1122d0.itemView.setBackgroundColor(i10);
        }
        b bVar = this.f24813d;
        if (bVar != null) {
            bVar.mo23944B();
        }
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        int adapterPosition = abstractC1122d0.getAdapterPosition();
        int i10 = recyclerView.getLayoutManager() instanceof GridLayoutManager ? 15 : 3;
        if (this.f24812c.mo23943c(adapterPosition)) {
            i10 = 0;
        }
        this.f24812c.mo23941a(adapterPosition);
        return C1167l.e.makeMovementFlags(i10, 0);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean isItemViewSwipeEnabled() {
        return super.isItemViewSwipeEnabled();
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean isLongPressDragEnabled() {
        return super.isLongPressDragEnabled();
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, float f10, float f11, int i10, boolean z10) {
        if (i10 != 1) {
            super.onChildDraw(canvas, recyclerView, abstractC1122d0, f10, f11, i10, z10);
            return;
        }
        abstractC1122d0.itemView.setAlpha(1.0f - (Math.abs(f10) / abstractC1122d0.itemView.getWidth()));
        abstractC1122d0.itemView.setTranslationX(f10);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1) {
        this.f24812c.mo23940a(abstractC1122d0.getAdapterPosition(), abstractC1122d1.getAdapterPosition());
        return true;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onSelectedChanged(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        if (i10 != 0) {
            if (this.f24810a == null && this.f24811b == -1) {
                Drawable background = abstractC1122d0.itemView.getBackground();
                if (background == null) {
                    this.f24811b = 0;
                } else {
                    this.f24810a = background;
                }
            }
            abstractC1122d0.itemView.setBackgroundColor(-3355444);
            b bVar = this.f24813d;
            if (bVar != null) {
                bVar.mo23945c0();
            }
        }
        super.onSelectedChanged(abstractC1122d0, i10);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onSwiped(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        this.f24812c.mo23942b(abstractC1122d0.getAdapterPosition());
    }
}
