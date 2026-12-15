package hello.servlet.web.frontcontroller;

import java.util.HashMap;
import java.util.Map;

/**
 * 논리 뷰 이름 + 모델 데이터 (v3부터 사용)
 * 스프링 MVC의 ModelAndView 역할
 */
public class ModelView {

    private String viewName;                             // 논리 뷰 이름 ex) "new-form"
    private Map<String, Object> model = new HashMap<>(); // 뷰에 전달할 데이터

    public ModelView(String viewName) {
        this.viewName = viewName;
    }

    public String getViewName() {
        return viewName;
    }

    public void setViewName(String viewName) {
        this.viewName = viewName;
    }

    public Map<String, Object> getModel() {
        return model;
    }

    public void setModel(Map<String, Object> model) {
        this.model = model;
    }
}
