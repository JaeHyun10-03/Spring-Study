package hello.servlet.web.springmvc.old;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

/**
 * 과거 방식의 컨트롤러 (@Controller 애노테이션과 다른, Controller 인터페이스)
 * - 빈 이름을 URL로 지정하면 BeanNameUrlHandlerMapping이 핸들러를 찾는다.
 * - Controller 인터페이스 구현체는 SimpleControllerHandlerAdapter가 실행한다.
 * - "new-form" 논리 뷰 이름은 application.properties의 prefix/suffix로
 *   InternalResourceViewResolver가 /WEB-INF/views/new-form.jsp로 바꿔준다.
 */
@Component("/springmvc/old-controller")
public class OldController implements Controller {

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        System.out.println("OldController.handleRequest");
        return new ModelAndView("new-form");
    }
}
