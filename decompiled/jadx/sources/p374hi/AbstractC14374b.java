package p374hi;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: hi.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC14374b extends RecyclerView.AbstractC1126h<RecyclerView.AbstractC1122d0> {

    /* JADX INFO: renamed from: q */
    public RecyclerView.AbstractC1126h<RecyclerView.AbstractC1122d0> f79070q;

    /* JADX INFO: renamed from: r */
    public int f79071r = C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION;

    /* JADX INFO: renamed from: s */
    public Interpolator f79072s = new LinearInterpolator();

    /* JADX INFO: renamed from: t */
    public int f79073t = -1;

    /* JADX INFO: renamed from: u */
    public boolean f79074u = true;

    public AbstractC14374b(RecyclerView.AbstractC1126h<RecyclerView.AbstractC1122d0> abstractC1126h) {
        this.f79070q = abstractC1126h;
    }

    /* JADX INFO: renamed from: b */
    public abstract Animator[] mo75153b(View view);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f79070q.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return this.f79070q.getItemId(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        return this.f79070q.getItemViewType(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f79070q.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        this.f79070q.onBindViewHolder(abstractC1122d0, i10);
        int adapterPosition = abstractC1122d0.getAdapterPosition();
        if (this.f79074u && adapterPosition <= this.f79073t) {
            C14376d.m75154a(abstractC1122d0.itemView);
            return;
        }
        for (Animator animator : mo75153b(abstractC1122d0.itemView)) {
            animator.setDuration(this.f79071r).start();
            animator.setInterpolator(this.f79072s);
        }
        this.f79073t = adapterPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public RecyclerView.AbstractC1122d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return this.f79070q.onCreateViewHolder(viewGroup, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f79070q.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onViewAttachedToWindow(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        super.onViewAttachedToWindow(abstractC1122d0);
        this.f79070q.onViewAttachedToWindow(abstractC1122d0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onViewDetachedFromWindow(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        super.onViewDetachedFromWindow(abstractC1122d0);
        this.f79070q.onViewDetachedFromWindow(abstractC1122d0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onViewRecycled(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        this.f79070q.onViewRecycled(abstractC1122d0);
        super.onViewRecycled(abstractC1122d0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void registerAdapterDataObserver(RecyclerView.AbstractC1128j abstractC1128j) {
        super.registerAdapterDataObserver(abstractC1128j);
        this.f79070q.registerAdapterDataObserver(abstractC1128j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void unregisterAdapterDataObserver(RecyclerView.AbstractC1128j abstractC1128j) {
        super.unregisterAdapterDataObserver(abstractC1128j);
        this.f79070q.unregisterAdapterDataObserver(abstractC1128j);
    }
}
