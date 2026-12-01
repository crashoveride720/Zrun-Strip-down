package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public enum ParticleEffectType {
    UnKnow(-1),
    Snow(0),
    RainStorm(4),
    Smog(5),
    SandStorm(7),
    Fireworks(8),
    Flower(14);


    /* JADX INFO: renamed from: b */
    private int f18763b;

    ParticleEffectType(int i10) {
        this.f18763b = i10;
    }

    public int getType() {
        return this.f18763b;
    }
}
