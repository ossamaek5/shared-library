def call(Map config) {

    if (!config.namespace) {
        error "Missing parameter: namespace"
    }

    if (!config.yaml) {
        error "Missing parameter: yaml"
    }

    def namespace = config.namespace
    def yamlFile  = config.yaml

    echo " Deploying ${yamlFile} into namespace ${namespace}"

    sh """
        kubectl -n ${namespace} apply -f ${yamlFile}
    """

    echo " Deploy completed in namespace ${namespace}"
}
``
