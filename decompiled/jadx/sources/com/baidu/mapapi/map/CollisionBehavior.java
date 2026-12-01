package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public enum CollisionBehavior {
    NOT_COLLIDE(0),
    ALWAYS_SHOW(1),
    HIDE_BY_PRIORITY(2),
    COLLIDE_WITH_INNER(4),
    COLLIDE_WITH_BASEPOI(8),
    COLLIDE_INNER_AND_BASEPOI(12);


    /* JADX INFO: renamed from: b */
    private int f18375b;

    CollisionBehavior(int i10) {
        this.f18375b = i10;
    }

    public int getNumber() {
        return this.f18375b;
    }
}
