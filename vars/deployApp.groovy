def call(String environment) {

    echo "Deploying to ${environment}"

    sh """
        echo "Deployment started"
        echo "Target: ${environment}"
    """
}
