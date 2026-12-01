package com.baidu.navisdk.p159ui.widget.bucket;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public class BNBucketItem {
    private Callback callback;

    /* JADX INFO: renamed from: id */
    private final int f34605id;
    private boolean isGoneByPriority;
    private final int landPriority;
    private int[] mutex4LowPriorityShowed;
    private int[] mutex4TopPriorityShowed;
    private final int priority;
    private View view;
    private int type = -1;
    private BNViewPriorityBucket.ItemLocation itemLocation = BNViewPriorityBucket.ItemLocation.END;
    private int priorityForGone = Integer.MAX_VALUE;
    private boolean isSupportPriorityGone = true;
    private int groupMaxCount = 1;

    public interface Callback {
        void refreshStyle(int i10);

        int refreshVisibility(int i10);
    }

    public interface Visibility {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int GONE = 8;
        public static final int INVISIBLE = 4;
        public static final int VISIBLE = 0;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int GONE = 8;
            public static final int INVISIBLE = 4;
            public static final int VISIBLE = 0;

            private Companion() {
            }
        }
    }

    public BNBucketItem(int i10, int i11, int i12) {
        this.f34605id = i10;
        this.priority = i11;
        this.landPriority = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C15526s.m79938b(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            return this.f34605id == ((BNBucketItem) obj).f34605id;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.ui.widget.bucket.BNBucketItem");
        return false;
    }

    public final Callback getCallback() {
        return this.callback;
    }

    public final int getGroupMaxCount() {
        return this.groupMaxCount;
    }

    public final int getId() {
        return this.f34605id;
    }

    public final BNViewPriorityBucket.ItemLocation getItemLocation() {
        return this.itemLocation;
    }

    public final int getLandPriority() {
        return this.landPriority;
    }

    public final int[] getMutex4LowPriorityShowed() {
        return this.mutex4LowPriorityShowed;
    }

    public final int[] getMutex4TopPriorityShowed() {
        return this.mutex4TopPriorityShowed;
    }

    public View.OnClickListener getOnClickListener() {
        return null;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getPriorityForGone() {
        return this.priorityForGone;
    }

    public final int getType() {
        return this.type;
    }

    public final View getView() {
        return this.view;
    }

    public int hashCode() {
        return this.f34605id;
    }

    public final boolean isGoneByPriority() {
        return this.isGoneByPriority;
    }

    public boolean isInterceptSetVisible(int i10) {
        return false;
    }

    public final boolean isSupportPriorityGone() {
        return this.isSupportPriorityGone;
    }

    public final boolean isValid() {
        return this.view != null;
    }

    public final boolean isVisible() {
        View view = this.view;
        return (view != null ? view.getVisibility() : 8) == 0;
    }

    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        viewGroup.getClass();
        context.getClass();
    }

    public void onDestroy() {
        this.callback = null;
        this.view = null;
    }

    public void onInterceptSetVisible(View view, int i10) {
    }

    public void onOrientationChangePre(int i10) {
    }

    public void onRefreshViewStyle(int i10) {
    }

    public int onVisibility(int i10) {
        return 0;
    }

    public void onVisibleChange(int i10) {
    }

    public final void refreshStyle() {
        Callback callback = this.callback;
        if (callback != null) {
            callback.refreshStyle(this.f34605id);
        }
    }

    public final int refreshVisible() {
        Callback callback = this.callback;
        if (callback != null) {
            return callback.refreshVisibility(this.f34605id);
        }
        return 8;
    }

    public final void removeFromParent() {
        View view = this.view;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        View view2 = this.view;
        view2.getClass();
        ViewParent parent = view2.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.view);
        } else {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final void setCallback(Callback callback) {
        this.callback = callback;
    }

    public final void setGoneByPriority(boolean z10) {
        this.isGoneByPriority = z10;
    }

    public final void setGroupMaxCount(int i10) {
        this.groupMaxCount = i10;
    }

    public final void setItemLocation(BNViewPriorityBucket.ItemLocation itemLocation) {
        itemLocation.getClass();
        this.itemLocation = itemLocation;
    }

    public final void setMutex4LowPriorityShowed(int[] iArr) {
        this.mutex4LowPriorityShowed = iArr;
    }

    public final void setMutex4TopPriorityShowed(int[] iArr) {
        this.mutex4TopPriorityShowed = iArr;
    }

    public final void setPriorityForGone(int i10) {
        this.priorityForGone = i10;
    }

    public final void setSupportPriorityGone(boolean z10) {
        this.isSupportPriorityGone = z10;
    }

    public final void setType(int i10) {
        this.type = i10;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public String toString() {
        return "BNBucketItem(id=" + this.f34605id + ", priority=" + this.priority + ", landPriority=" + this.landPriority + ", view=" + this.view + ", type=" + this.type + ", itemLocation=" + this.itemLocation + ",isGoneByPriority=" + this.isGoneByPriority + ')';
    }
}
