package hello.servlet.web.frontcontroller.v4;

import java.util.Map;

/**
 * v4 컨트롤러 인터페이스
 * 모델은 프론트 컨트롤러가 만들어서 넘겨주고, 컨트롤러는 뷰 이름만 반환한다.
 */
public interface ControllerV4 {

    /**
     * @param paramMap 요청 파라미터
     * @param model    뷰에 전달할 데이터를 담는 Map (프론트 컨트롤러가 생성)
     * @return viewName 논리 뷰 이름
     */
    String process(Map<String, String> paramMap, Map<String, Object> model);
}
