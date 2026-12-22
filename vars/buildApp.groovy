def call(String tool = 'maven') {

    echo "Building application"

    if (tool == 'maven') {
        sh 'mvn clean package'
    } else if (tool == 'gradle') {
        sh './gradlew build'
    }

    echo "Build successful"
}
