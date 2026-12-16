package hello.springmvc.basic;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 로깅 간단히 알아보기
 * - @RestController : 반환값을 뷰 이름이 아닌 HTTP 메시지 바디에 바로 입력
 * - 로그 레벨 : TRACE > DEBUG > INFO > WARN > ERROR
 *   (개발 서버는 debug, 운영 서버는 보통 info 출력)
 * - @Slf4j 를 사용하면 아래 Logger 선언을 롬복이 자동으로 생성해준다.
 */
//@Slf4j
@RestController
public class LogTestController {

    private final Logger log = LoggerFactory.getLogger(getClass());

    @RequestMapping("/log-test")
    public String logTest() {
        String name = "Spring";

        System.out.println("name = " + name);

        // 잘못된 사용법 : 로그 레벨과 무관하게 문자열 더하기 연산이 먼저 발생
        log.trace(" trace my log=" + name);

        // 올바른 사용법 : {} 치환 방식 -> 출력되지 않는 레벨이면 연산 자체가 일어나지 않음
        log.trace("trace log={}", name);
        log.debug("debug log={}", name);
        log.info(" info log={}", name);
        log.warn(" warn log={}", name);
        log.error("error log={}", name);

        return "ok";
    }
}
