package com.ensapra.whitebox.core.system.pm.installer;

import com.ensapra.whitebox.core.system.pm.BPackageSettings;
import com.ensapra.whitebox.entity.pm.InstallOption;


public interface Executor {
    public static final String TAG = "InstallExecutor";

    int exec(BPackageSettings ps, InstallOption option, int userId);
}
