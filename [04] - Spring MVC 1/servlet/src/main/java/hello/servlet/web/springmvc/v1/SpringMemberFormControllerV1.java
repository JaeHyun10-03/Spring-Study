package hello.servlet.web.springmvc.v1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

/**
 * @Controller
 * - 컴포넌트 스캔 대상이 되어 스프링 빈으로 등록된다.
 * - RequestMappingHandlerMapping이 매핑 정보로 인식한다.
 *   (스프링 부트 3.0부터는 클래스에 @Controller 또는 @RestController가 있어야 인식한다.)
 */
@Controller
public class SpringMemberFormControllerV1 {

    @RequestMapping("/springmvc/v1/members/new-form")
    public ModelAndView process() {
        return new ModelAndView("new-form");
    }
}
