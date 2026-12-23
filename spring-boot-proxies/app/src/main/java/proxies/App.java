package proxies;

import proxies.classes.Man;
import proxies.classes.Person;
import proxies.classes.PersonInvocationHandler;

import static java.lang.reflect.Proxy.newProxyInstance;

public class App {

    public static void main(String[] args) {

        Man mohan = new Man("Mohan", 30, "Delhi", "India");
        ClassLoader mohanClassLoader = mohan.getClass().getClassLoader();

        Class[] interfaces = mohan.getClass().getInterfaces();
        Person proxyMohan = (Person) newProxyInstance(mohanClassLoader, interfaces, new PersonInvocationHandler(mohan));
        proxyMohan.introduce(mohan.getName());
    }
}
