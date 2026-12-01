package com.baidu.datahub.protocol;

import com.baidu.mapapi.CoordType;

/* JADX INFO: loaded from: classes.dex */
public class WayPointInfoProtocol {
    protected CoordType coordType;
    protected boolean isArrive;
    protected RoutePlanNodeProtocol node;
    protected String orderId;
    protected String type;

    public static class WayPointType {
        public static final String END_TYPE = "end";
        public static final String START_TYPE = "start";
        public static final String WAYP_TYPE = "wp";
    }

    public WayPointInfoProtocol(String str, String str2, RoutePlanNodeProtocol routePlanNodeProtocol, boolean z10) {
        this.orderId = null;
        this.type = "start";
        this.node = null;
        this.isArrive = false;
        this.coordType = CoordType.BD09LL;
        this.orderId = str;
        this.type = str2;
        this.node = routePlanNodeProtocol;
        this.isArrive = z10;
    }

    public CoordType getCoordType() {
        return this.coordType;
    }

    public RoutePlanNodeProtocol getNode() {
        return this.node;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getType() {
        return this.type;
    }

    public boolean isArrive() {
        return this.isArrive;
    }

    public void setArrive(boolean z10) {
        this.isArrive = z10;
    }

    public void setCoordType(CoordType coordType) {
        this.coordType = coordType;
    }

    public void setNode(RoutePlanNodeProtocol routePlanNodeProtocol) {
        this.node = routePlanNodeProtocol;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PassNode{\norderId=");
        String str = this.orderId;
        if (str == null) {
            str = "null";
        }
        sb2.append(str);
        sb2.append("\n, type=");
        sb2.append(this.type);
        sb2.append("\n, node =");
        RoutePlanNodeProtocol routePlanNodeProtocol = this.node;
        sb2.append(routePlanNodeProtocol != null ? routePlanNodeProtocol.toString() : "null");
        return sb2.toString();
    }

    public WayPointInfoProtocol(String str, String str2, RoutePlanNodeProtocol routePlanNodeProtocol, CoordType coordType) {
        this.orderId = null;
        this.type = "start";
        this.node = null;
        this.isArrive = false;
        CoordType coordType2 = CoordType.GCJ02;
        this.orderId = str;
        this.type = str2;
        this.node = routePlanNodeProtocol;
        this.coordType = coordType;
    }

    public WayPointInfoProtocol(String str, String str2, RoutePlanNodeProtocol routePlanNodeProtocol) {
        this.orderId = null;
        this.type = "start";
        this.node = null;
        this.isArrive = false;
        this.coordType = CoordType.BD09LL;
        this.orderId = str;
        this.type = str2;
        this.node = routePlanNodeProtocol;
    }
}
