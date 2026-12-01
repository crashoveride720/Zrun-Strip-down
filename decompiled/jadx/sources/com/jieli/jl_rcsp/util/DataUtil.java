package com.jieli.jl_rcsp.util;

import com.jieli.jl_rcsp.model.LtvBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataUtil {
    public static List<LtvBean> parseLTVData2(byte[] bArr) {
        return LtvBean.parseLTVData(1, bArr);
    }
}
