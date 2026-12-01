package com.kongzue.dialogx.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.dialogs.PopMenu;
import com.kongzue.dialogx.interfaces.BaseDialog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PopMenuArrayAdapter extends BaseAdapter {
    public Context context;
    LayoutInflater mInflater;
    public List<CharSequence> menuList;
    private PopMenu popMenu;

    public class ViewHolder {
        LinearLayout boxItem;
        ImageView imgDialogxMenuIcon;
        Space spaceDialogxRightPadding;
        TextView txtDialogxMenuText;

        public ViewHolder() {
        }
    }

    public PopMenuArrayAdapter(PopMenu popMenu, Context context, List<CharSequence> list) {
        this.popMenu = popMenu;
        this.menuList = list;
        this.context = context;
        this.mInflater = LayoutInflater.from(context);
    }

    private boolean isHaveProperties(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.menuList == null) {
            this.menuList = new ArrayList();
        }
        return this.menuList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.menuList.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    public List<CharSequence> getMenuList() {
        return this.menuList;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        Space space;
        int iOverrideMenuItemLayoutRes;
        if (view == null) {
            ViewHolder viewHolder2 = new ViewHolder();
            int i11 = C11401R.layout.item_dialogx_material_context_menu_normal_text;
            if (this.popMenu.getStyle().popMenuSettings() != null && (iOverrideMenuItemLayoutRes = this.popMenu.getStyle().popMenuSettings().overrideMenuItemLayoutRes(this.popMenu.isLightTheme())) != 0) {
                i11 = iOverrideMenuItemLayoutRes;
            }
            View viewInflate = this.mInflater.inflate(i11, (ViewGroup) null);
            viewHolder2.boxItem = (LinearLayout) viewInflate.findViewById(C11401R.id.box_item);
            viewHolder2.imgDialogxMenuIcon = (ImageView) viewInflate.findViewById(C11401R.id.img_dialogx_menu_icon);
            viewHolder2.txtDialogxMenuText = (TextView) viewInflate.findViewById(C11401R.id.txt_dialogx_menu_text);
            viewHolder2.spaceDialogxRightPadding = (Space) viewInflate.findViewById(C11401R.id.space_dialogx_right_padding);
            viewInflate.setTag(viewHolder2);
            viewHolder = viewHolder2;
            view = viewInflate;
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        int iOverrideMenuItemBackgroundRes = this.popMenu.getStyle().popMenuSettings() == null ? 0 : this.popMenu.getStyle().popMenuSettings().overrideMenuItemBackgroundRes(this.popMenu.isLightTheme(), i10, getCount(), false);
        if (iOverrideMenuItemBackgroundRes != 0) {
            view.setBackgroundResource(iOverrideMenuItemBackgroundRes);
        }
        if (viewHolder.boxItem != null) {
            int pressedIndex = this.popMenu.getPressedIndex();
            LinearLayout linearLayout = viewHolder.boxItem;
            if (pressedIndex == i10) {
                linearLayout.setBackgroundResource(this.popMenu.isLightTheme() ? C11401R.color.black5 : C11401R.color.white5);
            } else {
                linearLayout.setBackgroundResource(C11401R.color.empty);
            }
        }
        viewHolder.imgDialogxMenuIcon.setVisibility(8);
        viewHolder.txtDialogxMenuText.setText(this.menuList.get(i10));
        if (this.popMenu.getStyle().popMenuSettings() != null && this.popMenu.getStyle().popMenuSettings().paddingVertical() != 0) {
            if (i10 == 0) {
                view.setPadding(0, this.popMenu.getStyle().popMenuSettings().paddingVertical(), 0, 0);
            } else if (i10 == getCount() - 1) {
                view.setPadding(0, 0, 0, this.popMenu.getStyle().popMenuSettings().paddingVertical());
            } else {
                view.setPadding(0, 0, 0, 0);
            }
        }
        if (this.popMenu.getMenuTextInfo() != null) {
            BaseDialog.useTextInfo(viewHolder.txtDialogxMenuText, this.popMenu.getMenuTextInfo());
        }
        int i12 = this.popMenu.isLightTheme() ? C11401R.color.black90 : C11401R.color.white90;
        viewHolder.txtDialogxMenuText.setTextColor(this.context.getResources().getColor(i12));
        if (this.popMenu.getOnIconChangeCallBack() != null) {
            int icon = this.popMenu.getOnIconChangeCallBack().getIcon(this.popMenu, i10, this.menuList.get(i10).toString());
            boolean zIsAutoTintIconInLightOrDarkMode = this.popMenu.getOnIconChangeCallBack().isAutoTintIconInLightOrDarkMode();
            ImageView imageView = viewHolder.imgDialogxMenuIcon;
            if (icon != 0) {
                imageView.setVisibility(0);
                viewHolder.imgDialogxMenuIcon.setImageResource(icon);
                if ((isHaveProperties(viewHolder.txtDialogxMenuText.getGravity(), 17) || isHaveProperties(viewHolder.txtDialogxMenuText.getGravity(), 1)) && (space = viewHolder.spaceDialogxRightPadding) != null) {
                    space.setVisibility(0);
                }
                if (zIsAutoTintIconInLightOrDarkMode) {
                    viewHolder.imgDialogxMenuIcon.setImageTintList(ColorStateList.valueOf(this.context.getResources().getColor(i12)));
                }
            } else {
                imageView.setVisibility(8);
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
        if (this.popMenu.getMenuMenuItemLayoutRefreshCallback() != null) {
            this.popMenu.getMenuMenuItemLayoutRefreshCallback().getView(this.popMenu, i10, view, viewGroup);
        }
        return view;
    }
}
