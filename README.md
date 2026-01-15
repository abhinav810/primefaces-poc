# JSF + PrimeFaces POC

- JDK: 19
- App Server: WildFly 18.0.1
- JSF: 2.3.9+
- PrimeFaces: 11.0.0

## Run
1. `mvn clean package`
2. Deploy `target/jsf-primefaces-poc.war` to WildFly `standalone/deployments/`
3. Open `http://localhost:8080/jsf-primefaces-poc/`