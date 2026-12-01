package com.kongzue.dialogx.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.dialogs.BottomMenu;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.MenuItemTextInfoInterceptor;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BottomMenuArrayAdapter extends BaseAdapter {
    private BottomMenu bottomMenu;
    public Context context;
    TextInfo defaultMenuTextInfo;
    public List<CharSequence> objects;

    public class ViewHolder {
        ImageView imgDialogxMenuIcon;
        ImageView imgDialogxMenuSelection;
        Space spaceDialogxRightPadding;
        TextView txtDialogxMenuText;

        public ViewHolder() {
        }
    }

    public BottomMenuArrayAdapter(BottomMenu bottomMenu, Context context, List<CharSequence> list) {
        this.objects = list;
        this.context = context;
        this.bottomMenu = bottomMenu;
    }

    private int px2dip(float f10) {
        return (int) ((f10 / this.context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.objects.size();
    }

    @Override // android.widget.Adapter
    public CharSequence getItem(int i10) {
        return this.objects.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        View viewInflate;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            int iOverrideMenuItemLayout = C11401R.layout.item_dialogx_material_bottom_menu_normal_text;
            if (this.bottomMenu.getStyle().overrideBottomDialogRes() != null) {
                iOverrideMenuItemLayout = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideMenuItemLayout(this.bottomMenu.isLightTheme(), i10, getCount(), false);
                if (iOverrideMenuItemLayout == 0) {
                    iOverrideMenuItemLayout = C11401R.layout.item_dialogx_material_bottom_menu_normal_text;
                } else if ((!BaseDialog.isNull(this.bottomMenu.getTitle()) || !BaseDialog.isNull(this.bottomMenu.getMessage()) || this.bottomMenu.getCustomView() != null) && i10 == 0) {
                    iOverrideMenuItemLayout = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideMenuItemLayout(this.bottomMenu.isLightTheme(), i10, getCount(), true);
                }
            }
            viewInflate = layoutInflaterFrom.inflate(iOverrideMenuItemLayout, (ViewGroup) null);
            viewHolder.imgDialogxMenuIcon = (ImageView) viewInflate.findViewById(C11401R.id.img_dialogx_menu_icon);
            viewHolder.imgDialogxMenuSelection = (ImageView) viewInflate.findViewById(C11401R.id.img_dialogx_menu_selection);
            viewHolder.txtDialogxMenuText = (TextView) viewInflate.findViewById(C11401R.id.txt_dialogx_menu_text);
            viewHolder.spaceDialogxRightPadding = (Space) viewInflate.findViewById(C11401R.id.space_dialogx_right_padding);
            viewInflate.setTag(viewHolder);
        } else {
            viewInflate = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.bottomMenu.getSelectMode() == BottomMenu.SELECT_MODE.SINGLE) {
            if (viewHolder.imgDialogxMenuSelection != null) {
                if (this.bottomMenu.getSelection() == i10) {
                    viewHolder.imgDialogxMenuSelection.setVisibility(0);
                    int iOverrideSelectionImage = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideSelectionImage(this.bottomMenu.isLightTheme(), true);
                    if (iOverrideSelectionImage != 0) {
                        viewHolder.imgDialogxMenuSelection.setImageResource(iOverrideSelectionImage);
                    }
                } else {
                    int iOverrideSelectionImage2 = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideSelectionImage(this.bottomMenu.isLightTheme(), false);
                    ImageView imageView = viewHolder.imgDialogxMenuSelection;
                    if (iOverrideSelectionImage2 != 0) {
                        imageView.setVisibility(0);
                        viewHolder.imgDialogxMenuSelection.setImageResource(iOverrideSelectionImage2);
                    } else {
                        imageView.setVisibility(4);
                    }
                }
            }
        } else if (this.bottomMenu.getSelectMode() != BottomMenu.SELECT_MODE.MULTIPLE) {
            viewHolder.imgDialogxMenuSelection.setVisibility(8);
        } else if (viewHolder.imgDialogxMenuSelection != null) {
            if (this.bottomMenu.getSelectionList().contains(Integer.valueOf(i10))) {
                viewHolder.imgDialogxMenuSelection.setVisibility(0);
                int iOverrideMultiSelectionImage = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideMultiSelectionImage(this.bottomMenu.isLightTheme(), true);
                if (iOverrideMultiSelectionImage != 0) {
                    viewHolder.imgDialogxMenuSelection.setImageResource(iOverrideMultiSelectionImage);
                }
            } else {
                int iOverrideMultiSelectionImage2 = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideMultiSelectionImage(this.bottomMenu.isLightTheme(), false);
                ImageView imageView2 = viewHolder.imgDialogxMenuSelection;
                if (iOverrideMultiSelectionImage2 != 0) {
                    imageView2.setVisibility(0);
                    viewHolder.imgDialogxMenuSelection.setImageResource(iOverrideMultiSelectionImage2);
                } else {
                    imageView2.setVisibility(4);
                }
            }
        }
        int iOverrideSelectionMenuBackgroundColor = this.bottomMenu.getStyle().overrideBottomDialogRes() != null ? this.bottomMenu.getStyle().overrideBottomDialogRes().overrideSelectionMenuBackgroundColor(this.bottomMenu.isLightTheme()) : 0;
        if (this.bottomMenu.getSelection() == i10 && iOverrideSelectionMenuBackgroundColor != 0) {
            viewInflate.setBackgroundTintList(ColorStateList.valueOf(this.context.getResources().getColor(iOverrideSelectionMenuBackgroundColor)));
        }
        CharSequence charSequence = this.objects.get(i10);
        int iOverrideMenuTextColor = this.bottomMenu.isLightTheme() ? C11401R.color.black90 : C11401R.color.white90;
        if (this.bottomMenu.getStyle().overrideBottomDialogRes() != null && this.bottomMenu.getStyle().overrideBottomDialogRes().overrideMenuTextColor(this.bottomMenu.isLightTheme()) != 0) {
            iOverrideMenuTextColor = this.bottomMenu.getStyle().overrideBottomDialogRes().overrideMenuTextColor(this.bottomMenu.isLightTheme());
        }
        if (charSequence != null) {
            if (this.defaultMenuTextInfo == null) {
                this.defaultMenuTextInfo = new TextInfo().setShowEllipsis(viewHolder.txtDialogxMenuText.getEllipsize() == TextUtils.TruncateAt.END).setFontColor(viewHolder.txtDialogxMenuText.getTextColors().getDefaultColor()).setBold(viewHolder.txtDialogxMenuText.getPaint().isFakeBoldText()).setFontSize(px2dip(viewHolder.txtDialogxMenuText.getTextSize())).setGravity(viewHolder.txtDialogxMenuText.getGravity()).setMaxLines(viewHolder.txtDialogxMenuText.getMaxLines());
            }
            viewHolder.txtDialogxMenuText.setText(charSequence);
            viewHolder.txtDialogxMenuText.setTextColor(this.context.getResources().getColor(iOverrideMenuTextColor));
            MenuItemTextInfoInterceptor<BottomMenu> menuItemTextInfoInterceptor = this.bottomMenu.getMenuItemTextInfoInterceptor();
            BottomMenu bottomMenu = this.bottomMenu;
            if (menuItemTextInfoInterceptor != null) {
                TextInfo textInfoMenuItemTextInfo = bottomMenu.getMenuItemTextInfoInterceptor().menuItemTextInfo(this.bottomMenu, i10, charSequence.toString());
                if (textInfoMenuItemTextInfo != null) {
                    BaseDialog.useTextInfo(viewHolder.txtDialogxMenuText, textInfoMenuItemTextInfo);
                } else {
                    TextInfo menuTextInfo = this.bottomMenu.getMenuTextInfo();
                    TextView textView = viewHolder.txtDialogxMenuText;
                    if (menuTextInfo != null) {
                        BaseDialog.useTextInfo(textView, this.bottomMenu.getMenuTextInfo());
                    } else {
                        BaseDialog.useTextInfo(textView, this.defaultMenuTextInfo);
                    }
                }
            } else if (bottomMenu.getMenuTextInfo() != null) {
                BaseDialog.useTextInfo(viewHolder.txtDialogxMenuText, this.bottomMenu.getMenuTextInfo());
            }
            if (viewHolder.imgDialogxMenuSelection != null) {
                if (this.bottomMenu.getStyle().overrideBottomDialogRes() == null || !this.bottomMenu.getStyle().overrideBottomDialogRes().selectionImageTint(this.bottomMenu.isLightTheme())) {
                    viewHolder.imgDialogxMenuSelection.setImageTintList(null);
                } else {
                    viewHolder.imgDialogxMenuSelection.setImageTintList(ColorStateList.valueOf(this.context.getResources().getColor(iOverrideMenuTextColor)));
                }
            }
            if (this.bottomMenu.getOnIconChangeCallBack() != null) {
                int icon = this.bottomMenu.getOnIconChangeCallBack().getIcon(this.bottomMenu, i10, charSequence.toString());
                boolean zIsAutoTintIconInLightOrDarkMode = this.bottomMenu.getOnIconChangeCallBack().isAutoTintIconInLightOrDarkMode();
                ImageView imageView3 = viewHolder.imgDialogxMenuIcon;
                if (icon != 0) {
                    imageView3.setVisibility(0);
                    viewHolder.imgDialogxMenuIcon.setImageResource(icon);
                    Space space = viewHolder.spaceDialogxRightPadding;
                    if (space != null) {
                        space.setVisibility(0);
                    }
                    if (zIsAutoTintIconInLightOrDarkMode) {
                        viewHolder.imgDialogxMenuIcon.setImageTintList(ColorStateList.valueOf(this.context.getResources().getColor(iOverrideMenuTextColor)));
                    }
                } else {
                    imageView3.setVisibility(8);
                    Space space2 = viewHolder.spaceDialogxRightPadding;
                    if (space2 != null) {
                        space2.setVisibility(8);
                    }
                }
            } else {
                viewHolder.imgDialogxMenuIcon.setVisibility(8);
                Space space3 = viewHolder.spaceDialogxRightPadding;
                if (space3 != null) {
                    space3.setVisibility(8);
                }
            }
        }
        if (this.bottomMenu.getMenuMenuItemLayoutRefreshCallback() != null) {
            this.bottomMenu.getMenuMenuItemLayoutRefreshCallback().getView(this.bottomMenu, i10, viewInflate, viewGroup);
        }
        return viewInflate;
    }
}
