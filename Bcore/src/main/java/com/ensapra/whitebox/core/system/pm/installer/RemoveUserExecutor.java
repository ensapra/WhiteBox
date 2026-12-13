package com.ensapra.whitebox.core.system.pm.installer;

import com.ensapra.whitebox.core.env.BEnvironment;
import com.ensapra.whitebox.core.system.pm.BPackageSettings;
import com.ensapra.whitebox.entity.pm.InstallOption;
import com.ensapra.whitebox.utils.FileUtils;


public class RemoveUserExecutor implements Executor {

    @Override
    public int exec(BPackageSettings ps, InstallOption option, int userId) {
        String packageName = ps.pkg.packageName;
        
        FileUtils.deleteDir(BEnvironment.getDataDir(packageName, userId));
        FileUtils.deleteDir(BEnvironment.getDeDataDir(packageName, userId));
        FileUtils.deleteDir(BEnvironment.getExternalDataDir(packageName, userId));
        return 0;
    }
}
