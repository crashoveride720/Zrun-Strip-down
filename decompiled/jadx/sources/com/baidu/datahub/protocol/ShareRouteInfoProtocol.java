package com.baidu.datahub.protocol;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShareRouteInfoProtocol {
    public List<? extends WayPointInfoProtocol> wayPointInfos;
    public List<? extends OrderInfoProtocol> orderInfos = null;
    public String sessionId = null;
    public String curRouteMD5 = null;
    public String mrsl = null;
    public String startNode = null;
    public String endNode = null;
    public int preference = 1;
    public RoutePlanNodeProtocol endNodeInfo = null;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShareRouteInfoProtocol{, sessionId='");
        sb2.append(this.sessionId);
        String str = this.sessionId;
        if (str == null) {
            str = "null";
        }
        sb2.append(str);
        sb2.append("', curRouteMD5='");
        sb2.append(this.curRouteMD5);
        sb2.append(this.curRouteMD5);
        String str2 = this.curRouteMD5;
        sb2.append(str2 != null ? str2 : "null");
        sb2.append("', wayPointInfos=");
        sb2.append(this.wayPointInfos.toString());
        sb2.append('}');
        return sb2.toString();
    }
}
