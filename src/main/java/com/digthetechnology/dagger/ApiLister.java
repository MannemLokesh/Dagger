package com.digthetechnology.dagger;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.condition.PathPatternsRequestCondition;
import org.springframework.web.servlet.mvc.condition.PatternsRequestCondition;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import org.springframework.web.util.pattern.PathPattern;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class ApiLister {

    @Autowired
    private RequestMappingHandlerMapping handlerMapping;

    @PostConstruct
    public void listAllApis() {
        System.out.println("========= Listing All API Endpoints =========");

        Map<RequestMappingInfo, HandlerMethod> handlerMethods = handlerMapping.getHandlerMethods();

        for (Map.Entry<RequestMappingInfo, HandlerMethod> entry : handlerMethods.entrySet()) {
            RequestMappingInfo mappingInfo = entry.getKey();
            HandlerMethod handlerMethod = entry.getValue();

            // Handle both PathPatterns (Spring 6) and legacy Patterns (Spring 5)
            Set<String> paths;

            PathPatternsRequestCondition pathPatternsCondition = mappingInfo.getPathPatternsCondition();
            if (pathPatternsCondition != null && !pathPatternsCondition.getPatterns().isEmpty()) {
                paths = pathPatternsCondition.getPatterns()
                        .stream()
                        .map(PathPattern::getPatternString)
                        .collect(Collectors.toSet());
            } else {
                PatternsRequestCondition patternsCondition = mappingInfo.getPatternsCondition();
                paths = (patternsCondition != null) ? patternsCondition.getPatterns() : Set.of();
            }

            Set<RequestMethod> methods = mappingInfo.getMethodsCondition().getMethods();

            String controllerClassName = handlerMethod.getBeanType().getName();
            String methodName = handlerMethod.getMethod().getName();

            for (String path : paths) {
                if (methods.isEmpty()) {
                	System.out.println("coming to if...");
                    System.out.printf("HTTP [ANY] %s  -->  %s#%s%n", path, controllerClassName, methodName);
                } else {
                    for (RequestMethod method : methods) {
                        System.out.printf("HTTP %s %s  -->  %s#%s%n", method, path, controllerClassName, methodName);
                    }
                }
            }
        }

        System.out.println("=============================================");
    }
}
