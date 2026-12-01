package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.filter.FilterNode;
import com.baidu.p055ar.filter.FilterParam;
import com.baidu.p055ar.filter.FilterStateListener;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.ej */
/* JADX INFO: loaded from: classes.dex */
public class C3101ej {

    /* JADX INFO: renamed from: D */
    private DefaultParams f14789D;
    private String mCasePath;

    /* JADX INFO: renamed from: rm */
    private IARRenderer f14790rm;

    /* JADX INFO: renamed from: rn */
    private FilterStateListener f14791rn;

    /* JADX INFO: renamed from: ro */
    private HashMap<FilterNode, Boolean> f14792ro = new HashMap<>();

    /* JADX INFO: renamed from: rp */
    private HashMap<FilterNode, Boolean> f14793rp = new HashMap<>();

    /* JADX INFO: renamed from: rq */
    private HashMap<FilterNode, Boolean> f14794rq = new HashMap<>();

    /* JADX INFO: renamed from: rr */
    private C3102ek f14795rr = new C3102ek();

    public C3101ej(DefaultParams defaultParams) {
        this.f14789D = defaultParams;
        HashMap<FilterNode, Boolean> map = this.f14792ro;
        if (map != null) {
            FilterNode filterNode = FilterNode.lutFilter;
            Boolean bool = Boolean.FALSE;
            map.put(filterNode, bool);
            this.f14792ro.put(FilterNode.skinFilter, bool);
            this.f14792ro.put(FilterNode.faceFilter, bool);
            this.f14792ro.put(FilterNode.makeupFilter, bool);
        }
        HashMap<FilterNode, Boolean> map2 = this.f14793rp;
        if (map2 != null) {
            map2.put(FilterNode.lutFilter, Boolean.TRUE);
            this.f14793rp.put(FilterNode.skinFilter, Boolean.valueOf(this.f14789D.isUseBeautyFilter()));
            this.f14793rp.put(FilterNode.faceFilter, Boolean.valueOf(this.f14789D.isUseFaceFilter()));
            this.f14793rp.put(FilterNode.makeupFilter, Boolean.valueOf(this.f14789D.isUseMakeupFilter()));
        }
    }

    /* JADX INFO: renamed from: aw */
    private String m13645aw(String str) {
        if (FilterNode.faceFilter.getNodeName().equals(str)) {
            return "ability_face_filter";
        }
        return FilterNode.makeupFilter.getNodeName().equals(str) ? "ability_makeup_filter" : "ability_common_filter";
    }

    /* JADX INFO: renamed from: ax */
    private void m13646ax(String str) {
        String str2;
        str.getClass();
        switch (str) {
            case "cheeks":
                str2 = StatisticConstants.EVENT_MAKEUP_BLUSHER_ENTER;
                break;
            case "highlight":
                str2 = StatisticConstants.EVENT_MAKEUP_HIGHLIGHT_ENTER;
                break;
            case "lips":
            case "lips_mask":
                str2 = StatisticConstants.EVENT_MAKEUP_LIPSTICK_ENTER;
                break;
            default:
                str2 = null;
                break;
        }
        if (str2 != null) {
            StatisticApi.onEvent(str2);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m13648z(int i10) {
        if (this.f14790rm != null) {
            C2987bh c2987bh = new C2987bh();
            c2987bh.m14756u("ability_common_filter");
            c2987bh.setFilterName(FilterNode.faceFilter.getNodeName());
            c2987bh.m13159L("clearAllKnead");
            c2987bh.m13160a(Integer.valueOf(i10));
            this.f14790rm.updateFilterData(c2987bh);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13651a(FilterParam filterParam, Object obj) {
        String strM13647c;
        if (filterParam == null) {
            return;
        }
        FilterNode filterNode = filterParam.getFilterNode();
        boolean z10 = false;
        if (FilterNode.makeupFilter.equals(filterNode)) {
            strM13647c = m13647c(obj);
            if (obj instanceof String) {
                m13646ax(filterParam.getParamName());
            } else if (obj instanceof Integer) {
                z10 = true;
            }
        } else {
            strM13647c = (FilterNode.advanceBeautyFilter.equals(filterNode) && (obj instanceof Float)) ? "/intensity" : null;
        }
        m13652a(filterNode.getNodeName(), filterParam.getParamName(), obj, strM13647c, z10);
    }

    /* JADX INFO: renamed from: av */
    public void m13653av(String str) {
        this.mCasePath = str;
    }

    /* JADX INFO: renamed from: c */
    public void m13654c(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2987bh c2987bh = new C2987bh();
        c2987bh.m14755j(true);
        c2987bh.m14756u(m13645aw(str));
        c2987bh.setFilterName(str);
        c2987bh.m13159L("is_enable");
        c2987bh.m13160a(z10 ? 1 : 0);
        IARRenderer iARRenderer = this.f14790rm;
        if (iARRenderer != null) {
            iARRenderer.updateFilterData(c2987bh);
        }
    }

    public void clearAllFilter() {
        m13648z(1);
    }

    public void clearCaseLutFilter() {
        IARRenderer iARRenderer = this.f14790rm;
        if (iARRenderer != null) {
            iARRenderer.clearCaseLutFilter();
        }
    }

    /* JADX INFO: renamed from: dC */
    public synchronized void m13655dC() {
        try {
            HashMap<FilterNode, Boolean> map = this.f14792ro;
            if (map != null) {
                FilterNode filterNode = FilterNode.lutFilter;
                Boolean bool = Boolean.TRUE;
                map.put(filterNode, bool);
                this.f14792ro.put(FilterNode.skinFilter, bool);
                this.f14792ro.put(FilterNode.faceFilter, bool);
                this.f14792ro.put(FilterNode.makeupFilter, bool);
                C3264kf.m14459c("ARFilterManager", "onPipelineCreate mPipelineStates = " + this.f14792ro.toString());
            }
            m13656dD();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: dD */
    public void m13656dD() {
        HashMap<FilterNode, Boolean> map;
        HashMap<FilterNode, Boolean> map2 = this.f14794rq;
        if (map2 != null && (map = this.f14792ro) != null && this.f14793rp != null) {
            FilterNode filterNode = FilterNode.lutFilter;
            boolean z10 = false;
            map2.put(filterNode, Boolean.valueOf(map.get(filterNode).booleanValue() && this.f14793rp.get(filterNode).booleanValue()));
            HashMap<FilterNode, Boolean> map3 = this.f14794rq;
            FilterNode filterNode2 = FilterNode.skinFilter;
            map3.put(filterNode2, Boolean.valueOf(this.f14792ro.get(filterNode2).booleanValue() && this.f14793rp.get(filterNode2).booleanValue()));
            HashMap<FilterNode, Boolean> map4 = this.f14794rq;
            FilterNode filterNode3 = FilterNode.faceFilter;
            map4.put(filterNode3, Boolean.valueOf(this.f14792ro.get(filterNode3).booleanValue() && this.f14793rp.get(filterNode3).booleanValue()));
            HashMap<FilterNode, Boolean> map5 = this.f14794rq;
            FilterNode filterNode4 = FilterNode.makeupFilter;
            if (this.f14792ro.get(filterNode4).booleanValue() && this.f14793rp.get(filterNode4).booleanValue()) {
                z10 = true;
            }
            map5.put(filterNode4, Boolean.valueOf(z10));
            C3264kf.m14459c("ARFilterManager", "callbackFilterStates mFilterStates = " + this.f14794rq.toString() + " && mCasePath = " + this.mCasePath);
        }
        FilterStateListener filterStateListener = this.f14791rn;
        if (filterStateListener != null) {
            filterStateListener.onFilterStateChanged(this.f14794rq, this.mCasePath);
        }
    }

    /* JADX INFO: renamed from: dE */
    public void m13657dE() {
        if (this.f14795rr.m13661dG()) {
            m13654c(this.f14795rr.m13660dF(), true);
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m13658f(List<String> list) {
        if (list == null) {
            return;
        }
        try {
            HashMap<FilterNode, Boolean> map = this.f14792ro;
            if (map != null) {
                FilterNode filterNode = FilterNode.lutFilter;
                map.put(filterNode, Boolean.valueOf(list.contains(filterNode.getNodeName())));
                HashMap<FilterNode, Boolean> map2 = this.f14792ro;
                FilterNode filterNode2 = FilterNode.skinFilter;
                map2.put(filterNode2, Boolean.valueOf(list.contains(filterNode2.getNodeName())));
                HashMap<FilterNode, Boolean> map3 = this.f14792ro;
                FilterNode filterNode3 = FilterNode.faceFilter;
                map3.put(filterNode3, Boolean.valueOf(list.contains(filterNode3.getNodeName())));
                HashMap<FilterNode, Boolean> map4 = this.f14792ro;
                FilterNode filterNode4 = FilterNode.makeupFilter;
                map4.put(filterNode4, Boolean.valueOf(list.contains(filterNode4.getNodeName())));
                C3264kf.m14459c("ARFilterManager", "onPipelineChanged mPipelineStates = " + this.f14792ro.toString());
            }
            m13656dD();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void release() {
        try {
            this.f14789D = null;
            this.f14790rm = null;
            this.f14795rr = null;
            this.f14791rn = null;
            HashMap<FilterNode, Boolean> map = this.f14792ro;
            if (map != null) {
                map.clear();
                this.f14792ro = null;
            }
            HashMap<FilterNode, Boolean> map2 = this.f14793rp;
            if (map2 != null) {
                map2.clear();
                this.f14793rp = null;
            }
            HashMap<FilterNode, Boolean> map3 = this.f14794rq;
            if (map3 != null) {
                map3.clear();
                this.f14794rq = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void resetAllFilter() {
        m13648z(0);
    }

    public void setFilterStateListener(FilterStateListener filterStateListener) {
        this.f14791rn = filterStateListener;
    }

    public void updateFilter(String str, String str2, Object obj) {
        String str3 = null;
        boolean z10 = false;
        if (FilterNode.makeupFilter.getNodeName().equals(str)) {
            if (obj instanceof String) {
                m13646ax(str2);
            } else if (obj instanceof Integer) {
                z10 = true;
            }
        } else if (FilterNode.advanceBeautyFilter.getNodeName().equals(str) && (obj instanceof Float)) {
            str3 = "/intensity";
        }
        m13652a(str, str2, obj, str3, z10);
    }

    public String updateFilterCase(String str) {
        if (this.f14790rm == null) {
            return null;
        }
        String renderPipeline = this.f14789D.getRenderPipeline();
        if (!TextUtils.isEmpty(renderPipeline) && renderPipeline.contains(FilterNode.highlightFilter.getNodeName())) {
            C3264kf.m14459c("ARFilterManager", "updateFilterCase: getRenderPipeline ".concat(renderPipeline));
            this.f14795rr.m13659ay(str);
        }
        return this.f14790rm.updateFilterCase(str);
    }

    /* JADX INFO: renamed from: c */
    private String m13647c(Object obj) {
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return "/opacity";
        }
        if (obj instanceof String) {
            return "/texture_path";
        }
        if (obj instanceof Integer) {
            return "/is_enable";
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m13650a(FilterNode filterNode, boolean z10) {
        HashMap<FilterNode, Boolean> map;
        C3264kf.m14459c("ARFilterManager", "updateAbilityState filerName = " + filterNode + " && state = " + z10);
        if (filterNode != null && (map = this.f14793rp) != null && map.containsKey(filterNode)) {
            this.f14793rp.put(filterNode, Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13649a(IARRenderer iARRenderer) {
        this.f14790rm = iARRenderer;
    }

    /* JADX INFO: renamed from: a */
    public void m13652a(String str, String str2, Object obj, String str3, boolean z10) {
        C2987bh c2987bh = new C2987bh();
        c2987bh.m14756u(m13645aw(str));
        c2987bh.setFilterName(str);
        c2987bh.m13160a(obj);
        c2987bh.m14755j(z10);
        if (TextUtils.isEmpty(str3)) {
            c2987bh.m13159L(str2);
        } else {
            c2987bh.m13159L(str2 + str3);
        }
        IARRenderer iARRenderer = this.f14790rm;
        if (iARRenderer != null) {
            iARRenderer.updateFilterData(c2987bh);
        }
    }
}
