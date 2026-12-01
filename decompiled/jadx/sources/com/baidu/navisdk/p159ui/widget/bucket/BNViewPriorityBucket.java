package com.baidu.navisdk.p159ui.widget.bucket;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;

/* JADX INFO: loaded from: classes3.dex */
public final class BNViewPriorityBucket extends LinearLayout implements BNBucketItem.Callback {
    public static final Companion Companion = new Companion(null);
    public static final String SPACE_VIEW_TAG = "spaceView";
    public static final String TAG = "BNPriorityBucket";
    private ArrayList<BNBucketItem> bottomAddedItemList;
    private ArrayList<BNBucketItem> goneByPriorityItemList;
    private ArrayList<BNBucketItem> needRemoveFromNotAddedList;
    private CopyOnWriteArrayList<BNBucketItem> notAddedItemList;
    private View.OnLayoutChangeListener onLayoutChangeListener;
    private int screenOrientation;
    private final View spaceView;
    private OnStatueChangeListener statusChangeListener;
    private ArrayList<BNBucketItem> topAddedItemList;

    public enum ItemLocation {
        START,
        END
    }

    public static abstract class OnStatueChangeListener {
        public void onAddView(BNBucketItem bNBucketItem, boolean z10) {
        }

        public void onRemoveView(BNBucketItem bNBucketItem, boolean z10) {
        }

        public void onVisibleChange(BNBucketItem bNBucketItem) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNViewPriorityBucket(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        int i11 = 1;
        this.screenOrientation = 1;
        int i12 = -2;
        if (getOrientation() == 0) {
            i12 = 1;
            i11 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, i12);
        layoutParams.weight = 1.0f;
        View view = new View(context);
        this.spaceView = view;
        view.setLayoutParams(layoutParams);
        view.setTag(SPACE_VIEW_TAG);
        addView(view, 0);
    }

    private final int addAndGetViewIndex(BNBucketItem bNBucketItem, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "addAndGetViewIndex: " + z10);
        }
        if (bNBucketItem == null) {
            return -1;
        }
        if (this.topAddedItemList == null) {
            this.topAddedItemList = new ArrayList<>(6);
        }
        if (this.bottomAddedItemList == null) {
            this.bottomAddedItemList = new ArrayList<>(6);
        }
        int iIndexOf = 0;
        if (bNBucketItem.getItemLocation() == ItemLocation.START) {
            ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
            arrayList.getClass();
            boolean zContains = arrayList.contains(bNBucketItem);
            ArrayList<BNBucketItem> arrayList2 = this.topAddedItemList;
            if (zContains) {
                arrayList2.getClass();
                return arrayList2.indexOf(bNBucketItem);
            }
            arrayList2.getClass();
            for (BNBucketItem bNBucketItem2 : arrayList2) {
                int i10 = iIndexOf + 1;
                if (z10) {
                    if (bNBucketItem2.getPriority() > bNBucketItem.getPriority()) {
                        ArrayList<BNBucketItem> arrayList3 = this.topAddedItemList;
                        arrayList3.getClass();
                        arrayList3.add(iIndexOf, bNBucketItem);
                        return iIndexOf;
                    }
                    iIndexOf = i10;
                } else {
                    if (bNBucketItem2.getLandPriority() > bNBucketItem.getLandPriority()) {
                        ArrayList<BNBucketItem> arrayList4 = this.topAddedItemList;
                        arrayList4.getClass();
                        arrayList4.add(iIndexOf, bNBucketItem);
                        return iIndexOf;
                    }
                    iIndexOf = i10;
                }
            }
            iIndexOf = arrayList2.size();
            ArrayList<BNBucketItem> arrayList5 = this.topAddedItemList;
            arrayList5.getClass();
            arrayList5.add(iIndexOf, bNBucketItem);
            return iIndexOf;
        }
        ArrayList<BNBucketItem> arrayList6 = this.bottomAddedItemList;
        arrayList6.getClass();
        int size = arrayList6.size();
        ArrayList<BNBucketItem> arrayList7 = this.bottomAddedItemList;
        arrayList7.getClass();
        boolean zContains2 = arrayList7.contains(bNBucketItem);
        ArrayList<BNBucketItem> arrayList8 = this.bottomAddedItemList;
        if (zContains2) {
            arrayList8.getClass();
            iIndexOf = arrayList8.indexOf(bNBucketItem);
            size--;
        } else {
            arrayList8.getClass();
            Iterator<BNBucketItem> it = arrayList8.iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIndexOf = arrayList8.size();
                    break;
                }
                int i11 = iIndexOf + 1;
                BNBucketItem next = it.next();
                if (z10) {
                    if (next.getPriority() > bNBucketItem.getPriority()) {
                        break;
                    }
                    iIndexOf = i11;
                } else {
                    if (next.getLandPriority() > bNBucketItem.getLandPriority()) {
                        break;
                    }
                    iIndexOf = i11;
                }
            }
            ArrayList<BNBucketItem> arrayList9 = this.bottomAddedItemList;
            arrayList9.getClass();
            arrayList9.add(iIndexOf, bNBucketItem);
        }
        ArrayList<BNBucketItem> arrayList10 = this.topAddedItemList;
        arrayList10.getClass();
        return (size - iIndexOf) + arrayList10.size() + 1;
    }

    private final void addItemToNotAdded(BNBucketItem bNBucketItem) {
        if (bNBucketItem == null) {
            return;
        }
        if (this.notAddedItemList == null) {
            this.notAddedItemList = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(bNBucketItem);
        }
    }

    private final void addToNeedRemoveList(BNBucketItem bNBucketItem) {
        ArrayList<BNBucketItem> arrayList;
        if (bNBucketItem == null || (arrayList = this.needRemoveFromNotAddedList) == null) {
            return;
        }
        arrayList.add(bNBucketItem);
    }

    private final void clearNotAddItemList() {
        ArrayList<BNBucketItem> arrayList = this.needRemoveFromNotAddedList;
        if (arrayList != null) {
            for (BNBucketItem bNBucketItem : arrayList) {
                CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(bNBucketItem);
                }
            }
        }
        ArrayList<BNBucketItem> arrayList2 = this.needRemoveFromNotAddedList;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    private final BNBucketItem getItemInAdded(int i10) {
        BNBucketItem bNBucketItem;
        Object next;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getItemInAdded:" + i10);
        }
        ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
        BNBucketItem bNBucketItem2 = null;
        Object obj = null;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((BNBucketItem) next).getId() != i10);
            bNBucketItem = (BNBucketItem) next;
        } else {
            bNBucketItem = null;
        }
        if (bNBucketItem == null) {
            ArrayList<BNBucketItem> arrayList2 = this.bottomAddedItemList;
            if (arrayList2 != null) {
                for (Object obj2 : arrayList2) {
                    if (((BNBucketItem) obj2).getId() == i10) {
                        obj = obj2;
                        break;
                    }
                }
                bNBucketItem2 = (BNBucketItem) obj;
            }
        } else {
            bNBucketItem2 = bNBucketItem;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.COMMON_UI;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "getItemInAdded:" + i10 + "->" + bNBucketItem2);
        }
        return bNBucketItem2;
    }

    private final BNBucketItem getItemInAll(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getItemInAll:" + i10);
        }
        BNBucketItem itemInAdded = getItemInAdded(i10);
        if (itemInAdded == null) {
            CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
            Object obj = null;
            if (copyOnWriteArrayList != null) {
                for (Object obj2 : copyOnWriteArrayList) {
                    if (((BNBucketItem) obj2).getId() == i10) {
                        obj = obj2;
                        break;
                    }
                }
                itemInAdded = (BNBucketItem) obj;
            } else {
                itemInAdded = null;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.COMMON_UI;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "getItemInAll:" + i10 + "->" + itemInAdded);
        }
        return itemInAdded;
    }

    private final BNBucketItem getItemInNotAdded(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getItemInNotAdded:" + i10);
        }
        CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
        Object obj = null;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        for (Object obj2 : copyOnWriteArrayList) {
            if (((BNBucketItem) obj2).getId() == i10) {
                obj = obj2;
                break;
            }
        }
        return (BNBucketItem) obj;
    }

    private final int getItemShowedCount(BNBucketItem bNBucketItem) {
        int[] mutex4TopPriorityShowed = bNBucketItem.getMutex4TopPriorityShowed();
        if (mutex4TopPriorityShowed == null) {
            return 0;
        }
        int i10 = 0;
        for (int i11 : mutex4TopPriorityShowed) {
            ArrayList<BNBucketItem> arrayList = this.bottomAddedItemList;
            if (arrayList != null) {
                for (BNBucketItem bNBucketItem2 : arrayList) {
                    if (bNBucketItem2.getId() == i11 && bNBucketItem2.isVisible()) {
                        i10++;
                    }
                }
            }
        }
        return i10;
    }

    private final void initNeedRemoveList() {
        ArrayList<BNBucketItem> arrayList = this.needRemoveFromNotAddedList;
        if (arrayList == null) {
            this.needRemoveFromNotAddedList = new ArrayList<>(6);
        } else {
            arrayList.clear();
        }
    }

    private final <T> int insertIndexOfFirst(List<? extends T> list, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        Iterator<? extends T> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            if (interfaceC16567l.invoke(it.next()).booleanValue()) {
                return i10;
            }
            i10 = i11;
        }
        return list.size();
    }

    private final boolean isContainerAdded(int i10) {
        return getItemInAdded(i10) != null;
    }

    private final boolean isItemShowInBottomItem(BNBucketItem bNBucketItem) {
        return getItemShowedCount(bNBucketItem) >= bNBucketItem.getGroupMaxCount();
    }

    private final boolean isItemShowInTop(BNBucketItem bNBucketItem) {
        int[] mutex4TopPriorityShowed = bNBucketItem.getMutex4TopPriorityShowed();
        if (mutex4TopPriorityShowed != null) {
            for (int i10 : mutex4TopPriorityShowed) {
                ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
                BNBucketItem bNBucketItem2 = null;
                Object obj = null;
                if (arrayList != null) {
                    for (Object obj2 : arrayList) {
                        if (((BNBucketItem) obj2).getId() == i10) {
                            obj = obj2;
                            break;
                        }
                    }
                    bNBucketItem2 = (BNBucketItem) obj;
                }
                if (bNBucketItem2 != null && bNBucketItem2.isVisible()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final int onVisibility(BNBucketItem bNBucketItem, int i10) {
        boolean z10 = isItemShowInTop(bNBucketItem) || isItemShowInBottomItem(bNBucketItem);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onVisibility mutex top priority showedItemId: " + z10 + ",  topAddedItemList = " + this.topAddedItemList + ", bottomAddedItemList =  " + this.bottomAddedItemList + ", item = " + bNBucketItem);
        }
        if (z10) {
            return 8;
        }
        return bNBucketItem.onVisibility(i10);
    }

    private final void onVisibleChange(BNBucketItem bNBucketItem, int i10) {
        int i11 = 0;
        if (i10 == 0) {
            int groupMaxCount = bNBucketItem.getGroupMaxCount() - (getItemShowedCount(bNBucketItem) + 1);
            if (groupMaxCount <= 0) {
                int[] mutex4LowPriorityShowed = bNBucketItem.getMutex4LowPriorityShowed();
                if (mutex4LowPriorityShowed != null) {
                    int length = mutex4LowPriorityShowed.length;
                    while (i11 < length) {
                        BNBucketItem itemInAdded = getItemInAdded(mutex4LowPriorityShowed[i11]);
                        if (itemInAdded != null && itemInAdded.isVisible()) {
                            setItemGone(itemInAdded);
                        }
                        i11++;
                    }
                }
            } else {
                int[] mutex4LowPriorityShowed2 = bNBucketItem.getMutex4LowPriorityShowed();
                if (mutex4LowPriorityShowed2 != null) {
                    int length2 = mutex4LowPriorityShowed2.length;
                    int i12 = 0;
                    while (i11 < length2) {
                        BNBucketItem itemInAdded2 = getItemInAdded(mutex4LowPriorityShowed2[i11]);
                        if (itemInAdded2 != null && itemInAdded2.isVisible()) {
                            if (i12 >= groupMaxCount) {
                                setItemGone(itemInAdded2);
                            } else {
                                i12++;
                            }
                        }
                        i11++;
                    }
                }
            }
        } else {
            int[] mutex4LowPriorityShowed3 = bNBucketItem.getMutex4LowPriorityShowed();
            if (mutex4LowPriorityShowed3 != null) {
                int length3 = mutex4LowPriorityShowed3.length;
                while (i11 < length3) {
                    BNBucketItem itemInAll = getItemInAll(mutex4LowPriorityShowed3[i11]);
                    if (itemInAll != null) {
                        itemInAll.refreshVisible();
                    }
                    i11++;
                }
            }
        }
        bNBucketItem.onVisibleChange(i10);
    }

    private final int refreshView(BNBucketItem bNBucketItem, boolean z10) {
        if (bNBucketItem == null) {
            return 8;
        }
        int iRefreshViewVisibility = refreshViewVisibility(bNBucketItem, z10);
        if (!z10 && iRefreshViewVisibility == 8) {
            return iRefreshViewVisibility;
        }
        refreshViewStyle(bNBucketItem);
        return iRefreshViewVisibility;
    }

    private final void refreshViewStyle(BNBucketItem bNBucketItem) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshViewStyle:" + bNBucketItem);
        }
        if ((bNBucketItem != null ? bNBucketItem.getView() : null) == null) {
            return;
        }
        bNBucketItem.onRefreshViewStyle(this.screenOrientation);
    }

    private final int refreshViewVisibility(BNBucketItem bNBucketItem, boolean z10, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshViewVisibility:" + bNBucketItem + ", " + z10 + ", " + i10);
        }
        if (bNBucketItem == null) {
            return 8;
        }
        if (!z10 || !bNBucketItem.isValid()) {
            if (i10 == 8) {
                return i10;
            }
            if (!showView(bNBucketItem, i10, this.screenOrientation != 2)) {
                return 8;
            }
            addToNeedRemoveList(bNBucketItem);
            return i10;
        }
        View view = bNBucketItem.getView();
        if (view != null && view.getVisibility() == i10) {
            return i10;
        }
        if (bNBucketItem.isInterceptSetVisible(i10)) {
            bNBucketItem.onInterceptSetVisible(bNBucketItem.getView(), i10);
        } else {
            View view2 = bNBucketItem.getView();
            if (view2 != null) {
                view2.setVisibility(i10);
            }
        }
        onVisibleChange(bNBucketItem, i10);
        return i10;
    }

    private final int refreshViewVisibilityById(int i10) {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshViewByTag:" + i10);
        }
        BNBucketItem itemInAdded = getItemInAdded(i10);
        if (itemInAdded == null) {
            itemInAdded = getItemInNotAdded(i10);
            z10 = false;
        } else {
            z10 = true;
        }
        int iRefreshViewVisibility = refreshViewVisibility(itemInAdded, z10);
        if (!z10 && iRefreshViewVisibility != 8) {
            removeItemInNotAdded(i10);
        }
        OnStatueChangeListener onStatueChangeListener = this.statusChangeListener;
        if (onStatueChangeListener != null) {
            onStatueChangeListener.onVisibleChange(itemInAdded);
        }
        return iRefreshViewVisibility;
    }

    private final BNBucketItem removeItemInNotAdded(int i10) {
        CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
        BNBucketItem bNBucketItemRemove = null;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        Iterator<BNBucketItem> it = copyOnWriteArrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            if (it.next().getId() == i10) {
                bNBucketItemRemove = copyOnWriteArrayList.remove(i11);
                break;
            }
            i11 = i12;
        }
        return bNBucketItemRemove;
    }

    private final <T> T removeOfFirst(List<T> list, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        Iterator<T> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            if (interfaceC16567l.invoke(it.next()).booleanValue()) {
                return list.remove(i10);
            }
            i10 = i11;
        }
        return null;
    }

    private final boolean removeViewByItemInAdded(BNBucketItem bNBucketItem) {
        if (bNBucketItem == null) {
            return false;
        }
        if (bNBucketItem.getView() != null) {
            removeView(bNBucketItem.getView());
        }
        ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
        boolean zRemove = arrayList != null ? arrayList.remove(bNBucketItem) : false;
        if (zRemove) {
            return zRemove;
        }
        ArrayList<BNBucketItem> arrayList2 = this.bottomAddedItemList;
        if (arrayList2 != null) {
            return arrayList2.remove(bNBucketItem);
        }
        return false;
    }

    private final void setItemGone(BNBucketItem bNBucketItem) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setItemGone: " + bNBucketItem);
        }
        refreshViewVisibility(bNBucketItem, true, 8);
        OnStatueChangeListener onStatueChangeListener = this.statusChangeListener;
        if (onStatueChangeListener != null) {
            onStatueChangeListener.onVisibleChange(bNBucketItem);
        }
    }

    private final boolean showView(BNBucketItem bNBucketItem, int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "showView :" + bNBucketItem + ", visible:" + i10 + ", isPortrait" + z10);
        }
        if (bNBucketItem.isValid()) {
            refreshViewStyle(bNBucketItem);
        } else {
            int i11 = this.screenOrientation;
            Context context = getContext();
            context.getClass();
            bNBucketItem.loadBucketItem(this, i11, context);
        }
        if (!bNBucketItem.isValid()) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "showView not valid:" + bNBucketItem + ", visible:" + i10);
            }
            return false;
        }
        int iAddAndGetViewIndex = addAndGetViewIndex(bNBucketItem, z10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "showView " + bNBucketItem + " index:" + iAddAndGetViewIndex);
        }
        if (iAddAndGetViewIndex < 0) {
            return false;
        }
        View view = bNBucketItem.getView();
        view.getClass();
        if (view.getParent() instanceof ViewGroup) {
            View view2 = bNBucketItem.getView();
            view2.getClass();
            ViewParent parent = view2.getParent();
            if (parent == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return false;
            }
            ((ViewGroup) parent).removeView(bNBucketItem.getView());
        }
        if (enumC7268i.m38117c() && iAddAndGetViewIndex > getChildCount()) {
            EnumC7268i.PRO_NAV.m38116c(TAG, "index exception: " + this.topAddedItemList + " ; " + this.bottomAddedItemList);
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                EnumC7268i.PRO_NAV.m38116c(TAG, "index exception child: " + childAt);
            }
        }
        if (iAddAndGetViewIndex > getChildCount()) {
            iAddAndGetViewIndex = getChildCount();
        }
        addView(bNBucketItem.getView(), iAddAndGetViewIndex);
        View.OnClickListener onClickListener = bNBucketItem.getOnClickListener();
        if (onClickListener != null) {
            View view3 = bNBucketItem.getView();
            view3.getClass();
            view3.setOnClickListener(onClickListener);
        }
        if (bNBucketItem.isInterceptSetVisible(i10)) {
            bNBucketItem.onInterceptSetVisible(bNBucketItem.getView(), i10);
        } else {
            View view4 = bNBucketItem.getView();
            view4.getClass();
            view4.setVisibility(i10);
        }
        onVisibleChange(bNBucketItem, i10);
        OnStatueChangeListener onStatueChangeListener = this.statusChangeListener;
        if (onStatueChangeListener != null) {
            onStatueChangeListener.onAddView(bNBucketItem, true);
        }
        return true;
    }

    public final void addBucketLayoutChangeListener(View.OnLayoutChangeListener onLayoutChangeListener) {
        onLayoutChangeListener.getClass();
        removeBucketLayoutChangeListener();
        this.onLayoutChangeListener = onLayoutChangeListener;
        addOnLayoutChangeListener(onLayoutChangeListener);
    }

    public final boolean addItem(BNBucketItem bNBucketItem, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "addView:" + bNBucketItem + " + " + i10);
        }
        this.screenOrientation = i10;
        if (bNBucketItem == null) {
            return false;
        }
        int iOnVisibility = onVisibility(bNBucketItem, i10);
        bNBucketItem.setCallback(this);
        BNBucketItem itemInAdded = getItemInAdded(bNBucketItem.getId());
        if (itemInAdded != null) {
            refreshView(itemInAdded, true);
            OnStatueChangeListener onStatueChangeListener = this.statusChangeListener;
            if (onStatueChangeListener != null) {
                onStatueChangeListener.onVisibleChange(itemInAdded);
            }
            return false;
        }
        BNBucketItem itemInNotAdded = getItemInNotAdded(bNBucketItem.getId());
        if (iOnVisibility != 8) {
            if (itemInNotAdded != null) {
                bNBucketItem = itemInNotAdded;
            }
            if (showView(bNBucketItem, iOnVisibility, i10 != 2)) {
                OnStatueChangeListener onStatueChangeListener2 = this.statusChangeListener;
                if (onStatueChangeListener2 != null) {
                    onStatueChangeListener2.onVisibleChange(bNBucketItem);
                }
                removeItemInNotAdded(bNBucketItem.getId());
            }
        } else if (itemInNotAdded == null) {
            addItemToNotAdded(bNBucketItem);
        }
        return true;
    }

    public final void destroy() {
        removeBucketLayoutChangeListener();
        removeAllViews();
        ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((BNBucketItem) it.next()).onDestroy();
            }
        }
        ArrayList<BNBucketItem> arrayList2 = this.bottomAddedItemList;
        if (arrayList2 != null) {
            Iterator<T> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((BNBucketItem) it2.next()).onDestroy();
            }
        }
        CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
        if (copyOnWriteArrayList != null) {
            Iterator<T> it3 = copyOnWriteArrayList.iterator();
            while (it3.hasNext()) {
                ((BNBucketItem) it3.next()).onDestroy();
            }
        }
    }

    public final int getBottomVisibleSize() {
        ArrayList<BNBucketItem> arrayList = this.bottomAddedItemList;
        int i10 = 0;
        if (arrayList != null) {
            for (BNBucketItem bNBucketItem : arrayList) {
                if (bNBucketItem.isValid()) {
                    View view = bNBucketItem.getView();
                    view.getClass();
                    if (view.getVisibility() == 0) {
                        i10++;
                    }
                }
            }
        }
        return i10;
    }

    public final View getFirstVisibleView() {
        int childCount = getChildCount();
        View childAt = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            childAt = getChildAt(i10);
            if (childAt != null && childAt.getVisibility() == 0) {
                return childAt;
            }
        }
        return childAt;
    }

    public final ArrayList<BNBucketItem> getGoneByPriorityItemList() {
        return this.goneByPriorityItemList;
    }

    public final int getGoneByPrioritySize() {
        ArrayList<BNBucketItem> arrayList = this.goneByPriorityItemList;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final ArrayList<BNBucketItem> getNeedRemoveFromNotAddedList() {
        return this.needRemoveFromNotAddedList;
    }

    public final CopyOnWriteArrayList<BNBucketItem> getNotAddedItemList() {
        return this.notAddedItemList;
    }

    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    public final OnStatueChangeListener getStatusChangeListener() {
        return this.statusChangeListener;
    }

    public final int getTopVisibleSize() {
        ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
        int i10 = 0;
        if (arrayList != null) {
            for (BNBucketItem bNBucketItem : arrayList) {
                if (bNBucketItem.isValid()) {
                    View view = bNBucketItem.getView();
                    view.getClass();
                    if (view.getVisibility() == 0) {
                        i10++;
                    }
                }
            }
        }
        return i10;
    }

    public final void goneBottomItemByPriority() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "goneBottomItemByPriority:");
        }
        ArrayList<BNBucketItem> arrayList = this.bottomAddedItemList;
        BNBucketItem bNBucketItem = null;
        if (arrayList != null) {
            for (BNBucketItem bNBucketItem2 : arrayList) {
                if (bNBucketItem2.isSupportPriorityGone()) {
                    if (bNBucketItem == null) {
                        if (bNBucketItem2.isVisible()) {
                            bNBucketItem = bNBucketItem2;
                        }
                    } else if (bNBucketItem2.isVisible() && bNBucketItem2.getPriorityForGone() < bNBucketItem.getPriorityForGone()) {
                        bNBucketItem = bNBucketItem2;
                    }
                }
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "goneBottomItemByPriority: " + bNBucketItem);
        }
        if (bNBucketItem != null) {
            bNBucketItem.setGoneByPriority(true);
            bNBucketItem.refreshVisible();
            if (this.goneByPriorityItemList == null) {
                this.goneByPriorityItemList = new ArrayList<>(4);
            }
            ArrayList<BNBucketItem> arrayList2 = this.goneByPriorityItemList;
            if (arrayList2 != null) {
                arrayList2.add(bNBucketItem);
            }
        }
    }

    public final boolean isSpaceView(View view) {
        return ((view != null ? view.getTag() : null) instanceof String) && C15526s.m79938b(SPACE_VIEW_TAG, view.getTag());
    }

    public final void recoverBottomForPriorityGone(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "recoverBottomForPriorityGone:" + i10);
            enumC7268i.m38122e(TAG, "recoverBottomForPriorityGone:" + this.goneByPriorityItemList);
        }
        if (i10 <= 0) {
            return;
        }
        ArrayList<BNBucketItem> arrayList = this.goneByPriorityItemList;
        ListIterator<BNBucketItem> listIterator = arrayList != null ? arrayList.listIterator() : null;
        while (listIterator != null && listIterator.hasNext()) {
            BNBucketItem next = listIterator.next();
            next.setGoneByPriority(false);
            if (next.refreshVisible() == 0) {
                i10--;
            }
            listIterator.remove();
            if (i10 <= 0) {
                return;
            }
        }
    }

    public final void refreshAllViewStyle() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshAllViewStyle:");
        }
        ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                refreshViewStyle((BNBucketItem) it.next());
            }
        }
        ArrayList<BNBucketItem> arrayList2 = this.bottomAddedItemList;
        if (arrayList2 != null) {
            Iterator<T> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                refreshViewStyle((BNBucketItem) it2.next());
            }
        }
    }

    public final void refreshAllViewVisibility() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshAllViewVisibility");
        }
        ArrayList<BNBucketItem> arrayList = this.topAddedItemList;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    refreshViewVisibility((BNBucketItem) it.next(), true);
                }
            }
        }
        ArrayList<BNBucketItem> arrayList2 = this.bottomAddedItemList;
        if (arrayList2 != null) {
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                Iterator it2 = new ArrayList(arrayList2).iterator();
                while (it2.hasNext()) {
                    refreshViewVisibility((BNBucketItem) it2.next(), true);
                }
            }
        }
        initNeedRemoveList();
        CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList = this.notAddedItemList;
        if (copyOnWriteArrayList != null) {
            Iterator<T> it3 = copyOnWriteArrayList.iterator();
            while (it3.hasNext()) {
                refreshViewVisibility((BNBucketItem) it3.next(), false);
            }
        }
        clearNotAddItemList();
        OnStatueChangeListener onStatueChangeListener = this.statusChangeListener;
        if (onStatueChangeListener != null) {
            onStatueChangeListener.onVisibleChange(null);
        }
    }

    @Override // com.baidu.navisdk.ui.widget.bucket.BNBucketItem.Callback
    public void refreshStyle(int i10) {
        refreshViewStyleById(i10);
    }

    public final void refreshViewById(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshViewByTag:" + i10);
        }
        BNBucketItem itemInAdded = getItemInAdded(i10);
        if (itemInAdded != null) {
            refreshView(itemInAdded, true);
            return;
        }
        BNBucketItem itemInNotAdded = getItemInNotAdded(i10);
        if (itemInNotAdded == null || refreshView(itemInNotAdded, false) == 8) {
            return;
        }
        removeItemInNotAdded(i10);
    }

    public final void refreshViewStyleById(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshViewStyleByTag:" + i10);
        }
        refreshViewStyle(getItemInAdded(i10));
    }

    @Override // com.baidu.navisdk.ui.widget.bucket.BNBucketItem.Callback
    public int refreshVisibility(int i10) {
        return refreshViewVisibilityById(i10);
    }

    public final void removeBucketLayoutChangeListener() {
        View.OnLayoutChangeListener onLayoutChangeListener = this.onLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            removeOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    public final BNBucketItem removeView(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "removeView:" + i10);
        }
        BNBucketItem itemInAdded = getItemInAdded(i10);
        if (itemInAdded != null) {
            removeViewByItemInAdded(itemInAdded);
            OnStatueChangeListener onStatueChangeListener = this.statusChangeListener;
            if (onStatueChangeListener != null) {
                onStatueChangeListener.onRemoveView(itemInAdded, true);
            }
        } else {
            itemInAdded = removeItemInNotAdded(i10);
        }
        if (itemInAdded != null) {
            itemInAdded.onDestroy();
        }
        OnStatueChangeListener onStatueChangeListener2 = this.statusChangeListener;
        if (onStatueChangeListener2 != null) {
            onStatueChangeListener2.onVisibleChange(itemInAdded);
        }
        return itemInAdded;
    }

    public final void setGoneByPriorityItemList(ArrayList<BNBucketItem> arrayList) {
        this.goneByPriorityItemList = arrayList;
    }

    public final void setNeedRemoveFromNotAddedList(ArrayList<BNBucketItem> arrayList) {
        this.needRemoveFromNotAddedList = arrayList;
    }

    public final void setNotAddedItemList(CopyOnWriteArrayList<BNBucketItem> copyOnWriteArrayList) {
        this.notAddedItemList = copyOnWriteArrayList;
    }

    public final void setScreenOrientation(int i10) {
        this.screenOrientation = i10;
    }

    public final void setStatusChangeListener(OnStatueChangeListener onStatueChangeListener) {
        this.statusChangeListener = onStatueChangeListener;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNViewPriorityBucket(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNViewPriorityBucket(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ BNViewPriorityBucket(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final int refreshViewVisibility(BNBucketItem bNBucketItem, boolean z10) {
        if (bNBucketItem == null) {
            return 8;
        }
        return refreshViewVisibility(bNBucketItem, z10, onVisibility(bNBucketItem, this.screenOrientation));
    }
}
