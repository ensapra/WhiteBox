package com.ensapra.whitebox.fake;

import com.ensapra.whitebox.jnihook.ReflectCore;


public class FakeCore {
    public static void init() {
        ReflectCore.set(android.app.ActivityThread.class);
    }
}
