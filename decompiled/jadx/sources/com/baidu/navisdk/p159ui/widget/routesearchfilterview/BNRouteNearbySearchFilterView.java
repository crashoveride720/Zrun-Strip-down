package com.baidu.navisdk.p159ui.widget.routesearchfilterview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.poisearch.C5414e;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class BNRouteNearbySearchFilterView {
    private static final String TAG = "BNRouteNearbySearchFilterView";
    private BNRouteNearbySearchFilterRecyclerAdapter brandFilterRecyclerAdapter;
    private RecyclerView brandFilterRecyclerView;
    private final BNRouteNearbySearchCallback callbackInNavi;
    private String categoryName;
    private final Context context;
    private ArrayList<String> curBrandInfos;
    private View endArrowLayout;
    private ImageView endArrowView;
    private Button fastFilterButton;
    private LinearLayout fastSlowLayout;
    private LinearLayout filterBrandsLayout;
    private boolean isCategoryChanged;
    private final boolean isFromNavi;
    private boolean isOrientationChanged;
    private BNRouteNearbySearchFilterRecyclerAdapter.OnClickListener itemClickListener;
    private View mainView;
    private int orientation;
    private Button slowFilterButton;
    private View startArrowLayout;
    private ImageView startArrowView;
    private int clickPosition = -1;
    private boolean isViewEnabled = true;

    public BNRouteNearbySearchFilterView(Context context, String str, int i10, BNRouteNearbySearchCallback bNRouteNearbySearchCallback, boolean z10) {
        this.context = context;
        this.categoryName = str;
        this.orientation = i10;
        this.callbackInNavi = bNRouteNearbySearchCallback;
        this.isFromNavi = z10;
        initView();
        setData();
        setLayout();
    }

    private void destroy() {
        View view = this.mainView;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.mainView.getParent()).setVisibility(8);
        ((ViewGroup) this.mainView.getParent()).removeAllViews();
        this.mainView = null;
    }

    private void initClickPosition() {
        if (TextUtils.isEmpty(C7269i0.m38129a(this.context).m38134a(this.categoryName, ""))) {
            LogUtil.m37974e(TAG, "categoryName = " + this.categoryName + ", local brandName = null");
            this.clickPosition = -1;
        } else {
            String strM38134a = C7269i0.m38129a(this.context).m38134a(this.categoryName, "");
            LogUtil.m37974e(TAG, "categoryName = " + this.categoryName + ", local brandName = " + strM38134a);
            for (int i10 = 0; i10 < this.curBrandInfos.size(); i10++) {
                if (strM38134a.equals(this.curBrandInfos.get(i10))) {
                    this.clickPosition = i10;
                    break;
                }
                this.clickPosition = -1;
            }
        }
        LogUtil.m37974e(TAG, "clickPosition = " + this.clickPosition);
    }

    private void initListener() {
        if (this.itemClickListener == null) {
            this.itemClickListener = new BNRouteNearbySearchFilterRecyclerAdapter.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.routesearchfilterview.BNRouteNearbySearchFilterView.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.baidu.navisdk.ui.widget.routesearchfilterview.BNRouteNearbySearchFilterRecyclerAdapter.OnClickListener
                public void onItemClick(int i10) {
                    if (BNRouteNearbySearchFilterView.this.brandFilterRecyclerAdapter == null) {
                        return;
                    }
                    if (!BNRouteNearbySearchFilterView.this.isViewEnabled) {
                        LogUtil.m37974e(BNRouteNearbySearchFilterView.TAG, "nearby search is loading, cannot click!");
                        return;
                    }
                    HashMap map = new HashMap();
                    boolean zEquals = C7269i0.m38129a(BNRouteNearbySearchFilterView.this.context).m38134a(BNRouteNearbySearchFilterView.this.categoryName, "").equals(BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10));
                    BNRouteNearbySearchFilterView bNRouteNearbySearchFilterView = BNRouteNearbySearchFilterView.this;
                    if (zEquals) {
                        if (bNRouteNearbySearchFilterView.isFromNavi) {
                            C7411b.m39083r().m39087a("3.5.3.7", C5414e.m26030a((String) BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10)), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1");
                        } else {
                            C7411b.m39083r().m39087a("2.a.6", C5414e.m26030a((String) BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10)), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
                        }
                        map.put(BNRouteNearbySearchFilterView.this.categoryName, null);
                        LogUtil.m37974e(BNRouteNearbySearchFilterView.TAG, "item click, search all brands---> categoryName : " + BNRouteNearbySearchFilterView.this.categoryName);
                        BNRouteNearbySearchFilterView.this.callbackInNavi.clickCallback(map);
                        return;
                    }
                    if (bNRouteNearbySearchFilterView.isFromNavi) {
                        C7411b.m39083r().m39087a("3.5.3.7", C5414e.m26030a((String) BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10)), "1", "1");
                    } else {
                        C7411b.m39083r().m39087a("2.a.6", C5414e.m26030a((String) BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10)), "1", null);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10));
                    map.put(BNRouteNearbySearchFilterView.this.categoryName, arrayList);
                    LogUtil.m37974e(BNRouteNearbySearchFilterView.TAG, "item click, search specific brand---> categoryName : " + BNRouteNearbySearchFilterView.this.categoryName + ", brandName : " + ((String) BNRouteNearbySearchFilterView.this.curBrandInfos.get(i10)));
                    BNRouteNearbySearchFilterView.this.callbackInNavi.clickCallback(map);
                }
            };
        }
    }

    private void initView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        if (this.isFromNavi) {
            int i10 = this.orientation;
            Context context = this.context;
            if (i10 != 2) {
                this.mainView = JarUtils.inflate(context, C4662R.layout.nsdk_layout_nearby_search_filter_in_navi_view, null);
                linearLayoutManager.setOrientation(1);
            } else {
                this.mainView = JarUtils.inflate(context, C4662R.layout.nsdk_layout_nearby_search_filter_in_navi_view_land, null);
                linearLayoutManager.setOrientation(0);
            }
        } else {
            this.mainView = JarUtils.inflate(this.context, C4662R.layout.nsdk_layout_nearby_search_filter_in_route_view, null);
            linearLayoutManager.setOrientation(1);
        }
        this.fastSlowLayout = (LinearLayout) this.mainView.findViewById(C4662R.id.route_search_filter_fast_slow);
        this.fastFilterButton = (Button) this.mainView.findViewById(C4662R.id.route_search_filter_category_fast);
        this.slowFilterButton = (Button) this.mainView.findViewById(C4662R.id.route_search_filter_category_slow);
        this.startArrowLayout = this.mainView.findViewById(C4662R.id.route_search_start_arrow_layout);
        this.endArrowLayout = this.mainView.findViewById(C4662R.id.route_search_end_arrow_layout);
        this.startArrowView = (ImageView) this.mainView.findViewById(C4662R.id.route_search_start_arrow);
        this.endArrowView = (ImageView) this.mainView.findViewById(C4662R.id.route_search_end_arrow);
        this.filterBrandsLayout = (LinearLayout) this.mainView.findViewById(C4662R.id.route_search_filter_brands);
        RecyclerView recyclerView = (RecyclerView) this.mainView.findViewById(C4662R.id.route_search_filter_brands_recycler_view);
        this.brandFilterRecyclerView = recyclerView;
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    private void setAdapter() {
        BNRouteNearbySearchFilterRecyclerAdapter bNRouteNearbySearchFilterRecyclerAdapter = this.brandFilterRecyclerAdapter;
        if (bNRouteNearbySearchFilterRecyclerAdapter != null && !this.isOrientationChanged) {
            bNRouteNearbySearchFilterRecyclerAdapter.setClickPosition(this.clickPosition);
            this.brandFilterRecyclerAdapter.setBrandInfos(this.curBrandInfos);
            this.brandFilterRecyclerAdapter.notifyDataSetChanged();
        } else {
            BNRouteNearbySearchFilterRecyclerAdapter bNRouteNearbySearchFilterRecyclerAdapter2 = new BNRouteNearbySearchFilterRecyclerAdapter(this.context, this.curBrandInfos, this.orientation, this.itemClickListener, this.isFromNavi);
            this.brandFilterRecyclerAdapter = bNRouteNearbySearchFilterRecyclerAdapter2;
            bNRouteNearbySearchFilterRecyclerAdapter2.setClickPosition(this.clickPosition);
            this.brandFilterRecyclerView.setAdapter(this.brandFilterRecyclerAdapter);
        }
    }

    private void setData() {
        this.curBrandInfos = C5414e.m26033b(this.categoryName);
        initClickPosition();
        ArrayList<String> arrayList = this.curBrandInfos;
        if (arrayList == null || arrayList.size() == 0 || this.callbackInNavi == null) {
            destroy();
            return;
        }
        if (this.brandFilterRecyclerView == null || this.mainView == null) {
            initView();
        }
        initListener();
        setAdapter();
        this.isOrientationChanged = false;
        this.isCategoryChanged = false;
    }

    private void setLayout() {
        LinearLayout.LayoutParams layoutParams;
        this.fastSlowLayout.setVisibility(8);
        ArrayList<String> arrayList = this.curBrandInfos;
        if (arrayList == null || arrayList.size() <= 0 || this.callbackInNavi == null) {
            destroy();
            return;
        }
        int size = this.curBrandInfos.size();
        View view = this.startArrowLayout;
        if (size <= 3) {
            if (view != null && this.endArrowLayout != null) {
                view.setVisibility(8);
                this.endArrowLayout.setVisibility(8);
                boolean z10 = this.isFromNavi;
                RecyclerView recyclerView = this.brandFilterRecyclerView;
                if (z10) {
                    recyclerView.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
                    this.filterBrandsLayout.setBackgroundDrawable(null);
                } else {
                    recyclerView.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.bnav_common_cp_button_selector, true));
                }
                this.brandFilterRecyclerView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            }
        } else if (view != null && this.endArrowLayout != null) {
            view.setVisibility(0);
            this.endArrowLayout.setVisibility(0);
            this.brandFilterRecyclerView.setBackgroundDrawable(null);
            if (this.isFromNavi) {
                layoutParams = this.orientation == 2 ? new LinearLayout.LayoutParams(ScreenUtil.getInstance().dip2px(143), -2) : new LinearLayout.LayoutParams(-2, ScreenUtil.getInstance().dip2px(143));
                this.filterBrandsLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
            } else {
                layoutParams = new LinearLayout.LayoutParams(-2, ScreenUtil.getInstance().dip2px(UMErrorCode.E_UM_BE_NOT_MAINPROCESS));
                this.filterBrandsLayout.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.bnav_common_cp_button_selector, true));
            }
            this.brandFilterRecyclerView.setLayoutParams(layoutParams);
        }
        this.brandFilterRecyclerView.scrollToPosition(this.clickPosition);
    }

    public boolean getIsTrueCurDay(boolean z10) {
        BNRouteNearbySearchFilterRecyclerAdapter bNRouteNearbySearchFilterRecyclerAdapter = this.brandFilterRecyclerAdapter;
        if (bNRouteNearbySearchFilterRecyclerAdapter != null) {
            return bNRouteNearbySearchFilterRecyclerAdapter.getIsTrueCurDay(z10);
        }
        return false;
    }

    public View getMainView() {
        return this.mainView;
    }

    public void setCategoryName(String str) {
        if (this.categoryName != str) {
            this.categoryName = str;
            this.isCategoryChanged = true;
        }
        setData();
        setLayout();
    }

    public void setEnabled(boolean z10) {
        this.isViewEnabled = z10;
    }

    public void updateStyle() {
        BNRouteNearbySearchFilterRecyclerAdapter bNRouteNearbySearchFilterRecyclerAdapter;
        if (this.brandFilterRecyclerView == null || (bNRouteNearbySearchFilterRecyclerAdapter = this.brandFilterRecyclerAdapter) == null || this.startArrowView == null || this.endArrowView == null || this.filterBrandsLayout == null || this.curBrandInfos == null) {
            return;
        }
        bNRouteNearbySearchFilterRecyclerAdapter.notifyDataSetChanged();
        int i10 = this.orientation;
        ImageView imageView = this.startArrowView;
        if (i10 != 2) {
            imageView.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_nearby_search_up_arrow));
            this.endArrowView.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_nearby_search_down_arrow));
        } else {
            imageView.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_nearby_search_left_arrow));
            this.endArrowView.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_nearby_search_right_arrow));
        }
        this.filterBrandsLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
        int size = this.curBrandInfos.size();
        RecyclerView recyclerView = this.brandFilterRecyclerView;
        if (size <= 3) {
            recyclerView.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
            this.filterBrandsLayout.setBackgroundDrawable(null);
        } else {
            recyclerView.setBackgroundDrawable(null);
            this.filterBrandsLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
        }
    }

    public void setCategoryName(String str, int i10) {
        if (this.orientation != i10) {
            this.orientation = i10;
            this.isOrientationChanged = true;
            initView();
        }
        setCategoryName(str);
    }
}
