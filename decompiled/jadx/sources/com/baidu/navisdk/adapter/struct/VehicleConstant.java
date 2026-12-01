package com.baidu.navisdk.adapter.struct;

/* JADX INFO: loaded from: classes2.dex */
public interface VehicleConstant {

    public interface EmissionStandard {
        public static final int INVALID = 0;

        /* JADX INFO: renamed from: S1 */
        public static final int f21228S1 = 1;

        /* JADX INFO: renamed from: S2 */
        public static final int f21229S2 = 2;

        /* JADX INFO: renamed from: S3 */
        public static final int f21230S3 = 3;

        /* JADX INFO: renamed from: S4 */
        public static final int f21231S4 = 4;

        /* JADX INFO: renamed from: S5 */
        public static final int f21232S5 = 5;

        /* JADX INFO: renamed from: S6 */
        public static final int f21233S6 = 6;
    }

    public interface MotorType {
        public static final int ELECTRIC = 1;
        public static final int INVALID = 2;
        public static final int OIL = 0;
    }

    public interface PlateBundleKey {
        public static final String AXLE_NUMBER = "axleNumber";
        public static final String AXLE_WEIGHT = "axleWeight";
        public static final String EMIS_LIMIT = "emisLimit";
        public static final String LOAD_WEIGHT = "loadWeight";
        public static final String OIL_COST = "oilCost";
        public static final String PLATE = "navigationPlate";
        public static final String PLATE_COLOR = "plateColor";
        public static final String POWER_TYPE = "powerType";
        public static final String TOTAL_WEIGHT = "totalWeight";
        public static final String TRUCK_EXT = "truckExt";
        public static final String TRUCK_HEIGHT = "truckHeight";
        public static final String TRUCK_TALL = "truckTall";
        public static final String TRUCK_TYPE = "truckType";
        public static final String TRUCK_WIDTH = "truckWidth";
    }

    public interface PlateType {
        public static final int BLACK = 4;
        public static final int BLUE = 2;
        public static final int GREEN = 3;
        public static final int INVALID = 0;
        public static final int WHITE = 5;
        public static final int YELLOW = 1;
    }

    public interface PowerType {
        public static final int DIESEL = 2;
        public static final int ELECTRIC = 3;
        public static final int INVALID = 0;
        public static final int MIX = 4;
        public static final int OIL = 1;
    }

    public interface TruckType {
        public static final int CROSS_COUNTRY_TRUCK = 7;
        public static final int HEAVY = 4;
        public static final int INVALID = 0;
        public static final int LIGHT = 2;
        public static final int MEDIUM = 3;
        public static final int MINI = 1;
        public static final int PRIVATE_TRUCK = 6;
        public static final int TRAILER = 5;
    }

    public interface TruckUsage {
        public static final int DANGER = 17;
        public static final int DEFAULT = 0;
    }
}
