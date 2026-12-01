package com.baidu.tts.client.model;

import com.baidu.tts.tools.StringTool;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class AvailableConditions {

    /* JADX INFO: renamed from: a */
    public Set<String> f38581a;

    /* JADX INFO: renamed from: b */
    public Set<String> f38582b;

    public void appendGender(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38581a == null) {
            this.f38581a = new HashSet();
        }
        this.f38581a.add(str);
    }

    public void appendSpeaker(String str) {
        if (StringTool.isEmpty(str)) {
            return;
        }
        if (this.f38582b == null) {
            this.f38582b = new HashSet();
        }
        this.f38582b.add(str);
    }

    public Set<String> getGenders() {
        return this.f38581a;
    }

    public Set<String> getSpeakers() {
        return this.f38582b;
    }

    public void setGenders(Set<String> set) {
        this.f38581a = set;
    }

    public void setSpeakers(Set<String> set) {
        this.f38582b = set;
    }
}
