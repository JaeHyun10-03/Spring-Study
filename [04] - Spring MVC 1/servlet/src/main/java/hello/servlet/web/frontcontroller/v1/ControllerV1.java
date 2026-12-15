package hello.servlet.web.frontcontroller.v1;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * v1 컨트롤러 인터페이스
 * 서블릿과 비슷한 모양. 프론트 컨트롤러는 이 인터페이스만 의존해서 구현체와 상관없이 일관되게 호출한다.
 */
public interface ControllerV1 {
    void process(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException;
}
