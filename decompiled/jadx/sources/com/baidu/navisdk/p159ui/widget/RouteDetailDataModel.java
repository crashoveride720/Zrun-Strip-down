package com.baidu.navisdk.p159ui.widget;

/* JADX INFO: loaded from: classes3.dex */
public class RouteDetailDataModel {
    public RouteDirect routeDirect;
    public String routeDistance;
    public String routeName;
    public RouteStatus routeStatus;

    public enum RouteDirect {
        STRAIGHT,
        LEFT,
        RIGHT
    }

    public enum RouteStatus {
        NONE,
        CLEAR,
        NORMAL,
        CROWED,
        SNAIL
    }

    public RouteDetailDataModel(RouteStatus routeStatus, RouteDirect routeDirect, String str, String str2) {
        this.routeStatus = routeStatus;
        this.routeDirect = routeDirect;
        this.routeName = str;
        this.routeDistance = str2;
    }
}
