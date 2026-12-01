package com.jieli.watchtool.data.bean;

import android.annotation.SuppressLint;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public class CalendarUtil {
    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat serverDateFormat() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }
}
