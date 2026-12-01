package com.baidu.navisdk.adapter.struct;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BNRouteInfo {
    public Rect bound;
    public ArrayList<BNRoadCondition> roadConditions;
    public int routeDist;
    public String routeId;
    public int routeTime;
    public ArrayList<Point> shapePoints;
    public int trafficLights;

    public static class Point {

        /* JADX INFO: renamed from: x */
        public double f21226x;

        /* JADX INFO: renamed from: y */
        public double f21227y;
    }

    public static class Rect {
        public double bottom;
        public double left;
        public double right;
        public double top;
    }
}
