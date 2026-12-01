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

/* JADX INFO: renamed from: com.bumptech.glide.request.target.k */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class AbstractC8238k<T extends View, Z> extends AbstractC8228a<Z> {
    private static final String TAG = "ViewTarget";
    private static boolean isTagUsedAtLeastOnce;
    private static int tagId = R$id.glide_custom_view_target_tag;
    private View.OnAttachStateChangeListener attachStateListener;
    private boolean isAttachStateListenerAdded;
    private boolean isClearedByUs;
    private final b sizeDeterminer;
    protected final T view;

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.k$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC8238k.this.resumeMyRequest();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC8238k.this.pauseMyRequest();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.k$b */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static Integer f39894e;

        /* JADX INFO: renamed from: a */
        public final View f39895a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC8237j> f39896b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public boolean f39897c;

        /* JADX INFO: renamed from: d */
        public a f39898d;

        /* JADX INFO: renamed from: com.bumptech.glide.request.target.k$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a */
            public final WeakReference<b> f39899a;

            public a(b bVar) {
                this.f39899a = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC8238k.TAG, 2)) {
                    Log.v(AbstractC8238k.TAG, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f39899a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.m43736a();
                return true;
            }
        }

        public b(View view) {
            this.f39895a = view;
        }

        /* JADX INFO: renamed from: c */
        public static int m43735c(Context context) {
            if (f39894e == null) {
                Display defaultDisplay = ((WindowManager) C14196k.m74656d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f39894e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f39894e.intValue();
        }

        /* JADX INFO: renamed from: a */
        public void m43736a() {
            if (this.f39896b.isEmpty()) {
                return;
            }
            int iM43741g = m43741g();
            int iM43740f = m43740f();
            if (m43743i(iM43741g, iM43740f)) {
                m43744j(iM43741g, iM43740f);
                m43737b();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m43737b() {
            ViewTreeObserver viewTreeObserver = this.f39895a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f39898d);
            }
            this.f39898d = null;
            this.f39896b.clear();
        }

        /* JADX INFO: renamed from: d */
        public void m43738d(InterfaceC8237j interfaceC8237j) {
            int iM43741g = m43741g();
            int iM43740f = m43740f();
            if (m43743i(iM43741g, iM43740f)) {
                interfaceC8237j.mo43734e(iM43741g, iM43740f);
                return;
            }
            if (!this.f39896b.contains(interfaceC8237j)) {
                this.f39896b.add(interfaceC8237j);
            }
            if (this.f39898d == null) {
                ViewTreeObserver viewTreeObserver = this.f39895a.getViewTreeObserver();
                a aVar = new a(this);
                this.f39898d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* JADX INFO: renamed from: e */
        public final int m43739e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f39897c && this.f39895a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f39895a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable(AbstractC8238k.TAG, 4)) {
                Log.i(AbstractC8238k.TAG, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m43735c(this.f39895a.getContext());
        }

        /* JADX INFO: renamed from: f */
        public final int m43740f() {
            int paddingTop = this.f39895a.getPaddingTop() + this.f39895a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f39895a.getLayoutParams();
            return m43739e(this.f39895a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* JADX INFO: renamed from: g */
        public final int m43741g() {
            int paddingLeft = this.f39895a.getPaddingLeft() + this.f39895a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f39895a.getLayoutParams();
            return m43739e(this.f39895a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m43742h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m43743i(int i10, int i11) {
            return m43742h(i10) && m43742h(i11);
        }

        /* JADX INFO: renamed from: j */
        public final void m43744j(int i10, int i11) {
            Iterator it = new ArrayList(this.f39896b).iterator();
            while (it.hasNext()) {
                ((InterfaceC8237j) it.next()).mo43734e(i10, i11);
            }
        }

        /* JADX INFO: renamed from: k */
        public void m43745k(InterfaceC8237j interfaceC8237j) {
            this.f39896b.remove(interfaceC8237j);
        }
    }

    public AbstractC8238k(T t10) {
        this.view = (T) C14196k.m74656d(t10);
        this.sizeDeterminer = new b(t10);
    }

    private Object getTag() {
        return this.view.getTag(tagId);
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
        isTagUsedAtLeastOnce = true;
        this.view.setTag(tagId, obj);
    }

    @Deprecated
    public static void setTagId(int i10) {
        if (isTagUsedAtLeastOnce) {
            C16412h0.m82600a("You cannot set the tag id more than once or change the tag id after the first request has been made");
        } else {
            tagId = i10;
        }
    }

    public final AbstractC8238k<T, Z> clearOnDetach() {
        if (this.attachStateListener != null) {
            return this;
        }
        this.attachStateListener = new a();
        maybeAddAttachStateListener();
        return this;
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public InterfaceC13314e getRequest() {
        Object tag = getTag();
        if (tag == null) {
            return null;
        }
        if (tag instanceof InterfaceC13314e) {
            return (InterfaceC13314e) tag;
        }
        C16412h0.m82600a("You must not call setTag() on a view Glide is targeting");
        return null;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void getSize(InterfaceC8237j interfaceC8237j) {
        this.sizeDeterminer.m43738d(interfaceC8237j);
    }

    public T getView() {
        return this.view;
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        this.sizeDeterminer.m43737b();
        if (this.isClearedByUs) {
            return;
        }
        maybeRemoveAttachStateListener();
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        maybeAddAttachStateListener();
    }

    public void pauseMyRequest() {
        InterfaceC13314e request = getRequest();
        if (request != null) {
            this.isClearedByUs = true;
            request.clear();
            this.isClearedByUs = false;
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void removeCallback(InterfaceC8237j interfaceC8237j) {
        this.sizeDeterminer.m43745k(interfaceC8237j);
    }

    public void resumeMyRequest() {
        InterfaceC13314e request = getRequest();
        if (request == null || !request.mo71650g()) {
            return;
        }
        request.begin();
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void setRequest(InterfaceC13314e interfaceC13314e) {
        setTag(interfaceC13314e);
    }

    public String toString() {
        return "Target for: " + this.view;
    }

    public final AbstractC8238k<T, Z> waitForLayout() {
        this.sizeDeterminer.f39897c = true;
        return this;
    }

    @Deprecated
    public AbstractC8238k(T t10, boolean z10) {
        this(t10);
        if (z10) {
            waitForLayout();
        }
    }
}
