package com.baidu.navisdk.module.routepreference.drivinghabit;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.drivinghabit.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5266a {

    /* JADX INFO: renamed from: a */
    public String f25720a = null;

    /* JADX INFO: renamed from: b */
    public String f25721b = null;

    /* JADX INFO: renamed from: c */
    public boolean f25722c = false;

    /* JADX INFO: renamed from: d */
    public ArrayList<a> f25723d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.drivinghabit.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f25724a = null;

        /* JADX INFO: renamed from: b */
        public String f25725b = null;

        /* JADX INFO: renamed from: c */
        public int f25726c = 0;

        public String toString() {
            return "HabitItem{name='" + this.f25724a + "', summary='" + this.f25725b + "', preferValue=" + this.f25726c + '}';
        }
    }

    public String toString() {
        return "DrivingHabitModel{titleName='" + this.f25720a + "', titleSummary='" + this.f25721b + "', isMultiple=" + this.f25722c + ", habitItems=" + this.f25723d + '}';
    }
}
