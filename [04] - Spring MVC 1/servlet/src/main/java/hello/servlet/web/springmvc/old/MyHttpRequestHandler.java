package hello.servlet.web.springmvc.old;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.HttpRequestHandler;

import java.io.IOException;

/**
 * HttpRequestHandler: 서블릿과 가장 비슷한 형태의 핸들러
 * - 핸들러 매핑: BeanNameUrlHandlerMapping (빈 이름 = URL)
 * - 핸들러 어댑터: HttpRequestHandlerAdapter
 * - 반환값이 없으므로 뷰를 렌더링하지 않는다.
 */
@Component("/springmvc/request-handler")
public class MyHttpRequestHandler implements HttpRequestHandler {

    @Override
    public void handleRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("MyHttpRequestHandler.handleRequest");
    }
}
