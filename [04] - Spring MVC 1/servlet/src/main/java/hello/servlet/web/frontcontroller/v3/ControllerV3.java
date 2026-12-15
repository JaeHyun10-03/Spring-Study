package hello.servlet.web.frontcontroller.v3;

import hello.servlet.web.frontcontroller.ModelView;

import java.util.Map;

/**
 * v3 컨트롤러 인터페이스
 * 서블릿 기술(HttpServletRequest 등)에 의존하지 않는다. 파라미터는 Map, 결과는 ModelView(논리 뷰 이름 + 모델)
 */
public interface ControllerV3 {
    ModelView process(Map<String, String> paramMap);
}
