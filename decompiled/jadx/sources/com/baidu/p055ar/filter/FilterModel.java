package com.baidu.p055ar.filter;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FilterModel {

    /* JADX INFO: renamed from: kd */
    private String f14875kd;

    /* JADX INFO: renamed from: rs */
    private String f14876rs;

    /* JADX INFO: renamed from: rt */
    private List<Object> f14877rt;

    public String getFilterName() {
        return this.f14875kd;
    }

    public String getFilterType() {
        return this.f14876rs;
    }

    public List<Object> getUniformList() {
        return this.f14877rt;
    }

    public void setFilterName(String str) {
        this.f14875kd = str;
    }

    public void setFilterType(String str) {
        this.f14876rs = str;
    }

    public void setUniformList(List<Object> list) {
        this.f14877rt = list;
    }
}
