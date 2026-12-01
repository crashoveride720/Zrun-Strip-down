package com.baidu.navisdk.module.newguide.settings.drag;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.C0826s;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.drag.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5140b implements RecyclerView.InterfaceC1138t {

    /* JADX INFO: renamed from: a */
    private C0826s f24814a;

    /* JADX INFO: renamed from: b */
    private RecyclerView f24815b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.drag.b$b */
    public class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewFindChildViewUnder = AbstractC5140b.this.f24815b.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (viewFindChildViewUnder != null) {
                AbstractC5140b.this.m23948b(AbstractC5140b.this.f24815b.getChildViewHolder(viewFindChildViewUnder));
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            View viewFindChildViewUnder = AbstractC5140b.this.f24815b.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (viewFindChildViewUnder == null) {
                return true;
            }
            AbstractC5140b.this.mo23947a(AbstractC5140b.this.f24815b.getChildViewHolder(viewFindChildViewUnder));
            return true;
        }
    }

    public AbstractC5140b(RecyclerView recyclerView) {
        this.f24815b = recyclerView;
        this.f24814a = new C0826s(recyclerView.getContext(), new b());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo23947a(RecyclerView.AbstractC1122d0 abstractC1122d0);

    /* JADX INFO: renamed from: b */
    public void m23948b(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f24814a.m4295a(motionEvent);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
    public void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f24814a.m4295a(motionEvent);
    }
}
