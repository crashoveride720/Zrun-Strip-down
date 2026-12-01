package com.baidu.mapapi.search.route;

import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class MassTransitRoutePlanOption {
    public PlanNode mFrom = null;
    public PlanNode mTo = null;
    public String mCoordType = "bd09ll";
    public TacticsIncity mTacticsIncity = TacticsIncity.ETRANS_SUGGEST;
    public TacticsIntercity mTacticsIntercity = TacticsIntercity.ETRANS_LEAST_TIME;
    public TransTypeIntercity mTransTypeIntercity = TransTypeIntercity.ETRANS_TRAIN_FIRST;
    public int mPageSize = 10;
    public int mPageIndex = 1;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    public enum TacticsIncity {
        ETRANS_SUGGEST(0),
        ETRANS_LEAST_TRANSFER(1),
        ETRANS_LEAST_WALK(2),
        ETRANS_NO_SUBWAY(3),
        ETRANS_LEAST_TIME(4),
        ETRANS_SUBWAY_FIRST(5);


        /* JADX INFO: renamed from: b */
        private int f19581b;

        TacticsIncity(int i10) {
            this.f19581b = i10;
        }

        public int getInt() {
            return this.f19581b;
        }
    }

    public enum TacticsIntercity {
        ETRANS_LEAST_TIME(0),
        ETRANS_START_EARLY(1),
        ETRANS_LEAST_PRICE(2);


        /* JADX INFO: renamed from: b */
        private int f19583b;

        TacticsIntercity(int i10) {
            this.f19583b = i10;
        }

        public int getInt() {
            return this.f19583b;
        }
    }

    public enum TransTypeIntercity {
        ETRANS_TRAIN_FIRST(0),
        ETRANS_PLANE_FIRST(1),
        ETRANS_COACH_FIRST(2);


        /* JADX INFO: renamed from: b */
        private int f19585b;

        TransTypeIntercity(int i10) {
            this.f19585b = i10;
        }

        public int getInt() {
            return this.f19585b;
        }
    }

    @Deprecated
    public MassTransitRoutePlanOption coordType(String str) {
        this.mCoordType = str;
        return this;
    }

    public MassTransitRoutePlanOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    public MassTransitRoutePlanOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public MassTransitRoutePlanOption pageIndex(int i10) {
        if (i10 >= 0 && i10 <= 2147483646) {
            this.mPageIndex = i10 + 1;
        }
        return this;
    }

    public MassTransitRoutePlanOption pageSize(int i10) {
        if (i10 >= 1 && i10 <= 10) {
            this.mPageSize = i10;
        }
        return this;
    }

    public MassTransitRoutePlanOption tacticsIncity(TacticsIncity tacticsIncity) {
        this.mTacticsIncity = tacticsIncity;
        return this;
    }

    public MassTransitRoutePlanOption tacticsIntercity(TacticsIntercity tacticsIntercity) {
        this.mTacticsIntercity = tacticsIntercity;
        return this;
    }

    /* JADX INFO: renamed from: to */
    public MassTransitRoutePlanOption m17085to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }

    public MassTransitRoutePlanOption transtypeintercity(TransTypeIntercity transTypeIntercity) {
        this.mTransTypeIntercity = transTypeIntercity;
        return this;
    }
}
