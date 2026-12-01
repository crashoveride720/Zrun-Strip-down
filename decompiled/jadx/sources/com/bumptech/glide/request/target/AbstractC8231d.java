package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p302e9.InterfaceC13314e;
import p365h9.C14196k;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8231d<T extends View, Z> implements Target<Z> {
    private static final String TAG = "CustomViewTarget";
    private static final int VIEW_TAG_ID = R$id.glide_custom_view_target_tag;
    private View.OnAttachStateChangeListener attachStateListener;
    private boolean isAttachStateListenerAdded;
    private boolean isClearedByUs;
    private final b sizeDeterminer;
    protected final T view;

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.d$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC8231d.this.resumeMyRequest();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC8231d.this.pauseMyRequest();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.d$b */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static Integer f39885e;

        /* JADX INFO: renamed from: a */
        public final View f39886a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC8237j> f39887b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public boolean f39888c;

        /* JADX INFO: renamed from: d */
        public a f39889d;

        /* JADX INFO: renamed from: com.bumptech.glide.request.target.d$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a */
            public final WeakReference<b> f39890a;

            public a(b bVar) {
                this.f39890a = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC8231d.TAG, 2)) {
                    Log.v(AbstractC8231d.TAG, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f39890a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.m43721a();
                return true;
            }
        }

        public b(View view) {
            this.f39886a = view;
        }

        /* JADX INFO: renamed from: c */
        public static int m43720c(Context context) {
            if (f39885e == null) {
                Display defaultDisplay = ((WindowManager) C14196k.m74656d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f39885e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f39885e.intValue();
        }

        /* JADX INFO: renamed from: a */
        public void m43721a() {
            if (this.f39887b.isEmpty()) {
                return;
            }
            int iM43726g = m43726g();
            int iM43725f = m43725f();
            if (m43728i(iM43726g, iM43725f)) {
                m43729j(iM43726g, iM43725f);
                m43722b();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m43722b() {
            ViewTreeObserver viewTreeObserver = this.f39886a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f39889d);
            }
            this.f39889d = null;
            this.f39887b.clear();
        }

        /* JADX INFO: renamed from: d */
        public void m43723d(InterfaceC8237j interfaceC8237j) {
            int iM43726g = m43726g();
            int iM43725f = m43725f();
            if (m43728i(iM43726g, iM43725f)) {
                interfaceC8237j.mo43734e(iM43726g, iM43725f);
                return;
            }
            if (!this.f39887b.contains(interfaceC8237j)) {
                this.f39887b.add(interfaceC8237j);
            }
            if (this.f39889d == null) {
                ViewTreeObserver viewTreeObserver = this.f39886a.getViewTreeObserver();
                a aVar = new a(this);
                this.f39889d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* JADX INFO: renamed from: e */
        public final int m43724e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f39888c && this.f39886a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f39886a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable(AbstractC8231d.TAG, 4)) {
                Log.i(AbstractC8231d.TAG, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m43720c(this.f39886a.getContext());
        }

        /* JADX INFO: renamed from: f */
        public final int m43725f() {
            int paddingTop = this.f39886a.getPaddingTop() + this.f39886a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f39886a.getLayoutParams();
            return m43724e(this.f39886a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* JADX INFO: renamed from: g */
        public final int m43726g() {
            int paddingLeft = this.f39886a.getPaddingLeft() + this.f39886a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f39886a.getLayoutParams();
            return m43724e(this.f39886a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m43727h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m43728i(int i10, int i11) {
            return m43727h(i10) && m43727h(i11);
        }

        /* JADX INFO: renamed from: j */
        public final void m43729j(int i10, int i11) {
            Iterator it = new ArrayList(this.f39887b).iterator();
            while (it.hasNext()) {
                ((InterfaceC8237j) it.next()).mo43734e(i10, i11);
            }
        }

        /* JADX INFO: renamed from: k */
        public void m43730k(InterfaceC8237j interfaceC8237j) {
            this.f39887b.remove(interfaceC8237j);
        }
    }

    public AbstractC8231d(T t10) {
        this.view = (T) C14196k.m74656d(t10);
        this.sizeDeterminer = new b(t10);
    }

    private Object getTag() {
        return this.view.getTag(VIEW_TAG_ID);
    }

    private void maybeAddAttachStateListener() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateListener;
        if (onAttachStateChangeListener == null || this.isAttachStateListenerAdded) {
            return;
        }
        this.view.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.isAttachStateListenerAdded = true;
    }

    private void maybeRemoveAttachStateListener() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateListener;
        if (onAttachStateChangeListener == null || !this.isAttachStateListenerAdded) {
            return;
        }
        this.view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.isAttachStateListenerAdded = false;
    }

    private void setTag(Object obj) {
        this.view.setTag(VIEW_TAG_ID, obj);
    }

    public final AbstractC8231d<T, Z> clearOnDetach() {
        if (this.attachStateListener != null) {
            return this;
        }
        this.attachStateListener = new a();
        maybeAddAttachStateListener();
        return this;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final InterfaceC13314e getRequest() {
        Object tag = getTag();
        if (tag == null) {
            return null;
        }
        if (tag instanceof InterfaceC13314e) {
            return (InterfaceC13314e) tag;
        }
        C16412h0.m82600a("You must not pass non-R.id ids to setTag(id)");
        return null;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void getSize(InterfaceC8237j interfaceC8237j) {
        this.sizeDeterminer.m43723d(interfaceC8237j);
    }

    public final T getView() {
        return this.view;
    }

    @Override // p031b9.InterfaceC1562l
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void onLoadCleared(Drawable drawable) {
        this.sizeDeterminer.m43722b();
        onResourceCleared(drawable);
        if (this.isClearedByUs) {
            return;
        }
        maybeRemoveAttachStateListener();
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void onLoadStarted(Drawable drawable) {
        maybeAddAttachStateListener();
        onResourceLoading(drawable);
    }

    public abstract void onResourceCleared(Drawable drawable);

    public void onResourceLoading(Drawable drawable) {
    }

    @Override // p031b9.InterfaceC1562l
    public void onStart() {
    }

    @Override // p031b9.InterfaceC1562l
    public void onStop() {
    }

    public final void pauseMyRequest() {
        InterfaceC13314e request = getRequest();
        if (request != null) {
            this.isClearedByUs = true;
            request.clear();
            this.isClearedByUs = false;
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void removeCallback(InterfaceC8237j interfaceC8237j) {
        this.sizeDeterminer.m43730k(interfaceC8237j);
    }

    public final void resumeMyRequest() {
        InterfaceC13314e request = getRequest();
        if (request == null || !request.mo71650g()) {
            return;
        }
        request.begin();
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void setRequest(InterfaceC13314e interfaceC13314e) {
        setTag(interfaceC13314e);
    }

    public String toString() {
        return "Target for: " + this.view;
    }

    @Deprecated
    public final AbstractC8231d<T, Z> useTagId(int i10) {
        return this;
    }

    public final AbstractC8231d<T, Z> waitForLayout() {
        this.sizeDeterminer.f39888c = true;
        return this;
    }
}
