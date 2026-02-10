package Task1;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class RestAssuredTest {

    @Test
    public void checkGetUsers() {
        given().
                // 1. Указываем базовый URL API
                        baseUri("https://reqres.in/api").
                header("x-api-key", "reqres-free-v1").
                when().
                // 2. Отправляем GET-запрос к эндпоинту /users с параметрами
                        queryParam("page", 1).
                queryParam("per_page", 3).
                get("/users").
                then().assertThat().
                // 3. Проверяем статус код ответа
                        statusCode(200).
                // 4. Проверяем структуру JSON-ответа
                        body("page", Matchers.equalTo(1)).
                body("per_page", Matchers.equalTo(3)).
                // 5. Проверяем, что в ответе 3 пользователя
                        body("data.size()", Matchers.equalTo(3)).
                // 6. Проверяем данные первого пользователя
                        body("data[0].first_name", Matchers.equalTo("George")).
                body("data[0].last_name", Matchers.equalTo("Bluth"));
    }
}