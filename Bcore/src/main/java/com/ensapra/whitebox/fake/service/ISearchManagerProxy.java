package com.ensapra.whitebox.fake.service;

import java.lang.reflect.Method;

import black.android.app.BRISearchManagerStub;
import black.android.os.BRServiceManager;
import com.ensapra.whitebox.fake.hook.BinderInvocationStub;
import com.ensapra.whitebox.fake.hook.MethodHook;
import com.ensapra.whitebox.fake.hook.ProxyMethod;

/**
 * Android's search service looks an activity up by its component to read its search setup.
 * An app's own activities are unknown to Android in the container, and the service fails
 * with a NullPointerException that crashes the app (melonDS). Apps in the container have no
 * system search setup, so the answer is "none".
 */
public class ISearchManagerProxy extends BinderInvocationStub {

    public ISearchManagerProxy() {
        super(BRServiceManager.get().getService("search"));
    }

    @Override
    protected Object getWho() {
        return BRISearchManagerStub.get().asInterface(BRServiceManager.get().getService("search"));
    }

    @Override
    protected void inject(Object baseInvocation, Object proxyInvocation) {
        replaceSystemService("search");
    }

    @Override
    public boolean isBadEnv() {
        return false;
    }

    @ProxyMethod("getSearchableInfo")
    public static class GetSearchableInfo extends MethodHook {
        @Override
        protected Object hook(Object who, Method method, Object[] args) {
            return null;
        }
    }
}
