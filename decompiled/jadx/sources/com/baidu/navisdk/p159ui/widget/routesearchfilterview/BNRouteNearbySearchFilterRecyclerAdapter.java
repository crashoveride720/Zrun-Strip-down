package com.baidu.navisdk.p159ui.widget.routesearchfilterview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class BNRouteNearbySearchFilterRecyclerAdapter extends RecyclerView.AbstractC1126h<ViewHolder> {
    private ArrayList<String> brandInfos;
    private final Context context;
    private int curColor;
    private final boolean isFromNavi;
    private final OnClickListener itemClickListener;
    private final int orientation;
    private static final int normalTextColor = C4662R.color.nsdk_cl_text_a;
    private static final int clickTextColor = C4662R.color.nsdk_cl_text_g;
    private int clickPosition = -1;
    private boolean mIsCurDay = true;

    public interface OnClickListener {
        void onItemClick(int i10);
    }

    public class ViewHolder extends RecyclerView.AbstractC1122d0 {
        private final View brandSplitView;
        private final TextView brandText;
        private final View itemView;

        public ViewHolder(View view) {
            super(view);
            this.itemView = view;
            this.brandText = (TextView) view.findViewById(C4662R.id.route_search_filter_brand_button);
            this.brandSplitView = view.findViewById(C4662R.id.route_search_filter_brand_split_line);
        }
    }

    public BNRouteNearbySearchFilterRecyclerAdapter(Context context, ArrayList<String> arrayList, int i10, OnClickListener onClickListener, boolean z10) {
        this.context = context;
        this.brandInfos = arrayList;
        this.orientation = i10;
        this.itemClickListener = onClickListener;
        this.isFromNavi = z10;
    }

    public boolean getIsTrueCurDay(boolean z10) {
        if (this.curColor == 0) {
            return false;
        }
        if (JarUtils.getResources() != null) {
            this.mIsCurDay = this.curColor == JarUtils.getResources().getColor(normalTextColor) || this.curColor == JarUtils.getResources().getColor(clickTextColor);
        }
        return z10 == this.mIsCurDay;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        ArrayList<String> arrayList = this.brandInfos;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(ViewHolder viewHolder, final int i10) {
        if (viewHolder == null) {
            return;
        }
        String str = this.brandInfos.get(i10);
        if (str.length() >= 4) {
            str = str.substring(0, 2) + "\n" + str.substring(2);
        }
        viewHolder.brandText.setText(str);
        int i11 = this.clickPosition;
        boolean z10 = this.isFromNavi;
        if (i10 == i11) {
            if (z10) {
                viewHolder.brandText.setTextColor(C7080b.m37796b(clickTextColor));
            } else {
                viewHolder.brandText.setTextColor(C7080b.m37778a(clickTextColor, true));
            }
        } else if (z10) {
            viewHolder.brandText.setTextColor(C7080b.m37796b(normalTextColor));
        } else {
            viewHolder.brandText.setTextColor(C7080b.m37778a(normalTextColor, true));
        }
        if (this.isFromNavi) {
            viewHolder.brandSplitView.setBackgroundColor(C7080b.m37796b(C4662R.color.nsdk_cl_bg_b));
        } else {
            viewHolder.brandSplitView.setBackgroundColor(C7080b.m37778a(C4662R.color.nsdk_cl_bg_b, true));
        }
        this.curColor = viewHolder.brandText.getCurrentTextColor();
        if (i10 == this.brandInfos.size() - 1) {
            viewHolder.brandSplitView.setVisibility(8);
        } else {
            viewHolder.brandSplitView.setVisibility(0);
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.routesearchfilterview.BNRouteNearbySearchFilterRecyclerAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BNRouteNearbySearchFilterRecyclerAdapter.this.itemClickListener.onItemClick(i10);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate;
        if (this.isFromNavi) {
            int i11 = this.orientation;
            Context context = this.context;
            viewInflate = i11 == 2 ? JarUtils.inflate(context, C4662R.layout.nsdk_layout_route_search_filter_brand_in_navi_recycler_item_land, null) : JarUtils.inflate(context, C4662R.layout.nsdk_layout_route_search_filter_brand_in_navi_recycler_item, null);
        } else {
            viewInflate = JarUtils.inflate(this.context, C4662R.layout.nsdk_layout_route_search_filter_brand_in_route_recycler_item, null);
        }
        return new ViewHolder(viewInflate);
    }

    public void setBrandInfos(ArrayList<String> arrayList) {
        this.brandInfos = arrayList;
    }

    public void setClickPosition(int i10) {
        this.clickPosition = i10;
    }
}
