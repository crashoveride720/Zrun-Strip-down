package com.jieli.jl_rcsp.model.device;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlarmListInfo {
    private List<AlarmBean> alarmBeans;
    private int version;

    public AlarmListInfo(int i10, List<AlarmBean> list) {
        this.version = i10;
        this.alarmBeans = list;
    }

    public List<AlarmBean> getAlarmBeans() {
        return this.alarmBeans;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAlarmBeans(List<AlarmBean> list) {
        this.alarmBeans = list;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }

    public AlarmListInfo(List<AlarmBean> list) {
        setAlarmBeans(list);
    }
}
