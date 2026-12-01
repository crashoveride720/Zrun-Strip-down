package com.baidu.navisdk.comapi.trajectory;

import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.map.NodeType;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.l */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4608l {
    TRAJECTORY_FROM_INVALID(-1),
    TRAJECTORY_FROM_NAVI(2),
    TRAJECTORY_FROM_EDOG(3),
    TRAJECTORY_FROM_SDK_NAVI(4),
    TRAJECTORY_FROM_SDK_EDOG(5),
    TRAJECTORY_FROM_LIGHT(6),
    TRAJECTORY_FROM_ROUTE_CAR(8),
    TRAJECTORY_FROM_TRAFFIC_LIGHT_CRUISE(9),
    TRAJECTORY_FROM_COMMUTE_ROUTE(3008),
    TRAJECTORY_FROM_COMMUTE_GUIDE(3002),
    TRAJECTORY_FROM_MOTOR_ROUTE(4008),
    TRAJECTORY_FROM_MOTOR_GUIDE(4002),
    TRAJECTORY_FROM_TRUCK_ROUTE(5008),
    TRAJECTORY_FROM_TRUCK_GUIDE(5002),
    TRAJECTORY_FROM_SPEEDY_ROUTE(6008),
    TRAJECTORY_FROM_SPEEDY_GUIDE(NodeType.E_TRAFFIC_UGC),
    TRAJECTORY_FROM_EDOG_TRUCK_CHALLENGE_MODE(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);


    /* JADX INFO: renamed from: a */
    private final int f22052a;

    EnumC4608l(int i10) {
        this.f22052a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m20687a() {
        return this.f22052a;
    }
}
