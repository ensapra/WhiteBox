package com.ensapra.whitebox.core.system.pm.installer;

import com.ensapra.whitebox.core.env.BEnvironment;
import com.ensapra.whitebox.core.system.pm.BPackageSettings;
import com.ensapra.whitebox.entity.pm.InstallOption;
import com.ensapra.whitebox.utils.FileUtils;


public class RemoveAppExecutor implements Executor {
    @Override
    public int exec(BPackageSettings ps, InstallOption option, int userId) {
        FileUtils.deleteDir(BEnvironment.getAppDir(ps.pkg.packageName));
        return 0;
    }
}
