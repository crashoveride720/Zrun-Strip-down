package com.baidu.mapframework.nirvana.schedule;

/* JADX INFO: loaded from: classes2.dex */
public class UITaskType implements TaskType {

    /* JADX INFO: renamed from: a */
    private final UIType f20204a;

    /* JADX INFO: renamed from: b */
    private final String f20205b;

    public enum UIType {
        PAGE,
        SCENE,
        ACTIVITY
    }

    private UITaskType(UIType uIType, String str) {
        this.f20204a = uIType;
        this.f20205b = str;
    }

    public static UITaskType forActivity(String str) {
        return new UITaskType(UIType.ACTIVITY, str);
    }

    public static UITaskType forPage(String str) {
        return new UITaskType(UIType.PAGE, str);
    }

    public static UITaskType forScene(String str) {
        return new UITaskType(UIType.SCENE, str);
    }

    public String getName() {
        return this.f20205b;
    }

    public UIType getType() {
        return this.f20204a;
    }

    public String toString() {
        return "UITaskType{type=" + this.f20204a + ", name='" + this.f20205b + "'}";
    }
}
