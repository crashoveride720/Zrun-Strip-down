package com.kongzue.dialogx.dialogs;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.BottomMenuListViewTouchEvent;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.MenuItemLayoutRefreshCallback;
import com.kongzue.dialogx.interfaces.MenuItemTextInfoInterceptor;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnBottomMenuButtonClickListener;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.interfaces.OnIconChangeCallBack;
import com.kongzue.dialogx.interfaces.OnMenuItemClickListener;
import com.kongzue.dialogx.interfaces.OnMenuItemSelectListener;
import com.kongzue.dialogx.util.BottomMenuArrayAdapter;
import com.kongzue.dialogx.util.TextInfo;
import com.kongzue.dialogx.util.views.BottomDialogListView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BottomMenu extends BottomDialog {
    public static final int ITEM_CLICK_DELAY = 100;
    private BottomDialogListView listView;
    private MenuItemTextInfoInterceptor<BottomMenu> menuItemTextInfoInterceptor;
    private List<CharSequence> menuList;
    private BaseAdapter menuListAdapter;
    protected MenuItemLayoutRefreshCallback<BottomMenu> menuMenuItemLayoutRefreshCallback;
    private OnIconChangeCallBack<BottomMenu> onIconChangeCallBack;
    protected OnMenuItemClickListener<BottomMenu> onMenuItemClickListener;
    private int[] resultArray;
    private CharSequence[] selectTextArray;
    protected ArrayList<Integer> selectionItems;
    private float touchDownY;

    /* JADX INFO: renamed from: me */
    protected BottomMenu f65885me = this;
    protected int selectionIndex = -1;
    protected SELECT_MODE selectMode = SELECT_MODE.NONE;
    protected boolean showSelectedBackgroundTips = false;
    private long lastClickTime = 0;

    /* JADX INFO: renamed from: com.kongzue.dialogx.dialogs.BottomMenu$5 */
    public static /* synthetic */ class C114225 {
        static final /* synthetic */ int[] $SwitchMap$com$kongzue$dialogx$dialogs$BottomMenu$SELECT_MODE;

        static {
            int[] iArr = new int[SELECT_MODE.values().length];
            $SwitchMap$com$kongzue$dialogx$dialogs$BottomMenu$SELECT_MODE = iArr;
            try {
                iArr[SELECT_MODE.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kongzue$dialogx$dialogs$BottomMenu$SELECT_MODE[SELECT_MODE.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kongzue$dialogx$dialogs$BottomMenu$SELECT_MODE[SELECT_MODE.MULTIPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum SELECT_MODE {
        NONE,
        SINGLE,
        MULTIPLE
    }

    public static BottomMenu build(DialogXStyle dialogXStyle) {
        return new BottomMenu().setStyle(dialogXStyle);
    }

    private boolean isSameSize(int i10) {
        List<CharSequence> list = this.menuList;
        return list == null || list.size() == 0 || this.menuList.size() == i10;
    }

    public static BottomMenu show(int i10, int i11, List<CharSequence> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu showStringList(int i10, int i11, List<String> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuStringList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public int getBackgroundColor() {
        return this.backgroundColor.intValue();
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public float getBottomDialogMaxHeight() {
        return this.bottomDialogMaxHeight;
    }

    public OnBottomMenuButtonClickListener<BottomMenu> getBottomMenuCancelButtonClickListener() {
        return (OnBottomMenuButtonClickListener) this.cancelButtonClickListener;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public CharSequence getCancelButton() {
        return this.cancelText;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public TextInfo getCancelTextInfo() {
        return this.cancelTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public View getCustomView() {
        OnBindView<BottomDialog> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomDialog.DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public DialogXAnimInterface<BottomDialog> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public MenuItemTextInfoInterceptor<BottomMenu> getMenuItemTextInfoInterceptor() {
        return this.menuItemTextInfoInterceptor;
    }

    public List<CharSequence> getMenuList() {
        return this.menuList;
    }

    public BaseAdapter getMenuListAdapter() {
        return this.menuListAdapter;
    }

    public MenuItemLayoutRefreshCallback<BottomMenu> getMenuMenuItemLayoutRefreshCallback() {
        return this.menuMenuItemLayoutRefreshCallback;
    }

    public TextInfo getMenuTextInfo() {
        TextInfo textInfo = this.menuTextInfo;
        return textInfo == null ? DialogX.menuTextInfo : textInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public CharSequence getMessage() {
        return this.message;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public TextInfo getMessageTextInfo() {
        return this.messageTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public CharSequence getOkButton() {
        return this.okText;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public TextInfo getOkTextInfo() {
        return this.okTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public OnBackPressedListener<BottomDialog> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public OnBackgroundMaskClickListener<BottomDialog> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    public OnIconChangeCallBack<BottomMenu> getOnIconChangeCallBack() {
        return this.onIconChangeCallBack;
    }

    public OnMenuItemClickListener<BottomMenu> getOnMenuItemClickListener() {
        return this.onMenuItemClickListener;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public CharSequence getOtherButton() {
        return this.otherText;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public TextInfo getOtherTextInfo() {
        return this.otherTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public float getRadius() {
        return this.backgroundRadius;
    }

    public SELECT_MODE getSelectMode() {
        return this.selectMode;
    }

    public CharSequence[] getSelectTextArray() {
        return this.selectTextArray;
    }

    public int getSelection() {
        return this.selectionIndex;
    }

    public int getSelectionIndex() {
        return this.selectionIndex;
    }

    public int[] getSelectionIndexArray() {
        return this.resultArray;
    }

    public ArrayList<Integer> getSelectionList() {
        return this.selectionItems;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public CharSequence getTitle() {
        return this.title;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public TextInfo getTitleTextInfo() {
        return this.titleTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public boolean isAllowInterceptTouch() {
        return super.isAllowInterceptTouch();
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public boolean isBkgInterceptTouch() {
        return this.bkgInterceptTouch;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public boolean isCancelable() {
        BaseDialog.BOOLEAN r10 = this.privateCancelable;
        if (r10 != null) {
            return r10 == BaseDialog.BOOLEAN.TRUE;
        }
        BaseDialog.BOOLEAN r11 = BottomDialog.overrideCancelable;
        if (r11 != null) {
            return r11 == BaseDialog.BOOLEAN.TRUE;
        }
        return this.cancelable;
    }

    public boolean isShowSelectedBackgroundTips() {
        return this.showSelectedBackgroundTips;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void onDialogShow() {
        int iOverrideMenuDividerDrawableRes;
        int iOverrideMenuDividerHeight;
        if (getDialogImpl() != null) {
            getDialogImpl().boxList.setVisibility(0);
            if (!isAllowInterceptTouch()) {
                getDialogImpl().bkg.setMaxHeight((int) this.bottomDialogMaxHeight);
                if (this.bottomDialogMaxHeight != LlmConfig.TEMPERATURE_MIN) {
                    this.dialogImpl.scrollView.lockScroll(true);
                }
            }
            if (this.style.overrideBottomDialogRes() != null) {
                iOverrideMenuDividerDrawableRes = this.style.overrideBottomDialogRes().overrideMenuDividerDrawableRes(isLightTheme());
                iOverrideMenuDividerHeight = this.style.overrideBottomDialogRes().overrideMenuDividerHeight(isLightTheme());
            } else {
                iOverrideMenuDividerDrawableRes = 0;
                iOverrideMenuDividerHeight = 1;
            }
            if (iOverrideMenuDividerDrawableRes == 0) {
                iOverrideMenuDividerDrawableRes = isLightTheme() ? C11401R.drawable.rect_dialogx_material_menu_split_divider : C11401R.drawable.rect_dialogx_material_menu_split_divider_night;
            }
            if (isLightTheme()) {
                this.listView = new BottomDialogListView(getDialogImpl(), getOwnActivity());
            } else {
                this.listView = new BottomDialogListView(getDialogImpl(), getOwnActivity(), C11401R.style.DialogXCompatThemeDark);
            }
            this.listView.setOverScrollMode(2);
            this.listView.setDivider(getResources().getDrawable(iOverrideMenuDividerDrawableRes));
            this.listView.setDividerHeight(iOverrideMenuDividerHeight);
            this.listView.setBottomMenuListViewTouchEvent(new BottomMenuListViewTouchEvent() { // from class: com.kongzue.dialogx.dialogs.BottomMenu.1
                @Override // com.kongzue.dialogx.interfaces.BottomMenuListViewTouchEvent
                public void down(MotionEvent motionEvent) {
                    BottomMenu bottomMenu = BottomMenu.this;
                    bottomMenu.touchDownY = bottomMenu.getDialogImpl().bkg.getY();
                }
            });
            this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.kongzue.dialogx.dialogs.BottomMenu.2
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - BottomMenu.this.lastClickTime <= 100) {
                        return;
                    }
                    BottomMenu.this.lastClickTime = jCurrentTimeMillis;
                    if (Math.abs(BottomMenu.this.touchDownY - BottomMenu.this.getDialogImpl().bkg.getY()) > BottomMenu.this.dip2px(15.0f)) {
                        return;
                    }
                    BottomMenu bottomMenu = BottomMenu.this;
                    bottomMenu.selectionIndex = i10;
                    int i11 = C114225.$SwitchMap$com$kongzue$dialogx$dialogs$BottomMenu$SELECT_MODE[bottomMenu.selectMode.ordinal()];
                    if (i11 == 1) {
                        BottomMenu bottomMenu2 = BottomMenu.this;
                        OnMenuItemClickListener<BottomMenu> onMenuItemClickListener = bottomMenu2.onMenuItemClickListener;
                        if (onMenuItemClickListener == null) {
                            bottomMenu2.dismiss();
                            return;
                        } else {
                            if (onMenuItemClickListener.onClick(bottomMenu2.f65885me, (CharSequence) bottomMenu2.menuList.get(i10), i10)) {
                                return;
                            }
                            BottomMenu.this.dismiss();
                            return;
                        }
                    }
                    if (i11 == 2) {
                        BottomMenu bottomMenu3 = BottomMenu.this;
                        OnMenuItemClickListener<BottomMenu> onMenuItemClickListener2 = bottomMenu3.onMenuItemClickListener;
                        if (!(onMenuItemClickListener2 instanceof OnMenuItemSelectListener)) {
                            if (onMenuItemClickListener2 == null) {
                                bottomMenu3.dismiss();
                                return;
                            } else {
                                if (onMenuItemClickListener2.onClick(bottomMenu3.f65885me, (CharSequence) bottomMenu3.menuList.get(i10), i10)) {
                                    return;
                                }
                                BottomMenu.this.dismiss();
                                return;
                            }
                        }
                        OnMenuItemSelectListener onMenuItemSelectListener = (OnMenuItemSelectListener) onMenuItemClickListener2;
                        boolean zOnClick = onMenuItemSelectListener.onClick(bottomMenu3.f65885me, (CharSequence) bottomMenu3.menuList.get(i10), i10);
                        BottomMenu bottomMenu4 = BottomMenu.this;
                        if (!zOnClick) {
                            bottomMenu4.dismiss();
                            return;
                        }
                        bottomMenu4.menuListAdapter.notifyDataSetInvalidated();
                        BottomMenu bottomMenu5 = BottomMenu.this;
                        onMenuItemSelectListener.onOneItemSelect(bottomMenu5.f65885me, (CharSequence) bottomMenu5.menuList.get(i10), i10, true);
                        return;
                    }
                    if (i11 != 3) {
                        return;
                    }
                    BottomMenu bottomMenu6 = BottomMenu.this;
                    OnMenuItemClickListener<BottomMenu> onMenuItemClickListener3 = bottomMenu6.onMenuItemClickListener;
                    if (!(onMenuItemClickListener3 instanceof OnMenuItemSelectListener)) {
                        if (onMenuItemClickListener3 == null) {
                            bottomMenu6.dismiss();
                            return;
                        } else {
                            if (onMenuItemClickListener3.onClick(bottomMenu6.f65885me, (CharSequence) bottomMenu6.menuList.get(i10), i10)) {
                                return;
                            }
                            BottomMenu.this.dismiss();
                            return;
                        }
                    }
                    OnMenuItemSelectListener onMenuItemSelectListener2 = (OnMenuItemSelectListener) onMenuItemClickListener3;
                    boolean zOnClick2 = onMenuItemSelectListener2.onClick(bottomMenu6.f65885me, (CharSequence) bottomMenu6.menuList.get(i10), i10);
                    BottomMenu bottomMenu7 = BottomMenu.this;
                    if (!zOnClick2) {
                        bottomMenu7.dismiss();
                        return;
                    }
                    boolean zContains = bottomMenu7.selectionItems.contains(Integer.valueOf(i10));
                    BottomMenu bottomMenu8 = BottomMenu.this;
                    if (zContains) {
                        bottomMenu8.selectionItems.remove(new Integer(i10));
                    } else {
                        bottomMenu8.selectionItems.add(Integer.valueOf(i10));
                    }
                    BottomMenu.this.menuListAdapter.notifyDataSetInvalidated();
                    BottomMenu bottomMenu9 = BottomMenu.this;
                    bottomMenu9.resultArray = new int[bottomMenu9.selectionItems.size()];
                    BottomMenu bottomMenu10 = BottomMenu.this;
                    bottomMenu10.selectTextArray = new CharSequence[bottomMenu10.selectionItems.size()];
                    int i12 = 0;
                    while (true) {
                        int size = BottomMenu.this.selectionItems.size();
                        BottomMenu bottomMenu11 = BottomMenu.this;
                        if (i12 >= size) {
                            onMenuItemSelectListener2.onMultiItemSelect(bottomMenu11.f65885me, bottomMenu11.selectTextArray, BottomMenu.this.resultArray);
                            return;
                        } else {
                            bottomMenu11.resultArray[i12] = BottomMenu.this.selectionItems.get(i12).intValue();
                            BottomMenu.this.selectTextArray[i12] = (CharSequence) BottomMenu.this.menuList.get(BottomMenu.this.resultArray[i12]);
                            i12++;
                        }
                    }
                }
            });
            if (this.style.overrideBottomDialogRes() != null && this.style.overrideBottomDialogRes().overrideMenuItemLayout(true, 0, 0, false) != 0) {
                this.listView.setSelector(C11401R.color.empty);
            }
            getDialogImpl().boxList.addView(this.listView, new ViewGroup.LayoutParams(-1, -2));
            refreshUI();
        }
    }

    public void preRefreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomMenu.4
            @Override // java.lang.Runnable
            public void run() {
                BottomMenu.this.refreshUI();
            }
        });
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        if (this.listView != null) {
            if (this.menuListAdapter == null) {
                this.menuListAdapter = new BottomMenuArrayAdapter(this.f65885me, getOwnActivity(), this.menuList);
            }
            ListAdapter adapter = this.listView.getAdapter();
            BottomDialogListView bottomDialogListView = this.listView;
            if (adapter == null) {
                bottomDialogListView.setAdapter((ListAdapter) this.menuListAdapter);
            } else {
                ListAdapter adapter2 = bottomDialogListView.getAdapter();
                BaseAdapter baseAdapter = this.menuListAdapter;
                if (adapter2 != baseAdapter) {
                    this.listView.setAdapter((ListAdapter) baseAdapter);
                } else {
                    baseAdapter.notifyDataSetChanged();
                }
            }
        }
        if (this.showSelectedBackgroundTips) {
            this.listView.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomMenu.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BottomMenu.this.menuListAdapter instanceof BottomMenuArrayAdapter) {
                        BottomMenu bottomMenu = BottomMenu.this;
                        if (bottomMenu.showSelectedBackgroundTips) {
                            final View childAt = BottomMenu.this.listView.getChildAt(BottomMenu.this.getSelection());
                            if (childAt != null) {
                                childAt.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomMenu.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        childAt.setPressed(true);
                                    }
                                });
                            }
                        }
                    }
                }
            });
        }
        super.refreshUI();
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu removeCustomView() {
        this.onBindView.clean();
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setAllowInterceptTouch(boolean z10) {
        this.allowInterceptTouch = z10;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        preRefreshUI();
        return this;
    }

    public BottomMenu setCancelButton(int i10, OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.cancelText = getString(i10);
        this.cancelButtonClickListener = onBottomMenuButtonClickListener;
        preRefreshUI();
        return this;
    }

    public BottomMenu setCancelButtonClickListener(OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.cancelButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setCancelTextInfo(TextInfo textInfo) {
        this.cancelTextInfo = textInfo;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setCancelable(boolean z10) {
        this.privateCancelable = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setCustomView(OnBindView<BottomDialog> onBindView) {
        this.onBindView = onBindView;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setDialogLifecycleCallback(DialogLifecycleCallback<BottomDialog> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65885me);
        }
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public /* bridge */ /* synthetic */ BottomDialog setDialogXAnimImpl(DialogXAnimInterface dialogXAnimInterface) {
        return setDialogXAnimImpl((DialogXAnimInterface<BottomDialog>) dialogXAnimInterface);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMaskColor(int i10) {
        this.maskColor = Integer.valueOf(i10);
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMaxHeight(int i10) {
        this.maxHeight = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMaxWidth(int i10) {
        this.maxWidth = i10;
        refreshUI();
        return this;
    }

    public BottomMenu setMenuItemTextInfoInterceptor(MenuItemTextInfoInterceptor<BottomMenu> menuItemTextInfoInterceptor) {
        this.menuItemTextInfoInterceptor = menuItemTextInfoInterceptor;
        return this;
    }

    public BottomMenu setMenuList(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(strArr));
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    public BottomMenu setMenuListAdapter(BaseAdapter baseAdapter) {
        this.menuListAdapter = baseAdapter;
        return this;
    }

    public BottomMenu setMenuMenuItemLayoutRefreshCallback(MenuItemLayoutRefreshCallback<BottomMenu> menuItemLayoutRefreshCallback) {
        this.menuMenuItemLayoutRefreshCallback = menuItemLayoutRefreshCallback;
        return this;
    }

    public BottomMenu setMenuStringList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(list);
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    public BottomMenu setMenuTextInfo(TextInfo textInfo) {
        this.menuTextInfo = textInfo;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMessage(int i10) {
        this.message = getString(i10);
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMessageTextInfo(TextInfo textInfo) {
        this.messageTextInfo = textInfo;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMinHeight(int i10) {
        this.minHeight = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMinWidth(int i10) {
        this.minWidth = i10;
        refreshUI();
        return this;
    }

    public BottomMenu setMultiSelection() {
        this.selectMode = SELECT_MODE.MULTIPLE;
        this.selectionIndex = -1;
        this.selectionItems = new ArrayList<>();
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    public BottomMenu setNoSelect() {
        this.selectMode = SELECT_MODE.NONE;
        this.selectionIndex = -1;
        this.selectionItems = null;
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOkButton(int i10) {
        this.okText = getString(i10);
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOnBackPressedListener(OnBackPressedListener<BottomDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public /* bridge */ /* synthetic */ BottomDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener onBackgroundMaskClickListener) {
        return setOnBackgroundMaskClickListener((OnBackgroundMaskClickListener<BottomDialog>) onBackgroundMaskClickListener);
    }

    public BottomMenu setOnIconChangeCallBack(OnIconChangeCallBack<BottomMenu> onIconChangeCallBack) {
        this.onIconChangeCallBack = onIconChangeCallBack;
        return this;
    }

    public BottomMenu setOnMenuItemClickListener(OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        this.onMenuItemClickListener = onMenuItemClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOtherButton(int i10) {
        this.otherText = getString(i10);
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public BottomMenu setSelection(int[] iArr) {
        this.selectMode = SELECT_MODE.MULTIPLE;
        this.selectionIndex = -1;
        this.selectionItems = new ArrayList<>();
        if (iArr != null) {
            for (int i10 : iArr) {
                this.selectionItems.add(Integer.valueOf(i10));
            }
        }
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    public BottomMenu setShowSelectedBackgroundTips(boolean z10) {
        this.showSelectedBackgroundTips = z10;
        refreshUI();
        return this;
    }

    public BottomMenu setSingleSelection() {
        this.selectMode = SELECT_MODE.SINGLE;
        this.selectionIndex = -1;
        this.selectionItems = null;
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTitle(int i10) {
        this.title = getString(i10);
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTitleIcon(Bitmap bitmap) {
        this.titleIcon = new BitmapDrawable(getResources(), bitmap);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTitleTextInfo(TextInfo textInfo) {
        this.titleTextInfo = textInfo;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
        dismiss();
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setBottomDialogMaxHeight(float f10) {
        this.bottomDialogMaxHeight = f10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setDialogXAnimImpl(DialogXAnimInterface<BottomDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOkTextInfo(TextInfo textInfo) {
        this.okTextInfo = textInfo;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<BottomDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOtherTextInfo(TextInfo textInfo) {
        this.otherTextInfo = textInfo;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setScrollableWhenContentLargeThanVisibleRange(boolean z10) {
        this.scrollableWhenContentLargeThanVisibleRange = z10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public /* bridge */ /* synthetic */ BottomDialog setCustomView(OnBindView onBindView) {
        return setCustomView((OnBindView<BottomDialog>) onBindView);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public /* bridge */ /* synthetic */ BottomDialog setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        return setOnBackPressedListener((OnBackPressedListener<BottomDialog>) onBackPressedListener);
    }

    public static BottomMenu build() {
        return new BottomMenu();
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setOkButton(int i10, OnDialogButtonClickListener onDialogButtonClickListener) {
        return setOkButton(i10, (OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setOtherButton(int i10, OnDialogButtonClickListener onDialogButtonClickListener) {
        return setOtherButton(i10, (OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    public static BottomMenu build(OnBindView<BottomDialog> onBindView) {
        return new BottomMenu().setCustomView(onBindView);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setMessage(CharSequence charSequence) {
        this.message = charSequence;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setOkButton(OnDialogButtonClickListener onDialogButtonClickListener) {
        return setOkButton((OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setOtherButton(OnDialogButtonClickListener onDialogButtonClickListener) {
        return setOtherButton((OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTitle(CharSequence charSequence) {
        this.title = charSequence;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setCancelButton(int i10, OnDialogButtonClickListener onDialogButtonClickListener) {
        return setCancelButton(i10, (OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public /* bridge */ /* synthetic */ BottomDialog setDialogLifecycleCallback(DialogLifecycleCallback dialogLifecycleCallback) {
        return setDialogLifecycleCallback((DialogLifecycleCallback<BottomDialog>) dialogLifecycleCallback);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setCancelButton(OnDialogButtonClickListener onDialogButtonClickListener) {
        return setCancelButton((OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setOkButton(CharSequence charSequence, OnDialogButtonClickListener onDialogButtonClickListener) {
        return setOkButton(charSequence, (OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setOtherButton(CharSequence charSequence, OnDialogButtonClickListener onDialogButtonClickListener) {
        return setOtherButton(charSequence, (OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOkButton(CharSequence charSequence) {
        this.okText = charSequence;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setOtherButton(CharSequence charSequence) {
        this.otherText = charSequence;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public /* bridge */ /* synthetic */ BottomDialog setCancelButton(CharSequence charSequence, OnDialogButtonClickListener onDialogButtonClickListener) {
        return setCancelButton(charSequence, (OnDialogButtonClickListener<BottomDialog>) onDialogButtonClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setCancelButton(CharSequence charSequence) {
        this.cancelText = charSequence;
        preRefreshUI();
        return this;
    }

    public BottomMenu setOkButton(OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.okButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    public BottomMenu setOtherButton(OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.otherButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setCancelButton(int i10) {
        this.cancelText = getString(i10);
        preRefreshUI();
        return this;
    }

    public BottomMenu setOkButton(CharSequence charSequence, OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.okText = charSequence;
        this.okButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    public BottomMenu setOtherButton(CharSequence charSequence, OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.otherText = charSequence;
        this.otherButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTitleIcon(int i10) {
        this.titleIcon = getResources().getDrawable(i10);
        refreshUI();
        return this;
    }

    public BottomMenu setCancelButton(OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.cancelButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    public BottomMenu setOkButton(int i10, OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.okText = getString(i10);
        this.okButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    public BottomMenu setOtherButton(int i10, OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.otherText = getString(i10);
        this.otherButtonClickListener = onBottomMenuButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    public BottomMenu setTitleIcon(Drawable drawable) {
        this.titleIcon = drawable;
        refreshUI();
        return this;
    }

    public BottomMenu setCancelButton(CharSequence charSequence, OnBottomMenuButtonClickListener<BottomMenu> onBottomMenuButtonClickListener) {
        this.cancelText = charSequence;
        this.cancelButtonClickListener = onBottomMenuButtonClickListener;
        preRefreshUI();
        return this;
    }

    public BottomMenu setMenuList(List<CharSequence> list) {
        this.menuList = list;
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setOkButton(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.okButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setOtherButton(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.otherButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setOkButton(CharSequence charSequence, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.okText = charSequence;
        this.okButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setOtherButton(CharSequence charSequence, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.otherText = charSequence;
        this.otherButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public BottomMenu setMenuList(CharSequence[] charSequenceArr) {
        this.menuList = Arrays.asList(charSequenceArr);
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setCancelButton(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setOkButton(int i10, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.okText = getString(i10);
        this.okButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setOtherButton(int i10, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.otherText = getString(i10);
        this.otherButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setCancelButton(CharSequence charSequence, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelText = charSequence;
        this.cancelButtonClickListener = onDialogButtonClickListener;
        preRefreshUI();
        return this;
    }

    public static BottomMenu show(List<CharSequence> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu showStringList(List<String> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuStringList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    @Override // com.kongzue.dialogx.dialogs.BottomDialog
    @Deprecated
    public BottomMenu setCancelButton(int i10, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelText = getString(i10);
        this.cancelButtonClickListener = onDialogButtonClickListener;
        preRefreshUI();
        return this;
    }

    public static BottomMenu show(String[] strArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuList(strArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu showStringList(CharSequence charSequence, CharSequence charSequence2, List<String> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuStringList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String[] strArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuList(strArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu showStringList(CharSequence charSequence, CharSequence charSequence2, List<String> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuStringList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence[] charSequenceArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence[] charSequenceArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public BottomMenu setSelection(int i10) {
        this.selectMode = SELECT_MODE.SINGLE;
        this.selectionIndex = i10;
        this.selectionItems = null;
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    public static BottomMenu showStringList(String str, String str2, List<String> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuStringList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence charSequence2, List<CharSequence> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public BottomMenu setSelection(List<Integer> list) {
        this.selectMode = SELECT_MODE.MULTIPLE;
        this.selectionIndex = -1;
        this.selectionItems = new ArrayList<>(list);
        this.menuListAdapter = null;
        preRefreshUI();
        return this;
    }

    public static BottomMenu showStringList(String str, String str2, List<String> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuStringList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence charSequence2, List<CharSequence> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu showStringList(int i10, int i11, List<String> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuStringList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, List<CharSequence> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu showStringList(List<String> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuStringList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, List<CharSequence> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.setMenuList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence charSequence2, String[] strArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuList(strArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence charSequence2, String[] strArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuList(strArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence charSequence2, CharSequence[] charSequenceArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence charSequence2, CharSequence[] charSequenceArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.message = charSequence2;
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String str, String str2, List<CharSequence> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String str, String str2, List<CharSequence> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuList(list);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String str, String str2, String[] strArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuList(strArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String str, String str2, String[] strArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuList(strArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String str, String str2, CharSequence[] charSequenceArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(String str, String str2, CharSequence[] charSequenceArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = str;
        bottomMenu.message = str2;
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, int i11, List<CharSequence> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, List<CharSequence> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, int i11, String[] strArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuList(strArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, int i11, CharSequence[] charSequenceArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(List<CharSequence> list) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, List<CharSequence> list, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.setMenuList(list);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, int i11, String[] strArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuList(strArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, int i11, CharSequence[] charSequenceArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.message = bottomMenu.getString(i11);
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence[] charSequenceArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, String[] strArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.setMenuList(strArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, CharSequence[] charSequenceArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(CharSequence charSequence, String[] strArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = charSequence;
        bottomMenu.setMenuList(strArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, CharSequence[] charSequenceArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, String[] strArr) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.setMenuList(strArr);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, CharSequence[] charSequenceArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.setMenuList(charSequenceArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }

    public static BottomMenu show(int i10, String[] strArr, OnMenuItemClickListener<BottomMenu> onMenuItemClickListener) {
        BottomMenu bottomMenu = new BottomMenu();
        bottomMenu.title = bottomMenu.getString(i10);
        bottomMenu.setMenuList(strArr);
        bottomMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        bottomMenu.show();
        return bottomMenu;
    }
}
