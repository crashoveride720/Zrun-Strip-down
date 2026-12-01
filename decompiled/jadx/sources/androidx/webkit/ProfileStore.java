package androidx.webkit;

import java.util.List;
import p695w5.InterfaceC19661b;
import p721x5.C20060j;
import p721x5.C20066p;

/* JADX INFO: loaded from: classes.dex */
public interface ProfileStore {
    static ProfileStore getInstance() {
        if (C20066p.f99590c0.mo95162c()) {
            return C20060j.getInstance();
        }
        throw C20066p.m95172a();
    }

    boolean deleteProfile(String str);

    List<String> getAllProfileNames();

    InterfaceC19661b getOrCreateProfile(String str);

    InterfaceC19661b getProfile(String str);
}
