package hello.servlet.web.frontcontroller.v5;

import hello.servlet.web.frontcontroller.ModelView;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 핸들러 어댑터 인터페이스 (스프링 MVC의 HandlerAdapter 역할)
 */
public interface MyHandlerAdapter {

    // 이 어댑터가 해당 핸들러(컨트롤러)를 처리할 수 있는지 판단한다.
    boolean supports(Object handler);

    // 실제 핸들러를 호출하고, 결과를 ModelView로 맞춰서 반환한다.
    // 핸들러가 ModelView를 반환하지 않으면 어댑터가 직접 만들어서라도 반환해야 한다.
    ModelView handle(HttpServletRequest request, HttpServletResponse response, Object handler) throws ServletException, IOException;
}
