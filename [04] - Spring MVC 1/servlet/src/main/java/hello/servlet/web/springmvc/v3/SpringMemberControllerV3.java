package hello.servlet.web.springmvc.v3;

import hello.servlet.domain.member.Member;
import hello.servlet.domain.member.MemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * v3: 실용적인 방식
 * - Model 파라미터: ModelAndView를 직접 만들지 않고 모델에 데이터만 담는다.
 * - 뷰 이름을 String으로 바로 반환한다.
 * - @RequestParam: request.getParameter()와 같다. 타입 변환(String -> int)도 해준다.
 * - @GetMapping, @PostMapping: HTTP 메서드까지 구분해서 매핑한다. (다른 메서드로 요청하면 405)
 *
 * 참고: @RequestParam("username")처럼 이름을 명시했다.
 *       스프링 부트 3.2부터 -parameters 컴파일 옵션 없이 이름을 생략하면 예외가 날 수 있기 때문이다.
 */
@Controller
@RequestMapping("/springmvc/v3/members")
public class SpringMemberControllerV3 {

    private MemberRepository memberRepository = MemberRepository.getInstance();

    @GetMapping("/new-form")
    public String newForm() {
        return "new-form";
    }

    @PostMapping("/save")
    public String save(@RequestParam("username") String username,
                       @RequestParam("age") int age,
                       Model model) {
        Member member = new Member(username, age);
        memberRepository.save(member);

        model.addAttribute("member", member);
        return "save-result";
    }

    @GetMapping
    public String members(Model model) {
        List<Member> members = memberRepository.findAll();

        model.addAttribute("members", members);
        return "members";
    }
}
