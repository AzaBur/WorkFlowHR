package tranquillity.workflowhr.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Workflow HR API")
                        .version("1.0")
                        .description("API для системы управления кандидатами")
                        .contact(new Contact()
                                .name("Development Team")
                                .email("dev@tranquillity.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentation")
                        .url("https://github.com/your-repo/docs"));
    }
    @Bean
    public OperationCustomizer operationCustomizer() {
        return (operation, handlerMethod) -> {
            if (operation.getParameters() != null) {
                operation.getParameters().removeIf(parameter ->
                        "pageable".equals(parameter.getName()) &&
                                "query".equals(parameter.getIn()));
            }
            return operation;
        };
    }

    @Bean
    public OperationCustomizer paginationCustomizer() {
        return (operation, handlerMethod) -> {
            if (handlerMethod.getMethod().getGenericParameterTypes().length > 0) {
                Class<?>[] parameterTypes = handlerMethod.getMethod().getParameterTypes();
                for (int i = 0; i < parameterTypes.length; i++) {
                    if (org.springframework.data.domain.Pageable.class.isAssignableFrom(parameterTypes[i])) {
                        operation.addParametersItem(new Parameter()
                                .in("query")
                                .name("page")
                                .description("Номер страницы (0-based)")
                                .schema(new IntegerSchema().example(0)));

                        operation.addParametersItem(new Parameter()
                                .in("query")
                                .name("size")
                                .description("Размер страницы")
                                .schema(new IntegerSchema().example(20)));

                        operation.addParametersItem(new Parameter()
                                .in("query")
                                .name("sort")
                                .description("Поля для сортировки (формат: property,asc|desc)")
                                .schema(new StringSchema().example("dateTime,desc")));
                        break;
                    }
                }
            }
            return operation;
        };
    }
}
