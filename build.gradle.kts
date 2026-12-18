multiloader {
    setMREnvironment(mrEnvs.clientOnly)
    setCFEnvironment(cfEnvs.client)

    configureLoaders {
        addDependency(
            dependency = getSimpleConfigLibDep(),
            isPublishDepEnabled = true
        )
        if (isNeoForge) {
            addOptionalDependency("appleskin")
        }

        if (isFabric) {
            addOptionalDependency("smooth-scroll")
            addDependency(
                dependency = getModMenuDep(),
                isPublishDepEnabled = true
            )
        }
    }
}
