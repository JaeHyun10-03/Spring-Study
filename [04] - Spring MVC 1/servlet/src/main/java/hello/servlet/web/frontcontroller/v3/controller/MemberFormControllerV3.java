package hello.servlet.web.frontcontroller.v3.controller;

import hello.servlet.web.frontcontroller.ModelView;
import hello.servlet.web.frontcontroller.v3.ControllerV3;

import java.util.Map;

public class MemberFormControllerV3 implements ControllerV3 {

    @Override
    public ModelView process(Map<String, String> paramMap) {
        // 물리 경로가 아니라 논리 이름만 지정한다. 실제 경로는 프론트 컨트롤러의 viewResolver가 만든다.
        return new ModelView("new-form");
    }
}
