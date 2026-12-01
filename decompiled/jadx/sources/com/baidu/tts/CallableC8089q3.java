package com.baidu.tts;

import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.SqlTool;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.baidu.tts.q3 */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8089q3 implements Callable<ModelFileBags> {

    /* JADX INFO: renamed from: a */
    public Set<String> f39201a;

    /* JADX INFO: renamed from: b */
    public C8009e1 f39202b;

    public CallableC8089q3(C8009e1 c8009e1, Set<String> set) {
        this.f39201a = set;
        this.f39202b = c8009e1;
    }

    @Override // java.util.concurrent.Callable
    public ModelFileBags call() throws Exception {
        List<Map<String, String>> listM42894a;
        C8009e1 c8009e1 = this.f39202b;
        Set<String> set = this.f39201a;
        c8009e1.getClass();
        if (set == null || set.isEmpty()) {
            listM42894a = null;
        } else {
            String[] strArrFromSetToArray = DataTool.fromSetToArray(set);
            listM42894a = c8009e1.m42894a("select * from modelFile where " + SqlTool.buildInCondition("id", strArrFromSetToArray), strArrFromSetToArray);
        }
        ModelFileBags modelFileBags = new ModelFileBags();
        modelFileBags.setList(listM42894a);
        return modelFileBags;
    }
}
